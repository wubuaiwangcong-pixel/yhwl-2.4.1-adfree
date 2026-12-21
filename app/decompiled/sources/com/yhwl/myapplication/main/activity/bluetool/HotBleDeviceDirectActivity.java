package com.yhwl.myapplication.main.activity.bluetool;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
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
import com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceDirectActivity;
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
@Route(path = "/device/detail/reshui/direct/ble")
public class HotBleDeviceDirectActivity extends BleBaseActivity {

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public AppCompatTextView f440ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public AppCompatTextView f441aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public AppCompatTextView f442ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public AppCompatTextView f443as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public AppCompatTextView f444at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public AppCompatTextView f445au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public AppCompatTextView f446av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public AppCompatTextView f447aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public LinearLayoutCompat f448ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public LinearLayoutCompat f449ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public LinearLayoutCompat f450az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public GridLayout f451ba;
    public AppCompatTextView bb;
    public an bc;
    public ae be;
    public b0.b bf;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public BleVM f452bg;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public BleManager f453bh;
    public String bd = "";

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public String f454bi = null;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public String f455bj = null;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public boolean f456bk = false;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public String[] f457bl = new String[0];

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public int f458bm = 0;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public boolean f459bn = false;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public Integer f460bo = 0;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public Integer f461bp = 0;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public String f462bq = null;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public boolean f463br = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HotBleDeviceDirectActivity.this.f459bn = true;
            HotBleDeviceDirectActivity.this.ak.setEnabled(false);
            HotBleDeviceDirectActivity.this.ak.setBackgroundResource(ao.d.x);
            String[] strArrSplit = HotBleDeviceDirectActivity.this.bc.k().split(",");
            String str = (HotBleDeviceDirectActivity.this.f458bm < 0 || HotBleDeviceDirectActivity.this.f458bm >= strArrSplit.length) ? "1000" : strArrSplit[HotBleDeviceDirectActivity.this.f458bm];
            int iIntValue = HotBleDeviceDirectActivity.this.be.d().intValue();
            int iIntValue2 = HotBleDeviceDirectActivity.this.be.c().intValue();
            int i = Integer.parseInt(str);
            HotBleDeviceDirectActivity.this.f460bo = Integer.valueOf(i);
            if (iIntValue + iIntValue2 < i) {
                HotBleDeviceDirectActivity hotBleDeviceDirectActivity = HotBleDeviceDirectActivity.this;
                hotBleDeviceDirectActivity.f461bp = hotBleDeviceDirectActivity.u(Integer.valueOf((i - iIntValue) - iIntValue2));
                if (App.get().getSysParaBean().e().intValue() != 1) {
                    u0.a.a(HotBleDeviceDirectActivity.this, "余额不足是否充值", "/member/recharge");
                    return;
                } else {
                    HotBleDeviceDirectActivity hotBleDeviceDirectActivity2 = HotBleDeviceDirectActivity.this;
                    n.a(hotBleDeviceDirectActivity2.be, hotBleDeviceDirectActivity2.ak, String.valueOf(hotBleDeviceDirectActivity2.f461bp), HotBleDeviceDirectActivity.this, 1, 2);
                    return;
                }
            }
            HotBleDeviceDirectActivity.this.ak.setEnabled(false);
            HotBleDeviceDirectActivity.this.ak.setBackgroundResource(ao.d.x);
            e.m(HotBleDeviceDirectActivity.this, "正在创建订单...");
            String strBq = HotBleDeviceDirectActivity.this.f453bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP);
            if (strBq == null) {
                e.e();
                j.c().f("查询设备状态失败！");
                HotBleDeviceDirectActivity.this.finish();
                return;
            }
            BleDeviceInfo bleDeviceInfoG = HotBleDeviceDirectActivity.this.g(strBq);
            h.a().c("查询设备信息：" + bleDeviceInfoG);
            e.e();
            if (bleDeviceInfoG == null) {
                j.c().f("设备信息解析失败！");
                HotBleDeviceDirectActivity.this.finish();
            } else if (bleDeviceInfoG.b().equals(BleErrorCode.RETURN_SUCCESS)) {
                HotBleDeviceDirectActivity.this.f456bk = true;
                e.m(HotBleDeviceDirectActivity.this, "正在启动设备");
                HotBleDeviceDirectActivity hotBleDeviceDirectActivity3 = HotBleDeviceDirectActivity.this;
                hotBleDeviceDirectActivity3.f452bg.e(hotBleDeviceDirectActivity3.bc.b(), HotBleDeviceDirectActivity.this.bc.g(), String.valueOf(HotBleDeviceDirectActivity.this.be.b()), 0, HotBleDeviceDirectActivity.this.bc.d(), Integer.valueOf(HotBleDeviceDirectActivity.this.f458bm + 1));
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HotBleDeviceDirectActivity.this.finish();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HotBleDeviceDirectActivity.this.finish();
        }
    }

    public class d implements BleManager.StateCallback {
        public d() {
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceDirectActivity] */
        /* JADX WARN: Type inference failed for: r0v7, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceDirectActivity] */
        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void a(ConnectionState connectionState) {
            if (connectionState == ConnectionState.CONNECTING) {
                HotBleDeviceDirectActivity.this.runOnUiThread(new Runnable() { // from class: bv.bh
                    @Override // java.lang.Runnable
                    public final void run() {
                        HotBleDeviceDirectActivity.d.b(this.b);
                    }
                });
                return;
            }
            if (connectionState == ConnectionState.ERROR) {
                ?? r1 = HotBleDeviceDirectActivity.this;
                if (!r1.aj) {
                    r1.runOnUiThread(new Runnable() { // from class: bv.bi
                        @Override // java.lang.Runnable
                        public final void run() {
                            HotBleDeviceDirectActivity.d.c(this.b);
                        }
                    });
                    HotBleDeviceDirectActivity.this.finish();
                    return;
                }
            }
            if (connectionState == ConnectionState.DISCONNECTED) {
                ?? r2 = HotBleDeviceDirectActivity.this;
                if (!r2.aj) {
                    r2.runOnUiThread(new Runnable() { // from class: bv.bj
                        @Override // java.lang.Runnable
                        public final void run() {
                            HotBleDeviceDirectActivity.d.e(this.b);
                        }
                    });
                    HotBleDeviceDirectActivity.this.finish();
                    return;
                }
            }
            if (connectionState == ConnectionState.READY) {
                HotBleDeviceDirectActivity.this.runOnUiThread(new Runnable() { // from class: bv.bk
                    @Override // java.lang.Runnable
                    public final void run() {
                        HotBleDeviceDirectActivity.d.d(this.b);
                    }
                });
                HotBleDeviceDirectActivity.this.runOnUiThread(new Runnable() { // from class: bv.bl
                    @Override // java.lang.Runnable
                    public final void run() {
                        HotBleDeviceDirectActivity.d.a(this.b);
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

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceDirectActivity] */
        public static /* synthetic */ void b(d dVar) {
            ?? r2 = HotBleDeviceDirectActivity.this;
            if (r2.f344al) {
                return;
            }
            r2.f344al = true;
            e.n(r2, "正在重新连接设备...", false);
        }

        public static /* synthetic */ void c(d dVar) {
            HotBleDeviceDirectActivity hotBleDeviceDirectActivity = HotBleDeviceDirectActivity.this;
            if (hotBleDeviceDirectActivity.f344al) {
                hotBleDeviceDirectActivity.f344al = false;
                e.e();
            }
            j.c().f("设备连接失败，请重试");
        }

        public static /* synthetic */ void d(d dVar) {
            HotBleDeviceDirectActivity.this.ai();
            HotBleDeviceDirectActivity hotBleDeviceDirectActivity = HotBleDeviceDirectActivity.this;
            if (hotBleDeviceDirectActivity.f344al) {
                hotBleDeviceDirectActivity.f344al = false;
                e.e();
            }
        }

        public static /* synthetic */ void e(d dVar) {
            HotBleDeviceDirectActivity hotBleDeviceDirectActivity = HotBleDeviceDirectActivity.this;
            if (hotBleDeviceDirectActivity.f344al) {
                hotBleDeviceDirectActivity.f344al = false;
                e.e();
            }
        }

        public static /* synthetic */ void a(d dVar) {
            HotBleDeviceDirectActivity.this.bu();
            String strA = u0.c.a(BleProtocol.c(Integer.parseInt(HotBleDeviceDirectActivity.this.bc.g()), Integer.parseInt(HotBleDeviceDirectActivity.this.bc.d())));
            BleDeviceInfo bleDeviceInfoG = HotBleDeviceDirectActivity.this.g(HotBleDeviceDirectActivity.this.f453bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG == null) {
                j.c().f("查询设备状态失败!");
                HotBleDeviceDirectActivity.this.finish();
                return;
            }
            if (!bleDeviceInfoG.a().equals(strA)) {
                HotBleDeviceDirectActivity.this.f453bh.bq(BleProtocol.f(Integer.parseInt(HotBleDeviceDirectActivity.this.bc.g()), Integer.parseInt(HotBleDeviceDirectActivity.this.bc.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
            }
            BleDeviceInfo bleDeviceInfoG2 = HotBleDeviceDirectActivity.this.g(HotBleDeviceDirectActivity.this.f453bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG2 == null) {
                j.c().f("查询设备状态失败!");
                HotBleDeviceDirectActivity.this.finish();
                return;
            }
            h.a().c("查询设备信息：" + bleDeviceInfoG2);
            e.e();
            HotBleDeviceDirectActivity.this.f441aq.setText(bleDeviceInfoG2.d());
            if (bleDeviceInfoG2.b().equals("01")) {
                e.m(HotBleDeviceDirectActivity.this, "正在采集记录...");
                String strBq = HotBleDeviceDirectActivity.this.f453bh.bq(BleProtocol.d(), BleProtocol.FunctionCode.COLLECT_DATA_RESP);
                if (strBq == null) {
                    e.e();
                    j.c().f("获取记录失败!");
                    HotBleDeviceDirectActivity.this.finish();
                    return;
                }
                System.out.println("获取记录数据：" + strBq);
                BleRecoderData bleRecoderDataH = HotBleDeviceDirectActivity.this.h(strBq);
                HotBleDeviceDirectActivity hotBleDeviceDirectActivity = HotBleDeviceDirectActivity.this;
                hotBleDeviceDirectActivity.f452bg.j(hotBleDeviceDirectActivity.bc.b(), HotBleDeviceDirectActivity.this.bc.g(), HotBleDeviceDirectActivity.this.bc.d(), HotBleDeviceDirectActivity.this.be.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            }
            if (bleDeviceInfoG2.b().equals("02")) {
                if (HotBleDeviceDirectActivity.this.bc.j().equals(HotBleDeviceDirectActivity.this.be.b().toString())) {
                    HotBleDeviceDirectActivity.this.bi();
                    return;
                }
                HotBleDeviceDirectActivity.this.f441aq.setText("设备正在使用中");
                HotBleDeviceDirectActivity.this.ak.setEnabled(false);
                HotBleDeviceDirectActivity.this.ak.setBackgroundResource(ao.d.x);
                return;
            }
            HotBleDeviceDirectActivity.this.ak.setEnabled(true);
            HotBleDeviceDirectActivity.this.ak.setBackgroundResource(ao.d.w);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void aa(HotBleDeviceDirectActivity hotBleDeviceDirectActivity, x0.d dVar) {
        String strBq = hotBleDeviceDirectActivity.f453bh.bq(BleProtocol.b(5, new byte[]{5}), BleProtocol.FunctionCode.DEL_RECORD_RESP);
        if (strBq != null && strBq.substring(12, 14).equals(BleErrorCode.RETURN_SUCCESS)) {
            hotBleDeviceDirectActivity.w();
            return;
        }
        e.e();
        j.c().f("取消记录失败！");
        hotBleDeviceDirectActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ab(HotBleDeviceDirectActivity hotBleDeviceDirectActivity) {
        hotBleDeviceDirectActivity.getClass();
        e.e();
        hotBleDeviceDirectActivity.f453bh.aj();
        j.c().f("连接超时，设备可能正在被其他用户使用或设备不在线");
        hotBleDeviceDirectActivity.finish();
    }

    public static /* synthetic */ void ad(HotBleDeviceDirectActivity hotBleDeviceDirectActivity, int i, View view) {
        hotBleDeviceDirectActivity.f458bm = i;
        hotBleDeviceDirectActivity.bw();
        hotBleDeviceDirectActivity.bv();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(HotBleDeviceDirectActivity hotBleDeviceDirectActivity, BleCreateXfOrderBean bleCreateXfOrderBean) {
        hotBleDeviceDirectActivity.getClass();
        hotBleDeviceDirectActivity.f455bj = String.valueOf(bleCreateXfOrderBean.a());
        BleErrorCode.CreateOrderResult createOrderResultB = BleErrorCode.b(hotBleDeviceDirectActivity.f453bh.bq(BaseActivity.k(bleCreateXfOrderBean.b()), BleProtocol.FunctionCode.SEND_ORDER_RESP), 0, Integer.parseInt(hotBleDeviceDirectActivity.bc.g()), Integer.parseInt(hotBleDeviceDirectActivity.bc.d()));
        if (createOrderResultB.success) {
            hotBleDeviceDirectActivity.f454bi = String.valueOf(createOrderResultB.data.b());
            hotBleDeviceDirectActivity.f452bg.i(hotBleDeviceDirectActivity.bc.b(), hotBleDeviceDirectActivity.bc.g(), String.valueOf(hotBleDeviceDirectActivity.be.b()), hotBleDeviceDirectActivity.bc.d(), Integer.valueOf(createOrderResultB.data.b()), String.valueOf(createOrderResultB.data.c()));
            return;
        }
        hotBleDeviceDirectActivity.f456bk = false;
        String str = hotBleDeviceDirectActivity.f455bj;
        if (str == null || str.isEmpty() || "null".equals(hotBleDeviceDirectActivity.f455bj)) {
            e.e();
            j.c().f("订单信息异常，请重试");
            hotBleDeviceDirectActivity.finish();
        } else {
            e.m(hotBleDeviceDirectActivity, "创建订单失败,正在取消...");
            String strD = BleErrorCode.d(createOrderResultB.errorCode);
            hotBleDeviceDirectActivity.f462bq = createOrderResultB.errorCode;
            hotBleDeviceDirectActivity.bf.s(hotBleDeviceDirectActivity.bc.b(), String.valueOf(hotBleDeviceDirectActivity.be.k()), hotBleDeviceDirectActivity.bc.d(), hotBleDeviceDirectActivity.f455bj, strD);
        }
    }

    public static /* synthetic */ void af(HotBleDeviceDirectActivity hotBleDeviceDirectActivity, Boolean bool) {
        hotBleDeviceDirectActivity.getClass();
        hotBleDeviceDirectActivity.be = App.get().getUserinfoBean();
        hotBleDeviceDirectActivity.bu();
        hotBleDeviceDirectActivity.bv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bi() {
        this.f463br = true;
        this.f450az.setVisibility(8);
        this.f449ay.setVisibility(8);
        this.f448ax.setVisibility(0);
        this.ak.setVisibility(8);
        String strValueOf = String.valueOf(((double) this.f460bo.intValue()) / 1000.0d);
        this.f442ar.setText("已付款 " + strValueOf + "元");
        this.f444at.setText("设备名称：" + this.bc.e());
        this.f445au.setText("设备类型：" + this.bc.c());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        this.f443as.setText("消费时间：" + simpleDateFormat.format(new Date()));
        this.f441aq.setText("订单使用中");
        p();
    }

    private String[] bj() {
        return this.bc.a().split(",");
    }

    private void bk() {
        this.f453bh.br(new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void bt(String str) {
        float f;
        String[] strArrSplit = str.split(",");
        String[] strArrBj = bj();
        this.f457bl = new String[strArrSplit.length];
        this.f451ba.removeAllViews();
        this.f451ba.setColumnCount(2);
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
            linearLayoutCompat.setBackgroundResource(i2 == this.f458bm ? ao.d.p : ao.d.r);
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
            appCompatTextView2.setText(strArrBj[i2]);
            appCompatTextView2.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
            appCompatTextView2.setTextSize(2, 11.0f);
            linearLayoutCompat.setMinimumHeight(App.get().dp2Px(45));
            appCompatTextView2.setTextColor(Color.parseColor("#FF666666"));
            appCompatTextView2.setGravity(17);
            appCompatTextView2.setPadding(0, App.get().dp2Px(1), 0, 0);
            linearLayoutCompat.addView(appCompatTextView);
            linearLayoutCompat.addView(appCompatTextView2);
            linearLayoutCompat.setOnClickListener(new View.OnClickListener() { // from class: bv.bf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HotBleDeviceDirectActivity.ad(this.b, i2, view);
                }
            });
            this.f451ba.addView(linearLayoutCompat);
            i2++;
            i = 0;
        }
        bv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bu() {
        this.f451ba.setColumnCount(this.bc.k().split(",").length);
        this.f440ap.setText(this.bc.e());
        this.bb.setText(String.format("(可用余额：%.3f元)", new BigDecimal(this.be.d().toString()).add(new BigDecimal(this.be.c().toString())).divide(new BigDecimal("1000"), 10, RoundingMode.HALF_UP)));
    }

    private void bv() {
        an anVar = this.bc;
        if (anVar == null || this.be == null) {
            return;
        }
        try {
            String[] strArrSplit = anVar.k().split(",");
            int i = this.f458bm;
            if (i < strArrSplit.length) {
                BigDecimal bigDecimal = new BigDecimal(strArrSplit[i]);
                BigDecimal bigDecimal2 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
                BigDecimal bigDecimalAdd = new BigDecimal(this.be.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.be.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f446av.setText("-" + String.format("%.3f", bigDecimalDivide) + "元");
                    this.f447aw.setText("0元");
                    this.ak.setText("使用设备");
                    return;
                }
                BigDecimal bigDecimalSubtract = bigDecimalDivide.subtract(bigDecimalAdd);
                this.f446av.setText(String.format("-%.3f元", bigDecimalAdd));
                BigDecimal scale = bigDecimalSubtract.setScale(3, RoundingMode.DOWN);
                this.f447aw.setText(scale + "元");
                this.ak.setText("支付 ￥" + scale);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private void bw() {
        int childCount = this.f451ba.getChildCount();
        an anVar = this.bc;
        boolean z = anVar != null && "4".equals(anVar.f());
        for (int i = 0; i < childCount; i++) {
            this.f451ba.getChildAt(i).setBackgroundResource(i == this.f458bm ? z ? ao.d.p : ao.d.o : z ? ao.d.r : ao.d.q);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x(HotBleDeviceDirectActivity hotBleDeviceDirectActivity, n0.e eVar) {
        hotBleDeviceDirectActivity.getClass();
        e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(hotBleDeviceDirectActivity, "操作异常", eVar.b(), hotBleDeviceDirectActivity.new c());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            hotBleDeviceDirectActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            hotBleDeviceDirectActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(HotBleDeviceDirectActivity hotBleDeviceDirectActivity, BleRandomRsnBean bleRandomRsnBean) {
        String strBq = hotBleDeviceDirectActivity.f453bh.bq(BaseActivity.k(bleRandomRsnBean.a()), BleProtocol.FunctionCode.CONFIRM_ORDER_RESP);
        e.e();
        int i = Integer.parseInt(hotBleDeviceDirectActivity.bc.g());
        int i2 = Integer.parseInt(hotBleDeviceDirectActivity.bc.d());
        String str = hotBleDeviceDirectActivity.f454bi;
        BleErrorCode.ConfirmOrderResult confirmOrderResultA = BleErrorCode.a(strBq, (str == null || str.isEmpty()) ? 0 : Integer.parseInt(hotBleDeviceDirectActivity.f454bi), i, i2);
        if (confirmOrderResultA.success) {
            hotBleDeviceDirectActivity.f456bk = false;
            hotBleDeviceDirectActivity.f455bj = null;
            hotBleDeviceDirectActivity.bi();
            return;
        }
        hotBleDeviceDirectActivity.f456bk = false;
        String strValueOf = hotBleDeviceDirectActivity.f455bj;
        if (strValueOf == null) {
            strValueOf = String.valueOf(hotBleDeviceDirectActivity.f454bi);
        }
        String str2 = strValueOf;
        if (str2.isEmpty() || "null".equals(str2)) {
            e.e();
            j.c().f("订单信息异常，请重试");
            hotBleDeviceDirectActivity.finish();
        } else {
            e.m(hotBleDeviceDirectActivity, "确认消费订单失败,正在取消...");
            String strC = BleErrorCode.c(confirmOrderResultA.errorCode);
            hotBleDeviceDirectActivity.f462bq = confirmOrderResultA.errorCode;
            hotBleDeviceDirectActivity.bf.s(hotBleDeviceDirectActivity.bc.b(), String.valueOf(hotBleDeviceDirectActivity.be.k()), hotBleDeviceDirectActivity.bc.d(), str2, strC);
        }
    }

    public static /* synthetic */ void z(HotBleDeviceDirectActivity hotBleDeviceDirectActivity, String str) {
        hotBleDeviceDirectActivity.getClass();
        e.e();
        if (hotBleDeviceDirectActivity.f462bq != null) {
            u0.a.j(hotBleDeviceDirectActivity, "蓝牙连接异常", hotBleDeviceDirectActivity.f462bq + "：已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", hotBleDeviceDirectActivity.new b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void ah() {
        j.c().f("连接设备中...");
        this.aj = true;
        bk();
        e.e();
        e.m(this, "正在加载数据...");
        this.f453bh.af(this.bc.b(), null);
        ao(new Runnable() { // from class: bv.bg
            @Override // java.lang.Runnable
            public final void run() {
                HotBleDeviceDirectActivity.ab(this.b);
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
        this.f452bg = j(BleVM.class);
        this.f453bh = BleManager.ay(this);
        bt(this.bc.k());
        if (this.f453bh.ax() != ConnectionState.READY) {
            ag();
            return;
        }
        bu();
        String strA = u0.c.a(BleProtocol.c(Integer.parseInt(this.bc.g()), Integer.parseInt(this.bc.d())));
        BleDeviceInfo bleDeviceInfoG = g(this.f453bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG == null) {
            j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        if (!bleDeviceInfoG.a().equals(strA)) {
            this.f453bh.bq(BleProtocol.f(Integer.parseInt(this.bc.g()), Integer.parseInt(this.bc.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
        }
        BleDeviceInfo bleDeviceInfoG2 = g(this.f453bh.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG2 == null) {
            j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        h.a().c("查询设备信息：" + bleDeviceInfoG2);
        e.e();
        this.f441aq.setText(bleDeviceInfoG2.d());
        if (bleDeviceInfoG2.b().equals("01")) {
            e.m(this, "正在采集记录...");
            String strBq = this.f453bh.bq(BleProtocol.d(), BleProtocol.FunctionCode.COLLECT_DATA_RESP);
            if (strBq == null) {
                e.e();
                j.c().f("获取记录失败!");
                finish();
                return;
            } else {
                System.out.println("获取记录数据：" + strBq);
                BleRecoderData bleRecoderDataH = h(strBq);
                this.f452bg.j(this.bc.b(), this.bc.g(), this.bc.d(), this.be.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            }
        }
        if (bleDeviceInfoG2.b().equals("02")) {
            if (this.bc.j().equals(this.be.b().toString())) {
                bi();
                return;
            }
            this.f441aq.setText("设备正在使用中");
            this.ak.setEnabled(false);
            this.ak.setBackgroundResource(ao.d.x);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.z);
        this.f440ap = findViewById(ao.e.f3);
        this.f441aq = findViewById(ao.e.X2);
        this.f442ar = findViewById(ao.e.z2);
        this.f444at = findViewById(ao.e.J1);
        this.f445au = findViewById(ao.e.P1);
        this.f443as = findViewById(ao.e.O1);
        this.f448ax = findViewById(ao.e.f16a0);
        this.f450az = findViewById(ao.e.d0);
        this.f451ba = findViewById(ao.e.c0);
        this.f449ay = findViewById(ao.e.Z);
        this.bb = findViewById(ao.e.r1);
        this.f446av = findViewById(ao.e.G2);
        this.f447aw = findViewById(ao.e.h1);
        this.ak = findViewById(ao.e.t);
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
        this.f452bg.h().observe(this, new Observer() { // from class: bv.az
            public final void onChanged(Object obj) {
                HotBleDeviceDirectActivity.aa(this.a, (x0.d) obj);
            }
        });
        this.f452bg.f().observe(this, new Observer() { // from class: bv.ba
            public final void onChanged(Object obj) {
                HotBleDeviceDirectActivity.ae(this.a, (BleCreateXfOrderBean) obj);
            }
        });
        this.f452bg.g().observe(this, new Observer() { // from class: bv.bb
            public final void onChanged(Object obj) {
                HotBleDeviceDirectActivity.y(this.a, (BleRandomRsnBean) obj);
            }
        });
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bv.bc
            public final void onChanged(Object obj) {
                HotBleDeviceDirectActivity.af(this.a, (Boolean) obj);
            }
        });
        this.bf.aa().observe(this, new Observer() { // from class: bv.bd
            public final void onChanged(Object obj) {
                HotBleDeviceDirectActivity.z(this.a, (String) obj);
            }
        });
        this.f452bg.a().observe(this, new Observer() { // from class: bv.be
            public final void onChanged(Object obj) {
                HotBleDeviceDirectActivity.x(this.a, (n0.e) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        this.f453bh.as();
        super.onDestroy();
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void onResume() {
        super.onResume();
        if (this.f459bn) {
            this.f459bn = false;
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
        }
    }
}
