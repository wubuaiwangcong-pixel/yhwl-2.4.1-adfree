package com.yhwl.myapplication.good.activity;

import android.view.View;
import androidx.lifecycle.Observer;
import ao.f;
import bs.e;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.good.activity.OrderListActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import com.yhwl.myapplication.zcom.view.PullRefreshView;
import java.util.ArrayList;
import q0.j;
import x0.s;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/myorder/list")
public class OrderListActivity extends BaseActivity {
    public PullRefreshView ab = null;
    public ArrayList ac;
    public e ae;
    public int af;
    public bt.a ag;

    public class a implements PullRefreshView.c {
        public a() {
        }

        @Override // com.yhwl.myapplication.zcom.view.PullRefreshView.c
        public void a() {
            OrderListActivity.this.ab();
        }

        @Override // com.yhwl.myapplication.zcom.view.PullRefreshView.c
        public void onRefresh() {
            OrderListActivity orderListActivity = OrderListActivity.this;
            orderListActivity.af = 1;
            orderListActivity.ab();
        }
    }

    public OrderListActivity() {
        ArrayList arrayList = new ArrayList();
        this.ac = arrayList;
        this.ae = new e(arrayList);
        this.af = 1;
        this.ag = null;
    }

    public static /* synthetic */ void p(OrderListActivity orderListActivity, n0.e eVar) {
        orderListActivity.ab.h();
        if (eVar.a() == 1 || eVar.a() == 2) {
            orderListActivity.ab.setError(eVar.b());
            j.c().f(eVar.b());
        }
    }

    public static /* synthetic */ void v(OrderListActivity orderListActivity, ArrayList arrayList) {
        if (orderListActivity.af == 1) {
            orderListActivity.ac.clear();
        }
        orderListActivity.ac.addAll(arrayList);
        orderListActivity.af++;
        orderListActivity.ab.h();
    }

    public static /* synthetic */ void w(OrderListActivity orderListActivity, View view) {
        if (orderListActivity.ab.g() || orderListActivity.ac.size() == 0) {
            orderListActivity.af = 1;
            orderListActivity.ab();
        }
    }

    public void ab() {
        if (this.af == 1) {
            this.ab.i();
        }
        this.ag.i(this.af);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.ab.setAdapter(this.ae);
        this.ab.setItemDecoration(new t0.a(App.get().dp2Px(16), true));
        this.ag = j(bt.a.class);
        ab();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.q);
        this.ab = (PullRefreshView) findViewById(ao.e.D0);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ab.setOnClickListener(new View.OnClickListener() { // from class: br.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderListActivity.w(this.b, view);
            }
        });
        this.ab.setOnRefreshListener(new a());
        this.ae.g(new e.a() { // from class: br.j
            @Override // bs.e.a
            public final void a(int i, s sVar) {
                App.get().start("/myorder/detail", "data_json", u0.g.f(sVar));
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.ag.f().observe(this, new Observer() { // from class: br.g
            public final void onChanged(Object obj) {
                OrderListActivity.v(this.a, (ArrayList) obj);
            }
        });
        this.ag.a().observe(this, new Observer() { // from class: br.h
            public final void onChanged(Object obj) {
                OrderListActivity.p(this.a, (n0.e) obj);
            }
        });
    }
}
