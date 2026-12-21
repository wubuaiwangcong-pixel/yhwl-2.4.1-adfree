package com.umeng.logsdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import com.umeng.commonsdk.framework.UMModuleRegister;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ULogManager {
    public static final String TAG = "CodeLogManager";
    public static ULogConfigManager a = null;
    public static EfsReporter b = null;
    public static boolean c = false;
    public static String d = "";
    public static String e = "";
    public static long g = 0;
    public static long h = 0;
    public static boolean isDebug = true;
    public static JSONArray f = new JSONArray();
    public static long i = 18432;
    public static final a j = new a(Looper.getMainLooper());
    public static int k = 0;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            String str;
            JSONObject jSONObject;
            super.handleMessage(message);
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                ULogManager.a();
                return;
            }
            String str2 = ULogManager.TAG;
            if (message.getData() == null) {
                if (ULogManager.isDebug) {
                    Log.e("CodeLogManager", "writeMemory msg or msg data is null!");
                    return;
                }
                return;
            }
            Bundle data = message.getData();
            if (data == null) {
                if (ULogManager.isDebug) {
                    Log.e("CodeLogManager", "writeMemory bundle is null!");
                    return;
                }
                return;
            }
            String string = data.getString("tag");
            String string2 = data.getString("message");
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                if (!ULogManager.isDebug) {
                    return;
                } else {
                    str = "ULog parameter null!";
                }
            } else if (string.length() > 64 || string2.length() > 1024) {
                if (!ULogManager.isDebug) {
                    return;
                } else {
                    str = "ULog tag or message over length!";
                }
            } else if (ULogManager.isInit()) {
                if (!TextUtils.isEmpty(ULogManager.getDeviceID()) || !TextUtils.isEmpty(ULogManager.getUserID())) {
                    try {
                        jSONObject = new JSONObject();
                        try {
                            jSONObject.put("tag", string);
                            jSONObject.put(cl.h, string2);
                            jSONObject.put("level", message.arg1);
                            jSONObject.put(DeepLinkPresetEvent.UMEventParamTime, System.currentTimeMillis());
                            jSONObject.put(UMModuleRegister.PROCESS, ProcessUtil.getCurrentProcessName());
                            jSONObject.put("thread", Thread.currentThread().getName());
                        } catch (Throwable th) {
                            th = th;
                            th.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        if (ULogManager.f.length() == 0) {
                            ULogManager.g = System.currentTimeMillis();
                        }
                        ULogManager.f.put(jSONObject);
                        if (ULogManager.isDebug) {
                            Log.i("CodeLogManager", "add mem is " + jSONObject.toString());
                        }
                    }
                    if (ULogManager.f.toString().getBytes().length >= ULogManager.i) {
                        if (ULogManager.isDebug) {
                            Log.i("CodeLogManager", "over max size upload. size is " + ULogManager.f.toString().getBytes().length);
                        }
                        ULogManager.a();
                        return;
                    }
                    return;
                }
                if (!ULogManager.isDebug) {
                    return;
                } else {
                    str = "ULog not set device id or user id!";
                }
            } else if (!ULogManager.isDebug) {
                return;
            } else {
                str = "ULog not init!";
            }
            Log.e("CodeLogManager", str);
        }
    }

    public class b implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            ULogManager.k++;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            int i = ULogManager.k - 1;
            ULogManager.k = i;
            if (i == 0) {
                ULogManager.a();
            }
        }
    }

    public static void a() {
        Throwable th;
        JSONObject jSONObject;
        if (f.length() > 0) {
            h = System.currentTimeMillis();
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("taskid", "");
                    jSONObject.put(cl.i, 0);
                    jSONObject.put("time_start", g);
                    jSONObject.put("time_end", h);
                    jSONObject.put("uid", com.umeng.logsdk.internal.b.a(getUserID().getBytes()));
                    jSONObject.put("did", getDeviceID());
                    jSONObject.put("body", f);
                } catch (Throwable th2) {
                    th = th2;
                    th.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
                jSONObject = null;
            }
            if (jSONObject != null) {
                EfsJSONLog efsJSONLog = new EfsJSONLog("codelogperf");
                efsJSONLog.setLogBeginTime(g);
                efsJSONLog.setLogEndTime(h);
                efsJSONLog.put("codelog", jSONObject);
                EfsReporter reporter = getReporter();
                if (reporter != null) {
                    if (isDebug) {
                        Log.i("CodeLogManager", "upload and send.");
                    }
                    reporter.send(efsJSONLog);
                    f = new JSONArray();
                }
            }
        }
    }

    public static void d(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 1;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        j.sendMessage(message);
    }

    public static void e(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 4;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        j.sendMessage(message);
    }

    public static String getDeviceID() {
        return d;
    }

    public static EfsReporter getReporter() {
        return b;
    }

    public static ULogConfigManager getULogConfigManager() {
        return a;
    }

    public static String getUserID() {
        return e;
    }

    public static void i(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 2;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        j.sendMessage(message);
    }

    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        try {
            if (isDebug) {
                Log.i("CodeLogManager", "begin init code log.");
            }
            if (context == null || efsReporter == null) {
                if (!isDebug) {
                    return;
                } else {
                    str = "init code log manager error! parameter is null!";
                }
            } else {
                if (!isInit()) {
                    Context applicationContext = context.getApplicationContext();
                    b = efsReporter;
                    a = new ULogConfigManager(applicationContext, efsReporter);
                    registerActivityCallback(context);
                    c = true;
                    if (isDebug) {
                        Log.i("CodeLogManager", "finish init code log.");
                        return;
                    }
                    return;
                }
                if (!isDebug) {
                    return;
                } else {
                    str = "invalid init ！";
                }
            }
            Log.e("CodeLogManager", str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean isInit() {
        return c;
    }

    public static void registerActivityCallback(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(new b());
        }
    }

    public static void setDeviceID(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 128) {
            d = str;
        } else if (isDebug) {
            Log.e("CodeLogManager", "device id over length!");
        }
    }

    public static void setUserID(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 128) {
            e = com.umeng.logsdk.internal.b.b(str.getBytes());
        } else if (isDebug) {
            Log.e("CodeLogManager", "user id over length!");
        }
    }

    public static void setsLogMaxCache(long j2) {
        if (j2 <= 0 || j2 >= 18432) {
            Log.e("CodeLogManager", "日志回捞size需要大于0且小于20*1024");
        } else {
            i = j2;
        }
    }

    public static void v(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 0;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        j.sendMessage(message);
    }

    public static void w(String str, String str2) {
        Message message = new Message();
        message.what = 0;
        message.arg1 = 3;
        Bundle bundle = new Bundle();
        bundle.putString("tag", str);
        bundle.putString("message", str2);
        message.setData(bundle);
        j.sendMessage(message);
    }
}
