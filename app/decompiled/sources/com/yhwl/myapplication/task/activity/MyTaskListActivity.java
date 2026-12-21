package com.yhwl.myapplication.task.activity;

import android.view.View;
import androidx.lifecycle.Observer;
import ao.f;
import b0.d;
import bz.o;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.task.activity.MyTaskListActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import com.yhwl.myapplication.zcom.view.PullRefreshView;
import java.util.ArrayList;
import n0.e;
import q0.j;
import u0.g;
import x0.ac;
import x0.p;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/task/mylist")
public class MyTaskListActivity extends BaseActivity {
    public PullRefreshView ab = null;
    public ArrayList ac;
    public o ae;
    public d af;
    public int ag;

    public class a implements PullRefreshView.c {
        public a() {
        }

        @Override // com.yhwl.myapplication.zcom.view.PullRefreshView.c
        public void a() {
            MyTaskListActivity.this.ab();
        }

        @Override // com.yhwl.myapplication.zcom.view.PullRefreshView.c
        public void onRefresh() {
            MyTaskListActivity myTaskListActivity = MyTaskListActivity.this;
            myTaskListActivity.ag = 1;
            myTaskListActivity.ab();
        }
    }

    public MyTaskListActivity() {
        ArrayList arrayList = new ArrayList();
        this.ac = arrayList;
        this.ae = new o(arrayList);
        this.ag = 1;
    }

    public static /* synthetic */ void p(MyTaskListActivity myTaskListActivity, ArrayList arrayList) {
        if (myTaskListActivity.ag == 1) {
            myTaskListActivity.ac.clear();
        }
        myTaskListActivity.ac.addAll(arrayList);
        myTaskListActivity.ag++;
        myTaskListActivity.ab.h();
    }

    public static /* synthetic */ void q(int i, p pVar) {
        ac acVar = new ac();
        acVar.f(true);
        acVar.e(true);
        acVar.g(pVar.c());
        App.get().start("/task/mydetail", "data_json", g.f(acVar));
    }

    public static /* synthetic */ void v(e eVar) {
        if (eVar.a() != 1 && eVar.a() == 2) {
            j.c().f(eVar.b());
        }
    }

    public static /* synthetic */ void w(MyTaskListActivity myTaskListActivity, View view) {
        if (myTaskListActivity.ab.g() || myTaskListActivity.ac.size() == 0) {
            myTaskListActivity.ag = 1;
            myTaskListActivity.ab();
        }
    }

    public void ab() {
        this.af.m(this.ag);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.ab.setAdapter(this.ae);
        this.ab.setItemDecoration(new t0.a(App.get().dp2Px(16), true));
        this.af = j(d.class);
        ab();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.l);
        this.ab = (PullRefreshView) findViewById(ao.e.G0);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ab.setOnClickListener(new View.OnClickListener() { // from class: f0.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTaskListActivity.w(this.b, view);
            }
        });
        this.ab.setOnRefreshListener(new a());
        this.ae.g(new o.a() { // from class: f0.i
            @Override // bz.o.a
            public final void a(int i, x0.p pVar) {
                MyTaskListActivity.q(i, pVar);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.af.g().observe(this, new Observer() { // from class: f0.f
            public final void onChanged(Object obj) {
                MyTaskListActivity.p(this.a, (ArrayList) obj);
            }
        });
        this.af.a().observe(this, new Observer() { // from class: f0.g
            public final void onChanged(Object obj) {
                MyTaskListActivity.v((n0.e) obj);
            }
        });
    }
}
