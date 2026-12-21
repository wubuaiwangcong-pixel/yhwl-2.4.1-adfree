package com.smartdigimkt.v0;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b implements l, k {
    public final l a;
    public k b;
    public a[] c = new a[0];
    public long d = 0;
    public final long e;

    public b(i iVar, long j) {
        this.a = iVar;
        this.e = j;
    }

    @Override // com.smartdigimkt.v0.l
    public final void a(k kVar, long j) {
        this.b = kVar;
        this.a.a(this, j);
    }

    @Override // com.smartdigimkt.v0.l
    public final void b(long j) {
        this.a.b(j);
    }

    @Override // com.smartdigimkt.v0.l
    public final boolean c(long j) {
        return this.a.c(j);
    }

    @Override // com.smartdigimkt.v0.l
    public final void d(long j) {
        this.a.d(j);
    }

    @Override // com.smartdigimkt.v0.l
    public final void e() {
        this.a.e();
    }

    @Override // com.smartdigimkt.v0.l
    public final long b() {
        long jB = this.a.b();
        if (jB != Long.MIN_VALUE) {
            long j = this.e;
            if (j == Long.MIN_VALUE || jB < j) {
                return jB;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.smartdigimkt.v0.l
    public final long c() {
        long j = this.d;
        if (j != -9223372036854775807L) {
            this.d = -9223372036854775807L;
            long jC = c();
            return jC != -9223372036854775807L ? jC : j;
        }
        long jC2 = this.a.c();
        if (jC2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (jC2 < 0) {
            throw new IllegalStateException();
        }
        long j2 = this.e;
        if (j2 == Long.MIN_VALUE || jC2 <= j2) {
            return jC2;
        }
        throw new IllegalStateException();
    }

    @Override // com.smartdigimkt.v0.l
    public final long d() {
        long jD = this.a.d();
        if (jD != Long.MIN_VALUE) {
            long j = this.e;
            if (j == Long.MIN_VALUE || jD < j) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.smartdigimkt.v0.l
    public final k0 a() {
        return this.a.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r10 > r13) goto L18;
     */
    @Override // com.smartdigimkt.v0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(com.smartdigimkt.x0.h[] hVarArr, boolean[] zArr, f0[] f0VarArr, boolean[] zArr2, long j) {
        this.c = new a[f0VarArr.length];
        f0[] f0VarArr2 = new f0[f0VarArr.length];
        int i = 0;
        while (true) {
            f0 f0Var = null;
            if (i >= f0VarArr.length) {
                break;
            }
            a[] aVarArr = this.c;
            a aVar = (a) f0VarArr[i];
            aVarArr[i] = aVar;
            if (aVar != null) {
                f0Var = aVar.a;
            }
            f0VarArr2[i] = f0Var;
            i++;
        }
        long jA = this.a.a(hVarArr, zArr, f0VarArr2, zArr2, j);
        this.d = -9223372036854775807L;
        if (jA != j) {
            if (jA >= 0) {
                long j2 = this.e;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            throw new IllegalStateException();
        }
        for (int i2 = 0; i2 < f0VarArr.length; i2++) {
            f0 f0Var2 = f0VarArr2[i2];
            if (f0Var2 == null) {
                this.c[i2] = null;
            } else if (f0VarArr[i2] == null || this.c[i2].a != f0Var2) {
                this.c[i2] = new a(this, f0Var2);
            }
            f0VarArr[i2] = this.c[i2];
        }
        return jA;
    }

    @Override // com.smartdigimkt.v0.k
    public final void b(l lVar) {
        this.b.b(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r0 > r6) goto L17;
     */
    @Override // com.smartdigimkt.v0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(long j) {
        this.d = -9223372036854775807L;
        for (a aVar : this.c) {
            if (aVar != null) {
                aVar.b = false;
            }
        }
        long jA = this.a.a(j);
        if (jA != j) {
            if (jA >= 0) {
                long j2 = this.e;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            throw new IllegalStateException();
        }
        return jA;
    }

    @Override // com.smartdigimkt.v0.k
    public final void a(l lVar) {
        this.b.a(this);
    }

    @Override // com.smartdigimkt.v0.l
    public final long a(long j, com.smartdigimkt.i0.g0 g0Var) {
        if (j == 0) {
            return 0L;
        }
        long j2 = g0Var.a;
        int i = com.smartdigimkt.z0.u.a;
        long jMax = Math.max(0L, Math.min(j2, j));
        long j3 = g0Var.b;
        long j4 = this.e;
        long jMax2 = Math.max(0L, Math.min(j3, j4 == Long.MIN_VALUE ? LongCompanionObject.MAX_VALUE : j4 - j));
        if (jMax != g0Var.a || jMax2 != g0Var.b) {
            g0Var = new com.smartdigimkt.i0.g0(jMax, jMax2);
        }
        return this.a.a(j, g0Var);
    }
}
