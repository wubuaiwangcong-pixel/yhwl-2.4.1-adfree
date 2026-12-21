package com.smartdigimkt.y0;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class k {
    public final Uri a;
    public final long b;
    public final long c;
    public final String d;

    public k(Uri uri, long j, String str) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        this.a = uri;
        this.b = j;
        this.c = j;
        this.d = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSpec[");
        sb.append(this.a);
        sb.append(", ");
        sb.append(Arrays.toString((byte[]) null));
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", -1, ");
        return com.smartdigimkt.f.i.a(sb, this.d, ", 0]");
    }
}
