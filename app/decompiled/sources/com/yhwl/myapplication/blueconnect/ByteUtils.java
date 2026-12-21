package com.yhwl.myapplication.blueconnect;

import kotlin.KotlinVersion;
import kotlin.UByte;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ByteUtils {
    public static byte[] a(int i, int i2) {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[(i2 - 1) - i3] = (byte) ((i >> (i3 * 8)) & KotlinVersion.MAX_COMPONENT_VALUE);
        }
        return bArr;
    }

    public static String b(byte b) {
        return String.format("%02X", Byte.valueOf(b));
    }

    public static String c(int i) {
        return String.format("%02X", Integer.valueOf(i));
    }

    public static String d(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02X", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static byte e(byte[] bArr) {
        int i = 0;
        for (byte b : bArr) {
            i ^= b & UByte.MAX_VALUE;
        }
        return (byte) i;
    }
}
