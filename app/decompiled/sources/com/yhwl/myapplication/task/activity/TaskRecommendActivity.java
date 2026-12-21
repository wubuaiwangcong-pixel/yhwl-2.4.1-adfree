package com.yhwl.myapplication.task.activity;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import b0.d;
import bz.an;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.task.activity.TaskRecommendActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import n0.e;
import q0.j;
import x0.ab;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/task/recommend")
public class TaskRecommendActivity extends BaseActivity {
    public LinearLayoutCompat ab;
    public LinearLayoutCompat ac;
    public RecyclerView ae;
    public RecyclerView af;
    public final ArrayList ag;
    public final ArrayList ah;
    public an ai;
    public an aj;
    public d ak;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/task/list");
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/task/list");
        }
    }

    public TaskRecommendActivity() {
        ArrayList arrayList = new ArrayList();
        this.ag = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.ah = arrayList2;
        this.ai = new an(arrayList);
        this.aj = new an(arrayList2);
    }

    public static /* synthetic */ void p(TaskRecommendActivity taskRecommendActivity, ArrayList arrayList) {
        taskRecommendActivity.ag.clear();
        if (arrayList.size() <= 6) {
            taskRecommendActivity.ag.addAll(arrayList);
        } else {
            for (int i = 0; i < 6; i++) {
                taskRecommendActivity.ag.add((ab) arrayList.get(i));
            }
        }
        taskRecommendActivity.ai.notifyDataSetChanged();
    }

    public static /* synthetic */ void q(TaskRecommendActivity taskRecommendActivity, ArrayList arrayList) {
        taskRecommendActivity.ah.clear();
        if (arrayList.size() <= 4) {
            taskRecommendActivity.ag.addAll(arrayList);
        } else {
            for (int i = 0; i < 4; i++) {
                taskRecommendActivity.ah.add((ab) arrayList.get(i));
            }
        }
        taskRecommendActivity.aj.notifyDataSetChanged();
    }

    public static /* synthetic */ void v(e eVar) {
        if (eVar.a() != 1 && eVar.a() == 2) {
            j.c().f(eVar.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        App.get().setRecyclerView(this.ae, this.ai);
        App.get().setRecyclerView(this.af, this.aj);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ae.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this);
        linearLayoutManager2.setOrientation(1);
        this.af.setLayoutManager(linearLayoutManager2);
        d dVarJ = j(d.class);
        this.ak = dVarJ;
        dVarJ.l(0);
        this.ak.k(0);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.ah);
        this.ae = findViewById(ao.e.G0);
        this.af = findViewById(ao.e.C0);
        this.ab = findViewById(ao.e.V);
        this.ac = findViewById(ao.e.U);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ai.g(new an.a() { // from class: f0.r
            @Override // bz.an.a
            public final void a(int i, ab abVar) {
                App.get().start("/task/detail", "data_json", u0.g.f(abVar));
            }
        });
        this.ab.setOnClickListener(new a());
        this.ac.setOnClickListener(new b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.ak.f().observe(this, new Observer() { // from class: f0.o
            public final void onChanged(Object obj) {
                TaskRecommendActivity.p(this.a, (ArrayList) obj);
            }
        });
        this.ak.h().observe(this, new Observer() { // from class: f0.p
            public final void onChanged(Object obj) {
                TaskRecommendActivity.q(this.a, (ArrayList) obj);
            }
        });
        this.ak.a().observe(this, new Observer() { // from class: f0.q
            public final void onChanged(Object obj) {
                TaskRecommendActivity.v((n0.e) obj);
            }
        });
    }
}
