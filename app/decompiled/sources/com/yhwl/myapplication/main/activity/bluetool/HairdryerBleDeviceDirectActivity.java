package com.yhwl.myapplication.main.activity.bluetool;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.TextViewCompat;
import androidx.gridlayout.widget.GridLayout;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.blueconnect.BleCreateXfOrderBean;
import com.yhwl.myapplication.blueconnect.BleDevice;
import com.yhwl.myapplication.blueconnect.BleDeviceInfo;
import com.yhwl.myapplication.blueconnect.BleErrorCode;
import com.yhwl.myapplication.blueconnect.BleManager;
import com.yhwl.myapplication.blueconnect.BleProtocol;
import com.yhwl.myapplication.blueconnect.BleRandomRsnBean;
import com.yhwl.myapplication.blueconnect.BleRecoderData;
import com.yhwl.myapplication.blueconnect.BleVM;
import com.yhwl.myapplication.blueconnect.ConnectionState;
import com.yhwl.myapplication.main.activity.RecentlyUsedActivity;
import com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceDirectActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.function.Predicate;
import kotlin.jvm.internal.IntCompanionObject;
import q0.j;
import u0.n;
import x0.ae;
import x0.an;
import x0.h;
import x0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/detailhairdryerdirect/ble")
public class HairdryerBleDeviceDirectActivity extends BleBaseActivity {
    public BleManager A;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public TextView f348aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public TextView f349ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public TextView f350as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public TextView f351at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public TextView f352au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public TextView f353av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public TextView f354aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public TextView f355ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public TextView f356ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public TextView f357az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public TextView f358ba;
    public TextView bb;
    public TextView bc;
    public TextView bd;
    public LinearLayoutCompat be;
    public LinearLayoutCompat bf;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public LinearLayoutCompat f359bg;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public LinearLayoutCompat f360bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public LinearLayoutCompat f361bi;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public LinearLayoutCompat f362bj;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public GridLayout f363bk;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public RelativeLayout f364bl;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public AppCompatButton f365bm;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public AppCompatButton f366bn;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public an f367bo;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public h f368bp;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public ae f369bq;

    /* JADX INFO: renamed from: bu, reason: collision with root package name */
    public b0.b f373bu;

    /* JADX INFO: renamed from: bv, reason: collision with root package name */
    public bt.b f374bv;

    /* JADX INFO: renamed from: bw, reason: collision with root package name */
    public b0.f f375bw;

    /* JADX INFO: renamed from: bx, reason: collision with root package name */
    public BleVM f376bx;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public Integer f347ap = 0;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public Integer f370br = 0;

    /* JADX INFO: renamed from: bs, reason: collision with root package name */
    public Integer f371bs = 0;

    /* JADX INFO: renamed from: bt, reason: collision with root package name */
    public Integer f372bt = 100;

    /* JADX INFO: renamed from: bz, reason: collision with root package name */
    public String f377bz = "";
    public String B = null;
    public int C = -1;
    public int D = 0;
    public String[] E = new String[0];
    public int F = 0;
    public boolean G = false;
    public String H = "";
    public String[] I = new String[0];
    public String[] J = new String[0];
    public String K = null;

    public class a implements BleManager.StateCallback {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceDirectActivity] */
        /* JADX WARN: Type inference failed for: r0v7, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceDirectActivity] */
        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void a(ConnectionState connectionState) {
            if (connectionState == ConnectionState.CONNECTING) {
                HairdryerBleDeviceDirectActivity.this.runOnUiThread(new Runnable() { // from class: bv.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerBleDeviceDirectActivity.a.c(this.b);
                    }
                });
                return;
            }
            if (connectionState == ConnectionState.ERROR) {
                ?? r1 = HairdryerBleDeviceDirectActivity.this;
                if (r1.aj) {
                    r1.runOnUiThread(new Runnable() { // from class: bv.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            HairdryerBleDeviceDirectActivity.a.a(this.b);
                        }
                    });
                    HairdryerBleDeviceDirectActivity.this.finish();
                    return;
                }
            }
            if (connectionState == ConnectionState.DISCONNECTED) {
                ?? r2 = HairdryerBleDeviceDirectActivity.this;
                if (!r2.aj) {
                    r2.runOnUiThread(new Runnable() { // from class: bv.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            HairdryerBleDeviceDirectActivity.a.d(this.b);
                        }
                    });
                    HairdryerBleDeviceDirectActivity.this.finish();
                    return;
                }
            }
            if (connectionState == ConnectionState.READY) {
                HairdryerBleDeviceDirectActivity.this.runOnUiThread(new Runnable() { // from class: bv.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerBleDeviceDirectActivity.a.b(this.b);
                    }
                });
                HairdryerBleDeviceDirectActivity.this.runOnUiThread(new Runnable() { // from class: bv.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerBleDeviceDirectActivity.a.e(this.b);
                    }
                });
            }
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void b(int i, int i2) {
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void c(boolean z) {
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void d(List list) {
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void e(BleDevice bleDevice) {
        }

        public static /* synthetic */ void b(a aVar) {
            HairdryerBleDeviceDirectActivity.this.ai();
            HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity = HairdryerBleDeviceDirectActivity.this;
            if (hairdryerBleDeviceDirectActivity.f344al) {
                hairdryerBleDeviceDirectActivity.f344al = false;
                r0.e.e();
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceDirectActivity] */
        public static /* synthetic */ void c(a aVar) {
            ?? r1 = HairdryerBleDeviceDirectActivity.this;
            if (r1.f344al) {
                return;
            }
            r1.f344al = true;
            r0.e.n(r1, "正在重新连接设备...", false);
            HairdryerBleDeviceDirectActivity.this.ak.setEnabled(false);
            HairdryerBleDeviceDirectActivity.this.ak.setBackgroundResource(ao.d.x);
        }

        public static /* synthetic */ void d(a aVar) {
            HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity = HairdryerBleDeviceDirectActivity.this;
            if (hairdryerBleDeviceDirectActivity.f344al) {
                hairdryerBleDeviceDirectActivity.f344al = false;
                r0.e.e();
            }
        }

        public static /* synthetic */ void e(a aVar) {
            HairdryerBleDeviceDirectActivity.this.F();
            String strA = u0.c.a(BleProtocol.c(Integer.parseInt(HairdryerBleDeviceDirectActivity.this.f367bo.g()), Integer.parseInt(HairdryerBleDeviceDirectActivity.this.f367bo.d())));
            BleDeviceInfo bleDeviceInfoG = HairdryerBleDeviceDirectActivity.this.g(HairdryerBleDeviceDirectActivity.this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG == null) {
                j.c().f("查询设备状态失败!");
                HairdryerBleDeviceDirectActivity.this.finish();
                return;
            }
            if (!bleDeviceInfoG.a().equals(strA)) {
                HairdryerBleDeviceDirectActivity.this.A.bq(BleProtocol.f(Integer.parseInt(HairdryerBleDeviceDirectActivity.this.f367bo.g()), Integer.parseInt(HairdryerBleDeviceDirectActivity.this.f367bo.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
            }
            BleDeviceInfo bleDeviceInfoG2 = HairdryerBleDeviceDirectActivity.this.g(HairdryerBleDeviceDirectActivity.this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG2 == null) {
                j.c().f("查询设备状态失败!");
                HairdryerBleDeviceDirectActivity.this.finish();
                return;
            }
            q0.h.a().c("查询设备信息：" + bleDeviceInfoG2);
            HairdryerBleDeviceDirectActivity.this.f349ar.setText(bleDeviceInfoG2.d());
            HairdryerBleDeviceDirectActivity.this.H = bleDeviceInfoG2.b();
            r0.e.e();
            String strB = bleDeviceInfoG2.b();
            if (strB.equals("30") || HairdryerBleDeviceDirectActivity.this.bp(strB) || HairdryerBleDeviceDirectActivity.this.bn(strB) || strB.equals("02")) {
                HairdryerBleDeviceDirectActivity.this.ak.setEnabled(false);
                HairdryerBleDeviceDirectActivity.this.ak.setBackgroundResource(ao.d.x);
            } else {
                HairdryerBleDeviceDirectActivity.this.ak.setEnabled(true);
                HairdryerBleDeviceDirectActivity.this.ak.setBackgroundResource(ao.d.w);
            }
        }

        public static /* synthetic */ void a(a aVar) {
            HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity = HairdryerBleDeviceDirectActivity.this;
            if (hairdryerBleDeviceDirectActivity.f344al) {
                hairdryerBleDeviceDirectActivity.f344al = false;
                r0.e.e();
            }
            j.c().f("设备连接失败，请重试");
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceDirectActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean().f().intValue() != 8 || HairdryerBleDeviceDirectActivity.this.f369bq.d().intValue() >= 0) {
                HairdryerBleDeviceDirectActivity.this.finish();
                return;
            }
            ?? r7 = HairdryerBleDeviceDirectActivity.this;
            if (r7.f368bp == null) {
                r7.finish();
                return;
            }
            r7.f371bs = Integer.valueOf(Math.abs(r7.f369bq.d().intValue()));
            if (HairdryerBleDeviceDirectActivity.this.f371bs.intValue() % 1000 != 0) {
                HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity = HairdryerBleDeviceDirectActivity.this;
                hairdryerBleDeviceDirectActivity.f371bs = Integer.valueOf(((hairdryerBleDeviceDirectActivity.f371bs.intValue() + 9) / 10) * 10);
            }
            HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity2 = HairdryerBleDeviceDirectActivity.this;
            n.a(hairdryerBleDeviceDirectActivity2.f369bq, hairdryerBleDeviceDirectActivity2.f365bm, hairdryerBleDeviceDirectActivity2.f371bs.toString(), HairdryerBleDeviceDirectActivity.this, 1, 2);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/device/orderdetail", "data_json", u0.g.f(HairdryerBleDeviceDirectActivity.this.f368bp));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HairdryerBleDeviceDirectActivity.this.G = true;
            HairdryerBleDeviceDirectActivity.this.ak.setEnabled(false);
            HairdryerBleDeviceDirectActivity.this.ak.setBackgroundResource(ao.d.x);
            HairdryerBleDeviceDirectActivity.this.D();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HairdryerBleDeviceDirectActivity.this.f347ap.intValue() >= 3) {
                j.c().f("结束消费异常，请去个人中心查看记录");
                HairdryerBleDeviceDirectActivity.this.f347ap = 0;
                HairdryerBleDeviceDirectActivity.this.finish();
                return;
            }
            HairdryerBleDeviceDirectActivity.this.f373bu.ad(HairdryerBleDeviceDirectActivity.this.f369bq.k() + "", HairdryerBleDeviceDirectActivity.this.B);
            Integer unused = HairdryerBleDeviceDirectActivity.this.f347ap;
            HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity = HairdryerBleDeviceDirectActivity.this;
            hairdryerBleDeviceDirectActivity.f347ap = Integer.valueOf(hairdryerBleDeviceDirectActivity.f347ap.intValue() + 1);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HairdryerBleDeviceDirectActivity.this.finish();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HairdryerBleDeviceDirectActivity.this.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void E(String str) {
        float f2;
        if (str == null || str.isEmpty()) {
            str = "0";
        }
        final String[] strArrSplit = str.split(",");
        String[] strArrBm = bm();
        this.E = new String[strArrSplit.length];
        this.f363bk.removeAllViews();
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
            linearLayoutCompat.setBackgroundResource(i == this.F ? ao.d.p : ao.d.r);
            linearLayoutCompat.setClickable(true);
            AppCompatTextView appCompatTextView = new AppCompatTextView(this);
            try {
                f2 = Float.parseFloat(strArrSplit[i]) / 1000.0f;
            } catch (Exception unused) {
                f2 = 0.0f;
            }
            appCompatTextView.setText("¥" + f2);
            appCompatTextView.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
            appCompatTextView.setMaxLines(1);
            TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(appCompatTextView, 12, 16, 1, 2);
            appCompatTextView.setTextColor(Color.parseColor("#FF333333"));
            appCompatTextView.setTypeface((Typeface) null, 1);
            appCompatTextView.setGravity(17);
            AppCompatTextView appCompatTextView2 = new AppCompatTextView(this);
            appCompatTextView2.setText(strArrBm[i]);
            appCompatTextView2.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
            appCompatTextView2.setTextSize(2, 11.0f);
            linearLayoutCompat.setMinimumHeight(App.get().dp2Px(45));
            appCompatTextView2.setTextColor(Color.parseColor("#FF666666"));
            appCompatTextView2.setGravity(17);
            appCompatTextView2.setPadding(0, App.get().dp2Px(1), 0, 0);
            linearLayoutCompat.addView(appCompatTextView);
            linearLayoutCompat.addView(appCompatTextView2);
            this.D = 1;
            linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: bv.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HairdryerBleDeviceDirectActivity.z(this.b, i, strArrSplit, view);
                }
            });
            this.f363bk.addView(linearLayoutCompat);
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void G() {
        BleRecoderData bleRecoderDataH = h(this.A.bq(BleProtocol.h(), BleProtocol.FunctionCode.COLLECT_DATA_RESP));
        if (bleRecoderDataH != null) {
            this.B = bleRecoderDataH.a();
            this.f376bx.j(this.f367bo.b(), this.f367bo.g(), this.f367bo.d(), this.f369bq.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            return;
        }
        r0.e.e();
        this.ak.setEnabled(true);
        this.ak.setBackgroundResource(ao.d.w);
        j.c().f("设备无响应");
        finish();
    }

    private void H() {
        if (this.f367bo == null || this.f369bq == null) {
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(this.f370br));
        BigDecimal bigDecimal2 = new BigDecimal("1000");
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
        BigDecimal bigDecimalAdd = new BigDecimal(this.f369bq.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.f369bq.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
        BigDecimal bigDecimalDivide2 = bigDecimalDivide.multiply(new BigDecimal(String.valueOf(this.f372bt))).divide(new BigDecimal("100"), 10, roundingMode);
        if (bigDecimalAdd.compareTo(bigDecimalDivide2) >= 0) {
            this.f351at.setText("0元");
            return;
        }
        BigDecimal bigDecimalSubtract = bigDecimalDivide2.subtract(bigDecimalAdd);
        this.f351at.setText(bigDecimalSubtract.setScale(3, RoundingMode.DOWN) + "元");
    }

    private void J() {
        int childCount = this.f363bk.getChildCount();
        an anVar = this.f367bo;
        boolean z = anVar != null && "4".equals(anVar.f());
        for (int i = 0; i < childCount; i++) {
            this.f363bk.getChildAt(i).setBackgroundResource(i == this.F ? z ? ao.d.p : ao.d.o : z ? ao.d.r : ao.d.q);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void aa(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity, n0.e eVar) {
        hairdryerBleDeviceDirectActivity.getClass();
        r0.e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(hairdryerBleDeviceDirectActivity, "操作异常", eVar.b(), hairdryerBleDeviceDirectActivity.new g());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            hairdryerBleDeviceDirectActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            hairdryerBleDeviceDirectActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ab(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity, h hVar) {
        hairdryerBleDeviceDirectActivity.getClass();
        r0.e.e();
        hairdryerBleDeviceDirectActivity.ak.setText("正在结算请稍后");
        if (hVar.i().equals("结算中")) {
            r0.e.l(hairdryerBleDeviceDirectActivity);
            new Handler(Looper.getMainLooper()).postDelayed(hairdryerBleDeviceDirectActivity.new e(), 2000L);
            return;
        }
        hairdryerBleDeviceDirectActivity.f359bg.setVisibility(8);
        hairdryerBleDeviceDirectActivity.bf.setVisibility(0);
        hairdryerBleDeviceDirectActivity.ak.setVisibility(8);
        hairdryerBleDeviceDirectActivity.f368bp = hVar;
        String str = String.format("消费金额：%s元 \n消费设备：%s \n消费时间：%s", hVar.h(), hairdryerBleDeviceDirectActivity.f367bo.e(), hVar.g());
        TextView textView = hairdryerBleDeviceDirectActivity.f353av;
        if (textView != null) {
            textView.setText(str);
        }
        hairdryerBleDeviceDirectActivity.f349ar.setText("订单已结束");
        hairdryerBleDeviceDirectActivity.f365bm.setVisibility(0);
        hairdryerBleDeviceDirectActivity.f366bn.setVisibility(0);
        hairdryerBleDeviceDirectActivity.f375bw.ah();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ad(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity, BleCreateXfOrderBean bleCreateXfOrderBean) {
        BleErrorCode.CreateOrderResult createOrderResultB = BleErrorCode.b(hairdryerBleDeviceDirectActivity.A.bq(BaseActivity.k(bleCreateXfOrderBean.b()), BleProtocol.FunctionCode.SEND_ORDER_RESP), 0, Integer.parseInt(hairdryerBleDeviceDirectActivity.f367bo.g()), Integer.parseInt(hairdryerBleDeviceDirectActivity.f367bo.d()));
        if (createOrderResultB.success) {
            hairdryerBleDeviceDirectActivity.B = String.valueOf(createOrderResultB.data.b());
            hairdryerBleDeviceDirectActivity.f376bx.i(hairdryerBleDeviceDirectActivity.f367bo.b(), hairdryerBleDeviceDirectActivity.f367bo.g(), String.valueOf(hairdryerBleDeviceDirectActivity.f369bq.b()), hairdryerBleDeviceDirectActivity.f367bo.d(), Integer.valueOf(createOrderResultB.data.b()), String.valueOf(createOrderResultB.data.c()));
        } else if (bleCreateXfOrderBean.a() == null) {
            r0.e.e();
            j.c().f("订单信息异常，请重试");
            hairdryerBleDeviceDirectActivity.finish();
        } else {
            r0.e.m(hairdryerBleDeviceDirectActivity, "创建订单失败,正在取消...");
            String strD = BleErrorCode.d(createOrderResultB.errorCode);
            hairdryerBleDeviceDirectActivity.K = createOrderResultB.errorCode;
            hairdryerBleDeviceDirectActivity.f373bu.s(hairdryerBleDeviceDirectActivity.f367bo.b(), String.valueOf(hairdryerBleDeviceDirectActivity.f369bq.k()), hairdryerBleDeviceDirectActivity.f367bo.d(), String.valueOf(bleCreateXfOrderBean.a()), strD);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity) {
        hairdryerBleDeviceDirectActivity.getClass();
        r0.e.e();
        hairdryerBleDeviceDirectActivity.A.aj();
        j.c().f("连接超时，设备可能正在被其他用户使用或设备不在线");
        hairdryerBleDeviceDirectActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void af(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity, BleRandomRsnBean bleRandomRsnBean) {
        String strBq = hairdryerBleDeviceDirectActivity.A.bq(BaseActivity.k(bleRandomRsnBean.a()), BleProtocol.FunctionCode.CONFIRM_ORDER_RESP);
        r0.e.e();
        int i = Integer.parseInt(hairdryerBleDeviceDirectActivity.f367bo.g());
        int i2 = Integer.parseInt(hairdryerBleDeviceDirectActivity.f367bo.d());
        String str = hairdryerBleDeviceDirectActivity.B;
        BleErrorCode.ConfirmOrderResult confirmOrderResultA = BleErrorCode.a(strBq, (str == null || str.isEmpty()) ? 0 : Integer.parseInt(hairdryerBleDeviceDirectActivity.B), i, i2);
        if (confirmOrderResultA.success) {
            hairdryerBleDeviceDirectActivity.C = 1;
            hairdryerBleDeviceDirectActivity.bk();
            RecentlyUsedActivity.ah(hairdryerBleDeviceDirectActivity.f367bo);
            hairdryerBleDeviceDirectActivity.f374bv.f(hairdryerBleDeviceDirectActivity.f369bq.k(), hairdryerBleDeviceDirectActivity.f369bq.b(), 1, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bv.k
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return HairdryerBleDeviceDirectActivity.y((x0.t) obj);
                }
            }).findFirst().get().b());
            return;
        }
        String str2 = hairdryerBleDeviceDirectActivity.B;
        if (str2 == null || str2.isEmpty() || "null".equals(hairdryerBleDeviceDirectActivity.B)) {
            r0.e.e();
            j.c().f("订单信息异常，请重试");
            hairdryerBleDeviceDirectActivity.finish();
        } else {
            r0.e.m(hairdryerBleDeviceDirectActivity, "确认消费订单失败,正在取消...");
            String strC = BleErrorCode.c(confirmOrderResultA.errorCode);
            hairdryerBleDeviceDirectActivity.K = confirmOrderResultA.errorCode;
            hairdryerBleDeviceDirectActivity.f373bu.s(hairdryerBleDeviceDirectActivity.f367bo.b(), String.valueOf(hairdryerBleDeviceDirectActivity.f369bq.k()), hairdryerBleDeviceDirectActivity.f367bo.d(), String.valueOf(hairdryerBleDeviceDirectActivity.B), strC);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void am(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity, x0.d dVar) {
        String strBq = hairdryerBleDeviceDirectActivity.A.bq(BleProtocol.b(5, new byte[]{5}), BleProtocol.FunctionCode.DEL_RECORD_RESP);
        r0.e.e();
        if (strBq == null || !strBq.substring(12, 14).equals(BleErrorCode.RETURN_SUCCESS)) {
            j.c().f("取消记录失败！");
            hairdryerBleDeviceDirectActivity.finish();
        } else if (hairdryerBleDeviceDirectActivity.C == 1) {
            hairdryerBleDeviceDirectActivity.f373bu.ad(hairdryerBleDeviceDirectActivity.f367bo.g(), hairdryerBleDeviceDirectActivity.B);
        }
    }

    public static /* synthetic */ void ap(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity, String str) {
        hairdryerBleDeviceDirectActivity.getClass();
        r0.e.e();
        if (hairdryerBleDeviceDirectActivity.K != null) {
            u0.a.j(hairdryerBleDeviceDirectActivity, "蓝牙连接异常", hairdryerBleDeviceDirectActivity.K + "：已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", hairdryerBleDeviceDirectActivity.new f());
        }
    }

    private String[] bm() {
        return this.f367bo.a().split(",");
    }

    private void bo() {
        this.A.br(new a());
    }

    public static /* synthetic */ void x(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity, Boolean bool) {
        hairdryerBleDeviceDirectActivity.getClass();
        hairdryerBleDeviceDirectActivity.f369bq = App.get().getUserinfoBean();
        hairdryerBleDeviceDirectActivity.F();
    }

    public static /* synthetic */ boolean y(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public static /* synthetic */ void z(HairdryerBleDeviceDirectActivity hairdryerBleDeviceDirectActivity, int i, String[] strArr, View view) {
        hairdryerBleDeviceDirectActivity.F = i;
        hairdryerBleDeviceDirectActivity.D = i + 1;
        try {
            hairdryerBleDeviceDirectActivity.f370br = Integer.valueOf(Integer.parseInt(strArr[i]));
        } catch (NumberFormatException unused) {
            hairdryerBleDeviceDirectActivity.f370br = 0;
        }
        hairdryerBleDeviceDirectActivity.J();
        hairdryerBleDeviceDirectActivity.I();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D() {
        if (this.C == 1) {
            r0.e.m(this, "正在结束订单...");
            this.ak.setEnabled(false);
            G();
            return;
        }
        r0.e.m(this, "正在创建订单...");
        if (this.f369bq.d().intValue() + this.f369bq.c().intValue() < (this.f370br.intValue() * this.f372bt.intValue()) / 100) {
            r0.e.e();
            this.f371bs = u(Integer.valueOf((this.f370br.intValue() - this.f369bq.d().intValue()) - this.f369bq.c().intValue()));
            if (App.get().getSysParaBean().e().intValue() == 1) {
                n.a(this.f369bq, this.ak, String.valueOf(this.f371bs), this, 1, 2);
                return;
            } else {
                u0.a.a(this, "余额不足是否充值", "/member/recharge");
                return;
            }
        }
        String strBq = this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP);
        if (strBq == null) {
            j.c().f("查询设备状态失败！");
            finish();
            return;
        }
        BleDeviceInfo bleDeviceInfoG = g(strBq);
        q0.h.a().c("查询设备信息：" + bleDeviceInfoG);
        r0.e.e();
        this.H = bleDeviceInfoG.b();
        String strB = bleDeviceInfoG.b();
        if (strB.equals(BleErrorCode.RETURN_SUCCESS) || strB.equals("01")) {
            bl(this.D);
            return;
        }
        if (strB.equals("30")) {
            j.c().f("订单未启动，请稍后再试");
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
        } else if (strB.equals("02") || bp(strB) || bn(strB)) {
            j.c().f("设备正在使用中，请稍后再试");
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
        } else if (bq(strB) || br(strB)) {
            bl(this.D);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0051 A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #2 {Exception -> 0x0058, blocks: (B:4:0x002f, B:6:0x0035, B:9:0x0044, B:11:0x004a, B:12:0x0051, B:7:0x003c), top: B:38:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x003c A[Catch: Exception -> 0x0058, TryCatch #2 {Exception -> 0x0058, blocks: (B:4:0x002f, B:6:0x0035, B:9:0x0044, B:11:0x004a, B:12:0x0051, B:7:0x003c), top: B:38:0x002f }] */
    public void F() {
        this.f348aq.setText(this.f367bo.e());
        this.bd.setVisibility(8);
        this.f361bi.setVisibility(8);
        this.f363bk.setColumnCount(2);
        String strK = this.f367bo.k();
        String strK2 = this.f367bo.k();
        if (strK != null) {
            try {
                if (strK.contains(",")) {
                    this.I = strK.split(",");
                } else {
                    this.I = new String[]{strK};
                }
                if (strK2 == null && strK2.contains(",")) {
                    this.J = strK2.split(",");
                } else {
                    this.J = new String[]{strK2};
                }
            } catch (Exception unused) {
                this.I = new String[]{"0"};
                this.J = new String[]{"0"};
            }
        } else {
            this.I = new String[]{strK};
            if (strK2 == null) {
                this.J = new String[]{strK2};
            } else {
                this.J = new String[]{strK2};
            }
        }
        E(this.f367bo.k());
        String[] strArr = this.I;
        if (strArr.length > 0) {
            try {
                this.f370br = Integer.valueOf(Integer.parseInt(strArr[0]));
            } catch (NumberFormatException unused2) {
                this.f370br = 0;
            }
        }
        if (this.f369bq != null) {
            try {
                BigDecimal bigDecimal = new BigDecimal(this.f369bq.d().toString());
                BigDecimal bigDecimal2 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalAdd = bigDecimal.divide(bigDecimal2, 10, roundingMode).add(new BigDecimal(this.f369bq.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                this.f355ax.setText(String.format("(可用余额：%.3f元)", Float.valueOf(bigDecimalAdd.floatValue())));
                BigDecimal bigDecimalDivide = new BigDecimal(this.f370br.intValue()).divide(new BigDecimal("1000"), 10, roundingMode).multiply(new BigDecimal(this.f372bt.intValue())).divide(new BigDecimal("100"), 10, roundingMode);
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f350as.setText(String.format("-%.3f元", bigDecimalDivide));
                    this.ak.setText("使用设备");
                } else {
                    this.f350as.setText(String.format("-%.3f元", bigDecimalAdd));
                    BigDecimal scale = bigDecimalDivide.subtract(bigDecimalAdd).setScale(3, RoundingMode.DOWN);
                    this.ak.setText("支付 ￥" + scale);
                }
            } catch (NumberFormatException unused3) {
                this.f355ax.setText("(可用余额：0.000元)");
            }
        } else {
            this.f355ax.setText("(可用余额：0.000元)");
        }
        this.C = -1;
        H();
    }

    public final void I() {
        if (this.f369bq != null) {
            try {
                BigDecimal bigDecimal = new BigDecimal(this.f369bq.d().toString());
                BigDecimal bigDecimal2 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalAdd = bigDecimal.divide(bigDecimal2, 10, roundingMode).add(new BigDecimal(this.f369bq.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                BigDecimal bigDecimalDivide = new BigDecimal(this.f370br.intValue()).divide(new BigDecimal("1000"), 10, roundingMode).multiply(new BigDecimal(this.f372bt.intValue())).divide(new BigDecimal("100"), 10, roundingMode);
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f350as.setText(String.format("-%.3f元", bigDecimalDivide));
                    this.ak.setText("使用设备");
                } else {
                    this.f350as.setText(String.format("-%.3f元", bigDecimalAdd));
                    BigDecimal scale = bigDecimalDivide.subtract(bigDecimalAdd).setScale(3, RoundingMode.DOWN);
                    this.ak.setText("支付 ￥" + scale);
                }
            } catch (NumberFormatException unused) {
                this.f350as.setText("0元");
            }
        }
        H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void ah() {
        j.c().f("连接设备中...");
        this.aj = true;
        bo();
        r0.e.e();
        r0.e.m(this, "正在加载数据...");
        this.A.af(this.f367bo.b(), null);
        ao(new Runnable() { // from class: bv.j
            @Override // java.lang.Runnable
            public final void run() {
                HairdryerBleDeviceDirectActivity.ae(this.b);
            }
        });
    }

    public final void bk() {
        if (this.C == 1) {
            String strValueOf = String.valueOf(((double) this.f370br.intValue()) / 1000.0d);
            this.f362bj.setVisibility(8);
            this.be.setVisibility(8);
            this.f359bg.setVisibility(0);
            this.f352au.setText("已付款 " + strValueOf + "元");
            this.f358ba.setText("设备名称：" + this.f367bo.e());
            this.bb.setText("设备类型：" + this.f367bo.c());
            this.bc.setVisibility(0);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            this.bc.setText("消费时间：" + simpleDateFormat.format(new Date()));
            this.bd.setVisibility(8);
            this.f349ar.setText("订单使用中");
            this.ak.setVisibility(8);
            p();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bl(int i) {
        this.D = i;
        r0.e.m(this, "正在启动设备");
        this.f376bx.e(this.f367bo.b(), this.f367bo.g(), String.valueOf(this.f369bq.b()), 0, this.f367bo.d(), Integer.valueOf(i));
    }

    public final boolean bn(String str) {
        return str.equals("34") || str.equals("35");
    }

    public final boolean bp(String str) {
        return str.equals("23") || str.equals("33");
    }

    public final boolean bq(String str) {
        return str.equals("21") || str.equals("31") || str.equals("34");
    }

    public final boolean br(String str) {
        return str.equals("22") || str.equals("32") || str.equals("35");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        super.initData();
        r0.e.m(this, "正在加载数据...");
        this.f367bo = u0.t.a(this.f377bz) ? new an() : (an) u0.g.d(this.f377bz, an.class);
        this.f369bq = App.get().getUserinfoBean();
        this.f373bu = j(b0.b.class);
        this.f376bx = j(BleVM.class);
        this.f374bv = j(bt.b.class);
        this.f375bw = j(b0.f.class);
        BleManager bleManagerAy = BleManager.ay(this);
        this.A = bleManagerAy;
        if (bleManagerAy.ax() != ConnectionState.READY) {
            ag();
            return;
        }
        F();
        String strA = u0.c.a(BleProtocol.c(Integer.parseInt(this.f367bo.g()), Integer.parseInt(this.f367bo.d())));
        BleDeviceInfo bleDeviceInfoG = g(this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG == null) {
            j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        if (!bleDeviceInfoG.a().equals(strA)) {
            this.A.bq(BleProtocol.f(Integer.parseInt(this.f367bo.g()), Integer.parseInt(this.f367bo.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
        }
        BleDeviceInfo bleDeviceInfoG2 = g(this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG2 == null) {
            j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        q0.h.a().c("查询设备信息：" + bleDeviceInfoG2);
        this.f349ar.setText(bleDeviceInfoG2.d());
        this.H = bleDeviceInfoG2.b();
        r0.e.e();
        String strB = bleDeviceInfoG2.b();
        if (strB.equals("30") || bp(strB) || bn(strB) || strB.equals("02")) {
            this.ak.setEnabled(false);
            this.ak.setBackgroundResource(ao.d.x);
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.c);
        this.f348aq = (TextView) findViewById(ao.e.f3);
        this.f349ar = (TextView) findViewById(ao.e.X2);
        this.f350as = (TextView) findViewById(ao.e.G2);
        this.f351at = (TextView) findViewById(ao.e.h1);
        this.f352au = (TextView) findViewById(ao.e.z2);
        this.f353av = (TextView) findViewById(ao.e.D1);
        this.f354aw = (TextView) findViewById(ao.e.D2);
        this.f355ax = (TextView) findViewById(ao.e.r1);
        this.f356ay = (TextView) findViewById(ao.e.F2);
        this.f357az = (TextView) findViewById(ao.e.E2);
        this.f358ba = (TextView) findViewById(ao.e.J1);
        this.bb = (TextView) findViewById(ao.e.P1);
        this.bc = (TextView) findViewById(ao.e.O1);
        this.bd = (TextView) findViewById(ao.e.N2);
        this.f364bl = (RelativeLayout) findViewById(ao.e.A);
        this.f361bi = findViewById(ao.e.f33b0);
        this.be = findViewById(ao.e.Z);
        this.bf = findViewById(ao.e.P);
        this.f359bg = findViewById(ao.e.f16a0);
        this.f360bh = findViewById(ao.e.O);
        this.f362bj = findViewById(ao.e.d0);
        this.f363bk = findViewById(ao.e.c0);
        this.ak = findViewById(ao.e.t);
        this.f365bm = findViewById(ao.e.q);
        this.f366bn = findViewById(ao.e.ab);
        r();
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.f365bm.setOnClickListener(new b());
        this.f366bn.setOnClickListener(new c());
        this.ak.setOnClickListener(new d());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        bo();
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bv.b
            public final void onChanged(Object obj) {
                HairdryerBleDeviceDirectActivity.x(this.a, (Boolean) obj);
            }
        });
        this.f373bu.al().observe(this, new Observer() { // from class: bv.c
            public final void onChanged(Object obj) {
                HairdryerBleDeviceDirectActivity.ab(this.a, (x0.h) obj);
            }
        });
        this.f376bx.f().observe(this, new Observer() { // from class: bv.d
            public final void onChanged(Object obj) {
                HairdryerBleDeviceDirectActivity.ad(this.a, (BleCreateXfOrderBean) obj);
            }
        });
        this.f376bx.g().observe(this, new Observer() { // from class: bv.e
            public final void onChanged(Object obj) {
                HairdryerBleDeviceDirectActivity.af(this.a, (BleRandomRsnBean) obj);
            }
        });
        this.f376bx.h().observe(this, new Observer() { // from class: bv.f
            public final void onChanged(Object obj) {
                HairdryerBleDeviceDirectActivity.am(this.a, (x0.d) obj);
            }
        });
        this.f373bu.aa().observe(this, new Observer() { // from class: bv.g
            public final void onChanged(Object obj) {
                HairdryerBleDeviceDirectActivity.ap(this.a, (String) obj);
            }
        });
        this.f376bx.a().observe(this, new Observer() { // from class: bv.h
            public final void onChanged(Object obj) {
                HairdryerBleDeviceDirectActivity.aa(this.a, (n0.e) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        this.A.as();
        super.onDestroy();
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void onResume() {
        super.onResume();
        if (this.G) {
            this.G = false;
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
        }
    }
}
