package ms.bz.bd.c.Pgl;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
final class x0 implements FilenameFilter {
    final /* synthetic */ String n;

    public x0(String str) {
        this.n = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.n);
    }
}
