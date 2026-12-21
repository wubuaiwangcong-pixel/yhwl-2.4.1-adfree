package com.yhwl.myapplication.main.activity;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.main.activity.BindCardActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import com.yhwl.scan.OnScanCancelListener;
import com.yhwl.scan.OnScanSuccessListener;
import com.yhwl.scan.ScanStarter;
import java.util.ArrayList;
import q0.j;
import x0.ae;
import x0.am;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/user/bindcard")
public class BindCardActivity extends BaseActivity {
    public char[] ab = {'A', 'B', 'C', 'D', 'E', 'F', 'a', 'b', 'c', 'd', 'e', 'f', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    public RecyclerView ac;
    public ArrayList ae;
    public bz.b af;
    public AppCompatTextView ag;
    public AppCompatImageView ah;
    public AppCompatEditText ai;
    public AppCompatTextView aj;
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f273al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f274am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f275an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public LinearLayoutCompat f276ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public LinearLayoutCompat f277ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public LinearLayoutCompat f278aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public b0.f f279ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public String f280as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public int f281at;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public boolean f282av;

    public class a implements InputFilter {
        public a() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            while (i < i2) {
                if (TextUtils.indexOf(new String(BindCardActivity.this.ab), charSequence.charAt(i)) < 0) {
                    return "";
                }
                i++;
            }
            return null;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().isWechatAuth()) {
                App.get().start("/member/recharge");
            } else {
                App.get().showAuthDialog(BindCardActivity.this);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BindCardActivity.this.aj.setBackgroundResource(ao.d.t);
            BindCardActivity.this.ak.setBackgroundResource(ao.d.u);
            BindCardActivity.this.f276ao.setVisibility(0);
            BindCardActivity.this.f277ap.setVisibility(8);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BindCardActivity.this.aj.setBackgroundResource(ao.d.s);
            BindCardActivity.this.ak.setBackgroundResource(ao.d.v);
            BindCardActivity.this.f276ao.setVisibility(8);
            BindCardActivity.this.f277ap.setVisibility(0);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BindCardActivity.this.am();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string = BindCardActivity.this.ai.getText().toString();
            if (string.length() == 0) {
                j.c().f("卡号不能为空");
            } else if (BindCardActivity.this.ai(string) && string.length() == 8) {
                BindCardActivity.this.af(string, 1);
            } else {
                j.c().f("卡号不正确，必须是8位的数字+字母");
            }
        }
    }

    public class g implements OnScanCancelListener {
        public g() {
        }

        @Override // com.yhwl.scan.OnScanCancelListener
        public void onCancel() {
            Log.d("MainHomeFragment", "Scan cancelled");
        }
    }

    public class h implements OnScanSuccessListener {
        public h() {
        }

        @Override // com.yhwl.scan.OnScanSuccessListener
        public void onSuccess(String str) {
            if (!str.equals("") && BindCardActivity.this.ai(str) && str.length() == 8) {
                BindCardActivity.this.af(str, 1);
            } else {
                j.c().f("请扫码正确的二维码");
            }
        }
    }

    public BindCardActivity() {
        ArrayList arrayList = new ArrayList();
        this.ae = arrayList;
        this.af = new bz.b(arrayList);
        this.f279ar = null;
        this.f280as = "";
        this.f281at = 1;
        this.f282av = true;
    }

    public static /* synthetic */ void p(BindCardActivity bindCardActivity, int i) {
        x0.f fVar = (x0.f) bindCardActivity.ae.get(i);
        bindCardActivity.f281at = 0;
        bindCardActivity.af(fVar.a(), 0);
    }

    public static /* synthetic */ void q(BindCardActivity bindCardActivity, am amVar) {
        bindCardActivity.getClass();
        if (amVar.a().intValue() != 0) {
            j.c().f(amVar.b());
            return;
        }
        if (bindCardActivity.f281at == 1) {
            j.c().f("卡绑定成功");
            x0.f fVar = new x0.f();
            fVar.b(bindCardActivity.f280as);
            bindCardActivity.ae.add(fVar);
        } else {
            for (int i = 0; i < bindCardActivity.ae.size(); i++) {
                if (((x0.f) bindCardActivity.ae.get(i)).a().equals(bindCardActivity.f280as)) {
                    bindCardActivity.ae.remove(i);
                    break;
                }
            }
            j.c().f("解除绑定成功");
        }
        bindCardActivity.af.notifyDataSetChanged();
        bindCardActivity.ag();
    }

    public void af(String str, int i) {
        this.f280as = str;
        this.f281at = i;
        this.f279ar.q(i, str);
    }

    public void ag() {
        if (this.ae.size() <= 0) {
            this.f274am.setVisibility(0);
            this.f278aq.setVisibility(0);
            this.f276ao.setVisibility(0);
            this.f277ap.setVisibility(8);
            return;
        }
        this.f274am.setVisibility(8);
        if (this.ae.size() >= 3) {
            this.f278aq.setVisibility(8);
            this.f276ao.setVisibility(8);
            this.f277ap.setVisibility(8);
        } else {
            this.f278aq.setVisibility(0);
            this.f276ao.setVisibility(0);
            this.f277ap.setVisibility(8);
        }
    }

    public boolean ai(String str) {
        return str.matches("[a-fA-F0-9]+");
    }

    public final void am() {
        ScanStarter.with(this).onSuccess(new h()).onCancel(new g()).open();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.f279ar = j(b0.f.class);
        ae userinfoBean = App.get().getUserinfoBean();
        double d2 = Double.parseDouble(userinfoBean.d() + "") / 1000.0d;
        this.f273al.setText("现金余额：¥" + d2);
        if (userinfoBean.n() != null && userinfoBean.n().length() > 0) {
            x0.f fVar = new x0.f();
            fVar.b(userinfoBean.n());
            this.ae.add(fVar);
        }
        if (userinfoBean.o() != null && userinfoBean.o().length() > 0) {
            x0.f fVar2 = new x0.f();
            fVar2.b(userinfoBean.o());
            this.ae.add(fVar2);
        }
        if (userinfoBean.p() != null && userinfoBean.p().length() > 0) {
            x0.f fVar3 = new x0.f();
            fVar3.b(userinfoBean.p());
            this.ae.add(fVar3);
        }
        r();
        ag();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.a);
        this.f273al = findViewById(ao.e.l2);
        this.f274am = findViewById(ao.e.p2);
        this.f275an = findViewById(ao.e.J2);
        this.f276ao = findViewById(ao.e.f56f0);
        this.f277ap = findViewById(ao.e.Q);
        this.ag = findViewById(ao.e.u1);
        this.ah = findViewById(ao.e.f50bu);
        this.ai = findViewById(ao.e.af);
        this.aj = findViewById(ao.e.S2);
        this.ak = findViewById(ao.e.f2);
        this.f278aq = findViewById(ao.e.J);
        this.ac = findViewById(ao.e.A0);
        App.get().setRecyclerView(this.ac, this.af);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.ac.setLayoutManager(linearLayoutManager);
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.ai.setFilters(new InputFilter[]{new a(), new InputFilter.LengthFilter(8)});
        this.af.e(new bz.b.a() { // from class: bu.a
            @Override // bz.b.a
            public final void a(int i) {
                BindCardActivity.p(this.a, i);
            }
        });
        this.f275an.setOnClickListener(new b());
        this.aj.setOnClickListener(new c());
        this.ak.setOnClickListener(new d());
        this.ah.setOnClickListener(new e());
        this.ag.setOnClickListener(new f());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f279ar.x().observe(this, new Observer() { // from class: bu.b
            public final void onChanged(Object obj) {
                BindCardActivity.q(this.a, (x0.am) obj);
            }
        });
    }
}
