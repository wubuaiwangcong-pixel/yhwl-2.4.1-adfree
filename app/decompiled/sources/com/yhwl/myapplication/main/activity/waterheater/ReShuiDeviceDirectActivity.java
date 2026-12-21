package com.yhwl.myapplication.main.activity.waterheater;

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
import com.yhwl.myapplication.main.activity.RecentlyUsedActivity;
import com.yhwl.myapplication.main.activity.waterheater.ReShuiDeviceDirectActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseDeviceActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.function.Predicate;
import n0.e;
import q0.j;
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
@Route(path = "/device/detail/reshui/direct")
public class ReShuiDeviceDirectActivity extends BaseDeviceActivity {
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f622al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f623am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f624an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public AppCompatTextView f625ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public AppCompatTextView f626ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public AppCompatTextView f627aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public AppCompatTextView f628ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public LinearLayoutCompat f629as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public LinearLayoutCompat f630at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public LinearLayoutCompat f631au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public GridLayout f632av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public AppCompatTextView f633aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public AppCompatButton f634ax;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public an f637ba;
    public ar bb;
    public ae bc;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public b0.b f639bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public bt.b f640bi;
    public String aj = "";

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public String[] f635ay = new String[0];

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public aq f636az = null;
    public boolean bd = false;
    public int be = 0;
    public Integer bf = 0;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public Integer f638bg = 0;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public int f641bj = -1;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public String f642bk = null;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public boolean f643bl = false;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public boolean f644bm = false;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public boolean f645bn = false;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public String f646bo = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ReShuiDeviceDirectActivity reShuiDeviceDirectActivity = ReShuiDeviceDirectActivity.this;
            if (reShuiDeviceDirectActivity.bb == null) {
                j.c().f("设备状态加载中，请稍候");
                return;
            }
            reShuiDeviceDirectActivity.f645bn = true;
            ReShuiDeviceDirectActivity.this.f634ax.setEnabled(false);
            ReShuiDeviceDirectActivity.this.f634ax.setBackgroundResource(d.x);
            String[] strArrSplit = ReShuiDeviceDirectActivity.this.f637ba.k().split(",");
            String str = (ReShuiDeviceDirectActivity.this.be < 0 || ReShuiDeviceDirectActivity.this.be >= strArrSplit.length) ? "1000" : strArrSplit[ReShuiDeviceDirectActivity.this.be];
            int iIntValue = ReShuiDeviceDirectActivity.this.bc.d().intValue();
            int iIntValue2 = ReShuiDeviceDirectActivity.this.bc.c().intValue();
            int i = Integer.parseInt(str);
            ReShuiDeviceDirectActivity.this.bf = Integer.valueOf(i);
            if (iIntValue + iIntValue2 >= i) {
                ReShuiDeviceDirectActivity reShuiDeviceDirectActivity2 = ReShuiDeviceDirectActivity.this;
                reShuiDeviceDirectActivity2.f642bk = reShuiDeviceDirectActivity2.bb.h() == null ? r.a() : ReShuiDeviceDirectActivity.this.bb.h();
                ReShuiDeviceDirectActivity.this.f634ax.setEnabled(false);
                ReShuiDeviceDirectActivity.this.f644bm = true;
                ReShuiDeviceDirectActivity reShuiDeviceDirectActivity3 = ReShuiDeviceDirectActivity.this;
                reShuiDeviceDirectActivity3.f639bh.ai(reShuiDeviceDirectActivity3.f637ba.g(), ReShuiDeviceDirectActivity.this.f637ba.b());
                return;
            }
            ReShuiDeviceDirectActivity reShuiDeviceDirectActivity4 = ReShuiDeviceDirectActivity.this;
            reShuiDeviceDirectActivity4.f638bg = reShuiDeviceDirectActivity4.u(Integer.valueOf((i - iIntValue) - iIntValue2));
            if (App.get().getSysParaBean().e().intValue() != 1) {
                u0.a.a(ReShuiDeviceDirectActivity.this, "余额不足是否充值", "/member/recharge");
            } else {
                ReShuiDeviceDirectActivity reShuiDeviceDirectActivity5 = ReShuiDeviceDirectActivity.this;
                n.a(reShuiDeviceDirectActivity5.bc, reShuiDeviceDirectActivity5.f634ax, String.valueOf(reShuiDeviceDirectActivity5.f638bg), ReShuiDeviceDirectActivity.this, 1, 2);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ReShuiDeviceDirectActivity.this.finish();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ReShuiDeviceDirectActivity.this.finish();
        }
    }

    public static /* synthetic */ boolean aa(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public static /* synthetic */ void ab(ReShuiDeviceDirectActivity reShuiDeviceDirectActivity, aq aqVar) {
        reShuiDeviceDirectActivity.f636az = aqVar;
        reShuiDeviceDirectActivity.aj = aqVar != null ? aqVar.b() : "";
        reShuiDeviceDirectActivity.f641bj = 1;
        reShuiDeviceDirectActivity.f634ax.setEnabled(false);
        reShuiDeviceDirectActivity.f634ax.setBackgroundResource(d.x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ad(ReShuiDeviceDirectActivity reShuiDeviceDirectActivity, e eVar) {
        reShuiDeviceDirectActivity.getClass();
        r0.e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(reShuiDeviceDirectActivity, "操作异常", eVar.b(), reShuiDeviceDirectActivity.new b());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            reShuiDeviceDirectActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            reShuiDeviceDirectActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void af(final ReShuiDeviceDirectActivity reShuiDeviceDirectActivity, ap apVar) {
        reShuiDeviceDirectActivity.f631au.setVisibility(8);
        reShuiDeviceDirectActivity.f630at.setVisibility(8);
        reShuiDeviceDirectActivity.f629as.setVisibility(0);
        reShuiDeviceDirectActivity.f634ax.setVisibility(8);
        String strValueOf = String.valueOf(((double) reShuiDeviceDirectActivity.bf.intValue()) / 1000.0d);
        reShuiDeviceDirectActivity.f623am.setText("已付款 " + strValueOf + "元");
        reShuiDeviceDirectActivity.f625ao.setText("设备名称：" + reShuiDeviceDirectActivity.f637ba.e());
        reShuiDeviceDirectActivity.f626ap.setText("设备类型：" + reShuiDeviceDirectActivity.f637ba.c());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        reShuiDeviceDirectActivity.f624an.setText("消费时间：" + simpleDateFormat.format(new Date()));
        reShuiDeviceDirectActivity.aj = apVar != null ? apVar.a() : "";
        reShuiDeviceDirectActivity.f641bj = 1;
        reShuiDeviceDirectActivity.f622al.setText("订单使用中");
        reShuiDeviceDirectActivity.p();
        r0.e.m(reShuiDeviceDirectActivity, "正在查询设备状态");
        reShuiDeviceDirectActivity.f640bi.f(reShuiDeviceDirectActivity.bc.k(), reShuiDeviceDirectActivity.bc.b(), 1, 19, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bx.at
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ReShuiDeviceDirectActivity.aa((x0.t) obj);
            }
        }).findFirst().get().b());
        RecentlyUsedActivity.ah(reShuiDeviceDirectActivity.f637ba);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bx.ai
            @Override // java.lang.Runnable
            public final void run() {
                ReShuiDeviceDirectActivity reShuiDeviceDirectActivity2 = this.b;
                reShuiDeviceDirectActivity2.f639bh.v(String.valueOf(reShuiDeviceDirectActivity2.f637ba.g()), reShuiDeviceDirectActivity2.f637ba.d(), reShuiDeviceDirectActivity2.f637ba.b());
            }
        }, 1000L);
    }

    public static /* synthetic */ void ag(ReShuiDeviceDirectActivity reShuiDeviceDirectActivity, int i, View view) {
        reShuiDeviceDirectActivity.be = i;
        reShuiDeviceDirectActivity.bo();
        reShuiDeviceDirectActivity.bn();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ah(final ReShuiDeviceDirectActivity reShuiDeviceDirectActivity, ar arVar) {
        reShuiDeviceDirectActivity.bb = arVar;
        r0.e.e();
        if (reShuiDeviceDirectActivity.f644bm) {
            reShuiDeviceDirectActivity.f644bm = false;
            if (arVar.k().equals("0")) {
                reShuiDeviceDirectActivity.f634ax.setEnabled(false);
                r0.e.m(reShuiDeviceDirectActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bx.as
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReShuiDeviceDirectActivity reShuiDeviceDirectActivity2 = this.b;
                        reShuiDeviceDirectActivity2.f639bh.u(reShuiDeviceDirectActivity2.f637ba.b(), reShuiDeviceDirectActivity2.bc.k() + "", reShuiDeviceDirectActivity2.bc.b() + "", reShuiDeviceDirectActivity2.f637ba.d(), String.valueOf(reShuiDeviceDirectActivity2.be + 1));
                    }
                }, 2000L);
            }
        }
        if (reShuiDeviceDirectActivity.bb.e().trim().equals("0")) {
            u0.a.i(reShuiDeviceDirectActivity, "设备已禁用，请与管理员联系");
            return;
        }
        if (reShuiDeviceDirectActivity.bb.k().trim().equals("2")) {
            reShuiDeviceDirectActivity.f622al.setText(reShuiDeviceDirectActivity.bb.j());
            u0.a.i(reShuiDeviceDirectActivity, reShuiDeviceDirectActivity.bb.c().trim());
            return;
        }
        if (reShuiDeviceDirectActivity.f641bj == 1 && reShuiDeviceDirectActivity.f643bl) {
            r0.e.e();
            if (r.b(arVar.h(), reShuiDeviceDirectActivity.f642bk)) {
                String str = reShuiDeviceDirectActivity.aj;
                if (str == null || str.isEmpty() || "null".equals(reShuiDeviceDirectActivity.aj)) {
                    r0.e.e();
                    j.c().f("订单信息异常，请重试");
                    reShuiDeviceDirectActivity.finish();
                    return;
                }
                reShuiDeviceDirectActivity.f639bh.r(reShuiDeviceDirectActivity.bb.b(), String.valueOf(reShuiDeviceDirectActivity.bc.k()), reShuiDeviceDirectActivity.bb.a(), reShuiDeviceDirectActivity.aj);
            } else {
                reShuiDeviceDirectActivity.f634ax.setEnabled(true);
                reShuiDeviceDirectActivity.f634ax.setBackgroundResource(d.w);
            }
            reShuiDeviceDirectActivity.f643bl = false;
        }
        if (reShuiDeviceDirectActivity.f641bj == -1) {
            if (reShuiDeviceDirectActivity.bb.i().contains("0")) {
                u0.a.i(reShuiDeviceDirectActivity, "设备离线，请稍后重试");
                return;
            }
            if (reShuiDeviceDirectActivity.bb.k().equals("0")) {
                reShuiDeviceDirectActivity.f622al.setText("正常可使用");
                reShuiDeviceDirectActivity.f634ax.setEnabled(true);
                reShuiDeviceDirectActivity.f634ax.setBackgroundResource(d.w);
                return;
            }
            reShuiDeviceDirectActivity.f622al.setText("使用中");
            reShuiDeviceDirectActivity.bd = true;
            if (!reShuiDeviceDirectActivity.bb.f().equals(reShuiDeviceDirectActivity.bc.b().toString())) {
                reShuiDeviceDirectActivity.f634ax.setEnabled(false);
                return;
            }
            reShuiDeviceDirectActivity.f639bh.ae(reShuiDeviceDirectActivity.bc.k() + "", reShuiDeviceDirectActivity.bc.b() + "", reShuiDeviceDirectActivity.bb.g(), reShuiDeviceDirectActivity.f637ba.d());
            reShuiDeviceDirectActivity.f634ax.setEnabled(false);
        }
    }

    private String[] ax() {
        return this.f637ba.a().split(",");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void bl(String str) {
        float f;
        String[] strArrSplit = str.split(",");
        String[] strArrAx = ax();
        this.f635ay = new String[strArrSplit.length];
        this.f632av.setColumnCount(2);
        this.f632av.removeAllViews();
        int iDp2Px = App.get().dp2Px(15);
        int i = 0;
        final int i2 = 0;
        while (i2 < strArrSplit.length) {
            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
            layoutParams.columnSpec = GridLayout.spec(i2 % 2, 1.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            int i3 = iDp2Px / 2;
            layoutParams.setMargins(App.get().dp2Px(10), i3, App.get().dp2Px(10), i3);
            LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(this);
            linearLayoutCompat.setLayoutParams(layoutParams);
            linearLayoutCompat.setOrientation(1);
            linearLayoutCompat.setGravity(17);
            linearLayoutCompat.setPadding(App.get().dp2Px(12), App.get().dp2Px(8), App.get().dp2Px(12), App.get().dp2Px(8));
            linearLayoutCompat.setBackgroundResource(i2 == this.be ? d.p : d.r);
            linearLayoutCompat.setClickable(true);
            AppCompatTextView appCompatTextView = new AppCompatTextView(this);
            try {
                f = Float.parseFloat(strArrSplit[i2]) / 1000.0f;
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
            appCompatTextView2.setText(strArrAx[i2]);
            appCompatTextView2.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
            appCompatTextView2.setTextSize(2, 11.0f);
            linearLayoutCompat.setMinimumHeight(App.get().dp2Px(45));
            appCompatTextView2.setTextColor(Color.parseColor("#FF666666"));
            appCompatTextView2.setGravity(17);
            appCompatTextView2.setPadding(0, App.get().dp2Px(1), 0, 0);
            linearLayoutCompat.addView(appCompatTextView);
            linearLayoutCompat.addView(appCompatTextView2);
            linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: bx.ar
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReShuiDeviceDirectActivity.ag(this.b, i2, view);
                }
            });
            this.f632av.addView(linearLayoutCompat);
            i2++;
            i = 0;
        }
    }

    private void bn() {
        an anVar = this.f637ba;
        if (anVar == null || this.bc == null) {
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
                    this.f627aq.setText("-" + String.format("%.3f", bigDecimalDivide) + "元");
                    this.f628ar.setText("0元");
                    this.f634ax.setText("使用设备");
                    return;
                }
                BigDecimal bigDecimalSubtract = bigDecimalDivide.subtract(bigDecimalAdd);
                this.f627aq.setText(String.format("-%.3f元", bigDecimalAdd));
                BigDecimal scale = bigDecimalSubtract.setScale(3, RoundingMode.DOWN);
                this.f628ar.setText(scale + "元");
                this.f634ax.setText("支付 ￥" + scale);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private void bo() {
        int childCount = this.f632av.getChildCount();
        an anVar = this.f637ba;
        boolean z = anVar != null && "4".equals(anVar.f());
        for (int i = 0; i < childCount; i++) {
            this.f632av.getChildAt(i).setBackgroundResource(i == this.be ? z ? d.p : d.o : z ? d.r : d.q);
        }
    }

    public static /* synthetic */ boolean q(t tVar) {
        return tVar.a().intValue() == 18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(ReShuiDeviceDirectActivity reShuiDeviceDirectActivity, String str) {
        ar arVar = reShuiDeviceDirectActivity.bb;
        if (arVar == null) {
            j.c().f("设备异常，请重试");
            reShuiDeviceDirectActivity.finish();
        } else if (arVar.f().equals(reShuiDeviceDirectActivity.bc.b().toString())) {
            reShuiDeviceDirectActivity.f639bh.at(reShuiDeviceDirectActivity.bb.b(), String.valueOf(reShuiDeviceDirectActivity.bc.k()), reShuiDeviceDirectActivity.bb.a(), reShuiDeviceDirectActivity.aj);
            reShuiDeviceDirectActivity.f640bi.f(reShuiDeviceDirectActivity.bc.k(), reShuiDeviceDirectActivity.bc.b(), 0, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bx.ak
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ReShuiDeviceDirectActivity.q((x0.t) obj);
                }
            }).findFirst().get().b());
            u0.a.j(reShuiDeviceDirectActivity, "设备状态异常", "已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", reShuiDeviceDirectActivity.new c());
        }
    }

    public static /* synthetic */ void w(ReShuiDeviceDirectActivity reShuiDeviceDirectActivity, Boolean bool) {
        reShuiDeviceDirectActivity.getClass();
        reShuiDeviceDirectActivity.bc = App.get().getUserinfoBean();
        reShuiDeviceDirectActivity.bm();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x(ReShuiDeviceDirectActivity reShuiDeviceDirectActivity) {
        if (reShuiDeviceDirectActivity.bb == null) {
            j.c().f("设备异常，请重试");
            reShuiDeviceDirectActivity.finish();
        } else {
            reShuiDeviceDirectActivity.f643bl = true;
            reShuiDeviceDirectActivity.f639bh.ai(String.valueOf(reShuiDeviceDirectActivity.bc.k()), reShuiDeviceDirectActivity.bb.b());
        }
    }

    public static /* synthetic */ void y(final ReShuiDeviceDirectActivity reShuiDeviceDirectActivity, x0.d dVar) {
        reShuiDeviceDirectActivity.getClass();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bx.aj
            @Override // java.lang.Runnable
            public final void run() {
                ReShuiDeviceDirectActivity.x(this.b);
            }
        }, 4000L);
    }

    public void bm() {
        this.f632av.setColumnCount(this.f637ba.k().split(",").length);
        this.ak.setText(this.f637ba.e());
        this.f633aw.setText(String.format("(可用余额：%.3f元)", new BigDecimal(this.bc.d().toString()).add(new BigDecimal(this.bc.c().toString())).divide(new BigDecimal("1000"), 10, RoundingMode.HALF_UP)));
        bn();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        this.f637ba = u0.t.a(this.f646bo) ? new an() : (an) g.d(this.f646bo, an.class);
        this.bc = App.get().getUserinfoBean();
        this.f639bh = j(b0.b.class);
        this.f640bi = j(bt.b.class);
        bm();
        bl(this.f637ba.k());
        this.f641bj = -1;
        this.f639bh.ai(this.bc.k() + "", this.f637ba.b());
        super.initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.z);
        this.ak = findViewById(ao.e.f3);
        this.f622al = findViewById(ao.e.X2);
        this.f623am = findViewById(ao.e.z2);
        this.f625ao = findViewById(ao.e.J1);
        this.f626ap = findViewById(ao.e.P1);
        this.f624an = findViewById(ao.e.O1);
        this.f629as = findViewById(ao.e.f16a0);
        this.f631au = findViewById(ao.e.d0);
        this.f632av = findViewById(ao.e.c0);
        this.f630at = findViewById(ao.e.Z);
        this.f633aw = findViewById(ao.e.r1);
        this.f627aq = findViewById(ao.e.G2);
        this.f628ar = findViewById(ao.e.h1);
        AppCompatButton appCompatButtonFindViewById = findViewById(ao.e.t);
        this.f634ax = appCompatButtonFindViewById;
        appCompatButtonFindViewById.setEnabled(false);
        this.f634ax.setBackgroundResource(d.x);
        r0.e.m(this, "正在获取设备信息");
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.f634ax.setOnClickListener(new a());
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bx.ah
            public final void onChanged(Object obj) {
                ReShuiDeviceDirectActivity.w(this.a, (Boolean) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f639bh.a().observe(this, new Observer() { // from class: bx.al
            public final void onChanged(Object obj) {
                ReShuiDeviceDirectActivity.ad(this.a, (n0.e) obj);
            }
        });
        this.f639bh.ak().observe(this, new Observer() { // from class: bx.am
            public final void onChanged(Object obj) {
                ReShuiDeviceDirectActivity.y(this.a, (x0.d) obj);
            }
        });
        this.f639bh.aa().observe(this, new Observer() { // from class: bx.an
            public final void onChanged(Object obj) {
                ReShuiDeviceDirectActivity.v(this.a, (String) obj);
            }
        });
        this.f639bh.an().observe(this, new Observer() { // from class: bx.ao
            public final void onChanged(Object obj) {
                ReShuiDeviceDirectActivity.ah(this.a, (x0.ar) obj);
            }
        });
        this.f639bh.af().observe(this, new Observer() { // from class: bx.ap
            public final void onChanged(Object obj) {
                ReShuiDeviceDirectActivity.ab(this.a, (x0.aq) obj);
            }
        });
        this.f639bh.ac().observe(this, new Observer() { // from class: bx.aq
            public final void onChanged(Object obj) {
                ReShuiDeviceDirectActivity.af(this.a, (x0.ap) obj);
            }
        });
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.f645bn) {
            this.f645bn = false;
            this.f634ax.setEnabled(true);
            this.f634ax.setBackgroundResource(d.w);
        }
    }
}
