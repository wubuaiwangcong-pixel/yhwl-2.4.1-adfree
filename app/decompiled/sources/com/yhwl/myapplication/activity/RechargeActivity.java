package com.yhwl.myapplication.activity;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.activity.RechargeActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import n0.e;
import u0.u;
import x0.aa;
import x0.ae;
import x0.aj;
import x0.w;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/member/recharge")
public class RechargeActivity extends BaseActivity {
    public b0.f L;
    public LinearLayout ab;
    public LinearLayout ac;
    public LinearLayout ae;
    public LinearLayout af;
    public Button ag;
    public TextView ah;
    public TextView ai;
    public TextView aj;
    public TextView ak;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public TextView f246am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public TextView f247an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public TextView f248ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public TextView f249ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public TextView f250aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public TextView f251ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public TextView f252as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public TextView f253at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public TextView f254au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public TextView f255av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public b0.e f256aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public w f257ax;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public String f245al = "0";

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public boolean f258ay = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/service/complaint");
        }
    }

    public class b implements y0.b {
        public b() {
        }

        @Override // y0.b
        public void a(String str) {
            Toast.makeText((Context) RechargeActivity.this, (CharSequence) ("获取数据失败：" + str), 0).show();
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, ae aeVar) {
            App.get().setUserinfoBean(aeVar);
            RechargeActivity.this.au(aeVar);
        }
    }

    public class c implements y0.b {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public class a implements y0.b {
            public a() {
            }

            @Override // y0.b
            public void a(String str) {
                ae userinfoBean = App.get().getUserinfoBean();
                if (TextUtils.isEmpty(userinfoBean != null ? userinfoBean.r() : null) || str.equals("微信未授权获取appId")) {
                    App.get().showAuthDialog(RechargeActivity.this);
                } else {
                    if (TextUtils.isEmpty(str)) {
                        str = "创建支付订单失败";
                    }
                    Toast.makeText((Context) RechargeActivity.this, (CharSequence) str, 0).show();
                }
                RechargeActivity.this.ag.setEnabled(true);
                RechargeActivity.this.ag.setText("立即充值");
            }

            @Override // y0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(String str, x0.d dVar, aj ajVar) {
                RechargeActivity.this.ag.setEnabled(true);
                RechargeActivity.this.ag.setText("立即充值");
                if (ajVar == null) {
                    Toast.makeText((Context) RechargeActivity.this, (CharSequence) "获取支付参数失败", 0).show();
                    return;
                }
                boolean zA = u.a(ajVar);
                q0.h.a().c(ajVar.toString());
                if (zA) {
                    return;
                }
                Toast.makeText((Context) RechargeActivity.this, (CharSequence) "发起支付失败", 0).show();
            }
        }

        public c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // y0.b
        public void a(String str) {
            RechargeActivity.this.ag.setEnabled(true);
            RechargeActivity.this.ag.setText("立即充值");
            if (TextUtils.isEmpty(str)) {
                str = "获取订单号失败";
            }
            Toast.makeText((Context) RechargeActivity.this, (CharSequence) str, 0).show();
        }

        @Override // y0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(String str, x0.d dVar, String str2) {
            if (!TextUtils.isEmpty(str2)) {
                RechargeActivity.this.ag.setText("正在创建订单...");
                z0.e.g(this.a, this.b, RechargeActivity.this.f245al, str2, new a());
            } else {
                RechargeActivity.this.ag.setEnabled(true);
                RechargeActivity.this.ag.setText("立即充值");
                Toast.makeText((Context) RechargeActivity.this, (CharSequence) "获取订单号失败", 0).show();
            }
        }
    }

    public class d implements Observer {
        public d() {
        }

        public void onChanged(Object obj) {
            RechargeActivity.this.loadData();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strValueOf = String.valueOf((int) (Double.parseDouble(RechargeActivity.this.f248ao.getText().toString().replace("元", "")) * 1000.0d));
            RechargeActivity rechargeActivity = RechargeActivity.this;
            rechargeActivity.as(rechargeActivity.ab, strValueOf);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strValueOf = String.valueOf((int) (Double.parseDouble(RechargeActivity.this.f250aq.getText().toString().replace("元", "")) * 1000.0d));
            RechargeActivity rechargeActivity = RechargeActivity.this;
            rechargeActivity.as(rechargeActivity.ac, strValueOf);
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strValueOf = String.valueOf((int) (Double.parseDouble(RechargeActivity.this.f252as.getText().toString().replace("元", "")) * 1000.0d));
            RechargeActivity rechargeActivity = RechargeActivity.this;
            rechargeActivity.as(rechargeActivity.ae, strValueOf);
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String strValueOf = String.valueOf((int) (Double.parseDouble(RechargeActivity.this.f254au.getText().toString().replace("元", "")) * 1000.0d));
            RechargeActivity rechargeActivity = RechargeActivity.this;
            rechargeActivity.as(rechargeActivity.af, strValueOf);
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(RechargeActivity.this.f245al) || "0".equals(RechargeActivity.this.f245al)) {
                Toast.makeText((Context) RechargeActivity.this, (CharSequence) "请选择充值金额", 0).show();
                return;
            }
            RechargeActivity.this.f258ay = true;
            RechargeActivity.this.ag.setEnabled(false);
            RechargeActivity.this.ag.setBackgroundResource(ao.d.x);
            RechargeActivity.this.at();
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/vip/recharge");
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RechargeActivity.this.f257ax == null) {
                App.get().start("/refund/func");
            } else {
                App.get().start("/refund/func", "data_json", u0.g.f(RechargeActivity.this.f257ax));
            }
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/web/show");
        }
    }

    public static /* synthetic */ void p(RechargeActivity rechargeActivity, w wVar) {
        rechargeActivity.f257ax = wVar;
        rechargeActivity.ai.setText("取消申请退款");
        rechargeActivity.ag.setEnabled(false);
        rechargeActivity.ag.setText("账户已锁定，请与管理员联系");
        rechargeActivity.ag.setBackgroundResource(ao.d.x);
    }

    public static /* synthetic */ void q(RechargeActivity rechargeActivity, n0.e eVar) {
        rechargeActivity.ai.setText("申请退款");
        rechargeActivity.ag.setEnabled(true);
        rechargeActivity.ag.setText("立即充值");
        rechargeActivity.ag.setBackgroundResource(ao.d.ad);
        rechargeActivity.f257ax = null;
    }

    public static /* synthetic */ void v(RechargeActivity rechargeActivity, aa aaVar) {
        rechargeActivity.getClass();
        App.get().setSysParaBean(aaVar);
        if (aaVar != null) {
            if (aaVar.d().intValue() == 1) {
                rechargeActivity.ai.setVisibility(0);
            } else {
                rechargeActivity.ai.setVisibility(8);
            }
        }
        rechargeActivity.loadData();
        r0.e.e();
    }

    public final void ao() {
        this.ab.setOnClickListener(new e());
        this.ac.setOnClickListener(new f());
        this.ae.setOnClickListener(new g());
        this.af.setOnClickListener(new h());
        this.ag.setOnClickListener(new i());
        this.ah.setOnClickListener(new j());
        this.ai.setOnClickListener(new k());
        this.aj.setOnClickListener(new l());
        this.ak.setOnClickListener(new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ap() {
        this.ab = (LinearLayout) findViewById(ao.e.D);
        this.ac = (LinearLayout) findViewById(ao.e.C);
        this.ae = (LinearLayout) findViewById(ao.e.E);
        this.af = (LinearLayout) findViewById(ao.e.F);
        this.ag = (Button) findViewById(ao.e.w);
        this.ah = (TextView) findViewById(ao.e.p3);
        this.ai = (TextView) findViewById(ao.e.K2);
        this.aj = (TextView) findViewById(ao.e.R2);
        this.ak = (TextView) findViewById(ao.e.V2);
        this.f246am = (TextView) findViewById(ao.e.s1);
        this.f247an = (TextView) findViewById(ao.e.a2);
        this.f248ao = (TextView) findViewById(ao.e.n1);
        this.f249ap = (TextView) findViewById(ao.e.W1);
        this.f250aq = (TextView) findViewById(ao.e.m1);
        this.f251ar = (TextView) findViewById(ao.e.V1);
        this.f252as = (TextView) findViewById(ao.e.o1);
        this.f253at = (TextView) findViewById(ao.e.X1);
        this.f254au = (TextView) findViewById(ao.e.p1);
        this.f255av = (TextView) findViewById(ao.e.Y1);
        r();
        ae userinfoBean = App.get().getUserinfoBean();
        if (userinfoBean == null) {
            q0.j.c().f("请切换底部导航栏刷新用户信息");
            finish();
            return;
        }
        if (userinfoBean.g().intValue() == 2) {
            this.ag.setEnabled(false);
            this.ag.setText("账户已销户");
            this.ag.setBackgroundResource(ao.d.x);
            LiveEventBus.get("login_auto").post(Boolean.TRUE);
            finish();
            return;
        }
        if (userinfoBean.g().intValue() == 0) {
            this.ag.setEnabled(false);
            this.ag.setText("账户已锁定，请与管理员联系");
            this.ag.setBackgroundResource(ao.d.x);
        }
    }

    public final void as(LinearLayout linearLayout, String str) {
        this.ab.setBackgroundResource(ao.d.ac);
        this.ac.setBackgroundResource(ao.d.ac);
        this.ae.setBackgroundResource(ao.d.ac);
        this.af.setBackgroundResource(ao.d.ac);
        linearLayout.setBackgroundResource(ao.d.ad);
        this.f245al = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void at() {
        ae userinfoBean = App.get().getUserinfoBean();
        if (userinfoBean == null) {
            Toast.makeText((Context) this, (CharSequence) "未获取到用户信息，请先登录", 0).show();
        }
        aa sysParaBean = App.get().getSysParaBean();
        if (sysParaBean == null) {
            q0.j.c().f("系统参数未加载，请先扫码绑定项目或重新加载App");
            finish();
            return;
        }
        switch (sysParaBean.j().intValue()) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
                String str = userinfoBean.k() + "";
                String str2 = userinfoBean.b() + "";
                this.ag.setEnabled(false);
                this.ag.setText("正在获取订单号...");
                z0.e.o(1, 1, new c(str, str2));
                break;
            case 1:
                q0.j.c().f("该项目只支持微信小程序使用");
                break;
            case 2:
                q0.j.c().f("该项目只支持支付宝小程序使用");
                break;
            default:
                q0.j.c().f("状态异常");
                break;
        }
    }

    public final void au(ae aeVar) {
        if (aeVar == null) {
            return;
        }
        String str = aeVar.d() + "";
        try {
            if (TextUtils.isEmpty(str) || "null".equalsIgnoreCase(str)) {
                this.f246am.setText("¥0.00");
            } else {
                this.f246am.setText(String.valueOf(Double.parseDouble(str) / 1000.0d));
            }
        } catch (NumberFormatException unused) {
            this.f246am.setText("¥0.00");
        }
        String str2 = aeVar.c() + "";
        try {
            if (TextUtils.isEmpty(str2) || "null".equalsIgnoreCase(str2)) {
                this.f247an.setText("赠送余额：¥0.00");
            } else {
                double d2 = Double.parseDouble(str2) / 1000.0d;
                this.f247an.setText("赠送余额：" + String.valueOf(d2));
            }
        } catch (NumberFormatException unused2) {
            this.f247an.setText("赠送余额：¥0.00");
        }
        aa sysParaBean = App.get().getSysParaBean();
        if (sysParaBean == null) {
            return;
        }
        String strI = sysParaBean.i();
        String strB = sysParaBean.b();
        if (TextUtils.isEmpty(strI) || "null".equalsIgnoreCase(strI)) {
            this.f248ao.setText("0.01元");
            this.f249ap.setText("赠送0元");
            this.f250aq.setText("50.00元");
            this.f251ar.setText("赠送0元");
            this.f252as.setText("100.00元");
            this.f253at.setText("赠送0元");
            this.f254au.setText("200.00元");
            this.f255av.setText("赠送0元");
            return;
        }
        String[] strArrSplit = strI.split(",");
        if (TextUtils.isEmpty(strB) || "null".equalsIgnoreCase(strB)) {
            strB = "0,0,0,0";
        }
        String[] strArrSplit2 = strB.split(",");
        if (strArrSplit.length > 0) {
            try {
                double d3 = Double.parseDouble(strArrSplit[0]) / 1000.0d;
                double d4 = strArrSplit2.length > 0 ? Double.parseDouble(strArrSplit2[0]) / 1000.0d : 0.0d;
                this.f248ao.setText(String.format("%.2f元", Double.valueOf(d3)));
                this.f249ap.setText(String.format("赠送%.2f元", Double.valueOf(d4)));
            } catch (NumberFormatException unused3) {
                this.f248ao.setText("0.01元");
                this.f249ap.setText("赠送0元");
            }
        } else {
            this.f248ao.setText("0.01元");
            this.f249ap.setText("赠送0元");
        }
        if (strArrSplit.length > 1) {
            try {
                double d5 = Double.parseDouble(strArrSplit[1]) / 1000.0d;
                double d6 = strArrSplit2.length > 1 ? Double.parseDouble(strArrSplit2[1]) / 1000.0d : 0.0d;
                this.f250aq.setText(String.format("%.2f元", Double.valueOf(d5)));
                this.f251ar.setText(String.format("赠送%.2f元", Double.valueOf(d6)));
            } catch (NumberFormatException unused4) {
                this.f250aq.setText("50.00元");
                this.f251ar.setText("赠送0元");
            }
        } else {
            this.f250aq.setText("50.00元");
            this.f251ar.setText("赠送0元");
        }
        if (strArrSplit.length > 2) {
            try {
                double d7 = Double.parseDouble(strArrSplit[2]) / 1000.0d;
                double d8 = strArrSplit2.length > 2 ? Double.parseDouble(strArrSplit2[2]) / 1000.0d : 0.0d;
                this.f252as.setText(String.format("%.2f元", Double.valueOf(d7)));
                this.f253at.setText(String.format("赠送%.2f元", Double.valueOf(d8)));
            } catch (NumberFormatException unused5) {
                this.f252as.setText("100.00元");
                this.f253at.setText("赠送0元");
            }
        } else {
            this.f252as.setText("100.00元");
            this.f253at.setText("赠送0元");
        }
        if (strArrSplit.length <= 3) {
            this.f254au.setText("200.00元");
            this.f255av.setText("赠送0元");
            return;
        }
        try {
            double d9 = Double.parseDouble(strArrSplit[3]) / 1000.0d;
            double d10 = strArrSplit2.length > 3 ? Double.parseDouble(strArrSplit2[3]) / 1000.0d : 0.0d;
            this.f254au.setText(String.format("%.2f元", Double.valueOf(d9)));
            this.f255av.setText(String.format("赠送%.2f元", Double.valueOf(d10)));
        } catch (NumberFormatException unused6) {
            this.f254au.setText("200.00元");
            this.f255av.setText("赠送0元");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.f256aw = j(b0.e.class);
        this.L = j(b0.f.class);
        this.f256aw.h();
        r0.e.m(this, "正在加载数据...");
        this.L.ad();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.t);
        ap();
    }

    public final void loadData() {
        ae userinfoBean = App.get().getUserinfoBean();
        if (userinfoBean != null) {
            au(userinfoBean);
        }
        z0.b.i(q0.i.a().b("ispId"), q0.i.a().b("accId"), new b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        ao();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f256aw.j().observe(this, new Observer() { // from class: bq.a
            public final void onChanged(Object obj) {
                RechargeActivity.p(this.a, (w) obj);
            }
        });
        this.f256aw.a().observe(this, new Observer() { // from class: bq.b
            public final void onChanged(Object obj) {
                RechargeActivity.q(this.a, (e) obj);
            }
        });
        this.L.ae().observe(this, new Observer() { // from class: ap.d
            public final void onChanged(Object obj) {
                RechargeActivity.v(this.a, (aa) obj);
            }
        });
        LiveEventBus.get("balance_change").observe(this, new d());
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        this.f256aw.h();
        if (this.f258ay) {
            this.f258ay = false;
            this.ag.setEnabled(true);
            this.ag.setBackgroundResource(ao.d.w);
        }
    }
}
