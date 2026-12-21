package com.yhwl.myapplication.main.activity;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.e;
import b0.b;
import b0.f;
import bz.ag;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.main.activity.RecentlyUsedActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Predicate;
import q0.h;
import q0.i;
import u0.a;
import u0.g;
import x0.aa;
import x0.ae;
import x0.an;
import x0.v;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/recently/used")
public class RecentlyUsedActivity extends BaseActivity {
    public Toolbar ab;
    public RecyclerView ac;
    public LinearLayout ae;
    public Button af;
    public Button ag;
    public ag ah;
    public ArrayList ai;
    public b aj;
    public f ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public an f305al;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ab(RecentlyUsedActivity recentlyUsedActivity, View view) {
        recentlyUsedActivity.getClass();
        h.a().c("RecentlyUsedActivity::btnScanNew clicked, setting result: 6000");
        recentlyUsedActivity.setResult(6000);
        recentlyUsedActivity.finish();
    }

    public static void ah(final an anVar) {
        try {
            ArrayList arrayListAv = av();
            v vVar = new v(anVar.d(), anVar.b(), anVar.e(), anVar.f(), anVar.g());
            arrayListAv.removeIf(new Predicate() { // from class: bu.ao
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((x0.v) obj).a().equals(anVar.b());
                }
            });
            arrayListAv.add(0, vVar);
            if (arrayListAv.size() > 20) {
                arrayListAv = new ArrayList(arrayListAv.subList(0, 20));
            }
            ax(arrayListAv);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList av() {
        try {
            String strB = i.a().b("recently_used_devices");
            if (strB != null && !strB.isEmpty()) {
                return g.c(strB, v.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    public static void ax(ArrayList arrayList) {
        try {
            i.a().d("recently_used_devices", g.f(arrayList));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void p(RecentlyUsedActivity recentlyUsedActivity, View view) {
        recentlyUsedActivity.ai();
        recentlyUsedActivity.ai.clear();
        recentlyUsedActivity.ah.notifyDataSetChanged();
        recentlyUsedActivity.ay();
    }

    public static /* synthetic */ void q(RecentlyUsedActivity recentlyUsedActivity, int i, v vVar) {
        recentlyUsedActivity.getClass();
        h.a().c("点击设备: " + vVar.a() + ", ispId: " + vVar.d());
        recentlyUsedActivity.aj.ag(vVar.d(), vVar.a());
    }

    public static /* synthetic */ void w(RecentlyUsedActivity recentlyUsedActivity, ae aeVar) {
        recentlyUsedActivity.getClass();
        h.a().c("项目切换成功: " + aeVar.k());
        App.get().setUserinfoBean(aeVar);
        i.a().d("ispId", aeVar.k() + "");
        recentlyUsedActivity.ak.ad();
    }

    public static /* synthetic */ void x(RecentlyUsedActivity recentlyUsedActivity, an anVar) {
        recentlyUsedActivity.getClass();
        h.a().c("获取设备详情成功: " + anVar.e());
        recentlyUsedActivity.f305al = anVar;
        ae userinfoBean = App.get().getUserinfoBean();
        if (userinfoBean == null) {
            h.a().c("用户信息为空");
            return;
        }
        String strValueOf = String.valueOf(userinfoBean.k());
        String strG = anVar.g();
        h.a().c("当前用户ispId: " + strValueOf + ", 设备ispId: " + strG);
        if (strValueOf.equals(strG)) {
            h.a().c("同一项目，直接跳转");
            recentlyUsedActivity.aw(anVar);
            return;
        }
        h.a().c("检测到不同项目，正在自动切换...");
        recentlyUsedActivity.aj.p(strG, userinfoBean.b() + "");
    }

    public static /* synthetic */ void y(RecentlyUsedActivity recentlyUsedActivity, aa aaVar) {
        recentlyUsedActivity.getClass();
        h.a().c("获取系统参数成功，准备跳转");
        App.get().setSysParaBean(aaVar);
        an anVar = recentlyUsedActivity.f305al;
        if (anVar != null) {
            recentlyUsedActivity.aw(anVar);
        }
    }

    public final void ai() {
        i.a().d("recently_used_devices", "");
    }

    public final String aj(String str) {
        str.getClass();
        switch (str) {
            case "1":
                return "/device/detailreshui";
            case "4":
                return "/device/detail/reshui/direct";
            case "5":
                return "/device/detailhairdryeryk";
            case "6":
                return "/device/detailhairdryerdirect";
            case "7":
                return "/device/detailxiyi";
            case "11":
                return "/device/detailreshui";
            case "12":
                return "/device/detail/reshui/direct";
            case "13":
                return "/device/detail/OCTYK";
            default:
                return null;
        }
    }

    public final ArrayList au() {
        try {
            String strB = i.a().b("recently_used_devices");
            if (strB != null && !strB.isEmpty()) {
                ArrayList arrayListC = g.c(strB, v.class);
                Collections.sort(arrayListC, new Comparator() { // from class: bu.am
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return Long.compare(((x0.v) obj2).e(), ((x0.v) obj).e());
                    }
                });
                return arrayListC;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void aw(an anVar) {
        String strAj = aj(anVar.l());
        if (strAj != null) {
            App.get().start(strAj, "data_json", g.f(anVar));
            finish();
        }
    }

    public final void ay() {
        if (this.ai.isEmpty()) {
            this.ac.setVisibility(8);
            this.ae.setVisibility(0);
        } else {
            this.ac.setVisibility(0);
            this.ae.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.aj = j(b.class);
        this.ak = j(f.class);
        ArrayList arrayListAu = au();
        this.ai = arrayListAu;
        this.ah = new ag(arrayListAu);
        this.ac.setLayoutManager(new LinearLayoutManager(this));
        this.ac.setAdapter(this.ah);
        ay();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.s);
        this.ab = findViewById(e.f55d1);
        this.ac = findViewById(e.H0);
        this.ae = (LinearLayout) findViewById(e.G);
        this.af = (Button) findViewById(e.z);
        this.ag = (Button) findViewById(e.p);
        setSupportActionBar(this.ab);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("最近使用的设备");
        }
        this.ab.setNavigationOnClickListener(new View.OnClickListener() { // from class: bu.an
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.finish();
            }
        });
        a.d(this, "最近使用功能当前仅支持4G操作，若你通过附近设备或连接蓝牙设备下发过订单，请通过扫码或附近设备继续操作");
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.af.setOnClickListener(new View.OnClickListener() { // from class: bu.aj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentlyUsedActivity.ab(this.b, view);
            }
        });
        this.ag.setOnClickListener(new View.OnClickListener() { // from class: bu.ak
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentlyUsedActivity.p(this.b, view);
            }
        });
        this.ah.f(new ag.a() { // from class: bu.al
            @Override // bz.ag.a
            public final void a(int i, x0.v vVar) {
                RecentlyUsedActivity.q(this.a, i, vVar);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.aj.am().observe(this, new Observer() { // from class: bu.af
            public final void onChanged(Object obj) {
                RecentlyUsedActivity.x(this.a, (x0.an) obj);
            }
        });
        this.aj.w().observe(this, new Observer() { // from class: bu.ag
            public final void onChanged(Object obj) {
                RecentlyUsedActivity.w(this.a, (x0.ae) obj);
            }
        });
        this.ak.ae().observe(this, new Observer() { // from class: bu.ah
            public final void onChanged(Object obj) {
                RecentlyUsedActivity.y(this.a, (aa) obj);
            }
        });
        this.aj.a().observe(this, new Observer() { // from class: bu.ai
            public final void onChanged(Object obj) {
                q0.h.a().c("操作失败: " + ((n0.e) obj).b());
            }
        });
    }
}
