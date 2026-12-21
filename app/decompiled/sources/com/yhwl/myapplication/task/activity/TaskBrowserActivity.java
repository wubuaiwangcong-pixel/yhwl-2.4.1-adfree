package com.yhwl.myapplication.task.activity;

import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.AppCompatImageView;
import ao.e;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import u0.g;
import u0.t;
import x0.o;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/task/browser")
public class TaskBrowserActivity extends BaseActivity {
    public WebView ab;
    public AppCompatImageView ac;
    public o ae;
    public String af = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TaskBrowserActivity.this.finish();
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        o oVar = t.a(this.af) ? new o() : (o) g.d(this.af, o.class);
        this.ae = oVar;
        this.ab.loadUrl(oVar.f());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.ad);
        this.ab = (WebView) findViewById(e.y3);
        this.ac = findViewById(e.f43bn);
        this.ab.getSettings().setJavaScriptEnabled(true);
        this.ab.setWebViewClient(new WebViewClient());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ac.setOnClickListener(new a());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }
}
