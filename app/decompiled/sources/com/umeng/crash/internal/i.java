package com.umeng.crash.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import com.youth.banner.config.BannerConfig;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class i {
    public static void a(Context context, String str) {
        File[] fileArrListFiles;
        byte[] bArr = h.a;
        ArrayList arrayList = new ArrayList(4);
        arrayList.add("_jni.log.gz");
        arrayList.add("_anr.log");
        arrayList.add("_anr.log.gz");
        arrayList.add("_java.log.gz");
        String str2 = b.n.c;
        if (str2 == null) {
            fileArrListFiles = new File[0];
        } else {
            File file = new File(str2);
            if (file.exists() && file.isDirectory()) {
                fileArrListFiles = file.listFiles(new f(arrayList));
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                } else {
                    Arrays.sort(fileArrListFiles, new g());
                }
            } else {
                fileArrListFiles = new File[0];
            }
        }
        if (fileArrListFiles.length == 0) {
            return;
        }
        int length = fileArrListFiles.length - 15;
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                fileArrListFiles[i].delete();
                String str3 = "file over limit. delete old file: " + fileArrListFiles[i].getName();
                if (d.a) {
                    Log.i("UCrash.Upload", str3);
                }
            }
        } else {
            length = 0;
        }
        while (length < fileArrListFiles.length) {
            if (fileArrListFiles[length].getName().endsWith("_anr.log")) {
                File file2 = fileArrListFiles[length];
                fileArrListFiles[length] = a(file2);
                file2.delete();
            }
            a(context, str, fileArrListFiles[length], false);
            length++;
        }
    }

    public static void a(Context context, String str, File file, boolean z) {
        try {
            if (!e.a(context, file)) {
                if (d.a) {
                    Log.i("UCrash.Upload", "not send. limit skipped!");
                    return;
                }
                return;
            }
            if (z && !UMFrUtils.isOnline(context)) {
                if (d.a) {
                    Log.i("UCrash.Upload", "not send. no network!");
                    return;
                }
                return;
            }
            String str2 = "send file: " + file.getName();
            if (d.a) {
                Log.d("UCrash.Upload", str2);
            }
            if (a(str, file, z)) {
                e.b(context, file);
                file.delete();
            }
        } catch (Throwable th) {
            if (d.a) {
                Log.e("UCrash.Upload", "upload failed", th);
            }
        }
    }

    public static boolean a(String str, File file, boolean z) throws Exception {
        int i;
        int i2;
        DataOutputStream dataOutputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = "upload to " + str + UMCustomLogInfoBuilder.LINE_SEP + file.getName() + ", file size: " + file.length();
        if (d.a) {
            Log.i("UCrash.Upload", str2);
        }
        if (file.length() < 256) {
            if (d.a) {
                Log.e("UCrash.Upload", "file length < 256B, ignored");
            }
            file.delete();
            return false;
        }
        if (file.length() > 819200) {
            if (d.a) {
                Log.e("UCrash.Upload", "file length > 800K, ignored");
            }
            file.delete();
            return false;
        }
        String str3 = b.n.b;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        try {
            httpURLConnection.setDoInput(false);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            if (z) {
                i = 1000;
                i2 = BannerConfig.LOOP_TIME;
            } else {
                i = 10000;
                i2 = 30000;
            }
            int i3 = i2;
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i3);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "close");
            httpURLConnection.setRequestProperty("ak", str3);
            httpURLConnection.setRequestProperty("ts", String.valueOf(jCurrentTimeMillis));
            httpURLConnection.setRequestProperty("sign", UMUtils.MD5(str3 + "7EC2papS9acZxgIb" + jCurrentTimeMillis));
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=----WebKitFormBoundaryP0Rfzlf32iRoMhmb");
            FileInputStream fileInputStream = null;
            try {
                dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    dataOutputStream.writeBytes("------WebKitFormBoundaryP0Rfzlf32iRoMhmb\r\n");
                    dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\";filename=\"" + file.getName() + "\"\r\n");
                    dataOutputStream.writeBytes("\r\n");
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i4 = fileInputStream2.read(bArr);
                            if (i4 <= 0) {
                                break;
                            }
                            dataOutputStream.write(bArr, 0, i4);
                        }
                        dataOutputStream.writeBytes("\r\n");
                        dataOutputStream.writeBytes("------WebKitFormBoundaryP0Rfzlf32iRoMhmb--\r\n");
                        dataOutputStream.flush();
                        h.a(dataOutputStream);
                        h.a(fileInputStream2);
                        int responseCode = httpURLConnection.getResponseCode();
                        String str4 = "resp code: " + responseCode;
                        if (d.a) {
                            Log.i("UCrash.Upload", str4);
                        }
                        boolean z2 = responseCode == 200;
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable th) {
                            if (d.a) {
                                Log.e("UCrash.Upload", "disconnect failed", th);
                            }
                        }
                        String str5 = "upload cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms";
                        if (d.a) {
                            Log.d("UCrash.Upload", str5);
                        }
                        return z2;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        h.a(dataOutputStream);
                        h.a(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                dataOutputStream = null;
            }
        } catch (Throwable th5) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th6) {
                if (d.a) {
                    Log.e("UCrash.Upload", "disconnect failed", th6);
                }
            }
            String str6 = "upload cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms";
            if (d.a) {
                Log.d("UCrash.Upload", str6);
                throw th5;
            }
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0188 A[Catch: all -> 0x018c, TRY_LEAVE, TryCatch #7 {all -> 0x018c, blocks: (B:66:0x016f, B:68:0x0188), top: B:89:0x016f }] */
    public static File a(File file) {
        long j;
        long length;
        FileOutputStream fileOutputStream;
        BufferedWriter bufferedWriter;
        BufferedReader bufferedReader;
        FileInputStream fileInputStream;
        GZIPOutputStream gZIPOutputStream;
        String str;
        String path = file.getPath();
        byte[] bArr = h.a;
        if (!TextUtils.isEmpty(path)) {
            try {
                File file2 = new File(path);
                if (file2.exists()) {
                    long length2 = file2.length();
                    long length3 = 0;
                    if (length2 > 4194304) {
                        File file3 = new File(file2.getParent(), "tmp_" + file2.getName());
                        try {
                            bufferedWriter = new BufferedWriter(new FileWriter(file3, false));
                            try {
                                bufferedReader = new BufferedReader(new FileReader(file2));
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            j = length2;
                                            break;
                                        }
                                        j = length2;
                                        length3 += (long) (line.length() + 1);
                                        if (length3 >= 4194304) {
                                            break;
                                        }
                                        bufferedWriter.write(line);
                                        bufferedWriter.write(10);
                                        length2 = j;
                                    } catch (Throwable th) {
                                        th = th;
                                        h.a(bufferedWriter);
                                        h.a(bufferedReader);
                                        throw th;
                                    }
                                }
                                bufferedWriter.flush();
                                h.a(bufferedWriter);
                                h.a(bufferedReader);
                                length = file3.length();
                                length3 = j - length;
                                file2.delete();
                                file3.renameTo(file2);
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = null;
                                h.a(bufferedWriter);
                                h.a(bufferedReader);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedWriter = null;
                        }
                    } else {
                        j = length2;
                        length = j;
                    }
                    String str2 = String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\nlog end: %s", Long.valueOf(j), Long.valueOf(length), 4194304L, Long.valueOf(length3), new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis())));
                    try {
                        fileOutputStream = new FileOutputStream(file2, true);
                        try {
                            fileOutputStream.write(h.a);
                            h.a(fileOutputStream, str2);
                            h.a(fileOutputStream);
                        } catch (Throwable th4) {
                            th = th4;
                            h.a(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream = null;
                    }
                }
            } catch (Throwable th6) {
                if (d.a) {
                    Log.e("UCrash.Tombstone", "writeEnd failed", th6);
                }
            }
        }
        File file4 = new File(file.getParent(), file.getName() + ".gz");
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file4, false));
                try {
                    byte[] bArr2 = new byte[8192];
                    while (true) {
                        int i = fileInputStream2.read(bArr2);
                        if (i <= 0) {
                            break;
                        }
                        gZIPOutputStream2.write(bArr2, 0, i);
                    }
                    gZIPOutputStream2.finish();
                    String str3 = "zip success, file: " + file4.getName();
                    if (d.a) {
                        Log.i("UCrash.Upload", str3);
                    }
                    h.a(gZIPOutputStream2);
                    h.a(fileInputStream2);
                } catch (Throwable th7) {
                    th = th7;
                    gZIPOutputStream = gZIPOutputStream2;
                    fileInputStream = fileInputStream2;
                    try {
                        str = "zip failed, file: " + file4.getName();
                        if (d.a) {
                            Log.e("UCrash.Upload", str, th);
                        }
                    } finally {
                        h.a(gZIPOutputStream);
                        h.a(fileInputStream);
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                fileInputStream = fileInputStream2;
                gZIPOutputStream = null;
                str = "zip failed, file: " + file4.getName();
                if (d.a) {
                    Log.e("UCrash.Upload", str, th);
                }
                return file4;
            }
        } catch (Throwable th9) {
            th = th9;
            fileInputStream = null;
        }
        return file4;
    }
}
