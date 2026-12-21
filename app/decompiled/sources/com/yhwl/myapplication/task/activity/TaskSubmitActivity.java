package com.yhwl.myapplication.task.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.task.activity.TaskSubmitActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import n0.e;
import q0.j;
import u0.g;
import u0.t;
import x0.o;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/task/submit")
public class TaskSubmitActivity extends BaseActivity {
    public RecyclerView ab;
    public g0.b ac;
    public AppCompatTextView af;
    public AppCompatTextView ag;
    public h0.a aj;
    public Context ak;
    public ArrayList ae = new ArrayList();
    public o ah = null;
    public int ai = 0;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public String f656al = "";

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public String f657am = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TaskSubmitActivity.this.startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 1);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TaskSubmitActivity.this.af();
        }
    }

    public static /* synthetic */ void p(e eVar) {
        if (eVar.a() == 1) {
            j.c().f(eVar.b());
        } else if (eVar.a() == 2) {
            j.c().f(eVar.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(TaskSubmitActivity taskSubmitActivity, String str) {
        taskSubmitActivity.getClass();
        j.c().f("提交成功，等后台审核！");
        taskSubmitActivity.finish();
    }

    public static /* synthetic */ void v(TaskSubmitActivity taskSubmitActivity, x0.j jVar) {
        if (taskSubmitActivity.ae.size() == 1) {
            taskSubmitActivity.f656al = jVar.a();
            taskSubmitActivity.ag();
            return;
        }
        if (taskSubmitActivity.ai == 0) {
            taskSubmitActivity.f656al = jVar.a();
        } else {
            taskSubmitActivity.f656al += "," + jVar.a();
        }
        if (taskSubmitActivity.ai < taskSubmitActivity.ae.size() - 1) {
            taskSubmitActivity.ai++;
        } else {
            taskSubmitActivity.ag();
        }
    }

    public static /* synthetic */ void w(TaskSubmitActivity taskSubmitActivity, int i, Uri uri) {
        taskSubmitActivity.ae.remove(i);
        taskSubmitActivity.ac.notifyDataSetChanged();
    }

    public void af() {
        if (this.ae.size() == 0) {
            j.c().f("请先添加要上传的内容");
        } else {
            this.aj.p(this.ak, (Uri) this.ae.get(this.ai));
        }
    }

    public void ag() {
        this.aj.q(this.f656al, this.ah.b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.ah = t.a(this.f657am) ? new o() : (o) g.d(this.f657am, o.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.ai);
        this.ak = this;
        this.ab = findViewById(ao.e.bd);
        this.ag = findViewById(ao.e.i1);
        this.af = findViewById(ao.e.Y2);
        this.ac = new g0.b(this.ae);
        App.get().setRecyclerView(this.ab, this.ac);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ab.setLayoutManager(linearLayoutManager);
        r();
        this.aj = j(h0.a.class);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ag.setOnClickListener(new a());
        this.af.setOnClickListener(new b());
        this.ac.e(new g0.b.a() { // from class: f0.s
            @Override // g0.b.a
            public final void a(int i, Uri uri) {
                TaskSubmitActivity.w(this.a, i, uri);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.aj.l().observe(this, new Observer() { // from class: f0.t
            public final void onChanged(Object obj) {
                TaskSubmitActivity.q(this.a, (String) obj);
            }
        });
        this.aj.k().observe(this, new Observer() { // from class: f0.u
            public final void onChanged(Object obj) {
                TaskSubmitActivity.v(this.a, (x0.j) obj);
            }
        });
        this.aj.a().observe(this, new Observer() { // from class: f0.v
            public final void onChanged(Object obj) {
                TaskSubmitActivity.p((n0.e) obj);
            }
        });
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            this.ae.add(intent.getData());
            this.ac.notifyDataSetChanged();
        }
    }
}
