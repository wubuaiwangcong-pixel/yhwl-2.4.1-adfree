package com.yhwl.myapplication.main.activity.waterheater;

import android.os.Handler;
import android.os.Looper;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.gridlayout.widget.GridLayout;
import androidx.lifecycle.Observer;
import b0.f;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.main.activity.waterheater.OCTDeviceActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseDeviceActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.Predicate;
import q0.j;
import r0.e;
import x0.ae;
import x0.an;
import x0.aq;
import x0.ar;
import x0.d;
import x0.g;
import x0.h;
import x0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class OCTDeviceActivity extends BaseDeviceActivity {
    public AppCompatTextView aj;
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f553al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f554am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f555an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public AppCompatTextView f556ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public AppCompatTextView f557ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public AppCompatTextView f558aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public AppCompatTextView f559ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public AppCompatTextView f560as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public AppCompatTextView f561at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public LinearLayoutCompat f562au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public GridLayout f563av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public AppCompatTextView f564aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public AppCompatTextView f565ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public AppCompatTextView f566ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public LinearLayoutCompat f567az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public LinearLayoutCompat f568ba;
    public LinearLayoutCompat bb;
    public LinearLayoutCompat bc;
    public LinearLayoutCompat bd;
    public RelativeLayout be;
    public AppCompatButton bf;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public AppCompatButton f569bg;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public AppCompatButton f570bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public b0.b f571bi;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public bt.b f572bj;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public f f573bk;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public ae f574bl;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public ar f575bm;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public an f576bn;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public g f577bo;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public h f578bp;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public aq f579bq = null;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public Boolean f580br = Boolean.FALSE;

    /* JADX INFO: renamed from: bs, reason: collision with root package name */
    public String f581bs = "";

    /* JADX INFO: renamed from: bt, reason: collision with root package name */
    public int f582bt = -1;

    /* JADX INFO: renamed from: bu, reason: collision with root package name */
    public Integer f583bu = 0;

    /* JADX INFO: renamed from: bv, reason: collision with root package name */
    public int f584bv = 0;

    /* JADX INFO: renamed from: bw, reason: collision with root package name */
    public boolean f585bw = false;

    /* JADX INFO: renamed from: bx, reason: collision with root package name */
    public Integer f586bx = 0;

    /* JADX INFO: renamed from: bz, reason: collision with root package name */
    public Integer f587bz = 0;
    public String A = null;
    public boolean B = false;
    public String[] C = new String[0];
    public boolean D = false;
    public String E = "";

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OCTDeviceActivity.this.finish();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OCTDeviceActivity.this.finish();
        }
    }

    public static /* synthetic */ void aa(OCTDeviceActivity oCTDeviceActivity, Boolean bool) {
        oCTDeviceActivity.getClass();
        oCTDeviceActivity.f574bl = App.get().getUserinfoBean();
        oCTDeviceActivity.at();
        oCTDeviceActivity.au();
    }

    public static /* synthetic */ void q(OCTDeviceActivity oCTDeviceActivity, ae aeVar) {
        oCTDeviceActivity.f574bl = aeVar;
        App.get().setUserinfoBean(aeVar);
        e.e();
        if (aeVar.d().intValue() < 0) {
            oCTDeviceActivity.f569bg.setText("去支付");
        } else {
            oCTDeviceActivity.f569bg.setText("确认");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(OCTDeviceActivity oCTDeviceActivity, String str) {
        ar arVar = oCTDeviceActivity.f575bm;
        if (arVar == null) {
            j.c().f("设备异常，请重试");
            oCTDeviceActivity.finish();
        } else if (arVar.f().equals(oCTDeviceActivity.f574bl.b().toString())) {
            oCTDeviceActivity.f571bi.at(oCTDeviceActivity.f575bm.b(), String.valueOf(oCTDeviceActivity.f574bl.k()), oCTDeviceActivity.f575bm.a(), oCTDeviceActivity.f581bs);
            oCTDeviceActivity.f572bj.f(oCTDeviceActivity.f574bl.k(), oCTDeviceActivity.f574bl.b(), 0, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bx.g
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return OCTDeviceActivity.w((x0.t) obj);
                }
            }).findFirst().get().b());
            u0.a.j(oCTDeviceActivity, "设备状态异常", "已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", oCTDeviceActivity.new a());
        }
    }

    public static /* synthetic */ boolean w(t tVar) {
        return tVar.a().intValue() == 18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x(OCTDeviceActivity oCTDeviceActivity, n0.e eVar) {
        oCTDeviceActivity.getClass();
        e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(oCTDeviceActivity, "操作异常", eVar.b(), oCTDeviceActivity.new b());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            oCTDeviceActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            oCTDeviceActivity.finish();
        }
    }

    public static /* synthetic */ void y(final OCTDeviceActivity oCTDeviceActivity, d dVar) {
        oCTDeviceActivity.f580br = Boolean.TRUE;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bx.f
            @Override // java.lang.Runnable
            public final void run() {
                OCTDeviceActivity.z(this.b);
            }
        }, 4000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void z(OCTDeviceActivity oCTDeviceActivity) {
        if (oCTDeviceActivity.f575bm != null) {
            oCTDeviceActivity.f571bi.ai(String.valueOf(oCTDeviceActivity.f574bl.k()), oCTDeviceActivity.f575bm.b());
        } else {
            j.c().f("设备异常，请重试");
            oCTDeviceActivity.finish();
        }
    }

    public abstract void at();

    public void au() {
        an anVar = this.f576bn;
        if (anVar == null || this.f574bl == null) {
            return;
        }
        try {
            String[] strArrSplit = anVar.k().split(",");
            int i = this.f584bv;
            if (i < strArrSplit.length) {
                BigDecimal bigDecimal = new BigDecimal(strArrSplit[i]);
                BigDecimal bigDecimal2 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
                BigDecimal bigDecimalAdd = new BigDecimal(this.f574bl.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.f574bl.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f553al.setText("-" + String.format("%.3f", bigDecimalDivide) + "元");
                    this.f554am.setText("0元");
                    this.bf.setText("使用设备");
                    return;
                }
                BigDecimal bigDecimalSubtract = bigDecimalDivide.subtract(bigDecimalAdd);
                q0.h.a().c("fPrice - fBalance - fGiveBalance:" + bigDecimalSubtract.toPlainString());
                this.f553al.setText(String.format("-%.3f元", bigDecimalAdd));
                AppCompatTextView appCompatTextView = this.f554am;
                StringBuilder sb = new StringBuilder();
                RoundingMode roundingMode2 = RoundingMode.DOWN;
                sb.append(bigDecimalSubtract.setScale(3, roundingMode2));
                sb.append("元");
                appCompatTextView.setText(sb.toString());
                this.bf.setText("支付 ￥" + bigDecimalSubtract.setScale(3, roundingMode2));
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.f576bn = u0.t.a(this.E) ? new an() : (an) u0.g.d(this.E, an.class);
        this.f574bl = App.get().getUserinfoBean();
        this.f571bi = j(b0.b.class);
        this.f573bk = j(f.class);
        this.f572bj = j(bt.b.class);
        this.f582bt = -1;
        super.initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.o);
        r();
        this.aj = findViewById(ao.e.f3);
        this.ak = findViewById(ao.e.X2);
        this.f555an = findViewById(ao.e.z2);
        this.f565ax = findViewById(ao.e.J1);
        this.f566ay = findViewById(ao.e.P1);
        this.f564aw = findViewById(ao.e.O1);
        this.f558aq = findViewById(ao.e.N2);
        this.be = (RelativeLayout) findViewById(ao.e.A);
        this.f559ar = findViewById(ao.e.r1);
        this.f553al = findViewById(ao.e.G2);
        this.f554am = findViewById(ao.e.h1);
        this.f556ao = findViewById(ao.e.D1);
        this.f557ap = findViewById(ao.e.D2);
        this.f559ar = findViewById(ao.e.r1);
        this.f560as = findViewById(ao.e.F2);
        this.f561at = findViewById(ao.e.E2);
        this.bf = findViewById(ao.e.t);
        this.f569bg = findViewById(ao.e.q);
        this.f570bh = findViewById(ao.e.ab);
        this.bb = findViewById(ao.e.f16a0);
        this.f562au = findViewById(ao.e.d0);
        this.f563av = findViewById(ao.e.c0);
        this.f567az = findViewById(ao.e.Z);
        this.bd = findViewById(ao.e.f33b0);
        this.f568ba = findViewById(ao.e.P);
        this.bc = findViewById(ao.e.O);
        this.bf.setEnabled(false);
        this.bf.setBackgroundResource(ao.d.x);
        e.m(this, "正在加载设备信息");
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f573bk.ai().observe(this, new Observer() { // from class: bx.a
            public final void onChanged(Object obj) {
                OCTDeviceActivity.q(this.a, (x0.ae) obj);
            }
        });
        this.f571bi.ak().observe(this, new Observer() { // from class: bx.b
            public final void onChanged(Object obj) {
                OCTDeviceActivity.y(this.a, (x0.d) obj);
            }
        });
        this.f571bi.aa().observe(this, new Observer() { // from class: bx.c
            public final void onChanged(Object obj) {
                OCTDeviceActivity.v(this.a, (String) obj);
            }
        });
        this.f571bi.a().observe(this, new Observer() { // from class: bx.d
            public final void onChanged(Object obj) {
                OCTDeviceActivity.x(this.a, (n0.e) obj);
            }
        });
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bx.e
            public final void onChanged(Object obj) {
                OCTDeviceActivity.aa(this.a, (Boolean) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        super.onDestroy();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.D) {
            this.D = false;
            this.bf.setEnabled(true);
            this.bf.setBackgroundResource(ao.d.w);
        }
    }
}
