package com.smartdigimkt.t4;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.n1.i3;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class x implements SDMNativeAd {
    public final a a = new a();
    public final com.smartdigimkt.e1.g b;
    public final com.smartdigimkt.h1.k c;
    public boolean d;
    public WeakReference e;
    public volatile boolean f;
    public SDMNativeAdListener g;

    public x(com.smartdigimkt.e1.g gVar) {
        com.smartdigimkt.h1.o oVar;
        com.smartdigimkt.e1.e eVar;
        this.b = gVar;
        if (((com.smartdigimkt.e1.d) gVar).i != null) {
            Context context = ((com.smartdigimkt.e1.d) gVar).b;
            com.smartdigimkt.b3.b bVar = ((com.smartdigimkt.e1.d) gVar).e;
            com.smartdigimkt.a3.a aVar = ((com.smartdigimkt.e1.d) gVar).c;
            boolean z = gVar.p;
            oVar = z ? new com.smartdigimkt.h1.o(context, bVar, aVar, z) : new com.smartdigimkt.h1.l(context, bVar, aVar, z);
        } else {
            oVar = null;
        }
        if (oVar != null && (eVar = ((com.smartdigimkt.e1.d) gVar).d) != null) {
            int i = eVar.h;
            int i2 = eVar.i;
            ((com.smartdigimkt.h1.p) oVar).j = i;
            ((com.smartdigimkt.h1.p) oVar).k = i2;
            ((com.smartdigimkt.h1.p) oVar).l = eVar.m;
            boolean z2 = eVar.a == 0;
            ((com.smartdigimkt.h1.p) oVar).g = z2;
            i3 i3Var = ((com.smartdigimkt.h1.k) oVar).s;
            if (i3Var != null) {
                i3Var.setIsMuted(z2);
            }
            ((com.smartdigimkt.h1.p) oVar).h = ((com.smartdigimkt.e1.d) gVar).d.n;
        }
        this.c = oVar;
        this.d = false;
    }

    public static boolean a(x xVar) {
        return (xVar.f || xVar.g == null) ? false : true;
    }

    public final void destroy() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.g = null;
        com.smartdigimkt.h1.k kVar = this.c;
        if (kVar != null) {
            kVar.e();
        }
    }

    public final View generateShakeViewContainer() {
        return this.c.b();
    }

    public final String getAdChoiceIconUrl() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).g : "";
    }

    public final int getAdImageHeight() {
        int i;
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        if (lVar == null) {
            return 0;
        }
        synchronized (lVar) {
            i = ((com.smartdigimkt.b3.c) lVar).F;
        }
        return i;
    }

    public final int getAdImageWidth() {
        int i;
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        if (lVar == null) {
            return 0;
        }
        synchronized (lVar) {
            i = ((com.smartdigimkt.b3.c) lVar).E;
        }
        return i;
    }

    public final int getAdType() {
        return ((com.smartdigimkt.h1.p) this.c).i;
    }

    public final int getAdVideoHeight() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        if (lVar != null) {
            return ((com.smartdigimkt.b3.c) lVar).H;
        }
        return 0;
    }

    public final int getAdVideoWidth() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        if (lVar != null) {
            return ((com.smartdigimkt.b3.c) lVar).G;
        }
        return 0;
    }

    public final String getAppName() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? lVar.X : "";
    }

    public final String getAppVersion() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).s : "";
    }

    public final String getCallToAction() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).h : "";
    }

    public final ViewGroup getCustomAdContainer() {
        return this.c.c();
    }

    public final String getDescription() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).d : "";
    }

    public final int getDownloadStatus() {
        com.smartdigimkt.b3.l lVar;
        com.smartdigimkt.h1.k kVar = this.c;
        if (((com.smartdigimkt.h1.p) kVar).d || (lVar = ((com.smartdigimkt.h1.p) kVar).b) == null) {
            return 0;
        }
        return ((com.smartdigimkt.b3.c) lVar).D;
    }

    public final String getFunctionUrl() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).v : "";
    }

    public final String getIcon() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).e : "";
    }

    public final int getInteractionType() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        if (lVar != null) {
            return ((com.smartdigimkt.b3.c) lVar).o;
        }
        return 0;
    }

    public final String getMainImageUrl() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).f : "";
    }

    public final View getMediaView(Context context, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        View viewA = this.c.a(context, new v(this, sDMNativeAdMediaViewListener));
        this.e = new WeakReference(viewA);
        return viewA;
    }

    public final String getPermissionUrl() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).u : "";
    }

    public final String getPrivacyUrl() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).t : "";
    }

    public final String getPublisher() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).r : "";
    }

    public final SDMAd getSDMAd() {
        com.smartdigimkt.e1.g gVar = this.b;
        if (gVar != null) {
            return new l(gVar);
        }
        return null;
    }

    public final String getTitle() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        return lVar != null ? ((com.smartdigimkt.b3.c) lVar).c : "";
    }

    public final long getVideoCurrentPosition() {
        i3 i3Var = this.c.s;
        if (i3Var != null) {
            return i3Var.getVideoCurrentPosition();
        }
        return 0L;
    }

    public final long getVideoDuration() {
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) this.c).b;
        if (lVar == null) {
            return 0L;
        }
        long j = ((com.smartdigimkt.b3.c) lVar).I;
        return j > 0 ? j : lVar.S * 1000;
    }

    public final boolean isAdReady() {
        boolean z;
        int i;
        String str;
        int i2;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.smartdigimkt.e1.g gVar = this.b;
        if (gVar != null) {
            com.smartdigimkt.f3.a aVar = ((com.smartdigimkt.e1.d) gVar).l;
            String str3 = aVar != null ? aVar.b : "";
            int iB = gVar.b();
            boolean zA = this.b.a(iB);
            if (iB == 1) {
                com.smartdigimkt.e1.g gVar2 = this.b;
                SDMLossInfo sDMLossInfoNewInternalLossInfo = SDMLossInfo.newInternalLossInfo(4);
                if (gVar2 != null && sDMLossInfoNewInternalLossInfo != null) {
                    d0.a((com.smartdigimkt.e1.d) gVar2, sDMLossInfoNewInternalLossInfo);
                }
                destroy();
            }
            i = iB;
            str = str3;
            z = zA;
        } else {
            z = false;
            i = 0;
            str = "";
        }
        com.smartdigimkt.n3.k.a(z, str, this.b, System.currentTimeMillis() - jCurrentTimeMillis, i);
        com.smartdigimkt.e1.g gVar3 = this.b;
        if (gVar3 != null) {
            com.smartdigimkt.a3.a aVar2 = ((com.smartdigimkt.e1.d) gVar3).c;
            str2 = aVar2 != null ? aVar2.b : "";
            i2 = aVar2 != null ? aVar2.c : 0;
        } else {
            i2 = 0;
            str2 = "";
        }
        if (z) {
            com.smartdigimkt.r4.w.a(str2, com.smartdigimkt.r4.j.a(String.valueOf(i2)), "isready", String.valueOf(true), "");
            return z;
        }
        com.smartdigimkt.r4.w.a(str2, com.smartdigimkt.r4.j.a(String.valueOf(i2)), "isready", String.valueOf(false), "");
        return z;
    }

    public final boolean isDownloadApp() {
        com.smartdigimkt.h1.k kVar = this.c;
        com.smartdigimkt.b3.l lVar = ((com.smartdigimkt.h1.p) kVar).b;
        if (lVar != null) {
            return (TextUtils.isEmpty(((com.smartdigimkt.b3.c) lVar).r) && TextUtils.isEmpty(((com.smartdigimkt.h1.p) kVar).b.X) && TextUtils.isEmpty(((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) kVar).b).u) && TextUtils.isEmpty(((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) kVar).b).t) && TextUtils.isEmpty(((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) kVar).b).v) && TextUtils.isEmpty(((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) kVar).b).s)) ? false : true;
        }
        return false;
    }

    public final boolean isTemplateAd() {
        return ((com.smartdigimkt.h1.p) this.c).d;
    }

    public final void notifyLoss(SDMLossInfo sDMLossInfo) {
        com.smartdigimkt.e1.g gVar = this.b;
        if (gVar == null || sDMLossInfo == null) {
            return;
        }
        if (SDMLossInfo.isInternalLossReason(sDMLossInfo.getLossReasonCode())) {
            sDMLossInfo.getLossReasonCode();
        } else {
            d0.a((com.smartdigimkt.e1.d) gVar, sDMLossInfo);
        }
    }

    public final void notifyWin(SDMWinInfo sDMWinInfo) {
        d0.a((com.smartdigimkt.e1.d) this.b, sDMWinInfo);
    }

    public final void onPause() {
        i3 i3Var = this.c.s;
        if (i3Var != null) {
            i3Var.pauseVideo();
        }
    }

    public final void onResume() {
        i3 i3Var = this.c.s;
        if (i3Var != null) {
            i3Var.resumeVideo();
        }
    }

    public final void pauseVideo() {
        i3 i3Var = this.c.s;
        if (i3Var != null) {
            i3Var.pauseVideo();
        }
    }

    public final void registerAdView(View view, List list, List list2, FrameLayout.LayoutParams layoutParams, View view2) {
        com.smartdigimkt.b3.b bVar;
        com.smartdigimkt.p3.e eVar;
        com.smartdigimkt.e1.g gVar = this.b;
        if (gVar != null) {
            gVar.d();
        }
        com.smartdigimkt.h1.k kVar = this.c;
        if (kVar != null && (eVar = ((com.smartdigimkt.h1.p) kVar).c.a) != null) {
            eVar.a(((com.smartdigimkt.h1.p) kVar).d ? kVar.q : view, kVar);
            if (((com.smartdigimkt.h1.p) kVar).f) {
                ((com.smartdigimkt.h1.p) kVar).c.a.c();
            }
        }
        if (!this.d) {
            this.d = true;
            com.smartdigimkt.e1.g gVar2 = this.b;
            if (gVar2 != null) {
                d0.b((com.smartdigimkt.e1.d) gVar2);
                this.b.c();
            }
        }
        i3 i3Var = this.c.s;
        if (i3Var != null) {
            i3Var.resumeVideo();
        }
        this.c.a(view, list, list2, layoutParams, view2);
        if (((com.smartdigimkt.h1.p) this.c).d || (bVar = ((com.smartdigimkt.e1.d) this.b).e) == null || bVar.e() != 2 || ((com.smartdigimkt.e1.d) this.b).e == null) {
            return;
        }
        WeakReference weakReference = this.e;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        boolean z = (view3 == null || view3.getParent() == null) ? false : true;
        com.smartdigimkt.e1.g gVar3 = this.b;
        com.smartdigimkt.f3.a aVar = ((com.smartdigimkt.e1.d) gVar3).l;
        com.smartdigimkt.b3.b bVar2 = ((com.smartdigimkt.e1.d) gVar3).e;
        String str = ((com.smartdigimkt.b3.l) bVar2).c0;
        String str2 = ((com.smartdigimkt.b3.c) bVar2).a;
        com.smartdigimkt.f3.c cVar = new com.smartdigimkt.f3.c((String) null, (String) null);
        cVar.a = "1004710";
        cVar.a(aVar);
        cVar.l = String.valueOf(aVar.P);
        cVar.m = aVar.Q;
        cVar.n = str;
        cVar.o = str2;
        cVar.p = z ? SdkVersion.MINI_VERSION : "2";
        com.smartdigimkt.n3.k.a(cVar);
    }

    public final void resumeVideo() {
        i3 i3Var = this.c.s;
        if (i3Var != null) {
            i3Var.resumeVideo();
        }
    }

    public final void setAutoPlay(String str) {
        ((com.smartdigimkt.h1.p) this.c).h = str;
    }

    public final void setListener(SDMNativeAdListener sDMNativeAdListener) {
        this.g = sDMNativeAdListener;
        ((com.smartdigimkt.h1.p) this.c).e = new com.smartdigimkt.j1.t(this.b, new w(this));
    }

    public final void setMute(boolean z) {
        com.smartdigimkt.h1.k kVar = this.c;
        ((com.smartdigimkt.h1.p) kVar).g = z;
        i3 i3Var = kVar.s;
        if (i3Var != null) {
            i3Var.setIsMuted(z);
        }
    }

    public final void unregisterView() {
        this.c.getClass();
    }

    public final void a(String str, String str2, String str3, AdError adError) {
        a aVar = this.a;
        aVar.a = this.b;
        a.a(aVar, str, str2, adError);
        com.smartdigimkt.e1.g gVar = this.b;
        com.smartdigimkt.r4.w.a(gVar != null ? ((com.smartdigimkt.e1.d) gVar).l : null, str, str2, str3);
    }
}
