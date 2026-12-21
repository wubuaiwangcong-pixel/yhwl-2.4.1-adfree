package com.smartdigimkt.v0;

import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class h implements f0 {
    public final int a;
    public final /* synthetic */ i b;

    public h(i iVar, int i) {
        this.b = iVar;
        this.a = i;
    }

    @Override // com.smartdigimkt.v0.f0
    public final boolean a() {
        i iVar = this.b;
        int i = this.a;
        if (iVar.w || iVar.H != -9223372036854775807L) {
            return false;
        }
        return iVar.K || iVar.q[i].c.a();
    }

    @Override // com.smartdigimkt.v0.f0
    public final void b() throws IOException {
        i iVar = this.b;
        com.smartdigimkt.y0.a0 a0Var = iVar.i;
        int i = iVar.u;
        IOException iOException = a0Var.c;
        if (iOException != null) {
            throw iOException;
        }
        com.smartdigimkt.y0.w wVar = a0Var.b;
        if (wVar != null) {
            if (i == Integer.MIN_VALUE) {
                i = wVar.a;
            }
            IOException iOException2 = wVar.e;
            if (iOException2 != null && wVar.f > i) {
                throw iOException2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01c7 A[EDGE_INSN: B:112:0x01c7->B:92:0x01c7 BREAK  A[LOOP:1: B:89:0x01ba->B:91:0x01c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0108  */
    /* JADX WARN: Code duplicated, block: B:71:0x0116  */
    /* JADX WARN: Code duplicated, block: B:73:0x011b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0133 A[LOOP:0: B:74:0x0131->B:75:0x0133, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x0146  */
    /* JADX WARN: Code duplicated, block: B:80:0x0186  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x019b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c2 A[LOOP:1: B:89:0x01ba->B:91:0x01c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x01c9  */
    @Override // com.smartdigimkt.v0.f0
    public final int a(com.smartdigimkt.i0.t tVar, com.smartdigimkt.l0.e eVar, boolean z) {
        int i;
        int i2;
        int i3;
        ByteBuffer byteBuffer;
        int iCapacity;
        int iPosition;
        int i4;
        ByteBuffer byteBufferA;
        long j;
        ByteBuffer byteBuffer2;
        int i5;
        c0 c0Var;
        c0 c0Var2;
        a0 a0Var;
        byte b;
        int i6;
        com.smartdigimkt.l0.c cVar;
        long j2;
        int iJ;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i7;
        i iVar = this.b;
        int i8 = this.a;
        if (iVar.w || iVar.H != -9223372036854775807L) {
            return -3;
        }
        e0 e0Var = iVar.q[i8];
        boolean z2 = iVar.K;
        long j3 = iVar.G;
        b0 b0Var = e0Var.c;
        com.smartdigimkt.i0.s sVar = e0Var.i;
        a0 a0Var2 = e0Var.d;
        synchronized (b0Var) {
            if (b0Var.a()) {
                int iC = b0Var.c(b0Var.l);
                if (!z && b0Var.h[iC] == sVar) {
                    if (eVar.b == null && eVar.e == 0) {
                        i2 = -3;
                    } else {
                        i = 1;
                        eVar.c = b0Var.f[iC];
                        eVar.a = b0Var.e[iC];
                        a0Var2.a = b0Var.d[iC];
                        a0Var2.b = b0Var.c[iC];
                        a0Var2.c = b0Var.g[iC];
                        b0Var.l++;
                        if (!eVar.b(4)) {
                            if (eVar.c < j3) {
                                eVar.a = Integer.MIN_VALUE | eVar.a;
                            }
                            if (eVar.b(WXVideoFileObject.FILE_SIZE_LIMIT)) {
                                a0Var = e0Var.d;
                                long j4 = a0Var.b;
                                e0Var.e.b(i);
                                e0Var.a(j4, e0Var.e.a, i);
                                long j5 = j4 + 1;
                                b = e0Var.e.a[0];
                                if ((b & ByteCompanionObject.MIN_VALUE) != 0) {
                                    i6 = i;
                                } else {
                                    i6 = 0;
                                }
                                int i9 = b & ByteCompanionObject.MAX_VALUE;
                                cVar = eVar.d;
                                if (((com.smartdigimkt.l0.a) cVar).a == null) {
                                    ((com.smartdigimkt.l0.a) cVar).a = new byte[16];
                                }
                                e0Var.a(j5, ((com.smartdigimkt.l0.a) cVar).a, i9);
                                j2 = j5 + ((long) i9);
                                if (i6 != 0) {
                                    e0Var.e.b(2);
                                    e0Var.a(j2, e0Var.e.a, 2);
                                    j2 += 2;
                                    iJ = e0Var.e.j();
                                } else {
                                    iJ = i;
                                }
                                com.smartdigimkt.l0.c cVar2 = eVar.d;
                                iArr = ((com.smartdigimkt.l0.a) cVar2).b;
                                if (iArr != null) {
                                    iArr = new int[iJ];
                                } else {
                                    iArr = new int[iJ];
                                }
                                iArr2 = iArr;
                                iArr3 = ((com.smartdigimkt.l0.a) cVar2).c;
                                if (iArr3 != null) {
                                    iArr3 = new int[iJ];
                                } else {
                                    iArr3 = new int[iJ];
                                }
                                iArr4 = iArr3;
                                if (i6 != 0) {
                                    int i10 = iJ * 6;
                                    e0Var.e.b(i10);
                                    e0Var.a(j2, e0Var.e.a, i10);
                                    j2 += (long) i10;
                                    e0Var.e.c(0);
                                    for (i7 = 0; i7 < iJ; i7++) {
                                        iArr2[i7] = e0Var.e.j();
                                        iArr4[i7] = e0Var.e.h();
                                    }
                                } else {
                                    iArr2[0] = 0;
                                    iArr4[0] = a0Var.a - ((int) (j2 - a0Var.b));
                                }
                                com.smartdigimkt.n0.n nVar = a0Var.c;
                                com.smartdigimkt.l0.c cVar3 = eVar.d;
                                cVar3.a(iJ, iArr2, iArr4, nVar.b, ((com.smartdigimkt.l0.a) cVar3).a, nVar.a, nVar.c, nVar.d);
                                long j6 = a0Var.b;
                                int i11 = (int) (j2 - j6);
                                a0Var.b = j6 + ((long) i11);
                                a0Var.a -= i11;
                            }
                            i3 = e0Var.d.a;
                            byteBuffer = eVar.b;
                            if (byteBuffer == null) {
                                eVar.b = eVar.a(i3);
                            } else {
                                iCapacity = byteBuffer.capacity();
                                iPosition = eVar.b.position();
                                i4 = i3 + iPosition;
                                if (iCapacity < i4) {
                                    byteBufferA = eVar.a(i4);
                                    if (iPosition > 0) {
                                        eVar.b.position(0);
                                        eVar.b.limit(iPosition);
                                        byteBufferA.put(eVar.b);
                                    }
                                    eVar.b = byteBufferA;
                                }
                            }
                            a0 a0Var3 = e0Var.d;
                            j = a0Var3.b;
                            byteBuffer2 = eVar.b;
                            i5 = a0Var3.a;
                            while (true) {
                                c0Var = e0Var.g;
                                if (j >= c0Var.b) {
                                    break;
                                    break;
                                }
                                e0Var.g = c0Var.e;
                            }
                            while (i5 > 0) {
                                int iMin = Math.min(i5, (int) (e0Var.g.b - j));
                                c0 c0Var3 = e0Var.g;
                                com.smartdigimkt.y0.a aVar = c0Var3.d;
                                byteBuffer2.put(aVar.a, ((int) (j - c0Var3.a)) + aVar.b, iMin);
                                i5 -= iMin;
                                j += (long) iMin;
                                c0Var2 = e0Var.g;
                                if (j == c0Var2.b) {
                                    e0Var.g = c0Var2.e;
                                }
                            }
                        }
                        i2 = -4;
                    }
                } else {
                    tVar.a = b0Var.h[iC];
                    e0Var.i = tVar.a;
                    i2 = -5;
                }
            } else if (z2) {
                eVar.a = 4;
                i = 1;
                if (!eVar.b(4)) {
                    if (eVar.c < j3) {
                        eVar.a = Integer.MIN_VALUE | eVar.a;
                    }
                    if (eVar.b(WXVideoFileObject.FILE_SIZE_LIMIT)) {
                        a0Var = e0Var.d;
                        long j7 = a0Var.b;
                        e0Var.e.b(i);
                        e0Var.a(j7, e0Var.e.a, i);
                        long j8 = j7 + 1;
                        b = e0Var.e.a[0];
                        if ((b & ByteCompanionObject.MIN_VALUE) != 0) {
                            i6 = i;
                        } else {
                            i6 = 0;
                        }
                        int i12 = b & ByteCompanionObject.MAX_VALUE;
                        cVar = eVar.d;
                        if (((com.smartdigimkt.l0.a) cVar).a == null) {
                            ((com.smartdigimkt.l0.a) cVar).a = new byte[16];
                        }
                        e0Var.a(j8, ((com.smartdigimkt.l0.a) cVar).a, i12);
                        j2 = j8 + ((long) i12);
                        if (i6 != 0) {
                            e0Var.e.b(2);
                            e0Var.a(j2, e0Var.e.a, 2);
                            j2 += 2;
                            iJ = e0Var.e.j();
                        } else {
                            iJ = i;
                        }
                        com.smartdigimkt.l0.c cVar4 = eVar.d;
                        iArr = ((com.smartdigimkt.l0.a) cVar4).b;
                        if (iArr != null || iArr.length < iJ) {
                            iArr = new int[iJ];
                        }
                        iArr2 = iArr;
                        iArr3 = ((com.smartdigimkt.l0.a) cVar4).c;
                        if (iArr3 != null || iArr3.length < iJ) {
                            iArr3 = new int[iJ];
                        }
                        iArr4 = iArr3;
                        if (i6 != 0) {
                            int i13 = iJ * 6;
                            e0Var.e.b(i13);
                            e0Var.a(j2, e0Var.e.a, i13);
                            j2 += (long) i13;
                            e0Var.e.c(0);
                            while (i7 < iJ) {
                                iArr2[i7] = e0Var.e.j();
                                iArr4[i7] = e0Var.e.h();
                            }
                        } else {
                            iArr2[0] = 0;
                            iArr4[0] = a0Var.a - ((int) (j2 - a0Var.b));
                        }
                        com.smartdigimkt.n0.n nVar2 = a0Var.c;
                        com.smartdigimkt.l0.c cVar5 = eVar.d;
                        cVar5.a(iJ, iArr2, iArr4, nVar2.b, ((com.smartdigimkt.l0.a) cVar5).a, nVar2.a, nVar2.c, nVar2.d);
                        long j9 = a0Var.b;
                        int i14 = (int) (j2 - j9);
                        a0Var.b = j9 + ((long) i14);
                        a0Var.a -= i14;
                    }
                    i3 = e0Var.d.a;
                    byteBuffer = eVar.b;
                    if (byteBuffer == null) {
                        eVar.b = eVar.a(i3);
                    } else {
                        iCapacity = byteBuffer.capacity();
                        iPosition = eVar.b.position();
                        i4 = i3 + iPosition;
                        if (iCapacity < i4) {
                            byteBufferA = eVar.a(i4);
                            if (iPosition > 0) {
                                eVar.b.position(0);
                                eVar.b.limit(iPosition);
                                byteBufferA.put(eVar.b);
                            }
                            eVar.b = byteBufferA;
                        }
                    }
                    a0 a0Var4 = e0Var.d;
                    j = a0Var4.b;
                    byteBuffer2 = eVar.b;
                    i5 = a0Var4.a;
                    while (true) {
                        c0Var = e0Var.g;
                        if (j >= c0Var.b) {
                            break;
                        }
                        e0Var.g = c0Var.e;
                    }
                    while (i5 > 0) {
                        int iMin2 = Math.min(i5, (int) (e0Var.g.b - j));
                        c0 c0Var4 = e0Var.g;
                        com.smartdigimkt.y0.a aVar2 = c0Var4.d;
                        byteBuffer2.put(aVar2.a, ((int) (j - c0Var4.a)) + aVar2.b, iMin2);
                        i5 -= iMin2;
                        j += (long) iMin2;
                        c0Var2 = e0Var.g;
                        if (j == c0Var2.b) {
                            e0Var.g = c0Var2.e;
                        }
                    }
                }
                i2 = -4;
            } else {
                com.smartdigimkt.i0.s sVar2 = b0Var.q;
                if (sVar2 == null || (!z && sVar2 == sVar)) {
                    i2 = -3;
                } else {
                    tVar.a = sVar2;
                    e0Var.i = tVar.a;
                    i2 = -5;
                }
            }
        }
        if (i2 == -4) {
            iVar.a(i8);
            return i2;
        }
        if (i2 == -3) {
            iVar.b(i8);
        }
        return i2;
    }

    @Override // com.smartdigimkt.v0.f0
    public final int a(long j) {
        i iVar = this.b;
        int i = this.a;
        int i2 = 0;
        if (!iVar.w && iVar.H == -9223372036854775807L) {
            e0 e0Var = iVar.q[i];
            if (iVar.K && j > e0Var.b()) {
                b0 b0Var = e0Var.c;
                synchronized (b0Var) {
                    int i3 = b0Var.i;
                    i2 = i3 - b0Var.l;
                    b0Var.l = i3;
                }
            } else {
                int iA = e0Var.a(j, true);
                if (iA != -1) {
                    i2 = iA;
                }
            }
            if (i2 > 0) {
                iVar.a(i);
                return i2;
            }
            iVar.b(i);
        }
        return i2;
    }
}
