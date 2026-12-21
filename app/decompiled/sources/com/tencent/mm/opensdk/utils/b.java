package com.tencent.mm.opensdk.utils;

import com.umeng.analytics.pro.ek;
import java.security.MessageDigest;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b {
    public static final String c(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i = 0;
            for (byte b : bArrDigest) {
                int i2 = i + 1;
                cArr2[i] = cArr[(b >>> 4) & 15];
                i += 2;
                cArr2[i2] = cArr[b & ek.m];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }
}
