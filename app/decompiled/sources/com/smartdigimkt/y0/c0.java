package com.smartdigimkt.y0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class c0 implements i {
    public final Resources a;
    public Uri b;
    public AssetFileDescriptor c;
    public FileInputStream d;
    public long e;
    public boolean f;

    public c0(Context context) {
        this.a = context.getResources();
    }

    @Override // com.smartdigimkt.y0.i
    public final long a(k kVar) throws b0 {
        try {
            Uri uri = kVar.a;
            this.b = uri;
            if (!TextUtils.equals("rawresource", uri.getScheme())) {
                throw new b0("URI must use scheme rawresource");
            }
            try {
                this.c = this.a.openRawResourceFd(Integer.parseInt(this.b.getLastPathSegment()));
                FileInputStream fileInputStream = new FileInputStream(this.c.getFileDescriptor());
                this.d = fileInputStream;
                fileInputStream.skip(this.c.getStartOffset());
                if (this.d.skip(kVar.c) < kVar.c) {
                    throw new EOFException();
                }
                long length = this.c.getLength();
                long j = -1;
                if (length != -1) {
                    j = length - kVar.c;
                }
                this.e = j;
                this.f = true;
                return j;
            } catch (NumberFormatException unused) {
                throw new b0("Resource identifier must be an integer.");
            }
        } catch (IOException e) {
            throw new b0(e);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0046 */
    @Override // com.smartdigimkt.y0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        this.b = null;
        try {
            try {
                FileInputStream fileInputStream = this.d;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.d = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.c;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                        this.c = null;
                        if (this.f) {
                            this.f = false;
                        }
                    } catch (IOException e) {
                        throw new b0(e);
                    }
                } catch (Throwable th) {
                    this.c = null;
                    if (this.f) {
                        this.f = false;
                    }
                    throw th;
                }
            } catch (IOException e2) {
                throw new b0(e2);
            }
        } catch (Throwable th2) {
            this.d = null;
            try {
                AssetFileDescriptor assetFileDescriptor2 = this.c;
                if (assetFileDescriptor2 != null) {
                    assetFileDescriptor2.close();
                }
                this.c = null;
                if (this.f) {
                    this.f = false;
                }
                throw th2;
            } catch (IOException e3) {
                throw new b0(e3);
            }
        }
    }

    @Override // com.smartdigimkt.y0.i
    public final int a(byte[] bArr, int i, int i2) throws b0 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.e;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new b0(e);
            }
        }
        int i3 = this.d.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.e == -1) {
                return -1;
            }
            throw new b0(new EOFException());
        }
        long j2 = this.e;
        if (j2 != -1) {
            this.e = j2 - ((long) i3);
        }
        return i3;
    }

    @Override // com.smartdigimkt.y0.i
    public final Uri a() {
        return this.b;
    }
}
