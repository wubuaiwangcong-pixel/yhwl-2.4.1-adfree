package com.umeng.pagesdk;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.umeng.pagesdk.internal.f;
import com.umeng.pagesdk.internal.g;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class PageManger {
    public static final String TAG = "PageManger";
    public static Context a = null;
    public static boolean b = false;
    public static EfsReporter c = null;
    public static PageConfigManger d = null;
    public static boolean e = true;
    public static float f = 0.0f;
    public static boolean isDebug = true;

    public static Context getApplicationContext() {
        return a;
    }

    public static PageConfigManger getPageConfigManger() {
        return d;
    }

    public static float getRefreshRate() {
        return f;
    }

    public static EfsReporter getReporter() {
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:15:0x001d A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x000d A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:8:0x000d, B:10:0x0013, B:13:0x0019, B:15:0x001d, B:5:0x0006), top: B:20:0x0006 }] */
    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    str = "init page manager error! parameter is null!";
                } else {
                    if (isInit()) {
                        a = context.getApplicationContext();
                        c = efsReporter;
                        d = new PageConfigManger(context, efsReporter);
                        b = true;
                        return;
                    }
                    if (isDebug) {
                        return;
                    } else {
                        str = "invalid init ！";
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else {
            if (isInit()) {
                a = context.getApplicationContext();
                c = efsReporter;
                d = new PageConfigManger(context, efsReporter);
                b = true;
                return;
            }
            if (isDebug) {
                return;
            } else {
                str = "invalid init ！";
            }
        }
        Log.e(TAG, str);
    }

    public static boolean isControlMainThread() {
        return e;
    }

    public static boolean isInit() {
        return b;
    }

    public static void onTracePageBegin(Activity activity, String str) {
        try {
            onTracePageBegin(activity, str, false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void onTracePageEnd(Activity activity, String str) {
        try {
            onTracePageEnd(activity, str, false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void setControlMainThread(boolean z) {
        e = z;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static void onTracePageBegin(Activity activity, String str, boolean z) {
        String str2;
        if (activity != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (isDebug) {
                        return;
                    } else {
                        str2 = "tracePageBegin. parameter null!";
                    }
                } else if (z || !(str.equals("onCreate") || str.equals("onStart") || str.equals("onResume") || str.equals("onPause"))) {
                    if (str.length() <= 10) {
                        if (e && !g.a(activity.getApplicationContext()) && isDebug) {
                            Log.e(TAG, "tracePageBegin. Non main process !");
                        }
                        String name = activity.getClass().getName();
                        if (f <= 0.0f) {
                            f = (Build.VERSION.SDK_INT >= 30 ? activity.getDisplay() : activity.getWindowManager().getDefaultDisplay()).getRefreshRate();
                        }
                        f.a(name, str, z);
                        return;
                    }
                    if (!isDebug) {
                        return;
                    }
                    str2 = "tracePageBegin. method name is " + str + "method name over length !";
                } else if (!isDebug) {
                    return;
                } else {
                    str2 = "tracePageBegin. parameter illegality!";
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else if (isDebug) {
            return;
        } else {
            str2 = "tracePageBegin. parameter null!";
        }
        Log.e(TAG, str2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static void onTracePageEnd(Activity activity, String str, boolean z) {
        String str2;
        if (activity != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    if (isDebug) {
                        return;
                    } else {
                        str2 = "tracePageEnd. parameter null!";
                    }
                } else if (z || !(str.equals("onCreate") || str.equals("onStart") || str.equals("onResume") || str.equals("onPause"))) {
                    if (str.length() <= 10) {
                        if (e && !g.a(activity.getApplicationContext()) && isDebug) {
                            Log.e(TAG, "tracePageBegin. Non main process !");
                        }
                        f.b(activity.getClass().getName(), str, z);
                        return;
                    }
                    if (!isDebug) {
                        return;
                    }
                    str2 = "tracePageEnd. method name is " + str + "method name over length !";
                } else if (!isDebug) {
                    return;
                } else {
                    str2 = "tracePageEnd. parameter illegality!";
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        } else if (isDebug) {
            return;
        } else {
            str2 = "tracePageEnd. parameter null!";
        }
        Log.e(TAG, str2);
    }
}
