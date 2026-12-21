package com.yhwl.myapplication.main.activity;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.TextViewCompat;
import androidx.gridlayout.widget.GridLayout;
import androidx.lifecycle.Observer;
import ao.d;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.main.activity.XiYiDeviceActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseDeviceActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.function.Predicate;
import q0.j;
import r0.e;
import u0.g;
import u0.n;
import u0.r;
import x0.ae;
import x0.an;
import x0.ap;
import x0.aq;
import x0.ar;
import x0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/detailxiyi")
public class XiYiDeviceActivity extends BaseDeviceActivity {
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f318al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f319am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f320an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public AppCompatTextView f321ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public AppCompatTextView f322ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public AppCompatTextView f323aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public AppCompatTextView f324ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public LinearLayoutCompat f325as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public LinearLayoutCompat f326at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public LinearLayoutCompat f327au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public GridLayout f328av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public AppCompatTextView f329aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public AppCompatButton f330ax;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public an f333ba;
    public ar bb;
    public ae bc;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public b0.b f335bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public bt.b f336bi;
    public String aj = "";

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public String[] f331ay = new String[0];
    public int[] L = new int[0];

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public aq f332az = null;
    public boolean bd = false;
    public int be = -1;
    public Integer bf = 0;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public Integer f334bg = 0;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public int f337bj = -1;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public String f338bk = null;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public boolean f339bl = false;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public boolean f340bm = false;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public boolean f341bn = false;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public String f342bo = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (XiYiDeviceActivity.this.be < 0) {
                j.c().f("请先选择价格");
                return;
            }
            XiYiDeviceActivity xiYiDeviceActivity = XiYiDeviceActivity.this;
            if (xiYiDeviceActivity.bb == null) {
                j.c().f("设备状态加载中，请稍候");
                return;
            }
            xiYiDeviceActivity.f341bn = true;
            XiYiDeviceActivity.this.f330ax.setEnabled(false);
            XiYiDeviceActivity.this.f330ax.setBackgroundResource(d.x);
            String[] strArrSplit = XiYiDeviceActivity.this.f333ba.k().split(",");
            String str = (XiYiDeviceActivity.this.be < 0 || XiYiDeviceActivity.this.be >= strArrSplit.length) ? "1000" : strArrSplit[XiYiDeviceActivity.this.be];
            int iIntValue = XiYiDeviceActivity.this.bc.d().intValue();
            int iIntValue2 = XiYiDeviceActivity.this.bc.c().intValue();
            int i = Integer.parseInt(str);
            XiYiDeviceActivity.this.bf = Integer.valueOf(i);
            if (iIntValue + iIntValue2 >= i) {
                XiYiDeviceActivity xiYiDeviceActivity2 = XiYiDeviceActivity.this;
                xiYiDeviceActivity2.f338bk = xiYiDeviceActivity2.bb.h() == null ? r.a() : XiYiDeviceActivity.this.bb.h();
                XiYiDeviceActivity.this.f330ax.setEnabled(false);
                XiYiDeviceActivity.this.f340bm = true;
                XiYiDeviceActivity xiYiDeviceActivity3 = XiYiDeviceActivity.this;
                xiYiDeviceActivity3.f335bh.ai(xiYiDeviceActivity3.f333ba.g(), XiYiDeviceActivity.this.f333ba.b());
                return;
            }
            XiYiDeviceActivity xiYiDeviceActivity4 = XiYiDeviceActivity.this;
            xiYiDeviceActivity4.f334bg = xiYiDeviceActivity4.u(Integer.valueOf((i - iIntValue) - iIntValue2));
            if (App.get().getSysParaBean().e().intValue() != 1) {
                u0.a.a(XiYiDeviceActivity.this, "余额不足是否充值", "/member/recharge");
            } else {
                XiYiDeviceActivity xiYiDeviceActivity5 = XiYiDeviceActivity.this;
                n.a(xiYiDeviceActivity5.bc, xiYiDeviceActivity5.f330ax, String.valueOf(xiYiDeviceActivity5.f334bg), XiYiDeviceActivity.this, 1, 2);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            XiYiDeviceActivity.this.finish();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            XiYiDeviceActivity.this.finish();
        }
    }

    public static /* synthetic */ void aa(XiYiDeviceActivity xiYiDeviceActivity, aq aqVar) {
        xiYiDeviceActivity.f332az = aqVar;
        String.valueOf(((double) xiYiDeviceActivity.bf.intValue()) / 1000.0d);
        xiYiDeviceActivity.aj = aqVar != null ? aqVar.b() : "";
        xiYiDeviceActivity.f337bj = 1;
        xiYiDeviceActivity.f330ax.setEnabled(false);
        xiYiDeviceActivity.f330ax.setBackgroundResource(d.x);
    }

    public static /* synthetic */ void ab(XiYiDeviceActivity xiYiDeviceActivity, Boolean bool) {
        xiYiDeviceActivity.getClass();
        xiYiDeviceActivity.bc = App.get().getUserinfoBean();
        xiYiDeviceActivity.bm();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ad(final XiYiDeviceActivity xiYiDeviceActivity, ap apVar) {
        xiYiDeviceActivity.f327au.setVisibility(8);
        xiYiDeviceActivity.f326at.setVisibility(8);
        xiYiDeviceActivity.f325as.setVisibility(0);
        xiYiDeviceActivity.f330ax.setVisibility(8);
        String strValueOf = String.valueOf(((double) xiYiDeviceActivity.bf.intValue()) / 1000.0d);
        xiYiDeviceActivity.f319am.setText("已付款 " + strValueOf + "元");
        xiYiDeviceActivity.f321ao.setText("设备名称：" + xiYiDeviceActivity.f333ba.e());
        xiYiDeviceActivity.f322ap.setText("设备类型：" + xiYiDeviceActivity.f333ba.c());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        xiYiDeviceActivity.f320an.setText("消费时间：" + simpleDateFormat.format(new Date()));
        xiYiDeviceActivity.aj = apVar != null ? apVar.a() : "";
        xiYiDeviceActivity.f337bj = 1;
        xiYiDeviceActivity.f318al.setText("订单使用中");
        xiYiDeviceActivity.p();
        e.m(xiYiDeviceActivity, "正在查询设备状态");
        xiYiDeviceActivity.f336bi.f(xiYiDeviceActivity.bc.k(), xiYiDeviceActivity.bc.b(), 1, 19, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bu.a0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return XiYiDeviceActivity.z((x0.t) obj);
            }
        }).findFirst().get().b());
        RecentlyUsedActivity.ah(xiYiDeviceActivity.f333ba);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bu.bo
            @Override // java.lang.Runnable
            public final void run() {
                XiYiDeviceActivity xiYiDeviceActivity2 = this.b;
                xiYiDeviceActivity2.f335bh.v(String.valueOf(xiYiDeviceActivity2.f333ba.g()), xiYiDeviceActivity2.f333ba.d(), xiYiDeviceActivity2.f333ba.b());
            }
        }, 1000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(XiYiDeviceActivity xiYiDeviceActivity) {
        if (xiYiDeviceActivity.bb == null) {
            j.c().f("设备异常，请重试");
            xiYiDeviceActivity.finish();
        } else {
            xiYiDeviceActivity.f339bl = true;
            xiYiDeviceActivity.f335bh.ai(String.valueOf(xiYiDeviceActivity.bc.k()), xiYiDeviceActivity.bb.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void af(XiYiDeviceActivity xiYiDeviceActivity, String str) {
        ar arVar = xiYiDeviceActivity.bb;
        if (arVar == null) {
            j.c().f("设备异常，请重试");
            xiYiDeviceActivity.finish();
        } else if (arVar.f().equals(xiYiDeviceActivity.bc.b().toString())) {
            xiYiDeviceActivity.f335bh.at(xiYiDeviceActivity.bb.b(), String.valueOf(xiYiDeviceActivity.bc.k()), xiYiDeviceActivity.bb.a(), xiYiDeviceActivity.aj);
            xiYiDeviceActivity.f336bi.f(xiYiDeviceActivity.bc.k(), xiYiDeviceActivity.bc.b(), 0, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bu.bz
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return XiYiDeviceActivity.w((x0.t) obj);
                }
            }).findFirst().get().b());
            u0.a.j(xiYiDeviceActivity, "设备状态异常", "已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", xiYiDeviceActivity.new c());
        }
    }

    private void bn() {
        an anVar = this.f333ba;
        if (anVar == null || this.bc == null) {
            return;
        }
        if (this.be < 0) {
            this.f323aq.setText("-0.000元");
            this.f324ar.setText("-");
            this.f330ax.setText("请选择价格");
            this.f330ax.setEnabled(false);
            this.f330ax.setBackgroundResource(d.x);
            return;
        }
        try {
            String[] strArrSplit = anVar.k().split(",");
            int i = this.be;
            if (i < strArrSplit.length) {
                BigDecimal bigDecimal = new BigDecimal(strArrSplit[i]);
                BigDecimal bigDecimal2 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
                BigDecimal bigDecimalAdd = new BigDecimal(this.bc.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.bc.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f323aq.setText("-" + String.format("%.3f", bigDecimalDivide) + "元");
                    this.f324ar.setText("0元");
                    this.f330ax.setText("使用设备");
                    return;
                }
                BigDecimal bigDecimalSubtract = bigDecimalDivide.subtract(bigDecimalAdd);
                this.f323aq.setText(String.format("-%.3f元", bigDecimalAdd));
                BigDecimal scale = bigDecimalSubtract.setScale(3, RoundingMode.DOWN);
                this.f324ar.setText(scale + "元");
                this.f330ax.setText("支付 ￥" + scale);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void q(XiYiDeviceActivity xiYiDeviceActivity, int i, View view) {
        xiYiDeviceActivity.be = i;
        xiYiDeviceActivity.bo();
        xiYiDeviceActivity.bn();
        ar arVar = xiYiDeviceActivity.bb;
        boolean z = arVar != null && "0".equals(arVar.k());
        xiYiDeviceActivity.f330ax.setEnabled(z);
        xiYiDeviceActivity.f330ax.setBackgroundResource(z ? d.w : d.x);
        if (z) {
            return;
        }
        xiYiDeviceActivity.f330ax.setText(xiYiDeviceActivity.bb != null ? "使用中" : "请稍候");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(final XiYiDeviceActivity xiYiDeviceActivity, ar arVar) {
        xiYiDeviceActivity.bb = arVar;
        e.e();
        if (xiYiDeviceActivity.f340bm) {
            xiYiDeviceActivity.f340bm = false;
            if (arVar.k().equals("0")) {
                xiYiDeviceActivity.f330ax.setEnabled(false);
                e.m(xiYiDeviceActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bu.bp
                    @Override // java.lang.Runnable
                    public final void run() {
                        XiYiDeviceActivity xiYiDeviceActivity2 = this.b;
                        xiYiDeviceActivity2.f335bh.u(xiYiDeviceActivity2.f333ba.b(), xiYiDeviceActivity2.bc.k() + "", xiYiDeviceActivity2.bc.b() + "", xiYiDeviceActivity2.f333ba.d(), String.valueOf(xiYiDeviceActivity2.be + 1));
                    }
                }, 2000L);
            }
        }
        if (xiYiDeviceActivity.bb.e().trim().equals("0")) {
            u0.a.i(xiYiDeviceActivity, "设备已禁用，请与管理员联系");
            return;
        }
        if (xiYiDeviceActivity.bb.k().trim().equals("2")) {
            xiYiDeviceActivity.f318al.setText(xiYiDeviceActivity.bb.j());
            u0.a.i(xiYiDeviceActivity, xiYiDeviceActivity.bb.c().trim());
            return;
        }
        if (xiYiDeviceActivity.f337bj == 1 && xiYiDeviceActivity.f339bl) {
            e.e();
            if (r.b(arVar.h(), xiYiDeviceActivity.f338bk)) {
                String str = xiYiDeviceActivity.aj;
                if (str == null || str.isEmpty() || "null".equals(xiYiDeviceActivity.aj)) {
                    e.e();
                    j.c().f("订单信息异常，请重试");
                    xiYiDeviceActivity.finish();
                    return;
                }
                xiYiDeviceActivity.f335bh.r(xiYiDeviceActivity.bb.b(), String.valueOf(xiYiDeviceActivity.bc.k()), xiYiDeviceActivity.bb.a(), xiYiDeviceActivity.aj);
            } else {
                xiYiDeviceActivity.f330ax.setEnabled(xiYiDeviceActivity.be >= 0);
                xiYiDeviceActivity.f330ax.setBackgroundResource(xiYiDeviceActivity.be >= 0 ? d.w : d.x);
            }
            xiYiDeviceActivity.f339bl = false;
        }
        if (xiYiDeviceActivity.f337bj == -1) {
            if (xiYiDeviceActivity.bb.i().contains("0")) {
                u0.a.i(xiYiDeviceActivity, "设备离线，请稍后重试");
                return;
            }
            if (xiYiDeviceActivity.bb.k().equals("0")) {
                xiYiDeviceActivity.f318al.setText("正常可使用");
                boolean z = xiYiDeviceActivity.be >= 0;
                xiYiDeviceActivity.f330ax.setEnabled(z);
                xiYiDeviceActivity.f330ax.setBackgroundResource(z ? d.w : d.x);
                if (z) {
                    return;
                }
                xiYiDeviceActivity.f330ax.setText("请选择价格");
                return;
            }
            xiYiDeviceActivity.f318al.setText("使用中");
            xiYiDeviceActivity.bd = true;
            if (!xiYiDeviceActivity.bb.f().equals(xiYiDeviceActivity.bc.b().toString())) {
                xiYiDeviceActivity.f330ax.setEnabled(false);
                return;
            }
            xiYiDeviceActivity.f335bh.ae(xiYiDeviceActivity.bc.k() + "", xiYiDeviceActivity.bc.b() + "", xiYiDeviceActivity.bb.g(), xiYiDeviceActivity.f333ba.d());
            xiYiDeviceActivity.f330ax.setEnabled(false);
        }
    }

    public static /* synthetic */ boolean w(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public static /* synthetic */ void x(final XiYiDeviceActivity xiYiDeviceActivity, x0.d dVar) {
        xiYiDeviceActivity.getClass();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bu.bq
            @Override // java.lang.Runnable
            public final void run() {
                XiYiDeviceActivity.ae(this.b);
            }
        }, 4000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(XiYiDeviceActivity xiYiDeviceActivity, n0.e eVar) {
        xiYiDeviceActivity.getClass();
        e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(xiYiDeviceActivity, "操作异常", eVar.b(), xiYiDeviceActivity.new b());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            xiYiDeviceActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            xiYiDeviceActivity.finish();
        }
    }

    public static /* synthetic */ boolean z(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public final String[] ax() {
        return this.f333ba.a().split(",");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bl(String str) {
        float f;
        String[] strArrSplit = str.split(",");
        String[] strArrAx = ax();
        this.f331ay = new String[strArrSplit.length];
        this.L = new int[strArrSplit.length];
        int i = 0;
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            this.L[i2] = (strArrSplit.length - 1) - i2;
        }
        this.f328av.setColumnCount(1);
        this.f328av.removeAllViews();
        int iDp2Px = App.get().dp2Px(15);
        int i3 = 0;
        while (i3 < strArrSplit.length) {
            final int i4 = this.L[i3];
            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
            layoutParams.columnSpec = GridLayout.spec(i3 % 1, 1.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            int i5 = iDp2Px / 2;
            layoutParams.setMargins(App.get().dp2Px(10), i5, App.get().dp2Px(10), i5);
            LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(this);
            linearLayoutCompat.setLayoutParams(layoutParams);
            linearLayoutCompat.setOrientation(1);
            linearLayoutCompat.setGravity(17);
            linearLayoutCompat.setPadding(App.get().dp2Px(12), App.get().dp2Px(8), App.get().dp2Px(12), App.get().dp2Px(8));
            linearLayoutCompat.setBackgroundResource(d.r);
            linearLayoutCompat.setClickable(true);
            AppCompatTextView appCompatTextView = new AppCompatTextView(this);
            try {
                f = Float.parseFloat(strArrSplit[i4]) / 1000.0f;
            } catch (Exception unused) {
                f = 0.0f;
            }
            appCompatTextView.setText("¥" + f);
            appCompatTextView.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
            appCompatTextView.setMaxLines(1);
            TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(appCompatTextView, 12, 16, 1, 2);
            appCompatTextView.setTextColor(Color.parseColor("#FF333333"));
            appCompatTextView.setTypeface((Typeface) null, 1);
            appCompatTextView.setGravity(17);
            AppCompatTextView appCompatTextView2 = new AppCompatTextView(this);
            appCompatTextView2.setText(strArrAx[i4]);
            appCompatTextView2.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
            appCompatTextView2.setTextSize(2, 11.0f);
            linearLayoutCompat.setMinimumHeight(App.get().dp2Px(45));
            appCompatTextView2.setTextColor(Color.parseColor("#FF666666"));
            appCompatTextView2.setGravity(17);
            appCompatTextView2.setPadding(0, App.get().dp2Px(1), 0, 0);
            linearLayoutCompat.addView(appCompatTextView);
            linearLayoutCompat.addView(appCompatTextView2);
            linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: bu.bx
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XiYiDeviceActivity.q(this.b, i4, view);
                }
            });
            this.f328av.addView(linearLayoutCompat);
            i3++;
            i = 0;
        }
    }

    public void bm() {
        this.f328av.setColumnCount(this.f333ba.k().split(",").length);
        this.ak.setText(this.f333ba.e());
        this.f329aw.setText(String.format("(可用余额：%.3f元)", new BigDecimal(this.bc.d().toString()).add(new BigDecimal(this.bc.c().toString())).divide(new BigDecimal("1000"), 10, RoundingMode.HALF_UP)));
        bn();
    }

    public final void bo() {
        int childCount = this.f328av.getChildCount();
        an anVar = this.f333ba;
        boolean z = anVar != null && "4".equals(anVar.f());
        for (int i = 0; i < childCount; i++) {
            View childAt = this.f328av.getChildAt(i);
            int[] iArr = this.L;
            childAt.setBackgroundResource((iArr.length <= i || iArr[i] != this.be) ? z ? d.r : d.q : z ? d.p : d.o);
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        this.f333ba = u0.t.a(this.f342bo) ? new an() : (an) g.d(this.f342bo, an.class);
        this.bc = App.get().getUserinfoBean();
        this.f335bh = j(b0.b.class);
        this.f336bi = j(bt.b.class);
        bm();
        bl(this.f333ba.k());
        this.f337bj = -1;
        this.f335bh.ai(this.bc.k() + "", this.f333ba.b());
        super.initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.f75am);
        this.ak = findViewById(ao.e.f3);
        this.f318al = findViewById(ao.e.X2);
        this.f319am = findViewById(ao.e.z2);
        this.f321ao = findViewById(ao.e.J1);
        this.f322ap = findViewById(ao.e.P1);
        this.f320an = findViewById(ao.e.O1);
        this.f325as = findViewById(ao.e.f16a0);
        this.f327au = findViewById(ao.e.d0);
        this.f328av = findViewById(ao.e.c0);
        this.f326at = findViewById(ao.e.Z);
        this.f329aw = findViewById(ao.e.r1);
        this.f323aq = findViewById(ao.e.G2);
        this.f324ar = findViewById(ao.e.h1);
        AppCompatButton appCompatButtonFindViewById = findViewById(ao.e.t);
        this.f330ax = appCompatButtonFindViewById;
        appCompatButtonFindViewById.setText("请选择价格");
        this.f330ax.setEnabled(false);
        this.f330ax.setBackgroundResource(d.x);
        e.m(this, "正在获取设备信息");
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.f330ax.setOnClickListener(new a());
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bu.bw
            public final void onChanged(Object obj) {
                XiYiDeviceActivity.ab(this.a, (Boolean) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f335bh.a().observe(this, new Observer() { // from class: bu.bn
            public final void onChanged(Object obj) {
                XiYiDeviceActivity.y(this.a, (n0.e) obj);
            }
        });
        this.f335bh.ak().observe(this, new Observer() { // from class: bu.br
            public final void onChanged(Object obj) {
                XiYiDeviceActivity.x(this.a, (x0.d) obj);
            }
        });
        this.f335bh.aa().observe(this, new Observer() { // from class: bu.bs
            public final void onChanged(Object obj) {
                XiYiDeviceActivity.af(this.a, (String) obj);
            }
        });
        this.f335bh.an().observe(this, new Observer() { // from class: bu.bt
            public final void onChanged(Object obj) {
                XiYiDeviceActivity.v(this.a, (x0.ar) obj);
            }
        });
        this.f335bh.af().observe(this, new Observer() { // from class: bu.bu
            public final void onChanged(Object obj) {
                XiYiDeviceActivity.aa(this.a, (x0.aq) obj);
            }
        });
        this.f335bh.ac().observe(this, new Observer() { // from class: bu.bv
            public final void onChanged(Object obj) {
                XiYiDeviceActivity.ad(this.a, (ap) obj);
            }
        });
    }

    public void onResume() {
        ar arVar;
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.f341bn) {
            boolean z = false;
            this.f341bn = false;
            ar arVar2 = this.bb;
            if (arVar2 != null && "0".equals(arVar2.k()) && this.be >= 0) {
                z = true;
            }
            this.f330ax.setEnabled(z);
            this.f330ax.setBackgroundResource(z ? d.w : d.x);
            if (z || (arVar = this.bb) == null || !"0".equals(arVar.k())) {
                return;
            }
            this.f330ax.setText("请选择价格");
        }
    }
}
