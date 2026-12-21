package com.yhwl.myapplication.main.activity;

import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.e;
import b0.f;
import bz.z;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.main.activity.SettingActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import q0.j;
import u0.m;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/mine/setting")
public class SettingActivity extends BaseActivity {
    public RecyclerView ab;
    public ArrayList ac;
    public z ae;
    public f af;

    public class a implements m.b {
        public a() {
        }

        @Override // u0.m.b
        public void onCancel() {
        }

        @Override // u0.m.b
        public void onSuccess(String str) {
            SettingActivity.this.af.t(App.get().getUserinfoBean().h(), q0.a.c().b(str));
        }
    }

    public SettingActivity() {
        ArrayList arrayList = new ArrayList();
        this.ac = arrayList;
        this.ae = new z(arrayList);
        this.af = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void p(final SettingActivity settingActivity, int i) {
        settingActivity.getClass();
        if (i == 0) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/protocol.html");
            return;
        }
        if (i == 1) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/privacy.html");
            return;
        }
        if (i == 2) {
            m.j(settingActivity, settingActivity.new a(), Boolean.TRUE);
            return;
        }
        if (i == 3) {
            j.c().f("当前版本：version 2.4.1");
        } else if (i == 4) {
            u0.a.o(settingActivity);
        } else if (i == 5) {
            u0.a.k(settingActivity, new Runnable() { // from class: bu.bc
                @Override // java.lang.Runnable
                public final void run() {
                    this.b.aa();
                }
            });
        }
    }

    public void aa() {
        j.c().f("请通过客服中心找到管理员联系方式，联系注销");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.af = j(f.class);
        this.ac.add("用户协议");
        this.ac.add("隐私政策");
        if (App.get().isLogin()) {
            this.ac.add("修改密码");
            this.ac.add("版本检查");
            this.ac.add("退出登录");
            this.ac.add("注销用户");
        }
        App.get().setRecyclerView(this.ab, this.ae);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ab.setLayoutManager(linearLayoutManager);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.ab);
        this.ab = findViewById(e.F0);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ae.e(new z.a() { // from class: bu.ba
            @Override // bz.z.a
            public final void a(int i) {
                SettingActivity.p(this.a, i);
            }
        });
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.af.y().observe(this, new Observer() { // from class: bu.bb
            public final void onChanged(Object obj) {
                q0.j.c().f(((x0.am) obj).b());
            }
        });
    }
}
