package com.yxcorp.kuaishou.addfp.android.b;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
class c {
    boolean a;
    int b;
    boolean c;
    String d;

    public c(String str) {
        this.a = true;
        if (TextUtils.isEmpty(str)) {
            this.a = false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.b = jSONObject.optInt("errorCode", 2);
            this.c = jSONObject.optBoolean("userSet", true);
            this.d = jSONObject.optString("value", "KWE_OTHER");
        } catch (JSONException e) {
            this.a = false;
            e.printStackTrace();
        }
    }

    public String a(boolean z) {
        if (!this.a) {
            return "KWE_OTHER";
        }
        if (z != this.c) {
            return "KWE_NPN";
        }
        int i = this.b;
        if (i == 0) {
            return TextUtils.isEmpty(this.d) ? "KWE_N" : this.d;
        }
        if (i == 1) {
            return "KWE_PN";
        }
        if (i == 2) {
            return "KWE_PE";
        }
        if (i != 3) {
            return i != 4 ? "KWE_OTHER" : "KWE_NS";
        }
        return "KWE_N";
    }
}
