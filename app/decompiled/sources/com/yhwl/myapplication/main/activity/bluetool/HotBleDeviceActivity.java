package com.yhwl.myapplication.main.activity.bluetool;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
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
import com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import q0.j;
import u0.n;
import u0.t;
import x0.ae;
import x0.an;
import x0.ar;
import x0.h;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/detailreshui/ble")
public class HotBleDeviceActivity extends BleBaseActivity {

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public AppCompatTextView f410aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public AppCompatTextView f411ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public AppCompatTextView f412as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public AppCompatTextView f413at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public AppCompatTextView f414au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public AppCompatTextView f415av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public AppCompatTextView f416aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public AppCompatTextView f417ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public AppCompatTextView f418ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public AppCompatTextView f419az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public AppCompatTextView f420ba;
    public AppCompatTextView bb;
    public LinearLayoutCompat bc;
    public LinearLayoutCompat bd;
    public LinearLayoutCompat be;
    public LinearLayoutCompat bf;

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public LinearLayoutCompat f421bg;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public RelativeLayout f422bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public AppCompatButton f423bi;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public AppCompatButton f424bj;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public an f425bk;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public h f426bl;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public ae f427bm;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public b0.b f431bq;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public bt.b f432br;

    /* JADX INFO: renamed from: bs, reason: collision with root package name */
    public b0.f f433bs;

    /* JADX INFO: renamed from: bt, reason: collision with root package name */
    public BleVM f434bt;

    /* JADX INFO: renamed from: bv, reason: collision with root package name */
    public BleManager f436bv;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public Integer f409ap = 0;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public Integer f428bn = 0;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public Integer f429bo = 0;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public Integer f430bp = 100;

    /* JADX INFO: renamed from: bu, reason: collision with root package name */
    public String f435bu = "";

    /* JADX INFO: renamed from: bw, reason: collision with root package name */
    public String f437bw = null;

    /* JADX INFO: renamed from: bx, reason: collision with root package name */
    public String f438bx = null;

    /* JADX INFO: renamed from: bz, reason: collision with root package name */
    public int f439bz = -1;
    public boolean A = false;
    public int B = 0;

    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean().f().intValue() != 8 || HotBleDeviceActivity.this.f427bm.d().intValue() >= 0) {
                HotBleDeviceActivity.this.finish();
                return;
            }
            ?? r7 = HotBleDeviceActivity.this;
            if (r7.f426bl == null) {
                r7.finish();
                return;
            }
            r7.f429bo = Integer.valueOf(Math.abs(r7.f427bm.d().intValue()));
            if (HotBleDeviceActivity.this.f429bo.intValue() % 1000 != 0) {
                HotBleDeviceActivity hotBleDeviceActivity = HotBleDeviceActivity.this;
                hotBleDeviceActivity.f429bo = Integer.valueOf(((hotBleDeviceActivity.f429bo.intValue() + 9) / 10) * 10);
            }
            HotBleDeviceActivity hotBleDeviceActivity2 = HotBleDeviceActivity.this;
            n.a(hotBleDeviceActivity2.f427bm, hotBleDeviceActivity2.f423bi, hotBleDeviceActivity2.f429bo.toString(), HotBleDeviceActivity.this, 1, 2);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/device/orderdetail", "data_json", u0.g.f(HotBleDeviceActivity.this.f426bl));
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
                HotBleDeviceActivity.this.E();
            } else {
                HotBleDeviceActivity.this.bl();
            }
        }
    }

    public class d implements BleManager.StateCallback {
        public d() {
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceActivity] */
        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void a(ConnectionState connectionState) {
            if (connectionState == ConnectionState.CONNECTING) {
                HotBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.au
                    @Override // java.lang.Runnable
                    public final void run() {
                        HotBleDeviceActivity.d.d(this.b);
                    }
                });
                return;
            }
            if (connectionState == ConnectionState.ERROR) {
                HotBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.av
                    @Override // java.lang.Runnable
                    public final void run() {
                        HotBleDeviceActivity.d.a(this.b);
                    }
                });
                HotBleDeviceActivity.this.finish();
                return;
            }
            if (connectionState == ConnectionState.DISCONNECTED) {
                ?? r1 = HotBleDeviceActivity.this;
                if (!r1.aj) {
                    r1.runOnUiThread(new Runnable() { // from class: bv.aw
                        @Override // java.lang.Runnable
                        public final void run() {
                            HotBleDeviceActivity.d.e(this.b);
                        }
                    });
                    HotBleDeviceActivity.this.finish();
                    return;
                }
            }
            if (connectionState == ConnectionState.READY) {
                HotBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.ax
                    @Override // java.lang.Runnable
                    public final void run() {
                        HotBleDeviceActivity.d.b(this.b);
                    }
                });
                HotBleDeviceActivity.this.runOnUiThread(new Runnable() { // from class: bv.ay
                    @Override // java.lang.Runnable
                    public final void run() {
                        HotBleDeviceActivity.d.c(this.b);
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
            HotBleDeviceActivity.this.ai();
            HotBleDeviceActivity hotBleDeviceActivity = HotBleDeviceActivity.this;
            if (hotBleDeviceActivity.f344al) {
                hotBleDeviceActivity.f344al = false;
                r0.e.e();
            }
        }

        public static /* synthetic */ void c(d dVar) {
            HotBleDeviceActivity.this.G();
            String strA = u0.c.a(BleProtocol.c(Integer.parseInt(HotBleDeviceActivity.this.f425bk.g()), Integer.parseInt(HotBleDeviceActivity.this.f425bk.d())));
            BleDeviceInfo bleDeviceInfoG = HotBleDeviceActivity.this.g(HotBleDeviceActivity.this.f436bv.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG == null) {
                j.c().f("查询设备状态失败!");
                HotBleDeviceActivity.this.finish();
                return;
            }
            if (!bleDeviceInfoG.a().equals(strA)) {
                HotBleDeviceActivity.this.f436bv.bq(BleProtocol.f(Integer.parseInt(HotBleDeviceActivity.this.f425bk.g()), Integer.parseInt(HotBleDeviceActivity.this.f425bk.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
            }
            BleDeviceInfo bleDeviceInfoG2 = HotBleDeviceActivity.this.g(HotBleDeviceActivity.this.f436bv.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
            if (bleDeviceInfoG2 == null) {
                j.c().f("查询设备状态失败!");
                HotBleDeviceActivity.this.finish();
                return;
            }
            q0.h.a().c("查询设备信息：" + bleDeviceInfoG2);
            HotBleDeviceActivity.this.f411ar.setText(bleDeviceInfoG2.d());
            r0.e.e();
            if (bleDeviceInfoG2.b().equals("01")) {
                r0.e.m(HotBleDeviceActivity.this, "正在采集记录...");
                HotBleDeviceActivity.this.B = bleDeviceInfoG2.c().intValue();
                HotBleDeviceActivity.this.bo();
            }
            if (!bleDeviceInfoG2.b().equals("02")) {
                HotBleDeviceActivity.this.ak.setEnabled(true);
                HotBleDeviceActivity.this.ak.setBackgroundResource(ao.d.w);
                return;
            }
            HotBleDeviceActivity.this.ak.setEnabled(false);
            HotBleDeviceActivity.this.ak.setBackgroundResource(ao.d.x);
            HotBleDeviceActivity.this.f431bq.aj(HotBleDeviceActivity.this.f427bm.k() + "", HotBleDeviceActivity.this.f425bk.b(), false);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Activity, com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.main.activity.bluetool.HotBleDeviceActivity] */
        public static /* synthetic */ void d(d dVar) {
            ?? r1 = HotBleDeviceActivity.this;
            if (r1.f344al) {
                return;
            }
            r1.f344al = true;
            r0.e.n(r1, "正在重新连接设备...", false);
            HotBleDeviceActivity.this.ak.setEnabled(false);
            HotBleDeviceActivity.this.ak.setBackgroundResource(ao.d.x);
        }

        public static /* synthetic */ void e(d dVar) {
            HotBleDeviceActivity hotBleDeviceActivity = HotBleDeviceActivity.this;
            if (hotBleDeviceActivity.f344al) {
                hotBleDeviceActivity.f344al = false;
                r0.e.e();
            }
        }

        public static /* synthetic */ void a(d dVar) {
            HotBleDeviceActivity hotBleDeviceActivity = HotBleDeviceActivity.this;
            if (hotBleDeviceActivity.f344al) {
                hotBleDeviceActivity.f344al = false;
                r0.e.e();
            }
            j.c().f("设备连接失败，请重试");
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HotBleDeviceActivity.this.f409ap.intValue() >= 3) {
                j.c().f("结束消费异常，请去个人中心查看记录");
                HotBleDeviceActivity.this.f409ap = 0;
                HotBleDeviceActivity.this.finish();
                return;
            }
            HotBleDeviceActivity.this.f431bq.ad(HotBleDeviceActivity.this.f427bm.k() + "", HotBleDeviceActivity.this.f437bw);
            Integer unused = HotBleDeviceActivity.this.f409ap;
            HotBleDeviceActivity hotBleDeviceActivity = HotBleDeviceActivity.this;
            hotBleDeviceActivity.f409ap = Integer.valueOf(hotBleDeviceActivity.f409ap.intValue() + 1);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HotBleDeviceActivity.this.finish();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HotBleDeviceActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void E() {
        if (this.f439bz == 1) {
            r0.e.m(this, "正在结束订单...");
            this.ak.setEnabled(false);
            H();
        } else {
            if (this.f427bm.d().intValue() + this.f427bm.c().intValue() >= (this.f428bn.intValue() * this.f430bp.intValue()) / 100) {
                F();
                return;
            }
            this.f429bo = u(Integer.valueOf((this.f428bn.intValue() - this.f427bm.d().intValue()) - this.f427bm.c().intValue()));
            if (App.get().getSysParaBean().e().intValue() == 1) {
                n.a(this.f427bm, this.ak, String.valueOf(this.f429bo), this, 1, 2);
            } else {
                u0.a.a(this, "余额不足是否充值", "/member/recharge");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void F() {
        r0.e.m(this, "正在创建订单...");
        String strBq = this.f436bv.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP);
        if (strBq == null) {
            r0.e.e();
            j.c().f("查询设备状态失败！");
            finish();
            return;
        }
        BleDeviceInfo bleDeviceInfoG = g(strBq);
        q0.h.a().c("查询设备信息：" + bleDeviceInfoG);
        r0.e.e();
        if (bleDeviceInfoG == null) {
            j.c().f("设备信息解析失败！");
            finish();
            return;
        }
        String strB = bleDeviceInfoG.b();
        if (strB.equals(BleErrorCode.RETURN_SUCCESS)) {
            r0.e.m(this, "正在启动设备");
            this.f434bt.e(this.f425bk.b(), this.f425bk.g(), String.valueOf(this.f427bm.b()), 0, this.f425bk.d(), 1);
        }
        if (strB.equals("01")) {
            r0.e.m(this, "正在处理记录...");
            bp();
        }
        if (strB.equals("02")) {
            r0.e.e();
            u0.a.l(this, "确认提示", "有订单在使用，是否结束当前订单？", new Runnable() { // from class: bv.aj
                @Override // java.lang.Runnable
                public final void run() {
                    this.b.I();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void H() {
        BleRecoderData bleRecoderDataH = h(this.f436bv.bq(BleProtocol.h(), BleProtocol.FunctionCode.COLLECT_DATA_RESP));
        if (bleRecoderDataH != null) {
            this.f437bw = bleRecoderDataH.a();
            this.f434bt.j(this.f425bk.b(), this.f425bk.g(), this.f425bk.d(), this.f427bm.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            return;
        }
        r0.e.e();
        this.ak.setEnabled(true);
        this.ak.setBackgroundResource(ao.d.w);
        j.c().f("设备无响应");
        finish();
    }

    private void J() {
        if (this.f425bk == null || this.f427bm == null) {
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(this.f428bn));
        BigDecimal bigDecimal2 = new BigDecimal("1000");
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
        BigDecimal bigDecimalAdd = new BigDecimal(this.f427bm.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.f427bm.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
        BigDecimal bigDecimalDivide2 = bigDecimalDivide.multiply(new BigDecimal(String.valueOf(this.f430bp))).divide(new BigDecimal("100"), 10, roundingMode);
        if (bigDecimalAdd.compareTo(bigDecimalDivide2) >= 0) {
            this.f413at.setText("0元");
            return;
        }
        BigDecimal bigDecimalSubtract = bigDecimalDivide2.subtract(bigDecimalAdd);
        this.f413at.setText(bigDecimalSubtract.setScale(3, RoundingMode.DOWN) + "元");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void aa(HotBleDeviceActivity hotBleDeviceActivity, x0.d dVar) {
        String strBq = hotBleDeviceActivity.f436bv.bq(BleProtocol.b(5, new byte[]{5}), BleProtocol.FunctionCode.DEL_RECORD_RESP);
        if (strBq == null || !strBq.substring(12, 14).equals(BleErrorCode.RETURN_SUCCESS)) {
            r0.e.e();
            j.c().f("取消记录失败！");
            hotBleDeviceActivity.finish();
            return;
        }
        hotBleDeviceActivity.w();
        r0.e.e();
        if (hotBleDeviceActivity.A) {
            hotBleDeviceActivity.A = false;
            r0.e.m(hotBleDeviceActivity, "正在启动设备");
            hotBleDeviceActivity.f434bt.e(hotBleDeviceActivity.f425bk.b(), hotBleDeviceActivity.f425bk.g(), String.valueOf(hotBleDeviceActivity.f427bm.b()), 0, hotBleDeviceActivity.f425bk.d(), 1);
        } else if (hotBleDeviceActivity.f439bz == 1) {
            hotBleDeviceActivity.f431bq.ad(hotBleDeviceActivity.f425bk.g(), hotBleDeviceActivity.f437bw);
        }
    }

    public static /* synthetic */ void ab(HotBleDeviceActivity hotBleDeviceActivity, String str) {
        hotBleDeviceActivity.getClass();
        r0.e.e();
        if (hotBleDeviceActivity.f438bx != null) {
            u0.a.j(hotBleDeviceActivity, "蓝牙连接异常", hotBleDeviceActivity.f438bx + "：已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", hotBleDeviceActivity.new f());
        }
    }

    public static /* synthetic */ void ae(HotBleDeviceActivity hotBleDeviceActivity, ae aeVar) {
        hotBleDeviceActivity.f427bm = aeVar;
        App.get().setUserinfoBean(aeVar);
        r0.e.e();
        if (aeVar.d().intValue() < 0) {
            hotBleDeviceActivity.f423bi.setText("去支付");
        } else {
            hotBleDeviceActivity.f423bi.setText("确认");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void af(HotBleDeviceActivity hotBleDeviceActivity, BleCreateXfOrderBean bleCreateXfOrderBean) {
        BleErrorCode.CreateOrderResult createOrderResultB = BleErrorCode.b(hotBleDeviceActivity.f436bv.bq(BaseActivity.k(bleCreateXfOrderBean.b()), BleProtocol.FunctionCode.SEND_ORDER_RESP), 0, Integer.parseInt(hotBleDeviceActivity.f425bk.g()), Integer.parseInt(hotBleDeviceActivity.f425bk.d()));
        if (createOrderResultB.success) {
            hotBleDeviceActivity.f437bw = String.valueOf(createOrderResultB.data.b());
            hotBleDeviceActivity.f434bt.i(hotBleDeviceActivity.f425bk.b(), hotBleDeviceActivity.f425bk.g(), String.valueOf(hotBleDeviceActivity.f427bm.b()), hotBleDeviceActivity.f425bk.d(), Integer.valueOf(createOrderResultB.data.b()), String.valueOf(createOrderResultB.data.c()));
        } else if (bleCreateXfOrderBean.a() == null) {
            r0.e.e();
            j.c().f("订单信息异常，请重试");
            hotBleDeviceActivity.finish();
        } else {
            r0.e.m(hotBleDeviceActivity, "创建订单失败,正在取消...");
            String strD = BleErrorCode.d(createOrderResultB.errorCode);
            hotBleDeviceActivity.f438bx = createOrderResultB.errorCode;
            hotBleDeviceActivity.f431bq.s(hotBleDeviceActivity.f425bk.b(), String.valueOf(hotBleDeviceActivity.f427bm.k()), hotBleDeviceActivity.f425bk.d(), String.valueOf(bleCreateXfOrderBean.a()), strD);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void am(HotBleDeviceActivity hotBleDeviceActivity) {
        hotBleDeviceActivity.getClass();
        r0.e.e();
        hotBleDeviceActivity.f436bv.aj();
        j.c().f("连接超时，设备可能正在被其他用户使用或设备不在线");
        hotBleDeviceActivity.finish();
    }

    public static /* synthetic */ void ap(HotBleDeviceActivity hotBleDeviceActivity, Boolean bool) {
        hotBleDeviceActivity.getClass();
        hotBleDeviceActivity.f427bm = App.get().getUserinfoBean();
        hotBleDeviceActivity.G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void aq(HotBleDeviceActivity hotBleDeviceActivity, BleRandomRsnBean bleRandomRsnBean) {
        String strBq = hotBleDeviceActivity.f436bv.bq(BaseActivity.k(bleRandomRsnBean.a()), BleProtocol.FunctionCode.CONFIRM_ORDER_RESP);
        r0.e.e();
        int i = Integer.parseInt(hotBleDeviceActivity.f425bk.g());
        int i2 = Integer.parseInt(hotBleDeviceActivity.f425bk.d());
        String str = hotBleDeviceActivity.f437bw;
        BleErrorCode.ConfirmOrderResult confirmOrderResultA = BleErrorCode.a(strBq, (str == null || str.isEmpty()) ? 0 : Integer.parseInt(hotBleDeviceActivity.f437bw), i, i2);
        if (confirmOrderResultA.success) {
            hotBleDeviceActivity.f439bz = 1;
            hotBleDeviceActivity.bn();
            if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
                return;
            }
            hotBleDeviceActivity.bm();
            return;
        }
        String str2 = hotBleDeviceActivity.f437bw;
        if (str2 == null || str2.isEmpty() || "null".equals(hotBleDeviceActivity.f437bw)) {
            r0.e.e();
            j.c().f("订单信息异常，请重试");
            hotBleDeviceActivity.finish();
        } else {
            r0.e.m(hotBleDeviceActivity, "确认消费订单失败,正在取消...");
            String strC = BleErrorCode.c(confirmOrderResultA.errorCode);
            hotBleDeviceActivity.f438bx = confirmOrderResultA.errorCode;
            hotBleDeviceActivity.f431bq.s(hotBleDeviceActivity.f425bk.b(), String.valueOf(hotBleDeviceActivity.f427bm.k()), hotBleDeviceActivity.f425bk.d(), String.valueOf(hotBleDeviceActivity.f437bw), strC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bl() {
        if (this.f427bm.d().intValue() < 0) {
            Integer numValueOf = Integer.valueOf(Math.abs(this.f427bm.d().intValue()));
            this.f429bo = numValueOf;
            if (numValueOf.intValue() % 1000 != 0) {
                this.f429bo = Integer.valueOf(((this.f429bo.intValue() + 9) / 10) * 10);
            }
            n.a(this.f427bm, this.ak, this.f429bo.toString(), this, 1, 2);
            return;
        }
        if (this.f439bz != 1) {
            F();
            return;
        }
        r0.e.m(this, "正在结束订单...");
        this.ak.setEnabled(false);
        H();
    }

    private void bm() {
        this.f419az.setVisibility(8);
        this.f416aw.setText("先使用\n后扣费");
        this.f416aw.setTextSize(18.0f);
        this.f418ay.setText("设备使用完成后\n再扣账户余额或支付消费金额");
        this.f412as.setVisibility(8);
        this.f422bh.setVisibility(8);
        int i = this.f439bz;
        if (i == -1) {
            this.ak.setText("使用设备");
            if (this.f427bm.d().intValue() < 0) {
                this.ak.setText("支付上次消费订单");
            }
        } else if (i == 1) {
            this.ak.setText("结束使用");
        }
        this.f414au.setVisibility(8);
        h hVar = this.f426bl;
        if (hVar != null) {
            String strH = hVar.h();
            String strE = this.f425bk.e();
            h hVar2 = this.f426bl;
            String str = String.format("消费金额：%s元 \n消费设备：%s \n消费时间：%s", strH, strE, hVar2 != null ? hVar2.g() : "");
            AppCompatTextView appCompatTextView = this.f415av;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
        }
        this.f423bi.setText("去支付");
    }

    private void bn() {
        if (this.f439bz == 1) {
            String strValueOf = String.valueOf(((double) this.f428bn.intValue()) / 1000.0d);
            this.f421bg.setVisibility(8);
            this.bc.setVisibility(8);
            this.be.setVisibility(0);
            this.f414au.setText("已预付 " + strValueOf + "元");
            this.f420ba.setText("设备名称：" + this.f425bk.e());
            this.bb.setText("设备类型：" + this.f425bk.c());
            this.f411ar.setText("订单使用中");
            this.ak.setText("结束使用");
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
            this.ak.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bo() {
        String strBq = this.f436bv.bq(BleProtocol.d(), BleProtocol.FunctionCode.COLLECT_DATA_RESP);
        if (strBq == null) {
            r0.e.e();
            j.c().f("获取记录失败!");
            finish();
            return;
        }
        BleRecoderData bleRecoderDataH = h(strBq);
        if (bleRecoderDataH != null) {
            this.f434bt.j(this.f425bk.b(), this.f425bk.g(), this.f425bk.d(), this.f427bm.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
            return;
        }
        r0.e.e();
        j.c().f("解析记录失败!");
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x(HotBleDeviceActivity hotBleDeviceActivity, n0.e eVar) {
        hotBleDeviceActivity.getClass();
        r0.e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(hotBleDeviceActivity, "操作异常", eVar.b(), hotBleDeviceActivity.new g());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            hotBleDeviceActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            hotBleDeviceActivity.finish();
        }
    }

    public static /* synthetic */ void y(HotBleDeviceActivity hotBleDeviceActivity, ar arVar) {
        if (hotBleDeviceActivity.f439bz == -1 && arVar.f().equals(hotBleDeviceActivity.f427bm.b().toString())) {
            hotBleDeviceActivity.f421bg.setVisibility(8);
            hotBleDeviceActivity.bc.setVisibility(8);
            hotBleDeviceActivity.be.setVisibility(0);
            String strValueOf = String.valueOf(((double) hotBleDeviceActivity.f428bn.intValue()) / 1000.0d);
            hotBleDeviceActivity.f414au.setText("已预付 " + strValueOf + "元");
            hotBleDeviceActivity.f420ba.setText("设备名称：" + hotBleDeviceActivity.f425bk.e());
            hotBleDeviceActivity.bb.setText("设备类型：" + hotBleDeviceActivity.f425bk.c());
            hotBleDeviceActivity.f439bz = 1;
            hotBleDeviceActivity.f411ar.setText("订单使用中");
            hotBleDeviceActivity.ak.setText("结束使用");
            hotBleDeviceActivity.ak.setEnabled(true);
            hotBleDeviceActivity.ak.setBackgroundResource(ao.d.w);
            hotBleDeviceActivity.ak.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void z(HotBleDeviceActivity hotBleDeviceActivity, h hVar) {
        hotBleDeviceActivity.getClass();
        r0.e.e();
        hotBleDeviceActivity.ak.setText("正在结算请稍后");
        if (hVar.i().equals("结算中")) {
            r0.e.l(hotBleDeviceActivity);
            new Handler(Looper.getMainLooper()).postDelayed(hotBleDeviceActivity.new e(), 2000L);
        } else {
            hotBleDeviceActivity.be.setVisibility(8);
            hotBleDeviceActivity.bd.setVisibility(0);
            hotBleDeviceActivity.ak.setVisibility(8);
            hotBleDeviceActivity.f418ay.setVisibility(8);
            hotBleDeviceActivity.f419az.setVisibility(8);
            hotBleDeviceActivity.f426bl = hVar;
            String str = String.format("预扣金额：%s元 \n消费金额：%s元 \n消费设备：%s \n消费时间：%s", hVar.j(), hVar.h(), hotBleDeviceActivity.f425bk.e(), hVar.g());
            AppCompatTextView appCompatTextView = hotBleDeviceActivity.f415av;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
            hotBleDeviceActivity.f411ar.setText("订单已结束");
            hotBleDeviceActivity.p();
            hotBleDeviceActivity.f423bi.setVisibility(0);
            hotBleDeviceActivity.f424bj.setVisibility(0);
            hotBleDeviceActivity.f433bs.ah();
        }
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        hotBleDeviceActivity.bm();
    }

    public void G() {
        BigDecimal bigDecimalDivide;
        this.f410aq.setText(this.f425bk.e());
        String strK = this.f425bk.k();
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
        bigDecimalDivide = bigDecimal2.divide(bigDecimal3, 10, roundingMode).multiply(new BigDecimal(this.f430bp.intValue())).divide(new BigDecimal("100"), 10, roundingMode);
        if (this.f427bm != null) {
            try {
                BigDecimal bigDecimal4 = new BigDecimal(this.f427bm.d().toString());
                BigDecimal bigDecimal5 = new BigDecimal("1000");
                RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                BigDecimal bigDecimalAdd = bigDecimal4.divide(bigDecimal5, 10, roundingMode2).add(new BigDecimal(this.f427bm.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode2));
                this.f417ax.setText(String.format("(可用余额：%.3f元)", bigDecimalAdd));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f412as.setText(String.format("-%.3f元", bigDecimalDivide));
                    this.ak.setText("使用设备");
                } else {
                    this.f412as.setText(String.format("-%.3f元", bigDecimalAdd));
                    BigDecimal scale = bigDecimalDivide.subtract(bigDecimalAdd).setScale(3, RoundingMode.DOWN);
                    this.ak.setText("支付 ￥" + scale);
                }
            } catch (NumberFormatException unused2) {
                this.f417ax.setText("(可用余额：0.000元)");
            }
        } else {
            this.f417ax.setText("(可用余额：0.000元)");
        }
        String strK2 = this.f425bk.k();
        if (strK2 == null || strK2.isEmpty()) {
            this.f416aw.setText("0元");
        } else {
            try {
                if (strK2.contains(",")) {
                    strK2 = strK2.split(",")[0];
                }
                this.f416aw.setText(String.format("%.3f元", Double.valueOf(Double.parseDouble(strK2) / 1000.0d)));
                this.f428bn = Integer.valueOf(Integer.parseInt(strK2));
                if (this.f427bm.d().intValue() + this.f427bm.c().intValue() < this.f428bn.intValue()) {
                    this.f429bo = Integer.valueOf((this.f428bn.intValue() - this.f427bm.d().intValue()) - this.f427bm.c().intValue());
                }
            } catch (NumberFormatException unused3) {
                this.f416aw.setText("0元");
            }
        }
        this.f439bz = -1;
        J();
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        bm();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I() {
        r0.e.m(this, "正在结束订单...");
        BleRecoderData bleRecoderDataH = h(this.f436bv.bq(BleProtocol.h(), BleProtocol.FunctionCode.COLLECT_DATA_RESP));
        if (bleRecoderDataH == null) {
            r0.e.e();
            j.c().f("结束订单失败");
        } else {
            this.A = true;
            this.f434bt.j(this.f425bk.b(), this.f425bk.g(), this.f425bk.d(), this.f427bm.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void ah() {
        j.c().f("连接设备中...");
        this.aj = true;
        bq();
        r0.e.e();
        r0.e.m(this, "正在加载数据...");
        this.f436bv.af(this.f425bk.b(), null);
        ao(new Runnable() { // from class: bv.ai
            @Override // java.lang.Runnable
            public final void run() {
                HotBleDeviceActivity.am(this.b);
            }
        });
    }

    public final void bp() {
        BleRecoderData bleRecoderDataH = h(this.f436bv.bq(BleProtocol.h(), BleProtocol.FunctionCode.COLLECT_DATA_RESP));
        if (bleRecoderDataH == null) {
            r0.e.e();
            j.c().f("采集记录失败");
        } else {
            this.A = true;
            this.f434bt.j(this.f425bk.b(), this.f425bk.g(), this.f425bk.d(), this.f427bm.b().toString(), bleRecoderDataH.a(), SdkVersion.MINI_VERSION, bleRecoderDataH.b());
        }
    }

    public void bq() {
        this.f436bv.br(new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        super.initData();
        r0.e.m(this, "正在加载数据...");
        this.f425bk = t.a(this.f435bu) ? new an() : (an) u0.g.d(this.f435bu, an.class);
        this.f427bm = App.get().getUserinfoBean();
        this.f431bq = j(b0.b.class);
        this.f434bt = j(BleVM.class);
        this.f432br = j(bt.b.class);
        this.f433bs = j(b0.f.class);
        BleManager bleManagerAy = BleManager.ay(this);
        this.f436bv = bleManagerAy;
        if (bleManagerAy.ax() != ConnectionState.READY) {
            r0.e.e();
            ag();
            return;
        }
        G();
        String strA = u0.c.a(BleProtocol.c(Integer.parseInt(this.f425bk.g()), Integer.parseInt(this.f425bk.d())));
        BleDeviceInfo bleDeviceInfoG = g(this.f436bv.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG == null) {
            j.c().f("查询设备状态失败!");
            r0.e.e();
            finish();
            return;
        }
        if (!bleDeviceInfoG.a().equals(strA)) {
            this.f436bv.bq(BleProtocol.f(Integer.parseInt(this.f425bk.g()), Integer.parseInt(this.f425bk.d())), BleProtocol.FunctionCode.SEND_PARAM_RESP);
        }
        BleDeviceInfo bleDeviceInfoG2 = g(this.f436bv.bq(BleProtocol.e(), BleProtocol.FunctionCode.QUERY_DEVICE_RESP));
        if (bleDeviceInfoG2 == null) {
            j.c().f("查询设备状态失败!");
            r0.e.e();
            finish();
            return;
        }
        q0.h.a().c("查询设备信息：" + bleDeviceInfoG2);
        this.f411ar.setText(bleDeviceInfoG2.d());
        r0.e.e();
        if (bleDeviceInfoG2.b().equals("01")) {
            r0.e.m(this, "正在采集记录...");
            bo();
        }
        if (!bleDeviceInfoG2.b().equals("02")) {
            this.ak.setEnabled(true);
            this.ak.setBackgroundResource(ao.d.w);
            return;
        }
        this.ak.setEnabled(false);
        this.ak.setBackgroundResource(ao.d.x);
        this.f431bq.aj(this.f427bm.k() + "", this.f425bk.b(), false);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.y);
        this.f410aq = findViewById(ao.e.f3);
        this.f411ar = findViewById(ao.e.X2);
        this.f412as = findViewById(ao.e.G2);
        this.f413at = findViewById(ao.e.h1);
        this.f414au = findViewById(ao.e.z2);
        this.f415av = findViewById(ao.e.D1);
        this.f416aw = findViewById(ao.e.D2);
        this.f417ax = findViewById(ao.e.r1);
        this.f418ay = findViewById(ao.e.F2);
        this.f419az = findViewById(ao.e.E2);
        this.f420ba = findViewById(ao.e.J1);
        this.bb = findViewById(ao.e.P1);
        this.f422bh = (RelativeLayout) findViewById(ao.e.A);
        this.f421bg = findViewById(ao.e.f33b0);
        this.bc = findViewById(ao.e.Z);
        this.bd = findViewById(ao.e.P);
        this.be = findViewById(ao.e.f16a0);
        this.bf = findViewById(ao.e.O);
        this.ak = findViewById(ao.e.t);
        this.f423bi = findViewById(ao.e.q);
        this.f424bj = findViewById(ao.e.ab);
        r();
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.f423bi.setOnClickListener(new a());
        this.f424bj.setOnClickListener(new b());
        this.ak.setOnClickListener(new c());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        bq();
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bv.al
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.ap(this.a, (Boolean) obj);
            }
        });
        this.f433bs.ai().observe(this, new Observer() { // from class: bv.am
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.ae(this.a, (x0.ae) obj);
            }
        });
        this.f431bq.an().observe(this, new Observer() { // from class: bv.an
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.y(this.a, (x0.ar) obj);
            }
        });
        this.f431bq.al().observe(this, new Observer() { // from class: bv.ao
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.z(this.a, (x0.h) obj);
            }
        });
        this.f434bt.f().observe(this, new Observer() { // from class: bv.ap
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.af(this.a, (BleCreateXfOrderBean) obj);
            }
        });
        this.f434bt.g().observe(this, new Observer() { // from class: bv.aq
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.aq(this.a, (BleRandomRsnBean) obj);
            }
        });
        this.f434bt.h().observe(this, new Observer() { // from class: bv.ar
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.aa(this.a, (x0.d) obj);
            }
        });
        this.f431bq.aa().observe(this, new Observer() { // from class: bv.as
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.ab(this.a, (String) obj);
            }
        });
        this.f434bt.a().observe(this, new Observer() { // from class: bv.at
            public final void onChanged(Object obj) {
                HotBleDeviceActivity.x(this.a, (n0.e) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        this.f436bv.as();
        super.onDestroy();
        r0.e.e();
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void onResume() {
        super.onResume();
    }
}
