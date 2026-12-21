package a0;

import a0.ab;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.DislikeInfo;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.umeng.analytics.pro.ek;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.blueconnect.BleDevice;
import com.yhwl.myapplication.blueconnect.BleManager;
import com.yhwl.myapplication.blueconnect.ConnectionState;
import com.yhwl.myapplication.main.activity.BlueSearchActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.view.PullRefreshView;
import com.yhwl.myapplication.zcom.view.WrapContentHeightViewPager;
import com.yhwl.scan.OnScanCancelListener;
import com.yhwl.scan.OnScanSuccessListener;
import com.yhwl.scan.ScanStarter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ab extends n0.f {
    public b0.c aa;
    public b0.b ab;
    public b0.f ad;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public ViewPager f7ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public LinearLayout f8ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public ImageView[] f9aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public int f10ar;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public List f13au;
    public TTAdNative c;
    public TTNativeExpressAd d;
    public FrameLayout g;
    public AppCompatImageView m;
    public LinearLayoutCompat n;
    public AppCompatTextView o;
    public AppCompatTextView p;
    public RelativeLayout q;
    public WrapContentHeightViewPager r;
    public LinearLayout s;
    public ImageView[] v;
    public GridView w;
    public bz.k x;
    public b0.d z;
    public long e = 0;
    public boolean f = false;
    public TabLayout h = null;
    public ViewPager i = null;
    public AppBarLayout j = null;
    public PullRefreshView[] k = null;
    public boolean l = false;
    public List t = new ArrayList();
    public List u = new ArrayList();
    public final ArrayList y = new ArrayList();
    public bt.a ac = null;
    public int ae = 1;
    public final ArrayList[] af = new ArrayList[1];
    public final bz.i[] ag = new bz.i[1];
    public String ah = "";
    public x0.an ai = null;
    public BleManager aj = null;
    public Handler ak = null;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public Runnable f4al = null;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public s f5am = s.NONE;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public boolean f6an = false;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public int f11as = 10;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public List f12at = new ArrayList();

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public boolean f14av = true;

    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
            for (int i2 = 0; i2 < ab.this.f10ar; i2++) {
                if (i2 == i) {
                    ab.this.f9aq[i2].setImageResource(ao.g.z);
                } else {
                    ab.this.f9aq[i2].setImageResource(ao.g.aa);
                }
            }
        }
    }

    public class b implements TTAdNative.NativeExpressAdListener {
        public b() {
        }

        public void onError(int i, String str) {
            Log.e("MainHomeFragment banner广告失败" + i, str);
            ab.this.g.removeAllViews();
            ab.this.g.setVisibility(8);
        }

        public void onNativeExpressAdLoad(List list) {
            if (list == null || list.size() == 0) {
                return;
            }
            if (ab.this.d != null) {
                ab.this.d.destroy();
            }
            ab.this.d = (TTNativeExpressAd) list.get(0);
            ab.this.d.setSlideIntervalTime(30000);
            ab abVar = ab.this;
            abVar.bf(abVar.d);
            ab.this.e = System.currentTimeMillis();
        }
    }

    public class c implements TTNativeExpressAd.ExpressAdInteractionListener {
        public c() {
        }

        public void onAdClicked(View view, int i) {
        }

        public void onAdShow(View view, int i) {
        }

        public void onRenderFail(View view, String str, int i) {
            Log.e("ExpressView", "render fail:" + (System.currentTimeMillis() - ab.this.e));
        }

        public void onRenderSuccess(View view, float f, float f2) {
            Log.e("ExpressView", "render suc:" + (System.currentTimeMillis() - ab.this.e));
        }
    }

    public class d implements TTAppDownloadListener {
        public d() {
        }

        public void onDownloadActive(long j, long j2, String str, String str2) {
            if (ab.this.f) {
                return;
            }
            ab.this.f = true;
        }

        public void onDownloadFailed(long j, long j2, String str, String str2) {
        }

        public void onDownloadFinished(long j, String str, String str2) {
        }

        public void onDownloadPaused(long j, long j2, String str, String str2) {
        }

        public void onIdle() {
        }

        public void onInstalled(String str, String str2) {
        }
    }

    public class e implements q0.b.c {
        public e() {
        }

        @Override // q0.b.c
        public void a(FilterWord filterWord) {
            ab.this.g.removeAllViews();
        }
    }

    public class f implements TTAdDislike.DislikeInteractionCallback {
        public f() {
        }

        public void onCancel() {
        }

        public void onSelected(int i, String str, boolean z) {
            ab.this.g.removeAllViews();
        }

        public void onShow() {
        }
    }

    public class g implements OnScanCancelListener {
        public g() {
        }

        @Override // com.yhwl.scan.OnScanCancelListener
        public void onCancel() {
            Log.d("MainHomeFragment", "Scan cancelled");
        }
    }

    public class h implements OnScanSuccessListener {
        public h() {
        }

        @Override // com.yhwl.scan.OnScanSuccessListener
        public void onSuccess(String str) {
            ab.this.bn(str);
        }
    }

    public class i implements ViewPager.OnPageChangeListener {
        public final /* synthetic */ int a;

        public i(int i) {
            this.a = i;
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
            for (int i2 = 0; i2 < this.a; i2++) {
                if (i2 == i) {
                    ab.this.v[i2].setImageResource(ao.g.z);
                } else {
                    ab.this.v[i2].setImageResource(ao.g.aa);
                }
            }
        }
    }

    public class j implements AppBarLayout.OnOffsetChangedListener {
        public j() {
        }

        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            if (i != 0 && !ab.this.l && ab.this.bt()) {
                ab.this.l = true;
                appBarLayout.setExpanded(true, false);
                ab.this.l = false;
                return;
            }
            boolean z = i == 0;
            for (PullRefreshView pullRefreshView : ab.this.k) {
                if (pullRefreshView != null) {
                    pullRefreshView.setCanRefresh(z);
                }
            }
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ab.this.X();
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().isGuest(ab.this.getContext())) {
                return;
            }
            App.get().start("/service/noticelist");
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEventBus.get("tab_select").post(SdkVersion.MINI_VERSION);
        }
    }

    public class n implements AdapterView.OnItemClickListener {
        public n() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            x0.ab abVar = (x0.ab) ab.this.x.getItem(i);
            x0.ac acVar = new x0.ac();
            acVar.f(abVar.w());
            acVar.g(abVar.d());
            acVar.h(abVar.l());
            App.get().start("/task/mydetail", "data_json", u0.g.f(acVar));
        }
    }

    public class o implements PullRefreshView.c {
        public o() {
        }

        @Override // com.yhwl.myapplication.zcom.view.PullRefreshView.c
        public void a() {
            ab.this.bk();
        }

        @Override // com.yhwl.myapplication.zcom.view.PullRefreshView.c
        public void onRefresh() {
            ab.this.ae = 1;
            ab.this.bk();
        }
    }

    public class p implements View.OnClickListener {
        public final /* synthetic */ x0.a b;

        public p(x0.a aVar) {
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                App.get().clickAdvJump(this.b, ab.this.getActivity());
            } catch (Exception unused) {
                q0.h.a().c("App startError");
            }
        }
    }

    public class r implements AdapterView.OnItemClickListener {
        public final /* synthetic */ GridView b;

        public r(GridView gridView) {
            this.b = gridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            Object itemAtPosition = this.b.getItemAtPosition(i);
            if (itemAtPosition == null || !(itemAtPosition instanceof x0.e)) {
                return;
            }
            x0.e eVar = (x0.e) itemAtPosition;
            if (eVar.c().equals(SdkVersion.MINI_VERSION)) {
                App.get().start("/web/show", "data_url", eVar.g());
                return;
            }
            if (eVar.c().equals("2")) {
                ab.this.bx(eVar.a(), eVar.i());
                return;
            }
            if (eVar.c().equals("3")) {
                if (!eVar.h().equals(SdkVersion.MINI_VERSION)) {
                    App.get().start("/web/show", "data_url", eVar.f());
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(eVar.f()));
                intent.addFlags(268435456);
                ab.this.startActivity(intent);
                return;
            }
            if (eVar.c().equals("4")) {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(eVar.d()));
                intent2.addFlags(268435456);
                ab.this.startActivity(intent2);
            } else if (eVar.c().equals("5")) {
                Intent intent3 = new Intent("android.intent.action.VIEW");
                intent3.setData(Uri.parse(eVar.b()));
                intent3.addFlags(268435456);
                ab.this.startActivity(intent3);
            }
        }
    }

    public enum s {
        NONE,
        BLE_ONLY,
        BLE_PREFER,
        G4_PREFER,
        G4_ONLY,
        BLE_AFTER_G4_OFFLINE
    }

    public static /* synthetic */ void aa(ab abVar, x0.ar arVar) {
        abVar.getClass();
        boolean zEquals = SdkVersion.MINI_VERSION.equals(arVar.i());
        s sVar = abVar.f5am;
        abVar.f5am = s.NONE;
        r0.e.e();
        if (sVar == s.G4_PREFER) {
            if (zEquals) {
                abVar.bw();
                return;
            } else {
                abVar.f5am = s.BLE_AFTER_G4_OFFLINE;
                abVar.d0();
                return;
            }
        }
        if (sVar == s.G4_ONLY) {
            if (zEquals) {
                abVar.bw();
                return;
            } else {
                q0.j.c().f("设备离线或者连接设备超时，请稍后重试");
                return;
            }
        }
        if (sVar == s.BLE_PREFER) {
            if (zEquals) {
                abVar.bw();
            } else {
                q0.j.c().f("设备离线或者连接设备超时，请稍后重试");
            }
        }
    }

    public static /* synthetic */ void ab(ab abVar) {
        abVar.getClass();
        abVar.f5am = s.NONE;
        abVar.bh();
        q0.j.c().f("已取消");
    }

    public static /* synthetic */ void ad(ab abVar, ArrayList arrayList) {
        abVar.y.clear();
        abVar.y.addAll(arrayList);
        abVar.x.notifyDataSetChanged();
    }

    private int bj() {
        float f2 = getResources().getDisplayMetrics().density;
        int i2 = ((int) (getResources().getDisplayMetrics().widthPixels - (72.0f * f2))) / 2;
        return i2 > 0 ? i2 : (int) (f2 * 120.0f);
    }

    private void bk(PullRefreshView pullRefreshView) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (pullRefreshView == null) {
            return;
        }
        SwipeRefreshLayout childAt = pullRefreshView.getChildAt(0);
        if (childAt != null && (layoutParams2 = childAt.getLayoutParams()) != null) {
            layoutParams2.height = -2;
            childAt.setLayoutParams(layoutParams2);
        }
        RecyclerView recyclerView = pullRefreshView.getRecyclerView();
        if (recyclerView == null || (layoutParams = recyclerView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -2;
        recyclerView.setLayoutParams(layoutParams);
    }

    public static boolean bs(String str) {
        return str.matches("^(https://www\\.szyhznkj\\.net/minapp|https://yhapp\\.szyhznkj\\.net/yhApp|https://www\\.szyhznkj\\.net/mhzzxy)(?:\\?|&).*isp=.*");
    }

    public static boolean bu(String str) {
        return str.matches("^(https://www\\.szyhznkj\\.net/minapp|https://yhapp\\.szyhznkj\\.net/yhApp|https://www\\.szyhznkj\\.net/mhzzxy)(?:\\?|&).*name=.*");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void bw() {
        r0.e.e();
        this.ai.n(this.ah);
        switch (App.get().getSysParaBean().j().intValue()) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
                String strL = this.ai.l();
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
                        App.get().start("/device/detailreshui", "data_json", u0.g.f(this.ai));
                        break;
                    case 1:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 2:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 3:
                        App.get().start("/device/detail/reshui/direct", "data_json", u0.g.f(this.ai));
                        break;
                    case 4:
                        App.get().start("/device/detailhairdryeryk", "data_json", u0.g.f(this.ai));
                        break;
                    case 5:
                        App.get().start("/device/detailhairdryerdirect", "data_json", u0.g.f(this.ai));
                        break;
                    case 6:
                        App.get().start("/device/detailxiyi", "data_json", u0.g.f(this.ai));
                        break;
                    case 7:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 8:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 9:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 10:
                        App.get().start("/device/detailreshui", "data_json", u0.g.f(this.ai));
                        break;
                    case 11:
                        App.get().start("/device/detail/reshui/direct", "data_json", u0.g.f(this.ai));
                        break;
                    case 12:
                        App.get().start("/device/detail/OCTYK", "data_json", u0.g.f(this.ai));
                        break;
                    case 13:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 14:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 15:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 16:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 17:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 19:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 20:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    default:
                        q0.j.c().f("未知的设备");
                        break;
                }
                break;
            case 1:
                q0.j.c().f("该项目只支持微信小程序使用");
                break;
            case 2:
                q0.j.c().f("该项目只支持支付宝小程序使用");
                break;
            default:
                q0.j.c().f("状态异常");
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        if (App.get().getUserinfoBean().k() == null) {
            r0.e.m(getActivity(), "用户信息初始化中");
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: a0.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.b.c0();
                }
            }, 2000L);
            return;
        }
        r0.e.e();
        if (App.get().getUserinfoBean().k().intValue() != 0 && App.get().getUserinfoBean().g().intValue() == 0) {
            q0.j.c().f("账户已锁定，请与管理员联系");
        } else if (App.get().getUserinfoBean().k().intValue() == 0 || !App.get().isNeedDeposit(getActivity())) {
            ScanStarter.with(getActivity()).onSuccess(new h()).onCancel(new g()).open();
        }
    }

    public static /* synthetic */ void j(final ab abVar, x0.d dVar) {
        r0.e.o(abVar.getActivity(), "正在查询设备状态...", true, new Runnable() { // from class: a0.o
            @Override // java.lang.Runnable
            public final void run() {
                ab.ab(this.b);
            }
        });
        abVar.bh();
        abVar.ak = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() { // from class: a0.p
            @Override // java.lang.Runnable
            public final void run() {
                ab.u(this.b);
            }
        };
        abVar.f4al = runnable;
        abVar.ak.postDelayed(runnable, 10000L);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: a0.r
            @Override // java.lang.Runnable
            public final void run() {
                ab abVar2 = this.b;
                abVar2.ab.ag(abVar2.ai.g(), abVar2.ai.b());
            }
        }, 2000L);
    }

    public static /* synthetic */ void k(ab abVar, Boolean bool) {
        abVar.getClass();
        x0.aa sysParaBean = App.get().getSysParaBean();
        x0.ae userinfoBean = App.get().getUserinfoBean();
        if (sysParaBean == null || userinfoBean == null || abVar.p == null || userinfoBean.k().intValue() == 0) {
            return;
        }
        abVar.p.setText(sysParaBean.g());
    }

    public static /* synthetic */ void l(n0.e eVar) {
        if (eVar.a() == 401) {
            q0.i.a().d("isLogin", "0");
            w0.a.q().am("");
            App.get().setLogin(false);
            q0.j.c().f("登录已过期，请重新登录");
            App.get().startMemberLogin();
        }
        if (eVar.a() == 500) {
            q0.j.c().f(eVar.b());
        }
    }

    public static /* synthetic */ void m(ab abVar, ArrayList arrayList) {
        abVar.getClass();
        if (arrayList.isEmpty()) {
            abVar.q.setVisibility(8);
            return;
        }
        abVar.q.setVisibility(0);
        if (arrayList.size() <= 5) {
            ViewGroup.LayoutParams layoutParams = abVar.q.getLayoutParams();
            layoutParams.height = (int) TypedValue.applyDimension(1, 85.0f, abVar.getResources().getDisplayMetrics());
            abVar.q.setLayoutParams(layoutParams);
        }
        abVar.f12at.clear();
        abVar.f12at.addAll(arrayList);
        abVar.bp();
    }

    public static /* synthetic */ void n(ab abVar, x0.ae aeVar) {
        abVar.getClass();
        q0.h.a().c("bean:" + aeVar.toString());
        App.get().setUserinfoBean(aeVar);
        q0.i.a().d("ispId", aeVar.k() + "");
        abVar.ad.ad();
        abVar.n.setVisibility(0);
        LiveEventBus.get("update_userinfo").post(Boolean.TRUE);
    }

    public static /* synthetic */ void o(ab abVar, x0.an anVar) {
        abVar.bh();
        q0.h.a().c("进入了一次");
        abVar.ai = anVar;
        x0.ae userinfoBean = App.get().getUserinfoBean();
        if (abVar.f14av) {
            abVar.ab.v(anVar.g(), anVar.d(), anVar.b());
            abVar.f14av = false;
            return;
        }
        abVar.f14av = true;
        abVar.ab.p(anVar.g(), userinfoBean.b() + "");
    }

    public static /* synthetic */ void q(final ab abVar, ArrayList arrayList) {
        abVar.getClass();
        try {
            if (abVar.ae == 1) {
                abVar.af[0].clear();
            }
            abVar.af[0].addAll(arrayList);
            abVar.ag[0].notifyDataSetChanged();
            abVar.ae++;
            abVar.k[0].h();
            abVar.i.post(new Runnable() { // from class: a0.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.b.bz();
                }
            });
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void r(ab abVar) {
        abVar.bh();
        BleManager bleManager = abVar.aj;
        if (bleManager != null) {
            bleManager.bu();
            abVar.aj.aj();
        }
        abVar.f5am = s.NONE;
        abVar.f6an = false;
        q0.j.c().f("已取消连接");
    }

    public static /* synthetic */ void u(ab abVar) {
        abVar.getClass();
        r0.e.e();
        abVar.f5am = s.NONE;
        q0.j.c().f("设备信息查询超时，请重试");
    }

    public static /* synthetic */ void v(ab abVar, x0.aa aaVar) {
        abVar.getClass();
        q0.h.a().c("切换项目后执行更新项目信息");
        App.get().setSysParaBean(aaVar);
        abVar.a0(abVar.ai);
        LiveEventBus.get("login_wx").post(Boolean.TRUE);
    }

    public static /* synthetic */ void w(ab abVar) {
        abVar.getClass();
        int iAbs = Math.abs(App.get().getUserinfoBean().d().intValue());
        if (iAbs % 1000 != 0) {
            iAbs = ((iAbs + 9) / 10) * 10;
        }
        u0.n.a(App.get().getUserinfoBean(), new AppCompatButton(abVar.getContext()), String.valueOf(iAbs), abVar.getContext(), 1, 2);
    }

    public static /* synthetic */ void y(ab abVar, n0.e eVar) {
        abVar.getClass();
        r0.e.e();
        abVar.bh();
        abVar.f5am = s.NONE;
        if (eVar.a() == 401) {
            q0.i.a().d("isLogin", "0");
            w0.a.q().am("");
            App.get().setLogin(false);
            q0.j.c().f("登录已过期，请重新登录");
            App.get().startMemberLogin();
            return;
        }
        if (eVar.a() == 500) {
            q0.j.c().f(eVar.b());
            return;
        }
        if (eVar.a() == 1) {
            String strB = eVar.b();
            q0.j jVarC = q0.j.c();
            if (strB == null || strB.isEmpty()) {
                strB = "设备离线或者连接设备超时，请稍后重试";
            }
            jVarC.f(strB);
        }
    }

    public static /* synthetic */ void z(ab abVar) {
        abVar.getClass();
        r0.e.e();
        BleManager bleManager = abVar.aj;
        if (bleManager != null) {
            bleManager.bu();
            abVar.aj.aj();
        }
        abVar.bl();
    }

    public final void V(String str, int i2, int i3) {
        this.g.removeAllViews();
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str).setAdCount(1).setExpressViewAcceptedSize(i2, i3).build();
        TTAdNative tTAdNative = this.c;
        if (tTAdNative == null) {
            return;
        }
        tTAdNative.loadBannerExpressAd(adSlotBuild, new b());
    }

    public final void W() {
        if (Build.VERSION.SDK_INT >= 31) {
            requestPermissions(new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"}, 103);
        } else {
            requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 103);
        }
    }

    public void X() {
        if (!App.get().isLogin()) {
            App.get().startMemberLogin();
        } else if (App.get().isWechatAuth()) {
            c0();
        } else {
            App.get().showAuthDialog(getContext());
        }
    }

    public void a0(x0.an anVar) {
        String strM = anVar.m();
        strM.getClass();
        switch (strM) {
            case "1":
                this.f5am = s.BLE_ONLY;
                d0();
                break;
            case "2":
                this.f5am = s.G4_ONLY;
                this.ab.aj(anVar.g(), anVar.b(), false);
                break;
            case "3":
                this.f5am = s.BLE_PREFER;
                d0();
                break;
            case "4":
                this.f5am = s.G4_PREFER;
                this.ab.aj(anVar.g(), anVar.b(), false);
                break;
        }
    }

    public final void b0() {
        bh();
        this.ak = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() { // from class: a0.n
            @Override // java.lang.Runnable
            public final void run() {
                ab.z(this.b);
            }
        };
        this.f4al = runnable;
        this.ak.postDelayed(runnable, 20000L);
    }

    public final void bf(TTNativeExpressAd tTNativeExpressAd) {
        FrameLayout frameLayout;
        tTNativeExpressAd.setExpressInteractionListener(new c());
        View expressAdView = this.d.getExpressAdView();
        if (expressAdView != null && (frameLayout = this.g) != null) {
            frameLayout.removeAllViews();
            this.g.addView(expressAdView);
            this.g.setVisibility(0);
        }
        bg(tTNativeExpressAd, false);
        if (tTNativeExpressAd.getInteractionType() != 4) {
            return;
        }
        tTNativeExpressAd.setDownloadListener(new d());
    }

    public final void bg(TTNativeExpressAd tTNativeExpressAd, boolean z) {
        if (!z) {
            tTNativeExpressAd.setDislikeCallback(getActivity(), new f());
            return;
        }
        DislikeInfo dislikeInfo = tTNativeExpressAd.getDislikeInfo();
        if (dislikeInfo == null || dislikeInfo.getFilterWords() == null || dislikeInfo.getFilterWords().isEmpty()) {
            return;
        }
        q0.b bVar = new q0.b(getActivity(), dislikeInfo);
        bVar.c(new e());
        tTNativeExpressAd.setDislikeDialog(bVar);
    }

    public final void bh() {
        Runnable runnable;
        Handler handler = this.ak;
        if (handler != null && (runnable = this.f4al) != null) {
            handler.removeCallbacks(runnable);
        }
        this.ak = null;
        this.f4al = null;
    }

    public void bi() {
        ArrayList<x0.a> arrayAdvList = App.get().getArrayAdvList();
        for (int i2 = 0; i2 < arrayAdvList.size(); i2++) {
            x0.a aVar = arrayAdvList.get(i2);
            if (aVar.b().equals(SdkVersion.MINI_VERSION)) {
                q0.h.a().c(aVar.toString());
                ImageView imageView = new ImageView(getActivity());
                imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, App.get().dp2Px(140)));
                q0.g.g().e("https://advapi.icoreedu.com" + aVar.a(), imageView, App.get().dp2Px(10));
                imageView.setOnClickListener(new p(aVar));
                this.g.addView(imageView);
                return;
            }
        }
        V("103534061", u0.s.b(getActivity()), 150);
    }

    public final void bl() {
        s sVar = this.f5am;
        s sVar2 = s.NONE;
        this.f5am = sVar2;
        if (sVar == sVar2) {
            return;
        }
        if (sVar == s.BLE_ONLY) {
            q0.j.c().f("设备离线或者连接设备超时，请稍后重试");
            return;
        }
        s sVar3 = s.BLE_PREFER;
        if (sVar == sVar3) {
            this.f5am = sVar3;
            this.ab.aj(this.ai.g(), this.ai.b(), false);
        } else if (sVar == s.BLE_AFTER_G4_OFFLINE) {
            q0.j.c().f("设备离线或者连接设备超时，请稍后重试");
        } else {
            q0.j.c().f("设备离线或者连接设备超时，请稍后重试");
        }
    }

    public final void bm(x0.k kVar) {
        if (kVar == null) {
            return;
        }
        if (!App.get().isLogin()) {
            App.get().startMemberLogin();
            return;
        }
        if (!App.get().isGuest(getContext()) || kVar.b().equals("设备扫码")) {
            String strC = kVar.c();
            if ("scan".equals(strC)) {
                X();
                return;
            }
            if ("blue_search".equals(strC)) {
                startActivityForResult(new Intent((Context) getActivity(), (Class<?>) BlueSearchActivity.class), 6000);
                return;
            }
            if ("充值".equals(kVar.b())) {
                if (!App.get().isWechatAuth()) {
                    App.get().showAuthDialog(getActivity());
                    return;
                } else if (App.get().isNeedDeposit(getActivity())) {
                    return;
                }
            } else if ("卡片绑定".equals(kVar.b()) || "最近使用".equals(kVar.b()) || "附近设备".equals(kVar.b())) {
                if (!App.get().isWechatAuth()) {
                    App.get().showAuthDialog(getActivity());
                    return;
                }
                if (App.get().getUserinfoBean().d().intValue() < 0) {
                    u0.a.g(getContext(), "您有一笔欠款未缴纳，现在去支付" + (((double) Math.abs(App.get().getUserinfoBean().d().intValue())) / 1000.0d) + "元", new Runnable() { // from class: au.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            ab.w(this.b);
                        }
                    });
                    return;
                }
                if (App.get().getUserinfoBean().g().intValue() == 0) {
                    q0.j.c().f("账户已锁定，请与管理员联系");
                    return;
                } else if (App.get().isNeedDeposit(getActivity())) {
                    return;
                }
            }
            App.get().start(strC);
        }
    }

    public final void bn(String str) {
        if (bu(str)) {
            String strSubstring = str.substring(str.indexOf("name=") + 5);
            Log.d("MainHomeFragment", "Extracted device ID: " + strSubstring.trim());
            this.ah = strSubstring.trim();
            this.ab.ag(App.get().getUserinfoBean().k().toString(), strSubstring.trim());
            return;
        }
        if (!bs(str)) {
            q0.j.c().f("请扫描正确的二维码");
            return;
        }
        String strSubstring2 = str.substring(str.indexOf("isp=") + 4);
        this.ab.p(strSubstring2, App.get().getUserinfoBean().b() + "");
        q0.j.c().f("绑定项目：" + strSubstring2);
    }

    public final boolean bo() {
        if (getActivity() == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return ContextCompat.checkSelfPermission(getActivity(), "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(getActivity(), "android.permission.BLUETOOTH_CONNECT") == 0 && ContextCompat.checkSelfPermission(getActivity(), "android.permission.ACCESS_FINE_LOCATION") == 0;
        }
        return ContextCompat.checkSelfPermission(getActivity(), "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public final void bp() {
        this.f10ar = (int) Math.ceil((((double) this.f12at.size()) * 1.0d) / ((double) this.f11as));
        this.f13au = new ArrayList();
        for (int i2 = 0; i2 < this.f10ar; i2++) {
            GridView gridView = (GridView) View.inflate(getActivity(), ao.f.bd, null);
            gridView.setAdapter((ListAdapter) new bz.l(getActivity(), this.f12at, i2, this.f11as));
            gridView.setOnItemClickListener(new r(gridView));
            this.f13au.add(gridView);
        }
        this.f7ao.setAdapter(new bz.q(this.f13au));
        this.f9aq = new ImageView[this.f10ar];
        for (int i3 = 0; i3 < this.f10ar; i3++) {
            this.f9aq[i3] = new ImageView(getActivity());
            this.f9aq[i3].setLayoutParams(new LinearLayout.LayoutParams(50, 50));
            if (i3 == 0) {
                this.f9aq[i3].setImageResource(ao.g.z);
            } else {
                this.f9aq[i3].setImageResource(ao.g.aa);
            }
            this.f9aq[i3].setPadding(8, 8, 8, 8);
            this.f8ap.addView(this.f9aq[i3]);
        }
        this.f7ao.addOnPageChangeListener(new a());
    }

    public final void bq() {
        this.t.clear();
        this.t.add(new x0.k(ao.g.k, "设备扫码", "scan"));
        this.t.add(new x0.k(ao.g.j, "充值", "/member/recharge"));
        this.t.add(new x0.k(ao.d.n, "最近使用", "/recently/used"));
        this.t.add(new x0.k(ao.d.b, "附近设备", "/blue/search"));
        this.t.add(new x0.k(ao.g.i, "卡片绑定", "/user/bindcard"));
        this.t.add(new x0.k(ao.g.l, "客服", "/device/service"));
        int iCeil = (int) Math.ceil((((double) this.t.size()) * 1.0d) / ((double) 4));
        this.u.clear();
        for (int i2 = 0; i2 < iCeil; i2++) {
            LinearLayout linearLayout = new LinearLayout(getActivity());
            linearLayout.setOrientation(0);
            linearLayout.setWeightSum(4.0f);
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = (i2 * 4) + i3;
                LinearLayout linearLayout2 = new LinearLayout(getActivity());
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                layoutParams.weight = 1.0f;
                layoutParams.setMargins(0, 0, 20, 0);
                linearLayout2.setLayoutParams(layoutParams);
                if (i4 < this.t.size()) {
                    final x0.k kVar = (x0.k) this.t.get(i4);
                    ImageView imageView = new ImageView(getActivity());
                    imageView.setLayoutParams(new LinearLayout.LayoutParams(u0.s.a(requireContext(), 48.0f), u0.s.a(requireContext(), 48.0f)));
                    imageView.setImageResource(kVar.a());
                    linearLayout2.addView(imageView);
                    TextView textView = new TextView(getActivity());
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.topMargin = 32;
                    textView.setLayoutParams(layoutParams2);
                    textView.setText(kVar.b());
                    textView.setTextColor(getResources().getColor(ao.c.d));
                    textView.setTextSize(13.0f);
                    linearLayout2.addView(textView);
                    linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: a0.m
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.b.bm(kVar);
                        }
                    });
                }
                linearLayout.addView(linearLayout2);
            }
            this.u.add(linearLayout);
        }
        this.r.setAdapter(new bz.q(this.u));
        br(iCeil);
    }

    public final void br(int i2) {
        this.s.removeAllViews();
        if (i2 <= 1) {
            this.s.setVisibility(8);
            return;
        }
        this.s.setVisibility(0);
        this.v = new ImageView[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.v[i3] = new ImageView(getActivity());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(10, 10);
            layoutParams.setMargins(8, 0, 8, 0);
            this.v[i3].setLayoutParams(layoutParams);
            this.v[i3].setScaleType(ImageView.ScaleType.CENTER_CROP);
            if (i3 == 0) {
                this.v[i3].setImageResource(ao.g.z);
            } else {
                this.v[i3].setImageResource(ao.g.aa);
            }
            this.s.addView(this.v[i3]);
        }
        this.r.addOnPageChangeListener(new i(i2));
    }

    public final boolean bt() {
        ArrayList arrayList = this.af[0];
        return arrayList == null || arrayList.isEmpty();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void bv() {
        r0.e.e();
        this.ai.n(this.ah);
        switch (App.get().getSysParaBean().j().intValue()) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
                App.get().setConnectType(p0.a.BLUETOOTH);
                r0.e.e();
                String strL = this.ai.l();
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
                        App.get().start("/device/detailreshui/ble", "data_json", u0.g.f(this.ai));
                        break;
                    case 1:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 2:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 3:
                        App.get().start("/device/detail/reshui/direct/ble", "data_json", u0.g.f(this.ai));
                        break;
                    case 4:
                        App.get().start("/device/detailhairdryeryk/ble", "data_json", u0.g.f(this.ai));
                        break;
                    case 5:
                        App.get().start("/device/detailhairdryerdirect/ble", "data_json", u0.g.f(this.ai));
                        break;
                    case 6:
                        App.get().start("/device/detailxiyi/ble", "data_json", u0.g.f(this.ai));
                        break;
                    case 7:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 8:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 9:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 10:
                        App.get().start("/device/detailreshui/ble", "data_json", u0.g.f(this.ai));
                        break;
                    case 11:
                        App.get().start("/device/detail/reshui/direct/ble", "data_json", u0.g.f(this.ai));
                        break;
                    case 12:
                        App.get().start("/device/detail/OCTYK/Ble", "data_json", u0.g.f(this.ai));
                        break;
                    case 13:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 14:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 15:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 16:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 17:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 19:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case 20:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                        q0.j.c().f("当前设备功能未开放");
                        break;
                    default:
                        q0.j.c().f("未知的设备");
                        break;
                }
                break;
            case 1:
                q0.j.c().f("该项目只支持微信小程序使用");
                break;
            case 2:
                q0.j.c().f("该项目只支持支付宝小程序使用");
                break;
            default:
                q0.j.c().f("状态异常");
                break;
        }
    }

    public final void bx(String str, String str2) {
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = str;
        req.path = str2;
        req.miniprogramType = 0;
        App.mWXApi.sendReq(req);
    }

    public final void bz() {
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        if (this.af[0].isEmpty()) {
            layoutParams.height = 0;
            this.i.setLayoutParams(layoutParams);
            return;
        }
        RecyclerView recyclerView = this.k[0].getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        int width = this.i.getWidth();
        if (width <= 0) {
            width = getResources().getDisplayMetrics().widthPixels;
        }
        recyclerView.measure(View.MeasureSpec.makeMeasureSpec(width, WXVideoFileObject.FILE_SIZE_LIMIT), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = recyclerView.getMeasuredHeight();
        if (measuredHeight <= 0) {
            measuredHeight = -2;
        }
        layoutParams.height = measuredHeight;
        this.i.setLayoutParams(layoutParams);
    }

    @Override // n0.f
    public void c() {
        b0.d dVarB = b(b0.d.class);
        this.z = dVarB;
        dVarB.j(1);
        b0.c cVarB = b(b0.c.class);
        this.aa = cVarB;
        cVarB.c();
        this.ac = b(bt.a.class);
        bk();
        this.ab = b(b0.b.class);
        this.ad = b(b0.f.class);
        x0.ae userinfoBean = App.get().getUserinfoBean();
        if (userinfoBean != null && userinfoBean.k().intValue() != 0) {
            this.n.setVisibility(0);
        }
        bq();
    }

    @Override // n0.f
    public void d() {
        this.m.setOnClickListener(new k());
        this.n.setOnClickListener(new l());
        this.o.setOnClickListener(new m());
        this.w.setOnItemClickListener(new n());
        this.k[0].setOnRefreshListener(new o());
        this.ag[0].g(new bz.i.a() { // from class: a0.j
            @Override // bz.i.a
            public final void a(int i2, x0.i iVar) {
                App.get().start("/goods/detail", "data_json", u0.g.f(iVar));
            }
        });
        bi();
    }

    public final void d0() {
        if (getActivity() == null || this.ai == null) {
            this.f5am = s.NONE;
            return;
        }
        if (!bo()) {
            r0.e.e();
            W();
            return;
        }
        this.f6an = false;
        this.aj = BleManager.ay(getActivity());
        this.aj.br(new q(this.ai.b()));
        r0.e.o(getActivity(), "正在扫描设备...", true, new Runnable() { // from class: a0.l
            @Override // java.lang.Runnable
            public final void run() {
                ab.r(this.b);
            }
        });
        b0();
        this.aj.bt(null);
        if (this.aj.bd()) {
            return;
        }
        bh();
        r0.e.e();
        this.f5am = s.NONE;
        q0.j.c().f("请先开启蓝牙并授予定位权限");
    }

    @Override // n0.f
    public void e() {
        this.z.i().observe(this, new Observer() { // from class: a0.f
            public final void onChanged(Object obj) {
                ab.ad(this.a, (ArrayList) obj);
            }
        });
        this.aa.d().observe(this, new Observer() { // from class: a0.v
            public final void onChanged(Object obj) {
                ab.m(this.a, (ArrayList) obj);
            }
        });
        this.ac.e().observe(this, new Observer() { // from class: a0.w
            public final void onChanged(Object obj) {
                ab.q(this.a, (ArrayList) obj);
            }
        });
        this.ab.am().observe(this, new Observer() { // from class: a0.x
            public final void onChanged(Object obj) {
                ab.o(this.a, (x0.an) obj);
            }
        });
        this.ab.an().observe(this, new Observer() { // from class: a0.y
            public final void onChanged(Object obj) {
                ab.aa(this.a, (x0.ar) obj);
            }
        });
        this.ab.w().observe(this, new Observer() { // from class: a0.z
            public final void onChanged(Object obj) {
                ab.n(this.a, (x0.ae) obj);
            }
        });
        this.ad.ae().observe(this, new Observer() { // from class: a0.aa
            public final void onChanged(Object obj) {
                ab.v(this.a, (x0.aa) obj);
            }
        });
        this.ab.ak().observe(this, new Observer() { // from class: a0.g
            public final void onChanged(Object obj) {
                ab.j(this.a, (x0.d) obj);
            }
        });
        this.ab.a().observe(this, new Observer() { // from class: a0.h
            public final void onChanged(Object obj) {
                ab.y(this.a, (n0.e) obj);
            }
        });
        this.z.a().observe(this, new Observer() { // from class: a0.i
            public final void onChanged(Object obj) {
                ab.l((n0.e) obj);
            }
        });
        Class cls = Boolean.TYPE;
        LiveEventBus.get("login_wx", cls).observe(this, new Observer() { // from class: a0.q
            public final void onChanged(Object obj) {
                ab.ae(this.a, (Boolean) obj);
            }
        });
        LiveEventBus.get("scan_click", String.class).observe(this, new Observer() { // from class: a0.t
            public final void onChanged(Object obj) {
                this.a.X();
            }
        });
        LiveEventBus.get("get_userinfo_ok", cls).observe(this, new Observer() { // from class: a0.u
            public final void onChanged(Object obj) {
                ab.k(this.a, (Boolean) obj);
            }
        });
    }

    @Override // n0.f
    public View f() {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(ao.f.f88az, (ViewGroup) null);
        this.h = viewInflate.findViewById(ao.e.l0);
        this.i = viewInflate.findViewById(ao.e.f60m0);
        this.j = viewInflate.findViewById(ao.e.c);
        this.g = (FrameLayout) viewInflate.findViewById(ao.e.d);
        this.f7ao = viewInflate.findViewById(ao.e.w3);
        this.f8ap = (LinearLayout) viewInflate.findViewById(ao.e.f71x0);
        this.o = viewInflate.findViewById(ao.e.c1);
        this.r = (WrapContentHeightViewPager) viewInflate.findViewById(ao.e.bb);
        this.s = (LinearLayout) viewInflate.findViewById(ao.e.f35ba);
        this.m = viewInflate.findViewById(ao.e.f53bx);
        this.p = viewInflate.findViewById(ao.e.b2);
        this.n = viewInflate.findViewById(ao.e.X);
        this.q = (RelativeLayout) viewInflate.findViewById(ao.e.a);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("兑换商品");
        this.k = new PullRefreshView[arrayList2.size()];
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            arrayList.add(getLayoutInflater().inflate(ao.f.f92bi, (ViewGroup) null));
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            this.af[i3] = new ArrayList();
            this.ag[i3] = new bz.i(this.af[i3]);
            this.ag[i3].d(bj());
            this.k[i3] = (PullRefreshView) ((View) arrayList.get(i3)).findViewById(ao.e.j0);
            this.k[i3].setShowEmptyView(false);
            this.k[i3].getRecyclerView().setLayoutManager(new GridLayoutManager(getContext(), 2));
            this.k[i3].getRecyclerView().setNestedScrollingEnabled(false);
            bk(this.k[i3]);
            this.k[i3].setAdapter(this.ag[i3]);
        }
        App.get().setTabLayout(this.h, this.i, new m0.c(arrayList, arrayList2));
        this.j.addOnOffsetChangedListener(new j());
        this.w = (GridView) viewInflate.findViewById(ao.e.f65r0);
        bz.k kVar = new bz.k(getActivity(), this.y);
        this.x = kVar;
        this.w.setAdapter((ListAdapter) kVar);
        return viewInflate;
    }

    @Override // n0.f
    public void h() {
        x0.aa sysParaBean = App.get().getSysParaBean();
        x0.ae userinfoBean = App.get().getUserinfoBean();
        if (sysParaBean == null || userinfoBean == null || this.p == null || userinfoBean.k().intValue() == 0) {
            return;
        }
        this.p.setText(sysParaBean.g());
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        Log.d("MainHomeFragment", "onActivityResult called - requestCode: " + i2 + ", resultCode: " + i3);
        if (i2 == 6000 && i3 == 6000) {
            Log.d("MainHomeFragment", "REQUEST_CODE_SCAN_NEW_DEVICE received, calling startScan()");
            c0();
        }
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 != 103) {
            return;
        }
        if (bo()) {
            d0();
            return;
        }
        r0.e.e();
        this.f5am = s.NONE;
        q0.j.c().f("需要蓝牙权限才能连接设备");
    }

    public class q implements BleManager.StateCallback {
        public final /* synthetic */ String a;

        public q(String str) {
            this.a = str;
        }

        public static /* synthetic */ void b(q qVar, boolean z, String str) {
            if (z) {
                qVar.getClass();
            } else {
                if (ab.this.f6an || ab.this.f5am == s.NONE) {
                    return;
                }
                ab.this.f6an = true;
                r0.e.p("正在连接...");
                ab.this.aj.ao(str);
            }
        }

        public static /* synthetic */ void c(q qVar, ConnectionState connectionState) {
            qVar.getClass();
            if (connectionState == ConnectionState.READY) {
                ab.this.bh();
                r0.e.e();
                ab.this.f5am = s.NONE;
                ab.this.bv();
                return;
            }
            if (connectionState == ConnectionState.ERROR || connectionState == ConnectionState.DISCONNECTED) {
                ab.this.bh();
                r0.e.e();
                ab.this.bl();
            }
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void a(final ConnectionState connectionState) {
            if (ab.this.getActivity() == null) {
                return;
            }
            ab.this.getActivity().runOnUiThread(new Runnable() { // from class: a0.ac
                @Override // java.lang.Runnable
                public final void run() {
                    ab.q.c(this.b, connectionState);
                }
            });
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void d(List list) {
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void e(BleDevice bleDevice) {
        }

        public static /* synthetic */ void a(int i, int i2) {
            if (i == 0) {
                r0.e.p("正在连接...");
                return;
            }
            r0.e.p("正在重试（" + i + "/" + i2 + "）");
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void b(final int i, final int i2) {
            if (ab.this.getActivity() == null) {
                return;
            }
            ab.this.getActivity().runOnUiThread(new Runnable() { // from class: a0.ae
                @Override // java.lang.Runnable
                public final void run() {
                    ab.q.a(i, i2);
                }
            });
        }

        @Override // com.yhwl.myapplication.blueconnect.BleManager.StateCallback
        public void c(final boolean z) {
            if (ab.this.getActivity() == null) {
                return;
            }
            FragmentActivity activity = ab.this.getActivity();
            final String str = this.a;
            activity.runOnUiThread(new Runnable() { // from class: a0.ad
                @Override // java.lang.Runnable
                public final void run() {
                    ab.q.b(this.b, z, str);
                }
            });
        }
    }

    public static /* synthetic */ void ae(ab abVar, Boolean bool) {
        abVar.getClass();
        if (!bool.booleanValue()) {
            abVar.z.l(1);
            return;
        }
        abVar.z.l(1);
        x0.aa sysParaBean = App.get().getSysParaBean();
        x0.ae userinfoBean = App.get().getUserinfoBean();
        if (sysParaBean == null || userinfoBean == null || abVar.p == null || userinfoBean.k().intValue() == 0) {
            return;
        }
        abVar.p.setText(sysParaBean.g());
        abVar.n.setVisibility(0);
    }

    public void bk() {
        this.ac.h(this.ae);
    }
}
