package com.umeng.pagesdk.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.pagesdk.PageConfigManger;
import com.umeng.pagesdk.PageManger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class f {
    public static final HashMap a = new HashMap();
    public static d b;

    public static void a(String str, String str2, boolean z) {
        d dVar;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageBegin. parameter null!");
                return;
            }
            return;
        }
        if (!PageManger.isInit()) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageBegin. not init!");
                return;
            }
            return;
        }
        PageConfigManger pageConfigManger = PageManger.getPageConfigManger();
        if (pageConfigManger == null || !pageConfigManger.enableTracer()) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageBegin. not rate!");
                return;
            }
            return;
        }
        if (z) {
            str2 = "UM_" + str2;
        }
        HashMap map = a;
        if (!map.containsKey(str)) {
            if (str2.equals("UM_onCreate")) {
                if (PageManger.isDebug) {
                    Log.i("PageManger-PageTrace", "tracePageBegin. begin add onCreate. " + str2 + " - " + str);
                }
                Long[] lArr = new Long[2];
                lArr[0] = Long.valueOf(System.currentTimeMillis());
                HashMap map2 = new HashMap();
                map2.put(str2, lArr);
                map.put(str, map2);
                d dVar2 = b;
                if (dVar2 != null) {
                    dVar2.d();
                    dVar = b;
                    dVar.j = str;
                } else {
                    dVar = new d(PageManger.getApplicationContext());
                    b = dVar;
                    dVar.j = str;
                }
                dVar.c();
                return;
            }
            return;
        }
        Map map3 = (Map) map.get(str);
        if (map3 == null) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageBegin. methodMap null!");
                return;
            }
            return;
        }
        if (map3.containsKey(str2)) {
            return;
        }
        if (PageManger.isDebug) {
            Log.i("PageManger-PageTrace", "tracePageBegin. begin add method. " + str2 + " - " + str);
        }
        if (z || map3.size() <= 6) {
            Long[] lArr2 = new Long[2];
            lArr2[0] = Long.valueOf(System.currentTimeMillis());
            map3.put(str2, lArr2);
        } else if (PageManger.isDebug) {
            Log.e("PageManger-PageTrace", "tracePageBegin. user trace number of transfinite. " + str2 + "-" + str);
        }
    }

    public static void b(String str, String str2, boolean z) {
        Map map;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageEnd. parameter null!");
                return;
            }
            return;
        }
        if (!PageManger.isInit()) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageEnd. not init!");
                return;
            }
            return;
        }
        PageConfigManger pageConfigManger = PageManger.getPageConfigManger();
        if (pageConfigManger == null || !pageConfigManger.enableTracer()) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageEnd. not rate!");
                return;
            }
            return;
        }
        if (z) {
            str2 = "UM_" + str2;
        }
        HashMap map2 = a;
        if (!map2.containsKey(str)) {
            if (str2.equals("UM_onPause")) {
                if (PageManger.isDebug) {
                    Log.i("PageManger-PageTrace", "tracePageEnd. onPause stop fps. ".concat(str));
                }
                d dVar = b;
                if (dVar != null) {
                    dVar.d();
                    return;
                }
                return;
            }
            return;
        }
        Map map3 = (Map) map2.get(str);
        if (map3 == null) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageEnd. " + str + " is null in pageMap!");
                return;
            }
            return;
        }
        if (!map3.containsKey(str2)) {
            if (PageManger.isDebug) {
                Log.e("PageManger-PageTrace", "tracePageEnd. " + str2 + " non-exist in " + str + " map!");
                return;
            }
            return;
        }
        Long[] lArr = (Long[]) map3.get(str2);
        if (lArr.length >= 2) {
            lArr[1] = Long.valueOf(System.currentTimeMillis());
        }
        JSONArray jSONArray = null;
        if (!str2.equals("UM_onResume")) {
            if (str2.equals("UM_onPause")) {
                if (PageManger.isDebug) {
                    Log.i("PageManger-PageTrace", "tracePageEnd. onPause stop fps. ".concat(str));
                }
                d dVar2 = b;
                if (dVar2 != null) {
                    dVar2.d();
                    b = null;
                    return;
                }
                return;
            }
            return;
        }
        if (PageManger.isDebug) {
            Log.i("PageManger-PageTrace", "tracePageEnd. onResume save data. ".concat(str));
        }
        if (!TextUtils.isEmpty(str) && (map = (Map) map2.get(str)) != null && (r7 = map.entrySet().iterator()) != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null) {
                    String str3 = (String) entry.getKey();
                    Long[] lArr2 = (Long[]) entry.getValue();
                    if (!TextUtils.isEmpty(str3) && lArr2 != null && lArr2.length >= 2) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("mN", str3);
                            jSONObject.put("mBT", lArr2[0]);
                            jSONObject.put("mET", lArr2[1]);
                            if (jSONArray == null) {
                                jSONArray = new JSONArray();
                            }
                            jSONArray.put(jSONObject);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            if (jSONArray != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pN", str);
                    jSONObject2.put("pL", jSONArray);
                    Context applicationContext = PageManger.getApplicationContext();
                    if (b.c == null && applicationContext != null) {
                        b.c = applicationContext.getApplicationContext();
                    }
                    b bVar = b.C0031b.a;
                    e eVar = new e(jSONObject2);
                    synchronized (bVar) {
                        try {
                            IntentFilter intentFilter = new IntentFilter();
                            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                            b.c.registerReceiver(bVar.b, intentFilter);
                            bVar.a = eVar;
                        } catch (Throwable unused) {
                        }
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map4 = a;
        if (map4.containsKey(str)) {
            map4.remove(str);
        }
    }
}
