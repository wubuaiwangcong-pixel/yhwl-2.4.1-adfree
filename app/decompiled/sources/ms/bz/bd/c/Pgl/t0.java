package ms.bz.bd.c.Pgl;

import java.util.Arrays;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class t0 extends RuntimeException {
    public t0(String str, String[] strArr, String[] strArr2) {
        super("Could not find '" + str + "'. Looked for: " + Arrays.toString(strArr) + ", but only found: " + Arrays.toString(strArr2) + ".");
    }
}
