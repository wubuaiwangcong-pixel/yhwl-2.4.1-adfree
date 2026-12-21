package com.yhwl.myapplication.main.activity;

import androidx.appcompat.widget.AppCompatTextView;
import ao.e;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import x0.aa;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/service/complaint")
public class ComplaintActivity extends BaseActivity {
    public AppCompatTextView ab;
    public AppCompatTextView ac;

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        aa sysParaBean = App.get().getSysParaBean();
        this.ab.setText("投资商名称：" + sysParaBean.h());
        this.ac.setText("管理员电话：" + sysParaBean.c());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.d);
        this.ab = findViewById(e.g2);
        this.ac = findViewById(e.W2);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }
}
