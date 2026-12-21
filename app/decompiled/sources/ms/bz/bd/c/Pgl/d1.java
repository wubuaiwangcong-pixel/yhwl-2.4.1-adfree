package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.analytics.pro.ek;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d1 {
    private static d1 n;
    private Context qg;
    private ArrayList s = new ArrayList();

    private d1(Context context) {
        this.qg = null;
        this.qg = context;
    }

    public final synchronized int[] l() {
        int size = this.s.size();
        if (size <= 0) {
            return new int[0];
        }
        if (size == 1) {
            return new int[]{((Integer) this.s.get(0)).intValue()};
        }
        try {
            ArrayList arrayList = this.s;
            int i = size - 10;
            if (i <= 0) {
                i = 0;
            }
            List listSubList = arrayList.subList(i, size);
            int[] iArr = new int[listSubList.size()];
            for (int i2 = 0; i2 < listSubList.size(); i2++) {
                iArr[i2] = ((Integer) listSubList.get(i2)).intValue();
            }
            return iArr;
        } catch (Throwable unused) {
            return new int[0];
        }
    }

    public final int n() {
        Intent intentRegisterReceiver = this.qg.registerReceiver(null, new IntentFilter((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3e6860", new byte[]{35, 105, 65, 94, 6, 46, 52, 10, 110, 102, 54, 98, 75, 88, 71, 38, 51, 80, 110, 103, 44, 41, 103, 109, Base64.padSymbol, 19, 21, 118, 94, 87, 1, 79, 100, 98, 46, 2, 20})));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        return Math.round(((intentRegisterReceiver.getIntExtra((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "740a1a", new byte[]{42, 51, 85, ek.n, 2}), -1) / intentRegisterReceiver.getIntExtra((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "eeeab9", new byte[]{103, 100, 23, 25, 88}), -1)) * 100.0f) * 10.0f) / 10;
    }

    public final void q() {
        int i;
        int iS;
        int iN;
        try {
            if (pblc.n() != null) {
                try {
                    synchronized (this) {
                        try {
                            iS = s();
                            iN = n();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    i = (iS * 10000) + iN;
                } catch (Exception unused) {
                    i = -10001;
                }
                this.s.add(Integer.valueOf(i));
                try {
                    int size = this.s.size();
                    if (size > 20) {
                        ArrayList arrayList = new ArrayList(this.s.subList(size - 10, size));
                        this.s.clear();
                        this.s = arrayList;
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            }
        } catch (Throwable unused3) {
        }
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "7cf015", new byte[]{37, 105, ek.n, 71, 5, 98, 50, 71, 35, 99, 46, 67, 20, 80, 26, 39, 38, 91, 4, 116, 39, 117, 0, 87, Base64.padSymbol, 54, 38, 75, 57, 103, 102, 104, 27, 4, 12, 35, 55, 73, 48, 114, 41, 116, 27, 64});
    }

    public final int qg() {
        Intent intentRegisterReceiver = this.qg.registerReceiver(null, new IntentFilter((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "2ab2a0", new byte[]{34, 109, 21, 84, 81, 46, 53, ek.l, 58, 108, 55, 102, 31, 82, ek.n, 38, 50, 84, 58, 109, 45, 45, 51, 103, 106, 19, 20, 114, 10, 93, 0, 75, 48, 104, 121, 2, 21})));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        int intExtra = intentRegisterReceiver.getIntExtra((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "2b7b1b", new byte[]{48, 116, 69, 2, 27, 102}), -1);
        return (intExtra == 2 || intExtra == 5) ? 1 : 0;
    }

    public final int s() {
        Intent intentRegisterReceiver = this.qg.registerReceiver(null, new IntentFilter((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "157dc7", new byte[]{33, 57, 64, 2, 83, 41, 54, 90, 111, 58, 52, 50, 74, 4, 18, 33, 49, 0, 111, 59, 46, 121, 102, 49, 104, 20, 23, 38, 95, 11, 3, 31, 101, 62, 123, 5, 22})));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        return intentRegisterReceiver.getIntExtra((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "553f51", new byte[]{52, 59, 85, 21, ek.k, 35, 50}), -1);
    }

    public static d1 n(Context context) {
        if (n == null) {
            synchronized (d1.class) {
                try {
                    if (n == null) {
                        n = new d1(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }
}
