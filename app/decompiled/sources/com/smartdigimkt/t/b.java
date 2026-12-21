package com.smartdigimkt.t;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.sdk.core.SDKContext;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b implements com.smartdigimkt.q.a {
    public final /* synthetic */ Context a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean[] c;

    public b(Context context, Object obj, boolean[] zArr) {
        this.a = context;
        this.b = obj;
        this.c = zArr;
    }

    public final void a(String str) {
        this.c[0] = true;
        try {
            synchronized (this.b) {
                this.b.notifyAll();
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && !Pattern.matches("^[0-]+$", str)) {
            f.a(this.a, str, true);
        }
        try {
            SDKContext sDKContext = SDKContext.getInstance();
            if (!TextUtils.isEmpty(sDKContext.z) && TextUtils.equals(str, sDKContext.z)) {
                sDKContext.B = true;
            }
            synchronized (this.b) {
                this.b.notifyAll();
            }
        } catch (Throwable unused) {
        }
        this.c[0] = true;
    }
}
