package a0;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.SimpleAdapter;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.anythink.banner.api.ATBannerView;
import com.anythink.nativead.api.ATNativeAdView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.yhwl.myapplication.zcom.App;
import de.hdodenhof.circleimageview.CircleImageView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class as extends n0.f {

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public ATBannerView f15aw;
    public LinearLayoutCompat c;
    public LinearLayoutCompat d;
    public AppCompatImageView e;
    public AppCompatTextView f;
    public AppCompatTextView g;
    public AppCompatTextView h;
    public AppCompatTextView i;
    public AppCompatTextView j;
    public AppCompatTextView k;
    public View l;
    public AppCompatTextView m;
    public AppCompatTextView n;
    public AppCompatTextView o;
    public AppCompatButton p;
    public CircleImageView q;
    public GridView s;
    public SimpleAdapter t;
    public List u;
    public ATNativeAdView x;
    public x0.ak r = null;
    public b0.f v = null;
    public boolean w = false;
    public boolean y = false;
    public final r0.g z = new r0.g();
    public Boolean aa = Boolean.TRUE;

    public class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a0.as$a$a, reason: collision with other inner class name */
        public class RunnableC0000a implements Runnable {
            public RunnableC0000a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int iAbs = Math.abs(App.get().getUserinfoBean().d().intValue());
                if (iAbs % 1000 != 0) {
                    iAbs = ((iAbs + 9) / 10) * 10;
                }
                u0.n.a(App.get().getUserinfoBean(), new AppCompatButton(as.this.getContext()), String.valueOf(iAbs), as.this.getContext(), 1, 2);
            }
        }

        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if (i == 0) {
                if (!App.get().isLogin()) {
                    App.get().startMemberLogin();
                    return;
                }
                if (App.get().isGuest(as.this.getContext())) {
                    return;
                }
                if (App.get().getUserinfoBean().d().intValue() < 0) {
                    u0.a.g(as.this.getContext(), "您有一笔欠款未缴纳，现在去支付" + (((double) Math.abs(App.get().getUserinfoBean().d().intValue())) / 1000.0d) + "元", new RunnableC0000a());
                    return;
                }
                if (App.get().getUserinfoBean().g().intValue() == 2) {
                    LiveEventBus.get("login_auto").post(Boolean.TRUE);
                    return;
                } else if (App.get().getUserinfoBean().g().intValue() == 0) {
                    q0.j.c().f("账户已锁定，请与管理员联系");
                    return;
                } else {
                    if (App.get().isNeedDeposit(as.this.getActivity())) {
                        return;
                    }
                    App.get().start("/user/bindcard");
                    return;
                }
            }
            if (i == 1) {
                if (!App.get().isLogin()) {
                    App.get().startMemberLogin();
                    return;
                } else {
                    if (App.get().isGuest(as.this.getContext())) {
                        return;
                    }
                    App.get().start("/device/service");
                    return;
                }
            }
            if (i == 2) {
                if (!App.get().isLogin()) {
                    App.get().startMemberLogin();
                    return;
                } else {
                    if (App.get().isGuest(as.this.getContext())) {
                        return;
                    }
                    App.get().start("/device/queryrecord");
                    return;
                }
            }
            if (i == 3) {
                if (!App.get().isLogin()) {
                    App.get().startMemberLogin();
                } else if (App.get().isWechatAuth()) {
                    q0.j.c().f("账号已授权");
                } else {
                    App.get().start("/huawei/auth");
                }
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ x0.a b;

        public b(x0.a aVar) {
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().clickAdvJump(this.b, as.this.getActivity());
        }
    }

    public class c implements u0.m.b {
        public final /* synthetic */ x0.ae a;

        public c(x0.ae aeVar) {
            this.a = aeVar;
        }

        @Override // u0.m.b
        public void onCancel() {
            as.this.ap();
            System.exit(0);
        }

        @Override // u0.m.b
        public void onSuccess(String str) {
            as.this.v.t(this.a.h(), q0.a.c().b(str));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().isLogin()) {
                App.get().start("/member/user/info");
            } else {
                App.get().startMemberLogin();
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().startMemberLogin();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().isLogin()) {
                App.get().start("/user/withdraw");
            } else {
                App.get().startMemberLogin();
            }
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().isLogin()) {
                App.get().start("/task/mylist");
            } else {
                App.get().startMemberLogin();
            }
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().isLogin()) {
                App.get().start("/myorder/list");
            } else {
                App.get().startMemberLogin();
            }
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FragmentActivity activity = as.this.getActivity();
            final as asVar = as.this;
            u0.a.n(activity, "提示", "是否退出登录？", new Runnable() { // from class: a0.at
                @Override // java.lang.Runnable
                public final void run() {
                    asVar.ap();
                }
            });
        }
    }

    public class j implements u0.m.b {
        public j() {
        }

        @Override // u0.m.b
        public void onCancel() {
            as.this.ap();
            System.exit(0);
        }

        @Override // u0.m.b
        public void onSuccess(String str) {
            as.this.v.t(App.get().getUserinfoBean().h(), str);
        }
    }

    public class k implements ViewTreeObserver.OnGlobalLayoutListener {
        public k() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            as.this.x.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            as asVar = as.this;
            if (asVar.y) {
                return;
            }
            asVar.ao();
        }
    }

    public static /* synthetic */ void i(as asVar, n0.e eVar) {
        asVar.getClass();
        if (eVar.a() == -1 && eVar.b().equals("密码修改失败")) {
            q0.j.c().f("密码设置失败，请重试");
            u0.m.j(asVar.getContext(), asVar.new j(), Boolean.FALSE);
        }
    }

    public static /* synthetic */ void j(as asVar, View view) {
        asVar.getClass();
        if (App.get().isGuest(asVar.getContext())) {
            return;
        }
        if (!App.get().isWechatAuth()) {
            App.get().showAuthDialog(asVar.getActivity());
        } else {
            if (App.get().isNeedDeposit(asVar.getActivity())) {
                return;
            }
            App.get().start("/member/recharge");
        }
    }

    public static /* synthetic */ void k(as asVar, Boolean bool) {
        asVar.getClass();
        if (bool.booleanValue()) {
            asVar.v.ah();
        }
    }

    public static /* synthetic */ void l(as asVar, Boolean bool) {
        asVar.getClass();
        if (bool.booleanValue() && App.get().isLogin()) {
            asVar.ar(false);
        }
    }

    public static /* synthetic */ void m(View view) {
    }

    public static /* synthetic */ void o(as asVar, Boolean bool) {
        asVar.getClass();
        if (bool.booleanValue()) {
            asVar.ap();
        }
    }

    public static /* synthetic */ void r(as asVar, Boolean bool) {
        asVar.getClass();
        if (bool.booleanValue()) {
            asVar.v.ad();
        }
    }

    public static /* synthetic */ void t(as asVar, x0.ae aeVar) {
        asVar.getClass();
        App.get().setUserinfoBean(aeVar);
        asVar.i.setText(new BigDecimal(aeVar.a().toString()).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP).toPlainString());
        asVar.i.setTextColor(-16777216);
        asVar.i.setTextSize(2, 32.0f);
        asVar.i.setTypeface(Typeface.DEFAULT_BOLD);
        asVar.ar(true);
        asVar.w = false;
        LiveEventBus.get("get_userinfo_ok", Boolean.TYPE).post(Boolean.TRUE);
    }

    public static /* synthetic */ void u(as asVar, Boolean bool) {
        asVar.getClass();
        if (bool.booleanValue()) {
            asVar.r = App.get().getWxUserinfoBean();
            asVar.k.setVisibility(0);
            asVar.n.setVisibility(8);
            if (asVar.r != null) {
                q0.g.g().c(asVar.r.a(), asVar.q);
            }
            asVar.ar(false);
            asVar.v.ad();
            asVar.v.af();
        }
    }

    public void aa() {
        if (this.w) {
            return;
        }
        this.w = true;
        this.v.ah();
    }

    public final void ao() {
        this.z.aq(this.f15aw, null);
    }

    public final void ap() {
        q0.i.a().d("shared_member_key", "");
        App.get().setLogin(false);
        App.get().setUserinfoBean(null);
        App.get().clearUserCredentials();
        this.p.setVisibility(8);
        this.n.setVisibility(0);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        aq();
    }

    public final void aq() {
        this.l.setVisibility(0);
        this.g.setText("***");
        this.g.setTypeface(null);
        this.g.setTextSize(2, 16.0f);
        this.f.setText("***");
        this.f.setTextSize(2, 18.0f);
        this.f.setTypeface(null);
        this.f.setTextColor(getResources().getColor(ao.c.l));
        this.h.setText("赠送金额：***元  |  押金：***元");
        this.i.setText("***");
        this.i.setTextSize(2, 18.0f);
        this.i.setTypeface(null);
        this.i.setTextColor(getResources().getColor(ao.c.l));
        this.m.setVisibility(8);
        this.q.setImageResource(ao.g.ac);
    }

    public final void ar(boolean z) {
        x0.ae userinfoBean = App.get().getUserinfoBean();
        q0.h.a().c(userinfoBean.toString());
        if (userinfoBean.j().booleanValue() && !userinfoBean.h().isEmpty() && this.aa.booleanValue() && z) {
            Boolean bool = Boolean.FALSE;
            this.aa = bool;
            u0.m.j(getContext(), new c(userinfoBean), bool);
        }
        this.m.setVisibility(0);
        String strB = userinfoBean.b() + "";
        if (TextUtils.isEmpty(strB) || "null".equalsIgnoreCase(strB) || "0".equals(strB)) {
            strB = q0.i.a().b("third_user_accid");
        }
        if (TextUtils.isEmpty(strB) || "null".equalsIgnoreCase(strB) || "0".equals(strB)) {
            this.g.setText("***");
            this.g.setTypeface(null);
            this.f.setTextSize(2, 16.0f);
        } else {
            this.g.setText(strB);
            this.g.setTypeface(Typeface.DEFAULT_BOLD);
            this.f.setTextSize(2, 20.0f);
        }
        try {
            this.l.setVisibility(8);
            BigDecimal bigDecimal = new BigDecimal(userinfoBean.d().toString());
            BigDecimal bigDecimal2 = new BigDecimal("1000");
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            this.f.setText(bigDecimal.divide(bigDecimal2, 3, roundingMode).toPlainString());
            this.f.setTextColor(-16777216);
            this.f.setTextSize(2, 32.0f);
            this.f.setTypeface(Typeface.DEFAULT_BOLD);
            BigDecimal bigDecimalDivide = new BigDecimal(userinfoBean.c().toString()).divide(new BigDecimal("1000"), 2, roundingMode);
            BigDecimal bigDecimalDivide2 = new BigDecimal(userinfoBean.i().toString()).divide(new BigDecimal("1000"), 2, roundingMode);
            this.h.setText("赠送金额：" + bigDecimalDivide.toPlainString() + "元  |  押金：" + bigDecimalDivide2.toPlainString() + "元");
        } catch (NumberFormatException unused) {
            this.h.setText("赠送金额：0.00元  |  押金：0.00元");
        }
    }

    @Override // n0.f
    public void c() {
        z();
        if (App.get().isLogin()) {
            this.v.ad();
            this.v.af();
        }
    }

    @Override // n0.f
    public void d() {
        this.e.setOnClickListener(new View.OnClickListener() { // from class: a0.af
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                App.get().start("/mine/setting");
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: a0.aj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                as.j(this.b, view);
            }
        });
        this.j.setOnClickListener(new View.OnClickListener() { // from class: a0.ak
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                as.m(view);
            }
        });
        this.q.setOnClickListener(new d());
        this.n.setOnClickListener(new e());
        this.o.setOnClickListener(new f());
        this.c.setOnClickListener(new g());
        this.d.setOnClickListener(new h());
        LiveEventBus.get("login_auto", Boolean.class).observe(this, new Observer() { // from class: a0.al
            public final void onChanged(Object obj) {
                as.o(this.a, (Boolean) obj);
            }
        });
        this.p.setOnClickListener(new i());
    }

    @Override // n0.f
    public void e() {
        this.v.ai().observe(this, new Observer() { // from class: a0.am
            public final void onChanged(Object obj) {
                as.t(this.a, (x0.ae) obj);
            }
        });
        this.v.ag().observe(this, new Observer() { // from class: a0.an
            public final void onChanged(Object obj) {
                w0.a.q().am((String) obj);
            }
        });
        this.v.ae().observe(this, new Observer() { // from class: a0.ao
            public final void onChanged(Object obj) {
                App.get().setSysParaBean((x0.aa) obj);
            }
        });
        this.v.y().observe(this, new Observer() { // from class: a0.ap
            public final void onChanged(Object obj) {
                q0.j.c().f(((x0.am) obj).b());
            }
        });
        this.v.a().observe(this, new Observer() { // from class: a0.aq
            public final void onChanged(Object obj) {
                as.i(this.a, (n0.e) obj);
            }
        });
        Class cls = Boolean.TYPE;
        LiveEventBus.get("update_userinfo", cls).observe(this, new Observer() { // from class: a0.ar
            public final void onChanged(Object obj) {
                as.k(this.a, (Boolean) obj);
            }
        });
        LiveEventBus.get("update_SYSPARAM", cls).observe(this, new Observer() { // from class: a0.ag
            public final void onChanged(Object obj) {
                as.r(this.a, (Boolean) obj);
            }
        });
        LiveEventBus.get("login_wx", cls).observe(this, new Observer() { // from class: a0.ah
            public final void onChanged(Object obj) {
                as.u(this.a, (Boolean) obj);
            }
        });
        LiveEventBus.get("balance_updated", cls).observe(this, new Observer() { // from class: a0.ai
            public final void onChanged(Object obj) {
                as.l(this.a, (Boolean) obj);
            }
        });
        this.x.getViewTreeObserver().addOnGlobalLayoutListener(new k());
    }

    @Override // n0.f
    public View f() {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(ao.f.f89ba, (ViewGroup) null);
        this.s = (GridView) viewInflate.findViewById(ao.e.bc);
        this.f15aw = viewInflate.findViewById(ao.e.d);
        this.q = (CircleImageView) viewInflate.findViewById(ao.e.f72y0);
        this.n = viewInflate.findViewById(ao.e.j2);
        this.j = viewInflate.findViewById(ao.e.q1);
        this.m = viewInflate.findViewById(ao.e.s3);
        AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(ao.e.J2);
        this.k = appCompatTextViewFindViewById;
        appCompatTextViewFindViewById.setVisibility(0);
        this.c = viewInflate.findViewById(ao.e.W);
        this.d = viewInflate.findViewById(ao.e.Y);
        this.f = viewInflate.findViewById(ao.e.l2);
        this.l = viewInflate.findViewById(ao.e.f);
        this.g = viewInflate.findViewById(ao.e.m3);
        this.h = viewInflate.findViewById(ao.e.e2);
        this.e = viewInflate.findViewById(ao.e.f52bw);
        this.i = viewInflate.findViewById(ao.e.d2);
        this.o = viewInflate.findViewById(ao.e.r3);
        this.x = viewInflate.findViewById(ao.e.e);
        this.p = viewInflate.findViewById(ao.e.v);
        String[] strArr = {"img", "text"};
        int[] iArr = {ao.e.f38bi, ao.e.f34b1};
        int[] iArr2 = {ao.g.w, ao.g.y, ao.g.x};
        String[] strArr2 = {"卡片绑定", "客服中心", "记录查询"};
        this.u = new ArrayList();
        for (int i2 = 0; i2 < 3; i2++) {
            HashMap map = new HashMap();
            map.put("img", Integer.valueOf(iArr2[i2]));
            map.put("text", strArr2[i2]);
            this.u.add(map);
        }
        if (App.isHarmonyOS()) {
            HashMap map2 = new HashMap();
            map2.put("img", Integer.valueOf(ao.d.f));
            map2.put("text", "授权码");
            this.u.add(map2);
        }
        SimpleAdapter simpleAdapter = new SimpleAdapter(getActivity(), this.u, ao.f.bf, strArr, iArr);
        this.t = simpleAdapter;
        this.s.setAdapter((ListAdapter) simpleAdapter);
        this.s.setOnItemClickListener(new a());
        this.v = b(b0.f.class);
        return viewInflate;
    }

    @Override // n0.f
    public void h() {
        super.onResume();
        if (this.v != null && App.get().checkLoginStatus()) {
            this.v.ah();
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z || !App.get().isLogin()) {
            return;
        }
        this.v.ah();
    }

    public void onResume() {
        super.onResume();
        if (App.get().isLogin()) {
            this.n.setVisibility(8);
            this.k.setVisibility(0);
            aa();
        } else {
            this.p.setVisibility(8);
            this.n.setVisibility(0);
            this.j.setVisibility(8);
            this.k.setVisibility(8);
            aq();
        }
    }

    public void z() {
        ArrayList<x0.a> arrayAdvList = App.get().getArrayAdvList();
        for (int i2 = 0; i2 < arrayAdvList.size(); i2++) {
            x0.a aVar = arrayAdvList.get(i2);
            if (aVar.b().equals("4")) {
                ImageView imageView = new ImageView(getActivity());
                imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                q0.g.g().e("https://advapi.icoreedu.com" + aVar.a(), imageView, App.get().dp2Px(10));
                imageView.setOnClickListener(new b(aVar));
                this.x.addView(imageView);
                this.y = true;
                return;
            }
        }
    }
}
