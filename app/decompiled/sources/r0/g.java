package r0;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.banner.api.ATBannerExListener;
import com.anythink.banner.api.ATBannerView;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.AdError;
import com.anythink.interstitial.api.ATInterstitial;
import com.anythink.interstitial.api.ATInterstitialExListener;
import com.anythink.interstitial.api.ATInterstitialListener;
import com.anythink.nativead.api.ATNative;
import com.anythink.nativead.api.ATNativeAdView;
import com.anythink.nativead.api.ATNativeDislikeListener;
import com.anythink.nativead.api.ATNativeEventExListener;
import com.anythink.nativead.api.ATNativeEventListener;
import com.anythink.nativead.api.ATNativeNetworkListener;
import com.anythink.nativead.api.NativeAd;
import com.anythink.rewardvideo.api.ATRewardVideoAd;
import com.anythink.rewardvideo.api.ATRewardVideoExListener;
import com.anythink.splashad.api.ATSplashAd;
import com.anythink.splashad.api.ATSplashAdExtraInfo;
import com.anythink.splashad.api.ATSplashExListener;
import com.yhwl.myapplication.zcom.App;
import java.util.HashMap;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class g {
    public Activity a;
    public FrameLayout b;
    public ATSplashAd c;
    public ATSplashExListener d;
    public Activity f;
    public ATInterstitial g;
    public ATInterstitialListener h;
    public Context j;
    public ATNativeAdView k;
    public int l;
    public int m;
    public String n;
    public ATNative o;
    public NativeAd p;
    public ATNativeNetworkListener q;
    public ATNativeEventListener r;
    public ATNativeDislikeListener s;
    public ATBannerView u;
    public Activity w;
    public ATRewardVideoAd x;
    public ATRewardVideoExListener y;
    public boolean e = false;
    public boolean i = false;
    public boolean t = false;
    public boolean v = false;
    public boolean z = false;
    public boolean aa = false;

    public class a implements ATSplashExListener {
        public final /* synthetic */ l a;

        public a(l lVar) {
            this.a = lVar;
        }

        public void onAdClick(ATAdInfo aTAdInfo) {
            l lVar = this.a;
            if (lVar != null) {
                lVar.a(aTAdInfo);
            }
        }

        public void onAdDismiss(ATAdInfo aTAdInfo, ATSplashAdExtraInfo aTSplashAdExtraInfo) {
            App.get().setFullScreenAdShowing(false);
            l lVar = this.a;
            if (lVar != null) {
                lVar.b(aTAdInfo, aTSplashAdExtraInfo);
            }
        }

        public void onAdLoadTimeout() {
            l lVar = this.a;
            if (lVar != null) {
                lVar.c();
            }
        }

        public void onAdLoaded(boolean z) {
            if (!z && g.this.c != null && g.this.a != null && g.this.b != null) {
                g.this.c.show(g.this.a, g.this.b);
            }
            l lVar = this.a;
            if (lVar != null) {
                lVar.d(z);
            }
        }

        public void onAdShow(ATAdInfo aTAdInfo) {
            App.get().setFullScreenAdShowing(true);
            l lVar = this.a;
            if (lVar != null) {
                lVar.e(aTAdInfo);
            }
        }

        public void onDeeplinkCallback(ATAdInfo aTAdInfo, boolean z) {
        }

        public void onDownloadConfirm(Context context, ATAdInfo aTAdInfo, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        }

        public void onNoAdError(AdError adError) {
            Log.e("TakuAdManager", "onSplashLoadFail, errorCode: " + adError.getCode() + ", errorMsg: " + adError.getFullErrorInfo());
            l lVar = this.a;
            if (lVar != null) {
                lVar.f(adError);
            }
        }

        public void onSplashAdReward(ATAdInfo aTAdInfo) {
        }
    }

    public class b implements ATInterstitialExListener {
        public b(i iVar) {
        }

        public void onDeeplinkCallback(ATAdInfo aTAdInfo, boolean z) {
        }

        public void onDownloadConfirm(Context context, ATAdInfo aTAdInfo, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        }

        public void onInterstitialAdClicked(ATAdInfo aTAdInfo) {
        }

        public void onInterstitialAdClose(ATAdInfo aTAdInfo) {
            App.get().setFullScreenAdShowing(false);
        }

        public void onInterstitialAdLoadFail(AdError adError) {
        }

        public void onInterstitialAdLoaded() {
            if (g.this.g == null || g.this.f == null) {
                return;
            }
            g.this.g.show(g.this.f);
        }

        public void onInterstitialAdReward(ATAdInfo aTAdInfo) {
        }

        public void onInterstitialAdShow(ATAdInfo aTAdInfo) {
            App.get().setFullScreenAdShowing(true);
        }

        public void onInterstitialAdVideoEnd(ATAdInfo aTAdInfo) {
        }

        public void onInterstitialAdVideoError(AdError adError) {
        }

        public void onInterstitialAdVideoStart(ATAdInfo aTAdInfo) {
        }
    }

    public class c implements ATNativeNetworkListener {
        public c() {
        }

        public void onNativeAdLoadFail(AdError adError) {
            q0.h.a().c("onNativeAdLoadFail:" + adError.getFullErrorInfo());
            if (g.this.k != null) {
                g.this.k.setVisibility(8);
            }
            g.i(g.this);
        }

        public void onNativeAdLoaded() {
            q0.h.a().c("onNativeAdLoaded");
            if (g.this.o == null || !g.this.o.checkAdStatus().isReady()) {
                return;
            }
            if (g.this.p != null) {
                g.this.p.destory();
                g.this.r = null;
                g.this.s = null;
                g.this.p = null;
            }
            g gVar = g.this;
            gVar.p = gVar.o.getNativeAd();
            if (g.this.r == null) {
                g gVar2 = g.this;
                gVar2.r = gVar2.ak();
                g.this.p.setNativeEventListener(g.this.r);
            }
            if (g.this.s == null) {
                g gVar3 = g.this;
                gVar3.s = gVar3.aj();
                g.this.p.setDislikeCallbackListener(g.this.s);
            }
            if (g.this.p.isNativeExpress()) {
                g.this.k.setVisibility(0);
                g.this.p.renderAdContainer(g.this.k, (View) null);
            } else {
                q0.h.a().c("!mNativeAd.isNativeExpress()");
            }
            g.i(g.this);
        }
    }

    public class d implements ATNativeEventExListener {
        public d() {
        }

        public void onAdActReward(ATAdInfo aTAdInfo, int i) {
        }

        public void onAdActRewardSuccess(ATAdInfo aTAdInfo) {
        }

        public void onAdClicked(ATNativeAdView aTNativeAdView, ATAdInfo aTAdInfo) {
            g.i(g.this);
        }

        public void onAdImpressed(ATNativeAdView aTNativeAdView, ATAdInfo aTAdInfo) {
            g.i(g.this);
        }

        public void onAdVideoEnd(ATNativeAdView aTNativeAdView) {
        }

        public void onAdVideoProgress(ATNativeAdView aTNativeAdView, int i) {
        }

        public void onAdVideoStart(ATNativeAdView aTNativeAdView) {
        }

        public void onDeeplinkCallback(ATNativeAdView aTNativeAdView, ATAdInfo aTAdInfo, boolean z) {
        }
    }

    public class e extends ATNativeDislikeListener {
        public e() {
        }

        public void onAdCloseButtonClick(ATNativeAdView aTNativeAdView, ATAdInfo aTAdInfo) {
            g.i(g.this);
            if (g.this.p != null) {
                g.this.p.destory();
                g.this.p = null;
            }
            if (g.this.k != null) {
                g.this.k.removeAllViews();
                g.this.k.setVisibility(8);
            }
        }
    }

    public class f implements ATBannerExListener {
        public f(h hVar) {
        }

        public void onBannerAutoRefreshFail(AdError adError) {
        }

        public void onBannerAutoRefreshed(ATAdInfo aTAdInfo) {
        }

        public void onBannerClicked(ATAdInfo aTAdInfo) {
        }

        public void onBannerClose(ATAdInfo aTAdInfo) {
            if (g.this.u != null) {
                g.this.u.setVisibility(8);
            }
        }

        public void onBannerFailed(AdError adError) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("banner onBannerFailed: ");
            if (adError == null) {
                str = "null";
            } else {
                str = adError.getCode() + " / " + adError.getDesc();
            }
            sb.append(str);
            sb.append(", width=");
            sb.append(g.this.u == null ? -1 : g.this.u.getWidth());
            Log.e("TakuAdManager", sb.toString());
            if (g.this.u != null) {
                g.this.u.setVisibility(8);
            }
        }

        public void onBannerLoaded() {
            StringBuilder sb = new StringBuilder();
            sb.append("banner onBannerLoaded, width=");
            sb.append(g.this.u == null ? -1 : g.this.u.getWidth());
            Log.d("TakuAdManager", sb.toString());
            if (g.this.u != null) {
                g.this.u.setVisibility(0);
            }
        }

        public void onBannerShow(ATAdInfo aTAdInfo) {
        }

        public void onDeeplinkCallback(boolean z, ATAdInfo aTAdInfo, boolean z2) {
        }

        public void onDownloadConfirm(Context context, ATAdInfo aTAdInfo, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
        }
    }

    /* JADX INFO: renamed from: r0.g$g, reason: collision with other inner class name */
    public class C0047g implements ATRewardVideoExListener {
        public final /* synthetic */ k b;

        public C0047g(k kVar) {
            this.b = kVar;
        }

        public void onAgainReward(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.l(aTAdInfo);
            }
        }

        public void onAgainRewardFailed(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.m(aTAdInfo);
            }
        }

        public void onDeeplinkCallback(ATAdInfo aTAdInfo, boolean z) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.n(aTAdInfo);
            }
        }

        public void onDownloadConfirm(Context context, ATAdInfo aTAdInfo, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.o(aTAdInfo);
            }
        }

        public void onReward(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.p(aTAdInfo);
            }
        }

        public void onRewardFailed(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.q(aTAdInfo);
            }
        }

        public void onRewardedVideoAdAgainPlayClicked(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.a(aTAdInfo);
            }
        }

        public void onRewardedVideoAdAgainPlayEnd(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.b(aTAdInfo);
            }
        }

        public void onRewardedVideoAdAgainPlayFailed(AdError adError, ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.c(adError, aTAdInfo);
            }
        }

        public void onRewardedVideoAdAgainPlayStart(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.d(aTAdInfo);
            }
        }

        public void onRewardedVideoAdClosed(ATAdInfo aTAdInfo) {
            App.get().setFullScreenAdShowing(false);
            g.this.aa = true;
            k kVar = this.b;
            if (kVar != null) {
                kVar.e(aTAdInfo);
            }
        }

        public void onRewardedVideoAdFailed(AdError adError) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.f(adError);
            }
        }

        public void onRewardedVideoAdLoaded() {
            if (!g.this.aa && g.this.x != null && g.this.x.isAdReady() && g.this.w != null) {
                g.this.aa = true;
                g.this.x.show(g.this.w);
            }
            k kVar = this.b;
            if (kVar != null) {
                kVar.g();
            }
        }

        public void onRewardedVideoAdPlayClicked(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.h(aTAdInfo);
            }
        }

        public void onRewardedVideoAdPlayEnd(ATAdInfo aTAdInfo) {
            k kVar = this.b;
            if (kVar != null) {
                kVar.i(aTAdInfo);
            }
        }

        public void onRewardedVideoAdPlayFailed(AdError adError, ATAdInfo aTAdInfo) {
            App.get().setFullScreenAdShowing(false);
            k kVar = this.b;
            if (kVar != null) {
                kVar.j(adError, aTAdInfo);
            }
        }

        public void onRewardedVideoAdPlayStart(ATAdInfo aTAdInfo) {
            App.get().setFullScreenAdShowing(true);
            k kVar = this.b;
            if (kVar != null) {
                kVar.k(aTAdInfo);
            }
        }
    }

    public static abstract class h {
    }

    public static abstract class i {
    }

    public static abstract class j {
    }

    public static abstract class k {
        public void a(ATAdInfo aTAdInfo) {
        }

        public void b(ATAdInfo aTAdInfo) {
        }

        public void c(AdError adError, ATAdInfo aTAdInfo) {
        }

        public void d(ATAdInfo aTAdInfo) {
        }

        public void e(ATAdInfo aTAdInfo) {
        }

        public void f(AdError adError) {
        }

        public void g() {
        }

        public void h(ATAdInfo aTAdInfo) {
        }

        public void i(ATAdInfo aTAdInfo) {
        }

        public void j(AdError adError, ATAdInfo aTAdInfo) {
        }

        public void k(ATAdInfo aTAdInfo) {
        }

        public void l(ATAdInfo aTAdInfo) {
        }

        public void m(ATAdInfo aTAdInfo) {
        }

        public void n(ATAdInfo aTAdInfo) {
        }

        public void o(ATAdInfo aTAdInfo) {
        }

        public void p(ATAdInfo aTAdInfo) {
        }

        public void q(ATAdInfo aTAdInfo) {
        }
    }

    public static abstract class l {
        public void a(ATAdInfo aTAdInfo) {
        }

        public abstract void b(ATAdInfo aTAdInfo, ATSplashAdExtraInfo aTSplashAdExtraInfo);

        public void c() {
        }

        public abstract void d(boolean z);

        public void e(ATAdInfo aTAdInfo) {
        }

        public abstract void f(AdError adError);
    }

    public static /* synthetic */ void a(Activity activity, ATSplashAd aTSplashAd, FrameLayout frameLayout) {
        if (activity.isFinishing() || activity.isDestroyed() || aTSplashAd == null || frameLayout == null) {
            return;
        }
        if (aTSplashAd.isAdReady()) {
            aTSplashAd.show(activity, frameLayout);
        } else {
            aTSplashAd.loadAd();
        }
    }

    public static /* bridge */ /* synthetic */ j i(g gVar) {
        gVar.getClass();
        return null;
    }

    public void ac() {
        ATBannerView aTBannerView = this.u;
        if (aTBannerView != null) {
            aTBannerView.destroy();
            this.u = null;
        }
        this.v = false;
    }

    public void ad() {
        ATInterstitial aTInterstitial = this.g;
        if (aTInterstitial != null) {
            aTInterstitial.destroyAd();
            this.g = null;
        }
        this.h = null;
        this.i = false;
        this.f = null;
    }

    public void ae() {
        NativeAd nativeAd = this.p;
        if (nativeAd != null) {
            nativeAd.destory();
            this.p = null;
        }
        ATNativeAdView aTNativeAdView = this.k;
        if (aTNativeAdView != null) {
            aTNativeAdView.removeAllViews();
            this.k = null;
        }
        this.r = null;
        this.s = null;
        this.q = null;
        this.o = null;
        this.t = false;
        this.j = null;
    }

    public void af() {
        ATRewardVideoAd aTRewardVideoAd = this.x;
        if (aTRewardVideoAd != null) {
            aTRewardVideoAd.destroyAd();
            this.x = null;
        }
        this.y = null;
        this.z = false;
        this.w = null;
        this.aa = false;
    }

    public void ag() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.b = null;
        }
        ATSplashAd aTSplashAd = this.c;
        if (aTSplashAd != null) {
            aTSplashAd.destroyAd();
            this.c = null;
        }
        this.d = null;
        this.e = false;
        this.a = null;
    }

    public final ATBannerExListener ah(h hVar) {
        return new f(hVar);
    }

    public final ATInterstitialListener ai(i iVar) {
        return new b(iVar);
    }

    public final ATNativeDislikeListener aj() {
        return new e();
    }

    public final ATNativeEventListener ak() {
        return new d();
    }

    public final ATNativeNetworkListener al() {
        return new c();
    }

    public final ATRewardVideoExListener am(k kVar) {
        return new C0047g(kVar);
    }

    public final ATSplashExListener an(l lVar) {
        return new a(lVar);
    }

    public void ap(ATBannerView aTBannerView, String str, h hVar) {
        this.u = aTBannerView;
        aTBannerView.setPlacementId(str);
        if (!this.v) {
            aTBannerView.setBannerAdListener(ah(hVar));
            aTBannerView.setVisibility(8);
        }
        aTBannerView.loadAd();
    }

    public void aq(ATBannerView aTBannerView, h hVar) {
        ap(aTBannerView, "b6ab0ac78e9490", hVar);
    }

    public void ar(Activity activity, String str, i iVar) {
        this.f = activity;
        if (!this.i) {
            this.h = ai(iVar);
        }
        if (this.g == null) {
            this.g = new ATInterstitial(activity, str);
        }
        this.g.setAdListener(this.h);
        if (this.g.isAdReady()) {
            this.g.show(activity);
        } else {
            this.g.load();
        }
    }

    public void as(Activity activity, i iVar) {
        ar(activity, "b6ab0ac1578953", iVar);
    }

    public void at(Context context, ATNativeAdView aTNativeAdView, int i2, int i3, j jVar) {
        au(context, "b6ab0ac52c047d", aTNativeAdView, i2, i3, jVar);
    }

    public void au(Context context, String str, ATNativeAdView aTNativeAdView, int i2, int i3, j jVar) {
        this.j = context;
        this.k = aTNativeAdView;
        this.l = i2;
        this.m = i3;
        this.n = str;
        if (!this.t) {
            this.q = al();
        }
        if (this.o == null) {
            this.o = new ATNative(context, str, this.q);
            HashMap map = new HashMap();
            map.put("key_width", Integer.valueOf(i2));
            map.put("key_height", Integer.valueOf(i3));
            map.put("tt_image_height", 0);
            map.put("gdtad_height", -2);
            this.o.setLocalExtra(map);
        }
        if (!this.t) {
            aTNativeAdView.setVisibility(8);
        }
        this.o.makeAdRequest();
    }

    public void av(Activity activity, String str, k kVar) {
        this.w = activity;
        if (!this.z) {
            this.y = am(kVar);
        }
        if (this.x == null) {
            ATRewardVideoAd aTRewardVideoAd = new ATRewardVideoAd(activity, str);
            this.x = aTRewardVideoAd;
            aTRewardVideoAd.setAdListener(this.y);
        }
        this.x.load();
    }

    public void aw(Activity activity, k kVar) {
        av(activity, "b6ab0ac3cca21c", kVar);
    }

    public void ay(final Activity activity, String str, final FrameLayout frameLayout, int i2, l lVar) {
        this.a = activity;
        this.b = frameLayout;
        if (!this.e) {
            this.d = an(lVar);
        }
        final ATSplashAd aTSplashAd = new ATSplashAd(activity, str, this.d, i2);
        this.c = aTSplashAd;
        frameLayout.post(new Runnable() { // from class: r0.f
            @Override // java.lang.Runnable
            public final void run() {
                g.a(activity, aTSplashAd, frameLayout);
            }
        });
    }

    public void k(Activity activity, boolean z, FrameLayout frameLayout, int i2, l lVar) {
        ay(activity, z ? "b6ab9c32fd4cee" : "b6ab0a6fa51ca5", frameLayout, i2, lVar);
    }
}
