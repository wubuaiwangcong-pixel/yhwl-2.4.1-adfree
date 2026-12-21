package com.smartdigimkt.v2;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b {
    public final String a;
    public final long b;
    public final boolean c;
    public final String d;
    public final boolean e;
    public final String f;

    public b(String str, String str2, boolean z, long j, boolean z2, String str3) {
        this.a = str;
        this.f = str2;
        this.e = z;
        this.b = j;
        this.c = z2;
        this.d = str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(com.smartdigimkt.r4.o.g);
        sb.append("InspectResult{pkgName='");
        sb.append(this.a);
        sb.append("', inspectTime=");
        sb.append(this.b);
        sb.append(", inspectResult=");
        sb.append(this.c);
        sb.append(", appVersion='");
        sb.append(this.d);
        sb.append("', isRealTimeInspect=");
        sb.append(this.e);
        sb.append(", uploadKey='");
        return com.smartdigimkt.f.i.a(sb, this.f, "'}");
    }
}
