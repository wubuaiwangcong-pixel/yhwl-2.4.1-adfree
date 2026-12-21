package com.yhwl.myapplication.main.activity.waterheater;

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
import com.yhwl.myapplication.main.activity.RecentlyUsedActivity;
import com.yhwl.myapplication.main.activity.waterheater.OCTDeviceYKActivity;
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
@Route(path = "/device/detail/OCTYK")
public class OCTDeviceYKActivity extends OCTDeviceActivity {
    public Integer F = 0;
    public Boolean G = Boolean.TRUE;

    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r7v10, types: [android.app.Activity, com.yhwl.myapplication.main.activity.waterheater.OCTDeviceActivity, com.yhwl.myapplication.main.activity.waterheater.OCTDeviceYKActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean().f().intValue() != 8 || OCTDeviceYKActivity.this.f574bl.d().intValue() >= 0) {
                OCTDeviceYKActivity.this.finish();
                return;
            }
            ?? r7 = OCTDeviceYKActivity.this;
            if (r7.f578bp == null) {
                r7.finish();
                return;
            }
            r7.f587bz = Integer.valueOf(Math.abs(r7.f574bl.d().intValue()));
            if (OCTDeviceYKActivity.this.f587bz.intValue() % 1000 != 0) {
                OCTDeviceYKActivity oCTDeviceYKActivity = OCTDeviceYKActivity.this;
                oCTDeviceYKActivity.f587bz = Integer.valueOf(((oCTDeviceYKActivity.f587bz.intValue() + 9) / 10) * 10);
            }
            OCTDeviceYKActivity oCTDeviceYKActivity2 = OCTDeviceYKActivity.this;
            n.a(oCTDeviceYKActivity2.f574bl, oCTDeviceYKActivity2.f569bg, oCTDeviceYKActivity2.f587bz.toString(), OCTDeviceYKActivity.this, 1, 2);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            App.get().start("/device/orderdetail", "data_json", u0.g.f(OCTDeviceYKActivity.this.f578bp));
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
                OCTDeviceYKActivity.this.bw();
            } else {
                OCTDeviceYKActivity.this.bk();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OCTDeviceYKActivity.this.F.intValue() >= 3) {
                j.c().f("结束消费异常，请去个人中心查看记录");
                OCTDeviceYKActivity.this.F = 0;
                OCTDeviceYKActivity.this.finish();
                return;
            }
            OCTDeviceYKActivity.this.f571bi.ad(OCTDeviceYKActivity.this.f574bl.k() + "", OCTDeviceYKActivity.this.f581bs);
            Integer unused = OCTDeviceYKActivity.this.F;
            OCTDeviceYKActivity oCTDeviceYKActivity = OCTDeviceYKActivity.this;
            oCTDeviceYKActivity.F = Integer.valueOf(oCTDeviceYKActivity.F.intValue() + 1);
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
            OCTDeviceYKActivity.this.bm("左路");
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
            OCTDeviceYKActivity.this.bm("右路");
        }
    }

    public class g implements DialogInterface.OnCancelListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            OCTDeviceYKActivity.this.bf.setEnabled(true);
            OCTDeviceYKActivity.this.bf.setBackgroundResource(ao.d.w);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ag(OCTDeviceYKActivity oCTDeviceYKActivity, h hVar) {
        oCTDeviceYKActivity.bf.setText("正在结算请稍后");
        if (hVar.i().equals("结算中")) {
            r0.e.l(oCTDeviceYKActivity);
            new Handler(Looper.getMainLooper()).postDelayed(oCTDeviceYKActivity.new d(), 2000L);
        } else {
            r0.e.e();
            oCTDeviceYKActivity.bb.setVisibility(8);
            oCTDeviceYKActivity.f568ba.setVisibility(0);
            oCTDeviceYKActivity.bf.setVisibility(8);
            oCTDeviceYKActivity.f560as.setVisibility(8);
            oCTDeviceYKActivity.f561at.setVisibility(8);
            oCTDeviceYKActivity.f578bp = hVar;
            String str = String.format("预扣金额：%s元 \n消费金额：%s元 \n消费设备：%s \n消费时间：%s", hVar.j(), hVar.h(), oCTDeviceYKActivity.f576bn.e(), hVar.g());
            AppCompatTextView appCompatTextView = oCTDeviceYKActivity.f556ao;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
            oCTDeviceYKActivity.ak.setText("订单已结束");
            oCTDeviceYKActivity.f569bg.setVisibility(0);
            oCTDeviceYKActivity.f570bh.setVisibility(0);
            oCTDeviceYKActivity.p();
            r0.e.l(oCTDeviceYKActivity);
            oCTDeviceYKActivity.f573bk.ah();
        }
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        oCTDeviceYKActivity.bl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ah(final OCTDeviceYKActivity oCTDeviceYKActivity, ar arVar) {
        oCTDeviceYKActivity.f575bm = arVar;
        r0.e.e();
        if (oCTDeviceYKActivity.B) {
            oCTDeviceYKActivity.B = false;
            System.out.println("bean:" + arVar.toString());
            System.out.println("router:" + oCTDeviceYKActivity.f583bu);
            if (arVar.k().equals("0")) {
                oCTDeviceYKActivity.bf.setEnabled(false);
                r0.e.m(oCTDeviceYKActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bx.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        OCTDeviceYKActivity oCTDeviceYKActivity2 = this.b;
                        oCTDeviceYKActivity2.f571bi.u(oCTDeviceYKActivity2.f576bn.b(), oCTDeviceYKActivity2.f574bl.k() + "", oCTDeviceYKActivity2.f574bl.b() + "", oCTDeviceYKActivity2.f576bn.d(), String.valueOf(oCTDeviceYKActivity2.f583bu));
                    }
                }, 2000L);
            } else if (oCTDeviceYKActivity.f583bu.intValue() == 1 && arVar.k().equals("34")) {
                oCTDeviceYKActivity.bf.setEnabled(false);
                r0.e.m(oCTDeviceYKActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bx.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        OCTDeviceYKActivity oCTDeviceYKActivity2 = this.b;
                        oCTDeviceYKActivity2.f571bi.u(oCTDeviceYKActivity2.f576bn.b(), oCTDeviceYKActivity2.f574bl.k() + "", oCTDeviceYKActivity2.f574bl.b() + "", oCTDeviceYKActivity2.f576bn.d(), String.valueOf(oCTDeviceYKActivity2.f583bu));
                    }
                }, 2000L);
            } else if (oCTDeviceYKActivity.f583bu.intValue() == 2 && arVar.k().equals("33")) {
                oCTDeviceYKActivity.bf.setEnabled(false);
                r0.e.m(oCTDeviceYKActivity, "正在下发订单");
                new Handler().postDelayed(new Runnable() { // from class: bx.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        OCTDeviceYKActivity oCTDeviceYKActivity2 = this.b;
                        oCTDeviceYKActivity2.f571bi.u(oCTDeviceYKActivity2.f576bn.b(), oCTDeviceYKActivity2.f574bl.k() + "", oCTDeviceYKActivity2.f574bl.b() + "", oCTDeviceYKActivity2.f576bn.d(), String.valueOf(oCTDeviceYKActivity2.f583bu));
                    }
                }, 2000L);
            } else {
                u0.a.i(oCTDeviceYKActivity, "设备状态更新！！！请重新扫码使用");
            }
        }
        if (oCTDeviceYKActivity.f575bm.e().trim().equals("0")) {
            u0.a.i(oCTDeviceYKActivity, "设备已禁用，请与管理员联系");
        }
        if (oCTDeviceYKActivity.f582bt == 1 && oCTDeviceYKActivity.f580br.booleanValue()) {
            if (r.b(arVar.h(), oCTDeviceYKActivity.A)) {
                String str = oCTDeviceYKActivity.f581bs;
                if (str == null || str.isEmpty() || "null".equals(oCTDeviceYKActivity.f581bs)) {
                    r0.e.e();
                    j.c().f("订单信息异常，请重试");
                    oCTDeviceYKActivity.finish();
                    return;
                }
                oCTDeviceYKActivity.f571bi.r(oCTDeviceYKActivity.f575bm.b(), String.valueOf(oCTDeviceYKActivity.f574bl.k()), oCTDeviceYKActivity.f575bm.a(), oCTDeviceYKActivity.f581bs);
            } else {
                oCTDeviceYKActivity.bf.setEnabled(true);
                oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
            }
            oCTDeviceYKActivity.f580br = Boolean.FALSE;
            r0.e.e();
        }
        if (oCTDeviceYKActivity.f582bt == -1) {
            if (oCTDeviceYKActivity.f575bm.i().contains("0")) {
                u0.a.i(oCTDeviceYKActivity, "设备离线，请稍后重试");
                return;
            }
            oCTDeviceYKActivity.ak.setText(oCTDeviceYKActivity.f575bm.j());
            String strK = oCTDeviceYKActivity.f575bm.k();
            strK.getClass();
            switch (strK) {
                case "0":
                    oCTDeviceYKActivity.bf.setEnabled(true);
                    oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                    break;
                case "2":
                    oCTDeviceYKActivity.ak.setText(oCTDeviceYKActivity.f575bm.j());
                    u0.a.i(oCTDeviceYKActivity, oCTDeviceYKActivity.f575bm.c());
                    break;
                case "33":
                    oCTDeviceYKActivity.bf.setEnabled(true);
                    oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                    break;
                case "34":
                    oCTDeviceYKActivity.bf.setEnabled(true);
                    oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                    break;
                case "35":
                    x0.g gVar = oCTDeviceYKActivity.f577bo;
                    if (gVar != null && gVar.a().equals("0")) {
                        oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.x);
                        oCTDeviceYKActivity.bf.setEnabled(false);
                        break;
                    } else {
                        oCTDeviceYKActivity.bf.setEnabled(true);
                        oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                        break;
                    }
                    break;
                case "48":
                    oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.x);
                    oCTDeviceYKActivity.bf.setEnabled(false);
                    break;
                case "52":
                    x0.g gVar2 = oCTDeviceYKActivity.f577bo;
                    if (gVar2 != null && gVar2.a().equals("0")) {
                        oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.x);
                        oCTDeviceYKActivity.bf.setEnabled(false);
                        break;
                    } else {
                        oCTDeviceYKActivity.bf.setEnabled(true);
                        oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                        break;
                    }
                    break;
                case "53":
                    x0.g gVar3 = oCTDeviceYKActivity.f577bo;
                    if (gVar3 != null && gVar3.a().equals("0")) {
                        oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.x);
                        oCTDeviceYKActivity.bf.setEnabled(false);
                        break;
                    } else {
                        oCTDeviceYKActivity.bf.setEnabled(true);
                        oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
                        break;
                    }
                    break;
                default:
                    oCTDeviceYKActivity.f585bw = true;
                    oCTDeviceYKActivity.f571bi.t(oCTDeviceYKActivity.f574bl.k(), oCTDeviceYKActivity.f576bn.d(), oCTDeviceYKActivity.f574bl.b());
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ai(final OCTDeviceYKActivity oCTDeviceYKActivity, ap apVar) {
        oCTDeviceYKActivity.bd.setVisibility(8);
        oCTDeviceYKActivity.f567az.setVisibility(8);
        oCTDeviceYKActivity.bb.setVisibility(0);
        String strValueOf = String.valueOf(((double) oCTDeviceYKActivity.f586bx.intValue()) / 1000.0d);
        oCTDeviceYKActivity.f555an.setText("已预付 " + strValueOf + "元");
        oCTDeviceYKActivity.f565ax.setText("设备名称：" + oCTDeviceYKActivity.f576bn.e());
        oCTDeviceYKActivity.f566ay.setText("设备类型：" + oCTDeviceYKActivity.f576bn.c());
        oCTDeviceYKActivity.f581bs = apVar != null ? apVar.a() : "";
        oCTDeviceYKActivity.f582bt = 1;
        oCTDeviceYKActivity.ak.setText("订单使用中");
        oCTDeviceYKActivity.bf.setText("结束使用");
        oCTDeviceYKActivity.bf.setEnabled(true);
        oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
        oCTDeviceYKActivity.bf.setVisibility(0);
        RecentlyUsedActivity.ah(oCTDeviceYKActivity.f576bn);
        r0.e.l(oCTDeviceYKActivity);
        oCTDeviceYKActivity.f572bj.f(oCTDeviceYKActivity.f574bl.k(), oCTDeviceYKActivity.f574bl.b(), 1, 18, App.get().getPointRuleInfoBean().stream().filter(new Predicate() { // from class: bx.m
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return OCTDeviceYKActivity.aj((x0.t) obj);
            }
        }).findFirst().get().b());
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: bx.n
            @Override // java.lang.Runnable
            public final void run() {
                OCTDeviceYKActivity oCTDeviceYKActivity2 = this.b;
                oCTDeviceYKActivity2.f571bi.v(String.valueOf(oCTDeviceYKActivity2.f576bn.g()), oCTDeviceYKActivity2.f576bn.d(), oCTDeviceYKActivity2.f576bn.b());
            }
        }, 1000L);
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        oCTDeviceYKActivity.bl();
    }

    public static /* synthetic */ boolean aj(t tVar) {
        return tVar.a().intValue() == 18;
    }

    public static /* synthetic */ void ak(OCTDeviceYKActivity oCTDeviceYKActivity, String str) {
        oCTDeviceYKActivity.f582bt = 2;
        oCTDeviceYKActivity.f571bi.ad(oCTDeviceYKActivity.f574bl.k() + "", oCTDeviceYKActivity.f581bs);
    }

    public static /* synthetic */ void al(OCTDeviceYKActivity oCTDeviceYKActivity, x0.g gVar) {
        oCTDeviceYKActivity.f577bo = gVar;
        if (!gVar.a().equals("0")) {
            oCTDeviceYKActivity.bd.setVisibility(8);
            oCTDeviceYKActivity.f567az.setVisibility(8);
            oCTDeviceYKActivity.bb.setVisibility(0);
            String strValueOf = String.valueOf(((double) oCTDeviceYKActivity.f586bx.intValue()) / 1000.0d);
            oCTDeviceYKActivity.f555an.setText("已预付 " + strValueOf + "元");
            oCTDeviceYKActivity.f565ax.setText("设备名称：" + oCTDeviceYKActivity.f576bn.e());
            oCTDeviceYKActivity.f566ay.setText("设备类型：" + oCTDeviceYKActivity.f576bn.c());
            oCTDeviceYKActivity.f581bs = gVar.a();
            oCTDeviceYKActivity.f582bt = 1;
            oCTDeviceYKActivity.ak.setText("订单使用中");
            oCTDeviceYKActivity.bf.setText("结束使用");
            oCTDeviceYKActivity.bf.setEnabled(true);
            oCTDeviceYKActivity.bf.setBackgroundResource(ao.d.w);
            oCTDeviceYKActivity.bf.setVisibility(0);
        }
        if (oCTDeviceYKActivity.G.booleanValue()) {
            oCTDeviceYKActivity.G = Boolean.FALSE;
            oCTDeviceYKActivity.f571bi.ai(oCTDeviceYKActivity.f574bl.k() + "", oCTDeviceYKActivity.f576bn.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bk() {
        if (this.f575bm == null) {
            j.c().f("设备状态加载中，请稍候");
            return;
        }
        if (this.f582bt == 1) {
            this.bf.setEnabled(false);
            this.f585bw = false;
            b0.b bVar = this.f571bi;
            String strB = this.f576bn.b();
            String str = this.f574bl.k() + "";
            an anVar = this.f576bn;
            bVar.at(strB, str, anVar != null ? anVar.d() : "", this.f581bs);
            return;
        }
        aq aqVar = this.f579bq;
        if (aqVar != null && !aqVar.a().equals(this.f574bl.b())) {
            j.c().f("不能支付，其他人订单在使用中");
            return;
        }
        this.D = true;
        this.bf.setEnabled(false);
        this.bf.setBackgroundResource(ao.d.x);
        this.A = this.f575bm.h() == null ? r.a() : this.f575bm.h();
        if (App.get().getUserinfoBean().d().intValue() >= 0) {
            bx();
            return;
        }
        Integer numValueOf = Integer.valueOf(Math.abs(this.f574bl.d().intValue()));
        this.f587bz = numValueOf;
        if (numValueOf.intValue() % 1000 != 0) {
            this.f587bz = Integer.valueOf(((this.f587bz.intValue() + 9) / 10) * 10);
        }
        n.a(this.f574bl, this.f569bg, this.f587bz.toString(), this, 1, 2);
    }

    private void bl() {
        this.f561at.setVisibility(8);
        this.f557ap.setText("先使用\n后扣费");
        this.f557ap.setTextSize(18.0f);
        this.f560as.setText("设备使用完成后\n再扣账户余额或支付消费金额");
        this.f553al.setVisibility(8);
        this.be.setVisibility(8);
        int i = this.f582bt;
        if (i == -1) {
            this.bf.setText("使用设备");
            if (this.f574bl.d().intValue() < 0) {
                this.bf.setText("支付上次消费订单");
            }
        } else if (i == 1) {
            this.bf.setText("结束使用");
        }
        this.f555an.setVisibility(8);
        h hVar = this.f578bp;
        if (hVar != null) {
            String strH = hVar.h();
            String strE = this.f576bn.e();
            h hVar2 = this.f578bp;
            String str = String.format("消费金额：%s元 \n消费设备：%s \n消费时间：%s", strH, strE, hVar2 != null ? hVar2.g() : "");
            AppCompatTextView appCompatTextView = this.f556ao;
            if (appCompatTextView != null) {
                appCompatTextView.setText(str);
            }
        }
        this.f569bg.setText("去支付");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bm(String str) {
        if (!"左路".equals(str) && "右路".equals(str)) {
            this.f583bu = 2;
        } else {
            this.f583bu = 1;
        }
        this.B = true;
        r0.e.m(this, "正在查询设备状态");
        this.f571bi.ai(this.f576bn.g(), this.f576bn.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void bw() {
        if (this.f575bm == null) {
            j.c().f("设备状态加载中，请稍候");
            return;
        }
        if (this.f582bt == 1) {
            this.bf.setEnabled(false);
            this.f585bw = false;
            b0.b bVar = this.f571bi;
            String strB = this.f576bn.b();
            String str = this.f574bl.k() + "";
            an anVar = this.f576bn;
            bVar.at(strB, str, anVar != null ? anVar.d() : "", this.f581bs);
            return;
        }
        aq aqVar = this.f579bq;
        if (aqVar != null && !aqVar.a().equals(this.f574bl.b())) {
            j.c().f("不能支付，其他人订单在使用中");
            return;
        }
        this.D = true;
        this.bf.setEnabled(false);
        this.bf.setBackgroundResource(ao.d.x);
        if (this.f574bl.d().intValue() + this.f574bl.c().intValue() >= this.f586bx.intValue()) {
            this.A = this.f575bm.h() == null ? r.a() : this.f575bm.h();
            bx();
            return;
        }
        this.f587bz = u(Integer.valueOf((this.f586bx.intValue() - this.f574bl.d().intValue()) - this.f574bl.c().intValue()));
        if (App.get().getSysParaBean().e().intValue() == 1) {
            n.a(this.f574bl, this.bf, String.valueOf(this.f587bz), this, 1, 2);
        } else {
            u0.a.a(this, "余额不足是否充值", "/member/recharge");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void bx() {
        boolean z;
        boolean zEquals;
        String strK = this.f575bm.k();
        String strD = this.f575bm.d();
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
            zEquals = strK.equals("33");
            z = strK.equals("34");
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

    @Override // com.yhwl.myapplication.main.activity.waterheater.OCTDeviceActivity
    public void at() {
        BigDecimal bigDecimalDivide;
        this.f562au.setVisibility(8);
        this.aj.setText(this.f576bn.e());
        String strK = this.f576bn.k();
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
        if (this.f574bl != null) {
            try {
                BigDecimal bigDecimal2 = new BigDecimal(this.f574bl.d().toString());
                BigDecimal bigDecimal3 = new BigDecimal("1000");
                RoundingMode roundingMode = RoundingMode.HALF_UP;
                BigDecimal bigDecimalAdd = bigDecimal2.divide(bigDecimal3, 10, roundingMode).add(new BigDecimal(this.f574bl.c().toString()).divide(new BigDecimal("1000"), 10, roundingMode));
                this.f559ar.setText(String.format("(可用余额：%.3f元)", bigDecimalAdd));
                if (bigDecimalAdd.compareTo(bigDecimalDivide) >= 0) {
                    this.f553al.setText(String.format("-%.3f元", bigDecimalDivide));
                    this.bf.setText("使用设备");
                } else {
                    this.f553al.setText(String.format("-%.3f元", bigDecimalAdd));
                    BigDecimal scale = bigDecimalDivide.subtract(bigDecimalAdd).setScale(3, RoundingMode.DOWN);
                    this.bf.setText("支付 ￥" + scale);
                }
            } catch (NumberFormatException unused2) {
                this.f559ar.setText("(可用余额：0.000元)");
            }
        } else {
            this.f559ar.setText("(可用余额：0.000元)");
        }
        String strK2 = this.f576bn.k();
        if (strK2 == null || strK2.isEmpty()) {
            this.f557ap.setText("0元");
        } else {
            try {
                if (strK2.contains(",")) {
                    strK2 = strK2.split(",")[0];
                }
                this.f557ap.setText(String.format("%.3f元", Double.valueOf(Double.parseDouble(strK2) / 1000.0d)));
                this.f586bx = Integer.valueOf(Integer.parseInt(strK2));
                if (this.f574bl.d().intValue() < this.f586bx.intValue()) {
                    this.f587bz = Integer.valueOf(this.f586bx.intValue() - this.f574bl.d().intValue());
                }
            } catch (NumberFormatException unused3) {
                this.f557ap.setText("0元");
            }
        }
        this.f582bt = -1;
        au();
        this.f571bi.ai(this.f574bl.k() + "", this.f576bn.b());
        if (App.get().getSysParaBean() == null || App.get().getSysParaBean().f().intValue() != 8) {
            return;
        }
        bl();
    }

    @Override // com.yhwl.myapplication.main.activity.waterheater.OCTDeviceActivity, com.yhwl.myapplication.zcom.base.BaseDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        super.initData();
        at();
        this.f571bi.t(this.f574bl.k(), this.f576bn.d(), this.f574bl.b());
    }

    @Override // com.yhwl.myapplication.main.activity.waterheater.OCTDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
        super.m();
        this.f569bg.setOnClickListener(new a());
        this.f570bh.setOnClickListener(new b());
        this.bf.setOnClickListener(new c());
    }

    @Override // com.yhwl.myapplication.main.activity.waterheater.OCTDeviceActivity, com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
        super.n();
        this.f571bi.an().observe(this, new Observer() { // from class: bx.h
            public final void onChanged(Object obj) {
                OCTDeviceYKActivity.ah(this.a, (x0.ar) obj);
            }
        });
        this.f571bi.ac().observe(this, new Observer() { // from class: bx.i
            public final void onChanged(Object obj) {
                OCTDeviceYKActivity.ai(this.a, (x0.ap) obj);
            }
        });
        this.f571bi.ar().observe(this, new Observer() { // from class: bx.j
            public final void onChanged(Object obj) {
                OCTDeviceYKActivity.ak(this.a, (String) obj);
            }
        });
        this.f571bi.al().observe(this, new Observer() { // from class: bx.k
            public final void onChanged(Object obj) {
                OCTDeviceYKActivity.ag(this.a, (x0.h) obj);
            }
        });
        this.f571bi.ab().observe(this, new Observer() { // from class: bx.l
            public final void onChanged(Object obj) {
                OCTDeviceYKActivity.al(this.a, (x0.g) obj);
            }
        });
    }
}
