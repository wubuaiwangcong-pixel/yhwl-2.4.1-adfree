package com.yhwl.myapplication.main.activity.hairdryer;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.blueconnect.BleErrorCode;
import com.yhwl.myapplication.main.activity.RecentlyUsedActivity;
import com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceYKActivity;
import com.yhwl.myapplication.zcom.App;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.Predicate;
import q0.j;
import u0.n;
import u0.r;
import x0.an;
import x0.ap;
import x0.aq;
import x0.ar;
import x0.h;
import x0.t;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/detailhairdryeryk")
public class HairdryerDeviceYKActivity extends HairdryerDeviceActivity {
    public Integer F = 0;
    public Boolean G = Boolean.TRUE;

    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [android.app.Activity, com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity, com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceYKActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean().f().intValue() != 8 || HairdryerDeviceYKActivity.this.f539bl.d().intValue() >= 0) {
                HairdryerDeviceYKActivity.this.finish();
                return;
            }
            ?? r7 = HairdryerDeviceYKActivity.this;
            if (r7.f543bp == null) {
                r7.finish();
                return;
            }
            r7.f552bz = Integer.valueOf(Math.abs(r7.f539bl.d().intValue()));
            if (HairdryerDeviceYKActivity.this.f552bz.intValue() % 1000 != 0) {
                HairdryerDeviceYKActivity hairdryerDeviceYKActivity = HairdryerDeviceYKActivity.this;
                hairdryerDeviceYKActivity.f552bz = Integer.valueOf(((hairdryerDeviceYKActivity.f552bz.intValue() + 9) / 10) * 10);
            }
            HairdryerDeviceYKActivity hairdryerDeviceYKActivity2 = HairdryerDeviceYKActivity.this;
            n.a(hairdryerDeviceYKActivity2.f539bl, hairdryerDeviceYKActivity2.f534bg, hairdryerDeviceYKActivity2.f552bz.toString(), HairdryerDeviceYKActivity.this, 1, 2);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/device/orderdetail", "data_json", u0.g.f(HairdryerDeviceYKActivity.this.f543bp));
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
                HairdryerDeviceYKActivity.this.bw();
            } else {
                HairdryerDeviceYKActivity.this.bk();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HairdryerDeviceYKActivity.this.F.intValue() >= 3) {
                j.c().f("结束消费异常，请去个人中心查看记录");
                HairdryerDeviceYKActivity.this.F = 0;
                HairdryerDeviceYKActivity.this.finish();
                return;
            }
            HairdryerDeviceYKActivity.this.f536bi.ad(HairdryerDeviceYKActivity.this.f539bl.k() + "", HairdryerDeviceYKActivity.this.f546bs);
            Integer unused = HairdryerDeviceYKActivity.this.F;
            HairdryerDeviceYKActivity hairdryerDeviceYKActivity = HairdryerDeviceYKActivity.this;
            hairdryerDeviceYKActivity.F = Integer.valueOf(hairdryerDeviceYKActivity.F.intValue() + 1);
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Dialog c;

        public e(boolean z, Dialog dialog) {
            this.b = z;
            this.c = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.b) {
                return;
            }
            this.c.dismiss();
            HairdryerDeviceYKActivity.this.bm("左路");
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ Dialog c;

        public f(boolean z, Dialog dialog) {
            this.b = z;
            this.c = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.b) {
                return;
            }
            this.c.dismiss();
            HairdryerDeviceYKActivity.this.bm("右路");
        }
    }

    public class g implements DialogInterface.OnCancelListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            HairdryerDeviceYKActivity.this.bf.setEnabled(true);
            HairdryerDeviceYKActivity.this.bf.setBackgroundResource(ao.d.w);
        }
    }

    public static /* synthetic */ void ab(HairdryerDeviceYKActivity hairdryerDeviceYKActivity, x0.g gVar) {
        hairdryerDeviceYKActivity.f542bo = gVar;
        if (!gVar.a().equals("0")) {
            hairdryerDeviceYKActivity.bd.setVisibility(8);
            hairdryerDeviceYKActivity.f532az.setVisibility(8);
            hairdryerDeviceYKActivity.bb.setVisibility(0);
            String strValueOf = String.valueOf(((double) hairdryerDeviceYKActivity.f551bx.intValue()) / 1000.0d);
            hairdryerDeviceYKActivity.f520an.setText("已预付 " + strValueOf + "元");
            hairdryerDeviceYKActivity.f530ax.setText("设备名称：" + hairdryerDeviceYKActivity.f541bn.e());
            hairdryerDeviceYKActivity.f531ay.setText("设备类型：" + hairdryerDeviceYKActivity.f541bn.c());
            hairdryerDeviceYKActivity.f546bs = gVar.a();
            hairdryerDeviceYKActivity.f547bt = 1;
            hairdryerDeviceYKActivity.ak.setText("订单使用中");
            hairdryerDeviceYKActivity.bf.setText("结束使用");
            hairdryerDeviceYKActivity.bf.setEnabled(true);
            hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
            hairdryerDeviceYKActivity.bf.setVisibility(0);
        }
        if (hairdryerDeviceYKActivity.G.booleanValue()) {
            hairdryerDeviceYKActivity.G = Boolean.FALSE;
            hairdryerDeviceYKActivity.f536bi.ai(hairdryerDeviceYKActivity.f539bl.k() + "", hairdryerDeviceYKActivity.f541bn.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ad(final HairdryerDeviceYKActivity hairdryerDeviceYKActivity, ar arVar) {
        hairdryerDeviceYKActivity.f540bm = arVar;
        r0.e.e();
        if (hairdryerDeviceYKActivity.B) {
            hairdryerDeviceYKActivity.B = false;
            System.out.println("bean:" + arVar.toString());
            System.out.println("router:" + hairdryerDeviceYKActivity.f548bu);
            if (arVar.k().equals("0")) {
                hairdryerDeviceYKActivity.bf.setEnabled(false);
                r0.e.m(hairdryerDeviceYKActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bw.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerDeviceYKActivity hairdryerDeviceYKActivity2 = this.b;
                        hairdryerDeviceYKActivity2.f536bi.u(hairdryerDeviceYKActivity2.f541bn.b(), hairdryerDeviceYKActivity2.f539bl.k() + "", hairdryerDeviceYKActivity2.f539bl.b() + "", hairdryerDeviceYKActivity2.f541bn.d(), String.valueOf(hairdryerDeviceYKActivity2.f548bu));
                    }
                }, 2000L);
            } else if (hairdryerDeviceYKActivity.f548bu.intValue() == 1 && arVar.k().equals(BleErrorCode.VERSION)) {
                hairdryerDeviceYKActivity.bf.setEnabled(false);
                r0.e.m(hairdryerDeviceYKActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bw.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerDeviceYKActivity hairdryerDeviceYKActivity2 = this.b;
                        hairdryerDeviceYKActivity2.f536bi.u(hairdryerDeviceYKActivity2.f541bn.b(), hairdryerDeviceYKActivity2.f539bl.k() + "", hairdryerDeviceYKActivity2.f539bl.b() + "", hairdryerDeviceYKActivity2.f541bn.d(), String.valueOf(hairdryerDeviceYKActivity2.f548bu));
                    }
                }, 2000L);
            } else if (hairdryerDeviceYKActivity.f548bu.intValue() == 2 && arVar.k().equals("49")) {
                hairdryerDeviceYKActivity.bf.setEnabled(false);
                r0.e.m(hairdryerDeviceYKActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bw.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        HairdryerDeviceYKActivity hairdryerDeviceYKActivity2 = this.b;
                        hairdryerDeviceYKActivity2.f536bi.u(hairdryerDeviceYKActivity2.f541bn.b(), hairdryerDeviceYKActivity2.f539bl.k() + "", hairdryerDeviceYKActivity2.f539bl.b() + "", hairdryerDeviceYKActivity2.f541bn.d(), String.valueOf(hairdryerDeviceYKActivity2.f548bu));
                    }
                }, 2000L);
            } else {
                u0.a.i(hairdryerDeviceYKActivity, "设备状态更新！！！请重新扫码使用");
            }
        }
        if (hairdryerDeviceYKActivity.f540bm.e().trim().equals("0")) {
            u0.a.i(hairdryerDeviceYKActivity, "设备已禁用，请与管理员联系");
        }
        if (hairdryerDeviceYKActivity.f547bt == 1 && hairdryerDeviceYKActivity.f545br.booleanValue()) {
            if (r.b(arVar.h(), hairdryerDeviceYKActivity.A)) {
                hairdryerDeviceYKActivity.f536bi.r(hairdryerDeviceYKActivity.f540bm.b(), String.valueOf(hairdryerDeviceYKActivity.f539bl.k()), hairdryerDeviceYKActivity.f540bm.a(), hairdryerDeviceYKActivity.f546bs);
            } else {
                hairdryerDeviceYKActivity.bf.setEnabled(true);
                hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
            }
            hairdryerDeviceYKActivity.f545br = Boolean.FALSE;
            r0.e.e();
        }
        if (hairdryerDeviceYKActivity.f547bt == -1) {
            if (hairdryerDeviceYKActivity.f540bm.i().contains("0")) {
                u0.a.i(hairdryerDeviceYKActivity, "设备离线，请稍后重试");
                return;
            }
            hairdryerDeviceYKActivity.ak.setText(hairdryerDeviceYKActivity.f540bm.j());
            String strK = hairdryerDeviceYKActivity.f540bm.k();
            strK.getClass();
            switch (strK) {
                case "0":
                    hairdryerDeviceYKActivity.bf.setEnabled(true);
                    hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                    break;
                case "2":
                    hairdryerDeviceYKActivity.ak.setText(hairdryerDeviceYKActivity.f540bm.j());
                    u0.a.i(hairdryerDeviceYKActivity, hairdryerDeviceYKActivity.f540bm.c());
                    break;
                case "48":
                    hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.x);
                    hairdryerDeviceYKActivity.bf.setEnabled(false);
                    break;
                case "49":
                    hairdryerDeviceYKActivity.bf.setEnabled(true);
                    hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                    break;
                case "50":
                    hairdryerDeviceYKActivity.bf.setEnabled(true);
                    hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                    break;
                case "51":
                    x0.g gVar = hairdryerDeviceYKActivity.f542bo;
                    if (gVar != null && gVar.a().equals("0")) {
                        hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.x);
                        hairdryerDeviceYKActivity.bf.setEnabled(false);
                        break;
                    } else {
                        hairdryerDeviceYKActivity.bf.setEnabled(true);
                        hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                        break;
                    }
                    break;
                case "52":
                    x0.g gVar2 = hairdryerDeviceYKActivity.f542bo;
                    if (gVar2 != null && gVar2.a().equals("0")) {
                        hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.x);
                        hairdryerDeviceYKActivity.bf.setEnabled(false);
                        break;
                    } else {
                        hairdryerDeviceYKActivity.bf.setEnabled(true);
                        hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                        break;
                    }
                    break;
                case "53":
                    x0.g gVar3 = hairdryerDeviceYKActivity.f542bo;
                    if (gVar3 != null && gVar3.a().equals("0")) {
                        hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.x);
                        hairdryerDeviceYKActivity.bf.setEnabled(false);
                        break;
                    } else {
                        hairdryerDeviceYKActivity.bf.setEnabled(true);
                        hairdryerDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                        break;
                    }
                    break;
                default:
                    hairdryerDeviceYKActivity.f550bw = true;
                    hairdryerDeviceYKActivity.f536bi.t(hairdryerDeviceYKActivity.f539bl.k(), hairdryerDeviceYKActivity.f541bn.d(), hairdryerDeviceYKActivity.f539bl.b());
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ae(final HairdryerDeviceYKActivity hairdryerDeviceYKActivity, ap apVar) {
        hairdryerDeviceYKActivity.bd.setVisibility(8);
        hairdryerDeviceYKActivity.f532az.setVisibility(8);
        hairdryerDeviceYKActivity.bb.setVisibility(0);
        String strValueOf = String.valueOf(((double) hairdryerDeviceYKActivity.f551bx.intValue()) / 1000.0d);
        hairdryerDeviceYKActivity.f520an.setText("已预付 " + strValueOf + "元");
        hairdryerDeviceYKActivity.f530ax.setText("设备名称：" + hairdryerDeviceYKActivity.f541bn.e());
        hairdryerDeviceYKActivity.f531ay.setText("设备类型：" + hairdryerDeviceYKActivity.f541bn.c());
        hairdryerDeviceYKActivity.f546bs = apVar != null ? apVar.a() : "";
        hairdryerDeviceYKActivity.f547bt = 1;
        hairdryerDeviceYKActivity.ak.setText("订单使用中");
        hairdryerDeviceYKActivity.bf.setText("结束使用");
        hairdryerDeviceYKActivity.bf.setEnabled(true);
        hairdryerDeviceYKActivity.bf.setVisibility(0);
        RecentlyUsedActivity.ah(hairdryerDeviceYKActivity.f541bn);
        r0.e.l(hairdryerDeviceYKActivity);
        hairdryerDeviceYKActivity.f537bj.f(hairdryerDeviceYKActivity.f539bl.k(), hairdryerDeviceYKActivity.f539bl.b(), 1, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bw.w
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return HairdryerDeviceYKActivity.ai((x0.t) obj);
            }
        }).findFirst().get().b());
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bw.x
            @Override // java.lang.Runnable
            public final void run() {
                HairdryerDeviceYKActivity hairdryerDeviceYKActivity2 = this.b;
                hairdryerDeviceYKActivity2.f536bi.v(String.valueOf(hairdryerDeviceYKActivity2.f541bn.g()), hairdryerDeviceYKActivity2.f541bn.d(), hairdryerDeviceYKActivity2.f541bn.b());
            }
        }, 1000L);
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        hairdryerDeviceYKActivity.bl();
    }

    public static /* synthetic */ boolean ai(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public static /* synthetic */ void aj(HairdryerDeviceYKActivity hairdryerDeviceYKActivity, String str) {
        hairdryerDeviceYKActivity.f547bt = 2;
        hairdryerDeviceYKActivity.f536bi.ad(hairdryerDeviceYKActivity.f539bl.k() + "", hairdryerDeviceYKActivity.f546bs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void al(HairdryerDeviceYKActivity hairdryerDeviceYKActivity, h hVar) {
        hairdryerDeviceYKActivity.bf.setText("正在结算请稍后");
        if (hVar.i().equals("结算中")) {
            r0.e.l(hairdryerDeviceYKActivity);
            new Handler(Looper.getMainLooper()).postDelayed(hairdryerDeviceYKActivity.new d(), 2000L);
        } else {
            r0.e.e();
            hairdryerDeviceYKActivity.bb.setVisibility(8);
            hairdryerDeviceYKActivity.f533ba.setVisibility(0);
            hairdryerDeviceYKActivity.bf.setVisibility(8);
            hairdryerDeviceYKActivity.f525as.setVisibility(8);
            hairdryerDeviceYKActivity.f526at.setVisibility(8);
            hairdryerDeviceYKActivity.f543bp = hVar;
            String str = String.format("预扣金额：%s元 \n消费金额：%s元 \n消费设备：%s \n消费时间：%s", hVar.j(), hVar.h(), hairdryerDeviceYKActivity.f541bn.e(), hVar.g());
            AppCompatTextView appCompatTextView = hairdryerDeviceYKActivity.f521ao;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
            hairdryerDeviceYKActivity.ak.setText("订单已结束");
            hairdryerDeviceYKActivity.p();
            hairdryerDeviceYKActivity.f534bg.setVisibility(0);
            hairdryerDeviceYKActivity.f535bh.setVisibility(0);
            r0.e.l(hairdryerDeviceYKActivity);
            hairdryerDeviceYKActivity.f538bk.ah();
        }
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        hairdryerDeviceYKActivity.bl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bk() {
        if (this.f540bm == null) {
            j.c().f("设备状态加载中，请稍候");
            return;
        }
        if (this.f547bt == 1) {
            this.bf.setEnabled(false);
            this.f550bw = false;
            b0.b bVar = this.f536bi;
            String strB = this.f541bn.b();
            String str = this.f539bl.k() + "";
            an anVar = this.f541bn;
            bVar.at(strB, str, anVar != null ? anVar.d() : "", this.f546bs);
            return;
        }
        aq aqVar = this.f544bq;
        if (aqVar != null && !aqVar.a().equals(this.f539bl.b())) {
            j.c().f("不能支付，其他人订单在使用中");
            return;
        }
        this.D = true;
        this.bf.setEnabled(false);
        this.bf.setBackgroundResource(ao.d.x);
        this.A = this.f540bm.h() == null ? r.a() : this.f540bm.h();
        if (App.get().getUserinfoBean().d().intValue() >= 0) {
            bx();
            return;
        }
        Integer numValueOf = Integer.valueOf(Math.abs(this.f539bl.d().intValue()));
        this.f552bz = numValueOf;
        if (numValueOf.intValue() % 1000 != 0) {
            this.f552bz = Integer.valueOf(((this.f552bz.intValue() + 9) / 10) * 10);
        }
        n.a(this.f539bl, this.f534bg, this.f552bz.toString(), this, 1, 2);
    }

    private void bl() {
        this.f526at.setVisibility(8);
        this.f522ap.setText("先使用\n后扣费");
        this.f522ap.setTextSize(18.0f);
        this.f525as.setText("设备使用完成后\n再扣账户余额或支付消费金额");
        this.f518al.setVisibility(8);
        this.be.setVisibility(8);
        int i = this.f547bt;
        if (i == -1) {
            this.bf.setText("使用设备");
            if (this.f539bl.d().intValue() < 0) {
                this.bf.setText("支付上次消费订单");
            }
        } else if (i == 1) {
            this.bf.setText("结束使用");
        }
        this.f520an.setVisibility(8);
        h hVar = this.f543bp;
        if (hVar != null) {
            String strH = hVar.h();
            String strE = this.f541bn.e();
            h hVar2 = this.f543bp;
            String str = String.format("消费金额：%s元 \n消费设备：%s \n消费时间：%s", strH, strE, hVar2 != null ? hVar2.g() : "");
            AppCompatTextView appCompatTextView = this.f521ao;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
        }
        this.f534bg.setText("去支付");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bw() {
        if (this.f540bm == null) {
            j.c().f("设备状态加载中，请稍候");
            return;
        }
        if (this.f547bt == 1) {
            this.bf.setEnabled(false);
            this.f550bw = false;
            b0.b bVar = this.f536bi;
            String strB = this.f541bn.b();
            String str = this.f539bl.k() + "";
            an anVar = this.f541bn;
            bVar.at(strB, str, anVar != null ? anVar.d() : "", this.f546bs);
            return;
        }
        aq aqVar = this.f544bq;
        if (aqVar != null && !aqVar.a().equals(this.f539bl.b())) {
            j.c().f("不能支付，其他人订单在使用中");
            return;
        }
        this.D = true;
        this.bf.setEnabled(false);
        this.bf.setBackgroundResource(ao.d.x);
        if (this.f539bl.d().intValue() + this.f539bl.c().intValue() >= this.f551bx.intValue()) {
            this.A = this.f540bm.h() == null ? r.a() : this.f540bm.h();
            bx();
            return;
        }
        this.f552bz = u(Integer.valueOf((this.f551bx.intValue() - this.f539bl.d().intValue()) - this.f539bl.c().intValue()));
        if (App.get().getSysParaBean().e().intValue() == 1) {
            n.a(this.f539bl, this.bf, String.valueOf(this.f552bz), this, 1, 2);
        } else {
            u0.a.a(this, "余额不足是否充值", "/member/recharge");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void bx() {
        boolean z;
        boolean zEquals;
        String strK = this.f540bm.k();
        String strD = this.f540bm.d();
        if (TextUtils.isEmpty(strK)) {
            strK = strD;
        }
        Dialog dialog = new Dialog(this);
        View viewInflate = LayoutInflater.from(this).inflate(ao.f.f83au, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.8d);
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        TextView textView = (TextView) viewInflate.findViewById(ao.e.u);
        TextView textView2 = (TextView) viewInflate.findViewById(ao.e.y);
        if (strK == null || strK.isEmpty()) {
            z = false;
            zEquals = false;
        } else {
            zEquals = strK.equals("49");
            z = strK.equals(BleErrorCode.VERSION);
        }
        if (zEquals) {
            textView.setEnabled(false);
            textView.setAlpha(0.5f);
            textView.setTextColor(getResources().getColor(ao.c.m));
        } else {
            textView.setEnabled(true);
            textView.setAlpha(1.0f);
            textView.setTextColor(getResources().getColor(ao.c.e));
        }
        if (z) {
            textView2.setEnabled(false);
            textView2.setAlpha(0.5f);
            textView2.setTextColor(getResources().getColor(ao.c.m));
        } else {
            textView2.setEnabled(true);
            textView2.setAlpha(1.0f);
            textView2.setTextColor(getResources().getColor(ao.c.e));
        }
        textView.setOnClickListener(new e(zEquals, dialog));
        textView2.setOnClickListener(new f(z, dialog));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setOnCancelListener(new g());
        dialog.show();
    }

    @Override // com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity
    public void at() {
        BigDecimal bigDecimalDivide;
        this.f527au.setVisibility(8);
        this.aj.setText(this.f541bn.e());
        String strK = this.f541bn.k();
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
        bigDecimalDivide = new BigDecimal(strK).divide(new BigDecimal("1000"), 10, RoundingMode.HALF_UP);
        if (this.f539bl != null) {
            try {
                BigDecimal bigDecimal2 = new BigDecimal(this.f539bl.d().toString());
                BigDecimal bigDecimal3 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalAdd = bigDecimal2.divide(bigDecimal3, 10, roundingMode).add(new BigDecimal(this.f539bl.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                this.f524ar.setText(String.format("(可用余额：%.3f元)", bigDecimalAdd));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f518al.setText(String.format("-%.3f元", bigDecimalDivide));
                    this.bf.setText("使用设备");
                } else {
                    this.f518al.setText(String.format("-%.3f元", bigDecimalAdd));
                    BigDecimal scale = bigDecimalDivide.subtract(bigDecimalAdd).setScale(3, RoundingMode.DOWN);
                    this.bf.setText("支付 ￥" + scale);
                }
            } catch (NumberFormatException unused2) {
                this.f524ar.setText("(可用余额：0.000元)");
            }
        } else {
            this.f524ar.setText("(可用余额：0.000元)");
        }
        String strK2 = this.f541bn.k();
        if (strK2 == null || strK2.isEmpty()) {
            this.f522ap.setText("0元");
        } else {
            try {
                if (strK2.contains(",")) {
                    strK2 = strK2.split(",")[0];
                }
                this.f522ap.setText(String.format("%.3f元", Double.valueOf(Double.parseDouble(strK2) / 1000.0d)));
                this.f551bx = Integer.valueOf(Integer.parseInt(strK2));
                if (this.f539bl.d().intValue() < this.f551bx.intValue()) {
                    this.f552bz = Integer.valueOf(this.f551bx.intValue() - this.f539bl.d().intValue());
                }
            } catch (NumberFormatException unused3) {
                this.f522ap.setText("0元");
            }
        }
        this.f547bt = -1;
        au();
        this.f536bi.ai(this.f539bl.k() + "", this.f541bn.b());
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        bl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bm(String str) {
        if (!"左路".equals(str) && "右路".equals(str)) {
            this.f548bu = 2;
        } else {
            this.f548bu = 1;
        }
        this.B = true;
        r0.e.m(this, "正在查询设备状态");
        this.f536bi.ai(this.f541bn.g(), this.f541bn.b());
    }

    @Override // com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity, com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        super.initData();
        at();
        this.f536bi.t(this.f539bl.k(), this.f541bn.d(), this.f539bl.b());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        this.f534bg.setOnClickListener(new a());
        this.f535bh.setOnClickListener(new b());
        this.bf.setOnClickListener(new c());
    }

    @Override // com.yhwl.myapplication.main.activity.hairdryer.HairdryerDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        super.n();
        this.f536bi.an().observe(this, new Observer() { // from class: bw.o
            public final void onChanged(Object obj) {
                HairdryerDeviceYKActivity.ad(this.a, (ar) obj);
            }
        });
        this.f536bi.ac().observe(this, new Observer() { // from class: bw.p
            public final void onChanged(Object obj) {
                HairdryerDeviceYKActivity.ae(this.a, (ap) obj);
            }
        });
        this.f536bi.ar().observe(this, new Observer() { // from class: bw.q
            public final void onChanged(Object obj) {
                HairdryerDeviceYKActivity.aj(this.a, (String) obj);
            }
        });
        this.f536bi.al().observe(this, new Observer() { // from class: bw.r
            public final void onChanged(Object obj) {
                HairdryerDeviceYKActivity.al(this.a, (x0.h) obj);
            }
        });
        this.f536bi.ab().observe(this, new Observer() { // from class: bw.s
            public final void onChanged(Object obj) {
                HairdryerDeviceYKActivity.ab(this.a, (x0.g) obj);
            }
        });
    }
}
