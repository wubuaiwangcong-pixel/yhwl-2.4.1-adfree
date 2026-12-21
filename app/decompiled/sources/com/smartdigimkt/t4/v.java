package com.smartdigimkt.t4;

import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class v implements SDMNativeAdMediaViewListener {
    public final /* synthetic */ SDMNativeAdMediaViewListener a;
    public final /* synthetic */ x b;

    public v(x xVar, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        this.b = xVar;
        this.a = sDMNativeAdMediaViewListener;
    }

    public final void onProgressUpdate(long j, long j2) {
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onProgressUpdate(j, j2);
        }
    }

    public final void onVideoAdComplete() {
        com.smartdigimkt.h1.k kVar = this.b.c;
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoAdComplete();
        }
    }

    public final void onVideoAdStartPlay(long j) {
        com.smartdigimkt.h1.k kVar = this.b.c;
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoAdStartPlay(j);
        }
    }

    public final void onVideoError(String str, String str2) {
        com.smartdigimkt.h1.k kVar = this.b.c;
        SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener = this.a;
        if (sDMNativeAdMediaViewListener != null) {
            sDMNativeAdMediaViewListener.onVideoError(str, str2);
        }
    }
}
