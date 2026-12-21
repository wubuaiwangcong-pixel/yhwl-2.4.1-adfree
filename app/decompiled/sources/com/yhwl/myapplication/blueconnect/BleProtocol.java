package com.yhwl.myapplication.blueconnect;

import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.KotlinVersion;
import kotlin.UByte;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BleProtocol {
    private static final byte PROTOCOL_VERSION = 80;

    public static class FunctionCode {
        public static final int COLLECT_DATA = 8;
        public static final int COLLECT_DATA_RESP = 136;
        public static final int CONFIRM_ORDER = 7;
        public static final int CONFIRM_ORDER_RESP = 135;
        public static final int DEL_RECORD = 5;
        public static final int DEL_RECORD_RESP = 133;
        public static final int QUERY_DEVICE = 4;
        public static final int QUERY_DEVICE_RESP = 132;
        public static final int SEND_ORDER = 6;
        public static final int SEND_ORDER_RESP = 134;
        public static final int SEND_PARAM = 3;
        public static final int SEND_PARAM_RESP = 131;
        public static final int SEND_TIME = 2;
        public static final int SEND_TIME_RESP = 130;
    }

    public static class ParsedResponse {
        private final byte[] data;
        private final int functionCode;
        private final boolean valid;

        public ParsedResponse(int i, byte[] bArr, boolean z) {
            this.functionCode = i;
            this.data = bArr;
            this.valid = z;
        }

        public byte[] a() {
            return this.data;
        }

        public int b() {
            return this.functionCode;
        }

        public boolean c() {
            return this.valid;
        }

        public String toString() {
            return "ParsedResponse{functionCode=" + this.functionCode + ", data=" + Arrays.toString(this.data) + ", valid=" + this.valid + '}';
        }
    }

    public static byte[] a(Integer num) {
        byte[] bArr = new byte[5];
        byte[] bArrArray = ByteBuffer.allocate(4).putInt(num.intValue()).array();
        System.arraycopy(new byte[]{5}, 0, bArr, 0, 1);
        System.arraycopy(bArrArray, 0, bArr, 1, bArrArray.length);
        return b(5, bArr);
    }

    public static byte[] b(int i, byte[] bArr) {
        byte length = (byte) bArr.length;
        byte[] bArr2 = new byte[bArr.length + 2];
        byte b = (byte) i;
        bArr2[0] = b;
        bArr2[1] = length;
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        byte bE = ByteUtils.e(bArr2);
        byte[] bArrC = CryptoUtils.c(bArr);
        byte[] bArr3 = new byte[bArr.length + 4];
        bArr3[0] = PROTOCOL_VERSION;
        bArr3[1] = b;
        bArr3[2] = length;
        System.arraycopy(bArrC, 0, bArr3, 3, bArrC.length);
        bArr3[bArr.length + 3] = bE;
        System.out.println("BleProtocol: 创建命令");
        System.out.println("  功能码: " + ByteUtils.c(i));
        System.out.println("  原始数据: " + ByteUtils.d(bArr));
        System.out.println("  加密后: " + ByteUtils.d(bArrC));
        System.out.println("  校验码: " + ByteUtils.b(bE));
        System.out.println("  完整命令: " + ByteUtils.d(bArr3));
        return bArr3;
    }

    public static byte[] c(int i, int i2) {
        byte[] bArrA = ByteUtils.a(i, 2);
        byte[] bArrA2 = ByteUtils.a(i2, 4);
        byte[] bArr = new byte[bArrA.length + bArrA2.length];
        System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
        System.arraycopy(bArrA2, 0, bArr, bArrA.length, bArrA2.length);
        return bArr;
    }

    public static byte[] d() {
        return b(8, new byte[]{0});
    }

    public static byte[] e() {
        return b(4, new byte[]{0});
    }

    public static byte[] f(int i, int i2) {
        return b(3, c(i, i2));
    }

    public static ParsedResponse g(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return null;
        }
        if (bArr[0] != 80) {
            return null;
        }
        int i = bArr[1] & UByte.MAX_VALUE;
        int i2 = bArr[2] & KotlinVersion.MAX_COMPONENT_VALUE;
        if (bArr.length < i2 + 4) {
            return null;
        }
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, 3, bArr2, 0, i2);
        byte b = bArr[i2 + 3];
        byte[] bArrA = CryptoUtils.a(bArr2);
        byte[] bArr3 = new byte[bArrA.length + 2];
        bArr3[0] = (byte) i;
        bArr3[1] = (byte) i2;
        System.arraycopy(bArrA, 0, bArr3, 2, bArrA.length);
        return new ParsedResponse(i, bArrA, ByteUtils.e(bArr3) == b);
    }

    public static byte[] h() {
        return b(8, new byte[]{1});
    }

    public static byte[] i(Integer num) {
        byte[] bArr = new byte[5];
        byte[] bArrArray = ByteBuffer.allocate(4).putInt(num.intValue()).array();
        System.arraycopy(new byte[]{1}, 0, bArr, 0, 1);
        System.arraycopy(bArrArray, 0, bArr, 1, bArrArray.length);
        return b(8, bArr);
    }
}
