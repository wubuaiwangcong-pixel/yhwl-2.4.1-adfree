package com.yhwl.myapplication.main.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import ao.e;
import b0.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.main.activity.MemberUserInfoActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q0.j;
import x0.ae;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/member/user/info")
public class MemberUserInfoActivity extends BaseActivity {
    public ImageView L;
    public TextView M;
    public TextView N;
    public TextView O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public TextView S;
    public f T = null;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MemberUserInfoActivity.this.finish();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j.c().f("编辑信息功能待实现");
        }
    }

    public static /* synthetic */ void p(MemberUserInfoActivity memberUserInfoActivity, ae aeVar) {
        memberUserInfoActivity.getClass();
        double dIntValue = ((double) aeVar.q().intValue()) / 100.0d;
        TextView textView = memberUserInfoActivity.S;
        if (textView != null) {
            textView.setText("¥" + String.format("%.2f", Double.valueOf(dIntValue)));
        }
    }

    public static /* synthetic */ void q(MemberUserInfoActivity memberUserInfoActivity, Boolean bool) {
        memberUserInfoActivity.getClass();
        if (bool.booleanValue()) {
            memberUserInfoActivity.w();
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        f fVarJ = j(f.class);
        this.T = fVarJ;
        fVarJ.ab();
        w();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.j);
        this.L = (ImageView) findViewById(e.f72y0);
        this.M = (TextView) findViewById(e.l3);
        this.N = (TextView) findViewById(e.j3);
        this.O = (TextView) findViewById(e.B2);
        this.P = (TextView) findViewById(e.s1);
        this.Q = (TextView) findViewById(e.Z1);
        this.R = (TextView) findViewById(e.F1);
        this.S = (TextView) findViewById(e.c2);
        findViewById(e.n).setOnClickListener(new a());
        findViewById(e.s).setOnClickListener(new b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        LiveEventBus.get("balance_updated", Boolean.TYPE).observe(this, new Observer() { // from class: ar.s
            public final void onChanged(Object obj) {
                MemberUserInfoActivity.q(this.a, (Boolean) obj);
            }
        });
        this.T.ac().observe(this, new Observer() { // from class: ar.t
            public final void onChanged(Object obj) {
                MemberUserInfoActivity.p(this.a, (x0.ae) obj);
            }
        });
    }

    public final String v(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        Matcher matcher = Pattern.compile("1[3-9]\\d{9}").matcher(str);
        return matcher.find() ? matcher.group() : str;
    }

    public final void w() {
        ae userinfoBean = App.get().getUserinfoBean();
        if (userinfoBean != null) {
            this.M.setText(userinfoBean.e());
            this.O.setText(v(userinfoBean.h()));
            this.N.setText("用户编号: " + userinfoBean.b());
            try {
                this.P.setText(new BigDecimal(userinfoBean.d().toString()).divide(new BigDecimal("1000"), 3, RoundingMode.HALF_UP).toPlainString());
            } catch (NumberFormatException unused) {
                this.P.setText("0.00");
            }
            try {
                this.Q.setText(new BigDecimal(userinfoBean.c().toString()).divide(new BigDecimal("1000"), 2, RoundingMode.HALF_UP).toPlainString());
            } catch (NumberFormatException unused2) {
                this.Q.setText("0.00");
            }
            try {
                this.R.setText(new BigDecimal(userinfoBean.i().toString()).divide(new BigDecimal("1000"), 2, RoundingMode.HALF_UP).toPlainString());
            } catch (NumberFormatException unused3) {
                this.R.setText("0.00");
            }
        }
    }
}
