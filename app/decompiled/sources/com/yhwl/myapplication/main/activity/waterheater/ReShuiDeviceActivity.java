package com.yhwl.myapplication.main.activity.waterheater;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.Observer;
import bx.u;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yhwl.myapplication.main.activity.RecentlyUsedActivity;
import com.yhwl.myapplication.main.activity.waterheater.ReShuiDeviceActivity;
import com.yhwl.myapplication.zcom.App;
import com.yhwl.myapplication.zcom.base.BaseDeviceActivity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.Predicate;
import q0.j;
import u0.g;
import u0.n;
import u0.r;
import x0.ae;
import x0.an;
import x0.ap;
import x0.aq;
import x0.ar;
import x0.h;
import x0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/detailreshui")
public class ReShuiDeviceActivity extends BaseDeviceActivity {

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f588al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f589am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f590an;

    /* JADX INFO: renamed from: ao, reason: collision with root package name */
    public AppCompatTextView f591ao;

    /* JADX INFO: renamed from: ap, reason: collision with root package name */
    public AppCompatTextView f592ap;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public AppCompatTextView f593aq;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public AppCompatTextView f594ar;

    /* JADX INFO: renamed from: as, reason: collision with root package name */
    public AppCompatTextView f595as;

    /* JADX INFO: renamed from: at, reason: collision with root package name */
    public AppCompatTextView f596at;

    /* JADX INFO: renamed from: au, reason: collision with root package name */
    public AppCompatTextView f597au;

    /* JADX INFO: renamed from: av, reason: collision with root package name */
    public AppCompatTextView f598av;

    /* JADX INFO: renamed from: aw, reason: collision with root package name */
    public AppCompatTextView f599aw;

    /* JADX INFO: renamed from: ax, reason: collision with root package name */
    public LinearLayoutCompat f600ax;

    /* JADX INFO: renamed from: ay, reason: collision with root package name */
    public LinearLayoutCompat f601ay;

    /* JADX INFO: renamed from: az, reason: collision with root package name */
    public LinearLayoutCompat f602az;

    /* JADX INFO: renamed from: ba, reason: collision with root package name */
    public LinearLayoutCompat f603ba;
    public LinearLayoutCompat bb;
    public RelativeLayout bc;
    public AppCompatButton bd;
    public AppCompatButton be;
    public AppCompatButton bf;

    /* JADX INFO: renamed from: bh, reason: collision with root package name */
    public an f605bh;

    /* JADX INFO: renamed from: bi, reason: collision with root package name */
    public ar f606bi;

    /* JADX INFO: renamed from: bj, reason: collision with root package name */
    public ae f607bj;

    /* JADX INFO: renamed from: bl, reason: collision with root package name */
    public h f609bl;

    /* JADX INFO: renamed from: bo, reason: collision with root package name */
    public b0.b f612bo;

    /* JADX INFO: renamed from: bp, reason: collision with root package name */
    public bt.b f613bp;

    /* JADX INFO: renamed from: bq, reason: collision with root package name */
    public b0.f f614bq;
    public Integer aj = 0;
    public String ak = "";

    /* JADX INFO: renamed from: bg, reason: collision with root package name */
    public aq f604bg = null;

    /* JADX INFO: renamed from: bk, reason: collision with root package name */
    public boolean f608bk = false;

    /* JADX INFO: renamed from: bm, reason: collision with root package name */
    public Integer f610bm = 0;

    /* JADX INFO: renamed from: bn, reason: collision with root package name */
    public Integer f611bn = 0;

    /* JADX INFO: renamed from: br, reason: collision with root package name */
    public int f615br = -1;

    /* JADX INFO: renamed from: bs, reason: collision with root package name */
    public String f616bs = "";

    /* JADX INFO: renamed from: bt, reason: collision with root package name */
    public Integer f617bt = 100;

    /* JADX INFO: renamed from: bu, reason: collision with root package name */
    public String f618bu = null;

    /* JADX INFO: renamed from: bv, reason: collision with root package name */
    public boolean f619bv = false;

    /* JADX INFO: renamed from: bw, reason: collision with root package name */
    public boolean f620bw = false;

    /* JADX INFO: renamed from: bx, reason: collision with root package name */
    public boolean f621bx = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [android.app.Activity, com.yhwl.myapplication.main.activity.waterheater.ReShuiDeviceActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean().f().intValue() != 8 || ReShuiDeviceActivity.this.f607bj.d().intValue() >= 0) {
                ReShuiDeviceActivity.this.finish();
                return;
            }
            ?? r7 = ReShuiDeviceActivity.this;
            if (r7.f609bl == null) {
                r7.finish();
                return;
            }
            r7.f611bn = Integer.valueOf(Math.abs(r7.f607bj.d().intValue()));
            if (ReShuiDeviceActivity.this.f611bn.intValue() % 1000 != 0) {
                ReShuiDeviceActivity reShuiDeviceActivity = ReShuiDeviceActivity.this;
                reShuiDeviceActivity.f611bn = Integer.valueOf(((reShuiDeviceActivity.f611bn.intValue() + 9) / 10) * 10);
            }
            ReShuiDeviceActivity reShuiDeviceActivity2 = ReShuiDeviceActivity.this;
            n.a(reShuiDeviceActivity2.f607bj, reShuiDeviceActivity2.be, reShuiDeviceActivity2.f611bn.toString(), ReShuiDeviceActivity.this, 1, 2);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/device/orderdetail", "data_json", g.f(ReShuiDeviceActivity.this.f609bl));
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
                ReShuiDeviceActivity.this.bp();
            } else {
                ReShuiDeviceActivity.this.ay();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ReShuiDeviceActivity.this.finish();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ReShuiDeviceActivity.this.finish();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ReShuiDeviceActivity.this.aj.intValue() >= 3) {
                j.c().f("结束消费异常，请去个人中心查看记录");
                ReShuiDeviceActivity.this.aj = 0;
                ReShuiDeviceActivity.this.finish();
                return;
            }
            ReShuiDeviceActivity.this.f612bo.ad(ReShuiDeviceActivity.this.f607bj.k() + "", ReShuiDeviceActivity.this.ak);
            Integer unused = ReShuiDeviceActivity.this.aj;
            ReShuiDeviceActivity reShuiDeviceActivity = ReShuiDeviceActivity.this;
            reShuiDeviceActivity.aj = Integer.valueOf(reShuiDeviceActivity.aj.intValue() + 1);
        }
    }

    public static /* synthetic */ void aa(ReShuiDeviceActivity reShuiDeviceActivity, Boolean bool) {
        reShuiDeviceActivity.getClass();
        reShuiDeviceActivity.f607bj = App.get().getUserinfoBean();
        reShuiDeviceActivity.bq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ab(final ReShuiDeviceActivity reShuiDeviceActivity, ap apVar) {
        reShuiDeviceActivity.getClass();
        r0.e.e();
        reShuiDeviceActivity.bb.setVisibility(8);
        reShuiDeviceActivity.f600ax.setVisibility(8);
        reShuiDeviceActivity.f602az.setVisibility(0);
        RecentlyUsedActivity.ah(reShuiDeviceActivity.f605bh);
        String strValueOf = String.valueOf(((double) reShuiDeviceActivity.f610bm.intValue()) / 1000.0d);
        reShuiDeviceActivity.f592ap.setText("已预付 " + strValueOf + "元");
        reShuiDeviceActivity.f598av.setText("设备名称：" + reShuiDeviceActivity.f605bh.e());
        reShuiDeviceActivity.f599aw.setText("设备类型：" + reShuiDeviceActivity.f605bh.c());
        reShuiDeviceActivity.ak = apVar != null ? apVar.a() : "";
        reShuiDeviceActivity.f615br = 1;
        reShuiDeviceActivity.f589am.setText("订单使用中");
        reShuiDeviceActivity.bd.setText("结束使用");
        reShuiDeviceActivity.bd.setEnabled(true);
        reShuiDeviceActivity.bd.setBackgroundResource(ao.d.w);
        reShuiDeviceActivity.bd.setVisibility(0);
        r0.e.l(reShuiDeviceActivity);
        reShuiDeviceActivity.f613bp.f(reShuiDeviceActivity.f607bj.k(), reShuiDeviceActivity.f607bj.b(), 1, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bx.w
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ReShuiDeviceActivity.z((x0.t) obj);
            }
        }).findFirst().get().b());
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bx.x
            @Override // java.lang.Runnable
            public final void run() {
                ReShuiDeviceActivity reShuiDeviceActivity2 = this.b;
                reShuiDeviceActivity2.f612bo.v(String.valueOf(reShuiDeviceActivity2.f605bh.g()), reShuiDeviceActivity2.f605bh.d(), reShuiDeviceActivity2.f605bh.b());
            }
        }, 1000L);
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        reShuiDeviceActivity.az();
    }

    public static /* synthetic */ void ad(ReShuiDeviceActivity reShuiDeviceActivity, ae aeVar) {
        reShuiDeviceActivity.f607bj = aeVar;
        App.get().setUserinfoBean(aeVar);
        r0.e.e();
        if (aeVar.d().intValue() < 0) {
            reShuiDeviceActivity.be.setText("去支付");
        } else {
            reShuiDeviceActivity.be.setText("确认");
        }
    }

    public static /* synthetic */ boolean ae(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public static /* synthetic */ void af(ReShuiDeviceActivity reShuiDeviceActivity, String str) {
        if (reShuiDeviceActivity.f608bk) {
            reShuiDeviceActivity.f620bw = true;
            reShuiDeviceActivity.f612bo.ai(reShuiDeviceActivity.f605bh.g(), reShuiDeviceActivity.f605bh.b());
            return;
        }
        reShuiDeviceActivity.f615br = 2;
        reShuiDeviceActivity.f612bo.ad(reShuiDeviceActivity.f607bj.k() + "", reShuiDeviceActivity.ak);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ag(ReShuiDeviceActivity reShuiDeviceActivity, String str) {
        ar arVar = reShuiDeviceActivity.f606bi;
        if (arVar == null) {
            j.c().f("设备异常，请重试");
            reShuiDeviceActivity.finish();
        } else if (arVar.f().equals(reShuiDeviceActivity.f607bj.b().toString())) {
            reShuiDeviceActivity.f612bo.at(reShuiDeviceActivity.f606bi.b(), String.valueOf(reShuiDeviceActivity.f607bj.k()), reShuiDeviceActivity.f606bi.a(), reShuiDeviceActivity.ak);
            reShuiDeviceActivity.f613bp.f(reShuiDeviceActivity.f607bj.k(), reShuiDeviceActivity.f607bj.b(), 0, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bx.t
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ReShuiDeviceActivity.ae((x0.t) obj);
                }
            }).findFirst().get().b());
            u0.a.j(reShuiDeviceActivity, "设备状态异常", "已为您取消订单！支付金额稍后将返还您的账户余额，请返回重新扫码！", reShuiDeviceActivity.new e());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ai(ReShuiDeviceActivity reShuiDeviceActivity, h hVar) {
        reShuiDeviceActivity.getClass();
        r0.e.e();
        reShuiDeviceActivity.bd.setText("正在结算请稍后");
        if (hVar.i().equals("结算中")) {
            r0.e.l(reShuiDeviceActivity);
            new Handler(Looper.getMainLooper()).postDelayed(reShuiDeviceActivity.new f(), 2000L);
        } else {
            reShuiDeviceActivity.f602az.setVisibility(8);
            reShuiDeviceActivity.f601ay.setVisibility(0);
            reShuiDeviceActivity.bd.setVisibility(8);
            reShuiDeviceActivity.f596at.setVisibility(8);
            reShuiDeviceActivity.f597au.setVisibility(8);
            reShuiDeviceActivity.f609bl = hVar;
            String str = String.format("预扣金额：%s元 \n消费金额：%s元 \n消费设备：%s \n消费时间：%s", hVar.j(), hVar.h(), reShuiDeviceActivity.f605bh.e(), hVar.g());
            AppCompatTextView appCompatTextView = reShuiDeviceActivity.f593aq;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
            reShuiDeviceActivity.f589am.setText("订单已结束");
            reShuiDeviceActivity.be.setVisibility(0);
            reShuiDeviceActivity.bf.setVisibility(0);
            reShuiDeviceActivity.p();
            r0.e.l(reShuiDeviceActivity);
            reShuiDeviceActivity.f614bq.ah();
        }
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        reShuiDeviceActivity.az();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void aj(ReShuiDeviceActivity reShuiDeviceActivity, n0.e eVar) {
        reShuiDeviceActivity.getClass();
        r0.e.e();
        if (eVar.b().equals("重复刷卡小于5秒(防止频繁重复刷卡)")) {
            u0.a.j(reShuiDeviceActivity, "操作异常", eVar.b(), reShuiDeviceActivity.new d());
        }
        if (eVar.b().equals("请求超时，请稍后重试")) {
            j.c().f("设备返回超时，请查看消费记录获取详细信息");
            reShuiDeviceActivity.finish();
        }
        if (eVar.b().equals("操作失败")) {
            j.c().f("操作失败");
            reShuiDeviceActivity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void ay() {
        ar arVar;
        if (this.f606bi == null) {
            j.c().f("设备状态加载中，请稍候");
            return;
        }
        if (this.f607bj.d().intValue() < 0) {
            Integer numValueOf = Integer.valueOf(Math.abs(this.f607bj.d().intValue()));
            this.f611bn = numValueOf;
            if (numValueOf.intValue() % 1000 != 0) {
                this.f611bn = Integer.valueOf(((this.f611bn.intValue() + 9) / 10) * 10);
            }
            n.a(this.f607bj, this.bd, this.f611bn.toString(), this, 1, 2);
            return;
        }
        if (this.f615br == 1) {
            this.bd.setEnabled(false);
            this.f608bk = false;
            b0.b bVar = this.f612bo;
            String strB = this.f605bh.b();
            String str = this.f607bj.k() + "";
            an anVar = this.f605bh;
            bVar.at(strB, str, anVar != null ? anVar.d() : "", this.ak);
            return;
        }
        if (this.f608bk && (arVar = this.f606bi) != null && !arVar.f().equals(this.f607bj.b().toString())) {
            u0.a.l(this, "确认提示", "有订单在使用，是否结束当前订单？", new u(this));
            return;
        }
        this.f621bx = true;
        this.bd.setEnabled(false);
        this.bd.setBackgroundResource(ao.d.x);
        q0.h.a().c(this.f606bi.toString());
        this.f618bu = this.f606bi.h() == null ? r.a() : this.f606bi.h();
        this.bd.setEnabled(false);
        this.f620bw = true;
        r0.e.m(this, "正在查询设备状态");
        this.f612bo.ai(this.f605bh.g(), this.f605bh.b());
    }

    private void az() {
        this.f597au.setVisibility(8);
        this.f594ar.setText("先使用\n后扣费");
        this.f594ar.setTextSize(18.0f);
        this.f596at.setText("设备使用完成后\n再扣账户余额或支付消费金额");
        this.f590an.setVisibility(8);
        this.bc.setVisibility(8);
        int i = this.f615br;
        if (i == -1) {
            this.bd.setText("使用设备");
            if (this.f607bj.d().intValue() < 0) {
                this.bd.setText("支付上次消费订单");
            }
        } else if (i == 1) {
            this.bd.setText("结束使用");
        }
        this.f592ap.setVisibility(8);
        h hVar = this.f609bl;
        if (hVar != null) {
            String strH = hVar.h();
            String strE = this.f605bh.e();
            h hVar2 = this.f609bl;
            String str = String.format("消费金额：%s元 \n消费设备：%s \n消费时间：%s", strH, strE, hVar2 != null ? hVar2.g() : "");
            AppCompatTextView appCompatTextView = this.f593aq;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
        }
        this.be.setText("去支付");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bp() {
        ar arVar = this.f606bi;
        if (arVar == null) {
            j.c().f("设备状态加载中，请稍候");
            return;
        }
        if (this.f615br == 1) {
            this.bd.setEnabled(false);
            this.f608bk = false;
            b0.b bVar = this.f612bo;
            String strB = this.f605bh.b();
            String str = this.f607bj.k() + "";
            an anVar = this.f605bh;
            bVar.at(strB, str, anVar != null ? anVar.d() : "", this.ak);
            return;
        }
        if (this.f608bk && arVar != null && !arVar.f().equals(this.f607bj.b().toString())) {
            u0.a.l(this, "确认提示", "有订单在使用，是否结束当前订单？", new u(this));
            return;
        }
        this.f621bx = true;
        this.bd.setEnabled(false);
        this.bd.setBackgroundResource(ao.d.x);
        if (this.f607bj.d().intValue() + this.f607bj.c().intValue() < (this.f610bm.intValue() * this.f617bt.intValue()) / 100) {
            this.f611bn = u(Integer.valueOf((this.f610bm.intValue() - this.f607bj.d().intValue()) - this.f607bj.c().intValue()));
            if (App.get().getSysParaBean().e().intValue() == 1) {
                n.a(this.f607bj, this.bd, String.valueOf(this.f611bn), this, 1, 2);
                return;
            } else {
                u0.a.a(this, "余额不足是否充值", "/member/recharge");
                return;
            }
        }
        q0.h.a().c(this.f606bi.toString());
        this.f618bu = this.f606bi.h() == null ? r.a() : this.f606bi.h();
        this.bd.setEnabled(false);
        String.valueOf(((100 - this.f617bt.intValue()) * this.f610bm.intValue()) / 100);
        this.f620bw = true;
        r0.e.m(this, "正在查询设备状态");
        this.f612bo.ai(this.f605bh.g(), this.f605bh.b());
    }

    private void bs() {
        if (this.f605bh == null || this.f607bj == null) {
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(this.f610bm));
        BigDecimal bigDecimal2 = new BigDecimal("1000");
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, 10, roundingMode);
        BigDecimal bigDecimalAdd = new BigDecimal(this.f607bj.d().toString()).divide(new BigDecimal("1000"), 10, roundingMode).add(new BigDecimal(this.f607bj.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
        BigDecimal bigDecimalDivide2 = bigDecimalDivide.multiply(new BigDecimal(String.valueOf(this.f617bt))).divide(new BigDecimal("100"), 10, roundingMode);
        if (bigDecimalAdd.compareTo(bigDecimalDivide2) >= 0) {
            this.f591ao.setText("0元");
            return;
        }
        BigDecimal bigDecimalSubtract = bigDecimalDivide2.subtract(bigDecimalAdd);
        this.f591ao.setText(bigDecimalSubtract.setScale(3, RoundingMode.DOWN) + "元");
    }

    public static /* synthetic */ void q(final ReShuiDeviceActivity reShuiDeviceActivity, x0.d dVar) {
        reShuiDeviceActivity.f619bv = true;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bx.s
            @Override // java.lang.Runnable
            public final void run() {
                ReShuiDeviceActivity.w(this.b);
            }
        }, 4000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void w(ReShuiDeviceActivity reShuiDeviceActivity) {
        if (reShuiDeviceActivity.f606bi != null) {
            reShuiDeviceActivity.f612bo.ai(String.valueOf(reShuiDeviceActivity.f607bj.k()), reShuiDeviceActivity.f606bi.b());
        } else {
            j.c().f("设备异常，请重试");
            reShuiDeviceActivity.finish();
        }
    }

    public static /* synthetic */ void x(ReShuiDeviceActivity reShuiDeviceActivity, aq aqVar) {
        reShuiDeviceActivity.f604bg = aqVar;
        ar arVar = reShuiDeviceActivity.f606bi;
        if (arVar == null || reShuiDeviceActivity.f607bj == null) {
            j.c().f("状态异常，请重新扫码使用");
            return;
        }
        if (arVar.f().equals(reShuiDeviceActivity.f607bj.b().toString())) {
            reShuiDeviceActivity.bb.setVisibility(8);
            reShuiDeviceActivity.f600ax.setVisibility(8);
            reShuiDeviceActivity.f602az.setVisibility(0);
            String strValueOf = String.valueOf(((double) reShuiDeviceActivity.f610bm.intValue()) / 1000.0d);
            reShuiDeviceActivity.f592ap.setText("已预付 " + strValueOf + "元");
            reShuiDeviceActivity.f598av.setText("设备名称：" + reShuiDeviceActivity.f605bh.e());
            reShuiDeviceActivity.f599aw.setText("设备类型：" + reShuiDeviceActivity.f605bh.c());
            reShuiDeviceActivity.ak = aqVar != null ? aqVar.b() : "";
            reShuiDeviceActivity.f615br = 1;
            reShuiDeviceActivity.f589am.setText("订单使用中");
            reShuiDeviceActivity.bd.setText("结束使用");
            reShuiDeviceActivity.bd.setEnabled(true);
            reShuiDeviceActivity.bd.setBackgroundResource(ao.d.w);
            reShuiDeviceActivity.bd.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(final ReShuiDeviceActivity reShuiDeviceActivity, ar arVar) {
        reShuiDeviceActivity.f606bi = arVar;
        if (reShuiDeviceActivity.f620bw) {
            reShuiDeviceActivity.f620bw = false;
            if (arVar.k().equals("0")) {
                r0.e.m(reShuiDeviceActivity, "正在下发订单");
                reShuiDeviceActivity.bd.setEnabled(false);
                new Handler().postDelayed(new Runnable() { // from class: bx.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReShuiDeviceActivity reShuiDeviceActivity2 = this.b;
                        reShuiDeviceActivity2.f612bo.u(reShuiDeviceActivity2.f605bh.b(), reShuiDeviceActivity2.f607bj.k() + "", reShuiDeviceActivity2.f607bj.b() + "", reShuiDeviceActivity2.f605bh.d(), SdkVersion.MINI_VERSION);
                    }
                }, 2000L);
            }
            if (arVar.k().equals(SdkVersion.MINI_VERSION)) {
                reShuiDeviceActivity.f608bk = true;
                reShuiDeviceActivity.f612bo.at(reShuiDeviceActivity.f605bh.b(), reShuiDeviceActivity.f605bh.g(), reShuiDeviceActivity.f605bh.d(), String.valueOf(0));
                return;
            }
            return;
        }
        r0.e.e();
        if (reShuiDeviceActivity.f606bi.e().trim().equals("0")) {
            u0.a.i(reShuiDeviceActivity, "设备已禁用，请与管理员联系");
            return;
        }
        if (reShuiDeviceActivity.f606bi.k().trim().equals("2")) {
            reShuiDeviceActivity.f589am.setText(reShuiDeviceActivity.f606bi.j());
            u0.a.i(reShuiDeviceActivity, reShuiDeviceActivity.f606bi.c().trim());
            return;
        }
        if (reShuiDeviceActivity.f615br == 1 && reShuiDeviceActivity.f619bv) {
            if (r.b(arVar.h(), reShuiDeviceActivity.f618bu)) {
                String str = reShuiDeviceActivity.ak;
                if (str == null || str.isEmpty() || "null".equals(reShuiDeviceActivity.ak)) {
                    r0.e.e();
                    j.c().f("订单信息异常，请重试");
                    reShuiDeviceActivity.finish();
                    return;
                }
                reShuiDeviceActivity.f612bo.r(reShuiDeviceActivity.f606bi.b(), String.valueOf(reShuiDeviceActivity.f607bj.k()), reShuiDeviceActivity.f606bi.a(), reShuiDeviceActivity.ak);
            } else {
                reShuiDeviceActivity.bd.setEnabled(true);
                reShuiDeviceActivity.bd.setBackgroundResource(ao.d.w);
            }
            reShuiDeviceActivity.f619bv = false;
        }
        if (reShuiDeviceActivity.f615br == -1) {
            if (reShuiDeviceActivity.f606bi.i().contains("0")) {
                u0.a.i(reShuiDeviceActivity, "设备离线，请稍后重试");
                return;
            }
            if (reShuiDeviceActivity.f606bi.k().equals("0")) {
                reShuiDeviceActivity.f608bk = false;
                reShuiDeviceActivity.f589am.setText("正常可使用");
            } else {
                reShuiDeviceActivity.f589am.setText("使用中");
                reShuiDeviceActivity.f608bk = true;
                reShuiDeviceActivity.f612bo.ae(reShuiDeviceActivity.f607bj.k() + "", reShuiDeviceActivity.f607bj.b() + "", reShuiDeviceActivity.f606bi.g(), reShuiDeviceActivity.f605bh.d());
            }
            reShuiDeviceActivity.bd.setEnabled(true);
            reShuiDeviceActivity.bd.setBackgroundResource(ao.d.w);
        }
    }

    public static /* synthetic */ boolean z(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public void bq() {
        BigDecimal bigDecimalDivide;
        this.f588al.setText(this.f605bh.e());
        String strK = this.f605bh.k();
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (strK != null) {
            try {
                if (strK.contains(",")) {
                    strK = strK.split(",")[0];
                }
            } catch (NumberFormatException unused) {
                bigDecimalDivide = BigDecimal.ZERO;
            }
        }
        BigDecimal bigDecimal2 = new BigDecimal(strK);
        BigDecimal bigDecimal3 = new BigDecimal("1000");
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        bigDecimalDivide = bigDecimal2.divide(bigDecimal3, 10, roundingMode).multiply(new BigDecimal(this.f617bt.intValue())).divide(new BigDecimal("100"), 10, roundingMode);
        if (this.f607bj != null) {
            try {
                BigDecimal bigDecimal4 = new BigDecimal(this.f607bj.d().toString());
                BigDecimal bigDecimal5 = new BigDecimal("1000");
                RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                BigDecimal bigDecimalAdd = bigDecimal4.divide(bigDecimal5, 10, roundingMode2).add(new BigDecimal(this.f607bj.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode2));
                this.f595as.setText(String.format("(可用余额：%.3f元)", bigDecimalAdd));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f590an.setText(String.format("-%.3f元", bigDecimalDivide));
                    this.bd.setText("使用设备");
                } else {
                    this.f590an.setText(String.format("-%.3f元", bigDecimalAdd));
                    BigDecimal scale = bigDecimalDivide.subtract(bigDecimalAdd).setScale(3, RoundingMode.DOWN);
                    this.bd.setText("支付 ￥" + scale);
                }
            } catch (NumberFormatException unused2) {
                this.f595as.setText("(可用余额：0.000元)");
            }
        } else {
            this.f595as.setText("(可用余额：0.000元)");
        }
        String strK2 = this.f605bh.k();
        if (strK2 == null || strK2.isEmpty()) {
            this.f594ar.setText("0元");
        } else {
            try {
                if (strK2.contains(",")) {
                    strK2 = strK2.split(",")[0];
                }
                this.f594ar.setText(String.format("%.3f元", Double.valueOf(Double.parseDouble(strK2) / 1000.0d)));
                this.f610bm = Integer.valueOf(Integer.parseInt(strK2));
                if (this.f607bj.d().intValue() + this.f607bj.c().intValue() < this.f610bm.intValue()) {
                    this.f611bn = Integer.valueOf((this.f610bm.intValue() - this.f607bj.d().intValue()) - this.f607bj.c().intValue());
                }
            } catch (NumberFormatException unused3) {
                this.f594ar.setText("0元");
            }
        }
        this.f615br = -1;
        bs();
        this.f612bo.ai(this.f607bj.k() + "", this.f605bh.b());
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        az();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void br() {
        this.bd.setEnabled(false);
        r0.e.l(this);
        this.f612bo.at(this.f605bh.b(), this.f605bh.g(), this.f605bh.d(), String.valueOf(0));
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.f605bh = u0.t.a(this.f616bs) ? new an() : (an) g.d(this.f616bs, an.class);
        this.f607bj = App.get().getUserinfoBean();
        this.f612bo = j(b0.b.class);
        this.f613bp = j(bt.b.class);
        this.f614bq = j(b0.f.class);
        bq();
        super.initData();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(ao.f.y);
        this.f588al = findViewById(ao.e.f3);
        this.f589am = findViewById(ao.e.X2);
        this.f590an = findViewById(ao.e.G2);
        this.f591ao = findViewById(ao.e.h1);
        this.f592ap = findViewById(ao.e.z2);
        this.f593aq = findViewById(ao.e.D1);
        this.f594ar = findViewById(ao.e.D2);
        this.f595as = findViewById(ao.e.r1);
        this.f596at = findViewById(ao.e.F2);
        this.f597au = findViewById(ao.e.E2);
        this.f598av = findViewById(ao.e.J1);
        this.f599aw = findViewById(ao.e.P1);
        this.bc = (RelativeLayout) findViewById(ao.e.A);
        this.bb = findViewById(ao.e.f33b0);
        this.f600ax = findViewById(ao.e.Z);
        this.f601ay = findViewById(ao.e.P);
        this.f602az = findViewById(ao.e.f16a0);
        this.f603ba = findViewById(ao.e.O);
        this.bd = findViewById(ao.e.t);
        this.be = findViewById(ao.e.q);
        this.bf = findViewById(ao.e.ab);
        this.bd.setEnabled(false);
        this.bd.setBackgroundResource(ao.d.x);
        r0.e.m(this, "正在获取设备信息");
        r();
        super.initView();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.be.setOnClickListener(new a());
        this.bf.setOnClickListener(new b());
        this.bd.setOnClickListener(new c());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        this.f614bq.ai().observe(this, new Observer() { // from class: bx.r
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.ad(this.a, (x0.ae) obj);
            }
        });
        this.f612bo.a().observe(this, new Observer() { // from class: bx.y
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.aj(this.a, (n0.e) obj);
            }
        });
        this.f612bo.ak().observe(this, new Observer() { // from class: bx.z
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.q(this.a, (x0.d) obj);
            }
        });
        this.f612bo.aa().observe(this, new Observer() { // from class: bx.aa
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.ag(this.a, (String) obj);
            }
        });
        this.f612bo.an().observe(this, new Observer() { // from class: bx.ab
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.y(this.a, (x0.ar) obj);
            }
        });
        this.f612bo.ac().observe(this, new Observer() { // from class: bx.ac
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.ab(this.a, (x0.ap) obj);
            }
        });
        this.f612bo.ar().observe(this, new Observer() { // from class: bx.ad
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.af(this.a, (String) obj);
            }
        });
        this.f612bo.al().observe(this, new Observer() { // from class: bx.ae
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.ai(this.a, (x0.h) obj);
            }
        });
        this.f612bo.af().observe(this, new Observer() { // from class: bx.af
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.x(this.a, (x0.aq) obj);
            }
        });
        LiveEventBus.get("balance_change", Boolean.TYPE).observe(this, new Observer() { // from class: bx.ag
            public final void onChanged(Object obj) {
                ReShuiDeviceActivity.aa(this.a, (Boolean) obj);
            }
        });
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.f621bx) {
            this.f621bx = false;
            this.bd.setEnabled(true);
            this.bd.setBackgroundResource(ao.d.w);
        }
    }
}
