package com.yhwl.myapplication.main.activity.bluetool;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.TextViewCompat;
import androidx.gridlayout.widget.GridLayout;
import androidx.lifecycle.Observer;
import ao.f;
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
import com.yhwl.myapplication.main.activity.bluetool.WashingBleDeviceActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import q0.h;
import q0.j;
import r0.e;
import u0.g;
import u0.n;
import u0.t;
import x0.ae;
import x0.an;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/detailxiyi/ble")
public class WashingBleDeviceActivity extends BleBaseActivity {
    public BleDeviceInfo N;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public AppCompatTextView f495ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public AppCompatTextView f496aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public AppCompatTextView f497ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public AppCompatTextView f498as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public AppCompatTextView f499at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public AppCompatTextView f500au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public AppCompatTextView f501av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public AppCompatTextView f502aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public LinearLayoutCompat f503ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public LinearLayoutCompat f504ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public LinearLayoutCompat f505az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public GridLayout f506ba;
    public AppCompatTextView bb;
    public an bc;
    public ae be;
    public b0.b bf;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public BleVM f507bg;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public BleManager f508bh;
    public String bd = "";

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public String f509bi = null;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public String f510bj = null;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public boolean f511bk = false;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public int f512bl = -1;
    public int[] M = new int[0];

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public boolean f513bm = false;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public Integer f514bn = 0;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public Integer f515bo = 0;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public String f516bp = null;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public boolean f517bq = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (WashingBleDeviceActivity.this.f512bl < 0) {
                j.c().f("请先选择价格");
                return;
            }
            WashingBleDeviceActivity.this.f513bm = true;
            WashingBleDeviceActivity.this.ak.setEnabled(false);
            WashingBleDeviceActivity.this.ak.setBackgroundResource(ao.d.x);
            String[] strArrSplit = WashingBleDeviceActivity.this.bc.k().split(",");
            String str = (WashingBleDeviceActivity.this.f512bl < 0 || WashingBleDeviceActivity.this.f512bl >= strArrSplit.length) ? "1000" : strArrSplit[WashingBleDeviceActivity.this.f512bl];
            int iIntValue = WashingBleDeviceActivity.this.be.d().intValue();
            int iIntValue2 = WashingBleDeviceActivity.this.be.c().intValue();
            int i = Integer.parseInt(str);
            WashingBleDeviceActivity.this.f514bn = Integer.valueOf(i);
            if (iIntValue + iIntValue2 < i) {
                WashingBleDeviceActivity washingBleDeviceActivity = WashingBleDeviceActivity.this;
                washingBleDeviceActivity.f515bo = washingBleDeviceActivity.u(Integer.valueOf((i - iIntValue) - iIntValue2));
                if (App.get().getSysParaBean().e().intValue() != 1) {
                    u0.a.a(WashingBleDeviceActivity.this, "余额不足是否充值", "/member/recharge");
                    return;
                } else {
                    WashingBleDeviceActivity washingBleDeviceActivity2 = WashingBleDeviceActivity.this;
                    n.a(washingBleDeviceActivity2.be, washingBleDeviceActivity2.ak, String.valueOf(washingBleDeviceActivity2.f515bo), WashingBleDeviceActivity.this, 1, 2);
                    return;
                }
            }
            WashingBleDeviceActivity.this.ak.setEnabled(false);
            WashingBleDeviceActivity.this.ak.setBackgroundResource(ao.d.x);
            e.m(WashingBleDeviceActivity.this, "正在创建订单...");
            String strBq = WashingBleDeviceActivity.this.f508bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP);
            if (strBq == null) {
                e.e();
                j.c().f("查询设备状态失败！");
                WashingBleDeviceActivity.this.finish();
                return;
            }
            BleDeviceInfo bleDeviceInfoG = WashingBleDeviceActivity.this.g(strBq);
            h.a().c("查询设备信息：" + bleDeviceInfoG);
            e.e();
            if (bleDeviceInfoG == null) {
                j.c().f("设备信息解析失败！");
                WashingBleDeviceActivity.this.finish();
                return;
            }
            WashingBleDeviceActivity.this.N = bleDeviceInfoG;
            if (!bleDeviceInfoG.b().equals(BleErrorCode.RETURN_SUCCESS)) {
                j.c().f("设备当前不可用，请稍后再试");
                return;
            }
            WashingBleDeviceActivity.this.f511bk = true;
            e.m(WashingBleDeviceActivity.this, "正在启动设备");
            WashingBleDeviceActivity washingBleDeviceActivity3 = WashingBleDeviceActivity.this;
            washingBleDeviceActivity3.f507bg.e(washingBleDeviceActivity3.bc.b(), WashingBleDeviceActivity.this.bc.g(), String.valueOf(WashingBleDeviceActivity.this.be.b()), 0, WashingBleDeviceActivity.this.bc.d(), Integer.valueOf(WashingBleDeviceActivity.this.f512bl + 1));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WashingBleDeviceActivity.this.finish();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WashingBleDeviceActivity.this.finish();
        }
    }

    public class d implements BleManager.StateCallback {
        public d() {
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.WashingBleDeviceActivity] */
        /* JADX WARN: Type inference failed for: r0v7, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.WashingBleDeviceActivity] */
        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void a(ConnectionState connectionState) {
            if (connectionState == ConnectionState.CONNECTING) {
                WashingBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.n0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WashingBleDeviceActivity.d.e(this.b);
                    }
                });
                return;
            }
            if (connectionState == ConnectionState.ERROR) {
                ?? r1 = WashingBleDeviceActivity.this;
                if (!r1.aj) {
                    r1.runOnUiThread(new Runnable() { // from class: bv.o0
                        @Override // java.lang.Runnable
                        public final void run() {
                            WashingBleDeviceActivity.d.b(this.b);
                        }
                    });
                    WashingBleDeviceActivity.this.finish();
                    return;
                }
            }
            if (connectionState == ConnectionState.DISCONNECTED) {
                ?? r2 = WashingBleDeviceActivity.this;
                if (!r2.aj) {
                    r2.runOnUiThread(new Runnable() { // from class: bv.p0
                        @Override // java.lang.Runnable
                        public final void run() {
                            WashingBleDeviceActivity.d.d(this.b);
                        }
                    });
                    WashingBleDeviceActivity.this.finish();
                    return;
                }
            }
            if (connectionState == ConnectionState.READY) {
                WashingBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WashingBleDeviceActivity.d.c(this.b);
                    }
                });
                WashingBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WashingBleDeviceActivity.d.a(this.b);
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

        public static /* synthetic */ void b(d dVar) {
            WashingBleDeviceActivity washingBleDeviceActivity = WashingBleDeviceActivity.this;
            if (washingBleDeviceActivity.f344al) {
                washingBleDeviceActivity.f344al = false;
                e.e();
            }
            j.c().f("设备连接失败，请重试");
        }

        public static /* synthetic */ void c(d dVar) {
            WashingBleDeviceActivity.this.ai();
            WashingBleDeviceActivity washingBleDeviceActivity = WashingBleDeviceActivity.this;
            if (washingBleDeviceActivity.f344al) {
                washingBleDeviceActivity.f344al = false;
                e.e();
            }
        }

        public static /* synthetic */ void d(d dVar) {
            WashingBleDeviceActivity washingBleDeviceActivity = WashingBleDeviceActivity.this;
            if (washingBleDeviceActivity.f344al) {
                washingBleDeviceActivity.f344al = false;
                e.e();
            }
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.WashingBleDeviceActivity] */
        public static /* synthetic */ void e(d dVar) {
            ?? r2 = WashingBleDeviceActivity.this;
            if (r2.f344al) {
                return;
            }
            r2.f344al = true;
            e.n(r2, "正在重新连接设备...", false);
        }

        public static /* synthetic */ void a(d dVar) {
            WashingBleDeviceActivity.this.bu();
            String strA = u0.c.a(BleProtocol.c(Integer.parseInt(WashingBleDeviceActivity.this.bc.g()), Integer.parseInt(WashingBleDeviceActivity.this.bc.d())));
            BleDeviceInfo bleDeviceInfoG = WashingBleDeviceActivity.this.g(WashingBleDeviceActivity.this.f508bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG == null) {
                j.c().f("查询设备状态失败!");
                WashingBleDeviceActivity.this.finish();
                return;
            }
            if (!bleDeviceInfoG.a().equals(strA)) {
                WashingBleDeviceActivity.this.f508bh.bq(BleProtocol.f(Integer.parseInt(WashingBleDeviceActivity.this.bc.g()), Integer.parseInt(WashingBleDeviceActivity.this.bc.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
            }
            BleDeviceInfo bleDeviceInfoG2 = WashingBleDeviceActivity.this.g(WashingBleDeviceActivity.this.f508bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG2 == null) {
                j.c().f("查询设备状态失败!");
                WashingBleDeviceActivity.this.finish();
                return;
            }
            WashingBleDeviceActivity.this.N = bleDeviceInfoG2;
            h.a().c("查询设备信息：" + bleDeviceInfoG2);
            e.e();
            WashingBleDeviceActivity.this.f496aq.setText(bleDeviceInfoG2.d());
            if (bleDeviceInfoG2.b().equals("01")) {
                e.m(WashingBleDeviceActivity.this, "正在采集记录...");
                String strBq = WashingBleDeviceActivity.this.f508bh.bq(BleProtocol.d(), BleProtocol.FunctionCode.COLLECT_DATA_RESP);
                if (strBq == null) {
                    e.e();
                    j.c().f("获取记录失败!");
                    WashingBleDeviceActivity.this.finish();
                    return;
                }
                System.out.println("获取记录数据：" + strBq);
                BleRecoderData bleRecoderDataH = WashingBleDeviceActivity.this.h(strBq);
                WashingBleDeviceActivity washingBleDeviceActivity = WashingBleDeviceActivity.this;
                washingBleDeviceActivity.f507bg.j(washingBleDeviceActivity.bc.b(), WashingBleDeviceActivity.this.bc.g(), WashingBleDeviceActivity.this.bc.d(), WashingBleDeviceActivity.this.be.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            }
            if (bleDeviceInfoG2.b().equals("02")) {
                if (WashingBleDeviceActivity.this.bc.j().equals(WashingBleDeviceActivity.this.be.b().toString())) {
                    WashingBleDeviceActivity.this.bi();
                    return;
                }
                WashingBleDeviceActivity.this.f496aq.setText("设备正在使用中");
                WashingBleDeviceActivity.this.ak.setEnabled(false);
                WashingBleDeviceActivity.this.ak.setBackgroundResource(ao.d.x);
                return;
            }
            boolean z = WashingBleDeviceActivity.this.f512bl >= 0;
            WashingBleDeviceActivity.this.ak.setEnabled(z);
            WashingBleDeviceActivity.this.ak.setBackgroundResource(z ? ao.d.w : ao.d.x);
            if (z) {
                return;
            }
            WashingBleDeviceActivity.this.ak.setText("请选择价格");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void aa(WashingBleDeviceActivity washingBleDeviceActivity, BleRandomRsnBean bleRandomRsnBean) {
        String strBq = washingBleDeviceActivity.f508bh.bq(BaseActivity.k(bleRandomRsnBean.a()), BleProtocol.FunctionCode.CONFIRM_ORDER_RESP);
        e.e();
        int i = Integer.parseInt(washingBleDeviceActivity.bc.g());
        int i2 = Integer.parseInt(washingBleDeviceActivity.bc.d());
        String str = washingBleDeviceActivity.f509bi;
        BleErrorCode.ConfirmOrderResult confirmOrderResultA = BleErrorCode.a(strBq, (str == null || str.isEmpty()) ? 0 : Integer.parseInt(washingBleDeviceActivity.f509bi), i, i2);
        if (confirmOrderResultA.success) {
            washingBleDeviceActivity.f511bk = false;
            washingBleDeviceActivity.f510bj = null;
            washingBleDeviceActivity.bi();
            return;
        }
        washingBleDeviceActivity.f511bk = false;
        String strValueOf = washingBleDeviceActivity.f510bj;
        if (strValueOf == null) {
            strValueOf = String.valueOf(washingBleDeviceActivity.f509bi);
        }
        String str2 = strValueOf;
        if (str2.isEmpty() || "null".equals(str2)) {
            e.e();
            j.c().f("订单信息异常，请重试");
            washingBleDeviceActivity.finish();
        } else {
            e.m(washingBleDeviceActivity, "确认消费订单失败,正在取消...");
            String strC = BleErrorCode.c(confirmOrderResultA.errorCode);
            washingBleDeviceActivity.f516bp = confirmOrderResultA.errorCode;
            washingBleDeviceActivity.bf.s(washingBleDeviceActivity.bc.b(), String.valueOf(washingBleDeviceActivity.be.k()), washingBleDeviceActivity.bc.d(), str2, strC);
        }
    }

    public static /* synthetic */ void ab(WashingBleDeviceActivity washingBleDeviceActivity, Boolean bool) {
        washingBleDeviceActivity.getClass();
        washingBleDeviceActivity.be = App.get().getUserinfoBean();
        washingBleDeviceActivity.bu();
        washingBleDeviceActivity.bv();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ad(WashingBleDeviceActivity washingBleDeviceActivity) {
        washingBleDeviceActivity.getClass();
        e.e();
        washingBleDeviceActivity.f508bh.aj();
        j.c().f("连接超时，设备可能正在被其他用户使用或设备不在线");
        washingBleDeviceActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(WashingBleDeviceActivity washingBleDeviceActivity, x0.d dVar) {
        String strBq = washingBleDeviceActivity.f508bh.bq(BleProtocol.b(5, new byte[]{5}), BleProtocol.FunctionCode.DEL_RECORD_RESP);
        if (strBq != null && strBq.substring(12, 14).equals(BleErrorCode.RETURN_SUCCESS)) {
            washingBleDeviceActivity.w();
            return;
        }
        e.e();
        j.c().f("取消记录失败！");
        washingBleDeviceActivity.finish();
    }

    public static /* synthetic */ void af(WashingBleDeviceActivity washingBleDeviceActivity, String str) {
        washingBleDeviceActivity.getClass();
        e.e();
        if (washingBleDeviceActivity.f516bp != null) {
            u0.a.j(washingBleDeviceActivity, "蓝牙连接异常", washingBleDeviceActivity.f516bp + "：已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", washingBleDeviceActivity.new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bi() {
        this.f517bq = true;
        this.f505az.setVisibility(8);
        this.f504ay.setVisibility(8);
        this.f503ax.setVisibility(0);
        this.ak.setVisibility(8);
        String strValueOf = String.valueOf(((double) this.f514bn.intValue()) / 1000.0d);
        this.f497ar.setText("已付款 " + strValueOf + "元");
        this.f499at.setText("设备名称：" + this.bc.e());
        this.f500au.setText("设备类型：" + this.bc.c());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        this.f498as.setText("消费时间：" + simpleDateFormat.format(new Date()));
        this.f496aq.setText("订单使用中");
        p();
    }

    private String[] bj() {
        return this.bc.a().split(",");
    }

    private void bk() {
        this.f508bh.br(new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void bt(String str) {
        float f;
        String[] strArrSplit = str.split(",");
        String[] strArrBj = bj();
        this.M = new int[strArrSplit.length];
        int i = 0;
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            this.M[i2] = (strArrSplit.length - 1) - i2;
        }
        this.f506ba.setColumnCount(1);
        this.f506ba.removeAllViews();
        int iDp2Px = App.get().dp2Px(15);
        int i3 = 0;
        while (i3 < strArrSplit.length) {
            final int i4 = this.M[i3];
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
            linearLayoutCompat.setBackgroundResource(ao.d.r);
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
            appCompatTextView2.setText(strArrBj[i4]);
            appCompatTextView2.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
            appCompatTextView2.setTextSize(2, 11.0f);
            linearLayoutCompat.setMinimumHeight(App.get().dp2Px(45));
            appCompatTextView2.setTextColor(Color.parseColor("#FF666666"));
            appCompatTextView2.setGravity(17);
            appCompatTextView2.setPadding(0, App.get().dp2Px(1), 0, 0);
            linearLayoutCompat.addView(appCompatTextView);
            linearLayoutCompat.addView(appCompatTextView2);
            linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: bv.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WashingBleDeviceActivity.z(this.b, i4, view);
                }
            });
            this.f506ba.addView(linearLayoutCompat);
            i3++;
            i = 0;
        }
        bv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bu() {
        this.f506ba.setColumnCount(this.bc.k().split(",").length);
        this.f495ap.setText(this.bc.e());
        this.bb.setText(String.format("(可用余额：%.3f元)", new BigDecimal(this.be.d().toString()).add(new BigDecimal(this.be.c().toString())).divide(new BigDecimal("1000"), 10, RoundingMode.HALF_UP)));
    }

    private void bv() {
        an anVar = this.bc;
        if (anVar == null || this.be == null) {
            return;
        }
        if (this.f512bl < 0) {
            this.f501av.setText("-0.000元");
            this.f502aw.setText("-");
            this.ak.setText("请选择价格");
            this.ak.setEnabled(false);
            this.ak.setBackgroundResource(ao.d.x);
            return;
        }
        try {
            String[] strArrSplit = anVar.k().split(",");
            int i = this.f512bl;
            if (i < strArrSplit.length) {
                BigDecimal bigDecimal = new BigDecimal(strArrSplit[i]);
                BigDecimal bigDecimal2 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
                BigDecimal bigDecimalAdd = new BigDecimal(this.be.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.be.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f501av.setText("-" + String.format("%.3f", bigDecimalDivide) + "元");
                    this.f502aw.setText("0元");
                    this.ak.setText("使用设备");
                    return;
                }
                BigDecimal bigDecimalSubtract = bigDecimalDivide.subtract(bigDecimalAdd);
                this.f501av.setText(String.format("-%.3f元", bigDecimalAdd));
                BigDecimal scale = bigDecimalSubtract.setScale(3, RoundingMode.DOWN);
                this.f502aw.setText(scale + "元");
                this.ak.setText("支付 ￥" + scale);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private void bw() {
        int childCount = this.f506ba.getChildCount();
        an anVar = this.bc;
        boolean z = anVar != null && "4".equals(anVar.f());
        for (int i = 0; i < childCount; i++) {
            View childAt = this.f506ba.getChildAt(i);
            int[] iArr = this.M;
            childAt.setBackgroundResource((iArr.length <= i || iArr[i] != this.f512bl) ? z ? ao.d.r : ao.d.q : z ? ao.d.p : ao.d.o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x(WashingBleDeviceActivity washingBleDeviceActivity, BleCreateXfOrderBean bleCreateXfOrderBean) {
        washingBleDeviceActivity.getClass();
        washingBleDeviceActivity.f510bj = String.valueOf(bleCreateXfOrderBean.a());
        BleErrorCode.CreateOrderResult createOrderResultB = BleErrorCode.b(washingBleDeviceActivity.f508bh.bq(BaseActivity.k(bleCreateXfOrderBean.b()), BleProtocol.FunctionCode.SEND_ORDER_RESP), 0, Integer.parseInt(washingBleDeviceActivity.bc.g()), Integer.parseInt(washingBleDeviceActivity.bc.d()));
        if (createOrderResultB.success) {
            washingBleDeviceActivity.f509bi = String.valueOf(createOrderResultB.data.b());
            washingBleDeviceActivity.f507bg.i(washingBleDeviceActivity.bc.b(), washingBleDeviceActivity.bc.g(), String.valueOf(washingBleDeviceActivity.be.b()), washingBleDeviceActivity.bc.d(), Integer.valueOf(createOrderResultB.data.b()), String.valueOf(createOrderResultB.data.c()));
            return;
        }
        washingBleDeviceActivity.f511bk = false;
        String str = washingBleDeviceActivity.f510bj;
        if (str == null || str.isEmpty() || "null".equals(washingBleDeviceActivity.f510bj)) {
            e.e();
            j.c().f("订单信息异常，请重试");
            washingBleDeviceActivity.finish();
        } else {
            e.m(washingBleDeviceActivity, "创建订单失败,正在取消...");
            String strD = BleErrorCode.d(createOrderResultB.errorCode);
            washingBleDeviceActivity.f516bp = createOrderResultB.errorCode;
            washingBleDeviceActivity.bf.s(washingBleDeviceActivity.bc.b(), String.valueOf(washingBleDeviceActivity.be.k()), washingBleDeviceActivity.bc.d(), washingBleDeviceActivity.f510bj, strD);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(WashingBleDeviceActivity washingBleDeviceActivity, n0.e eVar) {
        washingBleDeviceActivity.getClass();
        e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(washingBleDeviceActivity, "操作异常", eVar.b(), washingBleDeviceActivity.new c());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            washingBleDeviceActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            washingBleDeviceActivity.finish();
        }
    }

    public static /* synthetic */ void z(WashingBleDeviceActivity washingBleDeviceActivity, int i, View view) {
        washingBleDeviceActivity.f512bl = i;
        washingBleDeviceActivity.bw();
        washingBleDeviceActivity.bv();
        BleDeviceInfo bleDeviceInfo = washingBleDeviceActivity.N;
        boolean z = bleDeviceInfo != null && BleErrorCode.RETURN_SUCCESS.equals(bleDeviceInfo.b());
        washingBleDeviceActivity.ak.setEnabled(z);
        washingBleDeviceActivity.ak.setBackgroundResource(z ? ao.d.w : ao.d.x);
        if (z) {
            return;
        }
        washingBleDeviceActivity.ak.setText(washingBleDeviceActivity.N != null ? "使用中" : "请稍候");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void ah() {
        j.c().f("连接设备中...");
        this.aj = true;
        bk();
        e.e();
        e.m(this, "正在加载数据...");
        this.f508bh.af(this.bc.b(), null);
        ao(new Runnable() { // from class: bv.m0
            @Override // java.lang.Runnable
            public final void run() {
                WashingBleDeviceActivity.ad(this.b);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        super.initData();
        this.bc = t.a(this.bd) ? new an() : (an) g.d(this.bd, an.class);
        this.be = App.get().getUserinfoBean();
        this.bf = j(b0.b.class);
        this.f507bg = j(BleVM.class);
        this.f508bh = BleManager.ay(this);
        bt(this.bc.k());
        if (this.f508bh.ax() != ConnectionState.READY) {
            ag();
            return;
        }
        bu();
        String strA = u0.c.a(BleProtocol.c(Integer.parseInt(this.bc.g()), Integer.parseInt(this.bc.d())));
        BleDeviceInfo bleDeviceInfoG = g(this.f508bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG == null) {
            j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        if (!bleDeviceInfoG.a().equals(strA)) {
            this.f508bh.bq(BleProtocol.f(Integer.parseInt(this.bc.g()), Integer.parseInt(this.bc.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
        }
        BleDeviceInfo bleDeviceInfoG2 = g(this.f508bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG2 == null) {
            j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        this.N = bleDeviceInfoG2;
        h.a().c("查询设备信息：" + bleDeviceInfoG2);
        e.e();
        this.f496aq.setText(bleDeviceInfoG2.d());
        if (bleDeviceInfoG2.b().equals("01")) {
            e.m(this, "正在采集记录...");
            String strBq = this.f508bh.bq(BleProtocol.d(), BleProtocol.FunctionCode.COLLECT_DATA_RESP);
            if (strBq == null) {
                e.e();
                j.c().f("获取记录失败!");
                finish();
                return;
            } else {
                System.out.println("获取记录数据：" + strBq);
                BleRecoderData bleRecoderDataH = h(strBq);
                this.f507bg.j(this.bc.b(), this.bc.g(), this.bc.d(), this.be.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            }
        }
        if (bleDeviceInfoG2.b().equals("02")) {
            if (this.bc.j().equals(this.be.b().toString())) {
                bi();
                return;
            }
            this.f496aq.setText("设备正在使用中");
            this.ak.setEnabled(false);
            this.ak.setBackgroundResource(ao.d.x);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.f75am);
        this.f495ap = findViewById(ao.e.f3);
        this.f496aq = findViewById(ao.e.X2);
        this.f497ar = findViewById(ao.e.z2);
        this.f499at = findViewById(ao.e.J1);
        this.f500au = findViewById(ao.e.P1);
        this.f498as = findViewById(ao.e.O1);
        this.f503ax = findViewById(ao.e.f16a0);
        this.f505az = findViewById(ao.e.d0);
        this.f506ba = findViewById(ao.e.c0);
        this.f504ay = findViewById(ao.e.Z);
        this.bb = findViewById(ao.e.r1);
        this.f501av = findViewById(ao.e.G2);
        this.f502aw = findViewById(ao.e.h1);
        AppCompatButton appCompatButtonFindViewById = findViewById(ao.e.t);
        this.ak = appCompatButtonFindViewById;
        appCompatButtonFindViewById.setText("请选择价格");
        this.ak.setEnabled(false);
        this.ak.setBackgroundResource(ao.d.x);
        e.m(this, "正在获取设备信息");
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ak.setOnClickListener(new a());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        bk();
        this.f507bg.h().observe(this, new Observer() { // from class: bv.g0
            public final void onChanged(Object obj) {
                WashingBleDeviceActivity.ae(this.a, (x0.d) obj);
            }
        });
        this.f507bg.f().observe(this, new Observer() { // from class: bv.h0
            public final void onChanged(Object obj) {
                WashingBleDeviceActivity.x(this.a, (BleCreateXfOrderBean) obj);
            }
        });
        this.f507bg.g().observe(this, new Observer() { // from class: bv.i0
            public final void onChanged(Object obj) {
                WashingBleDeviceActivity.aa(this.a, (BleRandomRsnBean) obj);
            }
        });
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bv.j0
            public final void onChanged(Object obj) {
                WashingBleDeviceActivity.ab(this.a, (Boolean) obj);
            }
        });
        this.bf.aa().observe(this, new Observer() { // from class: bv.k0
            public final void onChanged(Object obj) {
                WashingBleDeviceActivity.af(this.a, (String) obj);
            }
        });
        this.f507bg.a().observe(this, new Observer() { // from class: bv.l0
            public final void onChanged(Object obj) {
                WashingBleDeviceActivity.y(this.a, (n0.e) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        this.f508bh.as();
        super.onDestroy();
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void onResume() {
        super.onResume();
        if (this.f513bm) {
            this.f513bm = false;
            boolean z = this.f512bl >= 0;
            this.ak.setEnabled(z);
            this.ak.setBackgroundResource(z ? ao.d.w : ao.d.x);
            if (z) {
                return;
            }
            this.ak.setText("请选择价格");
        }
    }
}
