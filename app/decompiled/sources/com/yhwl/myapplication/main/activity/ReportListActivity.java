package com.yhwl.myapplication.main.activity;

import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.e;
import ao.f;
import b0.b;
import bz.ai;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.main.activity.ReportListActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import x0.ae;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/service/reportlist")
public class ReportListActivity extends BaseActivity {
    public RecyclerView ab;
    public ArrayList ac;
    public ai ae;
    public b af;
    public ae ag;

    public ReportListActivity() {
        ArrayList arrayList = new ArrayList();
        this.ac = arrayList;
        this.ae = new ai(arrayList);
    }

    public static /* synthetic */ void p(ReportListActivity reportListActivity, ArrayList arrayList) {
        reportListActivity.ac.clear();
        reportListActivity.ac.addAll(arrayList);
        reportListActivity.ae.notifyDataSetChanged();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        this.af = j(b.class);
        ae userinfoBean = App.get().getUserinfoBean();
        this.ag = userinfoBean;
        this.af.x(userinfoBean.k().toString(), this.ag.b().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.x);
        this.ab = findViewById(e.A0);
        App.get().setRecyclerView(this.ab, this.ae);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ab.setLayoutManager(linearLayoutManager);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.af.y().observe(this, new Observer() { // from class: bu.ax
            public final void onChanged(Object obj) {
                ReportListActivity.p(this.a, (ArrayList) obj);
            }
        });
    }
}
