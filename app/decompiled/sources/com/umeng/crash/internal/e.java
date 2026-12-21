package com.umeng.crash.internal;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.io.File;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class e {
    public static boolean a(Application application) {
        try {
            String string = application.getSharedPreferences("um_crash_cfg", 0).getString("k_generate", null);
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            JSONObject jSONObject = new JSONObject(string);
            long jOptLong = jSONObject.optLong("ts", 0L);
            int iOptInt = jSONObject.optInt("cnt", 0);
            if (!a(System.currentTimeMillis(), jOptLong)) {
                iOptInt = 0;
            }
            return iOptInt < b.n.k;
        } catch (Exception unused) {
            return true;
        }
    }

    public static void b(Application application) {
        JSONObject jSONObject;
        try {
            SharedPreferences sharedPreferences = application.getSharedPreferences("um_crash_cfg", 0);
            String string = sharedPreferences.getString("k_generate", null);
            String str = "get generate cfg: " + string;
            if (d.a) {
                Log.d("UCrash", str);
            }
            if (TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(string);
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
            }
            long jOptLong = jSONObject.optLong("ts", 0L);
            int iOptInt = jSONObject.optInt("cnt", 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = a(jCurrentTimeMillis, jOptLong) ? 1 + iOptInt : 1;
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put("cnt", i);
            sharedPreferences.edit().putString("k_generate", jSONObject.toString()).apply();
            String str2 = "save generate cfg: " + jSONObject;
            if (d.a) {
                Log.d("UCrash", str2);
            }
        } catch (Exception unused2) {
        }
    }

    public static boolean a(Context context, File file) {
        String path;
        String path2;
        boolean z;
        boolean z2 = false;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String string = sharedPreferences.getString("k_upload", null);
            String str = "get upload cfg: " + string;
            if (d.a) {
                Log.d("UCrash.Upload", str);
            }
            boolean z3 = true;
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            String path3 = file.getPath();
            byte[] bArr = h.a;
            String str2 = "crash";
            if ((path3 == null || !path3.endsWith("_anr.log.gz")) && (((path = file.getPath()) == null || !path.endsWith("_jni.log.gz")) && ((path2 = file.getPath()) == null || !path2.endsWith("_java.log.gz")))) {
                String path4 = file.getPath();
                if (path4 == null || !path4.endsWith("_exception.log.gz")) {
                    return false;
                }
                str2 = "custom";
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str2);
                if (jSONObjectOptJSONObject == null) {
                    return true;
                }
                if ("custom".equals(str2)) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("ts", 0L);
                    int iOptInt = jSONObjectOptJSONObject.optInt("cnt", 0);
                    if (!a(System.currentTimeMillis(), jOptLong)) {
                        iOptInt = 0;
                    }
                    return iOptInt < b.n.l;
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(DeepLinkPresetEvent.UMEventParamTime);
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() < 25) {
                    return true;
                }
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayOptJSONArray.length() - 1;
                while (length >= 0) {
                    long jOptLong2 = jSONArrayOptJSONArray.optLong(length, 0L);
                    z = z2;
                    try {
                        boolean z4 = z3;
                        JSONArray jSONArray2 = jSONArrayOptJSONArray;
                        if (jOptLong2 >= System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L)) {
                            jSONArray.put(jOptLong2);
                        }
                        length--;
                        z3 = z4;
                        jSONArrayOptJSONArray = jSONArray2;
                        z2 = z;
                    } catch (Exception unused) {
                        return z;
                    }
                }
                z = z2;
                boolean z5 = z3;
                jSONObjectOptJSONObject.put(DeepLinkPresetEvent.UMEventParamTime, jSONArray);
                sharedPreferences.edit().putString("k_upload", jSONObject.toString()).apply();
                return jSONArray.length() < 25 ? z5 : z;
            } catch (Exception unused2) {
                return true;
            }
        } catch (Exception unused3) {
            return false;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public static void b(Context context, File file) {
        String path;
        String path2;
        JSONObject jSONObject;
        try {
            String path3 = file.getPath();
            byte[] bArr = h.a;
            String str = "crash";
            if ((path3 == null || !path3.endsWith("_anr.log.gz")) && (((path = file.getPath()) == null || !path.endsWith("_jni.log.gz")) && ((path2 = file.getPath()) == null || !path2.endsWith("_java.log.gz")))) {
                String path4 = file.getPath();
                if (path4 == null || !path4.endsWith("_exception.log.gz")) {
                    return;
                } else {
                    str = "custom";
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String string = sharedPreferences.getString("k_upload", null);
            if (TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(string);
                } catch (Exception unused) {
                    jSONObject = new JSONObject();
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            if ("custom".equals(str)) {
                long jOptLong = jSONObjectOptJSONObject.optLong("ts", 0L);
                int iOptInt = jSONObjectOptJSONObject.optInt("cnt", 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = a(jCurrentTimeMillis, jOptLong) ? 1 + iOptInt : 1;
                jSONObjectOptJSONObject.put("ts", jCurrentTimeMillis);
                jSONObjectOptJSONObject.put("cnt", i);
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(DeepLinkPresetEvent.UMEventParamTime);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(System.currentTimeMillis());
                jSONObjectOptJSONObject.put(DeepLinkPresetEvent.UMEventParamTime, jSONArrayOptJSONArray);
            }
            jSONObject.put(str, jSONObjectOptJSONObject);
            sharedPreferences.edit().putString("k_upload", jSONObject.toString()).commit();
            String str2 = "save cfg: " + jSONObject;
            if (d.a) {
                Log.d("UCrash.Upload", str2);
            }
        } catch (Exception e) {
            if (d.a) {
                Log.e("UCrash.Upload", "save cfg failed", e);
            }
        }
    }

    public static void a(Context context, String str, String str2) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("um_crash_cfg", 0);
            String str3 = bv.f207bo;
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length > 1) {
                    str3 = "k_ver_" + strArrSplit[1];
                }
            }
            sharedPreferences.edit().putString(str3, str2).apply();
        } catch (Exception e) {
            if (d.a) {
                Log.e("UCrash", "save app ver failed", e);
            }
        }
    }

    public static boolean a(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar2.setTimeInMillis(j2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }
}
