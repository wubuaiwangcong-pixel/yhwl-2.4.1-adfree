package com.umeng.crash.internal;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class g implements Comparator<File> {
    @Override // java.util.Comparator
    public final int compare(File file, File file2) {
        return Long.signum(file.lastModified() - file2.lastModified());
    }
}
