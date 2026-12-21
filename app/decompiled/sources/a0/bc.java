package a0;

import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.banner.api.ATBannerView;
import com.anythink.core.api.ATAdInfo;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.main.activity.MainMainActivity;
import com.yhwl.myapplication.zcom.App;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class bc extends n0.f {
    public RecyclerView c;
    public RecyclerView d;
    public RecyclerView e;
    public RecyclerView f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public bz.e k;
    public bz.ad l;
    public bz.an m;
    public bz.an n;
    public b0.d o;
    public AppCompatTextView p;
    public AppCompatTextView q;
    public RelativeLayout r;
    public ATBannerView s;
    public boolean t;
    public final r0.g u;

    public class a extends r0.g.k {
        public final /* synthetic */ MainMainActivity a;

        public a(MainMainActivity mainMainActivity) {
            this.a = mainMainActivity;
        }

        @Override // r0.g.k
        public void e(ATAdInfo aTAdInfo) {
            super.e(aTAdInfo);
            this.a.y(Boolean.TRUE);
        }
    }

    public bc() {
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.h = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.i = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        this.j = arrayList4;
        this.k = new bz.e(arrayList);
        this.l = new bz.ad(arrayList2);
        this.m = new bz.an(arrayList3);
        this.n = new bz.an(arrayList4);
        this.t = true;
        this.u = new r0.g();
    }

    public static /* synthetic */ void i(bc bcVar, Boolean bool) {
        bcVar.getClass();
        if (bool.booleanValue()) {
            bcVar.i.clear();
            bcVar.j.clear();
            bcVar.o.l(0);
        }
    }

    public static /* synthetic */ void j(n0.e eVar) {
        if (eVar.a() == 1) {
            q0.j.c().f("没有更多数据");
        } else if (eVar.a() == 2) {
            q0.j.c().f(eVar.b());
        }
    }

    public static /* synthetic */ void k(int i, x0.ab abVar) {
        x0.ac acVar = new x0.ac();
        acVar.f(abVar.w());
        acVar.g(abVar.d());
        acVar.h(abVar.l());
        App.get().start("/task/mydetail", "data_json", u0.g.f(acVar));
    }

    public static /* synthetic */ void l(bc bcVar, Boolean bool) {
        bcVar.getClass();
        x0.ae userinfoBean = App.get().getUserinfoBean();
        if (userinfoBean == null || bcVar.p == null) {
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(userinfoBean.a().toString());
        BigDecimal bigDecimal2 = new BigDecimal("100");
        RoundingMode roundingMode = RoundingMode.DOWN;
        SpannableString spannableString = new SpannableString(bigDecimal.divide(bigDecimal2, 2, roundingMode).toString());
        spannableString.setSpan(new RelativeSizeSpan(0.5f), new BigDecimal(userinfoBean.a().toString()).divide(new BigDecimal("100"), 2, roundingMode).toString().length(), new BigDecimal(userinfoBean.a().toString()).divide(new BigDecimal("100"), 2, roundingMode).toString().length(), 18);
        bcVar.p.setText(spannableString);
        SpannableString spannableString2 = new SpannableString(userinfoBean.f() + "");
        spannableString2.setSpan(new RelativeSizeSpan(0.5f), (userinfoBean.f() + "").length(), (userinfoBean.f() + "").length(), 18);
        bcVar.q.setText(spannableString2);
    }

    public static /* synthetic */ void m(int i, x0.ab abVar) {
        x0.ac acVar = new x0.ac();
        acVar.f(abVar.w());
        acVar.g(abVar.d());
        acVar.h(abVar.l());
        App.get().start("/task/mydetail", "data_json", u0.g.f(acVar));
    }

    public static /* synthetic */ void n(int i, x0.ab abVar) {
        x0.ac acVar = new x0.ac();
        acVar.f(abVar.w());
        acVar.g(abVar.d());
        acVar.h(abVar.l());
        App.get().start("/task/mydetail", "data_json", u0.g.f(acVar));
    }

    public static /* synthetic */ void o(bc bcVar, ArrayList arrayList) {
        bcVar.g.clear();
        bcVar.h.clear();
        bcVar.i.clear();
        bcVar.j.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            x0.ab abVar = (x0.ab) arrayList.get(i);
            if (abVar.t().equals(SdkVersion.MINI_VERSION)) {
                if (abVar.aa()) {
                    bcVar.h.add(abVar);
                } else {
                    bcVar.g.add(abVar);
                }
            } else if (abVar.t().equals("2")) {
                bcVar.i.add(abVar);
            } else if (abVar.t().equals("3")) {
                bcVar.j.add(abVar);
            }
        }
        if (bcVar.j.size() == 0) {
            bcVar.r.setVisibility(8);
        } else {
            bcVar.r.setVisibility(0);
        }
        bcVar.k.notifyDataSetChanged();
        bcVar.l.notifyDataSetChanged();
        bcVar.m.notifyDataSetChanged();
        bcVar.n.notifyDataSetChanged();
    }

    public static /* synthetic */ void p(int i, x0.ab abVar) {
        x0.ac acVar = new x0.ac();
        acVar.f(abVar.w());
        acVar.g(abVar.d());
        acVar.h(abVar.l());
        App.get().start("/task/mydetail", "data_json", u0.g.f(acVar));
    }

    private void y() {
        this.u.aq(this.s, null);
        MainMainActivity mainMainActivityRequireActivity = requireActivity();
        if (mainMainActivityRequireActivity.x().booleanValue()) {
            return;
        }
        this.u.aw(requireActivity(), new a(mainMainActivityRequireActivity));
    }

    @Override // n0.f
    public void c() {
        App.get().setRecyclerView(this.c, this.k);
        App.get().setRecyclerView(this.d, this.l);
        App.get().setRecyclerView(this.e, this.m);
        App.get().setRecyclerView(this.f, this.n);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        this.c.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getActivity());
        linearLayoutManager2.setOrientation(1);
        this.d.setLayoutManager(linearLayoutManager2);
        LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(getActivity());
        linearLayoutManager3.setOrientation(1);
        this.e.setLayoutManager(linearLayoutManager3);
        LinearLayoutManager linearLayoutManager4 = new LinearLayoutManager(getActivity());
        linearLayoutManager4.setOrientation(1);
        this.f.setLayoutManager(linearLayoutManager4);
        SpannableString spannableString = new SpannableString("0");
        spannableString.setSpan(new RelativeSizeSpan(0.5f), 1, 1, 18);
        this.p.setText(spannableString);
        SpannableString spannableString2 = new SpannableString("0");
        spannableString2.setSpan(new RelativeSizeSpan(0.5f), 1, 1, 18);
        this.q.setText(spannableString2);
        b0.d dVarB = b(b0.d.class);
        this.o = dVarB;
        dVarB.l(0);
    }

    @Override // n0.f
    public void d() {
        this.k.e(new bz.e.a() { // from class: a0.ay
            @Override // bz.e.a
            public final void a(int i, x0.ab abVar) {
                bc.m(i, abVar);
            }
        });
        this.l.g(new bz.ad.a() { // from class: a0.az
            @Override // bz.ad.a
            public final void a(int i, x0.ab abVar) {
                bc.n(i, abVar);
            }
        });
        this.m.g(new bz.an.a() { // from class: a0.ba
            @Override // bz.an.a
            public final void a(int i, x0.ab abVar) {
                bc.p(i, abVar);
            }
        });
        this.n.g(new bz.an.a() { // from class: a0.bb
            @Override // bz.an.a
            public final void a(int i, x0.ab abVar) {
                bc.k(i, abVar);
            }
        });
    }

    @Override // n0.f
    public void e() {
        this.o.f().observe(this, new Observer() { // from class: a0.au
            public final void onChanged(Object obj) {
                bc.o(this.a, (ArrayList) obj);
            }
        });
        this.o.a().observe(this, new Observer() { // from class: a0.av
            public final void onChanged(Object obj) {
                bc.j((n0.e) obj);
            }
        });
        Class cls = Boolean.TYPE;
        LiveEventBus.get("login_wx", cls).observe(this, new Observer() { // from class: a0.aw
            public final void onChanged(Object obj) {
                bc.i(this.a, (Boolean) obj);
            }
        });
        LiveEventBus.get("get_userinfo_ok", cls).observe(this, new Observer() { // from class: a0.ax
            public final void onChanged(Object obj) {
                bc.l(this.a, (Boolean) obj);
            }
        });
    }

    @Override // n0.f
    public View f() {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(ao.f.bb, (ViewGroup) null);
        this.s = viewInflate.findViewById(ao.e.d);
        this.c = viewInflate.findViewById(ao.e.B0);
        this.d = viewInflate.findViewById(ao.e.E0);
        this.e = viewInflate.findViewById(ao.e.G0);
        this.f = viewInflate.findViewById(ao.e.C0);
        this.p = viewInflate.findViewById(ao.e.A1);
        this.q = viewInflate.findViewById(ao.e.T2);
        this.p = viewInflate.findViewById(ao.e.A1);
        this.q = viewInflate.findViewById(ao.e.T2);
        this.r = (RelativeLayout) viewInflate.findViewById(ao.e.I0);
        return viewInflate;
    }

    @Override // n0.f
    public void h() {
        x0.ae userinfoBean;
        if (this.t) {
            y();
            this.t = false;
        }
        if (!App.get().isLogin() || (userinfoBean = App.get().getUserinfoBean()) == null || this.p == null) {
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(userinfoBean.a().toString());
        BigDecimal bigDecimal2 = new BigDecimal("100");
        RoundingMode roundingMode = RoundingMode.DOWN;
        SpannableString spannableString = new SpannableString(bigDecimal.divide(bigDecimal2, 2, roundingMode).toString());
        spannableString.setSpan(new RelativeSizeSpan(0.5f), new BigDecimal(userinfoBean.a().toString()).divide(new BigDecimal("100"), 2, roundingMode).toString().length(), new BigDecimal(userinfoBean.a().toString()).divide(new BigDecimal("100"), 2, roundingMode).toString().length(), 18);
        this.p.setText(spannableString);
        SpannableString spannableString2 = new SpannableString(userinfoBean.f() + "");
        spannableString2.setSpan(new RelativeSizeSpan(0.5f), (userinfoBean.f() + "").length(), (userinfoBean.f() + "").length(), 18);
        this.q.setText(spannableString2);
    }

    public void onDestroyView() {
        this.u.ac();
        this.u.af();
        super.onDestroyView();
    }
}
