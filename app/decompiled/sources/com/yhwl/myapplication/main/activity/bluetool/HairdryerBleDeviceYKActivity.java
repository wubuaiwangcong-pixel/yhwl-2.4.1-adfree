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
import com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceYKActivity;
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
@Route(path = "/device/detailhairdryeryk/ble")
public class HairdryerBleDeviceYKActivity extends BleBaseActivity {
    public BleManager A;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public TextView f379aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public TextView f380ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public TextView f381as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public TextView f382at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public TextView f383au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public TextView f384av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public TextView f385aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public TextView f386ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public TextView f387ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public TextView f388az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public TextView f389ba;
    public TextView bb;
    public TextView bc;
    public TextView bd;
    public LinearLayoutCompat be;
    public LinearLayoutCompat bf;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public LinearLayoutCompat f390bg;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public LinearLayoutCompat f391bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public LinearLayoutCompat f392bi;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public LinearLayoutCompat f393bj;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public GridLayout f394bk;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public RelativeLayout f395bl;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public AppCompatButton f396bm;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public AppCompatButton f397bn;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public an f398bo;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public x0.h f399bp;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public ae f400bq;

    /* JADX INFO: renamed from: bu, reason: collision with root package name */
    public b0.b f404bu;

    /* JADX INFO: renamed from: bv, reason: collision with root package name */
    public bt.b f405bv;

    /* JADX INFO: renamed from: bw, reason: collision with root package name */
    public b0.f f406bw;

    /* JADX INFO: renamed from: bx, reason: collision with root package name */
    public BleVM f407bx;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public Integer f378ap = 0;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public Integer f401br = 0;

    /* JADX INFO: renamed from: bs, reason: collision with root package name */
    public Integer f402bs = 0;

    /* JADX INFO: renamed from: bt, reason: collision with root package name */
    public Integer f403bt = 100;

    /* JADX INFO: renamed from: bz, reason: collision with root package name */
    public String f408bz = "";
    public String B = null;
    public int C = -1;
    public int D = 0;
    public int E = 0;
    public String[] F = new String[0];
    public int G = 0;
    public boolean H = false;
    public String I = "";
    public String J = null;

    public class a implements BleManager.StateCallback {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceYKActivity] */
        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void a(ConnectionState connectionState) {
            if (connectionState == ConnectionState.CONNECTING) {
                HairdryerBleDeviceYKActivity.this.runOnUiThread(new Runnable() { // from class: bv.ad
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerBleDeviceYKActivity.a.b(this.b);
                    }
                });
                return;
            }
            if (connectionState == ConnectionState.ERROR) {
                HairdryerBleDeviceYKActivity.this.runOnUiThread(new Runnable() { // from class: bv.ae
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerBleDeviceYKActivity.a.e(this.b);
                    }
                });
                HairdryerBleDeviceYKActivity.this.finish();
                return;
            }
            if (connectionState == ConnectionState.DISCONNECTED) {
                ?? r1 = HairdryerBleDeviceYKActivity.this;
                if (!r1.aj) {
                    r1.runOnUiThread(new Runnable() { // from class: bv.af
                        @Override // java.lang.Runnable
                        public final void run() {
                            HairdryerBleDeviceYKActivity.a.c(this.b);
                        }
                    });
                    HairdryerBleDeviceYKActivity.this.finish();
                    return;
                }
            }
            if (connectionState == ConnectionState.READY) {
                HairdryerBleDeviceYKActivity.this.runOnUiThread(new Runnable() { // from class: bv.ag
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerBleDeviceYKActivity.a.d(this.b);
                    }
                });
                HairdryerBleDeviceYKActivity.this.runOnUiThread(new Runnable() { // from class: bv.ah
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerBleDeviceYKActivity.a.a(this.b);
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

        /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceYKActivity] */
        public static /* synthetic */ void b(a aVar) {
            ?? r1 = HairdryerBleDeviceYKActivity.this;
            if (r1.f344al) {
                return;
            }
            r1.f344al = true;
            r0.e.n(r1, "正在重新连接设备...", false);
            HairdryerBleDeviceYKActivity.this.ak.setEnabled(false);
            HairdryerBleDeviceYKActivity.this.ak.setBackgroundResource(ao.d.x);
        }

        public static /* synthetic */ void c(a aVar) {
            HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity = HairdryerBleDeviceYKActivity.this;
            if (hairdryerBleDeviceYKActivity.f344al) {
                hairdryerBleDeviceYKActivity.f344al = false;
                r0.e.e();
            }
        }

        public static /* synthetic */ void d(a aVar) {
            HairdryerBleDeviceYKActivity.this.ai();
            HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity = HairdryerBleDeviceYKActivity.this;
            if (hairdryerBleDeviceYKActivity.f344al) {
                hairdryerBleDeviceYKActivity.f344al = false;
                r0.e.e();
            }
        }

        public static /* synthetic */ void e(a aVar) {
            HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity = HairdryerBleDeviceYKActivity.this;
            if (hairdryerBleDeviceYKActivity.f344al) {
                hairdryerBleDeviceYKActivity.f344al = false;
                r0.e.e();
            }
            q0.j.c().f("设备连接失败，请重试");
        }

        public static /* synthetic */ void a(a aVar) {
            HairdryerBleDeviceYKActivity.this.R();
            String strA = u0.c.a(BleProtocol.c(Integer.parseInt(HairdryerBleDeviceYKActivity.this.f398bo.g()), Integer.parseInt(HairdryerBleDeviceYKActivity.this.f398bo.d())));
            BleDeviceInfo bleDeviceInfoG = HairdryerBleDeviceYKActivity.this.g(HairdryerBleDeviceYKActivity.this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG == null) {
                q0.j.c().f("查询设备状态失败!");
                HairdryerBleDeviceYKActivity.this.finish();
                return;
            }
            if (!bleDeviceInfoG.a().equals(strA)) {
                HairdryerBleDeviceYKActivity.this.A.bq(BleProtocol.f(Integer.parseInt(HairdryerBleDeviceYKActivity.this.f398bo.g()), Integer.parseInt(HairdryerBleDeviceYKActivity.this.f398bo.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
            }
            BleDeviceInfo bleDeviceInfoG2 = HairdryerBleDeviceYKActivity.this.g(HairdryerBleDeviceYKActivity.this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG2 == null) {
                q0.j.c().f("查询设备状态失败!");
                HairdryerBleDeviceYKActivity.this.finish();
                return;
            }
            q0.h.a().c("查询设备信息：" + bleDeviceInfoG2);
            HairdryerBleDeviceYKActivity.this.f380ar.setText(bleDeviceInfoG2.d());
            HairdryerBleDeviceYKActivity.this.I = bleDeviceInfoG2.b();
            r0.e.e();
            if (bleDeviceInfoG2.c().intValue() > 0) {
                r0.e.m(HairdryerBleDeviceYKActivity.this, "正在采集记录...");
                HairdryerBleDeviceYKActivity.this.D = bleDeviceInfoG2.c().intValue();
                HairdryerBleDeviceYKActivity.this.bt();
            }
            String strB = bleDeviceInfoG2.b();
            if (!strB.equals("30") && !HairdryerBleDeviceYKActivity.this.bz(strB) && !HairdryerBleDeviceYKActivity.this.bw(strB) && !strB.equals("02")) {
                HairdryerBleDeviceYKActivity.this.ak.setEnabled(true);
                HairdryerBleDeviceYKActivity.this.ak.setBackgroundResource(ao.d.w);
            } else {
                HairdryerBleDeviceYKActivity.this.ak.setEnabled(false);
                HairdryerBleDeviceYKActivity.this.ak.setBackgroundResource(ao.d.x);
            }
            HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity = HairdryerBleDeviceYKActivity.this;
            hairdryerBleDeviceYKActivity.f404bu.t(hairdryerBleDeviceYKActivity.f400bq.k(), HairdryerBleDeviceYKActivity.this.f398bo.d(), HairdryerBleDeviceYKActivity.this.f400bq.b());
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.HairdryerBleDeviceYKActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean().f().intValue() != 8 || HairdryerBleDeviceYKActivity.this.f400bq.d().intValue() >= 0) {
                HairdryerBleDeviceYKActivity.this.finish();
                return;
            }
            ?? r7 = HairdryerBleDeviceYKActivity.this;
            if (r7.f399bp == null) {
                r7.finish();
                return;
            }
            r7.f402bs = Integer.valueOf(Math.abs(r7.f400bq.d().intValue()));
            if (HairdryerBleDeviceYKActivity.this.f402bs.intValue() % 1000 != 0) {
                HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity = HairdryerBleDeviceYKActivity.this;
                hairdryerBleDeviceYKActivity.f402bs = Integer.valueOf(((hairdryerBleDeviceYKActivity.f402bs.intValue() + 9) / 10) * 10);
            }
            HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity2 = HairdryerBleDeviceYKActivity.this;
            n.a(hairdryerBleDeviceYKActivity2.f400bq, hairdryerBleDeviceYKActivity2.f396bm, hairdryerBleDeviceYKActivity2.f402bs.toString(), HairdryerBleDeviceYKActivity.this, 1, 2);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/device/orderdetail", "data_json", u0.g.f(HairdryerBleDeviceYKActivity.this.f399bp));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
                HairdryerBleDeviceYKActivity.this.P();
            } else {
                HairdryerBleDeviceYKActivity.this.bq();
            }
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Dialog c;

        public e(boolean z, Dialog dialog) {
            this.b = z;
            this.c = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.b) {
                return;
            }
            this.c.dismiss();
            HairdryerBleDeviceYKActivity.this.bu(1);
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Dialog c;

        public f(boolean z, Dialog dialog) {
            this.b = z;
            this.c = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.b) {
                return;
            }
            this.c.dismiss();
            HairdryerBleDeviceYKActivity.this.bu(2);
        }
    }

    public class g implements DialogInterface.OnCancelListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            HairdryerBleDeviceYKActivity.this.ak.setEnabled(true);
            HairdryerBleDeviceYKActivity.this.ak.setBackgroundResource(ao.d.w);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HairdryerBleDeviceYKActivity.this.f378ap.intValue() >= 3) {
                q0.j.c().f("结束消费异常，请去个人中心查看记录");
                HairdryerBleDeviceYKActivity.this.f378ap = 0;
                HairdryerBleDeviceYKActivity.this.finish();
                return;
            }
            HairdryerBleDeviceYKActivity.this.f404bu.ad(HairdryerBleDeviceYKActivity.this.f400bq.k() + "", HairdryerBleDeviceYKActivity.this.B);
            Integer unused = HairdryerBleDeviceYKActivity.this.f378ap;
            HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity = HairdryerBleDeviceYKActivity.this;
            hairdryerBleDeviceYKActivity.f378ap = Integer.valueOf(hairdryerBleDeviceYKActivity.f378ap.intValue() + 1);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HairdryerBleDeviceYKActivity.this.finish();
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HairdryerBleDeviceYKActivity.this.finish();
        }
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
            this.f404bu.t(this.f400bq.k(), this.f398bo.d(), this.f400bq.b());
            r0.e.m(this, "正在结束订单...");
            this.ak.setEnabled(false);
        } else {
            if (this.f400bq.d().intValue() + this.f400bq.c().intValue() >= (this.f401br.intValue() * this.f403bt.intValue()) / 100) {
                Q();
                return;
            }
            this.f402bs = u(Integer.valueOf((this.f401br.intValue() - this.f400bq.d().intValue()) - this.f400bq.c().intValue()));
            if (App.get().getSysParaBean().e().intValue() == 1) {
                n.a(this.f400bq, this.ak, String.valueOf(this.f402bs), this, 1, 2);
            } else {
                u0.a.a(this, "余额不足是否充值", "/member/recharge");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void T() {
        BleRecoderData bleRecoderDataH = h(this.A.bq(BleProtocol.i(Integer.valueOf(Integer.parseInt(this.B))), BleProtocol.FunctionCode.COLLECT_DATA_RESP));
        if (bleRecoderDataH != null) {
            this.B = bleRecoderDataH.a();
            this.f407bx.j(this.f398bo.b(), this.f398bo.g(), this.f398bo.d(), this.f400bq.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            return;
        }
        r0.e.e();
        this.ak.setEnabled(true);
        this.ak.setBackgroundResource(ao.d.w);
        q0.j.c().f("设备无响应");
        finish();
    }

    private void U() {
        if (this.f398bo == null || this.f400bq == null) {
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(this.f401br));
        BigDecimal bigDecimal2 = new BigDecimal("1000");
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
        BigDecimal bigDecimalAdd = new BigDecimal(this.f400bq.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.f400bq.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
        BigDecimal bigDecimalDivide2 = bigDecimalDivide.multiply(new BigDecimal(String.valueOf(this.f403bt))).divide(new BigDecimal("100"), 10, roundingMode);
        if (bigDecimalAdd.compareTo(bigDecimalDivide2) >= 0) {
            this.f382at.setText("0元");
            return;
        }
        BigDecimal bigDecimalSubtract = bigDecimalDivide2.subtract(bigDecimalAdd);
        this.f382at.setText(bigDecimalSubtract.setScale(3, RoundingMode.DOWN) + "元");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void aa(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, n0.e eVar) {
        hairdryerBleDeviceYKActivity.getClass();
        r0.e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(hairdryerBleDeviceYKActivity, "操作异常", eVar.b(), hairdryerBleDeviceYKActivity.new j());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            q0.j.c().f("设备返回超时，请查看消费记录获取详细信息");
            hairdryerBleDeviceYKActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            q0.j.c().f("操作失败");
            hairdryerBleDeviceYKActivity.finish();
        }
    }

    public static /* synthetic */ void ab(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, String str) {
        hairdryerBleDeviceYKActivity.getClass();
        r0.e.e();
        if (hairdryerBleDeviceYKActivity.J != null) {
            u0.a.j(hairdryerBleDeviceYKActivity, "蓝牙连接异常", hairdryerBleDeviceYKActivity.J + "：已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", hairdryerBleDeviceYKActivity.new i());
        }
    }

    public static /* synthetic */ void ad(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, ae aeVar) {
        hairdryerBleDeviceYKActivity.f400bq = aeVar;
        App.get().setUserinfoBean(aeVar);
        r0.e.e();
        if (aeVar.d().intValue() < 0) {
            hairdryerBleDeviceYKActivity.f396bm.setText("去支付");
        } else {
            hairdryerBleDeviceYKActivity.f396bm.setText("确认");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, x0.d dVar) {
        String str = hairdryerBleDeviceYKActivity.B;
        if (str == null) {
            q0.j.c().f("操作异常，请重试");
            hairdryerBleDeviceYKActivity.finish();
            return;
        }
        String strBq = hairdryerBleDeviceYKActivity.A.bq(BleProtocol.a(Integer.valueOf(Integer.parseInt(str))), BleProtocol.FunctionCode.DEL_RECORD_RESP);
        if (strBq == null || !strBq.substring(12, 14).equals(BleErrorCode.RETURN_SUCCESS)) {
            r0.e.e();
            q0.j.c().f("取消记录失败！");
            hairdryerBleDeviceYKActivity.finish();
            return;
        }
        int i2 = hairdryerBleDeviceYKActivity.D;
        if (i2 <= 0) {
            r0.e.e();
            if (hairdryerBleDeviceYKActivity.C == 1) {
                hairdryerBleDeviceYKActivity.f404bu.ad(hairdryerBleDeviceYKActivity.f398bo.g(), hairdryerBleDeviceYKActivity.B);
                return;
            }
            return;
        }
        int i3 = i2 - 1;
        hairdryerBleDeviceYKActivity.D = i3;
        if (i3 > 0) {
            hairdryerBleDeviceYKActivity.bt();
        } else {
            hairdryerBleDeviceYKActivity.w();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void af(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity) {
        hairdryerBleDeviceYKActivity.getClass();
        r0.e.e();
        hairdryerBleDeviceYKActivity.A.aj();
        q0.j.c().f("连接超时，设备可能正在被其他用户使用或设备不在线");
        hairdryerBleDeviceYKActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void am(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, BleRandomRsnBean bleRandomRsnBean) {
        BleDeviceInfo bleDeviceInfoG;
        String strBq = hairdryerBleDeviceYKActivity.A.bq(BaseActivity.k(bleRandomRsnBean.a()), BleProtocol.FunctionCode.CONFIRM_ORDER_RESP);
        r0.e.e();
        int i2 = Integer.parseInt(hairdryerBleDeviceYKActivity.f398bo.g());
        int i3 = Integer.parseInt(hairdryerBleDeviceYKActivity.f398bo.d());
        String str = hairdryerBleDeviceYKActivity.B;
        BleErrorCode.ConfirmOrderResult confirmOrderResultA = BleErrorCode.a(strBq, (str == null || str.isEmpty()) ? 0 : Integer.parseInt(hairdryerBleDeviceYKActivity.B), i2, i3);
        if (!confirmOrderResultA.success) {
            String str2 = hairdryerBleDeviceYKActivity.B;
            if (str2 == null || str2.isEmpty() || "null".equals(hairdryerBleDeviceYKActivity.B)) {
                r0.e.e();
                q0.j.c().f("订单信息异常，请重试");
                hairdryerBleDeviceYKActivity.finish();
                return;
            } else {
                r0.e.m(hairdryerBleDeviceYKActivity, "确认消费订单失败,正在取消...");
                String strC = BleErrorCode.c(confirmOrderResultA.errorCode);
                hairdryerBleDeviceYKActivity.J = confirmOrderResultA.errorCode;
                hairdryerBleDeviceYKActivity.f404bu.s(hairdryerBleDeviceYKActivity.f398bo.b(), String.valueOf(hairdryerBleDeviceYKActivity.f400bq.k()), hairdryerBleDeviceYKActivity.f398bo.d(), String.valueOf(hairdryerBleDeviceYKActivity.B), strC);
                return;
            }
        }
        String strBq2 = hairdryerBleDeviceYKActivity.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP);
        if (strBq2 != null && (bleDeviceInfoG = hairdryerBleDeviceYKActivity.g(strBq2)) != null) {
            hairdryerBleDeviceYKActivity.I = bleDeviceInfoG.b();
            hairdryerBleDeviceYKActivity.f380ar.setText(bleDeviceInfoG.d());
        }
        hairdryerBleDeviceYKActivity.C = 1;
        hairdryerBleDeviceYKActivity.bs();
        RecentlyUsedActivity.ah(hairdryerBleDeviceYKActivity.f398bo);
        hairdryerBleDeviceYKActivity.f405bv.f(hairdryerBleDeviceYKActivity.f400bq.k(), hairdryerBleDeviceYKActivity.f400bq.b(), 1, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bv.t
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HairdryerBleDeviceYKActivity.y((x0.t) obj);
            }
        }).findFirst().get().b());
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        hairdryerBleDeviceYKActivity.br();
    }

    public static /* synthetic */ void ap(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, x0.g gVar) {
        if (hairdryerBleDeviceYKActivity.D > 0) {
            return;
        }
        hairdryerBleDeviceYKActivity.B = gVar.a();
        int i2 = hairdryerBleDeviceYKActivity.C;
        if (i2 == 1) {
            b0.b bVar = hairdryerBleDeviceYKActivity.f404bu;
            String strB = hairdryerBleDeviceYKActivity.f398bo.b();
            String str = hairdryerBleDeviceYKActivity.f400bq.k() + "";
            an anVar = hairdryerBleDeviceYKActivity.f398bo;
            bVar.at(strB, str, anVar != null ? anVar.d() : "", hairdryerBleDeviceYKActivity.B);
            return;
        }
        if ((i2 == -1 || i2 == 0) && !gVar.a().equals("0") && hairdryerBleDeviceYKActivity.A(hairdryerBleDeviceYKActivity.I)) {
            hairdryerBleDeviceYKActivity.f392bi.setVisibility(8);
            hairdryerBleDeviceYKActivity.be.setVisibility(8);
            hairdryerBleDeviceYKActivity.f390bg.setVisibility(0);
            String strValueOf = String.valueOf(((double) hairdryerBleDeviceYKActivity.f401br.intValue()) / 1000.0d);
            hairdryerBleDeviceYKActivity.f383au.setText("已预付 " + strValueOf + "元");
            hairdryerBleDeviceYKActivity.f389ba.setText("设备名称：" + hairdryerBleDeviceYKActivity.f398bo.e());
            hairdryerBleDeviceYKActivity.bb.setText("设备类型：" + hairdryerBleDeviceYKActivity.f398bo.c());
            hairdryerBleDeviceYKActivity.C = 1;
            hairdryerBleDeviceYKActivity.f380ar.setText(hairdryerBleDeviceYKActivity.bv(hairdryerBleDeviceYKActivity.I));
            hairdryerBleDeviceYKActivity.ak.setText("结束使用");
            hairdryerBleDeviceYKActivity.ak.setEnabled(true);
            hairdryerBleDeviceYKActivity.ak.setBackgroundResource(ao.d.w);
            hairdryerBleDeviceYKActivity.ak.setVisibility(0);
        }
    }

    public static /* synthetic */ void ar(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, Boolean bool) {
        hairdryerBleDeviceYKActivity.getClass();
        hairdryerBleDeviceYKActivity.f400bq = App.get().getUserinfoBean();
        hairdryerBleDeviceYKActivity.R();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void as(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, x0.h hVar) {
        hairdryerBleDeviceYKActivity.getClass();
        r0.e.e();
        hairdryerBleDeviceYKActivity.ak.setText("正在结算请稍后");
        if (hVar.i().equals("结算中")) {
            r0.e.l(hairdryerBleDeviceYKActivity);
            new Handler(Looper.getMainLooper()).postDelayed(hairdryerBleDeviceYKActivity.new h(), 2000L);
        } else {
            hairdryerBleDeviceYKActivity.f390bg.setVisibility(8);
            hairdryerBleDeviceYKActivity.bf.setVisibility(0);
            hairdryerBleDeviceYKActivity.ak.setVisibility(8);
            hairdryerBleDeviceYKActivity.f387ay.setVisibility(8);
            hairdryerBleDeviceYKActivity.f388az.setVisibility(8);
            hairdryerBleDeviceYKActivity.f399bp = hVar;
            String str = String.format("预扣金额：%s元 \n消费金额：%s元 \n消费设备：%s \n消费时间：%s", hVar.j(), hVar.h(), hairdryerBleDeviceYKActivity.f398bo.e(), hVar.g());
            TextView textView = hairdryerBleDeviceYKActivity.f384av;
            if (textView != null) {
                textView.setText(str);
            }
            hairdryerBleDeviceYKActivity.f380ar.setText("订单已结束");
            hairdryerBleDeviceYKActivity.f396bm.setVisibility(0);
            hairdryerBleDeviceYKActivity.f397bn.setVisibility(0);
            hairdryerBleDeviceYKActivity.p();
            hairdryerBleDeviceYKActivity.f406bw.ah();
        }
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        hairdryerBleDeviceYKActivity.br();
    }

    private void bs() {
        if (this.C == 1) {
            String strValueOf = String.valueOf(((double) this.f401br.intValue()) / 1000.0d);
            this.f392bi.setVisibility(8);
            this.be.setVisibility(8);
            this.f390bg.setVisibility(0);
            this.f383au.setText("已预付 " + strValueOf + "元");
            this.f389ba.setText("设备名称：" + this.f398bo.e());
            this.bb.setText("设备类型：" + this.f398bo.c());
            this.bc.setVisibility(8);
            this.bd.setVisibility(8);
            this.f380ar.setText(bv(this.I));
            this.ak.setText("结束使用");
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
            this.ak.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bu(int i2) {
        this.E = i2;
        r0.e.m(this, "正在启动设备");
        this.f407bx.e(this.f398bo.b(), this.f398bo.g(), String.valueOf(this.f400bq.b()), 0, this.f398bo.d(), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bw(String str) {
        return str.equals("34") || str.equals("35");
    }

    private void bx() {
        this.A.br(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bz(String str) {
        return str.equals("23") || str.equals("33");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x(HairdryerBleDeviceYKActivity hairdryerBleDeviceYKActivity, BleCreateXfOrderBean bleCreateXfOrderBean) {
        BleErrorCode.CreateOrderResult createOrderResultB = BleErrorCode.b(hairdryerBleDeviceYKActivity.A.bq(BaseActivity.k(bleCreateXfOrderBean.b()), BleProtocol.FunctionCode.SEND_ORDER_RESP), 0, Integer.parseInt(hairdryerBleDeviceYKActivity.f398bo.g()), Integer.parseInt(hairdryerBleDeviceYKActivity.f398bo.d()));
        if (createOrderResultB.success) {
            hairdryerBleDeviceYKActivity.B = String.valueOf(createOrderResultB.data.b());
            hairdryerBleDeviceYKActivity.f407bx.i(hairdryerBleDeviceYKActivity.f398bo.b(), hairdryerBleDeviceYKActivity.f398bo.g(), String.valueOf(hairdryerBleDeviceYKActivity.f400bq.b()), hairdryerBleDeviceYKActivity.f398bo.d(), Integer.valueOf(createOrderResultB.data.b()), String.valueOf(createOrderResultB.data.c()));
        } else if (bleCreateXfOrderBean.a() == null) {
            r0.e.e();
            q0.j.c().f("订单信息异常，请重试");
            hairdryerBleDeviceYKActivity.finish();
        } else {
            r0.e.m(hairdryerBleDeviceYKActivity, "创建订单失败,正在取消...");
            String strD = BleErrorCode.d(createOrderResultB.errorCode);
            hairdryerBleDeviceYKActivity.J = createOrderResultB.errorCode;
            hairdryerBleDeviceYKActivity.f404bu.s(hairdryerBleDeviceYKActivity.f398bo.b(), String.valueOf(hairdryerBleDeviceYKActivity.f400bq.k()), hairdryerBleDeviceYKActivity.f398bo.d(), String.valueOf(bleCreateXfOrderBean.a()), strD);
        }
    }

    public static /* synthetic */ boolean y(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public final boolean A(String str) {
        return str.equals("02") || str.equals("21") || str.equals("22") || str.equals("23") || str.equals("31") || str.equals("32") || str.equals("33") || str.equals("34") || str.equals("35");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q() {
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
                u0.a.l(this, "确认提示", "有订单在使用，是否结束当前订单？", new Runnable() { // from class: bv.s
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

    public void R() {
        BigDecimal bigDecimalDivide;
        this.f379aq.setText(this.f398bo.e());
        this.f393bj.setVisibility(8);
        String strK = this.f398bo.k();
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
        bigDecimalDivide = bigDecimal2.divide(bigDecimal3, 10, roundingMode).multiply(new BigDecimal(this.f403bt.intValue())).divide(new BigDecimal("100"), 10, roundingMode);
        if (this.f400bq != null) {
            try {
                BigDecimal bigDecimal4 = new BigDecimal(this.f400bq.d().toString());
                BigDecimal bigDecimal5 = new BigDecimal("1000");
                RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                BigDecimal bigDecimalAdd = bigDecimal4.divide(bigDecimal5, 10, roundingMode2).add(new BigDecimal(this.f400bq.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode2));
                this.f386ax.setText(String.format("(可用余额：%.3f元)", bigDecimalAdd));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f381as.setText(String.format("-%.3f元", bigDecimalDivide));
                    this.ak.setText("使用设备");
                } else {
                    this.f381as.setText(String.format("-%.3f元", bigDecimalAdd));
                    BigDecimal scale = bigDecimalDivide.subtract(bigDecimalAdd).setScale(3, RoundingMode.DOWN);
                    this.ak.setText("支付 ￥" + scale);
                }
            } catch (NumberFormatException unused2) {
                this.f386ax.setText("(可用余额：0.000元)");
            }
        } else {
            this.f386ax.setText("(可用余额：0.000元)");
        }
        String strK2 = this.f398bo.k();
        if (strK2 == null || strK2.isEmpty()) {
            this.f385aw.setText("0元");
        } else {
            try {
                if (strK2.contains(",")) {
                    strK2 = strK2.split(",")[0];
                }
                this.f385aw.setText(String.format("%.3f元", Double.valueOf(Double.parseDouble(strK2) / 1000.0d)));
                this.f401br = Integer.valueOf(Integer.parseInt(strK2));
                if (this.f400bq.d().intValue() + this.f400bq.c().intValue() < this.f401br.intValue()) {
                    this.f402bs = Integer.valueOf((this.f401br.intValue() - this.f400bq.d().intValue()) - this.f400bq.c().intValue());
                }
            } catch (NumberFormatException unused3) {
                this.f385aw.setText("0元");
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
    public final void S() {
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
        textView.setOnClickListener(new e(zB, dialog));
        textView2.setOnClickListener(new f(zC, dialog));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setOnCancelListener(new g());
        dialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void ah() {
        q0.j.c().f("连接设备中...");
        this.aj = true;
        bx();
        r0.e.e();
        r0.e.m(this, "正在加载数据...");
        this.A.af(this.f398bo.b(), null);
        ao(new Runnable() { // from class: bv.q
            @Override // java.lang.Runnable
            public final void run() {
                HairdryerBleDeviceYKActivity.af(this.b);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bq() {
        if (this.f400bq.d().intValue() < 0) {
            Integer numValueOf = Integer.valueOf(Math.abs(this.f400bq.d().intValue()));
            this.f402bs = numValueOf;
            if (numValueOf.intValue() % 1000 != 0) {
                this.f402bs = Integer.valueOf(((this.f402bs.intValue() + 9) / 10) * 10);
            }
            n.a(this.f400bq, this.ak, this.f402bs.toString(), this, 1, 2);
            return;
        }
        if (this.C != 1) {
            Q();
            return;
        }
        this.f404bu.t(this.f400bq.k(), this.f398bo.d(), this.f400bq.b());
        r0.e.m(this, "正在结束订单...");
        this.ak.setEnabled(false);
    }

    public final void br() {
        this.f388az.setVisibility(8);
        this.f385aw.setText("先使用\n后扣费");
        this.f385aw.setTextSize(18.0f);
        this.f387ay.setText("设备使用完成后\n再扣账户余额或支付消费金额");
        this.f381as.setVisibility(8);
        this.f395bl.setVisibility(8);
        int i2 = this.C;
        if (i2 == -1) {
            this.ak.setText("使用设备");
            if (this.f400bq.d().intValue() < 0) {
                this.ak.setText("支付上次消费订单");
            }
        } else if (i2 == 1) {
            this.ak.setText("结束使用");
        }
        this.f383au.setVisibility(8);
        x0.h hVar = this.f399bp;
        if (hVar != null) {
            String strH = hVar.h();
            String strE = this.f398bo.e();
            x0.h hVar2 = this.f399bp;
            String str = String.format("消费金额：%s元 \n消费设备：%s \n消费时间：%s", strH, strE, hVar2 != null ? hVar2.g() : "");
            TextView textView = this.f384av;
            if (textView != null) {
                textView.setText(str);
            }
        }
        this.f396bm.setText("去支付");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bt() {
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
            this.f407bx.j(this.f398bo.b(), this.f398bo.g(), this.f398bo.d(), this.f400bq.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
        } else {
            r0.e.e();
            q0.j.c().f("解析记录失败!");
            finish();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String bv(String str) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        super.initData();
        r0.e.m(this, "正在加载数据...");
        this.f398bo = u0.t.a(this.f408bz) ? new an() : (an) u0.g.d(this.f408bz, an.class);
        this.f400bq = App.get().getUserinfoBean();
        this.f404bu = j(b0.b.class);
        this.f407bx = j(BleVM.class);
        this.f405bv = j(bt.b.class);
        this.f406bw = j(b0.f.class);
        BleManager bleManagerAy = BleManager.ay(this);
        this.A = bleManagerAy;
        if (bleManagerAy.ax() != ConnectionState.READY) {
            ag();
            return;
        }
        R();
        String strA = u0.c.a(BleProtocol.c(Integer.parseInt(this.f398bo.g()), Integer.parseInt(this.f398bo.d())));
        BleDeviceInfo bleDeviceInfoG = g(this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG == null) {
            q0.j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        if (!bleDeviceInfoG.a().equals(strA)) {
            this.A.bq(BleProtocol.f(Integer.parseInt(this.f398bo.g()), Integer.parseInt(this.f398bo.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
        }
        BleDeviceInfo bleDeviceInfoG2 = g(this.A.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG2 == null) {
            q0.j.c().f("查询设备状态失败!");
            finish();
            return;
        }
        q0.h.a().c("查询设备信息：" + bleDeviceInfoG2);
        this.f380ar.setText(bleDeviceInfoG2.d());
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
        this.f404bu.t(this.f400bq.k(), this.f398bo.d(), this.f400bq.b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.c);
        this.f379aq = (TextView) findViewById(ao.e.f3);
        this.f380ar = (TextView) findViewById(ao.e.X2);
        this.f381as = (TextView) findViewById(ao.e.G2);
        this.f382at = (TextView) findViewById(ao.e.h1);
        this.f383au = (TextView) findViewById(ao.e.z2);
        this.f384av = (TextView) findViewById(ao.e.D1);
        this.f385aw = (TextView) findViewById(ao.e.D2);
        this.f386ax = (TextView) findViewById(ao.e.r1);
        this.f387ay = (TextView) findViewById(ao.e.F2);
        this.f388az = (TextView) findViewById(ao.e.E2);
        this.f389ba = (TextView) findViewById(ao.e.J1);
        this.bb = (TextView) findViewById(ao.e.P1);
        this.bc = (TextView) findViewById(ao.e.O1);
        this.bd = (TextView) findViewById(ao.e.N2);
        this.f395bl = (RelativeLayout) findViewById(ao.e.A);
        this.f392bi = findViewById(ao.e.f33b0);
        this.be = findViewById(ao.e.Z);
        this.bf = findViewById(ao.e.P);
        this.f390bg = findViewById(ao.e.f16a0);
        this.f391bh = findViewById(ao.e.O);
        this.f393bj = findViewById(ao.e.d0);
        this.f394bk = findViewById(ao.e.c0);
        this.ak = findViewById(ao.e.t);
        this.f396bm = findViewById(ao.e.q);
        this.f397bn = findViewById(ao.e.ab);
        r();
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.f396bm.setOnClickListener(new b());
        this.f397bn.setOnClickListener(new c());
        this.ak.setOnClickListener(new d());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        bx();
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bv.u
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.ar(this.a, (Boolean) obj);
            }
        });
        this.f406bw.ai().observe(this, new Observer() { // from class: bv.v
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.ad(this.a, (x0.ae) obj);
            }
        });
        this.f404bu.al().observe(this, new Observer() { // from class: bv.w
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.as(this.a, (x0.h) obj);
            }
        });
        this.f407bx.f().observe(this, new Observer() { // from class: bv.x
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.x(this.a, (BleCreateXfOrderBean) obj);
            }
        });
        this.f407bx.g().observe(this, new Observer() { // from class: bv.y
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.am(this.a, (BleRandomRsnBean) obj);
            }
        });
        this.f407bx.h().observe(this, new Observer() { // from class: bv.z
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.ae(this.a, (x0.d) obj);
            }
        });
        this.f404bu.aa().observe(this, new Observer() { // from class: bv.aa
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.ab(this.a, (String) obj);
            }
        });
        this.f404bu.ab().observe(this, new Observer() { // from class: bv.ab
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.ap(this.a, (x0.g) obj);
            }
        });
        this.f404bu.ar().observe(this, new Observer() { // from class: bv.ac
            public final void onChanged(Object obj) {
                this.a.T();
            }
        });
        this.f407bx.a().observe(this, new Observer() { // from class: bv.r
            public final void onChanged(Object obj) {
                HairdryerBleDeviceYKActivity.aa(this.a, (n0.e) obj);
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
