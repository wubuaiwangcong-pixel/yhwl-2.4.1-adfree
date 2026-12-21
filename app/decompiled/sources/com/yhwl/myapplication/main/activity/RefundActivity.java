package com.yhwl.myapplication.main.activity;

import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Observer;
import ao.f;
import b0.e;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.main.activity.RefundActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import q0.j;
import u0.g;
import u0.t;
import x0.ae;
import x0.am;
import x0.w;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/refund/func")
public class RefundActivity extends BaseActivity {
    public LinearLayoutCompat ab;
    public AppCompatTextView ac;
    public AppCompatTextView ae;
    public AppCompatTextView af;
    public AppCompatButton ag;
    public LinearLayoutCompat ah;
    public AppCompatTextView ai;
    public AppCompatTextView aj;
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatButton f309al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatEditText f310am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public e f311an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public w f312ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public ae f313ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public String f314aq = "";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RefundActivity.this.f313ap.d().intValue() + RefundActivity.this.f313ap.i().intValue() < 10) {
                j.c().f("当前退款金额小于0.01元，不能提交退款申请");
            } else if (RefundActivity.this.f310am.getText().toString().length() == 0) {
                j.c().f("退款原因不能为空");
            } else {
                final RefundActivity refundActivity = RefundActivity.this;
                u0.a.f(refundActivity, "申请退款，会锁定账户且不能进行消费使用，赠送金额也将失效，是否确认进行退款;申请退款过程中如需要继续使用可去申请界面取消退款，取消后自动解锁", new Runnable() { // from class: bu.as
                    @Override // java.lang.Runnable
                    public final void run() {
                        refundActivity.z();
                    }
                });
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RefundActivity refundActivity = RefundActivity.this;
            refundActivity.f311an.e(refundActivity.f312ao.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void p(RefundActivity refundActivity, am amVar) {
        refundActivity.getClass();
        if (amVar.a().intValue() != 0) {
            j.c().f(amVar.b().isEmpty() ? amVar.c() : amVar.b());
        } else {
            j.c().f("申请退款成功");
            refundActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(RefundActivity refundActivity, am amVar) {
        refundActivity.getClass();
        if (amVar.a().intValue() != 0) {
            j.c().f(amVar.b().isEmpty() ? amVar.c() : amVar.b());
        } else {
            j.c().f("取消退款成功");
            refundActivity.finish();
        }
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        r();
        this.f312ao = t.a(this.f314aq) ? null : (w) g.d(this.f314aq, w.class);
        this.f313ap = App.get().getUserinfoBean();
        this.f311an = j(e.class);
        if (this.f312ao != null) {
            this.ab.setVisibility(8);
            this.ah.setVisibility(0);
            this.ai.setText("申请退款时间:" + this.f312ao.a());
            this.aj.setText("申请退款状态:" + this.f312ao.c());
            this.ak.setText("申请退款金额:" + this.f312ao.b() + "元");
            return;
        }
        this.ab.setVisibility(0);
        this.ah.setVisibility(8);
        AppCompatTextView appCompatTextView = this.ac;
        StringBuilder sb = new StringBuilder();
        sb.append("退款金额： ");
        BigDecimal bigDecimal = new BigDecimal(this.f313ap.d().toString());
        BigDecimal bigDecimal2 = new BigDecimal("1000");
        RoundingMode roundingMode = RoundingMode.DOWN;
        sb.append(bigDecimal.divide(bigDecimal2, 2, roundingMode));
        sb.append("元");
        appCompatTextView.setText(sb.toString());
        this.ae.setText(String.format("工本费" + new BigDecimal(this.f313ap.i().toString()).divide(new BigDecimal("1000"), 2, roundingMode) + "元   可退余额：" + new BigDecimal(String.valueOf(this.f313ap.d().intValue() + this.f313ap.i().intValue())).divide(new BigDecimal("1000"), 2, roundingMode), new Object[0]));
        AppCompatTextView appCompatTextView2 = this.af;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("手机号： ");
        sb2.append(this.f313ap.h());
        appCompatTextView2.setText(sb2.toString());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.v);
        this.ab = findViewById(ao.e.e0);
        this.ac = findViewById(ao.e.L2);
        this.ae = findViewById(ao.e.e2);
        this.af = findViewById(ao.e.B2);
        this.ag = findViewById(ao.e.x);
        this.ah = findViewById(ao.e.N);
        this.ai = findViewById(ao.e.x1);
        this.aj = findViewById(ao.e.w1);
        this.ak = findViewById(ao.e.v1);
        this.f309al = findViewById(ao.e.o);
        this.f310am = findViewById(ao.e.f73z0);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ag.setOnClickListener(new a());
        this.f309al.setOnClickListener(new b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f311an.i().observe(this, new Observer() { // from class: bu.aq
            public final void onChanged(Object obj) {
                RefundActivity.p(this.a, (x0.am) obj);
            }
        });
        this.f311an.g().observe(this, new Observer() { // from class: bu.ar
            public final void onChanged(Object obj) {
                RefundActivity.q(this.a, (x0.am) obj);
            }
        });
    }

    public void z() {
        this.f311an.f(this.f313ap.d().intValue(), this.f310am.getText().toString());
    }
}
