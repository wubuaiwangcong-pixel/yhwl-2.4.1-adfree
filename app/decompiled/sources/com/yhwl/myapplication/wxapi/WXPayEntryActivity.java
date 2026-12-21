package com.yhwl.myapplication.wxapi;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import ao.f;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessView;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.modelpay.PayResp;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.umeng.analytics.pro.cl;
import com.yhwl.myapplication.wxapi.WXPayEntryActivity;
import com.yhwl.myapplication.zcom.App;
import java.util.function.Predicate;
import okhttp3.HttpUrl;
import q0.h;
import q0.i;
import q0.j;
import u0.g;
import x0.ae;
import x0.d;
import x0.r;
import x0.t;
import x0.u;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class WXPayEntryActivity extends Activity implements IWXAPIEventHandler {
    public static final String e = App.get().getBASE_URL_APP();
    public Dialog b = null;
    public String c = "";
    public boolean d = false;

    public class a implements y0.b {
        public a() {
        }

        @Override // y0.b
        public void a(String str) {
            WXPayEntryActivity.this.o();
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, u uVar) {
            LiveEventBus.get("update_userinfo").post(Boolean.TRUE);
            WXPayEntryActivity.this.o();
        }
    }

    public class b implements y0.b {
        public b() {
        }

        @Override // y0.b
        public void a(String str) {
            h.a().c("refreshUserInfo failed: " + str);
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, d dVar, ae aeVar) {
            if (aeVar != null) {
                App.get().setUserinfoBean(aeVar);
                LiveEventBus.get("balance_change").post(Boolean.TRUE);
            }
        }
    }

    public class c implements y0.a {
        public final /* synthetic */ String a;

        public class a implements y0.b {
            public a() {
            }

            @Override // y0.b
            public void a(String str) {
            }

            @Override // y0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(String str, d dVar, u uVar) {
                LiveEventBus.get("update_userinfo").post(Boolean.TRUE);
            }
        }

        public c(String str) {
            this.a = str;
        }

        public static /* synthetic */ boolean a(t tVar) {
            return tVar.a().intValue() == 12;
        }

        @Override // y0.a
        public void b(String str, d dVar) {
            try {
                r rVar = (r) g.d(dVar.b().replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, "{}"), r.class);
                if (rVar != null) {
                    if (rVar.a().intValue() != -1 && rVar.a().intValue() != Integer.parseInt(this.a)) {
                        i.a().d("ispId", String.valueOf(rVar.b()));
                        i.a().d("accId", String.valueOf(rVar.a()));
                    }
                    j.c().f("授权成功");
                    t tVarOrElse = App.get().getPointRuleInfoBean() != null ? App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: k0.f
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return WXPayEntryActivity.c.a((t) obj);
                        }
                    }).findFirst().orElse(null) : null;
                    if (tVarOrElse != null) {
                        z0.h.b(new a(), rVar.b(), rVar.a(), 1, 12, tVarOrElse.b());
                    }
                    Dialog dialog = WXPayEntryActivity.this.b;
                    if (dialog != null) {
                        dialog.cancel();
                    }
                    WXPayEntryActivity.this.o();
                    WXPayEntryActivity.this.n();
                }
                WXPayEntryActivity.this.q();
            } catch (Exception unused) {
                WXPayEntryActivity.this.k("获取openId失败，请稍后再试");
            }
        }

        @Override // y0.a
        public void a(String str) {
            WXPayEntryActivity.this.k("获取openId失败：" + str);
        }
    }

    public static /* synthetic */ void a(WXPayEntryActivity wXPayEntryActivity) {
        wXPayEntryActivity.getClass();
        try {
            t tVarOrElse = App.get().getPointRuleInfoBean() != null ? App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: k0.e
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return WXPayEntryActivity.b((t) obj);
                }
            }).findFirst().orElse(null) : null;
            if (tVarOrElse != null) {
                z0.h.b(wXPayEntryActivity.new a(), Integer.valueOf(Integer.parseInt(App.get().getIspId())), Integer.valueOf(Integer.parseInt(App.get().getAccId())), 1, 17, tVarOrElse.b());
            } else {
                wXPayEntryActivity.o();
            }
        } catch (Exception e2) {
            h.a().c("handlePaySuccessAfterFinish error: " + e2.getMessage());
            wXPayEntryActivity.o();
        }
    }

    public static /* synthetic */ boolean b(t tVar) {
        return tVar.a().intValue() == 17;
    }

    private void g(String str) {
        p(str);
    }

    private void h(SendAuth.Resp resp) {
        int i = resp.errCode;
        if (i == -4 || i == -2) {
            LiveEventBus.get("login_wx").post(Boolean.FALSE);
            q();
        } else {
            if (i != 0) {
                q();
                return;
            }
            if (this.b == null) {
                Dialog dialog = new Dialog(this);
                this.b = dialog;
                dialog.setContentView(f.f105bv);
                this.b.setCancelable(false);
            }
            this.b.show();
            g(resp.code);
        }
    }

    private void i(PayResp payResp) {
        h.a().c("Wx handlePayResp: " + payResp.errCode);
        int i = payResp.errCode;
        if (i == -4) {
            j.c().f("支付被拒绝");
            q();
            return;
        }
        if (i == -2) {
            j.c().f("用户取消支付");
            q();
        } else if (i != 0) {
            j.c().f("支付失败");
            q();
        } else {
            j.c().f("支付成功");
            q();
            j();
        }
    }

    private void j() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: k0.d
            @Override // java.lang.Runnable
            public final void run() {
                WXPayEntryActivity.a(this.b);
            }
        }, 150L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        Dialog dialog = this.b;
        if (dialog != null && dialog.isShowing()) {
            this.b.cancel();
        }
        j.c().f(str);
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        LiveEventBus.get("update_SYSPARAM", Boolean.TYPE).post(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        try {
            String strB = i.a().b("ispId");
            String strB2 = i.a().b("accId");
            if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strB2)) {
                z0.b.i(strB, strB2, new b());
            }
        } catch (Exception e2) {
            h.a().c("refreshUserInfo error: " + e2.getMessage());
        }
    }

    private void p(String str) {
        if (TextUtils.isEmpty(str)) {
            j.c().f("微信授权失败：code为空");
            Dialog dialog = this.b;
            if (dialog != null) {
                dialog.cancel();
            }
            q();
            return;
        }
        try {
            String strU = w0.a.q().u();
            String strB = i.a().b("ispId");
            String strB2 = i.a().b("accId");
            w0.a.q().ah(e + "/getOpenIdByCode", "").h(cl.g, str).h("appid", App.APP_ID).g("accTel", Long.parseLong(strU)).f("ispId", Integer.parseInt(strB)).f("accId", Integer.parseInt(strB2)).ad(new c(strB2));
        } catch (Exception e2) {
            k("请求异常：" + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.d || isDestroyed()) {
            return;
        }
        this.d = true;
        overridePendingTransition(0, 0);
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        h.a().c("Wx onCreate");
        super.onCreate(bundle);
        try {
            App.get();
            App.mWXApi.handleIntent(getIntent(), this);
        } catch (Exception e2) {
            h.a().c("handleIntent error: " + e2.getMessage());
            q();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.b;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.b.dismiss();
        this.b = null;
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        try {
            App.get();
            App.mWXApi.handleIntent(intent, this);
        } catch (Exception e2) {
            h.a().c("onNewIntent error: " + e2.getMessage());
            q();
        }
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
        h.a().c(baseReq.toString());
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        h.a().c("Wx onResp, errCode: " + baseResp.errCode);
        if (baseResp instanceof PayResp) {
            h.a().c("Wx PayResp");
            i((PayResp) baseResp);
            return;
        }
        if (baseResp instanceof SendAuth.Resp) {
            h((SendAuth.Resp) baseResp);
            return;
        }
        if (baseResp.getType() != 26) {
            q();
            return;
        }
        String str = ((WXOpenBusinessView.Resp) baseResp).extMsg;
        if (str == null || !str.contains("success")) {
            j.c().f("提现失败");
        } else {
            j.c().f("提现成功");
        }
        q();
    }
}
