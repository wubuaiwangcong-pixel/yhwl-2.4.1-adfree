package com.smartdigimkt.x;

import android.app.Activity;
import android.content.Context;
import com.smartdigimkt.sdk.core.SDKContext;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class l {
    public com.smartdigimkt.c1.g a;

    /* JADX WARN: Code duplicated, block: B:11:0x0019 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:2:0x0000, B:4:0x0004, B:6:0x000d, B:8:0x0013, B:31:0x0044, B:11:0x0019, B:12:0x001f, B:23:0x0033, B:25:0x0039, B:34:0x005e, B:13:0x0020, B:15:0x0025, B:16:0x002b, B:20:0x002f), top: B:37:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0025 A[Catch: all -> 0x002d, TryCatch #1 {all -> 0x002d, blocks: (B:13:0x0020, B:15:0x0025, B:16:0x002b, B:20:0x002f), top: B:38:0x0020, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x002f A[Catch: all -> 0x002d, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {all -> 0x002d, blocks: (B:13:0x0020, B:15:0x0025, B:16:0x002b, B:20:0x002f), top: B:38:0x0020, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0040  */
    /* JADX WARN: Code duplicated, block: B:38:0x0020 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(Context context, com.smartdigimkt.b3.c cVar, com.smartdigimkt.a3.a aVar, k kVar) {
        j jVarA;
        WeakReference weakReference;
        Activity activity;
        try {
            if (context instanceof Activity) {
                Activity activity2 = (Activity) context;
                if (activity2.isFinishing() || activity2.isDestroyed()) {
                    jVarA = j.a();
                    synchronized (jVarA.r) {
                        try {
                            weakReference = jVarA.q;
                            if (weakReference != null) {
                                activity = (Activity) weakReference.get();
                            } else {
                                activity = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (activity != null || activity.isFinishing() || activity.isDestroyed()) {
                        activity = null;
                    }
                } else {
                    activity = (Activity) context;
                }
            } else {
                jVarA = j.a();
                synchronized (jVarA.r) {
                    weakReference = jVarA.q;
                    if (weakReference != null) {
                        activity = (Activity) weakReference.get();
                    } else {
                        activity = null;
                    }
                    if (activity != null) {
                        activity = null;
                    } else {
                        activity = null;
                    }
                }
            }
            if (activity == null) {
                return;
            }
            com.smartdigimkt.c1.g gVar = new com.smartdigimkt.c1.g(com.smartdigimkt.r4.k.a(context, "myoffer_feedback_dialog", "style"), activity);
            this.a = gVar;
            gVar.c = kVar;
            gVar.a = cVar;
            gVar.b = aVar;
            gVar.show();
        } catch (Throwable th2) {
            com.smartdigimkt.n3.k.a("show feedback dialog error", th2.getMessage() + ", " + com.smartdigimkt.r4.k.a(th2.getStackTrace()), SDKContext.getInstance().f(), "");
        }
    }
}
