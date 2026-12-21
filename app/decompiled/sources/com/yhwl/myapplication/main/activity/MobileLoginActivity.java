package com.yhwl.myapplication.main.activity;

import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.CheckBox;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import ao.f;
import ao.i;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.main.activity.MobileLoginActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import n0.e;
import q0.j;
import u0.t;
import x0.ae;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/member/login")
public class MobileLoginActivity extends BaseActivity {
    public CheckBox S;
    public bt.b X;
    public AppCompatImageView L = null;
    public AppCompatEditText M = null;
    public AppCompatImageView N = null;
    public AppCompatEditText O = null;
    public AppCompatTextView P = null;
    public AppCompatTextView Q = null;
    public AppCompatTextView R = null;
    public AppCompatTextView T = null;
    public AppCompatTextView U = null;
    public String V = "";
    public av.b W = null;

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
            Editable text = MobileLoginActivity.this.M.getText();
            Objects.requireNonNull(text);
            if (t.a(text.toString())) {
                MobileLoginActivity.this.N.setVisibility(8);
                MobileLoginActivity.this.M.setCompoundDrawablesRelativeWithIntrinsicBounds(App.get().getDrawables(ao.d.j), null, null, null);
            } else {
                MobileLoginActivity.this.N.setVisibility(0);
                MobileLoginActivity.this.M.setCompoundDrawablesRelativeWithIntrinsicBounds(App.get().getDrawables(ao.d.k), null, null, null);
            }
            MobileLoginActivity.this.aq();
        }
    }

    public class b extends ClickableSpan {
        public b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/protocol.html");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#176fed"));
            textPaint.setUnderlineText(false);
        }
    }

    public class c extends ClickableSpan {
        public c() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            App.get().start("/web/show", "data_url", "https://yhiot.szyhznkj.net/IOTPlatform/static/xcxhelp/privacy.html");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#176fed"));
            textPaint.setUnderlineText(false);
        }
    }

    public class d extends s0.a {
        public int a;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, long j2, int i) {
            super(j, j2);
            this.c = i;
            this.a = i;
        }

        @Override // s0.a, android.os.CountDownTimer
        public void onFinish() {
            super.onFinish();
            MobileLoginActivity.this.P.setEnabled(true);
            MobileLoginActivity.this.P.setText("获取验证码");
            MobileLoginActivity.this.P.setTextColor(App.get().getColors(ao.c.a));
        }

        @Override // s0.a, android.os.CountDownTimer
        public void onTick(long j) {
            super.onTick(j);
            this.a--;
            MobileLoginActivity.this.P.setText(this.a + " S");
            MobileLoginActivity.this.P.setTextColor(App.get().getColors(ao.c.m));
        }
    }

    public static /* synthetic */ boolean aa(x0.t tVar) {
        return tVar.a().intValue() == 13;
    }

    public static /* synthetic */ void ab(MobileLoginActivity mobileLoginActivity, String str) {
        mobileLoginActivity.getClass();
        mobileLoginActivity.new d(60000L, 1000L, 60).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ac(MobileLoginActivity mobileLoginActivity, Boolean bool) {
        mobileLoginActivity.getClass();
        if (bool.booleanValue()) {
            mobileLoginActivity.finish();
        } else {
            j.c().f("微信登录失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aq() {
        if (this.N.getVisibility() != 0) {
            this.Q.setEnabled(false);
            return;
        }
        this.Q.setEnabled(true);
        this.Q.setTextColor(App.get().getColors(ao.c.o));
        this.Q.setText(i.e);
    }

    private void ar() {
        String strB = q0.i.a().b("loginmobile");
        if (t.a(strB)) {
            return;
        }
        this.M.setText(strB);
        this.M.setSelection(strB.length());
    }

    private void as(String str, String str2) {
        this.V = str;
        w0.a.q().al(this.V);
        this.W.s(str, str2);
    }

    private void aw() {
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
        AppCompatTextView appCompatTextView = this.P;
        if (appCompatTextView != null) {
            appCompatTextView.setEnabled(true);
        }
        AppCompatTextView appCompatTextView2 = this.Q;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setEnabled(true);
            this.Q.setText(i.e);
            this.Q.setTextColor(App.get().getColors(ao.c.o));
        }
    }

    public static /* synthetic */ void p(MobileLoginActivity mobileLoginActivity, View view) {
        Editable text = mobileLoginActivity.M.getText();
        Objects.requireNonNull(text);
        String string = text.toString();
        if (!Pattern.compile("^((13[0-9])|(14[0-9])|(15[0-9])|(16[0-9])|(17[0-9])|(18[0-9])|(19[0-9]))\\d{8}$").matcher(string).matches()) {
            j.c().e(i.j);
            return;
        }
        mobileLoginActivity.V = string;
        mobileLoginActivity.P.setEnabled(false);
        mobileLoginActivity.P.setText(i.b);
        w0.a.q().al(mobileLoginActivity.V);
        mobileLoginActivity.W.t(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(MobileLoginActivity mobileLoginActivity, ae aeVar) {
        mobileLoginActivity.getClass();
        w0.a.q().al(mobileLoginActivity.V);
        q0.i.a().d("loginmobile", mobileLoginActivity.V);
        q0.i.a().d("isLogin", SdkVersion.MINI_VERSION);
        App.get().setUserinfoBean(aeVar);
        App.get().setLogin(true);
        q0.i.a().d("ispId", aeVar.k() + "");
        q0.i.a().d("accId", aeVar.b() + "");
        LiveEventBus.get("login_wx").post(Boolean.TRUE);
        mobileLoginActivity.X.f(aeVar.k(), aeVar.b(), 1, 13, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: ar.v
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return MobileLoginActivity.aa((x0.t) obj);
            }
        }).findFirst().get().b());
        mobileLoginActivity.finish();
    }

    public static /* synthetic */ void v(MobileLoginActivity mobileLoginActivity, e eVar) {
        mobileLoginActivity.getClass();
        j.c().f(eVar.b());
        mobileLoginActivity.aw();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void x(MobileLoginActivity mobileLoginActivity, Boolean bool) {
        mobileLoginActivity.getClass();
        if (bool.booleanValue()) {
            mobileLoginActivity.finish();
        }
    }

    public static /* synthetic */ void z(MobileLoginActivity mobileLoginActivity, View view) {
        if (!mobileLoginActivity.S.isChecked()) {
            j.c().f("请阅读并勾选同意协议");
            return;
        }
        Editable text = mobileLoginActivity.M.getText();
        Objects.requireNonNull(text);
        String string = text.toString();
        Editable text2 = mobileLoginActivity.O.getText();
        Objects.requireNonNull(text2);
        String string2 = text2.toString();
        if (string.length() != 11) {
            j.c().f("手机号输入有误");
            return;
        }
        if (string2.length() < 4) {
            j.c().f("验证码输入有误");
            return;
        }
        mobileLoginActivity.M.setEnabled(false);
        mobileLoginActivity.N.setEnabled(false);
        mobileLoginActivity.O.setEnabled(false);
        mobileLoginActivity.P.setEnabled(false);
        mobileLoginActivity.Q.setEnabled(false);
        mobileLoginActivity.Q.setText(i.i);
        mobileLoginActivity.Q.setTextColor(App.get().getColors(ao.c.m));
        mobileLoginActivity.as(string, string2);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        s(ao.e.L0);
        this.W = j(av.b.class);
        this.X = j(bt.b.class);
        aq();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.k);
        this.L = findViewById(ao.e.ai);
        this.M = findViewById(ao.e.u3);
        this.N = findViewById(ao.e.t3);
        this.Q = findViewById(ao.e.f58h0);
        this.U = findViewById(ao.e.z3);
        this.O = findViewById(ao.e.ac);
        this.P = findViewById(ao.e.ad);
        this.S = (CheckBox) findViewById(ao.e.ah);
        this.T = findViewById(ao.e.V2);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.L.setOnClickListener(new View.OnClickListener() { // from class: ar.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.t(true);
            }
        });
        this.M.addTextChangedListener(new a());
        this.N.setOnClickListener(new View.OnClickListener() { // from class: ar.aa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.M.setText("");
            }
        });
        this.P.setOnClickListener(new View.OnClickListener() { // from class: ar.ab
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobileLoginActivity.p(this.b, view);
            }
        });
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: ar.ac
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MobileLoginActivity.z(this.b, view);
            }
        });
        this.U.setOnClickListener(new View.OnClickListener() { // from class: ar.ad
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                App.get().startPasswordLogin();
            }
        });
        LiveEventBus.get("login_wx", Boolean.TYPE).observe(this, new Observer() { // from class: ar.ae
            public final void onChanged(Object obj) {
                MobileLoginActivity.ac(this.a, (Boolean) obj);
            }
        });
        SpannableString spannableString = new SpannableString("并代表你同意服务协议和隐私政策");
        b bVar = new b();
        c cVar = new c();
        spannableString.setSpan(bVar, 6, 10, 33);
        spannableString.setSpan(cVar, 11, 15, 33);
        this.T.setText(spannableString);
        this.T.setMovementMethod(LinkMovementMethod.getInstance());
        ar();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.W.o().observe(this, new Observer() { // from class: ar.u
            public final void onChanged(Object obj) {
                MobileLoginActivity.ab(this.a, (String) obj);
            }
        });
        this.W.n().observe(this, new Observer() { // from class: ar.w
            public final void onChanged(Object obj) {
                MobileLoginActivity.q(this.a, (x0.ae) obj);
            }
        });
        this.W.a().observe(this, new Observer() { // from class: ar.x
            public final void onChanged(Object obj) {
                MobileLoginActivity.v(this.a, (n0.e) obj);
            }
        });
        LiveEventBus.get("login_wx", Boolean.TYPE).observe(this, new Observer() { // from class: ar.y
            public final void onChanged(Object obj) {
                MobileLoginActivity.x(this.a, (Boolean) obj);
            }
        });
    }
}
