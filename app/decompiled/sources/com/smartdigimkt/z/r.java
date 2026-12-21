package com.smartdigimkt.z;

import android.text.TextUtils;
import com.smartdigimkt.sdk.core.SDKContext;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class r implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.smartdigimkt.b3.c b;
    public final /* synthetic */ com.smartdigimkt.h0.m c;

    public r(int i, com.smartdigimkt.b3.c cVar, com.smartdigimkt.h0.m mVar) {
        this.a = i;
        this.b = cVar;
        this.c = mVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x0188 A[Catch: all -> 0x0096, TRY_LEAVE, TryCatch #2 {all -> 0x0096, blocks: (B:35:0x0092, B:96:0x0144, B:99:0x014f, B:102:0x015b, B:105:0x0167, B:110:0x0178, B:112:0x0188, B:109:0x0174, B:83:0x012a, B:39:0x009d, B:40:0x00a1, B:41:0x00a5, B:42:0x00a9, B:45:0x00b1, B:47:0x00c2, B:48:0x00c6, B:49:0x00ca, B:50:0x00ce, B:51:0x00d2, B:52:0x00d5, B:53:0x00d8, B:54:0x00db, B:55:0x00de, B:56:0x00e1, B:57:0x00e4, B:58:0x00e7, B:59:0x00ea, B:60:0x00ed, B:61:0x00f0, B:62:0x00f3, B:63:0x00f6, B:64:0x00f9, B:65:0x00fc, B:66:0x00ff, B:67:0x0102, B:68:0x0105, B:69:0x0108, B:70:0x010b, B:71:0x010e, B:72:0x0111, B:73:0x0114, B:74:0x0117, B:75:0x011a, B:76:0x011d), top: B:288:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:114:0x018d  */
    /* JADX WARN: Code duplicated, block: B:122:0x019c  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b5 A[Catch: all -> 0x01c2, TryCatch #0 {all -> 0x01c2, blocks: (B:130:0x01ad, B:132:0x01b5, B:134:0x01bb, B:149:0x01f8, B:151:0x01fd, B:143:0x01d3), top: B:284:0x01ad }] */
    /* JADX WARN: Code duplicated, block: B:134:0x01bb A[Catch: all -> 0x01c2, TryCatch #0 {all -> 0x01c2, blocks: (B:130:0x01ad, B:132:0x01b5, B:134:0x01bb, B:149:0x01f8, B:151:0x01fd, B:143:0x01d3), top: B:284:0x01ad }] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f8 A[Catch: all -> 0x01c2, TryCatch #0 {all -> 0x01c2, blocks: (B:130:0x01ad, B:132:0x01b5, B:134:0x01bb, B:149:0x01f8, B:151:0x01fd, B:143:0x01d3), top: B:284:0x01ad }] */
    /* JADX WARN: Code duplicated, block: B:151:0x01fd A[Catch: all -> 0x01c2, TRY_LEAVE, TryCatch #0 {all -> 0x01c2, blocks: (B:130:0x01ad, B:132:0x01b5, B:134:0x01bb, B:149:0x01f8, B:151:0x01fd, B:143:0x01d3), top: B:284:0x01ad }] */
    /* JADX WARN: Code duplicated, block: B:157:0x021d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0220  */
    /* JADX WARN: Code duplicated, block: B:160:0x0224 A[Catch: all -> 0x022d, TryCatch #9 {all -> 0x022d, blocks: (B:155:0x0217, B:180:0x025a, B:183:0x0264, B:160:0x0224, B:178:0x0252), top: B:302:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0237  */
    /* JADX WARN: Code duplicated, block: B:167:0x023a  */
    /* JADX WARN: Code duplicated, block: B:169:0x023e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0241  */
    /* JADX WARN: Code duplicated, block: B:172:0x0245  */
    /* JADX WARN: Code duplicated, block: B:173:0x0248  */
    /* JADX WARN: Code duplicated, block: B:175:0x024c  */
    /* JADX WARN: Code duplicated, block: B:176:0x024f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0252 A[Catch: all -> 0x022d, TryCatch #9 {all -> 0x022d, blocks: (B:155:0x0217, B:180:0x025a, B:183:0x0264, B:160:0x0224, B:178:0x0252), top: B:302:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x025a A[Catch: all -> 0x022d, TryCatch #9 {all -> 0x022d, blocks: (B:155:0x0217, B:180:0x025a, B:183:0x0264, B:160:0x0224, B:178:0x0252), top: B:302:0x0217 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0261  */
    /* JADX WARN: Code duplicated, block: B:194:0x0292  */
    /* JADX WARN: Code duplicated, block: B:211:0x02df A[Catch: all -> 0x0288, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0288, blocks: (B:187:0x0280, B:199:0x02a5, B:195:0x029a, B:198:0x02a2, B:203:0x02c7, B:211:0x02df), top: B:290:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:219:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:221:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:222:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:223:0x0300  */
    /* JADX WARN: Code duplicated, block: B:224:0x0303  */
    /* JADX WARN: Code duplicated, block: B:225:0x0306  */
    /* JADX WARN: Code duplicated, block: B:226:0x0309  */
    /* JADX WARN: Code duplicated, block: B:227:0x030c  */
    /* JADX WARN: Code duplicated, block: B:228:0x030f  */
    /* JADX WARN: Code duplicated, block: B:229:0x0312  */
    /* JADX WARN: Code duplicated, block: B:230:0x0315  */
    /* JADX WARN: Code duplicated, block: B:231:0x0318  */
    /* JADX WARN: Code duplicated, block: B:232:0x031b  */
    /* JADX WARN: Code duplicated, block: B:233:0x031e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0321  */
    /* JADX WARN: Code duplicated, block: B:235:0x0324  */
    /* JADX WARN: Code duplicated, block: B:236:0x0327  */
    /* JADX WARN: Code duplicated, block: B:237:0x032a  */
    /* JADX WARN: Code duplicated, block: B:238:0x032d  */
    /* JADX WARN: Code duplicated, block: B:239:0x0330  */
    /* JADX WARN: Code duplicated, block: B:240:0x0333  */
    /* JADX WARN: Code duplicated, block: B:241:0x0336  */
    /* JADX WARN: Code duplicated, block: B:242:0x0339  */
    /* JADX WARN: Code duplicated, block: B:243:0x033c  */
    /* JADX WARN: Code duplicated, block: B:244:0x033f  */
    /* JADX WARN: Code duplicated, block: B:245:0x0342  */
    /* JADX WARN: Code duplicated, block: B:246:0x0345  */
    /* JADX WARN: Code duplicated, block: B:247:0x0348  */
    /* JADX WARN: Code duplicated, block: B:248:0x034b  */
    /* JADX WARN: Code duplicated, block: B:249:0x034e  */
    /* JADX WARN: Code duplicated, block: B:250:0x0351  */
    /* JADX WARN: Code duplicated, block: B:251:0x0354  */
    /* JADX WARN: Code duplicated, block: B:252:0x0357  */
    /* JADX WARN: Code duplicated, block: B:258:0x036c  */
    /* JADX WARN: Code duplicated, block: B:262:0x037c A[Catch: all -> 0x0379, TRY_LEAVE, TryCatch #4 {all -> 0x0379, blocks: (B:259:0x0373, B:262:0x037c), top: B:292:0x0373 }] */
    /* JADX WARN: Code duplicated, block: B:267:0x038f  */
    /* JADX WARN: Code duplicated, block: B:269:0x0395  */
    /* JADX WARN: Code duplicated, block: B:271:0x039c  */
    /* JADX WARN: Code duplicated, block: B:294:0x0361 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        LinkedHashMap linkedHashMap;
        com.smartdigimkt.h0.m mVar;
        String str2;
        String str3;
        com.smartdigimkt.f4.m mVar2;
        String str4;
        String[] strArr;
        boolean z;
        long jCurrentTimeMillis;
        ArrayList arrayList;
        ArrayList arrayList2;
        HashMap map;
        com.smartdigimkt.h0.b bVar;
        int i;
        boolean z2;
        boolean z3;
        int length;
        boolean z4;
        int i2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList5;
        LinkedHashMap linkedHashMap3;
        String str5;
        int i3;
        int i4;
        String[] strArr2;
        LinkedHashMap linkedHashMap4;
        ArrayList arrayList6;
        ArrayList arrayList7;
        boolean z5;
        long j;
        com.smartdigimkt.h0.b bVar2;
        int i5;
        boolean zA;
        com.smartdigimkt.b3.l lVar;
        String strA;
        com.smartdigimkt.h0.m mVar3;
        LinkedHashMap linkedHashMap5;
        char c;
        String str6;
        com.smartdigimkt.b3.b bVar3;
        com.smartdigimkt.b3.b bVar4;
        JSONObject jSONObject;
        Thread.currentThread().getName();
        com.smartdigimkt.e3.a aVar = this.b;
        if (aVar instanceof com.smartdigimkt.e3.a) {
            com.smartdigimkt.e3.a aVar2 = aVar;
            com.smartdigimkt.b3.e eVar = ((com.smartdigimkt.b3.c) aVar).w;
            boolean zA2 = eVar != null ? s.a(eVar, this.a) : false;
            if (this.a == 8) {
                String str7 = aVar2.S;
                if (!TextUtils.isEmpty(str7)) {
                    new com.smartdigimkt.f4.k(str7, this.c.b, zA2).a(0, (com.smartdigimkt.a4.b) null);
                }
            }
            com.smartdigimkt.f4.j jVar = new com.smartdigimkt.f4.j(this.a, aVar2, this.c.b);
            com.smartdigimkt.g4.h hVar = ((com.smartdigimkt.f4.b) jVar).d;
            if (!TextUtils.isEmpty(hVar instanceof com.smartdigimkt.g4.h ? hVar.c : "")) {
                String str8 = this.c.d;
                try {
                    if (!TextUtils.isEmpty(str8) && (jSONObject = jVar.r) != null) {
                        jSONObject.put("scenario", str8);
                    }
                } catch (Throwable unused) {
                }
                jVar.a(0, (com.smartdigimkt.a4.b) null);
            }
        } else {
            int i6 = this.a;
            com.smartdigimkt.b3.l lVar2 = (com.smartdigimkt.b3.l) aVar;
            com.smartdigimkt.h0.m mVar4 = this.c;
            com.smartdigimkt.b3.n nVar = lVar2.W;
            if (nVar != null) {
                LinkedHashMap linkedHashMapA = com.smartdigimkt.r4.k.a(nVar.a);
                HashMap map2 = mVar4.p ? new HashMap() : linkedHashMapA;
                try {
                    switch (i6) {
                        case 1:
                            strArr = nVar.f;
                            break;
                        case 2:
                            strArr = nVar.g;
                            break;
                        case 3:
                            strArr = nVar.h;
                            break;
                        case 4:
                            strArr = nVar.i;
                            break;
                        case 5:
                            strArr = nVar.j;
                            break;
                        case 6:
                            strArr = nVar.o;
                            break;
                        case 7:
                            strArr = nVar.p;
                            break;
                        case 8:
                            strArr = nVar.d;
                            break;
                        case 9:
                            strArr = nVar.e;
                            break;
                        case 10:
                            strArr = nVar.b;
                            break;
                        case 11:
                            strArr = nVar.k;
                            break;
                        case 12:
                            strArr = nVar.m;
                            break;
                        case 13:
                            strArr = nVar.n;
                            break;
                        case 14:
                            strArr = nVar.l;
                            break;
                        case 15:
                            strArr = nVar.t;
                            break;
                        case 16:
                            strArr = nVar.u;
                            break;
                        case 17:
                            strArr = nVar.v;
                            break;
                        case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                            strArr = nVar.q;
                            break;
                        case 19:
                            strArr = nVar.r;
                            break;
                        case 20:
                            strArr = nVar.w;
                            break;
                        case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                            strArr = nVar.s;
                            break;
                        case ConstantsAPI.COMMAND_PAY_INSURANCE /* 22 */:
                        default:
                            strArr = null;
                            break;
                        case ConstantsAPI.COMMAND_SUBSCRIBE_MINI_PROGRAM_MSG /* 23 */:
                            strArr = nVar.x;
                            break;
                        case 24:
                            strArr = nVar.y;
                            break;
                        case 25:
                            strArr = nVar.z;
                            break;
                        case 26:
                            strArr = nVar.A;
                            break;
                        case 27:
                            strArr = nVar.B;
                            break;
                        case ConstantsAPI.COMMAND_PRELOAD_MINI_PROGRAM /* 28 */:
                            strArr = nVar.D;
                            break;
                        case ConstantsAPI.COMMAND_LAUNCH_WX_MINIPROGRAM_WITH_TOKEN /* 29 */:
                            strArr = nVar.C;
                            break;
                        case 30:
                            strArr = nVar.E;
                            break;
                        case ConstantsAPI.COMMAND_LAUNCH_WX_SEND_TDI_AUTH /* 31 */:
                            strArr = nVar.F;
                            break;
                        case 32:
                            com.smartdigimkt.h0.n nVar2 = mVar4.h;
                            HashMap map3 = nVar.G;
                            if (nVar2 == null || map3 == null) {
                                strArr = null;
                            } else {
                                strArr = (String[]) map3.get(Integer.valueOf(nVar2.g));
                            }
                            break;
                        case 33:
                            strArr = nVar.H;
                            break;
                        case 34:
                            strArr = nVar.I;
                            break;
                        case ConstantsAPI.COMMAND_FINDER_OPEN_LIVE /* 35 */:
                            strArr = nVar.p0;
                            break;
                        case 36:
                            strArr = nVar.c;
                            break;
                    }
                    if (strArr != null) {
                        boolean z6 = (i6 == 8 || i6 == 9) ? ((com.smartdigimkt.b3.c) lVar2).w.Z : false;
                        boolean z7 = i6 == 8 || i6 == 9 || i6 == 24 || i6 == 10 || i6 == 36;
                        ArrayList arrayList8 = z7 ? new ArrayList() : null;
                        ArrayList arrayList9 = z7 ? new ArrayList() : null;
                        LinkedHashMap linkedHashMap6 = z7 ? new LinkedHashMap() : null;
                        try {
                            if (i6 == 8) {
                                z = z7;
                                jCurrentTimeMillis = mVar4.n;
                                if (jCurrentTimeMillis > 0) {
                                }
                                arrayList = new ArrayList();
                                arrayList2 = new ArrayList();
                                map = map2;
                                bVar = mVar4.i;
                                if (bVar != null) {
                                    i = bVar.c;
                                } else {
                                    i = 0;
                                }
                                str = "";
                                if (i6 != 9 && i == 1001) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (i6 == 9) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                length = strArr.length;
                                z4 = z2;
                                i2 = 0;
                                while (i2 < length) {
                                    linkedHashMap3 = linkedHashMapA;
                                    try {
                                        str5 = strArr[i2];
                                        if (TextUtils.isEmpty(str5)) {
                                            i3 = i2;
                                            i4 = length;
                                        } else {
                                            i3 = i2;
                                            bVar2 = mVar4.i;
                                            if (bVar2 != null) {
                                                i5 = bVar2.c;
                                            } else {
                                                i5 = 0;
                                            }
                                            i4 = length;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (i6 == 9 && i5 == 1001) {
                                                                zA = com.smartdigimkt.c0.k.a(str5);
                                                                boolean zB = com.smartdigimkt.c0.k.b(str5);
                                                                if (!zA || zB) {
                                                                }
                                                                strArr = strArr2;
                                                                mVar4 = mVar;
                                                                arrayList9 = arrayList6;
                                                                arrayList2 = arrayList7;
                                                                i2 = i3 + 1;
                                                                length = i4;
                                                                arrayList8 = arrayList8;
                                                                linkedHashMapA = linkedHashMap;
                                                                jCurrentTimeMillis = j;
                                                                z3 = z5;
                                                                linkedHashMap6 = linkedHashMap4;
                                                            }
                                                            lVar.r = z6;
                                                            lVar.a(0, (com.smartdigimkt.a4.b) null);
                                                            strArr = strArr2;
                                                            mVar4 = mVar;
                                                            arrayList9 = arrayList6;
                                                            arrayList2 = arrayList7;
                                                            i2 = i3 + 1;
                                                            length = i4;
                                                            arrayList8 = arrayList8;
                                                            linkedHashMapA = linkedHashMap;
                                                            jCurrentTimeMillis = j;
                                                            z3 = z5;
                                                            linkedHashMap6 = linkedHashMap4;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            th.printStackTrace();
                                                            switch (i6) {
                                                                case 1:
                                                                    str2 = nVar.M;
                                                                    str3 = str2;
                                                                    break;
                                                                case 2:
                                                                    str2 = nVar.N;
                                                                    str3 = str2;
                                                                    break;
                                                                case 3:
                                                                    str2 = nVar.O;
                                                                    str3 = str2;
                                                                    break;
                                                                case 4:
                                                                    str2 = nVar.P;
                                                                    str3 = str2;
                                                                    break;
                                                                case 5:
                                                                    str2 = nVar.Q;
                                                                    str3 = str2;
                                                                    break;
                                                                case 6:
                                                                    str2 = nVar.V;
                                                                    str3 = str2;
                                                                    break;
                                                                case 7:
                                                                    str2 = nVar.W;
                                                                    str3 = str2;
                                                                    break;
                                                                case 8:
                                                                    str2 = nVar.K;
                                                                    str3 = str2;
                                                                    break;
                                                                case 9:
                                                                    str2 = nVar.L;
                                                                    str3 = str2;
                                                                    break;
                                                                case 10:
                                                                    str2 = nVar.J;
                                                                    str3 = str2;
                                                                    break;
                                                                case 11:
                                                                    str2 = nVar.R;
                                                                    str3 = str2;
                                                                    break;
                                                                case 12:
                                                                    str2 = nVar.T;
                                                                    str3 = str2;
                                                                    break;
                                                                case 13:
                                                                    str2 = nVar.U;
                                                                    str3 = str2;
                                                                    break;
                                                                case 14:
                                                                    str2 = nVar.S;
                                                                    str3 = str2;
                                                                    break;
                                                                case 15:
                                                                    str2 = nVar.a0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 16:
                                                                    str2 = nVar.b0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 17:
                                                                    str2 = nVar.c0;
                                                                    str3 = str2;
                                                                    break;
                                                                case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                                                                    str2 = nVar.X;
                                                                    str3 = str2;
                                                                    break;
                                                                case 19:
                                                                    str2 = nVar.Y;
                                                                    str3 = str2;
                                                                    break;
                                                                case 20:
                                                                    str2 = nVar.d0;
                                                                    str3 = str2;
                                                                    break;
                                                                case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                                                                    str2 = nVar.Z;
                                                                    str3 = str2;
                                                                    break;
                                                                case ConstantsAPI.COMMAND_PAY_INSURANCE /* 22 */:
                                                                case 32:
                                                                default:
                                                                    str3 = str;
                                                                    break;
                                                                case ConstantsAPI.COMMAND_SUBSCRIBE_MINI_PROGRAM_MSG /* 23 */:
                                                                    str2 = nVar.e0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 24:
                                                                    str2 = nVar.f0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 25:
                                                                    str2 = nVar.g0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 26:
                                                                    str2 = nVar.h0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 27:
                                                                    str2 = nVar.i0;
                                                                    str3 = str2;
                                                                    break;
                                                                case ConstantsAPI.COMMAND_PRELOAD_MINI_PROGRAM /* 28 */:
                                                                    str2 = nVar.k0;
                                                                    str3 = str2;
                                                                    break;
                                                                case ConstantsAPI.COMMAND_LAUNCH_WX_MINIPROGRAM_WITH_TOKEN /* 29 */:
                                                                    str2 = nVar.j0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 30:
                                                                    str2 = nVar.l0;
                                                                    str3 = str2;
                                                                    break;
                                                                case ConstantsAPI.COMMAND_LAUNCH_WX_SEND_TDI_AUTH /* 31 */:
                                                                    str2 = nVar.m0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 33:
                                                                    str2 = nVar.n0;
                                                                    str3 = str2;
                                                                    break;
                                                                case 34:
                                                                    str2 = nVar.o0;
                                                                    str3 = str2;
                                                                    break;
                                                                case ConstantsAPI.COMMAND_FINDER_OPEN_LIVE /* 35 */:
                                                                    str2 = nVar.q0;
                                                                    str3 = str2;
                                                                    break;
                                                            }
                                                            if (!TextUtils.isEmpty(str3)) {
                                                                try {
                                                                    if (new JSONObject(str3).length() > 0) {
                                                                        mVar2 = new com.smartdigimkt.f4.m(i6, lVar2, str3, linkedHashMap);
                                                                        str4 = mVar.d;
                                                                        try {
                                                                            if (!TextUtils.isEmpty(str4)) {
                                                                                ((com.smartdigimkt.f4.b) mVar2).d.c.put("scenario", str4);
                                                                            }
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                        mVar2.a(0, (com.smartdigimkt.a4.b) null);
                                                                    }
                                                                } catch (Throwable unused3) {
                                                                }
                                                            }
                                                            if (this.a == 21) {
                                                                bVar3 = this.b;
                                                                if (bVar3 instanceof com.smartdigimkt.b3.b) {
                                                                    bVar4 = bVar3;
                                                                    if (bVar4.j0 == 1) {
                                                                        return;
                                                                    } else {
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        com.smartdigimkt.f4.l lVar3 = new com.smartdigimkt.f4.l(i6, strA, lVar, map, mVar3.a);
                                                        lVar2 = lVar;
                                                        map = map;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        lVar2 = lVar;
                                                        th.printStackTrace();
                                                        switch (i6) {
                                                            case 1:
                                                                str2 = nVar.M;
                                                                str3 = str2;
                                                                break;
                                                            case 2:
                                                                str2 = nVar.N;
                                                                str3 = str2;
                                                                break;
                                                            case 3:
                                                                str2 = nVar.O;
                                                                str3 = str2;
                                                                break;
                                                            case 4:
                                                                str2 = nVar.P;
                                                                str3 = str2;
                                                                break;
                                                            case 5:
                                                                str2 = nVar.Q;
                                                                str3 = str2;
                                                                break;
                                                            case 6:
                                                                str2 = nVar.V;
                                                                str3 = str2;
                                                                break;
                                                            case 7:
                                                                str2 = nVar.W;
                                                                str3 = str2;
                                                                break;
                                                            case 8:
                                                                str2 = nVar.K;
                                                                str3 = str2;
                                                                break;
                                                            case 9:
                                                                str2 = nVar.L;
                                                                str3 = str2;
                                                                break;
                                                            case 10:
                                                                str2 = nVar.J;
                                                                str3 = str2;
                                                                break;
                                                            case 11:
                                                                str2 = nVar.R;
                                                                str3 = str2;
                                                                break;
                                                            case 12:
                                                                str2 = nVar.T;
                                                                str3 = str2;
                                                                break;
                                                            case 13:
                                                                str2 = nVar.U;
                                                                str3 = str2;
                                                                break;
                                                            case 14:
                                                                str2 = nVar.S;
                                                                str3 = str2;
                                                                break;
                                                            case 15:
                                                                str2 = nVar.a0;
                                                                str3 = str2;
                                                                break;
                                                            case 16:
                                                                str2 = nVar.b0;
                                                                str3 = str2;
                                                                break;
                                                            case 17:
                                                                str2 = nVar.c0;
                                                                str3 = str2;
                                                                break;
                                                            case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                                                                str2 = nVar.X;
                                                                str3 = str2;
                                                                break;
                                                            case 19:
                                                                str2 = nVar.Y;
                                                                str3 = str2;
                                                                break;
                                                            case 20:
                                                                str2 = nVar.d0;
                                                                str3 = str2;
                                                                break;
                                                            case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                                                                str2 = nVar.Z;
                                                                str3 = str2;
                                                                break;
                                                            case ConstantsAPI.COMMAND_PAY_INSURANCE /* 22 */:
                                                            case 32:
                                                            default:
                                                                str3 = str;
                                                                break;
                                                            case ConstantsAPI.COMMAND_SUBSCRIBE_MINI_PROGRAM_MSG /* 23 */:
                                                                str2 = nVar.e0;
                                                                str3 = str2;
                                                                break;
                                                            case 24:
                                                                str2 = nVar.f0;
                                                                str3 = str2;
                                                                break;
                                                            case 25:
                                                                str2 = nVar.g0;
                                                                str3 = str2;
                                                                break;
                                                            case 26:
                                                                str2 = nVar.h0;
                                                                str3 = str2;
                                                                break;
                                                            case 27:
                                                                str2 = nVar.i0;
                                                                str3 = str2;
                                                                break;
                                                            case ConstantsAPI.COMMAND_PRELOAD_MINI_PROGRAM /* 28 */:
                                                                str2 = nVar.k0;
                                                                str3 = str2;
                                                                break;
                                                            case ConstantsAPI.COMMAND_LAUNCH_WX_MINIPROGRAM_WITH_TOKEN /* 29 */:
                                                                str2 = nVar.j0;
                                                                str3 = str2;
                                                                break;
                                                            case 30:
                                                                str2 = nVar.l0;
                                                                str3 = str2;
                                                                break;
                                                            case ConstantsAPI.COMMAND_LAUNCH_WX_SEND_TDI_AUTH /* 31 */:
                                                                str2 = nVar.m0;
                                                                str3 = str2;
                                                                break;
                                                            case 33:
                                                                str2 = nVar.n0;
                                                                str3 = str2;
                                                                break;
                                                            case 34:
                                                                str2 = nVar.o0;
                                                                str3 = str2;
                                                                break;
                                                            case ConstantsAPI.COMMAND_FINDER_OPEN_LIVE /* 35 */:
                                                                str2 = nVar.q0;
                                                                str3 = str2;
                                                                break;
                                                        }
                                                        if (!TextUtils.isEmpty(str3)) {
                                                            if (new JSONObject(str3).length() > 0) {
                                                                mVar2 = new com.smartdigimkt.f4.m(i6, lVar2, str3, linkedHashMap);
                                                                str4 = mVar.d;
                                                                if (!TextUtils.isEmpty(str4)) {
                                                                    ((com.smartdigimkt.f4.b) mVar2).d.c.put("scenario", str4);
                                                                }
                                                                mVar2.a(0, (com.smartdigimkt.a4.b) null);
                                                            }
                                                        }
                                                        if (this.a == 21) {
                                                            bVar3 = this.b;
                                                            if (bVar3 instanceof com.smartdigimkt.b3.b) {
                                                                bVar4 = bVar3;
                                                                if (bVar4.j0 == 1) {
                                                                    return;
                                                                } else {
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (TextUtils.isEmpty(strA)) {
                                                        c = 24;
                                                    } else {
                                                        c = 24;
                                                        if (i6 == 24) {
                                                            strA = com.smartdigimkt.c0.k.a(strA, "__DP_RESULT__", "0", linkedHashMap5);
                                                        }
                                                        if (i6 == 18) {
                                                            str6 = SdkVersion.MINI_VERSION;
                                                        } else if (i6 == 19) {
                                                            str6 = "2";
                                                        } else if (i6 == 20) {
                                                            str6 = "3";
                                                        } else if (i6 == 21) {
                                                            str6 = "4";
                                                        } else {
                                                            str6 = null;
                                                        }
                                                        if (str6 != null) {
                                                            strA = com.smartdigimkt.c0.k.a(strA, "__DLD_PHASE__", str6, linkedHashMap5);
                                                        }
                                                    }
                                                    if (z) {
                                                        arrayList6 = arrayList9;
                                                        arrayList6.add(strA);
                                                    } else {
                                                        arrayList6 = arrayList9;
                                                    }
                                                    linkedHashMap4 = linkedHashMap5;
                                                    arrayList8 = arrayList8;
                                                    mVar = mVar3;
                                                    HashMap map4 = map;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    mVar = mVar3;
                                                    lVar2 = lVar;
                                                    th.printStackTrace();
                                                    switch (i6) {
                                                        case 1:
                                                            str2 = nVar.M;
                                                            str3 = str2;
                                                            break;
                                                        case 2:
                                                            str2 = nVar.N;
                                                            str3 = str2;
                                                            break;
                                                        case 3:
                                                            str2 = nVar.O;
                                                            str3 = str2;
                                                            break;
                                                        case 4:
                                                            str2 = nVar.P;
                                                            str3 = str2;
                                                            break;
                                                        case 5:
                                                            str2 = nVar.Q;
                                                            str3 = str2;
                                                            break;
                                                        case 6:
                                                            str2 = nVar.V;
                                                            str3 = str2;
                                                            break;
                                                        case 7:
                                                            str2 = nVar.W;
                                                            str3 = str2;
                                                            break;
                                                        case 8:
                                                            str2 = nVar.K;
                                                            str3 = str2;
                                                            break;
                                                        case 9:
                                                            str2 = nVar.L;
                                                            str3 = str2;
                                                            break;
                                                        case 10:
                                                            str2 = nVar.J;
                                                            str3 = str2;
                                                            break;
                                                        case 11:
                                                            str2 = nVar.R;
                                                            str3 = str2;
                                                            break;
                                                        case 12:
                                                            str2 = nVar.T;
                                                            str3 = str2;
                                                            break;
                                                        case 13:
                                                            str2 = nVar.U;
                                                            str3 = str2;
                                                            break;
                                                        case 14:
                                                            str2 = nVar.S;
                                                            str3 = str2;
                                                            break;
                                                        case 15:
                                                            str2 = nVar.a0;
                                                            str3 = str2;
                                                            break;
                                                        case 16:
                                                            str2 = nVar.b0;
                                                            str3 = str2;
                                                            break;
                                                        case 17:
                                                            str2 = nVar.c0;
                                                            str3 = str2;
                                                            break;
                                                        case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                                                            str2 = nVar.X;
                                                            str3 = str2;
                                                            break;
                                                        case 19:
                                                            str2 = nVar.Y;
                                                            str3 = str2;
                                                            break;
                                                        case 20:
                                                            str2 = nVar.d0;
                                                            str3 = str2;
                                                            break;
                                                        case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                                                            str2 = nVar.Z;
                                                            str3 = str2;
                                                            break;
                                                        case ConstantsAPI.COMMAND_PAY_INSURANCE /* 22 */:
                                                        case 32:
                                                        default:
                                                            str3 = str;
                                                            break;
                                                        case ConstantsAPI.COMMAND_SUBSCRIBE_MINI_PROGRAM_MSG /* 23 */:
                                                            str2 = nVar.e0;
                                                            str3 = str2;
                                                            break;
                                                        case 24:
                                                            str2 = nVar.f0;
                                                            str3 = str2;
                                                            break;
                                                        case 25:
                                                            str2 = nVar.g0;
                                                            str3 = str2;
                                                            break;
                                                        case 26:
                                                            str2 = nVar.h0;
                                                            str3 = str2;
                                                            break;
                                                        case 27:
                                                            str2 = nVar.i0;
                                                            str3 = str2;
                                                            break;
                                                        case ConstantsAPI.COMMAND_PRELOAD_MINI_PROGRAM /* 28 */:
                                                            str2 = nVar.k0;
                                                            str3 = str2;
                                                            break;
                                                        case ConstantsAPI.COMMAND_LAUNCH_WX_MINIPROGRAM_WITH_TOKEN /* 29 */:
                                                            str2 = nVar.j0;
                                                            str3 = str2;
                                                            break;
                                                        case 30:
                                                            str2 = nVar.l0;
                                                            str3 = str2;
                                                            break;
                                                        case ConstantsAPI.COMMAND_LAUNCH_WX_SEND_TDI_AUTH /* 31 */:
                                                            str2 = nVar.m0;
                                                            str3 = str2;
                                                            break;
                                                        case 33:
                                                            str2 = nVar.n0;
                                                            str3 = str2;
                                                            break;
                                                        case 34:
                                                            str2 = nVar.o0;
                                                            str3 = str2;
                                                            break;
                                                        case ConstantsAPI.COMMAND_FINDER_OPEN_LIVE /* 35 */:
                                                            str2 = nVar.q0;
                                                            str3 = str2;
                                                            break;
                                                    }
                                                    if (!TextUtils.isEmpty(str3)) {
                                                        if (new JSONObject(str3).length() > 0) {
                                                            mVar2 = new com.smartdigimkt.f4.m(i6, lVar2, str3, linkedHashMap);
                                                            str4 = mVar.d;
                                                            if (!TextUtils.isEmpty(str4)) {
                                                                ((com.smartdigimkt.f4.b) mVar2).d.c.put("scenario", str4);
                                                            }
                                                            mVar2.a(0, (com.smartdigimkt.a4.b) null);
                                                        }
                                                    }
                                                    if (this.a == 21) {
                                                        bVar3 = this.b;
                                                        if (bVar3 instanceof com.smartdigimkt.b3.b) {
                                                            bVar4 = bVar3;
                                                            if (bVar4.j0 == 1) {
                                                                return;
                                                            } else {
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                                strA = com.smartdigimkt.c0.k.a(str5, mVar4, j, lVar, z3, linkedHashMap6);
                                                mVar3 = mVar4;
                                                z5 = z3;
                                                linkedHashMap5 = linkedHashMap6;
                                                j = j;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                mVar = mVar4;
                                            }
                                            if (z4) {
                                                arrayList.add(str5);
                                            }
                                            if (z) {
                                                arrayList8.add(str5);
                                            }
                                            lVar = lVar2;
                                            strArr2 = strArr;
                                            long j2 = jCurrentTimeMillis;
                                            arrayList7 = arrayList2;
                                            linkedHashMap = linkedHashMap3;
                                        }
                                        mVar = mVar4;
                                        strArr2 = strArr;
                                        linkedHashMap4 = linkedHashMap6;
                                        arrayList6 = arrayList9;
                                        long j3 = jCurrentTimeMillis;
                                        arrayList7 = arrayList2;
                                        linkedHashMap = linkedHashMap3;
                                        z5 = z3;
                                        j = j3;
                                        if (TextUtils.isEmpty(str5) && z4) {
                                            arrayList7.add(str5);
                                        }
                                        strArr = strArr2;
                                        mVar4 = mVar;
                                        arrayList9 = arrayList6;
                                        arrayList2 = arrayList7;
                                        i2 = i3 + 1;
                                        length = i4;
                                        arrayList8 = arrayList8;
                                        linkedHashMapA = linkedHashMap;
                                        jCurrentTimeMillis = j;
                                        z3 = z5;
                                        linkedHashMap6 = linkedHashMap4;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        mVar = mVar4;
                                        linkedHashMap = linkedHashMap3;
                                    }
                                }
                                arrayList3 = arrayList8;
                                linkedHashMap = linkedHashMapA;
                                mVar = mVar4;
                                arrayList4 = arrayList2;
                                linkedHashMap2 = linkedHashMap6;
                                arrayList5 = arrayList9;
                                if (z && arrayList3 != null && !arrayList3.isEmpty()) {
                                    try {
                                        com.smartdigimkt.n3.k.a(lVar2, mVar.a, i6, arrayList3, arrayList5, linkedHashMap2);
                                        i6 = i6;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        i6 = i6;
                                        th.printStackTrace();
                                    }
                                }
                                if (z4) {
                                    com.smartdigimkt.n3.k.a(lVar2, arrayList, arrayList4);
                                }
                            } else {
                                z = z7;
                            }
                            length = strArr.length;
                            z4 = z2;
                            i2 = 0;
                            while (i2 < length) {
                                linkedHashMap3 = linkedHashMapA;
                                str5 = strArr[i2];
                                if (TextUtils.isEmpty(str5)) {
                                    i3 = i2;
                                    bVar2 = mVar4.i;
                                    if (bVar2 != null) {
                                        i5 = bVar2.c;
                                    } else {
                                        i5 = 0;
                                    }
                                    i4 = length;
                                    if (i6 == 9) {
                                        zA = com.smartdigimkt.c0.k.a(str5);
                                        boolean zB2 = com.smartdigimkt.c0.k.b(str5);
                                        if (!zA) {
                                        }
                                    }
                                    if (z4) {
                                        arrayList.add(str5);
                                    }
                                    if (z) {
                                        arrayList8.add(str5);
                                    }
                                    lVar = lVar2;
                                    strArr2 = strArr;
                                    long j4 = jCurrentTimeMillis;
                                    arrayList7 = arrayList2;
                                    linkedHashMap = linkedHashMap3;
                                    strA = com.smartdigimkt.c0.k.a(str5, mVar4, j4, lVar, z3, linkedHashMap6);
                                    mVar3 = mVar4;
                                    z5 = z3;
                                    linkedHashMap5 = linkedHashMap6;
                                    j = j4;
                                    if (TextUtils.isEmpty(strA)) {
                                        c = 24;
                                    } else {
                                        c = 24;
                                        if (i6 == 24) {
                                            strA = com.smartdigimkt.c0.k.a(strA, "__DP_RESULT__", "0", linkedHashMap5);
                                        }
                                        if (i6 == 18) {
                                            str6 = SdkVersion.MINI_VERSION;
                                        } else if (i6 == 19) {
                                            str6 = "2";
                                        } else if (i6 == 20) {
                                            str6 = "3";
                                        } else if (i6 == 21) {
                                            str6 = "4";
                                        } else {
                                            str6 = null;
                                        }
                                        if (str6 != null) {
                                            strA = com.smartdigimkt.c0.k.a(strA, "__DLD_PHASE__", str6, linkedHashMap5);
                                        }
                                    }
                                    if (z) {
                                        arrayList6 = arrayList9;
                                        arrayList6.add(strA);
                                    } else {
                                        arrayList6 = arrayList9;
                                    }
                                    linkedHashMap4 = linkedHashMap5;
                                    arrayList8 = arrayList8;
                                    mVar = mVar3;
                                    HashMap map5 = map;
                                    com.smartdigimkt.f4.l lVar4 = new com.smartdigimkt.f4.l(i6, strA, lVar, map5, mVar3.a);
                                    lVar2 = lVar;
                                    map = map5;
                                    lVar4.r = z6;
                                    lVar4.a(0, (com.smartdigimkt.a4.b) null);
                                    strArr = strArr2;
                                    mVar4 = mVar;
                                    arrayList9 = arrayList6;
                                    arrayList2 = arrayList7;
                                    i2 = i3 + 1;
                                    length = i4;
                                    arrayList8 = arrayList8;
                                    linkedHashMapA = linkedHashMap;
                                    jCurrentTimeMillis = j;
                                    z3 = z5;
                                    linkedHashMap6 = linkedHashMap4;
                                } else {
                                    i3 = i2;
                                    i4 = length;
                                }
                                mVar = mVar4;
                                strArr2 = strArr;
                                linkedHashMap4 = linkedHashMap6;
                                arrayList6 = arrayList9;
                                long j5 = jCurrentTimeMillis;
                                arrayList7 = arrayList2;
                                linkedHashMap = linkedHashMap3;
                                z5 = z3;
                                j = j5;
                                if (TextUtils.isEmpty(str5)) {
                                }
                                strArr = strArr2;
                                mVar4 = mVar;
                                arrayList9 = arrayList6;
                                arrayList2 = arrayList7;
                                i2 = i3 + 1;
                                length = i4;
                                arrayList8 = arrayList8;
                                linkedHashMapA = linkedHashMap;
                                jCurrentTimeMillis = j;
                                z3 = z5;
                                linkedHashMap6 = linkedHashMap4;
                            }
                            arrayList3 = arrayList8;
                            linkedHashMap = linkedHashMapA;
                            mVar = mVar4;
                            arrayList4 = arrayList2;
                            linkedHashMap2 = linkedHashMap6;
                            arrayList5 = arrayList9;
                            if (z) {
                                com.smartdigimkt.n3.k.a(lVar2, mVar.a, i6, arrayList3, arrayList5, linkedHashMap2);
                                i6 = i6;
                            }
                            if (z4) {
                                com.smartdigimkt.n3.k.a(lVar2, arrayList, arrayList4);
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            linkedHashMap = linkedHashMapA;
                            mVar = mVar4;
                            th.printStackTrace();
                            switch (i6) {
                                case 1:
                                    str2 = nVar.M;
                                    str3 = str2;
                                    break;
                                case 2:
                                    str2 = nVar.N;
                                    str3 = str2;
                                    break;
                                case 3:
                                    str2 = nVar.O;
                                    str3 = str2;
                                    break;
                                case 4:
                                    str2 = nVar.P;
                                    str3 = str2;
                                    break;
                                case 5:
                                    str2 = nVar.Q;
                                    str3 = str2;
                                    break;
                                case 6:
                                    str2 = nVar.V;
                                    str3 = str2;
                                    break;
                                case 7:
                                    str2 = nVar.W;
                                    str3 = str2;
                                    break;
                                case 8:
                                    str2 = nVar.K;
                                    str3 = str2;
                                    break;
                                case 9:
                                    str2 = nVar.L;
                                    str3 = str2;
                                    break;
                                case 10:
                                    str2 = nVar.J;
                                    str3 = str2;
                                    break;
                                case 11:
                                    str2 = nVar.R;
                                    str3 = str2;
                                    break;
                                case 12:
                                    str2 = nVar.T;
                                    str3 = str2;
                                    break;
                                case 13:
                                    str2 = nVar.U;
                                    str3 = str2;
                                    break;
                                case 14:
                                    str2 = nVar.S;
                                    str3 = str2;
                                    break;
                                case 15:
                                    str2 = nVar.a0;
                                    str3 = str2;
                                    break;
                                case 16:
                                    str2 = nVar.b0;
                                    str3 = str2;
                                    break;
                                case 17:
                                    str2 = nVar.c0;
                                    str3 = str2;
                                    break;
                                case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                                    str2 = nVar.X;
                                    str3 = str2;
                                    break;
                                case 19:
                                    str2 = nVar.Y;
                                    str3 = str2;
                                    break;
                                case 20:
                                    str2 = nVar.d0;
                                    str3 = str2;
                                    break;
                                case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                                    str2 = nVar.Z;
                                    str3 = str2;
                                    break;
                                case ConstantsAPI.COMMAND_PAY_INSURANCE /* 22 */:
                                case 32:
                                default:
                                    str3 = str;
                                    break;
                                case ConstantsAPI.COMMAND_SUBSCRIBE_MINI_PROGRAM_MSG /* 23 */:
                                    str2 = nVar.e0;
                                    str3 = str2;
                                    break;
                                case 24:
                                    str2 = nVar.f0;
                                    str3 = str2;
                                    break;
                                case 25:
                                    str2 = nVar.g0;
                                    str3 = str2;
                                    break;
                                case 26:
                                    str2 = nVar.h0;
                                    str3 = str2;
                                    break;
                                case 27:
                                    str2 = nVar.i0;
                                    str3 = str2;
                                    break;
                                case ConstantsAPI.COMMAND_PRELOAD_MINI_PROGRAM /* 28 */:
                                    str2 = nVar.k0;
                                    str3 = str2;
                                    break;
                                case ConstantsAPI.COMMAND_LAUNCH_WX_MINIPROGRAM_WITH_TOKEN /* 29 */:
                                    str2 = nVar.j0;
                                    str3 = str2;
                                    break;
                                case 30:
                                    str2 = nVar.l0;
                                    str3 = str2;
                                    break;
                                case ConstantsAPI.COMMAND_LAUNCH_WX_SEND_TDI_AUTH /* 31 */:
                                    str2 = nVar.m0;
                                    str3 = str2;
                                    break;
                                case 33:
                                    str2 = nVar.n0;
                                    str3 = str2;
                                    break;
                                case 34:
                                    str2 = nVar.o0;
                                    str3 = str2;
                                    break;
                                case ConstantsAPI.COMMAND_FINDER_OPEN_LIVE /* 35 */:
                                    str2 = nVar.q0;
                                    str3 = str2;
                                    break;
                            }
                            if (!TextUtils.isEmpty(str3)) {
                                if (new JSONObject(str3).length() > 0) {
                                    mVar2 = new com.smartdigimkt.f4.m(i6, lVar2, str3, linkedHashMap);
                                    str4 = mVar.d;
                                    if (!TextUtils.isEmpty(str4)) {
                                        ((com.smartdigimkt.f4.b) mVar2).d.c.put("scenario", str4);
                                    }
                                    mVar2.a(0, (com.smartdigimkt.a4.b) null);
                                }
                            }
                            if (this.a == 21) {
                                bVar3 = this.b;
                                if (bVar3 instanceof com.smartdigimkt.b3.b) {
                                    bVar4 = bVar3;
                                    if (bVar4.j0 == 1) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        arrayList = new ArrayList();
                        arrayList2 = new ArrayList();
                        map = map2;
                        bVar = mVar4.i;
                        if (bVar != null) {
                            i = bVar.c;
                        } else {
                            i = 0;
                        }
                        str = "";
                        if (i6 != 9) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (i6 == 9) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        str = "";
                        linkedHashMap = linkedHashMapA;
                        mVar = mVar4;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    str = "";
                }
                switch (i6) {
                    case 1:
                        str2 = nVar.M;
                        str3 = str2;
                        break;
                    case 2:
                        str2 = nVar.N;
                        str3 = str2;
                        break;
                    case 3:
                        str2 = nVar.O;
                        str3 = str2;
                        break;
                    case 4:
                        str2 = nVar.P;
                        str3 = str2;
                        break;
                    case 5:
                        str2 = nVar.Q;
                        str3 = str2;
                        break;
                    case 6:
                        str2 = nVar.V;
                        str3 = str2;
                        break;
                    case 7:
                        str2 = nVar.W;
                        str3 = str2;
                        break;
                    case 8:
                        str2 = nVar.K;
                        str3 = str2;
                        break;
                    case 9:
                        str2 = nVar.L;
                        str3 = str2;
                        break;
                    case 10:
                        str2 = nVar.J;
                        str3 = str2;
                        break;
                    case 11:
                        str2 = nVar.R;
                        str3 = str2;
                        break;
                    case 12:
                        str2 = nVar.T;
                        str3 = str2;
                        break;
                    case 13:
                        str2 = nVar.U;
                        str3 = str2;
                        break;
                    case 14:
                        str2 = nVar.S;
                        str3 = str2;
                        break;
                    case 15:
                        str2 = nVar.a0;
                        str3 = str2;
                        break;
                    case 16:
                        str2 = nVar.b0;
                        str3 = str2;
                        break;
                    case 17:
                        str2 = nVar.c0;
                        str3 = str2;
                        break;
                    case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                        str2 = nVar.X;
                        str3 = str2;
                        break;
                    case 19:
                        str2 = nVar.Y;
                        str3 = str2;
                        break;
                    case 20:
                        str2 = nVar.d0;
                        str3 = str2;
                        break;
                    case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                        str2 = nVar.Z;
                        str3 = str2;
                        break;
                    case ConstantsAPI.COMMAND_PAY_INSURANCE /* 22 */:
                    case 32:
                    default:
                        str3 = str;
                        break;
                    case ConstantsAPI.COMMAND_SUBSCRIBE_MINI_PROGRAM_MSG /* 23 */:
                        str2 = nVar.e0;
                        str3 = str2;
                        break;
                    case 24:
                        str2 = nVar.f0;
                        str3 = str2;
                        break;
                    case 25:
                        str2 = nVar.g0;
                        str3 = str2;
                        break;
                    case 26:
                        str2 = nVar.h0;
                        str3 = str2;
                        break;
                    case 27:
                        str2 = nVar.i0;
                        str3 = str2;
                        break;
                    case ConstantsAPI.COMMAND_PRELOAD_MINI_PROGRAM /* 28 */:
                        str2 = nVar.k0;
                        str3 = str2;
                        break;
                    case ConstantsAPI.COMMAND_LAUNCH_WX_MINIPROGRAM_WITH_TOKEN /* 29 */:
                        str2 = nVar.j0;
                        str3 = str2;
                        break;
                    case 30:
                        str2 = nVar.l0;
                        str3 = str2;
                        break;
                    case ConstantsAPI.COMMAND_LAUNCH_WX_SEND_TDI_AUTH /* 31 */:
                        str2 = nVar.m0;
                        str3 = str2;
                        break;
                    case 33:
                        str2 = nVar.n0;
                        str3 = str2;
                        break;
                    case 34:
                        str2 = nVar.o0;
                        str3 = str2;
                        break;
                    case ConstantsAPI.COMMAND_FINDER_OPEN_LIVE /* 35 */:
                        str2 = nVar.q0;
                        str3 = str2;
                        break;
                }
                if (!TextUtils.isEmpty(str3)) {
                    if (new JSONObject(str3).length() > 0) {
                        mVar2 = new com.smartdigimkt.f4.m(i6, lVar2, str3, linkedHashMap);
                        str4 = mVar.d;
                        if (!TextUtils.isEmpty(str4)) {
                            ((com.smartdigimkt.f4.b) mVar2).d.c.put("scenario", str4);
                        }
                        mVar2.a(0, (com.smartdigimkt.a4.b) null);
                    }
                }
            }
        }
        if (this.a == 21) {
            bVar3 = this.b;
            if (bVar3 instanceof com.smartdigimkt.b3.b) {
                bVar4 = bVar3;
                if (bVar4.j0 == 1 || !com.smartdigimkt.r4.k.b(SDKContext.getInstance().d().getApplicationContext(), ((com.smartdigimkt.b3.c) bVar4).m)) {
                    return;
                }
                com.smartdigimkt.t2.j jVarA = com.smartdigimkt.t2.j.a();
                jVarA.getClass();
                if (((com.smartdigimkt.b3.l) bVar4).f0 == 1) {
                    int i7 = ((com.smartdigimkt.b3.c) bVar4).o;
                    if (i7 == 1 || i7 == 4) {
                        com.smartdigimkt.q3.f.a().c(new com.smartdigimkt.t2.i(jVarA, bVar4));
                    }
                }
            }
        }
    }
}
