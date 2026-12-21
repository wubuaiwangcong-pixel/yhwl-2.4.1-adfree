package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.ab;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class UMCommonDeepLink {
    private static volatile UMCommonDeepLink sInstance;
    private static volatile a sPendingAttribution;
    private static volatile b sPendingInstall;
    private UMCommonDeepLinkCallback mCallback;
    private Handler mCallbackHandler;

    public static class a {
        final Context a;
        final String b;
        final String c;
        final String d;
        final String e;
        volatile boolean f = false;

        public a(Context context, String str, String str2, String str3, String str4) {
            this.a = context;
            this.b = str;
            this.c = str2;
            this.d = TextUtils.isEmpty(str3) ? "url" : str3;
            this.e = str4;
        }
    }

    public static class b {
        final Context a;
        final Handler b;
        final InstallParamsCallback c;
        volatile boolean d = false;

        public b(Context context, Handler handler, InstallParamsCallback installParamsCallback) {
            this.a = context;
            this.b = handler;
            this.c = installParamsCallback;
        }
    }

    private UMCommonDeepLink() {
    }

    private static Map<String, Object> buildHandleOpenURLParams(Uri uri) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String str : queryParameterNames) {
                map2.put(str, uri.getQueryParameter(str));
            }
        }
        map.put("install_params", map2);
        String path = uri.getPath();
        if (!TextUtils.isEmpty(path)) {
            map.put("install_path", path);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callbackInstallFailure(Handler handler, final InstallParamsCallback installParamsCallback, final int i, final String str) {
        if (installParamsCallback == null) {
            return;
        }
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] callbackInstallFailure: code=" + i + ", msg=" + str);
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new Runnable() { // from class: com.umeng.commonsdk.deeplink.UMCommonDeepLink.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    installParamsCallback.onFailure(i, str);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callbackInstallSuccess(Handler handler, final InstallParamsCallback installParamsCallback, final Map<String, Object> map) {
        if (installParamsCallback == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("--->>> [deeplink] callbackInstallSuccess: params=");
        sb.append(map != null ? map.toString() : "null");
        UMRTLog.i(UMRTLog.RTLOG_TAG, sb.toString());
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new Runnable() { // from class: com.umeng.commonsdk.deeplink.UMCommonDeepLink.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    installParamsCallback.onSuccess(map);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private static String[] decryptPasteboardString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("um:")) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: no 'um:' prefix, not umeng content, ignore");
            return null;
        }
        try {
            String str2 = UMConfigure.sAppkey;
            if (TextUtils.isEmpty(str2)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: appkey is empty, call handlePasteboardURL after UMConfigure.init");
                return null;
            }
            try {
                byte[] bArrDecode = Base64.decode(str.substring(3), 0);
                if (bArrDecode != null && bArrDecode.length != 0) {
                    byte[] bArrA = ay.a(bArrDecode, str2.getBytes("UTF-8"));
                    if (isGzipped(bArrA)) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        ay.b(bArrA, byteArrayOutputStream);
                        bArrA = byteArrayOutputStream.toByteArray();
                    }
                    if (bArrA != null && bArrA.length != 0) {
                        String str3 = new String(bArrA, "UTF-8");
                        int iIndexOf = str3.indexOf(124);
                        if (iIndexOf > 0 && iIndexOf != str3.length() - 1) {
                            String strSubstring = str3.substring(0, iIndexOf);
                            String strSubstring2 = str3.substring(iIndexOf + 1);
                            if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: decrypt success, timestamp=" + strSubstring);
                                return new String[]{strSubstring, strSubstring2};
                            }
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: timestamp or url is empty");
                            return null;
                        }
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: plain text is not in 'timestamp|url' format");
                        return null;
                    }
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: decrypt/ungzip result is empty");
                    return null;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: base64 decode result is empty");
                return null;
            } catch (Throwable unused) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: base64 decode failed");
                return null;
            }
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] pasteboard: decrypt error: " + th.getMessage());
            return null;
        }
    }

    private void dispatchAttribution(Context context, String str, String str2, String str3, String str4) {
        a aVar = new a(context, str, str2, str3, str4);
        if (UMConfigure.needSendZcfgEnv(context)) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] dispatchAttribution: pending for ZERO_RECV_RESPONSE");
            sPendingAttribution = aVar;
        } else if (!UMConfigure.getInitStatus()) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] dispatchAttribution: pending for SDK init");
            sPendingAttribution = aVar;
        } else if (TextUtils.isEmpty(ab.a().d(context))) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] dispatchAttribution: pending for START_SESSION (sessionId empty)");
            sPendingAttribution = aVar;
        } else {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] dispatchAttribution: execute immediately");
            UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.I, com.umeng.commonsdk.internal.b.a(context).a(), aVar);
        }
    }

    private void dispatchInstallRequest(Context context, Handler handler, InstallParamsCallback installParamsCallback) {
        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.H, com.umeng.commonsdk.internal.b.a(context).a(), new b(context, handler, installParamsCallback));
    }

    public static void executeAttributionReport(Object obj) {
        if (obj instanceof a) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] executeAttributionReport: start");
            a aVar = (a) obj;
            d.a(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e);
        }
    }

    public static void executeInstallRequest(Object obj) {
        if (obj instanceof b) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] executeInstallRequest: start DDL request");
            b bVar = (b) obj;
            final Context context = bVar.a;
            final Handler handler = bVar.b;
            final InstallParamsCallback installParamsCallback = bVar.c;
            try {
                g.a(h.a(context), new g.a() { // from class: com.umeng.commonsdk.deeplink.UMCommonDeepLink.2
                    @Override // com.umeng.commonsdk.deeplink.g.a
                    public void a(JSONObject jSONObject, String str, String str2) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] DDL onSuccess: path=" + str + ", refId=" + str2);
                        e.a(context, jSONObject, str);
                        Map mapA = e.a(context);
                        if (mapA == null) {
                            mapA = new HashMap();
                        }
                        UMCommonDeepLink.callbackInstallSuccess(handler, installParamsCallback, mapA);
                    }

                    @Override // com.umeng.commonsdk.deeplink.g.a
                    public void a(int i, Throwable th) {
                        String message = th != null ? th.getMessage() : "Unknown error";
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] DDL onFailure: code=" + i + ", msg=" + message);
                        UMCommonDeepLink.callbackInstallFailure(handler, installParamsCallback, i, message);
                    }
                });
            } catch (Throwable th) {
                callbackInstallFailure(handler, installParamsCallback, -4, "Request error: " + th.getMessage());
            }
        }
    }

    public static UMCommonDeepLink getInstance() {
        if (sInstance == null) {
            synchronized (UMCommonDeepLink.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new UMCommonDeepLink();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public static void handleTimeout(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.d) {
                return;
            }
            bVar.d = true;
            sPendingInstall = null;
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> [deeplink] timeout: callback with error");
            callbackInstallFailure(bVar.b, bVar.c, -5, "处理超时。");
        }
    }

    private static boolean isGzipped(byte[] bArr) {
        return bArr != null && bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    public static void processPendingAttributionOnSessionStart(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        a aVar = sPendingAttribution;
        if (aVar == null || aVar.f) {
            return;
        }
        aVar.f = true;
        sPendingAttribution = null;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processPendingOnSessionStart: dispatch attribution report");
        UMWorkDispatch.sendEvent(applicationContext, com.umeng.commonsdk.internal.a.I, com.umeng.commonsdk.internal.b.a(applicationContext).a(), aVar);
    }

    public static void processPendingTasks(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        b bVar = sPendingInstall;
        if (bVar != null && !bVar.d) {
            bVar.d = true;
            sPendingInstall = null;
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processPending: dispatch install request");
            getInstance().dispatchInstallRequest(applicationContext, bVar.b, bVar.c);
        }
        a aVar = sPendingAttribution;
        if (aVar == null || aVar.f) {
            return;
        }
        if (TextUtils.isEmpty(ab.a().d(applicationContext))) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processPending: attribution held, sessionId still empty, wait for START_SESSION");
            return;
        }
        aVar.f = true;
        sPendingAttribution = null;
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processPending: dispatch attribution report");
        UMWorkDispatch.sendEvent(applicationContext, com.umeng.commonsdk.internal.a.I, com.umeng.commonsdk.internal.b.a(applicationContext).a(), aVar);
    }

    private boolean processUrlInternal(Context context, String str, String str2, String str3) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Context applicationContext = context.getApplicationContext();
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("_umlnk_refid");
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processUrl: urlKey=" + str2 + ", url=" + str);
                if (TextUtils.isEmpty(queryParameter)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processUrl: no _umlnk_refid found");
                    return false;
                }
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] processUrl: _umlnk_refid=" + queryParameter);
                StringBuilder sb = new StringBuilder();
                sb.append("--->>> [deeplink] processUrl: callback ");
                sb.append(this.mCallback != null ? "will fire" : "is null, skip");
                UMRTLog.i(UMRTLog.RTLOG_TAG, sb.toString());
                if (this.mCallback != null) {
                    final Map<String, Object> mapBuildHandleOpenURLParams = buildHandleOpenURLParams(uri);
                    Handler handler = this.mCallbackHandler;
                    if (handler == null) {
                        handler = new Handler(Looper.getMainLooper());
                    }
                    final UMCommonDeepLinkCallback uMCommonDeepLinkCallback = this.mCallback;
                    handler.post(new Runnable() { // from class: com.umeng.commonsdk.deeplink.UMCommonDeepLink.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                uMCommonDeepLinkCallback.onResolveDeepLink(mapBuildHandleOpenURLParams);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
                dispatchAttribution(applicationContext, str, queryParameter, str2, str3);
                return true;
            } catch (Throwable th) {
                UMCrashManager.reportCrash(context, th);
            }
        }
        return false;
    }

    private void scheduleTimeout(Context context, b bVar) {
        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.J, com.umeng.commonsdk.internal.b.a(context).a(), bVar, 5000L);
    }

    public void getInstallParams(Context context, Handler handler, InstallParamsCallback installParamsCallback) {
        Map<String, Object> mapA;
        if (context == null || installParamsCallback == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (e.b(applicationContext) && (mapA = e.a(applicationContext)) != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] getInstallParams: cache hit");
                callbackInstallSuccess(handler, installParamsCallback, mapA);
                return;
            }
            if (UMConfigure.needSendZcfgEnv(applicationContext)) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] getInstallParams: pending for ZERO_RECV_RESPONSE");
                b bVar = new b(applicationContext, handler, installParamsCallback);
                sPendingInstall = bVar;
                scheduleTimeout(applicationContext, bVar);
                return;
            }
            if (UMConfigure.getInitStatus()) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] getInstallParams: execute immediately");
                dispatchInstallRequest(applicationContext, handler, installParamsCallback);
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [deeplink] getInstallParams: pending for LOAD_CFGFD_COMPLETE");
                b bVar2 = new b(applicationContext, handler, installParamsCallback);
                sPendingInstall = bVar2;
                scheduleTimeout(applicationContext, bVar2);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
            callbackInstallFailure(handler, installParamsCallback, -3, "内部错误。");
        }
    }

    public boolean handleOpenURL(Context context, Uri uri) {
        if (uri == null) {
            return false;
        }
        return handleOpenURL(context, uri.toString());
    }

    public boolean handlePasteboardURL(Context context, String str) {
        String[] strArrDecryptPasteboardString;
        if (context == null || (strArrDecryptPasteboardString = decryptPasteboardString(str)) == null) {
            return false;
        }
        return processUrlInternal(context, strArrDecryptPasteboardString[1], "pb_url", strArrDecryptPasteboardString[0]);
    }

    public void setCallback(UMCommonDeepLinkCallback uMCommonDeepLinkCallback, Handler handler) {
        this.mCallback = uMCommonDeepLinkCallback;
        this.mCallbackHandler = handler;
        StringBuilder sb = new StringBuilder();
        sb.append("--->>> [deeplink] setCallback: registered, handler=");
        sb.append(handler != null ? "custom" : "mainThread");
        UMRTLog.i(UMRTLog.RTLOG_TAG, sb.toString());
    }

    public boolean handleOpenURL(Context context, String str) {
        return processUrlInternal(context, str, "url", null);
    }
}
