package com.yhwl.myapplication.main.activity;

import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b0.f;
import bz.aq;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.main.activity.WithdrawRecordActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import q0.j;
import r0.e;
import x0.am;
import x0.b;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/user/withdrawrecord")
public class WithdrawRecordActivity extends BaseActivity {
    public RecyclerView ab;
    public ArrayList ac;
    public aq ae;
    public f af;
    public boolean ag;
    public boolean ah;
    public int ai;

    public WithdrawRecordActivity() {
        ArrayList arrayList = new ArrayList();
        this.ac = arrayList;
        this.ae = new aq(arrayList);
        this.ag = true;
        this.ah = false;
        this.ai = 2;
    }

    public static /* synthetic */ void p(WithdrawRecordActivity withdrawRecordActivity, ArrayList arrayList) {
        if (withdrawRecordActivity.ag) {
            withdrawRecordActivity.ac.clear();
            b bVar = new b();
            bVar.g("表头数据");
            withdrawRecordActivity.ac.add(bVar);
            withdrawRecordActivity.ag = false;
        }
        withdrawRecordActivity.ac.addAll(arrayList);
        withdrawRecordActivity.ae.notifyDataSetChanged();
        if (arrayList.size() < 50) {
            withdrawRecordActivity.ah = true;
            e.e();
        } else {
            withdrawRecordActivity.af.p(0, withdrawRecordActivity.ai);
            withdrawRecordActivity.ai++;
        }
    }

    public static /* synthetic */ void q(WithdrawRecordActivity withdrawRecordActivity, am amVar) {
        withdrawRecordActivity.getClass();
        if (amVar.a().intValue() != 0) {
            j.c().f("提现取消失败");
            return;
        }
        j.c().f("提现取消成功，可以再次提交申请");
        LiveEventBus.get("update_userinfo").post(Boolean.TRUE);
        withdrawRecordActivity.af.p(0, 1);
    }

    public static /* synthetic */ void v(WithdrawRecordActivity withdrawRecordActivity, int i) {
        b bVar = (b) withdrawRecordActivity.ac.get(i);
        withdrawRecordActivity.af.n(App.get().getUserinfoBean().r(), bVar.c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        e.m(this, "正在加载数据...");
        this.af.p(0, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.f74al);
        this.ab = findViewById(ao.e.A0);
        App.get().setRecyclerView(this.ab, this.ae);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ab.setLayoutManager(linearLayoutManager);
        b bVar = new b();
        bVar.f("2025 12-12");
        this.ac.add(bVar);
        this.af = j(f.class);
        this.ag = true;
        this.ah = false;
        this.ai = 2;
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ae.e(new aq.a() { // from class: bu.bm
            @Override // bz.aq.a
            public final void a(int i) {
                WithdrawRecordActivity.v(this.a, i);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.af.w().observe(this, new Observer() { // from class: bu.bk
            public final void onChanged(Object obj) {
                WithdrawRecordActivity.p(this.a, (ArrayList) obj);
            }
        });
        this.af.u().observe(this, new Observer() { // from class: bu.bl
            public final void onChanged(Object obj) {
                WithdrawRecordActivity.q(this.a, (x0.am) obj);
            }
        });
    }
}
