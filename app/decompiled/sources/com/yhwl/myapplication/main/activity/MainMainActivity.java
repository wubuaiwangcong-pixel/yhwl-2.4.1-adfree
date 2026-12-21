package com.yhwl.myapplication.main.activity;

import a0.ab;
import a0.as;
import a0.bc;
import a0.e;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import ao.d;
import ax.c;
import bu.ay;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.blueconnect.BleManager;
import com.yhwl.myapplication.main.activity.MainMainActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import com.yhwl.myapplication.zcom.view.FixedViewPager;
import java.util.ArrayList;
import q0.f;
import r0.g;
import u0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/main/main")
public class MainMainActivity extends BaseActivity {
    public AppCompatImageView aj;
    public m0.b ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatImageView f298al;
    public PackageInfo ab = null;
    public int ac = 0;
    public final Drawable[] ae = new Drawable[4];
    public final Drawable[] af = new Drawable[4];
    public final RelativeLayout[] ag = new RelativeLayout[4];
    public final AppCompatTextView[] ah = new AppCompatTextView[4];
    public final AppCompatTextView[] ai = new AppCompatTextView[4];

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public f f299am = null;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public String f300an = "";

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public FixedViewPager f301ao = null;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public boolean f302ap = false;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public final g f303aq = new g();

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public bt.b f304ar = null;
    public b0.a L = null;
    public Boolean M = Boolean.FALSE;

    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
        }

        public void onPageSelected(int i) {
            Fragment item = MainMainActivity.this.ak.getItem(MainMainActivity.this.ac);
            if (item != null && item.isAdded() && (item instanceof n0.f)) {
                ((n0.f) item).g();
            }
            Fragment item2 = MainMainActivity.this.ak.getItem(i);
            if (item2 != null && item2.isAdded() && (item2 instanceof n0.f)) {
                ((n0.f) item2).h();
            }
            MainMainActivity.this.ac = i;
            MainMainActivity.this.f302ap = false;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveEventBus.get("scan_click").post("");
        }
    }

    public static /* synthetic */ void w(MainMainActivity mainMainActivity, String str) {
        mainMainActivity.getClass();
        mainMainActivity.ak(Integer.parseInt(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ae() {
        ArrayList<x0.a> arrayAdvList = App.get().getArrayAdvList();
        for (int i = 0; i < arrayAdvList.size(); i++) {
            x0.a aVar = arrayAdvList.get(i);
            if (aVar.b().equals("3")) {
                ay ayVar = new ay(this, aVar);
                ayVar.show();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int i2 = displayMetrics.widthPixels;
                int i3 = displayMetrics.heightPixels;
                WindowManager.LayoutParams attributes = ayVar.getWindow().getAttributes();
                attributes.width = (int) (((double) i2) * 0.8d);
                attributes.height = (int) (((double) i3) * 0.8d);
                ayVar.getWindow().setAttributes(attributes);
                return;
            }
        }
        ai();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ai() {
        this.f303aq.as(this, null);
    }

    public final void aj() {
        Fragment item = this.ak.getItem(this.f301ao.getCurrentItem());
        if (item == null || !(item instanceof n0.f)) {
            return;
        }
        ((n0.f) item).h();
    }

    public final void ak(int i) {
        for (int i2 = 0; i2 < this.ah.length; i2++) {
            this.ai[i2].setVisibility(8);
        }
        this.ai[i].setVisibility(0);
        this.f301ao.setCurrentItem(i, false);
        if (i == 0) {
            this.aj.setBackgroundResource(d.e);
            return;
        }
        if (i == 1 || i == 3) {
            this.aj.setBackgroundResource(d.c);
        } else if (i == 2) {
            this.aj.setBackgroundResource(d.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        BleManager.ay(this).al();
        this.ae[0] = App.get().getDrawables(ao.g.o);
        this.ae[1] = App.get().getDrawables(ao.g.s);
        this.ae[2] = App.get().getDrawables(ao.g.m);
        this.ae[3] = App.get().getDrawables(ao.g.q);
        this.af[0] = App.get().getDrawables(ao.g.p);
        this.af[1] = App.get().getDrawables(ao.g.t);
        this.af[2] = App.get().getDrawables(ao.g.n);
        this.af[3] = App.get().getDrawables(ao.g.r);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ab());
        arrayList.add(new bc());
        arrayList.add(new e());
        arrayList.add(new as());
        m0.b bVar = new m0.b(getSupportFragmentManager(), arrayList);
        this.ak = bVar;
        this.f301ao.setAdapter(bVar);
        this.f301ao.setOffscreenPageLimit(this.ah.length);
        ak(0);
        if (!t.a(this.f300an)) {
            App.get().startUrl(this.f300an);
        }
        s(ao.e.f59k0);
        this.f304ar.e();
        this.f301ao.addOnPageChangeListener(new a());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.h);
        this.f301ao = (FixedViewPager) findViewById(ao.e.f60m0);
        this.ag[0] = (RelativeLayout) findViewById(ao.e.f36bg);
        this.ag[1] = (RelativeLayout) findViewById(ao.e.Z0);
        this.ag[2] = (RelativeLayout) findViewById(ao.e.f26at);
        this.ag[3] = (RelativeLayout) findViewById(ao.e.f63p0);
        this.ah[0] = (AppCompatTextView) findViewById(ao.e.f37bh);
        this.ah[1] = (AppCompatTextView) findViewById(ao.e.f17a1);
        this.ah[2] = (AppCompatTextView) findViewById(ao.e.f28av);
        this.ah[3] = (AppCompatTextView) findViewById(ao.e.f64q0);
        this.ai[0] = (AppCompatTextView) findViewById(ao.e.bf);
        this.ai[1] = (AppCompatTextView) findViewById(ao.e.Y0);
        this.ai[2] = (AppCompatTextView) findViewById(ao.e.f25as);
        this.ai[3] = (AppCompatTextView) findViewById(ao.e.f62o0);
        this.f298al = findViewById(ao.e.N0);
        this.aj = findViewById(ao.e.f54bz);
        this.f304ar = j(bt.b.class);
        this.L = j(b0.a.class);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        final int i = 0;
        while (true) {
            RelativeLayout[] relativeLayoutArr = this.ag;
            if (i >= relativeLayoutArr.length) {
                LiveEventBus.get("tab_select", String.class).observe(this, new Observer() { // from class: bu.w
                    public final void onChanged(Object obj) {
                        MainMainActivity.w(this.a, (String) obj);
                    }
                });
                this.f298al.setOnClickListener(new b());
                ae();
                return;
            }
            relativeLayoutArr[i].setOnClickListener(new View.OnClickListener() { // from class: bu.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.b.ak(i);
                }
            });
            i++;
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f304ar.d().observe(this, new Observer() { // from class: bu.x
            public final void onChanged(Object obj) {
                App.get().setPointRuleInfoBean((ArrayList) obj);
            }
        });
        this.L.n().observe(this, new Observer() { // from class: ar.j
            public final void onChanged(Object obj) {
                ((ClipboardManager) this.a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) obj));
            }
        });
        this.L.m();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        this.f303aq.ad();
        f fVar = this.f299am;
        if (fVar != null) {
            fVar.f();
        }
        super.onDestroy();
    }

    public void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        Fragment item = this.ak.getItem(this.f301ao.getCurrentItem());
        if (item != null && item.isAdded() && (item instanceof n0.f)) {
            ((n0.f) item).g();
            this.f302ap = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        BleManager.ay(this).al();
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            this.ab = packageInfo;
            if (this.f299am == null) {
                this.f299am = new f(this, packageInfo.versionName);
            }
            this.f299am.g();
            if (this.f304ar == null) {
                this.f304ar = j(bt.b.class);
            }
            this.f304ar.e();
            if (App.get().checkLoginStatus()) {
                w0.a.q().ak(App.get().getMemberKey());
            }
            if (this.f302ap) {
                Fragment item = this.ak.getItem(this.f301ao.getCurrentItem());
                if (item != null && item.isAdded() && (item instanceof n0.f)) {
                    ((n0.f) item).h();
                }
                this.f302ap = false;
            } else {
                aj();
            }
            c.e(this);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void t(boolean z) {
        if (z && o()) {
            l();
        } else if (this.f301ao.getCurrentItem() != 0) {
            ak(0);
        } else {
            App.get().startHome(f());
        }
    }

    public Boolean x() {
        return this.M;
    }

    public void y(Boolean bool) {
        this.M = bool;
    }
}
