package com.yhwl.myapplication.task.activity;

import android.view.View;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Observer;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.task.activity.TaskDetailActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import n0.e;
import q0.j;
import u0.g;
import u0.t;
import x0.ab;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/task/detail")
public class TaskDetailActivity extends BaseActivity {
    public AppCompatTextView ab;
    public AppCompatTextView ac;
    public AppCompatTextView ae;
    public AppCompatTextView af;
    public AppCompatTextView ag;
    public LinearLayoutCompat ah;
    public LinearLayoutCompat ai;
    public LinearLayoutCompat aj;
    public WebView ak;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public h0.a f653am;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public boolean f652al = false;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public ab f654an = null;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public String f655ao = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!App.get().isLogin()) {
                App.get().startMemberLogin();
            } else {
                if (TaskDetailActivity.this.f652al) {
                    return;
                }
                TaskDetailActivity.this.f653am.g(TaskDetailActivity.this.f654an.d());
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/task/submit", "data_json", TaskDetailActivity.this.f655ao);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/task/submit", "data_json", TaskDetailActivity.this.f655ao);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/task/submit", "data_json", TaskDetailActivity.this.f655ao);
        }
    }

    public static /* synthetic */ void p(e eVar) {
        if (eVar.a() == 1) {
            return;
        }
        j.c().f(eVar.b());
    }

    public static /* synthetic */ void q(TaskDetailActivity taskDetailActivity, String str) {
        taskDetailActivity.f652al = true;
        taskDetailActivity.ag.setBackgroundResource(ao.d.z);
        j.c().f("任务领取成功，请到我的任务列表里完成相关任务！");
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        ab abVar = t.a(this.f655ao) ? new ab() : (ab) g.d(this.f655ao, ab.class);
        this.f654an = abVar;
        this.af.setText(abVar.s());
        this.ak.loadData(this.f654an.n(), "text/html", "UTF-8");
        this.f653am = j(h0.a.class);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.ae);
        this.af = findViewById(ao.e.b3);
        this.ag = findViewById(ao.e.f1);
        this.ab = findViewById(ao.e.B1);
        this.ac = findViewById(ao.e.Y2);
        this.ae = findViewById(ao.e.Z2);
        this.ah = findViewById(ao.e.K);
        this.aj = findViewById(ao.e.L);
        this.ai = findViewById(ao.e.M);
        WebView webView = (WebView) findViewById(ao.e.y3);
        this.ak = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.ak.getSettings().setLoadWithOverviewMode(true);
        this.ak.getSettings().setUseWideViewPort(true);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ag.setOnClickListener(new a());
        this.ab.setOnClickListener(new b());
        this.ac.setOnClickListener(new c());
        this.ae.setOnClickListener(new d());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f653am.h().observe(this, new Observer() { // from class: f0.j
            public final void onChanged(Object obj) {
                TaskDetailActivity.q(this.a, (String) obj);
            }
        });
        this.f653am.a().observe(this, new Observer() { // from class: f0.k
            public final void onChanged(Object obj) {
                TaskDetailActivity.p((n0.e) obj);
            }
        });
    }
}
