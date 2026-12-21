package com.yhwl.myapplication.main.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import ao.f;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.AdError;
import com.anythink.splashad.api.ATSplashAdExtraInfo;
import com.gyf.immersionbar.ImmersionBar;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.main.activity.SplashActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import q0.i;
import q0.j;
import r0.g;
import u0.p;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class SplashActivity extends BaseActivity {
    public FrameLayout ab;
    public AppCompatTextView ac;
    public b0.a ae;
    public Handler ah;
    public Runnable ai;
    public ArrayList af = new ArrayList();
    public volatile boolean ag = false;
    public final g aj = new g();
    public boolean L = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SplashActivity.this.ad();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SplashActivity.this.ae();
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ x0.a b;

        public c(x0.a aVar) {
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Log.d("MySplashActivity", "Custom splash image clicked");
            App.get().clickAdvJump(this.b, SplashActivity.this);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.d("MySplashActivity", "Splash timer triggered, will jump to main");
            SplashActivity.this.aj();
        }
    }

    public class e extends g.l {
        public e() {
        }

        @Override // r0.g.l
        public void b(ATAdInfo aTAdInfo, ATSplashAdExtraInfo aTSplashAdExtraInfo) {
            SplashActivity.this.ac();
            SplashActivity.this.aj();
        }

        @Override // r0.g.l
        public void d(boolean z) {
            if (z) {
                return;
            }
            SplashActivity.this.ac();
        }

        @Override // r0.g.l
        public void f(AdError adError) {
            SplashActivity.this.ac();
            SplashActivity.this.aj();
        }
    }

    public static /* synthetic */ void p(SplashActivity splashActivity, ArrayList arrayList) {
        if (splashActivity.ag) {
            Log.d("MySplashActivity", "AdvListLiveData: already jumped, ignore");
            return;
        }
        Log.d("MySplashActivity", "AdvListLiveData received, size: " + arrayList.size());
        if (!splashActivity.af.isEmpty()) {
            Log.d("MySplashActivity", "AdvListLiveData: already processed, ignore duplicate call");
            return;
        }
        splashActivity.af.addAll(arrayList);
        App.get().setArrayAdvList(splashActivity.af);
        for (int i = 0; i < splashActivity.af.size(); i++) {
            x0.a aVar = (x0.a) splashActivity.af.get(i);
            if (aVar.b().equals("2")) {
                Log.d("MySplashActivity", "Found custom splash ad, position: 2");
                splashActivity.ak(aVar);
                return;
            }
        }
        Log.d("MySplashActivity", "No custom splash ad, load third-party ad");
        splashActivity.ai();
    }

    public static /* synthetic */ void q(SplashActivity splashActivity, n0.e eVar) {
        splashActivity.getClass();
        Log.d("MySplashActivity", "ErrorLiveData: code=" + eVar.a() + ", reason=" + eVar.b());
        if (eVar.a() == 2) {
            j.c().f(eVar.b());
        }
        splashActivity.aj();
    }

    public final void ac() {
        if (this.ah == null || this.ai == null) {
            return;
        }
        Log.d("MySplashActivity", "cancelSplashTimer");
        this.ah.removeCallbacks(this.ai);
        this.ah = null;
        this.ai = null;
    }

    public void ad() {
        if (!this.L) {
            App.get().initSDK();
        }
        if (i.a().b("isLogin").equals(SdkVersion.MINI_VERSION)) {
            String strB = i.a().b("usertoken");
            w0.a.q().al(i.a().b("loginmobile"));
            w0.a.q().am(strB);
            App.get().setLogin(true);
            App.get().setAccId(i.a().b("accId"));
            App.get().setIspId(i.a().b("ispId"));
        }
        i.a().d("isProtocol", SdkVersion.MINI_VERSION);
        this.ab = (FrameLayout) findViewById(ao.e.S0);
        AppCompatTextView appCompatTextViewFindViewById = findViewById(ao.e.h2);
        this.ac = appCompatTextViewFindViewById;
        appCompatTextViewFindViewById.setOnClickListener(new b());
        this.ae = j(b0.a.class);
        n();
        this.ae.c();
    }

    public final void ae() {
        aj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ah() {
        if (this.ag || isFinishing() || isDestroyed()) {
            Log.d("MySplashActivity", "loadSplashAd: skip");
        } else {
            this.aj.k(this, this.L, this.ab, 5000, new e());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ai() {
        if (this.ag || isFinishing() || isDestroyed()) {
            Log.d("MySplashActivity", "loadThirdPartySplash: skip, mHasJumped=" + this.ag);
            return;
        }
        ImmersionBar.with(this).init();
        Log.d("MySplashActivity", "Start timeout timer: 5000ms");
        al(5000L);
        ah();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void aj() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d("MySplashActivity", "safeGoToMainActivity called at " + jCurrentTimeMillis + ", mHasJumped=" + this.ag + ", isFinishing=" + isFinishing() + ", isDestroyed=" + isDestroyed());
        if (this.ag) {
            Log.d("MySplashActivity", "Already jumped, ignore duplicate call at " + jCurrentTimeMillis);
            return;
        }
        if (!isFinishing() && !isDestroyed()) {
            if (p.b().a()) {
                Log.d("MySplashActivity", "Splash card is showing, wait for card close at " + jCurrentTimeMillis);
                return;
            }
            Log.d("MySplashActivity", "Execute jump to MainActivity at " + jCurrentTimeMillis);
            this.ag = true;
            ac();
            try {
                if (this.L) {
                    finish();
                    Log.d("MySplashActivity", "From background mode, finish splash at " + System.currentTimeMillis());
                } else {
                    startActivity(new Intent((Context) this, (Class<?>) MainMainActivity.class));
                    finish();
                    Log.d("MySplashActivity", "Jump to MainActivity successfully at " + System.currentTimeMillis());
                }
            } catch (Exception e2) {
                Log.e("MySplashActivity", "Jump to MainActivity failed: " + e2.getMessage(), e2);
                this.ag = false;
            }
            return;
        }
        Log.d("MySplashActivity", "Activity is finishing or destroyed, skip jump at " + jCurrentTimeMillis);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ak(x0.a aVar) {
        if (this.ag || isFinishing() || isDestroyed()) {
            Log.d("MySplashActivity", "showCustomSplash: skip, mHasJumped=" + this.ag);
            return;
        }
        Log.d("MySplashActivity", "showCustomSplash: start, display time=5000ms");
        ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        q0.g.g().c("https://advapi.icoreedu.com" + aVar.a(), imageView);
        this.ab.addView(imageView);
        this.ac.setVisibility(0);
        imageView.setOnClickListener(new c(aVar));
        al(5000L);
    }

    public final void al(long j) {
        ac();
        Log.d("MySplashActivity", "startSplashTimer: delay=" + j + "ms");
        this.ah = new Handler(Looper.getMainLooper());
        d dVar = new d();
        this.ai = dVar;
        this.ah.postDelayed(dVar, j);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.ac);
        boolean booleanExtra = getIntent().getBooleanExtra("from_background", false);
        this.L = booleanExtra;
        if (booleanExtra) {
            ad();
            return;
        }
        String strB = i.a().b("isProtocol");
        if (strB == null || !strB.equals(SdkVersion.MINI_VERSION)) {
            new o0.a(this, new a()).d();
        } else {
            ad();
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        b0.a aVar = this.ae;
        if (aVar == null) {
            return;
        }
        aVar.d().observe(this, new Observer() { // from class: bu.bd
            public final void onChanged(Object obj) {
                SplashActivity.p(this.a, (ArrayList) obj);
            }
        });
        this.ae.a().observe(this, new Observer() { // from class: bu.be
            public final void onChanged(Object obj) {
                SplashActivity.q(this.a, (n0.e) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        super.onDestroy();
        Log.d("MySplashActivity", "onDestroy");
        ac();
        this.ag = true;
        this.aj.ag();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStop() {
        super.onStop();
        Log.d("MySplashActivity", "onStop, isFinishing=" + isFinishing());
    }
}
