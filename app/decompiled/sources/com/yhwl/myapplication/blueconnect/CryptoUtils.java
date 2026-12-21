package com.yhwl.myapplication.blueconnect;

import com.umeng.analytics.pro.bc;
import kotlin.KotlinVersion;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class CryptoUtils {
    private static final int[] ENCRYPT_KEY = {159, 53, WebSocketProtocol.PAYLOAD_SHORT, 106, 44, 141};

    public static byte[] a(byte[] bArr) {
        return b(bArr, ENCRYPT_KEY);
    }

    public static byte[] b(byte[] bArr, int[] iArr) {
        byte[] bArr2 = new byte[bArr.length];
        int length = iArr.length;
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = (byte) ((((bArr[i] & KotlinVersion.MAX_COMPONENT_VALUE) - iArr[i % length]) + bc.e) % bc.e);
        }
        return bArr2;
    }

    public static byte[] c(byte[] bArr) {
        return d(bArr, ENCRYPT_KEY);
    }

    public static byte[] d(byte[] bArr, int[] iArr) {
        byte[] bArr2 = new byte[bArr.length];
        int length = iArr.length;
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = (byte) (((bArr[i] & KotlinVersion.MAX_COMPONENT_VALUE) + iArr[i % length]) % bc.e);
        }
        return bArr2;
    }
}
