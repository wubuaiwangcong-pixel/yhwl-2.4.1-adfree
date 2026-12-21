package com.smartdigimkt.sdk.basead.ui.h5template;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.smartdigimkt.a2.e;
import com.smartdigimkt.b3.c;
import com.smartdigimkt.d0.s;
import com.smartdigimkt.h0.g;
import com.smartdigimkt.l2.f;
import com.smartdigimkt.n1.e0;
import com.smartdigimkt.n2.a;
import com.smartdigimkt.r4.k;
import com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView;
import com.smartdigimkt.sdk.basead.ui.CloseImageView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebContainerView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.smartdigimkt.u1.d;
import com.smartdigimkt.z.c0;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class WTWebViewSplashATView extends BaseSdkSplashATView {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f158o0 = 0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public WTWebContainerView f159m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public CloseImageView f160n0;

    public WTWebViewSplashATView(Context context) {
        super(context);
    }

    public final /* synthetic */ void a(View view) {
        a(9, true);
    }

    public final void b(g gVar) {
        gVar.a();
        CloseImageView closeImageView = this.f160n0;
        if (closeImageView != null) {
            closeImageView.setVisibility(0);
            this.f160n0.setAlpha(0.2f);
            this.f160n0.animate().alpha(1.0f).setDuration(300L).start();
        }
        a(new g("40002", "Adx template show fail without exception:" + gVar.a()));
        a(10, true);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSplashATView, com.smartdigimkt.sdk.basead.ui.BaseATView
    public void destroy() {
        super.destroy();
        WTWebContainerView wTWebContainerView = this.f159m0;
        if (wTWebContainerView != null) {
            wTWebContainerView.release();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public final void f() {
        LayoutInflater.from(getContext()).inflate(k.a(getContext(), "myoffer_h5_template_splash", "layout"), this);
        r();
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSplashATView, com.smartdigimkt.sdk.basead.ui.BaseATView
    public int getATViewType() {
        return 100;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public int impressionMaterialType() {
        return c0.a(this.c, this.b);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSplashATView
    public boolean needShowSplashEndCard() {
        return false;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public final void r() {
        super.r();
        setDontCountDown(true);
        v();
        WTWebContainerView wTWebContainerView = new WTWebContainerView(getContext(), this.c, this.b, new e(this));
        this.f159m0 = wTWebContainerView;
        d dVar = this.n;
        if (dVar != null) {
            dVar.m = wTWebContainerView;
        }
        Object aVar = null;
        try {
            c cVar = this.c;
            if (cVar != null) {
                ConcurrentHashMap concurrentHashMap = s.b;
                if (concurrentHashMap.containsKey(s.c(cVar))) {
                    WTWebView wTWebView = (WTWebView) concurrentHashMap.get(s.c(this.c));
                    if (wTWebView != null) {
                        aVar = wTWebView.getJsCommunicationObject();
                    }
                }
                if (aVar != null && (aVar instanceof a)) {
                    ((f) ((a) aVar)).b = this.n;
                    ((f) ((a) aVar)).a = new com.smartdigimkt.a2.f(this);
                }
                if (aVar != null || !(aVar instanceof a)) {
                    b(new g("40002", "empty jsCommunication"));
                }
                this.f159m0.init(aVar);
                this.f159m0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                addView(this.f159m0, 1);
                return;
            }
            HashMap map = s.a;
            aVar = new a();
            if (aVar != null) {
                ((f) ((a) aVar)).b = this.n;
                ((f) ((a) aVar)).a = new com.smartdigimkt.a2.f(this);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        if (aVar != null) {
        }
        b(new g("40002", "empty jsCommunication"));
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public final void s() {
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSplashATView
    public void setDontCountDown(boolean z) {
        super.setDontCountDown(true);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public final void t() {
    }

    public final void v() {
        CloseImageView closeImageView = (CloseImageView) findViewById(k.a(getContext(), "myoffer_btn_close_id", "id"));
        this.f160n0 = closeImageView;
        if (closeImageView == null) {
            return;
        }
        closeImageView.setVisibility(8);
        this.f160n0.setOnClickListener(new View.OnClickListener() { // from class: bi.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.b.a(view);
            }
        });
    }

    public WTWebViewSplashATView(Context context, com.smartdigimkt.a3.a aVar, c cVar, com.smartdigimkt.j1.a aVar2) {
        super(context, aVar, cVar, aVar2);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView, com.smartdigimkt.sdk.basead.ui.BaseSplashATView, com.smartdigimkt.sdk.basead.ui.BaseATView
    public final void a(int i) {
        super.a(i);
        WTWebContainerView wTWebContainerView = this.f159m0;
        if (wTWebContainerView != null) {
            e0 e0Var = this.o;
            wTWebContainerView.notifyInnerAdEvent(i, e0Var != null ? ((com.smartdigimkt.b2.c) e0Var).f : null);
        }
    }
}
