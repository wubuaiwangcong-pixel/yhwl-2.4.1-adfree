package ms.bz.bd.c.Pgl;

import android.os.Build;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class m1 implements w0.pblb {
    public final String[] n() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
    }
}
