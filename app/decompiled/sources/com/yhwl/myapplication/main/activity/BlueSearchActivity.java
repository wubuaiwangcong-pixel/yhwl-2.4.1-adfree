package com.yhwl.myapplication.main.activity;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import ao.c;
import b0.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.umeng.analytics.pro.ek;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.blueconnect.BleDevice;
import com.yhwl.myapplication.blueconnect.BleManager;
import com.yhwl.myapplication.blueconnect.BluetoothDeviceAdapter;
import com.yhwl.myapplication.blueconnect.ConnectionState;
import com.yhwl.myapplication.main.activity.BlueSearchActivity;
import com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity;
import com.yhwl.myapplication.zcom.App;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import q0.h;
import q0.i;
import q0.j;
import r0.e;
import u0.g;
import x0.aa;
import x0.ae;
import x0.an;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/blue/search")
public class BlueSearchActivity extends BleBaseActivity {

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public BleManager f283ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public List f284aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public an f285ar = null;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public BluetoothDeviceAdapter f286as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public RecyclerView f287at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public TextView f288au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public SwipeRefreshLayout f289av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public b0.b f290aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public f f291ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public Handler f292ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public Runnable f293az;

    public class a implements BleManager.StateCallback {
        public a() {
        }

        public static /* synthetic */ void b(a aVar) {
            BlueSearchActivity.this.bi();
            e.e();
        }

        public static /* synthetic */ void f(int i, int i2) {
            if (i == 0) {
                e.p("正在连接...");
                return;
            }
            e.p("正在重试（" + i + "/" + i2 + "）");
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void a(ConnectionState connectionState) {
            if (connectionState == ConnectionState.READY) {
                BlueSearchActivity.this.runOnUiThread(new Runnable() { // from class: bu.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlueSearchActivity.a.e(this.b);
                    }
                });
            } else if (connectionState == ConnectionState.ERROR) {
                BlueSearchActivity.this.runOnUiThread(new Runnable() { // from class: bu.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlueSearchActivity.a.a(this.b);
                    }
                });
            } else if (connectionState == ConnectionState.DISCONNECTED) {
                BlueSearchActivity.this.runOnUiThread(new Runnable() { // from class: bu.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        BlueSearchActivity.a.b(this.b);
                    }
                });
            }
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void c(final boolean z) {
            BlueSearchActivity.this.runOnUiThread(new Runnable() { // from class: bu.p
                @Override // java.lang.Runnable
                public final void run() {
                    BlueSearchActivity.a.c(this.b, z);
                }
            });
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void d(final List list) {
            BlueSearchActivity.this.runOnUiThread(new Runnable() { // from class: bu.r
                @Override // java.lang.Runnable
                public final void run() {
                    BlueSearchActivity.this.C(list);
                }
            });
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void e(BleDevice bleDevice) {
        }

        public static /* synthetic */ void c(a aVar, boolean z) {
            if (z) {
                BlueSearchActivity.this.f288au.setText("正在扫描设备...");
                return;
            }
            BlueSearchActivity.this.f288au.setText("扫描完成");
            if (BlueSearchActivity.this.f289av.isRefreshing()) {
                BlueSearchActivity.this.f289av.setRefreshing(false);
            }
        }

        public static /* synthetic */ void e(a aVar) {
            BlueSearchActivity.this.bi();
            String accId = App.get().getAccId();
            if ((accId == null || accId.isEmpty()) && App.get().getUserinfoBean() != null && App.get().getUserinfoBean().b() != null) {
                accId = App.get().getUserinfoBean().b().toString();
            }
            if (accId == null || accId.isEmpty()) {
                j.c().f("用户信息获取失败，请重新登录");
                e.e();
            } else if (BlueSearchActivity.this.f285ar == null) {
                j.c().f("设备信息异常，请重试");
                e.e();
            } else if (!String.valueOf(App.get().getIspId()).equals(BlueSearchActivity.this.f285ar.g())) {
                BlueSearchActivity.this.f290aw.p(BlueSearchActivity.this.f285ar.g(), accId);
            } else {
                e.e();
                BlueSearchActivity.this.bk();
            }
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void b(final int i, final int i2) {
            BlueSearchActivity.this.runOnUiThread(new Runnable() { // from class: bu.q
                @Override // java.lang.Runnable
                public final void run() {
                    BlueSearchActivity.a.f(i, i2);
                }
            });
        }

        public static /* synthetic */ void a(a aVar) {
            BlueSearchActivity.this.bi();
            e.e();
            j.c().f("设备连接失败，请重试");
        }
    }

    public class b implements BluetoothDeviceAdapter.OnItemClickListener {
        public b() {
        }

        @Override // com.yhwl.myapplication.blueconnect.BluetoothDeviceAdapter.OnItemClickListener
        public void a(an anVar, int i) {
            BlueSearchActivity.this.f285ar = anVar;
            BlueSearchActivity.this.bj();
        }

        @Override // com.yhwl.myapplication.blueconnect.BluetoothDeviceAdapter.OnItemClickListener
        public void b(an anVar, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void B() {
        if (!al()) {
            Toast.makeText((Context) this, (CharSequence) "缺少必要权限", 0).show();
            an();
        } else {
            this.f284aq.clear();
            this.f286as.notifyDataSetChanged();
            D();
            this.f283ap.bt(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ab(BlueSearchActivity blueSearchActivity, n0.e eVar) {
        blueSearchActivity.getClass();
        j.c().f(eVar.b());
        e.e();
        blueSearchActivity.finish();
    }

    public static /* synthetic */ void ad(BlueSearchActivity blueSearchActivity) {
        blueSearchActivity.bi();
        blueSearchActivity.f283ap.aj();
        j.c().f("已取消连接");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(BlueSearchActivity blueSearchActivity, n0.e eVar) {
        blueSearchActivity.getClass();
        j.c().f(eVar.b());
        e.e();
        blueSearchActivity.finish();
    }

    public static /* synthetic */ void af(ae aeVar) {
        String str;
        h hVarA = h.a();
        StringBuilder sb = new StringBuilder();
        sb.append("刷新用户信息: ");
        if (aeVar != null) {
            str = "余额=" + aeVar.d();
        } else {
            str = "null";
        }
        sb.append(str);
        hVarA.c(sb.toString());
        App.get().setUserinfoBean(aeVar);
    }

    public static /* synthetic */ void am(BlueSearchActivity blueSearchActivity, ae aeVar) {
        blueSearchActivity.getClass();
        h.a().c("bean:" + aeVar.toString());
        App.get().setUserinfoBean(aeVar);
        App.get().setIspId(aeVar.k().toString());
        i.a().d("ispId", aeVar.k() + "");
        blueSearchActivity.f291ax.ad();
    }

    public static /* synthetic */ void x(BlueSearchActivity blueSearchActivity) {
        blueSearchActivity.getClass();
        if (e.g()) {
            e.e();
            blueSearchActivity.f283ap.aj();
            j.c().f("连接超时，请重试");
        }
    }

    public static /* synthetic */ void y(BlueSearchActivity blueSearchActivity, final an anVar) {
        if (blueSearchActivity.f284aq.stream().anyMatch(new Predicate() { // from class: bu.j
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return anVar.b().equals(((x0.an) obj).b());
            }
        })) {
            return;
        }
        h.a().c("添加设备: " + anVar.e() + ", device: " + anVar.toString());
        blueSearchActivity.f284aq.add(anVar);
        blueSearchActivity.f286as.notifyDataSetChanged();
        blueSearchActivity.D();
    }

    public static /* synthetic */ void z(BlueSearchActivity blueSearchActivity, aa aaVar) {
        blueSearchActivity.getClass();
        e.e();
        h.a().c("切换项目后执行更新项目信息");
        App.get().setSysParaBean(aaVar);
        blueSearchActivity.bk();
    }

    public final void A() {
        bi();
        this.f292ay = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() { // from class: bu.l
            @Override // java.lang.Runnable
            public final void run() {
                BlueSearchActivity.x(this.b);
            }
        };
        this.f293az = runnable;
        this.f292ay.postDelayed(runnable, 45000L);
    }

    public final void C(List list) {
        for (int i = 0; i < list.size(); i++) {
            this.f290aw.ah("0", ((BleDevice) list.get(i)).c(), true);
        }
    }

    public final void D() {
        if (this.f284aq.isEmpty()) {
            findViewById(ao.e.H).setVisibility(0);
            this.f287at.setVisibility(8);
        } else {
            findViewById(ao.e.H).setVisibility(8);
            this.f287at.setVisibility(0);
        }
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void ah() {
        B();
    }

    public final void bi() {
        Runnable runnable;
        Handler handler = this.f292ay;
        if (handler == null || (runnable = this.f293az) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
        this.f292ay = null;
        this.f293az = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bj() {
        if (!this.f285ar.h().equals(SdkVersion.MINI_VERSION)) {
            j.c().f("设备后台状态异常，请联系管理人员");
            finish();
        } else {
            this.f291ax.ah();
            e.o(this, "正在连接...", true, new Runnable() { // from class: bu.k
                @Override // java.lang.Runnable
                public final void run() {
                    BlueSearchActivity.ad(this.b);
                }
            });
            A();
            this.f283ap.ao(this.f285ar.b());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void bk() {
        switch (App.get().getSysParaBean().j().intValue()) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
                App.get().setConnectType(p0.a.BLUETOOTH);
                e.e();
                String strL = this.f285ar.l();
                strL.getClass();
                byte b2 = -1;
                switch (strL.hashCode()) {
                    case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                        if (strL.equals(SdkVersion.MINI_VERSION)) {
                            b2 = 0;
                        }
                        break;
                    case 50:
                        if (strL.equals("2")) {
                            b2 = 1;
                        }
                        break;
                    case 51:
                        if (strL.equals("3")) {
                            b2 = 2;
                        }
                        break;
                    case 52:
                        if (strL.equals("4")) {
                            b2 = 3;
                        }
                        break;
                    case 53:
                        if (strL.equals("5")) {
                            b2 = 4;
                        }
                        break;
                    case 54:
                        if (strL.equals("6")) {
                            b2 = 5;
                        }
                        break;
                    case 55:
                        if (strL.equals("7")) {
                            b2 = 6;
                        }
                        break;
                    case 56:
                        if (strL.equals("8")) {
                            b2 = 7;
                        }
                        break;
                    case 57:
                        if (strL.equals("9")) {
                            b2 = 8;
                        }
                        break;
                    case 1567:
                        if (strL.equals("10")) {
                            b2 = 9;
                        }
                        break;
                    case 1568:
                        if (strL.equals("11")) {
                            b2 = 10;
                        }
                        break;
                    case 1569:
                        if (strL.equals("12")) {
                            b2 = 11;
                        }
                        break;
                    case 1570:
                        if (strL.equals("13")) {
                            b2 = 12;
                        }
                        break;
                    case 1571:
                        if (strL.equals("14")) {
                            b2 = ek.k;
                        }
                        break;
                    case 1572:
                        if (strL.equals("15")) {
                            b2 = ek.l;
                        }
                        break;
                    case 1573:
                        if (strL.equals("16")) {
                            b2 = ek.m;
                        }
                        break;
                    case 1574:
                        if (strL.equals("17")) {
                            b2 = ek.n;
                        }
                        break;
                    case 1575:
                        if (strL.equals("18")) {
                            b2 = 17;
                        }
                        break;
                    case 1576:
                        if (strL.equals("19")) {
                            b2 = 18;
                        }
                        break;
                    case 1598:
                        if (strL.equals("20")) {
                            b2 = 19;
                        }
                        break;
                    case 1599:
                        if (strL.equals("21")) {
                            b2 = 20;
                        }
                        break;
                    case 1600:
                        if (strL.equals("22")) {
                            b2 = 21;
                        }
                        break;
                }
                switch (b2) {
                    case 0:
                        App.get().start("/device/detailreshui/ble", "data_json", g.f(this.f285ar));
                        break;
                    case 1:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 2:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 3:
                        App.get().start("/device/detail/reshui/direct/ble", "data_json", g.f(this.f285ar));
                        break;
                    case 4:
                        App.get().start("/device/detailhairdryeryk/ble", "data_json", g.f(this.f285ar));
                        break;
                    case 5:
                        App.get().start("/device/detailhairdryerdirect/ble", "data_json", g.f(this.f285ar));
                        break;
                    case 6:
                        App.get().start("/device/detailxiyi/ble", "data_json", g.f(this.f285ar));
                        break;
                    case 7:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 8:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 9:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 10:
                        App.get().start("/device/detailreshui/ble", "data_json", g.f(this.f285ar));
                        break;
                    case 11:
                        App.get().start("/device/detail/reshui/direct/ble", "data_json", g.f(this.f285ar));
                        break;
                    case 12:
                        App.get().start("/device/detail/OCTYK/Ble", "data_json", g.f(this.f285ar));
                        break;
                    case 13:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 14:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 15:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 16:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 17:
                        j.c().f("当前设备功能未开放");
                        break;
                    case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 19:
                        j.c().f("当前设备功能未开放");
                        break;
                    case 20:
                        j.c().f("当前设备功能未开放");
                        break;
                    case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                        j.c().f("当前设备功能未开放");
                        break;
                    default:
                        j.c().f("未知的设备");
                        break;
                }
                break;
            case 1:
                j.c().f("该项目只支持微信小程序使用");
                break;
            case 2:
                j.c().f("该项目只支持支付宝小程序使用");
                break;
            default:
                j.c().f("状态异常");
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bv() {
        this.f284aq.clear();
        this.f286as.notifyDataSetChanged();
        D();
        if (al()) {
            this.f283ap.bt(null);
            this.f288au.setText("正在刷新设备列表...");
        } else {
            this.f289av.setRefreshing(false);
            Toast.makeText((Context) this, (CharSequence) "缺少必要权限，无法刷新", 0).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bw() {
        this.f286as = new BluetoothDeviceAdapter(this.f284aq, new b());
        this.f287at.setLayoutManager(new LinearLayoutManager(this));
        this.f287at.setAdapter(this.f286as);
    }

    public final void bx() {
        this.f283ap.br(new a());
    }

    public final void bz() {
        this.f289av.setColorSchemeResources(new int[]{c.h, c.i, c.g});
        this.f289av.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: bu.c
            public final void onRefresh() {
                this.a.bv();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.f283ap = BleManager.ay(this);
        this.f290aw = j(b0.b.class);
        this.f291ax = j(f.class);
        this.f284aq = new ArrayList();
        bw();
        bz();
        bx();
        ag();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.b);
        this.f287at = findViewById(ao.e.M0);
        this.f288au = (TextView) findViewById(ao.e.U2);
        this.f289av = findViewById(ao.e.T0);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f290aw.a().observe(this, new Observer() { // from class: bu.d
            public final void onChanged(Object obj) {
                BlueSearchActivity.ab(this.a, (n0.e) obj);
            }
        });
        this.f291ax.a().observe(this, new Observer() { // from class: bu.e
            public final void onChanged(Object obj) {
                BlueSearchActivity.ae(this.a, (n0.e) obj);
            }
        });
        this.f290aw.am().observe(this, new Observer() { // from class: bu.f
            public final void onChanged(Object obj) {
                BlueSearchActivity.y(this.a, (x0.an) obj);
            }
        });
        this.f290aw.w().observe(this, new Observer() { // from class: bu.g
            public final void onChanged(Object obj) {
                BlueSearchActivity.am(this.a, (x0.ae) obj);
            }
        });
        this.f291ax.ae().observe(this, new Observer() { // from class: bu.h
            public final void onChanged(Object obj) {
                BlueSearchActivity.z(this.a, (aa) obj);
            }
        });
        this.f291ax.ai().observe(this, new Observer() { // from class: bu.i
            public final void onChanged(Object obj) {
                BlueSearchActivity.af((x0.ae) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity, com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        super.onDestroy();
        bi();
        BleManager bleManager = this.f283ap;
        if (bleManager == null || !bleManager.bd()) {
            return;
        }
        this.f283ap.bu();
    }

    @Override // com.yhwl.myapplication.main.activity.bluetool.BleBaseActivity
    public void onResume() {
        super.onResume();
        bx();
    }
}
