package com.yhwl.myapplication.task.activity;

import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.f;
import b0.d;
import bz.an;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.task.activity.TaskListActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import n0.e;
import q0.j;
import x0.ab;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/task/list")
public class TaskListActivity extends BaseActivity {
    public RecyclerView ab;
    public final ArrayList ac;
    public an ae;
    public d af;

    public TaskListActivity() {
        ArrayList arrayList = new ArrayList();
        this.ac = arrayList;
        this.ae = new an(arrayList);
    }

    public static /* synthetic */ void p(e eVar) {
        if (eVar.a() != 1 && eVar.a() == 2) {
            j.c().f(eVar.b());
        }
    }

    public static /* synthetic */ void v(TaskListActivity taskListActivity, ArrayList arrayList) {
        taskListActivity.ac.clear();
        if (arrayList.size() <= 6) {
            taskListActivity.ac.addAll(arrayList);
        } else {
            for (int i = 0; i < 6; i++) {
                taskListActivity.ac.add((ab) arrayList.get(i));
            }
        }
        taskListActivity.ae.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        App.get().setRecyclerView(this.ab, this.ae);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ab.setLayoutManager(linearLayoutManager);
        d dVarJ = j(d.class);
        this.af = dVarJ;
        dVarJ.l(0);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.af);
        this.ab = findViewById(ao.e.G0);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ae.g(new an.a() { // from class: f0.l
            @Override // bz.an.a
            public final void a(int i, ab abVar) {
                App.get().start("/task/detail", "data_json", u0.g.f(abVar));
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.af.f().observe(this, new Observer() { // from class: f0.m
            public final void onChanged(Object obj) {
                TaskListActivity.v(this.a, (ArrayList) obj);
            }
        });
        this.af.a().observe(this, new Observer() { // from class: f0.n
            public final void onChanged(Object obj) {
                TaskListActivity.p((n0.e) obj);
            }
        });
    }
}
