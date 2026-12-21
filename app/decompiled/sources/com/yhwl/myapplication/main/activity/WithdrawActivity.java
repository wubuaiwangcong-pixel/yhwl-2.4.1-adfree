package com.yhwl.myapplication.main.activity;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import b0.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessView;
import com.yhwl.myapplication.main.activity.WithdrawActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.net.URLEncoder;
import n0.e;
import q0.j;
import x0.ae;
import x0.al;
import x0.am;
import x0.as;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/user/withdraw")
public class WithdrawActivity extends BaseActivity {
    public AppCompatTextView ab;
    public AppCompatTextView ac;
    public AppCompatTextView ae;
    public f af;
    public ae ag;
    public al ah = null;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/user/withdrawrecord");
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!App.get().isWechatAuth()) {
                App.get().showAuthDialog(WithdrawActivity.this);
            } else if (WithdrawActivity.this.ag.a().intValue() < 10) {
                j.c().f("广告金至少0.1元起提现");
            } else {
                WithdrawActivity.this.ae.setEnabled(false);
                WithdrawActivity.this.af.m(WithdrawActivity.this.ag.a().toString());
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WithdrawActivity.this.ac.setText("0.0");
            WithdrawActivity.this.af.ah();
            if (App.mWXApi.getWXAppSupportAPI() >= 671100211) {
                WXOpenBusinessView.Req req = new WXOpenBusinessView.Req();
                req.businessType = "requestMerchantTransfer";
                req.query = "mchId=1480491832&appId=wxb1f6442072354049&package=" + URLEncoder.encode(WithdrawActivity.this.ah.b());
                App.mWXApi.sendReq(req);
            } else {
                j.c().f("您微信的版本过低，请升级到新版的微信");
            }
            WithdrawActivity.this.ae.setEnabled(true);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WithdrawActivity.this.af.n(WithdrawActivity.this.ag.r(), WithdrawActivity.this.ah.a());
        }
    }

    public static /* synthetic */ void p(ae aeVar) {
        App.get().setUserinfoBean(aeVar);
        LiveEventBus.get("get_userinfo_ok", Boolean.TYPE).post(Boolean.TRUE);
    }

    public static /* synthetic */ void q(WithdrawActivity withdrawActivity, al alVar) {
        withdrawActivity.ac.setText("0.0");
        withdrawActivity.af.ah();
        if (App.mWXApi.getWXAppSupportAPI() >= 671100211) {
            withdrawActivity.ah = alVar;
            WXOpenBusinessView.Req req = new WXOpenBusinessView.Req();
            req.businessType = "requestMerchantTransfer";
            req.query = "mchId=1480491832&appId=wxb1f6442072354049&package=" + URLEncoder.encode(alVar.b());
            App.mWXApi.sendReq(req);
        } else {
            j.c().f("您微信的版本过低，请升级到新版的微信");
        }
        withdrawActivity.ae.setEnabled(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(WithdrawActivity withdrawActivity, as asVar) {
        withdrawActivity.getClass();
        if (asVar.a().equals("WAIT_USER_CONFIRM")) {
            u0.a.h(withdrawActivity, "检查到提现请求未被确认，是否继续前往提现", withdrawActivity.new c(), withdrawActivity.new d());
        }
    }

    public static /* synthetic */ void w(am amVar) {
        if (amVar.a().intValue() != 0) {
            j.c().f("提现取消失败");
        } else {
            j.c().f("提现取消成功，可以再次提交申请");
            LiveEventBus.get("update_userinfo").post(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void x(WithdrawActivity withdrawActivity, e eVar) {
        withdrawActivity.getClass();
        j.c().f(eVar.b());
        withdrawActivity.ae.setEnabled(true);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.ag = App.get().getUserinfoBean();
        this.ac.setText((((double) this.ag.a().intValue()) / 100.0d) + "");
        r();
        this.af = j(f.class);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.ak);
        this.ab = findViewById(ao.e.H1);
        this.ac = findViewById(ao.e.j1);
        this.ae = findViewById(ao.e.r3);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ab.setOnClickListener(new a());
        this.ae.setOnClickListener(new b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.af.v().observe(this, new Observer() { // from class: bu.bf
            public final void onChanged(Object obj) {
                WithdrawActivity.q(this.a, (x0.al) obj);
            }
        });
        this.af.ai().observe(this, new Observer() { // from class: bu.bg
            public final void onChanged(Object obj) {
                WithdrawActivity.p((x0.ae) obj);
            }
        });
        this.af.aj().observe(this, new Observer() { // from class: bu.bh
            public final void onChanged(Object obj) {
                WithdrawActivity.v(this.a, (x0.as) obj);
            }
        });
        this.af.a().observe(this, new Observer() { // from class: bu.bi
            public final void onChanged(Object obj) {
                WithdrawActivity.x(this.a, (n0.e) obj);
            }
        });
        this.af.u().observe(this, new Observer() { // from class: bu.bj
            public final void onChanged(Object obj) {
                WithdrawActivity.w((x0.am) obj);
            }
        });
    }

    public void onNewIntent(Intent intent) {
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestart() {
        super/*android.app.Activity*/.onRestart();
        al alVar = this.ah;
        if (alVar != null) {
            this.af.o(alVar.a());
        }
    }
}
