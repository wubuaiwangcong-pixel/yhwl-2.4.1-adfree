package ms.bz.bd.c.Pgl;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class pblm {
    public static byte[] n(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) (Character.digit(str.charAt(i + 1), 16) + (Character.digit(str.charAt(i), 16) << 4));
        }
        return bArr;
    }
}
