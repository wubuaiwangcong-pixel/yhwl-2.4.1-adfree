package com.umeng.cconfig.c;

import android.text.TextUtils;
import com.umeng.cconfig.UMRemoteConfig;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b implements Runnable {
    private String a;
    private String b;

    public b(String str, JSONArray jSONArray) {
        this.a = str;
        this.b = jSONArray.toString();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a A[Catch: all -> 0x0034, Exception -> 0x003c, TryCatch #2 {Exception -> 0x003c, all -> 0x0034, blocks: (B:2:0x0000, B:10:0x0024, B:12:0x002a, B:13:0x0030, B:17:0x0036, B:6:0x0016), top: B:21:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0036 A[Catch: all -> 0x0034, Exception -> 0x003c, TRY_LEAVE, TryCatch #2 {Exception -> 0x003c, all -> 0x0034, blocks: (B:2:0x0000, B:10:0x0024, B:12:0x002a, B:13:0x0030, B:17:0x0036, B:6:0x0016), top: B:21:0x0000 }] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        String str;
        UMRemoteConfig uMRemoteConfig;
        try {
            String strA = a.a(this.a, this.b);
            String str2 = null;
            if (!this.a.contains("https://ucc.umeng.com/v1/fetch")) {
                if (this.a.contains("https://pslog.umeng.com/ablog")) {
                    i = 2;
                } else {
                    i = -1;
                    str = null;
                }
                if (TextUtils.isEmpty(strA)) {
                    uMRemoteConfig = UMRemoteConfig.getInstance();
                    str2 = this.b;
                } else {
                    uMRemoteConfig = UMRemoteConfig.getInstance();
                }
                uMRemoteConfig.handlerMessage(i, str, str2);
            }
            i = 1;
            str = strA;
            if (TextUtils.isEmpty(strA)) {
                uMRemoteConfig = UMRemoteConfig.getInstance();
                str2 = this.b;
            } else {
                uMRemoteConfig = UMRemoteConfig.getInstance();
            }
            uMRemoteConfig.handlerMessage(i, str, str2);
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    public b(String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject.toString();
    }
}
