package com.smartdigimkt.t0;

import com.smartdigimkt.z0.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class d implements com.smartdigimkt.q0.d {
    public final com.smartdigimkt.z0.m a = new com.smartdigimkt.z0.m();
    public final com.smartdigimkt.z0.l b = new com.smartdigimkt.z0.l();
    public r c;

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final com.smartdigimkt.q0.c a(com.smartdigimkt.q0.f fVar) {
        int i;
        com.smartdigimkt.q0.b iVar;
        int i2;
        long j;
        com.smartdigimkt.z0.m mVar;
        boolean z;
        boolean z2;
        boolean z3;
        int iJ;
        int iE;
        int iE2;
        long j2;
        long j3;
        boolean z4;
        long jF;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i3;
        int i4;
        int iE3;
        long j4;
        long j5;
        boolean z9;
        long jF2;
        r rVar = this.c;
        if (rVar != null) {
            if (fVar.f != (rVar.a == LongCompanionObject.MAX_VALUE ? 0L : rVar.c == -9223372036854775807L ? -9223372036854775807L : rVar.b)) {
                r rVar2 = new r(((com.smartdigimkt.l0.e) fVar).c);
                this.c = rVar2;
                rVar2.a(((com.smartdigimkt.l0.e) fVar).c - fVar.f);
            }
        } else {
            r rVar3 = new r(((com.smartdigimkt.l0.e) fVar).c);
            this.c = rVar3;
            rVar3.a(((com.smartdigimkt.l0.e) fVar).c - fVar.f);
        }
        ByteBuffer byteBuffer = ((com.smartdigimkt.l0.e) fVar).b;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        com.smartdigimkt.z0.m mVar2 = this.a;
        mVar2.a = bArrArray;
        mVar2.c = iLimit;
        mVar2.b = 0;
        com.smartdigimkt.z0.l lVar = this.b;
        lVar.a = bArrArray;
        lVar.d = iLimit;
        lVar.b = 4;
        lVar.c = 7;
        if (4 >= iLimit) {
            throw new IllegalStateException();
        }
        boolean z10 = true;
        long jA = lVar.a(1);
        char c = ' ';
        long jA2 = (jA << 32) | ((long) this.b.a(32));
        com.smartdigimkt.z0.l lVar2 = this.b;
        int i5 = lVar2.b;
        lVar2.b = i5 + 2;
        int i6 = lVar2.c;
        int i7 = i6 + 4;
        lVar2.c = i7;
        if (i7 > 7) {
            lVar2.b = i5 + 3;
            lVar2.c = i6 - 4;
        }
        int i8 = lVar2.b;
        if (i8 < 0 || (i8 >= (i = lVar2.d) && !(i8 == i && lVar2.c == 0))) {
            throw new IllegalStateException();
        }
        int iA = lVar2.a(12);
        int iA2 = this.b.a(8);
        com.smartdigimkt.z0.m mVar3 = this.a;
        mVar3.c(mVar3.b + 14);
        if (iA2 == 0) {
            iVar = new i();
        } else if (iA2 != 255) {
            long j6 = 1000;
            if (iA2 == 4) {
                com.smartdigimkt.z0.m mVar4 = this.a;
                int iE4 = mVar4.e();
                ArrayList arrayList = new ArrayList(iE4);
                int i9 = 0;
                while (i9 < iE4) {
                    long jF3 = mVar4.f();
                    boolean z11 = (mVar4.e() & 128) != 0 ? z10 : false;
                    ArrayList arrayList2 = new ArrayList();
                    if (z11) {
                        i2 = iE4;
                        c = c;
                        j = j6;
                        mVar = mVar4;
                        z = false;
                        z2 = false;
                        z3 = false;
                        iJ = 0;
                        iE = 0;
                        iE2 = 0;
                        j2 = -9223372036854775807L;
                        j3 = -9223372036854775807L;
                    } else {
                        int iE5 = mVar4.e();
                        boolean z12 = (iE5 & 128) != 0 ? z10 : false;
                        boolean z13 = (iE5 & 64) != 0 ? z10 : false;
                        boolean z14 = (iE5 & 32) != 0 ? z10 : false;
                        long jF4 = z13 ? mVar4.f() : -9223372036854775807L;
                        if (!z13) {
                            int iE6 = mVar4.e();
                            ArrayList arrayList3 = new ArrayList(iE6);
                            int i10 = 0;
                            while (i10 < iE6) {
                                com.smartdigimkt.z0.m mVar5 = mVar4;
                                arrayList3.add(new k(mVar4.e(), 0, mVar5.f()));
                                i10++;
                                mVar4 = mVar5;
                                j6 = j6;
                                iE4 = iE4;
                            }
                            arrayList2 = arrayList3;
                        }
                        i2 = iE4;
                        j = j6;
                        mVar = mVar4;
                        if (z14) {
                            long jE = mVar.e();
                            z4 = (jE & 128) != 0;
                            jF = ((((jE & 1) << c) | mVar.f()) * j) / 90;
                        } else {
                            z4 = false;
                            jF = -9223372036854775807L;
                        }
                        j3 = jF;
                        z3 = z4;
                        iJ = mVar.j();
                        iE = mVar.e();
                        z = z12;
                        z2 = z13;
                        j2 = jF4;
                        iE2 = mVar.e();
                    }
                    arrayList.add(new l(jF3, z11, z, z2, arrayList2, j2, z3, j3, iJ, iE, iE2));
                    i9++;
                    c = c;
                    mVar4 = mVar;
                    j6 = j;
                    iE4 = i2;
                    z10 = true;
                }
                iVar = new m(arrayList);
            } else if (iA2 == 5) {
                com.smartdigimkt.z0.m mVar6 = this.a;
                r rVar4 = this.c;
                long jF5 = mVar6.f();
                boolean z15 = (mVar6.e() & 128) != 0;
                List list = Collections.EMPTY_LIST;
                if (z15) {
                    z5 = false;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                    i3 = 0;
                    i4 = 0;
                    iE3 = 0;
                    j4 = -9223372036854775807L;
                    j5 = -9223372036854775807L;
                } else {
                    int iE7 = mVar6.e();
                    boolean z16 = (iE7 & 128) != 0;
                    boolean z17 = (iE7 & 64) != 0;
                    boolean z18 = (iE7 & 32) != 0;
                    boolean z19 = (iE7 & 16) != 0;
                    long jA3 = (!z17 || z19) ? -9223372036854775807L : o.a(mVar6, jA2);
                    if (!z17) {
                        int iE8 = mVar6.e();
                        ArrayList arrayList4 = new ArrayList(iE8);
                        for (int i11 = 0; i11 < iE8; i11++) {
                            int iE9 = mVar6.e();
                            long jA4 = !z19 ? o.a(mVar6, jA2) : -9223372036854775807L;
                            arrayList4.add(new f(iE9, jA4, rVar4.b(jA4), 0));
                        }
                        list = arrayList4;
                    }
                    if (z18) {
                        long jE2 = mVar6.e();
                        z9 = (jE2 & 128) != 0;
                        jF2 = ((((jE2 & 1) << 32) | mVar6.f()) * 1000) / 90;
                    } else {
                        z9 = false;
                        jF2 = -9223372036854775807L;
                    }
                    int iJ2 = mVar6.j();
                    int iE10 = mVar6.e();
                    iE3 = mVar6.e();
                    z7 = z19;
                    z5 = z16;
                    j5 = jF2;
                    i3 = iJ2;
                    z8 = z9;
                    i4 = iE10;
                    z6 = z17;
                    j4 = jA3;
                }
                iVar = new g(jF5, z15, z5, z6, z7, j4, rVar4.b(j4), list, z8, j5, i3, i4, iE3);
            } else if (iA2 != 6) {
                iVar = null;
            } else {
                com.smartdigimkt.z0.m mVar7 = this.a;
                r rVar5 = this.c;
                long jA5 = o.a(mVar7, jA2);
                iVar = new o(jA5, rVar5.b(jA5));
            }
        } else {
            com.smartdigimkt.z0.m mVar8 = this.a;
            long jF6 = mVar8.f();
            int i12 = iA - 4;
            byte[] bArr = new byte[i12];
            mVar8.a(bArr, 0, i12);
            iVar = new b(jF6, bArr, jA2);
        }
        return iVar == null ? new com.smartdigimkt.q0.c(new com.smartdigimkt.q0.b[0]) : new com.smartdigimkt.q0.c(new com.smartdigimkt.q0.b[]{iVar});
    }
}
