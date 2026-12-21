package com.yhwl.myapplication.good.activity;

import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Observer;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.good.activity.GoodsDetailActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import com.youth.banner.Banner;
import com.youth.banner.config.IndicatorConfig;
import com.youth.banner.util.BannerUtils;
import java.util.ArrayList;
import n0.e;
import q0.j;
import r0.g;
import u0.t;
import v0.c;
import x0.i;
import x0.s;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/goods/detail")
public class GoodsDetailActivity extends BaseActivity {
    public AppCompatTextView aj;
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f259al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f260am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f261an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public LinearLayoutCompat f262ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public Button f263ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public WebView f264aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public i f265ar;
    public final g ab = new g();
    public final Handler ac = new Handler(Looper.getMainLooper());
    public boolean ae = false;
    public final Runnable af = new Runnable() { // from class: br.c
        @Override // java.lang.Runnable
        public final void run() {
            GoodsDetailActivity.v(this.b);
        }
    };
    public final Runnable ag = new Runnable() { // from class: br.d
        @Override // java.lang.Runnable
        public final void run() {
            GoodsDetailActivity.q(this.b);
        }
    };
    public Banner ah = null;
    public ArrayList ai = new ArrayList();

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public bt.a f266as = null;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public String f267at = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!App.get().isLogin()) {
                App.get().startMemberLogin();
            } else if (App.get().getUserinfoBean().f().intValue() < Integer.parseInt(GoodsDetailActivity.this.f265ar.b())) {
                j.c().f("积分不足，做任务得积分");
            } else {
                GoodsDetailActivity goodsDetailActivity = GoodsDetailActivity.this;
                goodsDetailActivity.f266as.j(goodsDetailActivity.f265ar.f());
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GoodsDetailActivity.this.finish();
        }
    }

    public static final String ab(String str) {
        return "<html><head> <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=yes\"> <style>img{max-width: 100%; width:100%; height:auto;}</style> </head><body>" + str + "</body></html>";
    }

    public static /* synthetic */ void p(e eVar) {
        if (eVar.a() != 1 && eVar.a() == 2) {
            j.c().f(eVar.b());
        }
    }

    public static /* synthetic */ void q(GoodsDetailActivity goodsDetailActivity) {
        goodsDetailActivity.ae = false;
        goodsDetailActivity.ah();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(GoodsDetailActivity goodsDetailActivity) {
        if (goodsDetailActivity.isFinishing()) {
            return;
        }
        goodsDetailActivity.ab.ar(goodsDetailActivity, "b6ab9c3fb59907", null);
        goodsDetailActivity.ag();
    }

    public static /* synthetic */ void w(s sVar) {
        j.c().f("兑换成功");
        App.get().start("/myorder/detail", "data_json", u0.g.f(sVar));
    }

    public final void ag() {
        this.ae = true;
        this.ac.removeCallbacks(this.af);
        this.ac.postDelayed(this.ag, 120000L);
    }

    public final void ah() {
        this.ac.removeCallbacks(this.af);
        this.ac.postDelayed(this.af, 5000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.f266as = j(bt.a.class);
        i iVar = t.a(this.f267at) ? new i() : (i) u0.g.d(this.f267at, i.class);
        this.f265ar = iVar;
        String strE = iVar.e();
        if (strE.indexOf(",") == -1) {
            this.ai.add("https://advapi.icoreedu.com" + strE);
        } else {
            for (String str : strE.split(",")) {
                this.ai.add("https://advapi.icoreedu.com" + str);
            }
        }
        this.ah.setAdapter(new bs.b(this, this.ai)).setIndicator(new c(this)).setIndicatorGravity(2).setIndicatorMargins(new IndicatorConfig.Margins(0, 0, BannerUtils.dp2px(12.0f), BannerUtils.dp2px(24.0f)));
        this.ah.start();
        String strB = this.f265ar.b();
        SpannableString spannableString = new SpannableString(strB + "积分");
        spannableString.setSpan(new RelativeSizeSpan(0.6f), strB.length(), strB.length() + 2, 18);
        this.f259al.setText(spannableString);
        this.f260am.setText(this.f265ar.d());
        this.f261an.setText("限兑次数" + this.f265ar.a() + "次");
        this.f264aq.loadData(ab(this.f265ar.c()), "text/html", "UTF-8");
        if (App.get().isLogin()) {
            this.ak.setText(App.get().getUserinfoBean().f() + "");
        }
        ah();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.f);
        LinearLayoutCompat linearLayoutCompatFindViewById = findViewById(ao.e.aj);
        this.f262ao = linearLayoutCompatFindViewById;
        linearLayoutCompatFindViewById.setVisibility(8);
        this.ah = (Banner) findViewById(ao.e.f61n0);
        this.aj = findViewById(ao.e.U1);
        this.f259al = findViewById(ao.e.G2);
        this.f260am = findViewById(ao.e.f3);
        this.f261an = findViewById(ao.e.Q2);
        this.f263ap = (Button) findViewById(ao.e.f42bm);
        this.f264aq = (WebView) findViewById(ao.e.y3);
        this.ak = findViewById(ao.e.E1);
        this.f264aq.getSettings().setJavaScriptEnabled(true);
        this.f264aq.getSettings().setLoadWithOverviewMode(true);
        this.f264aq.getSettings().setUseWideViewPort(true);
        this.f264aq.loadUrl("javascript:(function(){var images = document.getElementsByTagName('img');for (var i = 0; i < images.length; i++) {images[i].style.display = 'block';images[i].style.margin = '0 auto';images[i].style.maxWidth = '100%';images[i].style.height = 'auto';}})()");
        if (App.get().checkLoginStatus()) {
            this.f262ao.setVisibility(0);
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.aj.setOnClickListener(new a());
        this.f263ap.setOnClickListener(new b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f266as.g().observe(this, new Observer() { // from class: br.a
            public final void onChanged(Object obj) {
                GoodsDetailActivity.w((s) obj);
            }
        });
        this.f266as.a().observe(this, new Observer() { // from class: br.b
            public final void onChanged(Object obj) {
                GoodsDetailActivity.p((n0.e) obj);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void onDestroy() {
        this.ac.removeCallbacks(this.af);
        this.ac.removeCallbacks(this.ag);
        this.ab.ad();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        if (this.ae) {
            return;
        }
        ah();
    }
}
