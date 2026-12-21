package com.yhwl.myapplication.zcom.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.github.ybq.android.spinkit.SpinKitView;
import com.github.ybq.android.spinkit.style.ChasingDots;
import com.github.ybq.android.spinkit.style.Circle;
import com.github.ybq.android.spinkit.style.CubeGrid;
import com.github.ybq.android.spinkit.style.DoubleBounce;
import com.github.ybq.android.spinkit.style.FadingCircle;
import com.github.ybq.android.spinkit.style.FoldingCube;
import com.github.ybq.android.spinkit.style.Pulse;
import com.github.ybq.android.spinkit.style.RotatingCircle;
import com.github.ybq.android.spinkit.style.RotatingPlane;
import com.github.ybq.android.spinkit.style.ThreeBounce;
import com.github.ybq.android.spinkit.style.WanderingCubes;
import com.github.ybq.android.spinkit.style.Wave;
import com.yhwl.myapplication.zcom.view.PullRefreshView;
import v0.g;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class PullRefreshView extends RelativeLayout {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public Context i;
    public c j;
    public SwipeRefreshLayout k;
    public RecyclerView l;
    public SpinKitView m;
    public SpinKitView n;
    public AppCompatTextView o;
    public RelativeLayout p;
    public AppCompatImageView q;
    public AppCompatTextView r;
    public RelativeLayout s;
    public AppCompatImageView t;
    public AppCompatTextView u;
    public RelativeLayout v;
    public boolean w;

    public class a implements SwipeRefreshLayout.OnRefreshListener {
        public a() {
        }

        public static /* synthetic */ void a(a aVar) {
            if (PullRefreshView.this.j != null) {
                PullRefreshView.this.j.onRefresh();
            }
            PullRefreshView.this.k.setRefreshing(false);
        }

        public void onRefresh() {
            new Handler().postDelayed(new Runnable() { // from class: v0.e
                @Override // java.lang.Runnable
                public final void run() {
                    PullRefreshView.a.a(this.b);
                }
            }, 2000L);
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        public static /* synthetic */ void a(b bVar) {
            if (PullRefreshView.this.j != null) {
                PullRefreshView.this.j.a();
            }
            PullRefreshView.this.m.setVisibility(8);
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (!PullRefreshView.this.h || i2 <= 0 || recyclerView.canScrollVertically(1)) {
                return;
            }
            PullRefreshView.this.m.setVisibility(0);
            new Handler().postDelayed(new Runnable() { // from class: v0.f
                @Override // java.lang.Runnable
                public final void run() {
                    PullRefreshView.b.a(this.b);
                }
            }, 2000L);
        }
    }

    public interface c {
        void a();

        void onRefresh();
    }

    public PullRefreshView(Context context) {
        super(context);
        this.b = 0;
        this.c = 1;
        this.d = 2;
        this.e = 3;
        this.f = false;
        this.g = true;
        this.h = true;
        this.i = getContext();
        this.j = null;
        this.k = new SwipeRefreshLayout(this.i);
        this.l = new RecyclerView(this.i);
        this.m = new SpinKitView(this.i);
        this.n = new SpinKitView(this.i);
        this.o = new AppCompatTextView(this.i);
        this.p = new RelativeLayout(this.i);
        this.q = new AppCompatImageView(this.i);
        this.r = new AppCompatTextView(this.i);
        this.s = new RelativeLayout(this.i);
        this.w = true;
        this.t = new AppCompatImageView(this.i);
        this.u = new AppCompatTextView(this.i);
        this.v = new RelativeLayout(this.i);
        f();
    }

    public final int e(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public final void f() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        int[] iArrB = g.a().b();
        if (iArrB == null || iArrB.length <= 0) {
            this.k.setColorSchemeColors(new int[]{Color.parseColor("#FF4081"), Color.parseColor("#3F51B5"), Color.parseColor("#4CAF50"), Color.parseColor("#FF9800")});
        } else {
            this.k.setColorSchemeColors(iArrB);
        }
        this.k.setLayoutParams(layoutParams);
        addView(this.k);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        this.l.setLayoutManager(new LinearLayoutManager(this.i));
        this.l.setItemAnimator(new DefaultItemAnimator());
        this.l.setLayoutParams(layoutParams2);
        this.k.addView(this.l);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(e(48), e(48));
        layoutParams3.setMargins(0, e(120), 0, 0);
        layoutParams3.addRule(14);
        j();
        this.n.setColor(g.a().i());
        this.n.setLayoutParams(layoutParams3);
        this.n.setId(View.generateViewId());
        this.p.addView(this.n);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.setMargins(e(48), e(16), e(48), 0);
        layoutParams4.addRule(3, this.n.getId());
        layoutParams4.addRule(14);
        this.o.setTextSize(g.a().l());
        this.o.setText(g.a().k());
        this.o.setTextColor(g.a().i());
        this.o.setLayoutParams(layoutParams4);
        this.p.addView(this.o);
        this.p.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.p);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(e(64), -2);
        layoutParams5.setMargins(0, e(120), 0, 0);
        layoutParams5.addRule(14);
        this.q.setImageResource(g.a().d());
        AppCompatImageView appCompatImageView = this.q;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        appCompatImageView.setScaleType(scaleType);
        this.q.setLayoutParams(layoutParams5);
        this.q.setId(View.generateViewId());
        this.s.addView(this.q);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.setMargins(e(48), e(16), e(48), 0);
        layoutParams6.addRule(3, this.q.getId());
        layoutParams6.addRule(14);
        this.r.setTextSize(g.a().l());
        this.r.setText(g.a().e());
        this.r.setTextColor(g.a().c());
        this.r.setLayoutParams(layoutParams6);
        this.s.addView(this.r);
        this.s.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.s);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(e(64), -2);
        layoutParams7.setMargins(0, e(120), 0, 0);
        layoutParams7.addRule(14);
        this.t.setImageResource(g.a().g());
        this.t.setScaleType(scaleType);
        this.t.setLayoutParams(layoutParams7);
        this.t.setId(View.generateViewId());
        this.v.addView(this.t);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.setMargins(e(48), e(16), e(48), 0);
        layoutParams8.addRule(3, this.t.getId());
        layoutParams8.addRule(14);
        this.u.setTextSize(g.a().l());
        this.u.setText(g.a().h());
        this.u.setTextColor(g.a().f());
        this.u.setLayoutParams(layoutParams8);
        this.v.addView(this.u);
        this.v.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.v);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(e(40), e(40));
        layoutParams9.setMargins(0, 0, 0, e(16));
        layoutParams9.addRule(12);
        layoutParams9.addRule(14);
        this.m.setColor(g.a().i());
        this.m.setIndeterminateDrawable(new DoubleBounce());
        this.m.setLayoutParams(layoutParams9);
        this.m.setVisibility(8);
        addView(this.m);
        this.k.setOnRefreshListener(new a());
        this.l.addOnScrollListener(new b());
    }

    public boolean g() {
        return this.f;
    }

    public RecyclerView getRecyclerView() {
        return this.l;
    }

    public void h() {
        this.f = false;
        if (this.l.getAdapter() == null) {
            k(3);
            return;
        }
        this.l.getAdapter().notifyDataSetChanged();
        if (this.l.getAdapter().getItemCount() != 0) {
            k(3);
        } else {
            k(this.w ? 1 : 3);
        }
    }

    public void i() {
        this.f = false;
        if (this.l.getAdapter() == null) {
            k(0);
            return;
        }
        this.l.getAdapter().notifyDataSetChanged();
        if (this.l.getAdapter().getItemCount() == 0) {
            k(0);
        }
    }

    public final void j() {
        switch (g.a().j()) {
            case 1:
                this.n.setIndeterminateDrawable(new RotatingPlane());
                break;
            case 2:
                this.n.setIndeterminateDrawable(new DoubleBounce());
                break;
            case 3:
                this.n.setIndeterminateDrawable(new Wave());
                break;
            case 4:
                this.n.setIndeterminateDrawable(new WanderingCubes());
                break;
            case 5:
                this.n.setIndeterminateDrawable(new Pulse());
                break;
            case 6:
                this.n.setIndeterminateDrawable(new ChasingDots());
                break;
            case 7:
                this.n.setIndeterminateDrawable(new ThreeBounce());
                break;
            case 8:
                this.n.setIndeterminateDrawable(new Circle());
                break;
            case 9:
                this.n.setIndeterminateDrawable(new CubeGrid());
                break;
            case 10:
                this.n.setIndeterminateDrawable(new FadingCircle());
                break;
            case 11:
                this.n.setIndeterminateDrawable(new FoldingCube());
                break;
            case 12:
                this.n.setIndeterminateDrawable(new RotatingCircle());
                break;
            default:
                this.n.setIndeterminateDrawable(new CubeGrid());
                break;
        }
    }

    public final void k(int i) {
        this.k.setVisibility(i == 3 ? 0 : 8);
        this.p.setVisibility(i == 0 ? 0 : 8);
        this.s.setVisibility(i == 1 ? 0 : 8);
        this.v.setVisibility(i == 2 ? 0 : 8);
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        this.l.setAdapter(adapter);
    }

    public void setCanLoadMore(boolean z) {
        this.h = z;
    }

    public void setCanRefresh(boolean z) {
        this.k.setEnabled(z);
        this.g = z;
    }

    public void setError(String str) {
        this.f = true;
        if (this.l.getAdapter() == null) {
            this.u.setText(str);
            k(2);
            return;
        }
        this.l.getAdapter().notifyDataSetChanged();
        if (this.l.getAdapter().getItemCount() == 0) {
            this.u.setText(str);
            k(2);
        }
    }

    public void setGridLayoutManager(int i) {
        this.l.setLayoutManager(new GridLayoutManager(this.i, i));
    }

    public void setItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
        this.l.addItemDecoration(itemDecoration);
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.l.setLayoutManager(layoutManager);
    }

    public void setOnRefreshListener(c cVar) {
        this.j = cVar;
    }

    public void setShowEmptyView(boolean z) {
        this.w = z;
    }

    public PullRefreshView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.c = 1;
        this.d = 2;
        this.e = 3;
        this.f = false;
        this.g = true;
        this.h = true;
        this.i = getContext();
        this.j = null;
        this.k = new SwipeRefreshLayout(this.i);
        this.l = new RecyclerView(this.i);
        this.m = new SpinKitView(this.i);
        this.n = new SpinKitView(this.i);
        this.o = new AppCompatTextView(this.i);
        this.p = new RelativeLayout(this.i);
        this.q = new AppCompatImageView(this.i);
        this.r = new AppCompatTextView(this.i);
        this.s = new RelativeLayout(this.i);
        this.w = true;
        this.t = new AppCompatImageView(this.i);
        this.u = new AppCompatTextView(this.i);
        this.v = new RelativeLayout(this.i);
        f();
    }

    public PullRefreshView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 0;
        this.c = 1;
        this.d = 2;
        this.e = 3;
        this.f = false;
        this.g = true;
        this.h = true;
        this.i = getContext();
        this.j = null;
        this.k = new SwipeRefreshLayout(this.i);
        this.l = new RecyclerView(this.i);
        this.m = new SpinKitView(this.i);
        this.n = new SpinKitView(this.i);
        this.o = new AppCompatTextView(this.i);
        this.p = new RelativeLayout(this.i);
        this.q = new AppCompatImageView(this.i);
        this.r = new AppCompatTextView(this.i);
        this.s = new RelativeLayout(this.i);
        this.w = true;
        this.t = new AppCompatImageView(this.i);
        this.u = new AppCompatTextView(this.i);
        this.v = new RelativeLayout(this.i);
        f();
    }
}
