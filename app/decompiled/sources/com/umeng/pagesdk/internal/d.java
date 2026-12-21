package com.umeng.pagesdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.Choreographer;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.pagesdk.PageConfigManger;
import com.umeng.pagesdk.PageManger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d {
    public long b;
    public int c;
    public int d;
    public boolean g;
    public long h;
    public String j;
    public final Context k;
    public float a = 1000.0f;
    public int e = 6;
    public final HashMap f = new HashMap();
    public long i = 300000;
    public final a l = new a();

    public class a implements Choreographer.FrameCallback {
        public a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            d dVar = d.this;
            if (dVar.g) {
                if (dVar.h == 0) {
                    dVar.h = System.currentTimeMillis();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                d dVar2 = d.this;
                if (jCurrentTimeMillis - dVar2.h > dVar2.i) {
                    dVar2.d();
                    return;
                }
                if (dVar2.b == 0) {
                    dVar2.b = j;
                }
                float f = (j - dVar2.b) / 1000000.0f;
                if (f > dVar2.a) {
                    double d = (((long) dVar2.c) * 1000) / ((double) f);
                    dVar2.c = 0;
                    dVar2.b = 0L;
                    if (PageManger.isDebug) {
                        Log.i("PageManger-PageFPSImpl", "doFrame: " + d + ", map size is " + d.this.f.size() + ", page is " + d.this.j);
                    }
                    d.this.f.put("" + System.currentTimeMillis(), Double.valueOf(d));
                    d dVar3 = d.this;
                    int i = dVar3.d + 1;
                    dVar3.d = i;
                    if (i >= dVar3.e) {
                        dVar3.b();
                        d dVar4 = d.this;
                        dVar4.d = 0;
                        HashMap map = dVar4.f;
                        if (map != null) {
                            map.clear();
                        }
                    }
                } else {
                    dVar2.c++;
                }
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    }

    public d(Context context) {
        this.k = context;
        a();
    }

    public final void a() {
        SharedPreferences sharedPreferences;
        Context context = this.k;
        if (context == null || (sharedPreferences = context.getSharedPreferences("efs_page", 0)) == null) {
            return;
        }
        this.a = sharedPreferences.getFloat(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL, 1000.0f);
        this.e = sharedPreferences.getInt(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, 6);
        this.i = sharedPreferences.getLong(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC, 300000L);
        if (PageManger.isDebug) {
            Log.i("PageManger-PageFPSImpl", "init fps. diff is " + this.a + ", count diff is " + this.e + ", dlealt time is " + this.i);
        }
    }

    public final void b() {
        Iterator it = this.f.entrySet().iterator();
        if (it != null) {
            JSONArray jSONArray = null;
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry != null) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (PageManger.getRefreshRate() > 0.0f && ((Double) entry.getValue()).doubleValue() < ((double) PageManger.getRefreshRate()) * 1.1d) {
                            jSONObject.put("" + ((String) entry.getKey()), entry.getValue());
                            if (((Double) entry.getValue()).doubleValue() < 40.0d) {
                                z = true;
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jSONArray.put(jSONObject);
                }
            }
            if (jSONArray != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pN", this.j);
                    jSONObject2.put("pF", jSONArray);
                    if (z) {
                        Context context = this.k;
                        if (b.c == null && context != null) {
                            b.c = context.getApplicationContext();
                        }
                        com.umeng.pagesdk.internal.a aVarA = b.C0031b.a.a();
                        if (aVarA != null) {
                            jSONObject2.put("te", aVarA.c);
                            jSONObject2.put("le", aVarA.a);
                        }
                    }
                    EfsJSONLog efsJSONLog = new EfsJSONLog("fpsperf");
                    efsJSONLog.put("fps", jSONObject2);
                    EfsReporter reporter = PageManger.getReporter();
                    if (reporter != null) {
                        reporter.send(efsJSONLog);
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public final void c() {
        if (this.g) {
            if (PageManger.isDebug) {
                Log.i("PageManger-PageFPSImpl", "state is start!");
                return;
            }
            return;
        }
        this.g = true;
        if (PageManger.isDebug) {
            Log.i("PageManger-PageFPSImpl", "start, page is " + this.j);
        }
        Choreographer.getInstance().removeFrameCallback(this.l);
        Choreographer.getInstance().postFrameCallback(this.l);
    }

    public final void d() {
        if (PageManger.isDebug) {
            Log.i("PageManger-PageFPSImpl", "stop, page is " + this.j);
        }
        b();
        this.g = false;
        this.h = 0L;
        this.b = 0L;
        this.c = 0;
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
        this.d = 0;
    }
}
