package com.yhwl.myapplication.main.activity;

import androidx.appcompat.widget.AppCompatTextView;
import ao.e;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import u0.g;
import u0.t;
import x0.q;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/service/noticedetail")
public class NoticeDetailActivity extends BaseActivity {
    public AppCompatTextView ab;
    public AppCompatTextView ac;
    public AppCompatTextView ae;
    public String af = "";

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        q qVar = t.a(this.af) ? new q() : (q) g.d(this.af, q.class);
        this.ab.setText(qVar.c());
        this.ac.setText(qVar.b());
        this.ae.setText(qVar.a().replace("<br>", UMCustomLogInfoBuilder.LINE_SEP));
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.m);
        this.ab = findViewById(e.f3);
        this.ac = findViewById(e.d3);
        this.ae = findViewById(e.C1);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }
}
