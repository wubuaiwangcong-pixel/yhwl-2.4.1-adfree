package com.yhwl.myapplication.main.activity;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.e;
import ao.f;
import bz.z;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/service")
public class ServiceActivity extends BaseActivity {
    public RecyclerView ab;
    public ArrayList ac;
    public z ae;
    public RelativeLayout af;
    public RelativeLayout ag;
    public RelativeLayout ah;
    public RelativeLayout ai;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/service/complaint");
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/appcaozuo.html");
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/service/report");
        }
    }

    public ServiceActivity() {
        ArrayList arrayList = new ArrayList();
        this.ac = arrayList;
        this.ae = new z(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.ac.add("账户拒绝操作");
        this.ac.add("扫设备时总提示请打开蓝牙");
        this.ac.add("账户余额如何退款");
        this.ac.add("圈存机领款问题");
        this.ac.add("支付金额后不出热水[洗澡设备]");
        this.ac.add("支付金额后不出水【喝水设备]");
        this.ac.add("结束用水后剩余金额未退");
        this.ac.add("使用中设备断电了");
        this.ac.add("水卡丢失挂失解绑");
        this.ac.add("扫码设备搜索超时提示打开定位");
        App.get().setRecyclerView(this.ab, this.ae);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ab.setLayoutManager(linearLayoutManager);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.aa);
        this.ab = findViewById(e.F0);
        this.af = (RelativeLayout) findViewById(e.i);
        this.ag = (RelativeLayout) findViewById(e.m);
        this.ah = (RelativeLayout) findViewById(e.k);
        this.ai = (RelativeLayout) findViewById(e.l);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.af.setOnClickListener(new a());
        this.ag.setOnClickListener(new b());
        this.ah.setOnClickListener(new c());
        this.ai.setOnClickListener(new d());
        this.ae.e(new z.a() { // from class: bu.az
            @Override // bz.z.a
            public final void a(int i) {
                App.get().start("/device/problem", "data_id", "" + i);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }
}
