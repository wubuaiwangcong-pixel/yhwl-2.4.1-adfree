package ba;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ boolean a(AtomicReferenceArray atomicReferenceArray, int i, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i, obj, obj2)) {
            if (atomicReferenceArray.get(i) != obj) {
                return false;
            }
        }
        return true;
    }
}
