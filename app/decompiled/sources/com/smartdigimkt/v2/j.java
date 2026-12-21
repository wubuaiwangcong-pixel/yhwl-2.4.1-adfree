package com.smartdigimkt.v2;

import android.text.TextUtils;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class j implements Runnable {
    public final /* synthetic */ d a;
    public final /* synthetic */ p b;

    public j(p pVar, d dVar) {
        this.b = pVar;
        this.a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x015d A[Catch: all -> 0x0163, TryCatch #1 {all -> 0x0163, blocks: (B:89:0x0153, B:91:0x015d, B:94:0x0165), top: B:103:0x0153 }] */
    @Override // java.lang.Runnable
    public final void run() {
        b bVarA;
        String str;
        d dVar;
        d dVar2;
        try {
            d dVar3 = this.a;
            if (dVar3 != null) {
                this.b.getClass();
                if (p.a(dVar3)) {
                    this.b.getClass();
                }
                bVarA = this.a.a();
                synchronized (this.b.f) {
                    try {
                        int iB = this.a.b();
                        if (iB != 1) {
                            if (iB == 2) {
                                this.b.e.put(bVarA.f, bVarA);
                                String str2 = bVarA.a;
                                if (!TextUtils.isEmpty(str2)) {
                                    p pVar = this.b;
                                    if (pVar.t == null) {
                                        pVar.t = Long.valueOf(System.currentTimeMillis());
                                    }
                                    this.b.s.remove(str2);
                                    p pVar2 = this.b;
                                    pVar2.t = Long.valueOf(Math.min(pVar2.t.longValue(), bVarA.b));
                                }
                            }
                        } else if (!TextUtils.isEmpty(bVarA.f) && bVarA.c) {
                            this.b.d.put(bVarA.f, bVarA.d);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                bVarA = null;
            }
            d dVar4 = this.a;
            if (dVar4 != null && dVar4.b() == 2) {
                p.a(this.b, this.a, bVarA);
                this.b.getClass();
                str = bVarA != null ? bVarA.f : null;
                if (TextUtils.isEmpty(str) && (dVar2 = this.a) != null) {
                    str = dVar2.c;
                }
                p.a(this.b, str);
            }
            p pVar3 = this.b;
            d dVar5 = this.a;
            pVar3.getClass();
            if (!p.a(dVar5) && (bVarA == null || bVarA.e)) {
                long j = this.b.b;
                if (j > 0) {
                    try {
                        Thread.sleep(j);
                    } catch (Throwable unused) {
                    }
                }
            }
            p.b(this.b);
            this.b.a();
            synchronized (this.b.f) {
                try {
                    if (this.b.c.isEmpty()) {
                        p.c(this.b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
            d dVar6 = this.a;
            if (dVar6 != null && dVar6.b() == 2) {
                p.a(this.b, this.a, bVarA);
                this.b.getClass();
                str = bVarA != null ? bVarA.f : null;
                if (TextUtils.isEmpty(str) && (dVar = this.a) != null) {
                    str = dVar.c;
                }
                p.a(this.b, str);
            }
            p pVar4 = this.b;
            d dVar7 = this.a;
            pVar4.getClass();
            if (!p.a(dVar7) && (bVarA == null || bVarA.e)) {
                long j2 = this.b.b;
                if (j2 > 0) {
                    try {
                        Thread.sleep(j2);
                    } catch (Throwable unused2) {
                    }
                }
            }
            p.b(this.b);
            this.b.a();
            synchronized (this.b.f) {
                try {
                    if (this.b.c.isEmpty()) {
                        p.c(this.b);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            p.b(this.b);
            this.b.a();
            synchronized (this.b.f) {
                if (this.b.c.isEmpty()) {
                    p.c(this.b);
                }
            }
        } catch (Throwable unused3) {
            bVarA = null;
        }
    }
}
