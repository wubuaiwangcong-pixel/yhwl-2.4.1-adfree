package com.yhwl.myapplication.main.activity;

import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b0.f;
import bz.w;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.main.activity.NoticeListActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import n0.e;
import q0.j;
import u0.g;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/service/noticelist")
public class NoticeListActivity extends BaseActivity {
    public RecyclerView ab;
    public ArrayList ac;
    public w ae;
    public f af;

    public NoticeListActivity() {
        ArrayList arrayList = new ArrayList();
        this.ac = arrayList;
        this.ae = new w(arrayList);
        this.af = null;
    }

    public static /* synthetic */ void p(NoticeListActivity noticeListActivity, ArrayList arrayList) {
        noticeListActivity.ac.clear();
        noticeListActivity.ac.addAll(arrayList);
        noticeListActivity.ae.notifyDataSetChanged();
    }

    public static /* synthetic */ void q(e eVar) {
        if (eVar.a() != 1 && eVar.a() == 2) {
            j.c().f(eVar.b());
        }
    }

    public static /* synthetic */ void v(NoticeListActivity noticeListActivity, int i) {
        noticeListActivity.getClass();
        App.get().start("/service/noticedetail", "data_json", g.f(noticeListActivity.ac.get(i)));
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        f fVarJ = j(f.class);
        this.af = fVarJ;
        fVarJ.z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.n);
        this.ab = findViewById(ao.e.A0);
        App.get().setRecyclerView(this.ab, this.ae);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ab.setLayoutManager(linearLayoutManager);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ae.e(new w.a() { // from class: bu.ae
            @Override // bz.w.a
            public final void a(int i) {
                NoticeListActivity.v(this.a, i);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.af.aa().observe(this, new Observer() { // from class: bu.ac
            public final void onChanged(Object obj) {
                NoticeListActivity.p(this.a, (ArrayList) obj);
            }
        });
        this.af.a().observe(this, new Observer() { // from class: bu.ad
            public final void onChanged(Object obj) {
                NoticeListActivity.q((n0.e) obj);
            }
        });
    }
}
