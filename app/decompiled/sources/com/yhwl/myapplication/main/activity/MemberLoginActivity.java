package com.yhwl.myapplication.main.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import ao.c;
import ao.d;
import ao.f;
import ao.i;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.main.activity.MemberLoginActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.Objects;
import java.util.function.Predicate;
import n0.e;
import q0.j;
import u0.t;
import x0.ae;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/mobile/oldlogin")
public class MemberLoginActivity extends BaseActivity {
    public bt.b T;
    public AppCompatImageView L = null;
    public AppCompatEditText M = null;
    public AppCompatImageView N = null;
    public AppCompatEditText O = null;
    public AppCompatImageView P = null;
    public AppCompatTextView Q = null;
    public AppCompatTextView R = null;
    public String S = "";
    public av.b U = null;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Editable text = MemberLoginActivity.this.M.getText();
            Objects.requireNonNull(text);
            if (t.a(text.toString())) {
                MemberLoginActivity.this.N.setVisibility(8);
                MemberLoginActivity.this.M.setCompoundDrawablesRelativeWithIntrinsicBounds(App.get().getDrawables(d.j), null, null, null);
            } else {
                MemberLoginActivity.this.N.setVisibility(0);
                MemberLoginActivity.this.M.setCompoundDrawablesRelativeWithIntrinsicBounds(App.get().getDrawables(d.k), null, null, null);
            }
            MemberLoginActivity.this.aq();
        }
    }

    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Editable text = MemberLoginActivity.this.O.getText();
            Objects.requireNonNull(text);
            if (t.a(text.toString())) {
                MemberLoginActivity.this.P.setVisibility(8);
                MemberLoginActivity.this.O.setCompoundDrawablesRelativeWithIntrinsicBounds(App.get().getDrawables(d.l), null, null, null);
            } else {
                MemberLoginActivity.this.P.setVisibility(0);
                MemberLoginActivity.this.O.setCompoundDrawablesRelativeWithIntrinsicBounds(App.get().getDrawables(d.m), null, null, null);
            }
            MemberLoginActivity.this.aq();
        }
    }

    public static /* synthetic */ void aa(MemberLoginActivity memberLoginActivity, View view) {
        Editable text = memberLoginActivity.M.getText();
        Objects.requireNonNull(text);
        String string = text.toString();
        Editable text2 = memberLoginActivity.O.getText();
        Objects.requireNonNull(text2);
        String string2 = text2.toString();
        if (string.length() != 11) {
            j.c().f("手机号输入有误");
            return;
        }
        if (string2.length() < 6) {
            j.c().f("密码长度不能小于6");
            return;
        }
        memberLoginActivity.M.setEnabled(false);
        memberLoginActivity.N.setEnabled(false);
        memberLoginActivity.O.setEnabled(false);
        memberLoginActivity.P.setEnabled(false);
        memberLoginActivity.Q.setEnabled(false);
        memberLoginActivity.Q.setText(i.i);
        memberLoginActivity.Q.setTextColor(App.get().getColors(c.m));
        memberLoginActivity.as(string, string2);
    }

    public static /* synthetic */ boolean p(x0.t tVar) {
        return tVar.a().intValue() == 13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(MemberLoginActivity memberLoginActivity, e eVar) {
        memberLoginActivity.getClass();
        j.c().f(eVar.b());
        if (eVar.b().contains("未注册")) {
            memberLoginActivity.finish();
        } else {
            memberLoginActivity.aw();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(MemberLoginActivity memberLoginActivity, ae aeVar) {
        memberLoginActivity.getClass();
        w0.a.q().al(memberLoginActivity.S);
        q0.i.a().d("loginmobile", memberLoginActivity.S);
        q0.i.a().d("isLogin", SdkVersion.MINI_VERSION);
        App.get().setUserinfoBean(aeVar);
        App.get().setLogin(true);
        q0.i.a().d("ispId", aeVar.k() + "");
        q0.i.a().d("accId", aeVar.b() + "");
        LiveEventBus.get("login_wx").post(Boolean.TRUE);
        memberLoginActivity.T.f(aeVar.k(), aeVar.b(), 1, 13, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: ar.r
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return MemberLoginActivity.p((x0.t) obj);
            }
        }).findFirst().get().b());
        memberLoginActivity.finish();
    }

    public final void aq() {
        if (this.N.getVisibility() != 0 || this.P.getVisibility() != 0) {
            this.Q.setEnabled(false);
            return;
        }
        this.Q.setEnabled(true);
        this.Q.setTextColor(App.get().getColors(c.o));
        this.Q.setText(i.e);
    }

    public final void ar() {
        String strB = q0.i.a().b("loginmobile");
        if (t.a(strB)) {
            return;
        }
        this.M.setText(strB);
        this.M.setSelection(strB.length());
    }

    public void as(String str, String str2) {
        this.S = str;
        w0.a.q().al(this.S);
        this.U.r(str, str2);
    }

    public final void aw() {
        AppCompatEditText appCompatEditText = this.M;
        if (appCompatEditText != null) {
            appCompatEditText.setEnabled(true);
        }
        AppCompatImageView appCompatImageView = this.N;
        if (appCompatImageView != null) {
            appCompatImageView.setEnabled(true);
        }
        AppCompatEditText appCompatEditText2 = this.O;
        if (appCompatEditText2 != null) {
            appCompatEditText2.setEnabled(true);
        }
        AppCompatImageView appCompatImageView2 = this.P;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setEnabled(true);
        }
        AppCompatTextView appCompatTextView = this.Q;
        if (appCompatTextView != null) {
            appCompatTextView.setEnabled(true);
            this.Q.setText(i.e);
            this.Q.setTextColor(App.get().getColors(c.o));
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        s(ao.e.L0);
        this.U = j(av.b.class);
        this.T = j(bt.b.class);
        aq();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.i);
        this.L = findViewById(ao.e.ai);
        this.M = findViewById(ao.e.u3);
        this.N = findViewById(ao.e.t3);
        this.O = findViewById(ao.e.f69v0);
        this.P = findViewById(ao.e.f68u0);
        this.Q = findViewById(ao.e.f58h0);
        this.R = findViewById(ao.e.f30ax);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.L.setOnClickListener(new View.OnClickListener() { // from class: ar.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.t(true);
            }
        });
        this.M.addTextChangedListener(new a());
        this.N.setOnClickListener(new View.OnClickListener() { // from class: ar.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.M.setText("");
            }
        });
        this.O.addTextChangedListener(new b());
        this.P.setOnClickListener(new View.OnClickListener() { // from class: ar.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.O.setText("");
            }
        });
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: ar.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MemberLoginActivity.aa(this.b, view);
            }
        });
        this.R.setOnClickListener(new View.OnClickListener() { // from class: ar.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                App.get().start("/member/find/pass");
            }
        });
        ar();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.U.m().observe(this, new Observer() { // from class: ar.p
            public final void onChanged(Object obj) {
                MemberLoginActivity.y(this.a, (x0.ae) obj);
            }
        });
        this.U.a().observe(this, new Observer() { // from class: ar.q
            public final void onChanged(Object obj) {
                MemberLoginActivity.q(this.a, (n0.e) obj);
            }
        });
    }
}
