package a0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.anythink.core.api.ATAdInfo;
import com.anythink.nativead.api.ATNativeAdView;
import com.google.android.material.tabs.TabLayout;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.yhwl.myapplication.main.activity.MainMainActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.view.PullRefreshView;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class e extends n0.f {
    public AppCompatTextView c;
    public AppCompatTextView d;
    public ATNativeAdView j;
    public TabLayout e = null;
    public ViewPager f = null;
    public PullRefreshView[] g = new PullRefreshView[1];
    public final ArrayList[] h = new ArrayList[1];
    public final bz.i[] i = new bz.i[1];
    public bt.a k = null;
    public int l = 1;
    public final r0.g m = new r0.g();
    public boolean n = true;

    public class a implements PullRefreshView.c {
        public a() {
        }

        @Override // com.yhwl.myapplication.zcom.view.PullRefreshView.c
        public void a() {
            e.this.n();
        }

        @Override // com.yhwl.myapplication.zcom.view.PullRefreshView.c
        public void onRefresh() {
            e.this.l = 1;
            e.this.n();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().isLogin()) {
                App.get().start("/myorder/list");
            } else {
                App.get().startMemberLogin();
            }
        }
    }

    public class c extends r0.g.k {
        public final /* synthetic */ MainMainActivity a;

        public c(MainMainActivity mainMainActivity) {
            this.a = mainMainActivity;
        }

        @Override // r0.g.k
        public void e(ATAdInfo aTAdInfo) {
            super.e(aTAdInfo);
            this.a.y(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void i(e eVar, Boolean bool) {
        AppCompatTextView appCompatTextView;
        eVar.getClass();
        x0.ae userinfoBean = App.get().getUserinfoBean();
        if (userinfoBean == null || (appCompatTextView = eVar.d) == null) {
            return;
        }
        appCompatTextView.setText(userinfoBean.f() + "");
    }

    public static /* synthetic */ void k(e eVar, Boolean bool) {
        eVar.getClass();
        if (bool.booleanValue()) {
            return;
        }
        eVar.d.setText("0");
    }

    private void s() {
        MainMainActivity mainMainActivityRequireActivity = requireActivity();
        if (mainMainActivityRequireActivity.x().booleanValue()) {
            return;
        }
        this.m.aw(requireActivity(), new c(mainMainActivityRequireActivity));
    }

    @Override // n0.f
    public void c() {
        this.k = b(bt.a.class);
        n();
    }

    @Override // n0.f
    public void d() {
        this.g[0].setOnRefreshListener(new a());
        this.i[0].g(new bz.i.a() { // from class: a0.a
            @Override // bz.i.a
            public final void a(int i, x0.i iVar) {
                App.get().start("/goods/detail", "data_json", u0.g.f(iVar));
            }
        });
        this.c.setOnClickListener(new b());
    }

    @Override // n0.f
    public void e() {
        this.k.e().observe(this, new Observer() { // from class: a0.b
            public final void onChanged(Object obj) {
                e.m(this.a, (ArrayList) obj);
            }
        });
        Class cls = Boolean.TYPE;
        LiveEventBus.get("get_userinfo_ok", cls).observe(this, new Observer() { // from class: a0.c
            public final void onChanged(Object obj) {
                e.i(this.a, (Boolean) obj);
            }
        });
        LiveEventBus.get("login_wx", cls).observe(this, new Observer() { // from class: a0.d
            public final void onChanged(Object obj) {
                e.k(this.a, (Boolean) obj);
            }
        });
    }

    @Override // n0.f
    public View f() {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(ao.f.f87ay, (ViewGroup) null);
        this.e = viewInflate.findViewById(ao.e.f27au);
        this.f = viewInflate.findViewById(ao.e.f29aw);
        this.c = viewInflate.findViewById(ao.e.o2);
        this.d = viewInflate.findViewById(ao.e.C2);
        this.j = viewInflate.findViewById(ao.e.f67t0);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("兑换商品");
        for (int i = 0; i < arrayList2.size(); i++) {
            arrayList.add(getLayoutInflater().inflate(ao.f.f92bi, (ViewGroup) null));
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            this.h[i2] = new ArrayList();
            this.i[i2] = new bz.i(this.h[i2]);
            this.i[i2].d(o());
            this.g[i2] = (PullRefreshView) ((View) arrayList.get(i2)).findViewById(ao.e.j0);
            this.g[i2].setShowEmptyView(false);
            this.g[i2].getRecyclerView().setLayoutManager(new GridLayoutManager(getContext(), 2));
            this.g[i2].getRecyclerView().setNestedScrollingEnabled(false);
            p(this.g[i2]);
            this.g[i2].setAdapter(this.i[i2]);
        }
        App.get().setTabLayout(this.e, this.f, new m0.c(arrayList, arrayList2));
        return viewInflate;
    }

    @Override // n0.f
    public void h() {
        x0.ae userinfoBean;
        AppCompatTextView appCompatTextView;
        if (this.n) {
            s();
            this.n = false;
        }
        if (!App.get().isLogin() || (userinfoBean = App.get().getUserinfoBean()) == null || (appCompatTextView = this.d) == null) {
            return;
        }
        appCompatTextView.setText(userinfoBean.f() + "");
    }

    public void n() {
        this.k.h(this.l);
    }

    public final int o() {
        float f = getResources().getDisplayMetrics().density;
        int i = ((int) (getResources().getDisplayMetrics().widthPixels - (52.0f * f))) / 2;
        return i > 0 ? i : (int) (f * 120.0f);
    }

    public void onDestroyView() {
        this.m.af();
        this.m.ae();
        super.onDestroyView();
    }

    public final void p(PullRefreshView pullRefreshView) {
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

    public final void q() {
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        if (this.h[0].isEmpty()) {
            layoutParams.height = 0;
            this.f.setLayoutParams(layoutParams);
            return;
        }
        RecyclerView recyclerView = this.g[0].getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        int width = this.f.getWidth();
        if (width <= 0) {
            width = getResources().getDisplayMetrics().widthPixels;
        }
        recyclerView.measure(View.MeasureSpec.makeMeasureSpec(width, WXVideoFileObject.FILE_SIZE_LIMIT), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = recyclerView.getMeasuredHeight();
        if (measuredHeight <= 0) {
            measuredHeight = -2;
        }
        layoutParams.height = measuredHeight;
        this.f.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void m(final e eVar, ArrayList arrayList) {
        if (eVar.l == 1) {
            eVar.h[0].clear();
        }
        eVar.h[0].addAll(arrayList);
        eVar.i[0].notifyDataSetChanged();
        eVar.l++;
        eVar.g[0].h();
        eVar.f.post(new Runnable() { // from class: au.b
            @Override // java.lang.Runnable
            public final void run() {
                this.b.q();
            }
        });
    }
}
