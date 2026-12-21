package com.yhwl.myapplication.main.activity.bluetool;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.gridlayout.widget.GridLayout;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.umeng.analytics.pro.ek;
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
import com.yhwl.myapplication.main.activity.bluetool.OCTBleDeviceActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.function.Predicate;
import u0.n;
import x0.ae;
import x0.an;
import x0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/detail/OCTYK/Ble")
public class OCTBleDeviceActivity extends BleBaseActivity {
    public BleManager A;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public TextView f465aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public TextView f466ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public TextView f467as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public TextView f468at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public TextView f469au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public TextView f470av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public TextView f471aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public TextView f472ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public TextView f473ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public TextView f474az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public TextView f475ba;
    public TextView bb;
    public TextView bc;
    public TextView bd;
    public LinearLayoutCompat be;
    public LinearLayoutCompat bf;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public LinearLayoutCompat f476bg;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public LinearLayoutCompat f477bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public LinearLayoutCompat f478bi;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public LinearLayoutCompat f479bj;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public GridLayout f480bk;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public RelativeLayout f481bl;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public AppCompatButton f482bm;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public AppCompatButton f483bn;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public an f484bo;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public x0.h f485bp;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public ae f486bq;

    /* JADX INFO: renamed from: bu, reason: collision with root package name */
    public b0.b f490bu;

    /* JADX INFO: renamed from: bv, reason: collision with root package name */
    public bt.b f491bv;

    /* JADX INFO: renamed from: bw, reason: collision with root package name */
    public b0.f f492bw;

    /* JADX INFO: renamed from: bx, reason: collision with root package name */
    public BleVM f493bx;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public Integer f464ap = 0;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public Integer f487br = 0;

    /* JADX INFO: renamed from: bs, reason: collision with root package name */
    public Integer f488bs = 0;

    /* JADX INFO: renamed from: bt, reason: collision with root package name */
    public Integer f489bt = 100;

    /* JADX INFO: renamed from: bz, reason: collision with root package name */
    public String f494bz = "";
    public String B = null;
    public int C = -1;
    public int D = 0;
    public int E = 0;
    public String[] F = new String[0];
    public int G = 0;
    public boolean H = false;
    public String I = "";
    public String J = null;

    public class a implements DialogInterface.OnCancelListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            OCTBleDeviceActivity.this.ak.setEnabled(true);
            OCTBleDeviceActivity.this.ak.setBackgroundResource(ao.d.w);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.OCTBleDeviceActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean().f().intValue() != 8 || OCTBleDeviceActivity.this.f486bq.d().intValue() >= 0) {
                OCTBleDeviceActivity.this.finish();
                return;
            }
            ?? r7 = OCTBleDeviceActivity.this;
            if (r7.f485bp == null) {
                r7.finish();
                return;
            }
            r7.f488bs = Integer.valueOf(Math.abs(r7.f486bq.d().intValue()));
            if (OCTBleDeviceActivity.this.f488bs.intValue() % 1000 != 0) {
                OCTBleDeviceActivity oCTBleDeviceActivity = OCTBleDeviceActivity.this;
                oCTBleDeviceActivity.f488bs = Integer.valueOf(((oCTBleDeviceActivity.f488bs.intValue() + 9) / 10) * 10);
            }
            OCTBleDeviceActivity oCTBleDeviceActivity2 = OCTBleDeviceActivity.this;
            n.a(oCTBleDeviceActivity2.f486bq, oCTBleDeviceActivity2.f482bm, oCTBleDeviceActivity2.f488bs.toString(), OCTBleDeviceActivity.this, 1, 2);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/device/orderdetail", "data_json", u0.g.f(OCTBleDeviceActivity.this.f485bp));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
                OCTBleDeviceActivity.this.P();
            } else {
                OCTBleDeviceActivity.this.bq();
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OCTBleDeviceActivity.this.f464ap.intValue() >= 3) {
                q0.j.c().f("结束消费异常，请去个人中心查看记录");
                OCTBleDeviceActivity.this.f464ap = 0;
                OCTBleDeviceActivity.this.finish();
                return;
            }
            OCTBleDeviceActivity.this.f490bu.ad(OCTBleDeviceActivity.this.f486bq.k() + "", OCTBleDeviceActivity.this.B);
            Integer unused = OCTBleDeviceActivity.this.f464ap;
            OCTBleDeviceActivity oCTBleDeviceActivity = OCTBleDeviceActivity.this;
            oCTBleDeviceActivity.f464ap = Integer.valueOf(oCTBleDeviceActivity.f464ap.intValue() + 1);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OCTBleDeviceActivity.this.finish();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OCTBleDeviceActivity.this.finish();
        }
    }

    public class h implements BleManager.StateCallback {
        public h() {
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.OCTBleDeviceActivity] */
        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void a(ConnectionState connectionState) {
            if (connectionState == ConnectionState.CONNECTING) {
                OCTBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OCTBleDeviceActivity.h.b(this.b);
                    }
                });
                return;
            }
            if (connectionState == ConnectionState.ERROR) {
                OCTBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OCTBleDeviceActivity.h.c(this.b);
                    }
                });
                OCTBleDeviceActivity.this.finish();
                return;
            }
            if (connectionState == ConnectionState.DISCONNECTED) {
                ?? r1 = OCTBleDeviceActivity.this;
                if (!r1.aj) {
                    r1.runOnUiThread(new Runnable() { // from class: bv.c0
                        @Override // java.lang.Runnable
                        public final void run() {
                            OCTBleDeviceActivity.h.d(this.b);
                        }
                    });
                    OCTBleDeviceActivity.this.finish();
                    return;
                }
            }
            ConnectionState connectionState2 = ConnectionState.READY;
            if (connectionState == connectionState2) {
                OCTBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OCTBleDeviceActivity.h.e(this.b);
                    }
                });
                if (OCTBleDeviceActivity.this.A.ax() == connectionState2) {
                    OCTBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.e0
                        @Override // java.lang.Runnable
                        public final void run() {
                            OCTBleDeviceActivity.h.a(this.b);
                        }
                    });
                }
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

        /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.OCTBleDeviceActivity] */
        public static /* synthetic */ void b(h hVar) {
            ?? r1 = OCTBleDeviceActivity.this;
            if (r1.f344al) {
                return;
            }
            r1.f344al = true;
            r0.e.n(r1, "正在重新连接设备...", false);
            OCTBleDeviceActivity.this.ak.setEnabled(false);
            OCTBleDeviceActivity.this.ak.setBackgroundResource(ao.d.x);
        }

        public static /* synthetic */ void c(h hVar) {
            OCTBleDeviceActivity oCTBleDeviceActivity = OCTBleDeviceActivity.this;
            if (oCTBleDeviceActivity.f344al) {
                oCTBleDeviceActivity.f344al = false;
                r0.e.e();
            }
            q0.j.c().f("设备连接失败，请重试");
        }

        public static /* synthetic */ void d(h hVar) {
            OCTBleDeviceActivity oCTBleDeviceActivity = OCTBleDeviceActivity.this;
            if (oCTBleDeviceActivity.f344al) {
                oCTBleDeviceActivity.f344al = false;
                r0.e.e();
            }
        }

        public static /* synthetic */ void e(h hVar) {
            OCTBleDeviceActivity.this.ai();
            OCTBleDeviceActivity oCTBleDeviceActivity = OCTBleDeviceActivity.this;
            if (oCTBleDeviceActivity.f344al) {
                oCTBleDeviceActivity.f344al = false;
                r0.e.e();
            }
        }

        public static /* synthetic */ void a(h hVar) {
            OCTBleDeviceActivity.this.R();
            String strA = u0.c.a(BleProtocol.c(Integer.parseInt(OCTBleDeviceActivity.this.f484bo.g()), Integer.parseInt(OCTBleDeviceActivity.this.f484bo.d())));
            BleDeviceInfo bleDeviceInfoG = OCTBleDeviceActivity.this.g(OCTBleDeviceActivity.this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG == null) {
                q0.j.c().f("查询设备状态失败!");
                OCTBleDeviceActivity.this.finish();
                return;
            }
            if (!bleDeviceInfoG.a().equals(strA)) {
                OCTBleDeviceActivity.this.A.bq(BleProtocol.f(Integer.parseInt(OCTBleDeviceActivity.this.f484bo.g()), Integer.parseInt(OCTBleDeviceActivity.this.f484bo.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
            }
            BleDeviceInfo bleDeviceInfoG2 = OCTBleDeviceActivity.this.g(OCTBleDeviceActivity.this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG2 == null) {
                q0.j.c().f("查询设备状态失败!");
                OCTBleDeviceActivity.this.finish();
                return;
            }
            q0.h.a().c("查询设备信息：" + bleDeviceInfoG2);
            OCTBleDeviceActivity.this.f466ar.setText(bleDeviceInfoG2.d());
            OCTBleDeviceActivity.this.I = bleDeviceInfoG2.b();
            r0.e.e();
            if (bleDeviceInfoG2.c().intValue() > 0) {
                r0.e.m(OCTBleDeviceActivity.this, "正在采集记录...");
                OCTBleDeviceActivity.this.D = bleDeviceInfoG2.c().intValue();
                OCTBleDeviceActivity.this.bt();
            }
            String strB = bleDeviceInfoG2.b();
            if (!strB.equals("30") && !OCTBleDeviceActivity.this.bz(strB) && !OCTBleDeviceActivity.this.bw(strB) && !strB.equals("02")) {
                OCTBleDeviceActivity.this.ak.setEnabled(true);
                OCTBleDeviceActivity.this.ak.setBackgroundResource(ao.d.w);
            } else {
                OCTBleDeviceActivity.this.ak.setEnabled(false);
                OCTBleDeviceActivity.this.ak.setBackgroundResource(ao.d.x);
            }
            OCTBleDeviceActivity oCTBleDeviceActivity = OCTBleDeviceActivity.this;
            oCTBleDeviceActivity.f490bu.t(oCTBleDeviceActivity.f486bq.k(), OCTBleDeviceActivity.this.f484bo.d(), OCTBleDeviceActivity.this.f486bq.b());
        }
    }

    public class i implements View.OnClickListener {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Dialog c;

        public i(boolean z, Dialog dialog) {
            this.b = z;
            this.c = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.b) {
                return;
            }
            this.c.dismiss();
            OCTBleDeviceActivity.this.bu(1);
        }
    }

    public class j implements View.OnClickListener {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Dialog c;

        public j(boolean z, Dialog dialog) {
            this.b = z;
            this.c = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.b) {
                return;
            }
            this.c.dismiss();
            OCTBleDeviceActivity.this.bu(2);
        }
    }

    private boolean A(String str) {
        return str.equals("02") || str.equals("21") || str.equals("22") || str.equals("23") || str.equals("31") || str.equals("32") || str.equals("33") || str.equals("34") || str.equals("35");
    }

    private boolean B(String str) {
        return str.equals("21") || str.equals("31") || str.equals("34");
    }

    private boolean C(String str) {
        return str.equals("22") || str.equals("32") || str.equals("35");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void P() {
        if (this.C == 1) {
            this.f490bu.t(this.f486bq.k(), this.f484bo.d(), this.f486bq.b());
            r0.e.m(this, "正在结束订单...");
            this.ak.setEnabled(false);
        } else {
            if (this.f486bq.d().intValue() + this.f486bq.c().intValue() >= (this.f487br.intValue() * this.f489bt.intValue()) / 100) {
                Q();
                return;
            }
            this.f488bs = u(Integer.valueOf((this.f487br.intValue() - this.f486bq.d().intValue()) - this.f486bq.c().intValue()));
            if (App.get().getSysParaBean().e().intValue() == 1) {
                n.a(this.f486bq, this.ak, String.valueOf(this.f488bs), this, 1, 2);
            } else {
                u0.a.a(this, "余额不足是否充值", "/member/recharge");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Q() {
        r0.e.m(this, "正在创建订单...");
        String strBq = this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP);
        if (strBq == null) {
            r0.e.e();
            q0.j.c().f("查询设备状态失败！");
            finish();
            return;
        }
        BleDeviceInfo bleDeviceInfoG = g(strBq);
        q0.h.a().c("查询设备信息：" + bleDeviceInfoG);
        r0.e.e();
        this.I = bleDeviceInfoG.b();
        String strB = bleDeviceInfoG.b();
        if (strB.equals(BleErrorCode.RETURN_SUCCESS) || strB.equals("01")) {
            S();
            return;
        }
        if (strB.equals("30")) {
            q0.j.c().f("订单未启动，请稍后再试");
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
        } else {
            if (bz(strB)) {
                u0.a.l(this, "确认提示", "有订单在使用，是否结束当前订单？", new Runnable() { // from class: bv.bp
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.T();
                    }
                });
                return;
            }
            if (B(strB) || C(strB)) {
                S();
            } else if (strB.equals("02")) {
                q0.j.c().f("不能支付，其他人订单在使用中");
                this.ak.setEnabled(true);
                this.ak.setBackgroundResource(ao.d.w);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void S() {
        Dialog dialog = new Dialog(this);
        View viewInflate = LayoutInflater.from(this).inflate(ao.f.f83au, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.8d);
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        TextView textView = (TextView) viewInflate.findViewById(ao.e.u);
        TextView textView2 = (TextView) viewInflate.findViewById(ao.e.y);
        boolean zB = B(this.I);
        boolean zC = C(this.I);
        if (zB) {
            textView.setEnabled(false);
            textView.setAlpha(0.5f);
            textView.setTextColor(getResources().getColor(ao.c.m));
        } else {
            textView.setEnabled(true);
            textView.setAlpha(1.0f);
            textView.setTextColor(getResources().getColor(ao.c.e));
        }
        if (zC) {
            textView2.setEnabled(false);
            textView2.setAlpha(0.5f);
            textView2.setTextColor(getResources().getColor(ao.c.m));
        } else {
            textView2.setEnabled(true);
            textView2.setAlpha(1.0f);
            textView2.setTextColor(getResources().getColor(ao.c.e));
        }
        textView.setOnClickListener(new i(zB, dialog));
        textView2.setOnClickListener(new j(zC, dialog));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setOnCancelListener(new a());
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void T() {
        BleRecoderData bleRecoderDataH = h(this.A.bq(BleProtocol.i(Integer.valueOf(Integer.parseInt(this.B))), BleProtocol.FunctionCode.COLLECT_DATA_RESP));
        if (bleRecoderDataH != null) {
            this.B = bleRecoderDataH.a();
            this.f493bx.j(this.f484bo.b(), this.f484bo.g(), this.f484bo.d(), this.f486bq.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            return;
        }
        r0.e.e();
        this.ak.setEnabled(true);
        this.ak.setBackgroundResource(ao.d.w);
        q0.j.c().f("设备无响应");
        finish();
    }

    private void U() {
        if (this.f484bo == null || this.f486bq == null) {
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(this.f487br));
        BigDecimal bigDecimal2 = new BigDecimal("1000");
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
        BigDecimal bigDecimalAdd = new BigDecimal(this.f486bq.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.f486bq.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
        BigDecimal bigDecimalDivide2 = bigDecimalDivide.multiply(new BigDecimal(String.valueOf(this.f489bt))).divide(new BigDecimal("100"), 10, roundingMode);
        if (bigDecimalAdd.compareTo(bigDecimalDivide2) >= 0) {
            this.f468at.setText("0元");
            return;
        }
        BigDecimal bigDecimalSubtract = bigDecimalDivide2.subtract(bigDecimalAdd);
        this.f468at.setText(bigDecimalSubtract.setScale(3, RoundingMode.DOWN) + "元");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void aa(OCTBleDeviceActivity oCTBleDeviceActivity) {
        oCTBleDeviceActivity.getClass();
        r0.e.e();
        oCTBleDeviceActivity.A.aj();
        q0.j.c().f("连接超时，设备可能正在被其他用户使用或设备不在线");
        oCTBleDeviceActivity.finish();
    }

    public static /* synthetic */ boolean ab(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public static /* synthetic */ void ad(OCTBleDeviceActivity oCTBleDeviceActivity, Boolean bool) {
        oCTBleDeviceActivity.getClass();
        oCTBleDeviceActivity.f486bq = App.get().getUserinfoBean();
        oCTBleDeviceActivity.R();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(OCTBleDeviceActivity oCTBleDeviceActivity, BleRandomRsnBean bleRandomRsnBean) {
        BleDeviceInfo bleDeviceInfoG;
        String strBq = oCTBleDeviceActivity.A.bq(BaseActivity.k(bleRandomRsnBean.a()), BleProtocol.FunctionCode.CONFIRM_ORDER_RESP);
        int i2 = Integer.parseInt(oCTBleDeviceActivity.f484bo.g());
        int i3 = Integer.parseInt(oCTBleDeviceActivity.f484bo.d());
        String str = oCTBleDeviceActivity.B;
        BleErrorCode.ConfirmOrderResult confirmOrderResultA = BleErrorCode.a(strBq, (str == null || str.isEmpty()) ? 0 : Integer.parseInt(oCTBleDeviceActivity.B), i2, i3);
        if (!confirmOrderResultA.success) {
            String str2 = oCTBleDeviceActivity.B;
            if (str2 == null || str2.isEmpty() || "null".equals(oCTBleDeviceActivity.B)) {
                r0.e.e();
                q0.j.c().f("订单信息异常，请重试");
                oCTBleDeviceActivity.finish();
                return;
            } else {
                r0.e.m(oCTBleDeviceActivity, "确认消费订单失败,正在取消...");
                String strC = BleErrorCode.c(confirmOrderResultA.errorCode);
                oCTBleDeviceActivity.J = confirmOrderResultA.errorCode;
                oCTBleDeviceActivity.f490bu.s(oCTBleDeviceActivity.f484bo.b(), String.valueOf(oCTBleDeviceActivity.f486bq.k()), oCTBleDeviceActivity.f484bo.d(), String.valueOf(oCTBleDeviceActivity.B), strC);
                return;
            }
        }
        String strBq2 = oCTBleDeviceActivity.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP);
        if (strBq2 != null && (bleDeviceInfoG = oCTBleDeviceActivity.g(strBq2)) != null) {
            oCTBleDeviceActivity.I = bleDeviceInfoG.b();
            oCTBleDeviceActivity.f466ar.setText(bleDeviceInfoG.d());
        }
        oCTBleDeviceActivity.C = 1;
        oCTBleDeviceActivity.bs();
        RecentlyUsedActivity.ah(oCTBleDeviceActivity.f484bo);
        oCTBleDeviceActivity.f491bv.f(oCTBleDeviceActivity.f486bq.k(), oCTBleDeviceActivity.f486bq.b(), 1, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bv.bo
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OCTBleDeviceActivity.ab((x0.t) obj);
            }
        }).findFirst().get().b());
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        oCTBleDeviceActivity.br();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void af(OCTBleDeviceActivity oCTBleDeviceActivity, x0.d dVar) {
        String str = oCTBleDeviceActivity.B;
        if (str == null) {
            q0.j.c().f("操作异常，请重试");
            oCTBleDeviceActivity.finish();
            return;
        }
        String strBq = oCTBleDeviceActivity.A.bq(BleProtocol.a(Integer.valueOf(Integer.parseInt(str))), BleProtocol.FunctionCode.DEL_RECORD_RESP);
        if (strBq == null || !strBq.substring(12, 14).equals(BleErrorCode.RETURN_SUCCESS)) {
            r0.e.e();
            q0.j.c().f("取消记录失败！");
            oCTBleDeviceActivity.finish();
            return;
        }
        int i2 = oCTBleDeviceActivity.D;
        if (i2 <= 0) {
            r0.e.e();
            if (oCTBleDeviceActivity.C == 1) {
                oCTBleDeviceActivity.f490bu.ad(oCTBleDeviceActivity.f484bo.g(), oCTBleDeviceActivity.B);
                return;
            }
            return;
        }
        int i3 = i2 - 1;
        oCTBleDeviceActivity.D = i3;
        if (i3 > 0) {
            oCTBleDeviceActivity.bt();
        } else {
            oCTBleDeviceActivity.w();
        }
    }

    public static /* synthetic */ void am(OCTBleDeviceActivity oCTBleDeviceActivity, String str) {
        oCTBleDeviceActivity.getClass();
        r0.e.e();
        if (oCTBleDeviceActivity.J != null) {
            u0.a.j(oCTBleDeviceActivity, "蓝牙连接异常", oCTBleDeviceActivity.J + "：已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", oCTBleDeviceActivity.new f());
        }
    }

    public static /* synthetic */ void aq(OCTBleDeviceActivity oCTBleDeviceActivity, x0.g gVar) {
        if (oCTBleDeviceActivity.D > 0) {
            return;
        }
        oCTBleDeviceActivity.B = gVar.a();
        int i2 = oCTBleDeviceActivity.C;
        if (i2 == 1) {
            b0.b bVar = oCTBleDeviceActivity.f490bu;
            String strB = oCTBleDeviceActivity.f484bo.b();
            String str = oCTBleDeviceActivity.f486bq.k() + "";
            an anVar = oCTBleDeviceActivity.f484bo;
            bVar.at(strB, str, anVar != null ? anVar.d() : "", oCTBleDeviceActivity.B);
            return;
        }
        if ((i2 == -1 || i2 == 0) && !gVar.a().equals("0") && oCTBleDeviceActivity.A(oCTBleDeviceActivity.I)) {
            oCTBleDeviceActivity.f478bi.setVisibility(8);
            oCTBleDeviceActivity.be.setVisibility(8);
            oCTBleDeviceActivity.f476bg.setVisibility(0);
            String strValueOf = String.valueOf(((double) oCTBleDeviceActivity.f487br.intValue()) / 1000.0d);
            oCTBleDeviceActivity.f469au.setText("已预付 " + strValueOf + "元");
            oCTBleDeviceActivity.f475ba.setText("设备名称：" + oCTBleDeviceActivity.f484bo.e());
            oCTBleDeviceActivity.bb.setText("设备类型：" + oCTBleDeviceActivity.f484bo.c());
            oCTBleDeviceActivity.C = 1;
            oCTBleDeviceActivity.f466ar.setText(oCTBleDeviceActivity.bv(oCTBleDeviceActivity.I));
            oCTBleDeviceActivity.ak.setText("结束使用");
            oCTBleDeviceActivity.ak.setEnabled(true);
            oCTBleDeviceActivity.ak.setBackgroundResource(ao.d.w);
            oCTBleDeviceActivity.ak.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ar(OCTBleDeviceActivity oCTBleDeviceActivity, x0.h hVar) {
        oCTBleDeviceActivity.getClass();
        r0.e.e();
        oCTBleDeviceActivity.ak.setText("正在结算请稍后");
        if (hVar.i().equals("结算中")) {
            r0.e.l(oCTBleDeviceActivity);
            new Handler(Looper.getMainLooper()).postDelayed(oCTBleDeviceActivity.new e(), 2000L);
        } else {
            oCTBleDeviceActivity.f476bg.setVisibility(8);
            oCTBleDeviceActivity.bf.setVisibility(0);
            oCTBleDeviceActivity.ak.setVisibility(8);
            oCTBleDeviceActivity.f473ay.setVisibility(8);
            oCTBleDeviceActivity.f474az.setVisibility(8);
            oCTBleDeviceActivity.f485bp = hVar;
            String str = String.format("预扣金额：%s元 \n消费金额：%s元 \n消费设备：%s \n消费时间：%s", hVar.j(), hVar.h(), oCTBleDeviceActivity.f484bo.e(), hVar.g());
            TextView textView = oCTBleDeviceActivity.f470av;
            if (textView != null) {
                textView.setText(str);
            }
            oCTBleDeviceActivity.f466ar.setText("订单已结束");
            oCTBleDeviceActivity.f482bm.setVisibility(0);
            oCTBleDeviceActivity.f483bn.setVisibility(0);
            oCTBleDeviceActivity.p();
            oCTBleDeviceActivity.f492bw.ah();
        }
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        oCTBleDeviceActivity.br();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void as(OCTBleDeviceActivity oCTBleDeviceActivity, n0.e eVar) {
        oCTBleDeviceActivity.getClass();
        r0.e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(oCTBleDeviceActivity, "操作异常", eVar.b(), oCTBleDeviceActivity.new g());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            q0.j.c().f("设备返回超时，请查看消费记录获取详细信息");
            oCTBleDeviceActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            q0.j.c().f("操作失败");
            oCTBleDeviceActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bq() {
        if (this.f486bq.d().intValue() < 0) {
            Integer numValueOf = Integer.valueOf(Math.abs(this.f486bq.d().intValue()));
            this.f488bs = numValueOf;
            if (numValueOf.intValue() % 1000 != 0) {
                this.f488bs = Integer.valueOf(((this.f488bs.intValue() + 9) / 10) * 10);
            }
            n.a(this.f486bq, this.ak, this.f488bs.toString(), this, 1, 2);
            return;
        }
        if (this.C != 1) {
            Q();
            return;
        }
        this.f490bu.t(this.f486bq.k(), this.f484bo.d(), this.f486bq.b());
        r0.e.m(this, "正在结束订单...");
        this.ak.setEnabled(false);
    }

    private void br() {
        this.f474az.setVisibility(8);
        this.f471aw.setText("先使用\n后扣费");
        this.f471aw.setTextSize(18.0f);
        this.f473ay.setText("设备使用完成后\n再扣账户余额或支付消费金额");
        this.f467as.setVisibility(8);
        this.f481bl.setVisibility(8);
        int i2 = this.C;
        if (i2 == -1) {
            this.ak.setText("使用设备");
            if (this.f486bq.d().intValue() < 0) {
                this.ak.setText("支付上次消费订单");
            }
        } else if (i2 == 1) {
            this.ak.setText("结束使用");
        }
        this.f469au.setVisibility(8);
        x0.h hVar = this.f485bp;
        if (hVar != null) {
            String strH = hVar.h();
            String strE = this.f484bo.e();
            x0.h hVar2 = this.f485bp;
            String str = String.format("消费金额：%s元 \n消费设备：%s \n消费时间：%s", strH, strE, hVar2 != null ? hVar2.g() : "");
            TextView textView = this.f470av;
            if (textView != null) {
                textView.setText(str);
            }
        }
        this.f482bm.setText("去支付");
    }

    private void bs() {
        if (this.C == 1) {
            r0.e.e();
            String strValueOf = String.valueOf(((double) this.f487br.intValue()) / 1000.0d);
            this.be.setVisibility(8);
            this.f478bi.setVisibility(8);
            this.f476bg.setVisibility(0);
            this.f469au.setText("已预付 " + strValueOf + "元");
            this.f475ba.setText("设备名称：" + this.f484bo.e());
            this.bb.setText("设备类型：" + this.f484bo.c());
            this.bc.setVisibility(8);
            this.bd.setVisibility(8);
            this.f466ar.setText(bv(this.I));
            this.ak.setText("结束使用");
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
            this.ak.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bt() {
        String strBq = this.A.bq(BleProtocol.d(), BleProtocol.FunctionCode.COLLECT_DATA_RESP);
        if (strBq == null) {
            r0.e.e();
            q0.j.c().f("获取记录失败!");
            finish();
            return;
        }
        BleRecoderData bleRecoderDataH = h(strBq);
        if (bleRecoderDataH != null) {
            this.B = bleRecoderDataH.a();
            this.f493bx.j(this.f484bo.b(), this.f484bo.g(), this.f484bo.d(), this.f486bq.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
        } else {
            r0.e.e();
            q0.j.c().f("解析记录失败!");
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bu(int i2) {
        this.E = i2;
        r0.e.m(this, "正在启动设备");
        this.f493bx.e(this.f484bo.b(), this.f484bo.g(), String.valueOf(this.f486bq.b()), 0, this.f484bo.d(), Integer.valueOf(i2));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private String bv(String str) {
        str.getClass();
        byte b2 = -1;
        switch (str.hashCode()) {
            case 1536:
                if (str.equals(BleErrorCode.RETURN_SUCCESS)) {
                    b2 = 0;
                }
                break;
            case 1537:
                if (str.equals("01")) {
                    b2 = 1;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    b2 = 2;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    b2 = 3;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    b2 = 4;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    b2 = 5;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    b2 = 6;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    b2 = 7;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    b2 = 8;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    b2 = 9;
                }
                break;
            case 1553:
                if (str.equals("0A")) {
                    b2 = 10;
                }
                break;
            case 1554:
                if (str.equals("0B")) {
                    b2 = 11;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b2 = 12;
                }
                break;
            case 1599:
                if (str.equals("21")) {
                    b2 = ek.k;
                }
                break;
            case 1600:
                if (str.equals("22")) {
                    b2 = ek.l;
                }
                break;
            case 1601:
                if (str.equals("23")) {
                    b2 = ek.m;
                }
                break;
            case 1629:
                if (str.equals("30")) {
                    b2 = ek.n;
                }
                break;
            case 1630:
                if (str.equals("31")) {
                    b2 = 17;
                }
                break;
            case 1631:
                if (str.equals("32")) {
                    b2 = 18;
                }
                break;
            case 1632:
                if (str.equals("33")) {
                    b2 = 19;
                }
                break;
            case 1633:
                if (str.equals("34")) {
                    b2 = 20;
                }
                break;
            case 1634:
                if (str.equals("35")) {
                    b2 = 21;
                }
                break;
        }
        switch (b2) {
            case 0:
                return "空闲无记录";
            case 1:
                return "空闲有记录";
            case 2:
                return "订单在使用";
            case 3:
                return "设备坏";
            case 4:
                return "进水故障";
            case 5:
                return "排水故障";
            case 6:
                return "门盖打开";
            case 7:
                return "水位传感器故障";
            case 8:
                return "浸泡";
            case 9:
                return "洗涤";
            case 10:
                return "漂洗";
            case 11:
                return "脱水";
            case 12:
                return "制水中";
            case 13:
                return "左路使用";
            case 14:
                return "右路使用";
            case 15:
                return "两路都在使用";
            case 16:
                return "订单已下未启动";
            case 17:
                return "左路使用";
            case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                return "右路使用";
            case 19:
                return "两路都在使用";
            case 20:
                return "左路在用加一个未使用订单";
            case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                return "右路在用加一个未使用订单";
            default:
                return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bw(String str) {
        return str.equals("34") || str.equals("35");
    }

    private void bx() {
        this.A.br(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bz(String str) {
        return str.equals("23") || str.equals("33");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(OCTBleDeviceActivity oCTBleDeviceActivity, BleCreateXfOrderBean bleCreateXfOrderBean) {
        BleErrorCode.CreateOrderResult createOrderResultB = BleErrorCode.b(oCTBleDeviceActivity.A.bq(BaseActivity.k(bleCreateXfOrderBean.b()), BleProtocol.FunctionCode.SEND_ORDER_RESP), 0, Integer.parseInt(oCTBleDeviceActivity.f484bo.g()), Integer.parseInt(oCTBleDeviceActivity.f484bo.d()));
        if (createOrderResultB.success) {
            oCTBleDeviceActivity.B = String.valueOf(createOrderResultB.data.b());
            oCTBleDeviceActivity.f493bx.i(oCTBleDeviceActivity.f484bo.b(), oCTBleDeviceActivity.f484bo.g(), String.valueOf(oCTBleDeviceActivity.f486bq.b()), oCTBleDeviceActivity.f484bo.d(), Integer.valueOf(createOrderResultB.data.b()), String.valueOf(createOrderResultB.data.c()));
        } else if (bleCreateXfOrderBean.a() == null) {
            r0.e.e();
            q0.j.c().f("订单信息异常，请重试");
            oCTBleDeviceActivity.finish();
        } else {
            r0.e.m(oCTBleDeviceActivity, "创建订单失败,正在取消...");
            String strD = BleErrorCode.d(createOrderResultB.errorCode);
            oCTBleDeviceActivity.J = createOrderResultB.errorCode;
            oCTBleDeviceActivity.f490bu.s(oCTBleDeviceActivity.f484bo.b(), String.valueOf(oCTBleDeviceActivity.f486bq.k()), oCTBleDeviceActivity.f484bo.d(), String.valueOf(bleCreateXfOrderBean.a()), strD);
        }
    }

    public static /* synthetic */ void z(OCTBleDeviceActivity oCTBleDeviceActivity, ae aeVar) {
        oCTBleDeviceActivity.f486bq = aeVar;
        App.get().setUserinfoBean(aeVar);
        r0.e.e();
        if (aeVar.d().intValue() < 0) {
            oCTBleDeviceActivity.f482bm.setText("去支付");
        } else {
            oCTBleDeviceActivity.f482bm.setText("确认");
        }
    }

    public void R() {
        BigDecimal bigDecimalDivide;
        this.f465aq.setText(this.f484bo.e());
        this.f479bj.setVisibility(8);
        String strK = this.f484bo.k();
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (strK != null) {
            try {
                if (strK.contains(",")) {
                    strK = strK.split(",")[0];
                }
            } catch (NumberFormatException unused) {
                bigDecimalDivide = BigDecimal.ZERO;
            }
        }
        BigDecimal bigDecimal2 = new BigDecimal(strK);
        BigDecimal bigDecimal3 = new BigDecimal("1000");
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        bigDecimalDivide = bigDecimal2.divide(bigDecimal3, 10, roundingMode).multiply(new BigDecimal(this.f489bt.intValue())).divide(new BigDecimal("100"), 10, roundingMode);
        if (this.f486bq != null) {
            try {
                BigDecimal bigDecimal4 = new BigDecimal(this.f486bq.d().toString());
                BigDecimal bigDecimal5 = new BigDecimal("1000");
                RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                BigDecimal bigDecimalAdd = bigDecimal4.divide(bigDecimal5, 10, roundingMode2).add(new BigDecimal(this.f486bq.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode2));
                this.f472ax.setText(String.format("(可用余额：%.3f元)", bigDecimalAdd));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f467as.setText(String.format("-%.3f元", bigDecimalDivide));
                    this.ak.setText("使用设备");
                } else {
                    this.f467as.setText(String.format("-%.3f元", bigDecimalAdd));
                    BigDecimal scale = bigDecimalDivide.subtract(bigDecimalAdd).setScale(3, RoundingMode.DOWN);
                    this.ak.setText("支付 ￥" + scale);
                }
            } catch (NumberFormatException unused2) {
                this.f472ax.setText("(可用余额：0.000元)");
            }
        } else {
            this.f472ax.setText("(可用余额：0.000元)");
        }
        String strK2 = this.f484bo.k();
        if (strK2 == null || strK2.isEmpty()) {
            this.f471aw.setText("0元");
        } else {
            try {
                if (strK2.contains(",")) {
                    strK2 = strK2.split(",")[0];
                }
                this.f471aw.setText(String.format("%.3f元", Double.valueOf(Double.parseDouble(strK2) / 1000.0d)));
                this.f487br = Integer.valueOf(Integer.parseInt(strK2));
                if (this.f486bq.d().intValue() + this.f486bq.c().intValue() < this.f487br.intValue()) {
                    this.f488bs = Integer.valueOf((this.f487br.intValue() - this.f486bq.d().intValue()) - this.f486bq.c().intValue());
                }
            } catch (NumberFormatException unused3) {
                this.f471aw.setText("0元");
            }
        }
        this.C = -1;
        U();
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        br();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void ah() {
        q0.j.c().f("连接设备中...");
        this.aj = true;
        bx();
        r0.e.e();
        r0.e.m(this, "正在加载数据...");
        this.A.af(this.f484bo.b(), null);
        ao(new Runnable() { // from class: bv.bm
            @Override // java.lang.Runnable
            public final void run() {
                OCTBleDeviceActivity.aa(this.b);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        super.initData();
        r0.e.m(this, "正在加载数据...");
        this.f484bo = u0.t.a(this.f494bz) ? new an() : (an) u0.g.d(this.f494bz, an.class);
        this.f486bq = App.get().getUserinfoBean();
        this.f490bu = j(b0.b.class);
        this.f493bx = j(BleVM.class);
        this.f491bv = j(bt.b.class);
        this.f492bw = j(b0.f.class);
        BleManager bleManagerAy = BleManager.ay(this);
        this.A = bleManagerAy;
        if (bleManagerAy.ax() != ConnectionState.READY) {
            ag();
            return;
        }
        R();
        String strA = u0.c.a(BleProtocol.c(Integer.parseInt(this.f484bo.g()), Integer.parseInt(this.f484bo.d())));
        BleDeviceInfo bleDeviceInfoG = g(this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG == null) {
            q0.j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        if (!bleDeviceInfoG.a().equals(strA)) {
            this.A.bq(BleProtocol.f(Integer.parseInt(this.f484bo.g()), Integer.parseInt(this.f484bo.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
        }
        BleDeviceInfo bleDeviceInfoG2 = g(this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG2 == null) {
            q0.j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        q0.h.a().c("查询设备信息：" + bleDeviceInfoG2);
        this.f466ar.setText(bleDeviceInfoG2.d());
        this.I = bleDeviceInfoG2.b();
        r0.e.e();
        if (bleDeviceInfoG2.c().intValue() > 0) {
            r0.e.m(this, "正在采集记录...");
            this.D = bleDeviceInfoG2.c().intValue();
            bt();
        }
        String strB = bleDeviceInfoG2.b();
        if (strB.equals("30") || bz(strB) || bw(strB) || strB.equals("02")) {
            this.ak.setEnabled(false);
            this.ak.setBackgroundResource(ao.d.x);
        } else {
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
        }
        this.f490bu.t(this.f486bq.k(), this.f484bo.d(), this.f486bq.b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.o);
        this.f465aq = (TextView) findViewById(ao.e.f3);
        this.f466ar = (TextView) findViewById(ao.e.X2);
        this.f467as = (TextView) findViewById(ao.e.G2);
        this.f468at = (TextView) findViewById(ao.e.h1);
        this.f469au = (TextView) findViewById(ao.e.z2);
        this.f470av = (TextView) findViewById(ao.e.D1);
        this.f471aw = (TextView) findViewById(ao.e.D2);
        this.f472ax = (TextView) findViewById(ao.e.r1);
        this.f473ay = (TextView) findViewById(ao.e.F2);
        this.f474az = (TextView) findViewById(ao.e.E2);
        this.f475ba = (TextView) findViewById(ao.e.J1);
        this.bb = (TextView) findViewById(ao.e.P1);
        this.bc = (TextView) findViewById(ao.e.O1);
        this.bd = (TextView) findViewById(ao.e.N2);
        this.f481bl = (RelativeLayout) findViewById(ao.e.A);
        this.f478bi = findViewById(ao.e.f33b0);
        this.be = findViewById(ao.e.Z);
        this.bf = findViewById(ao.e.P);
        this.f476bg = findViewById(ao.e.f16a0);
        this.f477bh = findViewById(ao.e.O);
        this.f479bj = findViewById(ao.e.d0);
        this.f480bk = findViewById(ao.e.c0);
        this.ak = findViewById(ao.e.t);
        this.f482bm = findViewById(ao.e.q);
        this.f483bn = findViewById(ao.e.ab);
        r();
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.f482bm.setOnClickListener(new b());
        this.f483bn.setOnClickListener(new c());
        this.ak.setOnClickListener(new d());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        bx();
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bv.bq
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.ad(this.a, (Boolean) obj);
            }
        });
        this.f492bw.ai().observe(this, new Observer() { // from class: bv.br
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.z(this.a, (x0.ae) obj);
            }
        });
        this.f490bu.al().observe(this, new Observer() { // from class: bv.bs
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.ar(this.a, (x0.h) obj);
            }
        });
        this.f493bx.f().observe(this, new Observer() { // from class: bv.bt
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.y(this.a, (BleCreateXfOrderBean) obj);
            }
        });
        this.f493bx.g().observe(this, new Observer() { // from class: bv.bu
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.ae(this.a, (BleRandomRsnBean) obj);
            }
        });
        this.f493bx.h().observe(this, new Observer() { // from class: bv.bv
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.af(this.a, (x0.d) obj);
            }
        });
        this.f490bu.aa().observe(this, new Observer() { // from class: bv.bw
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.am(this.a, (String) obj);
            }
        });
        this.f490bu.ab().observe(this, new Observer() { // from class: bv.bx
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.aq(this.a, (x0.g) obj);
            }
        });
        this.f490bu.ar().observe(this, new Observer() { // from class: bv.bz
            public final void onChanged(Object obj) {
                this.a.T();
            }
        });
        this.f493bx.a().observe(this, new Observer() { // from class: bv.bn
            public final void onChanged(Object obj) {
                OCTBleDeviceActivity.as(this.a, (n0.e) obj);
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
        if (this.H) {
            this.H = false;
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
        }
    }
}
