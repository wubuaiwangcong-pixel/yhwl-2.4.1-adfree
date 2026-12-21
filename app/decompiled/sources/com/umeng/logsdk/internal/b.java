package com.umeng.logsdk.internal;

import android.util.Base64;
import com.efs.sdk.base.core.util.Log;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b {
    public static String a(byte[] bArr) {
        try {
            return new String(Base64.decode(bArr, 11));
        } catch (Throwable th) {
            Log.e("efs.base", "decode error", th);
            return "";
        }
    }

    public static String b(byte[] bArr) {
        return new String(Base64.encode(bArr, 11));
    }
}
