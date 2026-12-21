/*
 * 一合物联 2.4.1 广告 Hook（Frida）
 *
 * 用法（已运行的应用，推荐 attach）：
 *   frida -U com.yhwl.myapplication -l reverse/ad-hook.js --no-pause
 *
 * 默认只观察，不改业务行为。需要拦截时修改下面 CONFIG：
 *   blockThirdPartyAds: true  拦截 AnyThink(r0.g) 广告与首页直连穿山甲 banner
 *   blockCustomAds: true      拦截自建广告（advapi.icoreedu.com 的展示）
 *   blockAdClicks: true       拦截自建广告点击跳转
 *   两个 block 都为 true 时效果最完整。
 *
 * 仅用于自有设备/授权测试。不要伪造广告曝光、点击或激励奖励。
 */
'use strict';

var CONFIG = {
    blockThirdPartyAds: false,
    blockCustomAds: false,
    blockAdClicks: false,
    observeAnyThinkSdk: true,
    observeCustomApi: true
};

var INSTALL_ATTEMPTS = 0;
var MAX_INSTALL_ATTEMPTS = 60;

function log(s) {
    console.log('[AD-HOOK] ' + s);
}

function fmtArg(v) {
    if (v === null || v === undefined) {
        return String(v);
    }
    var t = typeof v;
    if (t === 'string') {
        return JSON.stringify(v);
    }
    if (t === 'number' || t === 'boolean') {
        return String(v);
    }
    try {
        if (v.$className) {
            return '<' + v.$className + '>';
        }
    } catch (e) {
        // ignore
    }
    return '<' + t + '>';
}

function describeArgs(args) {
    return args.map(fmtArg).join(', ');
}

function findPlacementArg(args) {
    for (var i = 0; i < args.length; i++) {
        var v = args[i];
        if (typeof v === 'string' && /^(b6ab[0-9a-f]+|[0-9]{6,})$/i.test(v)) {
            return v;
        }
    }
    return '';
}

/* --------------------------------------------------------------------------
 * r0.g：应用自己的 AnyThink 广告门面
 * -------------------------------------------------------------------------- */
function installWrapperHooks() {
    var g;
    try {
        g = Java.use('r0.g');
    } catch (e) {
        log('skip r0.g: ' + e);
        return;
    }

    var methods = ['k', 'ay', 'ar', 'as', 'at', 'au', 'aq', 'ap', 'aw', 'av'];
    var defaultPlacement = {
        as: 'b6ab0ac1578953',
        at: 'b6ab0ac52c047d',
        aq: 'b6ab0ac78e9490',
        aw: 'b6ab0ac3cca21c'
    };

    methods.forEach(function (name) {
        if (!g[name]) {
            log('r0.g.' + name + ' not found');
            return;
        }
        g[name].overloads.forEach(function (overload) {
            var original = overload;
            overload.implementation = function () {
                var args = Array.prototype.slice.call(arguments);
                var placement = findPlacementArg(args);
                if (!placement && defaultPlacement[name]) {
                    placement = defaultPlacement[name];
                }
                if (name === 'k' && args.length > 1) {
                    var fromBackground = !!args[1];
                    placement = fromBackground ? 'b6ab9c32fd4cee' : 'b6ab0a6fa51ca5';
                    log('r0.g.k from_background=' + fromBackground + ' placement=' + placement);
                } else {
                    log('r0.g.' + name + ' ' + describeArgs(args) +
                        (placement ? ' placement=' + placement : ''));
                }

                if (CONFIG.blockThirdPartyAds) {
                    log('  -> third-party ad blocked');
                    return;
                }
                return original.call(this, ...args);
            };
        });
        log('hooked r0.g.' + name + ' (' + g[name].overloads.length + ' overloads)');
    });
}

/* --------------------------------------------------------------------------
 * com.yhwl.myapplication.zcom.App：自建广告全局列表与点击跳转
 * -------------------------------------------------------------------------- */
function installAppHooks() {
    var App;
    try {
        App = Java.use('com.yhwl.myapplication.zcom.App');
    } catch (e) {
        log('skip App: ' + e);
        return;
    }

    try {
        var getList = App.getArrayAdvList;
        var originalGetList = getList;
        getList.implementation = function () {
            var list = originalGetList.call(this);
            var size = -1;
            try {
                size = list ? list.size() : 0;
            } catch (e) {
                // ignore
            }
            log('App.getArrayAdvList size=' + size);
            if (CONFIG.blockCustomAds) {
                log('  -> return empty custom ad list');
                return Java.use('java.util.ArrayList').$new();
            }
            return list;
        };
        log('hooked App.getArrayAdvList');
    } catch (e) {
        log('hook App.getArrayAdvList failed: ' + e);
    }

    try {
        var click = null;
        try {
            click = App.clickAdvJump.overload('x0.a', 'android.content.Context');
        } catch (e) {
            click = App.clickAdvJump.overloads[0];
        }
        var originalClick = click;
        click.implementation = function (aVar, context) {
            var text = '';
            try {
                text = aVar.toString();
            } catch (e) {
                text = '<x0.a>';
            }
            log('App.clickAdvJump ' + text);
            if (CONFIG.blockAdClicks) {
                log('  -> ad click blocked');
                return;
            }
            return originalClick.call(this, aVar, context);
        };
        log('hooked App.clickAdvJump');
    } catch (e) {
        log('hook App.clickAdvJump failed: ' + e);
    }
}

/* --------------------------------------------------------------------------
 * SplashActivity：自建开屏列表观察 + 第三方开屏加载
 * -------------------------------------------------------------------------- */
function installSplashHooks() {
    var Splash;
    try {
        Splash = Java.use('com.yhwl.myapplication.main.activity.SplashActivity');
    } catch (e) {
        log('skip SplashActivity: ' + e);
        return;
    }

    // 收到自建广告列表后的处理入口
    try {
        var pMethod = null;
        try {
            pMethod = Splash.p.overload(
                'com.yhwl.myapplication.main.activity.SplashActivity',
                'java.util.ArrayList'
            );
        } catch (e) {
            pMethod = Splash.p.overloads[0];
        }
        var originalP = pMethod;
        pMethod.implementation = function (activity, list) {
            var size = -1;
            try {
                size = list ? list.size() : 0;
            } catch (e) {
                // ignore
            }
            log('SplashActivity.p listSize=' + size);

            if (CONFIG.blockCustomAds) {
                var empty = Java.use('java.util.ArrayList').$new();
                if (CONFIG.blockThirdPartyAds) {
                    log('  -> all splash ads blocked, call aj()');
                    try {
                        activity.aj();
                    } catch (e) {
                        log('  activity.aj() failed: ' + e);
                    }
                    return;
                }
                log('  -> custom splash list cleared, fallback to third-party splash');
                return originalP.call(this, activity, empty);
            }
            return originalP.call(this, activity, list);
        };
        log('hooked SplashActivity.p');
    } catch (e) {
        log('hook SplashActivity.p failed: ' + e);
    }

    // 第三方开屏入口：ai() 开始 5s 计时并调用 ah()
    try {
        var ai = Splash.ai.overloads[0];
        var originalAi = ai;
        ai.implementation = function () {
            log('SplashActivity.ai');
            if (CONFIG.blockThirdPartyAds) {
                log('  -> skip third-party splash, call aj()');
                try {
                    this.aj();
                } catch (e) {
                    log('  activity.aj() failed: ' + e);
                }
                return;
            }
            return originalAi.call(this);
        };
        log('hooked SplashActivity.ai');
    } catch (e) {
        log('hook SplashActivity.ai failed: ' + e);
    }

    try {
        var ah = Splash.ah.overloads[0];
        var originalAh = ah;
        ah.implementation = function () {
            log('SplashActivity.ah');
            if (CONFIG.blockThirdPartyAds) {
                log('  -> third-party splash load skipped');
                return;
            }
            return originalAh.call(this);
        };
        log('hooked SplashActivity.ah');
    } catch (e) {
        log('hook SplashActivity.ah failed: ' + e);
    }
}

/* --------------------------------------------------------------------------
 * a0.ab：MainHomeFragment 首页 banner 的直连穿山甲兜底
 * -------------------------------------------------------------------------- */
function installPangleHooks() {
    var ab;
    try {
        ab = Java.use('a0.ab');
    } catch (e) {
        log('skip a0.ab: ' + e);
        return;
    }
    try {
        var vMethod = ab.V.overload('java.lang.String', 'int', 'int');
        var originalV = vMethod;
        vMethod.implementation = function (codeId, width, height) {
            log('a0.ab.V codeId=' + codeId + ' size=' + width + 'x' + height);
            if (CONFIG.blockThirdPartyAds) {
                log('  -> direct Pangle banner blocked');
                return;
            }
            return originalV.call(this, codeId, width, height);
        };
        log('hooked a0.ab.V');
    } catch (e) {
        log('hook a0.ab.V failed: ' + e);
    }
}

/* --------------------------------------------------------------------------
 * AnyThink SDK 入口（只观察）
 * -------------------------------------------------------------------------- */
function installSdkHooks() {
    try {
        var ATSDK = Java.use('com.anythink.core.api.ATSDK');
        if (ATSDK.init) {
            ATSDK.init.overloads.forEach(function (overload) {
                var original = overload;
                overload.implementation = function () {
                    var args = Array.prototype.slice.call(arguments);
                    log('ATSDK.init ' + describeArgs(args) + ' strings=' +
                        args.filter(function (x) { return typeof x === 'string'; }).join(', '));
                    return original.call(this, ...args);
                };
            });
            log('hooked ATSDK.init');
        }
        if (ATSDK.start) {
            ATSDK.start.overloads.forEach(function (overload) {
                var original = overload;
                overload.implementation = function () {
                    log('ATSDK.start');
                    return original.call(this);
                };
            });
            log('hooked ATSDK.start');
        }
    } catch (e) {
        log('ATSDK hooks skipped: ' + e);
    }

    var sdkLoads = [
        ['com.anythink.splashad.api.ATSplashAd', 'loadAd'],
        ['com.anythink.interstitial.api.ATInterstitial', 'load'],
        ['com.anythink.rewardvideo.api.ATRewardVideoAd', 'load'],
        ['com.anythink.banner.api.ATBannerView', 'loadAd'],
        ['com.anythink.nativead.api.ATNative', 'makeAdRequest']
    ];
    sdkLoads.forEach(function (item) {
        try {
            var cls = Java.use(item[0]);
            if (!cls[item[1]]) {
                return;
            }
            cls[item[1]].overloads.forEach(function (overload) {
                var original = overload;
                overload.implementation = function () {
                    var args = Array.prototype.slice.call(arguments);
                    log(item[0] + '.' + item[1] + ' ' + describeArgs(args));
                    return original.call(this, ...args);
                };
            });
            log('hooked ' + item[0] + '.' + item[1]);
        } catch (e) {
            // 某些 SDK 类可能未加载，忽略
        }
    });
}

/* --------------------------------------------------------------------------
 * 自建广告 API（只观察）：z0.a.a() / z0.a.b()
 * -------------------------------------------------------------------------- */
function installCustomApiHooks() {
    var z0a;
    try {
        z0a = Java.use('z0.a');
    } catch (e) {
        log('skip z0.a: ' + e);
        return;
    }
    ['a', 'b'].forEach(function (name) {
        if (!z0a[name]) {
            return;
        }
        z0a[name].overloads.forEach(function (overload) {
            var original = overload;
            overload.implementation = function () {
                var args = Array.prototype.slice.call(arguments);
                log('z0.a.' + name + ' ' + describeArgs(args));
                return original.call(this, ...args);
            };
        });
        log('hooked z0.a.' + name + ' (' + z0a[name].overloads.length + ' overloads)');
    });
}

function install() {
    INSTALL_ATTEMPTS++;
    var ready = false;
    try {
        // 等待壳把真实 DEX 注入到类加载器
        Java.use('r0.g');
        ready = true;
    } catch (e) {
        if (INSTALL_ATTEMPTS < MAX_INSTALL_ATTEMPTS) {
            log('r0.g not ready (' + INSTALL_ATTEMPTS + '/' + MAX_INSTALL_ATTEMPTS + '), retrying...');
            setTimeout(install, 1000);
        } else {
            log('r0.g still unavailable, giving up main hooks');
        }
        return;
    }

    log('installing hooks, config=' + JSON.stringify(CONFIG));
    installWrapperHooks();
    installAppHooks();
    installSplashHooks();
    installPangleHooks();
    if (CONFIG.observeAnyThinkSdk) {
        installSdkHooks();
    }
    if (CONFIG.observeCustomApi) {
        installCustomApiHooks();
    }
    log('all hooks installed');
}

// 先用 500ms 等应用完成启动；如果壳/DEX 尚未加载，install() 会每秒重试。
// 建议用 attach 模式（先启动 App，再 frida -l），避免在壳的 JNI_OnLoad 之前注入。
Java.perform(function () {
    setTimeout(install, 500);
});
