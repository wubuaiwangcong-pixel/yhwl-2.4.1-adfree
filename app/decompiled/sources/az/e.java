package az;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class e {
    public static volatile e a;

    public static e e() {
        if (a == null) {
            synchronized (e.class) {
                try {
                    if (a == null) {
                        a = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public File b(Context context, Uri uri) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpenInputStream;
        File file;
        Closeable closeable = null;
        if (context != null && uri != null) {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    a(inputStreamOpenInputStream);
                    a(null);
                    return null;
                }
                try {
                    try {
                        file = new File(context.getCacheDir(), "task_pic_" + System.currentTimeMillis() + "_" + System.nanoTime() + f(context, uri));
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                try {
                                    byte[] bArr = new byte[8192];
                                    while (true) {
                                        int i = inputStreamOpenInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, i);
                                        th = th;
                                        closeable = inputStreamOpenInputStream;
                                        a(closeable);
                                        a(fileOutputStream);
                                        throw th;
                                    }
                                    fileOutputStream.flush();
                                    if (file.length() > 0) {
                                        a(inputStreamOpenInputStream);
                                        a(fileOutputStream);
                                        return file;
                                    }
                                    file.delete();
                                    a(inputStreamOpenInputStream);
                                    a(fileOutputStream);
                                    return null;
                                } catch (Exception unused) {
                                    if (file != null) {
                                        file.delete();
                                    }
                                    a(inputStreamOpenInputStream);
                                    a(fileOutputStream);
                                    return null;
                                }
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Exception unused2) {
                            fileOutputStream = null;
                        }
                    } catch (Exception unused3) {
                        fileOutputStream = null;
                        file = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
                th = th;
                closeable = inputStreamOpenInputStream;
                a(closeable);
                a(fileOutputStream);
                throw th;
            } catch (Exception unused4) {
                fileOutputStream = null;
                inputStreamOpenInputStream = null;
                file = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }
        return null;
    }

    public void c(File file) {
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
        }
    }

    public void d(Activity activity) {
        if (activity != null) {
            r0.e.f(activity);
        }
    }

    public final String f(Context context, Uri uri) {
        String type;
        try {
            type = context.getContentResolver().getType(uri);
        } catch (Exception unused) {
            type = null;
        }
        if ("image/png".equals(type)) {
            return ".png";
        }
        if ("image/webp".equals(type)) {
            return ".webp";
        }
        if ("image/gif".equals(type)) {
            return ".gif";
        }
        return ("image/heic".equals(type) || "image/heif".equals(type)) ? ".heic" : ".jpg";
    }

    public void g(Activity activity, String str) {
        if (activity != null) {
            r0.e.m(activity, str);
        }
    }
}
