package com.yhwl.myapplication.main.activity.hairdryer;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.TextViewCompat;
import androidx.gridlayout.widget.GridLayout;
import androidx.lifecycle.Observer;
import ao.d;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.blueconnect.BleErrorCode;
import com.yhwl.myapplication.main.activity.RecentlyUsedActivity;
import com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceDirectActivity;
import com.yhwl.myapplication.zcom.App;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.function.Predicate;
import kotlin.jvm.internal.IntCompanionObject;
import q0.j;
import r0.e;
import u0.n;
import u0.r;
import x0.an;
import x0.ap;
import x0.aq;
import x0.ar;
import x0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/detailhairdryerdirect")
public class HairdryerDeviceDirectActivity extends HairdryerDeviceActivity {

    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r8v15, types: [android.app.Activity, com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity, com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceDirectActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity = HairdryerDeviceDirectActivity.this;
            if (hairdryerDeviceDirectActivity.f540bm == null) {
                j.c().f("设备状态加载中，请稍候");
                return;
            }
            hairdryerDeviceDirectActivity.D = true;
            hairdryerDeviceDirectActivity.bf.setEnabled(false);
            HairdryerDeviceDirectActivity.this.bf.setBackgroundResource(d.x);
            String[] strArrSplit = HairdryerDeviceDirectActivity.this.f541bn.k().split(",");
            HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity2 = HairdryerDeviceDirectActivity.this;
            int i = hairdryerDeviceDirectActivity2.f549bv;
            String str = (i < 0 || i >= strArrSplit.length) ? "1000" : strArrSplit[i];
            int iIntValue = hairdryerDeviceDirectActivity2.f539bl.d().intValue();
            int iIntValue2 = HairdryerDeviceDirectActivity.this.f539bl.c().intValue();
            int i2 = Integer.parseInt(str);
            HairdryerDeviceDirectActivity.this.f551bx = Integer.valueOf(i2);
            if (iIntValue + iIntValue2 < i2) {
                HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity3 = HairdryerDeviceDirectActivity.this;
                hairdryerDeviceDirectActivity3.f552bz = hairdryerDeviceDirectActivity3.u(Integer.valueOf((i2 - iIntValue) - iIntValue2));
                if (App.get().getSysParaBean().e().intValue() != 1) {
                    u0.a.a(HairdryerDeviceDirectActivity.this, "余额不足是否充值", "/member/recharge");
                    return;
                } else {
                    HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity4 = HairdryerDeviceDirectActivity.this;
                    n.a(hairdryerDeviceDirectActivity4.f539bl, hairdryerDeviceDirectActivity4.bf, String.valueOf(hairdryerDeviceDirectActivity4.f552bz), HairdryerDeviceDirectActivity.this, 1, 2);
                    return;
                }
            }
            HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity5 = HairdryerDeviceDirectActivity.this;
            hairdryerDeviceDirectActivity5.A = hairdryerDeviceDirectActivity5.f540bm.h() == null ? r.a() : HairdryerDeviceDirectActivity.this.f540bm.h();
            HairdryerDeviceDirectActivity.this.bf.setEnabled(false);
            ?? r8 = HairdryerDeviceDirectActivity.this;
            r8.B = true;
            e.m(r8, "正在查询设备状态");
            HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity6 = HairdryerDeviceDirectActivity.this;
            hairdryerDeviceDirectActivity6.f536bi.ai(hairdryerDeviceDirectActivity6.f541bn.g(), HairdryerDeviceDirectActivity.this.f541bn.b());
        }
    }

    public static /* synthetic */ boolean ab(t tVar) {
        return tVar.a().intValue() == 18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(final HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity, ar arVar) {
        hairdryerDeviceDirectActivity.f540bm = arVar;
        e.e();
        if (hairdryerDeviceDirectActivity.B) {
            hairdryerDeviceDirectActivity.B = false;
            if (arVar.k().equals("0") || arVar.k().equals("49") || arVar.k().equals(BleErrorCode.VERSION)) {
                hairdryerDeviceDirectActivity.bf.setEnabled(false);
                e.m(hairdryerDeviceDirectActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bw.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity2 = this.b;
                        hairdryerDeviceDirectActivity2.f536bi.u(hairdryerDeviceDirectActivity2.f541bn.b(), hairdryerDeviceDirectActivity2.f539bl.k() + "", hairdryerDeviceDirectActivity2.f539bl.b() + "", hairdryerDeviceDirectActivity2.f541bn.d(), String.valueOf(hairdryerDeviceDirectActivity2.f548bu));
                    }
                }, 2000L);
            } else {
                u0.a.i(hairdryerDeviceDirectActivity, "设备状态更新！！！请重新扫码使用");
            }
        }
        if (hairdryerDeviceDirectActivity.f540bm.e().trim().equals("0")) {
            u0.a.i(hairdryerDeviceDirectActivity, "设备已禁用，请与管理员联系");
        }
        if (hairdryerDeviceDirectActivity.f547bt == 1 && hairdryerDeviceDirectActivity.f545br.booleanValue()) {
            if (r.b(arVar.h(), hairdryerDeviceDirectActivity.A) || hairdryerDeviceDirectActivity.f540bm.k().equals("0")) {
                hairdryerDeviceDirectActivity.f536bi.r(hairdryerDeviceDirectActivity.f540bm.b(), String.valueOf(hairdryerDeviceDirectActivity.f539bl.k()), hairdryerDeviceDirectActivity.f540bm.a(), hairdryerDeviceDirectActivity.f546bs);
            } else {
                hairdryerDeviceDirectActivity.bf.setEnabled(true);
                hairdryerDeviceDirectActivity.bf.setBackgroundResource(d.w);
            }
            hairdryerDeviceDirectActivity.f545br = Boolean.FALSE;
            e.e();
        }
        if (hairdryerDeviceDirectActivity.f547bt == -1) {
            if (hairdryerDeviceDirectActivity.f540bm.i().contains("0")) {
                u0.a.i(hairdryerDeviceDirectActivity, "设备离线，请稍后重试");
                return;
            }
            hairdryerDeviceDirectActivity.ak.setText(hairdryerDeviceDirectActivity.f540bm.j());
            String strK = hairdryerDeviceDirectActivity.f540bm.k();
            strK.getClass();
            switch (strK) {
                case "0":
                    hairdryerDeviceDirectActivity.bf.setEnabled(true);
                    hairdryerDeviceDirectActivity.bf.setBackgroundResource(d.w);
                    break;
                case "2":
                    hairdryerDeviceDirectActivity.ak.setText(hairdryerDeviceDirectActivity.f540bm.j());
                    u0.a.i(hairdryerDeviceDirectActivity, hairdryerDeviceDirectActivity.f540bm.c());
                    break;
                case "48":
                    hairdryerDeviceDirectActivity.bf.setBackgroundResource(d.x);
                    hairdryerDeviceDirectActivity.bf.setEnabled(false);
                    hairdryerDeviceDirectActivity.be(hairdryerDeviceDirectActivity.f540bm.j());
                    break;
                case "49":
                case "50":
                    hairdryerDeviceDirectActivity.bd(hairdryerDeviceDirectActivity.f540bm.j());
                    hairdryerDeviceDirectActivity.bf.setEnabled(true);
                    hairdryerDeviceDirectActivity.bf.setBackgroundResource(d.w);
                    break;
                case "51":
                case "52":
                case "53":
                    hairdryerDeviceDirectActivity.bf.setBackgroundResource(d.x);
                    hairdryerDeviceDirectActivity.bf.setEnabled(false);
                    hairdryerDeviceDirectActivity.be(hairdryerDeviceDirectActivity.f540bm.j());
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ag(final HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity, ap apVar) {
        hairdryerDeviceDirectActivity.f527au.setVisibility(8);
        hairdryerDeviceDirectActivity.f532az.setVisibility(8);
        hairdryerDeviceDirectActivity.bb.setVisibility(0);
        hairdryerDeviceDirectActivity.bf.setVisibility(8);
        String strValueOf = String.valueOf(((double) hairdryerDeviceDirectActivity.f551bx.intValue()) / 1000.0d);
        hairdryerDeviceDirectActivity.f520an.setText("已付款 " + strValueOf + "元");
        hairdryerDeviceDirectActivity.f530ax.setText("设备名称：" + hairdryerDeviceDirectActivity.f541bn.e());
        hairdryerDeviceDirectActivity.f531ay.setText("设备类型：" + hairdryerDeviceDirectActivity.f541bn.c());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        hairdryerDeviceDirectActivity.f529aw.setVisibility(0);
        hairdryerDeviceDirectActivity.f529aw.setText("消费时间：" + simpleDateFormat.format(new Date()));
        hairdryerDeviceDirectActivity.f546bs = apVar != null ? apVar.a() : "";
        hairdryerDeviceDirectActivity.f547bt = 1;
        hairdryerDeviceDirectActivity.ak.setText("订单使用中");
        hairdryerDeviceDirectActivity.f537bj.f(hairdryerDeviceDirectActivity.f539bl.k(), hairdryerDeviceDirectActivity.f539bl.b(), 1, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bw.l
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HairdryerDeviceDirectActivity.ab((x0.t) obj);
            }
        }).findFirst().get().b());
        RecentlyUsedActivity.ah(hairdryerDeviceDirectActivity.f541bn);
        e.l(hairdryerDeviceDirectActivity);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bw.m
            @Override // java.lang.Runnable
            public final void run() {
                HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity2 = this.b;
                hairdryerDeviceDirectActivity2.f536bi.v(String.valueOf(hairdryerDeviceDirectActivity2.f541bn.g()), hairdryerDeviceDirectActivity2.f541bn.d(), hairdryerDeviceDirectActivity2.f541bn.b());
            }
        }, 1000L);
    }

    public static /* synthetic */ void ah(HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity, int i, View view) {
        hairdryerDeviceDirectActivity.f549bv = i;
        hairdryerDeviceDirectActivity.f548bu = Integer.valueOf(i + 1);
        hairdryerDeviceDirectActivity.bn();
        hairdryerDeviceDirectActivity.au();
    }

    public static /* synthetic */ void ai(HairdryerDeviceDirectActivity hairdryerDeviceDirectActivity, aq aqVar) {
        hairdryerDeviceDirectActivity.f544bq = aqVar;
        hairdryerDeviceDirectActivity.bb.setVisibility(0);
        String strValueOf = String.valueOf(((double) hairdryerDeviceDirectActivity.f551bx.intValue()) / 1000.0d);
        hairdryerDeviceDirectActivity.f520an.setText("已付款 " + strValueOf + "元");
        hairdryerDeviceDirectActivity.f530ax.setText("设备名称：" + hairdryerDeviceDirectActivity.f541bn.e());
        hairdryerDeviceDirectActivity.f531ay.setText("设备类型：" + hairdryerDeviceDirectActivity.f541bn.c());
        hairdryerDeviceDirectActivity.f529aw.setText("消费时间：" + aqVar.c());
        hairdryerDeviceDirectActivity.bf.setVisibility(8);
        hairdryerDeviceDirectActivity.f546bs = aqVar.b();
        hairdryerDeviceDirectActivity.f547bt = 1;
        hairdryerDeviceDirectActivity.ak.setText("订单使用中");
        hairdryerDeviceDirectActivity.p();
    }

    private String[] bf() {
        return this.f541bn.a().split(",");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void bm(String str) {
        float f;
        String[] strArrSplit = str.split(",");
        String[] strArrBf = bf();
        this.C = new String[strArrSplit.length];
        this.f528av.removeAllViews();
        int iDp2Px = App.get().dp2Px(60);
        int iDp2Px2 = App.get().dp2Px(15);
        final int i = 0;
        while (i < strArrSplit.length) {
            GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
            layoutParams.columnSpec = GridLayout.spec(IntCompanionObject.MIN_VALUE, 1.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            int i2 = iDp2Px / 3;
            int i3 = iDp2Px2 / 3;
            layoutParams.setMargins(i2, i3, i2, i3);
            LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(this);
            linearLayoutCompat.setLayoutParams(layoutParams);
            linearLayoutCompat.setOrientation(1);
            linearLayoutCompat.setGravity(17);
            linearLayoutCompat.setPadding(App.get().dp2Px(6), App.get().dp2Px(4), App.get().dp2Px(6), App.get().dp2Px(4));
            linearLayoutCompat.setBackgroundResource(i == this.f549bv ? d.p : d.r);
            linearLayoutCompat.setClickable(true);
            AppCompatTextView appCompatTextView = new AppCompatTextView(this);
            try {
                f = Float.parseFloat(strArrSplit[i]) / 1000.0f;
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
            appCompatTextView2.setText(strArrBf[i]);
            appCompatTextView2.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
            appCompatTextView2.setTextSize(2, 11.0f);
            linearLayoutCompat.setMinimumHeight(App.get().dp2Px(45));
            appCompatTextView2.setTextColor(Color.parseColor("#FF666666"));
            appCompatTextView2.setGravity(17);
            appCompatTextView2.setPadding(0, App.get().dp2Px(1), 0, 0);
            linearLayoutCompat.addView(appCompatTextView);
            linearLayoutCompat.addView(appCompatTextView2);
            this.f548bu = 1;
            linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: bw.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HairdryerDeviceDirectActivity.ah(this.b, i, view);
                }
            });
            this.f528av.addView(linearLayoutCompat);
            i++;
        }
    }

    private void bn() {
        int childCount = this.f528av.getChildCount();
        an anVar = this.f541bn;
        boolean z = anVar != null && "4".equals(anVar.f());
        for (int i = 0; i < childCount; i++) {
            this.f528av.getChildAt(i).setBackgroundResource(i == this.f549bv ? z ? d.p : d.o : z ? d.r : d.q);
        }
    }

    @Override // com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity
    public void at() {
        this.f523aq.setVisibility(8);
        this.bd.setVisibility(8);
        this.f528av.setColumnCount(2);
        this.aj.setText(this.f541bn.e());
        this.f524ar.setText(String.format("(可用余额：%.3f元)", new BigDecimal(this.f539bl.d().toString()).add(new BigDecimal(this.f539bl.c().toString())).divide(new BigDecimal("1000"), 10, RoundingMode.HALF_UP)));
        au();
    }

    public final void bd(String str) {
        this.ak.setText(str);
        this.f550bw = true;
        if (this.f541bn.i().equals(SdkVersion.MINI_VERSION) && this.f540bm.f().equals(this.f539bl.b().toString())) {
            this.f536bi.ae(this.f539bl.k() + "", this.f539bl.b() + "", this.f540bm.g(), this.f541bn.d());
            this.bf.setEnabled(false);
        }
    }

    public final void be(String str) {
        this.ak.setText(str);
        this.bf.setEnabled(false);
    }

    @Override // com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity, com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        super.initData();
        at();
        bm(this.f541bn.k());
        au();
        this.f536bi.ai(this.f539bl.k() + "", this.f541bn.b());
        this.f536bi.t(this.f539bl.k(), this.f541bn.d(), this.f539bl.b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.bf.setOnClickListener(new a());
    }

    @Override // com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        super.n();
        this.f536bi.an().observe(this, new Observer() { // from class: bw.i
            public final void onChanged(Object obj) {
                HairdryerDeviceDirectActivity.ae(this.a, (ar) obj);
            }
        });
        this.f536bi.af().observe(this, new Observer() { // from class: bw.j
            public final void onChanged(Object obj) {
                HairdryerDeviceDirectActivity.ai(this.a, (aq) obj);
            }
        });
        this.f536bi.ac().observe(this, new Observer() { // from class: bw.k
            public final void onChanged(Object obj) {
                HairdryerDeviceDirectActivity.ag(this.a, (ap) obj);
            }
        });
    }
}
