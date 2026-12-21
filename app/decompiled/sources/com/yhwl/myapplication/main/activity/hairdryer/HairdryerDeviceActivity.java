package com.yhwl.myapplication.main.activity.hairdryer;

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
import com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseDeviceActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.Predicate;
import n0.e;
import q0.j;
import x0.ae;
import x0.an;
import x0.aq;
import x0.ar;
import x0.d;
import x0.g;
import x0.h;
import x0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class HairdryerDeviceActivity extends BaseDeviceActivity {
    public AppCompatTextView aj;
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f518al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f519am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f520an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public AppCompatTextView f521ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public AppCompatTextView f522ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public AppCompatTextView f523aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public AppCompatTextView f524ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public AppCompatTextView f525as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public AppCompatTextView f526at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public LinearLayoutCompat f527au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public GridLayout f528av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public AppCompatTextView f529aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public AppCompatTextView f530ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public AppCompatTextView f531ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public LinearLayoutCompat f532az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public LinearLayoutCompat f533ba;
    public LinearLayoutCompat bb;
    public LinearLayoutCompat bc;
    public LinearLayoutCompat bd;
    public RelativeLayout be;
    public AppCompatButton bf;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public AppCompatButton f534bg;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public AppCompatButton f535bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public b0.b f536bi;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public bt.b f537bj;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public f f538bk;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public ae f539bl;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public ar f540bm;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public an f541bn;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public g f542bo;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public h f543bp;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public aq f544bq = null;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public Boolean f545br = Boolean.FALSE;

    /* JADX INFO: renamed from: bs, reason: collision with root package name */
    public String f546bs = "";

    /* JADX INFO: renamed from: bt, reason: collision with root package name */
    public int f547bt = -1;

    /* JADX INFO: renamed from: bu, reason: collision with root package name */
    public Integer f548bu = 0;

    /* JADX INFO: renamed from: bv, reason: collision with root package name */
    public int f549bv = 0;

    /* JADX INFO: renamed from: bw, reason: collision with root package name */
    public boolean f550bw = false;

    /* JADX INFO: renamed from: bx, reason: collision with root package name */
    public Integer f551bx = 0;

    /* JADX INFO: renamed from: bz, reason: collision with root package name */
    public Integer f552bz = 0;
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
            HairdryerDeviceActivity.this.finish();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HairdryerDeviceActivity.this.finish();
        }
    }

    public static /* synthetic */ boolean aa(t tVar) {
        return tVar.a().intValue() == 18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(HairdryerDeviceActivity hairdryerDeviceActivity, e eVar) {
        hairdryerDeviceActivity.getClass();
        r0.e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(hairdryerDeviceActivity, "操作异常", eVar.b(), hairdryerDeviceActivity.new b());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            hairdryerDeviceActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            hairdryerDeviceActivity.finish();
        }
    }

    public static /* synthetic */ void v(final HairdryerDeviceActivity hairdryerDeviceActivity, d dVar) {
        hairdryerDeviceActivity.f545br = Boolean.TRUE;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bw.g
            @Override // java.lang.Runnable
            public final void run() {
                HairdryerDeviceActivity hairdryerDeviceActivity2 = this.b;
                hairdryerDeviceActivity2.f536bi.ai(String.valueOf(hairdryerDeviceActivity2.f539bl.k()), hairdryerDeviceActivity2.f540bm.b());
            }
        }, 4000L);
    }

    public static /* synthetic */ void w(HairdryerDeviceActivity hairdryerDeviceActivity, Boolean bool) {
        hairdryerDeviceActivity.getClass();
        hairdryerDeviceActivity.f539bl = App.get().getUserinfoBean();
        hairdryerDeviceActivity.at();
        hairdryerDeviceActivity.au();
    }

    public static /* synthetic */ void x(HairdryerDeviceActivity hairdryerDeviceActivity, String str) {
        if (hairdryerDeviceActivity.f540bm.f().equals(hairdryerDeviceActivity.f539bl.b().toString())) {
            hairdryerDeviceActivity.f536bi.at(hairdryerDeviceActivity.f540bm.b(), String.valueOf(hairdryerDeviceActivity.f539bl.k()), hairdryerDeviceActivity.f540bm.a(), hairdryerDeviceActivity.f546bs);
            hairdryerDeviceActivity.f537bj.f(hairdryerDeviceActivity.f539bl.k(), hairdryerDeviceActivity.f539bl.b(), 0, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bw.f
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return HairdryerDeviceActivity.aa((x0.t) obj);
                }
            }).findFirst().get().b());
            u0.a.j(hairdryerDeviceActivity, "设备状态异常", "已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", hairdryerDeviceActivity.new a());
        }
    }

    public static /* synthetic */ void y(HairdryerDeviceActivity hairdryerDeviceActivity, ae aeVar) {
        hairdryerDeviceActivity.f539bl = aeVar;
        App.get().setUserinfoBean(aeVar);
        r0.e.e();
        if (aeVar.d().intValue() < 0) {
            hairdryerDeviceActivity.f534bg.setText("去支付");
        } else {
            hairdryerDeviceActivity.f534bg.setText("确认");
        }
    }

    public abstract void at();

    public void au() {
        an anVar = this.f541bn;
        if (anVar == null || this.f539bl == null) {
            return;
        }
        try {
            String[] strArrSplit = anVar.k().split(",");
            int i = this.f549bv;
            if (i < strArrSplit.length) {
                BigDecimal bigDecimal = new BigDecimal(strArrSplit[i]);
                BigDecimal bigDecimal2 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
                BigDecimal bigDecimalAdd = new BigDecimal(this.f539bl.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.f539bl.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f518al.setText("-" + String.format("%.3f", bigDecimalDivide) + "元");
                    this.f519am.setText("0元");
                    this.bf.setText("使用设备");
                    return;
                }
                BigDecimal bigDecimalSubtract = bigDecimalDivide.subtract(bigDecimalAdd);
                q0.h.a().c("fPrice - fBalance - fGiveBalance:" + bigDecimalSubtract.toPlainString());
                this.f518al.setText(String.format("-%.3f元", bigDecimalAdd));
                AppCompatTextView appCompatTextView = this.f519am;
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
        r();
        this.f541bn = u0.t.a(this.E) ? new an() : (an) u0.g.d(this.E, an.class);
        this.f539bl = App.get().getUserinfoBean();
        this.f536bi = j(b0.b.class);
        this.f538bk = j(f.class);
        this.f537bj = j(bt.b.class);
        this.f547bt = -1;
        super.initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.c);
        this.aj = findViewById(ao.e.f3);
        this.ak = findViewById(ao.e.X2);
        this.f520an = findViewById(ao.e.z2);
        this.f530ax = findViewById(ao.e.J1);
        this.f531ay = findViewById(ao.e.P1);
        this.f529aw = findViewById(ao.e.O1);
        this.f523aq = findViewById(ao.e.N2);
        this.be = (RelativeLayout) findViewById(ao.e.A);
        this.f524ar = findViewById(ao.e.r1);
        this.f518al = findViewById(ao.e.G2);
        this.f519am = findViewById(ao.e.h1);
        this.f521ao = findViewById(ao.e.D1);
        this.f522ap = findViewById(ao.e.D2);
        this.f524ar = findViewById(ao.e.r1);
        this.f525as = findViewById(ao.e.F2);
        this.f526at = findViewById(ao.e.E2);
        this.bf = findViewById(ao.e.t);
        this.f534bg = findViewById(ao.e.q);
        this.f535bh = findViewById(ao.e.ab);
        this.bb = findViewById(ao.e.f16a0);
        this.f527au = findViewById(ao.e.d0);
        this.f528av = findViewById(ao.e.c0);
        this.f532az = findViewById(ao.e.Z);
        this.bd = findViewById(ao.e.f33b0);
        this.f533ba = findViewById(ao.e.P);
        this.bc = findViewById(ao.e.O);
        this.bf.setEnabled(false);
        this.bf.setBackgroundResource(ao.d.x);
        r0.e.m(this, "正在加载设备信息");
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f538bk.ai().observe(this, new Observer() { // from class: bw.a
            public final void onChanged(Object obj) {
                HairdryerDeviceActivity.y(this.a, (ae) obj);
            }
        });
        this.f536bi.ak().observe(this, new Observer() { // from class: bw.b
            public final void onChanged(Object obj) {
                HairdryerDeviceActivity.v(this.a, (x0.d) obj);
            }
        });
        this.f536bi.aa().observe(this, new Observer() { // from class: bw.c
            public final void onChanged(Object obj) {
                HairdryerDeviceActivity.x(this.a, (String) obj);
            }
        });
        this.f536bi.a().observe(this, new Observer() { // from class: bw.d
            public final void onChanged(Object obj) {
                HairdryerDeviceActivity.q(this.a, (n0.e) obj);
            }
        });
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bw.e
            public final void onChanged(Object obj) {
                HairdryerDeviceActivity.w(this.a, (Boolean) obj);
            }
        });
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
