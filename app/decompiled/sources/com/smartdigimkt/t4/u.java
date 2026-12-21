package com.smartdigimkt.t4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.sdk.api.format.SDMAd;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class u implements SDMNativeAd {
    public final com.smartdigimkt.k1.l a;

    public u(com.smartdigimkt.k1.l lVar) {
        this.a = lVar;
    }

    public final void destroy() {
        this.a.c();
    }

    public final View generateShakeViewContainer() {
        return null;
    }

    public final String getAdChoiceIconUrl() {
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        return aVar != null ? ((com.smartdigimkt.b3.c) aVar).g : "";
    }

    public final int getAdImageHeight() {
        int i;
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        if (aVar == null) {
            return 0;
        }
        synchronized (aVar) {
            i = ((com.smartdigimkt.b3.c) aVar).F;
        }
        return i;
    }

    public final int getAdImageWidth() {
        int i;
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        if (aVar == null) {
            return 0;
        }
        synchronized (aVar) {
            i = ((com.smartdigimkt.b3.c) aVar).E;
        }
        return i;
    }

    public final int getAdType() {
        return 0;
    }

    public final int getAdVideoHeight() {
        return 0;
    }

    public final int getAdVideoWidth() {
        return 0;
    }

    public final String getAppName() {
        return "";
    }

    public final String getAppVersion() {
        return "";
    }

    public final String getCallToAction() {
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        return aVar != null ? ((com.smartdigimkt.b3.c) aVar).h : "";
    }

    public final ViewGroup getCustomAdContainer() {
        return null;
    }

    public final String getDescription() {
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        return aVar != null ? ((com.smartdigimkt.b3.c) aVar).d : "";
    }

    public final int getDownloadStatus() {
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        if (aVar != null) {
            return ((com.smartdigimkt.b3.c) aVar).D;
        }
        return 0;
    }

    public final String getFunctionUrl() {
        return "";
    }

    public final String getIcon() {
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        return aVar != null ? ((com.smartdigimkt.b3.c) aVar).e : "";
    }

    public final int getInteractionType() {
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        if (aVar != null) {
            return ((com.smartdigimkt.b3.c) aVar).o;
        }
        return 0;
    }

    public final String getMainImageUrl() {
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        return aVar != null ? ((com.smartdigimkt.b3.c) aVar).f : "";
    }

    public final View getMediaView(Context context, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        this.a.getClass();
        return null;
    }

    public final String getPermissionUrl() {
        return "";
    }

    public final String getPrivacyUrl() {
        return "";
    }

    public final String getPublisher() {
        return "";
    }

    public final SDMAd getSDMAd() {
        return null;
    }

    public final String getTitle() {
        com.smartdigimkt.e3.a aVar = ((com.smartdigimkt.k1.d) this.a).e;
        return aVar != null ? ((com.smartdigimkt.b3.c) aVar).c : "";
    }

    public final long getVideoCurrentPosition() {
        return 0L;
    }

    public final long getVideoDuration() {
        return 0L;
    }

    public final boolean isAdReady() {
        com.smartdigimkt.k1.l lVar = this.a;
        if (lVar != null) {
            return lVar.d();
        }
        return false;
    }

    public final boolean isDownloadApp() {
        return false;
    }

    public final boolean isTemplateAd() {
        return false;
    }

    public final void notifyLoss(SDMLossInfo sDMLossInfo) {
    }

    public final void notifyWin(SDMWinInfo sDMWinInfo) {
    }

    public final void onPause() {
    }

    public final void onResume() {
    }

    public final void pauseVideo() {
    }

    public final void registerAdView(View view, List list, List list2, FrameLayout.LayoutParams layoutParams, View view2) {
        com.smartdigimkt.e3.a aVar;
        com.smartdigimkt.a3.a aVar2;
        com.smartdigimkt.k1.l lVar = this.a;
        if (lVar != null) {
            lVar.e();
            lVar.l = view;
            if (view != null && (view instanceof ViewGroup) && (aVar = ((com.smartdigimkt.k1.d) lVar).e) != null && (aVar2 = ((com.smartdigimkt.k1.d) lVar).b) != null) {
                lVar.q = new com.smartdigimkt.k1.k(lVar, (ViewGroup) view, aVar, aVar2, new com.smartdigimkt.k1.j(lVar));
            }
            com.smartdigimkt.p3.e eVar = ((com.smartdigimkt.k1.d) lVar).b.a;
            if (eVar != null) {
                eVar.a(view, lVar);
            }
            if (view == null) {
                return;
            }
            if (list == null || list.size() <= 0) {
                com.smartdigimkt.k1.l.a(view, lVar.o);
            } else {
                View[] viewArr = new View[1];
                lVar.a(view, viewArr);
                View view3 = viewArr[0];
                if (view3 != null) {
                    lVar.n = view3;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    View view4 = (View) it.next();
                    if (view4 != null) {
                        view4.setOnClickListener(lVar.o);
                    }
                }
            }
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                View view5 = (View) it2.next();
                if (view5 != null) {
                    view5.setOnClickListener(lVar.p);
                }
            }
        }
    }

    public final void resumeVideo() {
    }

    public final void setAutoPlay(String str) {
    }

    public final void setListener(SDMNativeAdListener sDMNativeAdListener) {
        this.a.i = new t(sDMNativeAdListener);
    }

    public final void setMute(boolean z) {
    }

    public final void unregisterView() {
        com.smartdigimkt.p3.e eVar = ((com.smartdigimkt.k1.d) this.a).b.a;
        if (eVar != null) {
            eVar.c();
        }
    }
}
