package com.yhwl.myapplication.good.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import ao.d;
import ao.e;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.good.activity.OrderDetailActivity;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;
import u0.g;
import u0.t;
import x0.s;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/myorder/detail")
public class OrderDetailActivity extends BaseActivity {
    public LinearLayout L;
    public AppCompatImageView ah;
    public AppCompatTextView ai;
    public AppCompatTextView aj;
    public AppCompatTextView ak;

    /* JADX INFO: renamed from: al, reason: collision with root package name */
    public AppCompatTextView f268al;

    /* JADX INFO: renamed from: am, reason: collision with root package name */
    public AppCompatTextView f269am;

    /* JADX INFO: renamed from: an, reason: collision with root package name */
    public AppCompatTextView f270an;

    /* JADX INFO: renamed from: aq, reason: collision with root package name */
    public s f271aq = null;

    /* JADX INFO: renamed from: ar, reason: collision with root package name */
    public String f272ar = "";

    public static /* synthetic */ void p(OrderDetailActivity orderDetailActivity, View view) {
        orderDetailActivity.getClass();
        orderDetailActivity.w(((Integer) view.getTag()).intValue());
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        s sVar = t.a(this.f272ar) ? new s() : (s) g.d(this.f272ar, s.class);
        this.f271aq = sVar;
        String strE = sVar.e();
        if (strE.indexOf(",") != -1) {
            String[] strArrSplit = strE.split(",");
            strE = strArrSplit.length > 0 ? strArrSplit[0] : "";
        }
        q0.g.g().c("https://advapi.icoreedu.com" + strE, this.ah);
        this.ai.setText(this.f271aq.d());
        this.aj.setText(this.f271aq.a() + " 积分");
        this.ak.setText("兑换编号：" + this.f271aq.f());
        this.f268al.setText("兑换时间：" + this.f271aq.g());
        this.f269am.setText("实际支付：" + this.f271aq.a() + "积分");
        this.f270an.setText("支付状态：已支付");
        x();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.p);
        this.ah = findViewById(e.f46bq);
        this.ai = findViewById(e.f3);
        this.aj = findViewById(e.G2);
        this.ak = findViewById(e.v2);
        this.f268al = findViewById(e.A2);
        this.f269am = findViewById(e.y2);
        this.f270an = findViewById(e.X2);
        this.L = (LinearLayout) findViewById(e.ae);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(String str, String str2, int i, int i2) {
        int i3 = i2 > 0 ? 20 : 8;
        AppCompatTextView appCompatTextView = new AppCompatTextView(this);
        appCompatTextView.setText(str);
        appCompatTextView.setTextSize(13.0f);
        appCompatTextView.setTextColor(-9868951);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = i3;
        appCompatTextView.setLayoutParams(layoutParams);
        this.L.addView(appCompatTextView);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = 4;
        linearLayout.setLayoutParams(layoutParams2);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(this);
        appCompatTextView2.setText(str2);
        appCompatTextView2.setTextSize(15.0f);
        appCompatTextView2.setTextColor(-13421773);
        appCompatTextView2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(appCompatTextView2);
        if (i != 0) {
            Button button = new Button(this);
            button.setText("复制");
            button.setTextColor(-1);
            button.setTextSize(13.0f);
            button.setBackgroundResource(d.a);
            button.setMinWidth(0);
            button.setMinimumWidth(0);
            button.setMinHeight(0);
            button.setMinimumHeight(0);
            button.setPadding(20, 6, 20, 6);
            button.setTag(Integer.valueOf(i));
            button.setOnClickListener(new View.OnClickListener() { // from class: br.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OrderDetailActivity.p(this.b, view);
                }
            });
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(v(56), v(26));
            layoutParams3.leftMargin = v(8);
            button.setLayoutParams(layoutParams3);
            linearLayout.addView(button);
        }
        this.L.addView(linearLayout);
    }

    public final int v(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(int i) {
        String strH;
        String str;
        if (i == 1) {
            strH = this.f271aq.b();
            str = "兑换码已复制";
        } else if (i == 2) {
            strH = this.f271aq.c();
            str = "兑换卡号已复制";
        } else {
            strH = this.f271aq.h();
            str = "兑换地址已复制";
        }
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
        if (clipboardManager != null && strH != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, strH));
        }
        Toast.makeText((Context) this, (CharSequence) str, 0).show();
    }

    public final void x() {
        String[] strArr = {"商品名称", "兑换码", "兑换卡号", "兑换地址"};
        String[] strArr2 = {this.f271aq.d(), this.f271aq.b(), this.f271aq.c(), this.f271aq.h()};
        int[] iArr = {0, 1, 2, 3};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            String str = strArr2[i];
            if (!(str == null ? "" : str.trim()).isEmpty()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (arrayList.isEmpty()) {
            this.L.setVisibility(8);
            return;
        }
        this.L.setVisibility(0);
        this.L.removeAllViews();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            int iIntValue = ((Integer) arrayList.get(i2)).intValue();
            q(strArr[iIntValue], strArr2[iIntValue], iArr[iIntValue], i2);
        }
    }
}
