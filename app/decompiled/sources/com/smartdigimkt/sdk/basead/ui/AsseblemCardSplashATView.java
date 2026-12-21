package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.smartdigimkt.a3.a;
import com.smartdigimkt.b3.c;
import com.smartdigimkt.b3.e;
import com.smartdigimkt.i2.r;
import com.smartdigimkt.i3.m;
import com.smartdigimkt.i3.o;
import com.smartdigimkt.n1.g2;
import com.smartdigimkt.n1.l;
import com.smartdigimkt.n1.n;
import com.smartdigimkt.n1.s;
import com.smartdigimkt.o3.d;
import com.smartdigimkt.r4.k;
import com.smartdigimkt.sdk.basead.ui.component.RoundImageView;
import com.smartdigimkt.z.c0;
import com.smartdigimkt.z.d0;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class AsseblemCardSplashATView extends BaseNewStyleSDKSplashATView {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public TextView f108o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public TextView f109p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public TextView f110q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public RoundImageView f111r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public SplashShakeTextHintView f112s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public ImageView f113t0;

    public AsseblemCardSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public final void f() {
        View viewInflate = this.f118m0 > this.f119n0 ? LayoutInflater.from(getContext()).inflate(k.a(getContext(), "myoffer_splash_ad_layout_asseblem_card_horizontal", "layout"), this) : LayoutInflater.from(getContext()).inflate(k.a(getContext(), "myoffer_splash_ad_layout_asseblem_card_vertical", "layout"), this);
        r();
        r rVar = this.T;
        if (rVar != null) {
            rVar.c = -102;
            rVar.l = new l(this);
            rVar.a(getContext(), viewInflate);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public final void q() {
        this.l0 = true;
        FrameLayout frameLayout = (FrameLayout) findViewById(k.a(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        RoundImageView roundImageView = (RoundImageView) findViewById(k.a(getContext(), "myoffer_splash_bg", "id"));
        frameLayout.removeAllViews();
        WrapRoundImageView wrapRoundImageView = new WrapRoundImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        wrapRoundImageView.setLayoutParams(layoutParams);
        wrapRoundImageView.setNeedRadiu(false);
        wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        wrapRoundImageView.setVisibility(4);
        frameLayout.addView(wrapRoundImageView, layoutParams);
        frameLayout.setVisibility(0);
        roundImageView.setNeedRadiu(false);
        roundImageView.setVisibility(0);
        if (TextUtils.isEmpty(this.c.f)) {
            roundImageView.setBackgroundColor(Color.parseColor("#EFEFEF"));
            return;
        }
        m.a(getContext()).a(new o(1, this.c.f), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new com.smartdigimkt.n1.r(this, frameLayout, wrapRoundImageView, roundImageView));
        if (this.b.s.e != 1) {
            this.j.add(wrapRoundImageView);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public final void s() {
        this.f108o0 = (TextView) findViewById(k.a(getContext(), "myoffer_splash_ad_title", "id"));
        this.f109p0 = (TextView) findViewById(k.a(getContext(), "myoffer_splash_desc", "id"));
        this.f110q0 = (TextView) findViewById(k.a(getContext(), "myoffer_splash_cta_text", "id"));
        this.f111r0 = (RoundImageView) findViewById(k.a(getContext(), "myoffer_splash_icon", "id"));
        this.m = findViewById(k.a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        this.f112s0 = (SplashShakeTextHintView) findViewById(k.a(getContext(), "myoffer_splash_cta_shake", "id"));
        this.f113t0 = (ImageView) findViewById(k.a(getContext(), "myoffer_splash_ambience_bg", "id"));
        if (TextUtils.isEmpty(this.c.e)) {
            d.a(0, 0, this.f111r0);
        } else {
            this.f111r0.setVisibility(0);
            this.f111r0.setNeedRadiu(true);
            this.f111r0.setRadiusInDip(12);
            int i = this.f111r0.getLayoutParams().width;
            m.a(getContext()).a(new o(1, this.c.e), i, i, new com.smartdigimkt.n1.m(this));
        }
        if (TextUtils.isEmpty(this.c.c)) {
            d.a(0, 0, this.f108o0);
        } else {
            this.f108o0.setText(this.c.c);
            this.f108o0.setVisibility(0);
        }
        if (this.f109p0 != null) {
            if (TextUtils.isEmpty(this.c.d)) {
                this.f109p0.setVisibility(8);
            } else {
                this.f109p0.setText(this.c.d);
            }
        }
        View view = this.m;
        if (view != null) {
            this.j.add(view);
        }
        if (c0.d(this.b)) {
            TextView textView = this.f110q0;
            if (textView != null) {
                textView.setVisibility(8);
            }
            SplashShakeTextHintView splashShakeTextHintView = this.f112s0;
            if (splashShakeTextHintView != null) {
                if (this.f118m0 > this.f119n0) {
                    splashShakeTextHintView.setTextSize(17);
                }
                this.f112s0.setVisibility(0);
                SplashShakeTextHintView splashShakeTextHintView2 = this.f112s0;
                e eVar = this.b.s;
                c cVar = this.c;
                splashShakeTextHintView2.setShakeSetting(eVar, cVar.o, cVar);
                this.f112s0.setOnShakeListener((g2) new n(this), this.b.s);
            }
        } else {
            if (this.f110q0 != null && this.f118m0 > this.f119n0) {
                if (TextUtils.isEmpty(this.c.h)) {
                    this.f110q0.setText(c0.a(getContext(), this.c));
                } else {
                    this.f110q0.setText(this.c.h);
                }
            }
            SplashShakeTextHintView splashShakeTextHintView3 = this.f112s0;
            if (splashShakeTextHintView3 != null) {
                splashShakeTextHintView3.setVisibility(8);
            }
        }
        if (this.f113t0 != null) {
            String strB = com.smartdigimkt.m1.d.a().b("sp_am_bg_and");
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            d0.a().a(new o(3, strB), -1, -1, new com.smartdigimkt.n1.o(this));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public final void t() {
        int i = this.b.s.R;
        this.A = new s(this);
        c();
    }

    public AsseblemCardSplashATView(Context context, a aVar, c cVar, com.smartdigimkt.j1.a aVar2) {
        super(context, aVar, cVar, aVar2);
    }
}
