package com.umeng.commonsdk.deeplink;

import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public interface OnAttributionListener {
    void onAttributionFail(int i);

    void onAttributionSuccess(JSONObject jSONObject);
}
