package com.smartdigimkt.sdk.basead.webtemplet.adformat;

import android.text.TextUtils;
import com.smartdigimkt.k2.h;
import com.smartdigimkt.l2.b;
import com.smartdigimkt.r4.e;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class WTCommonJSBridgePlugin implements b {
    public b a;

    public void checkDataFetchState(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        System.currentTimeMillis();
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.checkDataFetchState(obj, str);
        }
    }

    public void controlShakeView(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        System.currentTimeMillis();
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.controlShakeView(obj, str);
        }
    }

    public void h5ShowException(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.h5ShowException(obj, str);
        }
    }

    public void initSuccess(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.initSuccess(obj, str);
        }
    }

    public void initialize(WTWebView wTWebView) {
        try {
            if (wTWebView.getJsCommunicationObject() == null || !(wTWebView.getJsCommunicationObject() instanceof b)) {
                return;
            }
            this.a = (b) wTWebView.getJsCommunicationObject();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void notifyClick(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.notifyClick(obj, str);
        }
    }

    public void notifyClose(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.notifyClose(obj, str);
        }
    }

    public void notifyReward(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        System.currentTimeMillis();
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.notifyReward(obj, str);
        }
    }

    public void openInWebView(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.openInWebView(obj, str);
        }
    }

    public void playerViewGetProgress(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.playerViewGetProgress(obj, str);
        }
    }

    public void playerViewInit(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.playerViewInit(obj, str);
        }
    }

    public void playerViewMute(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.playerViewMute(obj, str);
        }
    }

    public void playerViewPauseOrResumePlay(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.playerViewPauseOrResumePlay(obj, str);
        }
    }

    public void playerViewRelayout(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.playerViewRelayout(obj, str);
        }
    }

    public void playerViewRemove(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.playerViewRemove(obj, str);
        }
    }

    public void renderSuccess(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.renderSuccess(obj, str);
        }
    }

    public void sendEventDA(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.sendEventDA(obj, str);
        }
    }

    public void showFeedbackDialog(Object obj, String str) {
        String[] strArr = h.a;
        if (!TextUtils.isEmpty(str)) {
            e.a(str);
        }
        b bVar = this.a;
        if (bVar != null) {
            if (!TextUtils.isEmpty(str)) {
                str = e.a(str);
            }
            bVar.showFeedbackDialog(obj, str);
        }
    }
}
