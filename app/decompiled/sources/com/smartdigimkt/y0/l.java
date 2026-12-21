package com.smartdigimkt.y0;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Arrays;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class l implements b {
    public int b;
    public int c;
    public int d = 0;
    public a[] e = new a[100];
    public final a[] a = new a[1];

    public final synchronized void a(int i) {
        boolean z = i < this.b;
        this.b = i;
        if (z) {
            a();
        }
    }

    public final synchronized void a(a[] aVarArr) {
        try {
            int i = this.d;
            int length = aVarArr.length + i;
            a[] aVarArr2 = this.e;
            if (length >= aVarArr2.length) {
                this.e = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i + aVarArr.length));
            }
            for (a aVar : aVarArr) {
                byte[] bArr = aVar.a;
                if (bArr != null && bArr.length != 65536) {
                    StringBuilder sb = new StringBuilder("Unexpected allocation: ");
                    sb.append(System.identityHashCode(aVar.a));
                    sb.append(", ");
                    sb.append(System.identityHashCode(null));
                    sb.append(", ");
                    throw new IllegalArgumentException(com.smartdigimkt.c0.j.a(sb, aVar.a.length, ", 65536"));
                }
                a[] aVarArr3 = this.e;
                int i2 = this.d;
                this.d = i2 + 1;
                aVarArr3[i2] = aVar;
            }
            this.c -= aVarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a() {
        int i = this.b;
        int i2 = com.smartdigimkt.z0.u.a;
        int iMax = Math.max(0, ((i + Settings.DEFAULT_INITIAL_WINDOW_SIZE) / WXMediaMessage.THUMB_LENGTH_LIMIT) - this.c);
        int i3 = this.d;
        if (iMax >= i3) {
            return;
        }
        Arrays.fill(this.e, iMax, i3, (Object) null);
        this.d = iMax;
    }
}
