package com.smartdigimkt.x0;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import com.smartdigimkt.i0.f0;
import com.smartdigimkt.i0.s;
import com.smartdigimkt.v0.i0;
import com.smartdigimkt.v0.k0;
import com.smartdigimkt.z0.u;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class j extends l {
    /* JADX WARN: Code duplicated, block: B:130:0x0261  */
    /* JADX WARN: Code duplicated, block: B:132:0x0265  */
    /* JADX WARN: Code duplicated, block: B:135:0x0273  */
    /* JADX WARN: Code duplicated, block: B:137:0x0277  */
    /* JADX WARN: Code duplicated, block: B:138:0x027a  */
    /* JADX WARN: Code duplicated, block: B:140:0x027d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0281  */
    /* JADX WARN: Code duplicated, block: B:144:0x0286 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x028a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0292  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x02aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x02ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:167:0x02b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:170:0x02bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x02be  */
    /* JADX WARN: Code duplicated, block: B:172:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x02cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:182:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:186:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:363:0x0597  */
    /* JADX WARN: Code duplicated, block: B:430:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0188  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    @Override // com.smartdigimkt.x0.l
    public final m a(com.smartdigimkt.i0.a[] aVarArr, k0 k0Var) {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        h hVar;
        int[][] iArr;
        k0 k0Var2;
        int i2;
        k0 k0Var3;
        int i3;
        int[][][] iArr2;
        int[] iArr3;
        int[] iArr4;
        ArrayList arrayList;
        int i4;
        int i5;
        int i6;
        boolean zA;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z5;
        int i22;
        int i23;
        int i24;
        int i25;
        Point point;
        int i26;
        int i27;
        int[] iArr5;
        int i28 = 1;
        int[] iArr6 = new int[aVarArr.length + 1];
        int length = aVarArr.length + 1;
        i0[][] i0VarArr = new i0[length][];
        int[][][] iArr7 = new int[aVarArr.length + 1][][];
        for (int i29 = 0; i29 < length; i29++) {
            int i30 = k0Var.a;
            i0VarArr[i29] = new i0[i30];
            iArr7[i29] = new int[i30][];
        }
        int length2 = aVarArr.length;
        int[] iArr8 = new int[length2];
        for (int i31 = 0; i31 < length2; i31++) {
            iArr8[i31] = aVarArr[i31].j();
        }
        int i32 = 0;
        while (i32 < k0Var.a) {
            i0 i0Var = k0Var.b[i32];
            int length3 = aVarArr.length;
            int i33 = 0;
            int i34 = 0;
            while (true) {
                if (i33 >= aVarArr.length) {
                    i27 = i28;
                    break;
                }
                com.smartdigimkt.i0.a aVar = aVarArr[i33];
                i27 = i28;
                for (int i35 = 0; i35 < i0Var.a; i35++) {
                    int iA = aVar.a(i0Var.b[i35]) & 7;
                    if (iA > i34) {
                        if (iA == 4) {
                            length3 = i33;
                            break;
                        }
                        i34 = iA;
                        length3 = i33;
                    }
                }
                i33++;
                i28 = i27;
            }
            if (length3 == aVarArr.length) {
                iArr5 = new int[i0Var.a];
            } else {
                com.smartdigimkt.i0.a aVar2 = aVarArr[length3];
                int[] iArr9 = new int[i0Var.a];
                for (int i36 = 0; i36 < i0Var.a; i36++) {
                    iArr9[i36] = aVar2.a(i0Var.b[i36]);
                }
                iArr5 = iArr9;
            }
            int i37 = iArr6[length3];
            i0VarArr[length3][i37] = i0Var;
            iArr7[length3][i37] = iArr5;
            iArr6[length3] = i37 + 1;
            i32++;
            i28 = i27;
        }
        int i38 = i28;
        k0[] k0VarArr = new k0[aVarArr.length];
        int[] iArr10 = new int[aVarArr.length];
        for (int i39 = 0; i39 < aVarArr.length; i39++) {
            int i40 = iArr6[i39];
            k0VarArr[i39] = new k0((i0[]) u.a(i0VarArr[i39], i40));
            iArr7[i39] = (int[][]) u.a(iArr7[i39], i40);
            iArr10[i39] = aVarArr[i39].a;
        }
        new k0((i0[]) u.a(i0VarArr[aVarArr.length], iArr6[aVarArr.length]));
        i iVar = new i(iArr10, k0VarArr);
        d dVar = (d) ((g) this).a.get();
        int i41 = iVar.a;
        h[] hVarArr = new h[i41];
        int i42 = 0;
        int i43 = 0;
        while (i43 < i41) {
            if (2 == iVar.b[i43]) {
                if (i42 == 0) {
                    k0 k0Var4 = iVar.c[i43];
                    int[][] iArr11 = iArr7[i43];
                    int i44 = iArr8[i43];
                    boolean z6 = dVar.n;
                    int i45 = 0;
                    int i46 = 0;
                    i0 i0Var2 = null;
                    int i47 = 0;
                    int i48 = -1;
                    int i49 = -1;
                    while (i46 < k0Var4.a) {
                        i0 i0Var3 = k0Var4.b[i46];
                        int i50 = dVar.k;
                        int i51 = dVar.l;
                        boolean z7 = dVar.m;
                        k0 k0Var5 = k0Var4;
                        int i52 = i43;
                        ArrayList arrayList2 = new ArrayList(i0Var3.a);
                        int[][][] iArr12 = iArr7;
                        for (int i53 = 0; i53 < i0Var3.a; i53++) {
                            arrayList2.add(Integer.valueOf(i53));
                        }
                        int i54 = Integer.MAX_VALUE;
                        if (i50 == Integer.MAX_VALUE || i51 == Integer.MAX_VALUE) {
                            iArr4 = iArr8;
                        } else {
                            iArr4 = iArr8;
                            int i55 = 0;
                            while (i55 < i0Var3.a) {
                                s sVar = i0Var3.b[i55];
                                int i56 = i55;
                                int i57 = sVar.k;
                                if (i57 > 0) {
                                    z5 = z7;
                                    int i58 = sVar.l;
                                    if (i58 > 0) {
                                        if (z5) {
                                            i20 = i51;
                                            if ((i57 > i58 ? i38 : 0) != (i50 > i51 ? i38 : 0)) {
                                                i23 = i50;
                                                i21 = i23;
                                                i22 = i20;
                                            }
                                            i24 = i57 * i23;
                                            i25 = i58 * i22;
                                            if (i24 >= i25) {
                                                int i59 = u.a;
                                                point = new Point(i22, ((i25 + i57) - 1) / i57);
                                            } else {
                                                int i60 = u.a;
                                                point = new Point(((i24 + i58) - 1) / i58, i23);
                                            }
                                            i26 = sVar.k;
                                            int i61 = sVar.l;
                                            int i62 = i26 * i61;
                                            if (i26 < ((int) (point.x * 0.98f)) && i61 >= ((int) (point.y * 0.98f)) && i62 < i54) {
                                                i54 = i62;
                                            }
                                        } else {
                                            i20 = i51;
                                        }
                                        i22 = i50;
                                        i21 = i22;
                                        i23 = i20;
                                        i24 = i57 * i23;
                                        i25 = i58 * i22;
                                        if (i24 >= i25) {
                                            int i510 = u.a;
                                            point = new Point(i22, ((i25 + i57) - 1) / i57);
                                        } else {
                                            int i63 = u.a;
                                            point = new Point(((i24 + i58) - 1) / i58, i23);
                                        }
                                        i26 = sVar.k;
                                        int i64 = sVar.l;
                                        int i65 = i26 * i64;
                                        if (i26 < ((int) (point.x * 0.98f))) {
                                        }
                                    } else {
                                        i20 = i51;
                                        i21 = i50;
                                    }
                                } else {
                                    i20 = i51;
                                    i21 = i50;
                                    z5 = z7;
                                }
                                i55 = i56 + 1;
                                z7 = z5;
                                i51 = i20;
                                i50 = i21;
                            }
                            if (i54 != Integer.MAX_VALUE) {
                                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                    s sVar2 = i0Var3.b[((Integer) arrayList2.get(size)).intValue()];
                                    int i66 = sVar2.k;
                                    int i67 = (i66 == -1 || (i19 = sVar2.l) == -1) ? -1 : i66 * i19;
                                    if (i67 == -1 || i67 > i54) {
                                        arrayList2.remove(size);
                                    }
                                }
                            }
                        }
                        int[] iArr13 = iArr11[i46];
                        int i68 = i47;
                        int i69 = i48;
                        int i70 = i49;
                        int i71 = 0;
                        while (i71 < i0Var3.a) {
                            int[] iArr14 = iArr13;
                            if (g.a(iArr13[i71], dVar.q)) {
                                s sVar3 = i0Var3.b[i71];
                                if (arrayList2.contains(Integer.valueOf(i71))) {
                                    int i72 = sVar3.k;
                                    arrayList = arrayList2;
                                    i5 = ((i72 == -1 || i72 <= dVar.g) && ((i17 = sVar3.l) == -1 || i17 <= dVar.h) && ((i18 = sVar3.b) == -1 || i18 <= dVar.i)) ? i38 : 0;
                                    if (i5 == 0 || dVar.j) {
                                        if (i5 != 0) {
                                            i6 = 2;
                                        } else {
                                            i6 = i38;
                                        }
                                        int i73 = i5;
                                        i4 = i71;
                                        zA = g.a(iArr14[i71], false);
                                        if (zA) {
                                            i6 += 1000;
                                        }
                                        if (i6 > i68) {
                                            i7 = i38;
                                        } else {
                                            i7 = 0;
                                        }
                                        if (i6 == i68) {
                                            if (dVar.n) {
                                                i16 = sVar3.b;
                                                if (i16 == -1) {
                                                    if (i69 == -1) {
                                                        int i74 = sVar3.b;
                                                        i8 = sVar3.k;
                                                        if (i8 != -1 || (i10 = sVar3.l) == -1) {
                                                            i9 = -1;
                                                        } else {
                                                            i9 = i10 * i8;
                                                        }
                                                        i69 = i74;
                                                        i70 = i9;
                                                        i0Var2 = i0Var3;
                                                        i68 = i6;
                                                        i45 = i4;
                                                    }
                                                } else if (i69 != -1 && i16 - i69 < 0) {
                                                    int i75 = sVar3.b;
                                                    i8 = sVar3.k;
                                                    if (i8 != -1) {
                                                        i9 = -1;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i69 = i75;
                                                    i70 = i9;
                                                    i0Var2 = i0Var3;
                                                    i68 = i6;
                                                    i45 = i4;
                                                }
                                            } else {
                                                i11 = sVar3.k;
                                                if (i11 != -1 || (i15 = sVar3.l) == -1) {
                                                    i12 = -1;
                                                } else {
                                                    i12 = i11 * i15;
                                                }
                                                if (i12 != i70) {
                                                    i13 = sVar3.b;
                                                    if (i13 == -1) {
                                                        if (i69 == -1) {
                                                            i14 = 0;
                                                        } else {
                                                            i14 = -1;
                                                        }
                                                    } else if (i69 == -1) {
                                                        i14 = i38;
                                                    } else {
                                                        i14 = i13 - i69;
                                                    }
                                                } else if (i12 == -1) {
                                                    if (i70 == -1) {
                                                        i14 = 0;
                                                    } else {
                                                        i14 = -1;
                                                    }
                                                } else if (i70 == -1) {
                                                    i14 = i38;
                                                } else {
                                                    i14 = i12 - i70;
                                                }
                                                if (zA || i73 == 0) {
                                                    if (i14 < 0) {
                                                        int i76 = sVar3.b;
                                                        i8 = sVar3.k;
                                                        if (i8 != -1) {
                                                            i9 = -1;
                                                        } else {
                                                            i9 = -1;
                                                        }
                                                        i69 = i76;
                                                        i70 = i9;
                                                        i0Var2 = i0Var3;
                                                        i68 = i6;
                                                        i45 = i4;
                                                    }
                                                } else if (i14 > 0) {
                                                    int i77 = sVar3.b;
                                                    i8 = sVar3.k;
                                                    if (i8 != -1) {
                                                        i9 = -1;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i69 = i77;
                                                    i70 = i9;
                                                    i0Var2 = i0Var3;
                                                    i68 = i6;
                                                    i45 = i4;
                                                }
                                            }
                                        } else if (i7 != 0) {
                                            int i78 = sVar3.b;
                                            i8 = sVar3.k;
                                            if (i8 != -1) {
                                                i9 = -1;
                                            } else {
                                                i9 = -1;
                                            }
                                            i69 = i78;
                                            i70 = i9;
                                            i0Var2 = i0Var3;
                                            i68 = i6;
                                            i45 = i4;
                                        }
                                    }
                                    i71 = i4 + 1;
                                    iArr13 = iArr14;
                                    arrayList2 = arrayList;
                                } else {
                                    arrayList = arrayList2;
                                }
                                if (i5 == 0) {
                                }
                                if (i5 != 0) {
                                    i6 = 2;
                                } else {
                                    i6 = i38;
                                }
                                int i79 = i5;
                                i4 = i71;
                                zA = g.a(iArr14[i71], false);
                                if (zA) {
                                    i6 += 1000;
                                }
                                if (i6 > i68) {
                                    i7 = i38;
                                } else {
                                    i7 = 0;
                                }
                                if (i6 == i68) {
                                    if (dVar.n) {
                                        i16 = sVar3.b;
                                        if (i16 == -1) {
                                            if (i69 == -1) {
                                                int i710 = sVar3.b;
                                                i8 = sVar3.k;
                                                if (i8 != -1) {
                                                    i9 = -1;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i69 = i710;
                                                i70 = i9;
                                                i0Var2 = i0Var3;
                                                i68 = i6;
                                                i45 = i4;
                                            }
                                        } else if (i69 != -1) {
                                            int i711 = sVar3.b;
                                            i8 = sVar3.k;
                                            if (i8 != -1) {
                                                i9 = -1;
                                            } else {
                                                i9 = -1;
                                            }
                                            i69 = i711;
                                            i70 = i9;
                                            i0Var2 = i0Var3;
                                            i68 = i6;
                                            i45 = i4;
                                        }
                                    } else {
                                        i11 = sVar3.k;
                                        if (i11 != -1) {
                                            i12 = -1;
                                        } else {
                                            i12 = -1;
                                        }
                                        if (i12 != i70) {
                                            i13 = sVar3.b;
                                            if (i13 == -1) {
                                                if (i69 == -1) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = -1;
                                                }
                                            } else if (i69 == -1) {
                                                i14 = i38;
                                            } else {
                                                i14 = i13 - i69;
                                            }
                                        } else if (i12 == -1) {
                                            if (i70 == -1) {
                                                i14 = 0;
                                            } else {
                                                i14 = -1;
                                            }
                                        } else if (i70 == -1) {
                                            i14 = i38;
                                        } else {
                                            i14 = i12 - i70;
                                        }
                                        if (zA) {
                                            if (i14 < 0) {
                                                int i712 = sVar3.b;
                                                i8 = sVar3.k;
                                                if (i8 != -1) {
                                                    i9 = -1;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i69 = i712;
                                                i70 = i9;
                                                i0Var2 = i0Var3;
                                                i68 = i6;
                                                i45 = i4;
                                            }
                                        } else if (i14 < 0) {
                                            int i713 = sVar3.b;
                                            i8 = sVar3.k;
                                            if (i8 != -1) {
                                                i9 = -1;
                                            } else {
                                                i9 = -1;
                                            }
                                            i69 = i713;
                                            i70 = i9;
                                            i0Var2 = i0Var3;
                                            i68 = i6;
                                            i45 = i4;
                                        }
                                    }
                                } else if (i7 != 0) {
                                    int i714 = sVar3.b;
                                    i8 = sVar3.k;
                                    if (i8 != -1) {
                                        i9 = -1;
                                    } else {
                                        i9 = -1;
                                    }
                                    i69 = i714;
                                    i70 = i9;
                                    i0Var2 = i0Var3;
                                    i68 = i6;
                                    i45 = i4;
                                }
                                i71 = i4 + 1;
                                iArr13 = iArr14;
                                arrayList2 = arrayList;
                            } else {
                                arrayList = arrayList2;
                            }
                            i4 = i71;
                            i71 = i4 + 1;
                            iArr13 = iArr14;
                            arrayList2 = arrayList;
                        }
                        i46++;
                        i47 = i68;
                        i48 = i69;
                        i49 = i70;
                        k0Var4 = k0Var5;
                        i43 = i52;
                        iArr7 = iArr12;
                        iArr8 = iArr4;
                    }
                    i3 = i43;
                    iArr2 = iArr7;
                    iArr3 = iArr8;
                    h hVar2 = i0Var2 == null ? null : new h(i0Var2, i45);
                    hVarArr[i3] = hVar2;
                    i42 = hVar2 != null ? i38 : 0;
                } else {
                    i3 = i43;
                    iArr2 = iArr7;
                    iArr3 = iArr8;
                }
                int i80 = iVar.c[i3].a;
            } else {
                i3 = i43;
                iArr2 = iArr7;
                iArr3 = iArr8;
            }
            i43 = i3 + 1;
            iArr7 = iArr2;
            iArr8 = iArr3;
        }
        int[][][] iArr15 = iArr7;
        int[] iArr16 = iArr8;
        boolean z8 = false;
        boolean z9 = false;
        int i81 = 0;
        while (i81 < i41) {
            int i82 = iVar.b[i81];
            if (i82 != i38) {
                if (i82 == 2) {
                    z3 = z8;
                    z4 = z9;
                } else if (i82 != 3) {
                    k0 k0Var6 = iVar.c[i81];
                    int[][] iArr17 = iArr15[i81];
                    i0 i0Var4 = null;
                    int i83 = 0;
                    int i84 = 0;
                    int i85 = 0;
                    while (i83 < k0Var6.a) {
                        i0 i0Var5 = k0Var6.b[i83];
                        int[] iArr18 = iArr17[i83];
                        boolean z10 = z8;
                        int i86 = 0;
                        while (i86 < i0Var5.a) {
                            boolean z11 = z9;
                            if (g.a(iArr18[i86], dVar.q)) {
                                int i87 = (i0Var5.b[i86].x & 1) != 0 ? 2 : 1;
                                k0Var3 = k0Var6;
                                if (g.a(iArr18[i86], false)) {
                                    i87 += 1000;
                                }
                                if (i87 > i85) {
                                    i85 = i87;
                                    i0Var4 = i0Var5;
                                    i84 = i86;
                                }
                            } else {
                                k0Var3 = k0Var6;
                            }
                            i86++;
                            z9 = z11;
                            k0Var6 = k0Var3;
                        }
                        i83++;
                        z8 = z10;
                    }
                    z3 = z8;
                    z4 = z9;
                    hVarArr[i81] = i0Var4 == null ? null : new h(i0Var4, i84);
                } else {
                    z3 = z8;
                    z4 = z9;
                    if (!z4) {
                        k0 k0Var7 = iVar.c[i81];
                        int[][] iArr19 = iArr15[i81];
                        i0 i0Var6 = null;
                        int i88 = 0;
                        int i89 = 0;
                        int i90 = 0;
                        while (i88 < k0Var7.a) {
                            i0 i0Var7 = k0Var7.b[i88];
                            int[] iArr20 = iArr19[i88];
                            i0 i0Var8 = i0Var6;
                            int i91 = i90;
                            int i92 = 0;
                            while (i92 < i0Var7.a) {
                                if (g.a(iArr20[i92], dVar.q)) {
                                    s sVar4 = i0Var7.b[i92];
                                    k0Var2 = k0Var7;
                                    int i93 = (~dVar.f) & sVar4.x;
                                    boolean z12 = (i93 & 1) != 0;
                                    boolean z13 = (i93 & 2) != 0;
                                    boolean zA2 = g.a(sVar4, dVar.d);
                                    if (zA2 || (dVar.e && (TextUtils.isEmpty(sVar4.y) || g.a(sVar4, "und")))) {
                                        i2 = (z12 ? 8 : !z13 ? 6 : 4) + (zA2 ? 1 : 0);
                                    } else if (z12) {
                                        i2 = 3;
                                    } else if (z13) {
                                        i2 = g.a(sVar4, dVar.c) ? 2 : 1;
                                    }
                                    if (g.a(iArr20[i92], false)) {
                                        i2 += 1000;
                                    }
                                    if (i2 > i91) {
                                        i91 = i2;
                                        i89 = i92;
                                        i0Var8 = i0Var7;
                                    }
                                } else {
                                    k0Var2 = k0Var7;
                                }
                                i92++;
                                k0Var7 = k0Var2;
                            }
                            i88++;
                            i90 = i91;
                            i0Var6 = i0Var8;
                        }
                        h hVar3 = i0Var6 == null ? null : new h(i0Var6, i89);
                        hVarArr[i81] = hVar3;
                        if (hVar3 != null) {
                            z8 = z3;
                            z9 = true;
                        } else {
                            z8 = z3;
                            z9 = false;
                        }
                    }
                }
                z8 = z3;
                z9 = z4;
            } else {
                z3 = z8;
                z4 = z9;
                if (z3) {
                    z8 = z3;
                    z9 = z4;
                } else {
                    k0 k0Var8 = iVar.c[i81];
                    int[][] iArr21 = iArr15[i81];
                    int i94 = iArr16[i81];
                    b bVar = null;
                    int i95 = 0;
                    int i96 = -1;
                    int i97 = -1;
                    while (i95 < k0Var8.a) {
                        i0 i0Var9 = k0Var8.b[i95];
                        int[] iArr22 = iArr21[i95];
                        b bVar2 = bVar;
                        int i98 = 0;
                        while (i98 < i0Var9.a) {
                            if (g.a(iArr22[i98], dVar.q)) {
                                iArr = iArr21;
                                b bVar3 = new b(i0Var9.b[i98], dVar, iArr22[i98]);
                                if (bVar2 == null || bVar3.compareTo(bVar2) > 0) {
                                    i96 = i95;
                                    i97 = i98;
                                    bVar2 = bVar3;
                                }
                            } else {
                                iArr = iArr21;
                            }
                            i98++;
                            iArr21 = iArr;
                        }
                        i95++;
                        bVar = bVar2;
                    }
                    if (i96 == -1) {
                        hVar = null;
                    } else {
                        i0 i0Var10 = k0Var8.b[i96];
                        boolean z14 = dVar.n;
                        hVar = new h(i0Var10, i97);
                    }
                    hVarArr[i81] = hVar;
                    if (hVar != null) {
                        z9 = z4;
                        z8 = true;
                    } else {
                        z9 = z4;
                        z8 = false;
                    }
                }
            }
            i81++;
            i38 = 1;
        }
        for (int i99 = 0; i99 < i41; i99++) {
            if (dVar.b.get(i99)) {
                hVarArr[i99] = null;
            } else {
                k0 k0Var9 = iVar.c[i99];
                Map map = (Map) dVar.a.get(i99);
                if (map != null && map.containsKey(k0Var9)) {
                    Map map2 = (Map) dVar.a.get(i99);
                    f fVar = map2 != null ? (f) map2.get(k0Var9) : null;
                    if (fVar == null) {
                        hVarArr[i99] = null;
                    } else {
                        if (fVar.c != 1) {
                            throw null;
                        }
                        hVarArr[i99] = new h(k0Var9.b[fVar.a], fVar.b[0]);
                    }
                }
            }
        }
        boolean z15 = false;
        f0[] f0VarArr = new f0[i41];
        for (int i100 = 0; i100 < i41; i100++) {
            f0VarArr[i100] = (dVar.b.get(i100) || (iVar.b[i100] != 5 && hVarArr[i100] == null)) ? null : f0.b;
        }
        int i101 = dVar.r;
        if (i101 != 0) {
            int i102 = 0;
            int i103 = -1;
            int i104 = -1;
            while (true) {
                if (i102 >= iVar.a) {
                    z = true;
                    i = -1;
                    z2 = true;
                    break;
                }
                int i105 = iVar.b[i102];
                h hVar4 = hVarArr[i102];
                if (i105 != 1 && i105 != 2) {
                    break;
                    break;
                }
                if (hVar4 == null) {
                    break;
                    break;
                }
                int[][] iArr23 = iArr15[i102];
                k0 k0Var10 = iVar.c[i102];
                i0 i0Var11 = hVar4.a;
                int i106 = 0;
                while (true) {
                    if (i106 >= k0Var10.a) {
                        i106 = -1;
                        break;
                    }
                    if (k0Var10.b[i106] == i0Var11) {
                        break;
                    }
                    i106++;
                }
                int i107 = 0;
                while (true) {
                    int[] iArr24 = hVar4.b;
                    if (i107 >= iArr24.length) {
                        z = true;
                        i = -1;
                        if (i105 != 1) {
                            if (i104 == -1) {
                                i104 = i102;
                                break;
                            }
                            z2 = false;
                            break;
                        }
                        if (i103 == -1) {
                            i103 = i102;
                            break;
                        }
                        z2 = false;
                        break;
                    }
                    if ((iArr23[i106][iArr24[i107]] & 32) != 32) {
                        break;
                    }
                    i107++;
                }
                i102++;
            }
            if (i103 != i && i104 != i) {
                z15 = z;
            }
            if (z2 & z15) {
                f0 f0Var = new f0(i101);
                f0VarArr[i103] = f0Var;
                f0VarArr[i104] = f0Var;
            }
        }
        Pair pairCreate = Pair.create(f0VarArr, hVarArr);
        return new m((f0[]) pairCreate.first, (h[]) pairCreate.second, iVar);
    }
}
