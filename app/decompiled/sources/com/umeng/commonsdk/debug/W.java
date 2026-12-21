package com.umeng.commonsdk.debug;

import android.util.Log;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class W implements UInterface {
    @Override // com.umeng.commonsdk.debug.UInterface
    public void log(String str, String str2) {
        Log.w(str, str2);
    }
}
