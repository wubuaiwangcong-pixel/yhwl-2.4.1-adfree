package com.yhwl.myapplication.main.activity;

import androidx.appcompat.widget.AppCompatTextView;
import ao.e;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import u0.g;
import u0.t;
import x0.h;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/orderdetail")
public class DeviceOrderDetailActivity extends BaseActivity {
    public String ab = "";
    public AppCompatTextView ac;
    public AppCompatTextView ae;
    public AppCompatTextView af;
    public AppCompatTextView ag;
    public AppCompatTextView ah;
    public AppCompatTextView ai;
    public AppCompatTextView aj;
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f294al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f295am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f296an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public h f297ao;

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        h hVar = t.a(this.ab) ? new h() : (h) g.d(this.ab, h.class);
        this.f297ao = hVar;
        this.ac.setText(hVar.a());
        this.ae.setText(this.f297ao.b());
        this.af.setText(this.f297ao.e());
        this.ag.setText(this.f297ao.d());
        this.ah.setText(this.f297ao.j());
        this.ai.setText(this.f297ao.h());
        this.aj.setText(this.f297ao.g());
        this.ak.setText(this.f297ao.f());
        this.f294al.setText(this.f297ao.k());
        this.f295am.setText(this.f297ao.i());
        this.f296an.setText(this.f297ao.c());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.e);
        this.ac = findViewById(e.g1);
        this.ae = findViewById(e.M2);
        this.af = findViewById(e.R1);
        this.ag = findViewById(e.Q1);
        this.ah = findViewById(e.n2);
        this.ai = findViewById(e.m2);
        this.aj = findViewById(e.n3);
        this.ak = findViewById(e.h3);
        this.f294al = findViewById(e.q3);
        this.f295am = findViewById(e.X2);
        this.f296an = findViewById(e.y1);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }
}
