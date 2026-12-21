package com.smartdigimkt.t4;

import com.smartdigimkt.sdk.core.SDKContext;
import com.umeng.commonsdk.statistics.SdkVersion;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class w implements com.smartdigimkt.j1.u {
    public final /* synthetic */ x a;

    public w(x xVar) {
        this.a = xVar;
    }

    public final void a(int i) {
        com.smartdigimkt.b3.b bVar = ((com.smartdigimkt.e1.d) this.a.b).e;
        if (bVar == null || bVar.e() != 2) {
            return;
        }
        com.smartdigimkt.e1.g gVar = this.a.b;
        com.smartdigimkt.b3.b bVar2 = ((com.smartdigimkt.e1.d) gVar).e;
        if (bVar2 != null) {
            com.smartdigimkt.f3.a aVar = ((com.smartdigimkt.e1.d) gVar).l;
            String str = ((com.smartdigimkt.b3.l) bVar2).c0;
            String str2 = ((com.smartdigimkt.b3.c) bVar2).a;
            com.smartdigimkt.f3.c cVar = new com.smartdigimkt.f3.c((String) null, (String) null);
            cVar.a = "1004709";
            cVar.a(aVar);
            cVar.l = String.valueOf(aVar.P);
            cVar.m = aVar.Q;
            cVar.n = aVar.d;
            cVar.o = str;
            cVar.p = str2;
            cVar.q = String.valueOf(i);
            cVar.r = SdkVersion.MINI_VERSION;
            com.smartdigimkt.n3.k.a(cVar);
        }
    }

    public final void onAdClick(com.smartdigimkt.j1.w wVar) {
        this.a.a("click", "success", "", null);
        com.smartdigimkt.h1.k kVar = this.a.c;
        if (((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) kVar).b).p == 67) {
            if (kVar.a(true, false)) {
                com.smartdigimkt.u2.c.a(SDKContext.getInstance().d()).a(((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) this.a.c).b).a, 1, 0);
            }
            if (this.a.c.a(false, false)) {
                com.smartdigimkt.u2.b.a(SDKContext.getInstance().d()).a(((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) this.a.c).b).a, 1, 0);
            }
        }
        if (x.a(this.a)) {
            this.a.g.onAdClick();
        }
    }

    public final void onAdClosed() {
        this.a.a("close", "success", "", null);
        if (x.a(this.a)) {
            this.a.g.onAdClosed();
        }
    }

    public final void onAdShow(com.smartdigimkt.j1.w wVar) {
        this.a.a("impression", "success", "", null);
        x xVar = this.a;
        if (((com.smartdigimkt.b3.c) ((com.smartdigimkt.e1.d) xVar.b).e).p == 67) {
            if (xVar.c.a(true, true)) {
                com.smartdigimkt.u2.c.a(SDKContext.getInstance().d()).a(((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) this.a.c).b).a, 0, 1);
            }
            if (this.a.c.a(false, true)) {
                com.smartdigimkt.u2.b.a(SDKContext.getInstance().d()).a(((com.smartdigimkt.b3.c) ((com.smartdigimkt.h1.p) this.a.c).b).a, 0, 1);
            }
        }
        if (x.a(this.a)) {
            this.a.g.onAdShow();
        }
    }

    public final void onDeeplinkCallback(boolean z) {
        this.a.a("deeplink", z ? "success" : "fail", "", null);
        if (x.a(this.a)) {
            this.a.g.onDeeplinkCallback(z);
        }
    }

    public final void onShowFailed(com.smartdigimkt.h0.g gVar) {
        String str = gVar != null ? gVar.b : "";
        this.a.a("show_failed", "fail", gVar != null ? gVar.a() : "", new com.smartdigimkt.z3.a(gVar != null ? gVar.a : "", str));
        if (x.a(this.a)) {
            if (gVar != null) {
                this.a.g.onShowFailed(com.smartdigimkt.z3.b.a("20002", gVar.b));
            } else {
                this.a.g.onShowFailed(com.smartdigimkt.z3.b.a("20002", ""));
            }
        }
    }
}
