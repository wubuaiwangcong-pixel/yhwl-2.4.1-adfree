package com.smartdigimkt.y0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class f implements i {
    public final ContentResolver a;
    public Uri b;
    public AssetFileDescriptor c;
    public FileInputStream d;
    public long e;
    public boolean f;

    public f(Context context) {
        this.a = context.getContentResolver();
    }

    @Override // com.smartdigimkt.y0.i
    public final long a(k kVar) throws e {
        try {
            Uri uri = kVar.a;
            this.b = uri;
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.a.openAssetFileDescriptor(uri, "r");
            this.c = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + this.b);
            }
            this.d = new FileInputStream(this.c.getFileDescriptor());
            long startOffset = this.c.getStartOffset();
            long jSkip = this.d.skip(kVar.c + startOffset) - startOffset;
            if (jSkip != kVar.c) {
                throw new EOFException();
            }
            long length = this.c.getLength();
            long jPosition = -1;
            if (length == -1) {
                FileChannel channel = this.d.getChannel();
                long size = channel.size();
                if (size != 0) {
                    jPosition = size - channel.position();
                }
                this.e = jPosition;
            } else {
                this.e = length - jSkip;
            }
            this.f = true;
            return this.e;
        } catch (IOException e) {
            throw new e(e);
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
                        throw new e(e);
                    }
                } catch (Throwable th) {
                    this.c = null;
                    if (this.f) {
                        this.f = false;
                    }
                    throw th;
                }
            } catch (IOException e2) {
                throw new e(e2);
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
                throw new e(e3);
            }
        }
    }

    @Override // com.smartdigimkt.y0.i
    public final int a(byte[] bArr, int i, int i2) throws e {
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
                throw new e(e);
            }
        }
        int i3 = this.d.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.e == -1) {
                return -1;
            }
            throw new e(new EOFException());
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
