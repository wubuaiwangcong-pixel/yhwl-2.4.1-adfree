package com.umeng.crash.internal;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Debug;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.system.Os;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.umeng.analytics.pro.cl;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.crash.UCrashCallback;
import com.umeng.umcrash.UMCrash;
import com.umeng.umcrash.custom_exception.UMCustomLogInfoBuilder;
import com.varbto.utils.api.UtilConst;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class j {
    public static final String[] a = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};

    public class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return TextUtils.isDigitsOnly(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x026b A[Catch: all -> 0x0262, TRY_ENTER, TryCatch #2 {all -> 0x0262, blocks: (B:85:0x025e, B:92:0x026b, B:95:0x0275, B:97:0x027d, B:99:0x0287), top: B:131:0x025e }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0273  */
    /* JADX WARN: Code duplicated, block: B:95:0x0275 A[Catch: all -> 0x0262, TryCatch #2 {all -> 0x0262, blocks: (B:85:0x025e, B:92:0x026b, B:95:0x0275, B:97:0x027d, B:99:0x0287), top: B:131:0x025e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v25, types: [int] */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    public static String a(String str, long j, String str2) {
        char c;
        int i;
        BufferedReader bufferedReader;
        String str3;
        String str4;
        String strA;
        ?? r11;
        FileInputStream fileInputStream;
        String str5;
        ?? string;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        String str6 = "";
        b bVar = b.n;
        c cVar = c.f;
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss", locale);
        StringBuilder sb = new StringBuilder("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n");
        sb.append(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), simpleDateFormat.format(Long.valueOf(j))));
        String strJoin = TextUtils.join(",", Build.SUPPORTED_ABIS);
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"), 512);
            c = 1;
            int i2 = 0;
            str3 = null;
            str4 = null;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        i = 0;
                        break;
                    }
                    String strTrim = line.substring(line.indexOf(":") + 1).trim();
                    i = 0;
                    try {
                        if (line.startsWith("Hardware")) {
                            i2++;
                            str3 = strTrim;
                        } else if (line.startsWith("Processor")) {
                            i2++;
                            str4 = strTrim;
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                }
            } while (i2 < 2);
        } catch (Throwable unused3) {
            c = 1;
            i = 0;
            bufferedReader = null;
            str3 = null;
            str4 = null;
        }
        h.a(bufferedReader);
        if (TextUtils.isEmpty(str3)) {
            try {
                str3 = Build.HARDWARE;
            } catch (Throwable unused4) {
            }
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "-";
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "-";
        }
        sb.append(String.format(locale, "Cpu Information: 'abi: %s/%s'\n", strJoin, "processor: " + str4 + "/hardware: " + str3));
        String[] strArr = new String[2];
        strArr[i] = UtilConst.CRASH_CAT_UNKNOWN;
        strArr[c] = "0";
        try {
            if (ControllerCenter.getGlobalEnvStruct().getCustomController() == null || ControllerCenter.getGlobalEnvStruct().getCustomController().isCanUseSystemVersion()) {
                strArr[i] = Build.VERSION.RELEASE;
                strArr[c] = Build.VERSION.SDK_INT + "";
            }
        } catch (Throwable unused5) {
        }
        Locale locale2 = Locale.US;
        if (ControllerCenter.getGlobalEnvStruct().getCustomController() == null || ControllerCenter.getGlobalEnvStruct().getCustomController().isCanUseDeviceModel()) {
            if (TextUtils.isEmpty(a("ro.miui.ui.version.name", ""))) {
                strA = null;
            } else {
                try {
                    strA = a("ro.product.marketname", "");
                    try {
                        if (TextUtils.isEmpty(strA)) {
                            strA = a("ro.product.model", "");
                        }
                    } catch (Throwable unused6) {
                    }
                } catch (Throwable unused7) {
                    strA = "";
                }
            }
            if (TextUtils.isEmpty(strA)) {
                strA = Build.MODEL;
            }
            if (strA != null) {
                str6 = strA;
            }
        } else {
            str6 = UtilConst.CRASH_CAT_UNKNOWN;
        }
        sb.append(String.format(locale2, "Mobile Information: 'model: %s/version: %s/sdk: %s'\n", str6, strArr[i], strArr[c]));
        if (ControllerCenter.getGlobalEnvStruct().getCustomController() == null || (ControllerCenter.getGlobalEnvStruct().getCustomController().isCanUseDeviceModel() && ControllerCenter.getGlobalEnvStruct().getCustomController().isCanUseSystemVersion())) {
            sb.append(String.format(Locale.US, "Build fingerprint: '%s'\n", Build.FINGERPRINT));
        } else {
            sb.append(String.format(Locale.US, "Build fingerprint: '%s'\n", UtilConst.CRASH_CAT_UNKNOWN));
        }
        Locale locale3 = Locale.US;
        sb.append(String.format(locale3, "Runtime Information: 'start: %s/maxheap: %d/primaryabi: %s/ground: %s'\n", simpleDateFormat.format(Long.valueOf(bVar.j)), Long.valueOf(Runtime.getRuntime().maxMemory()), bVar.h, cVar.b ? "fg" : "bg"));
        sb.append(String.format(locale3, "Application Information: 'version: %s/versioncode: %s'\n", bVar.f, bVar.g));
        sb.append(String.format(locale3, "CrashSDK Information: 'version: %s'\n", "1.1.1"));
        sb.append(String.format(locale3, "Report Name: %s\n", str2));
        try {
            File file = new File(UMGlobalContext.getAppContext().getFilesDir().getParent(), "crashsdk/tags");
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "unique");
            boolean zExists = file2.exists();
            ?? r4 = zExists;
            if (zExists) {
                try {
                    fileInputStream = new FileInputStream(file2);
                    try {
                        byte[] bArr = new byte[48];
                        int i3 = fileInputStream.read(bArr);
                        if (i3 <= 0) {
                            h.a(fileInputStream);
                            r11 = 0;
                        } else {
                            str5 = new String(bArr, i, i3);
                            try {
                                h.a(fileInputStream);
                                string = fileInputStream;
                            } catch (Throwable unused8) {
                            }
                        }
                    } catch (Throwable unused9) {
                        h.a(fileInputStream);
                        r4 = fileInputStream;
                        str5 = null;
                        string = r4;
                    }
                } catch (Throwable unused10) {
                    fileInputStream = null;
                }
                if (str5 != null) {
                    string = str5.length();
                    if (string != 36) {
                        str5 = null;
                    } else {
                        string = "[^0-9a-zA-Z-]";
                        str5 = str5.replaceAll("[^0-9a-zA-Z-]", "-");
                    }
                }
                if (str5 == null && (string = str5.trim().isEmpty()) == 0) {
                    r11 = str5;
                } else {
                    try {
                        string = UUID.randomUUID().toString();
                        try {
                            fileOutputStream2 = new FileOutputStream(file2);
                            try {
                                fileOutputStream2.write(string.getBytes());
                                fileOutputStream2.flush();
                                h.a(fileOutputStream2);
                            } catch (Throwable unused11) {
                                fileOutputStream = fileOutputStream2;
                                h.a(fileOutputStream);
                            }
                        } catch (Throwable unused12) {
                            fileOutputStream = null;
                        }
                    } catch (Throwable unused13) {
                    }
                    r11 = string;
                }
            } else {
                str5 = null;
                string = r4;
                if (str5 != null) {
                    string = str5.length();
                    if (string != 36) {
                        str5 = null;
                    } else {
                        string = "[^0-9a-zA-Z-]";
                        str5 = str5.replaceAll("[^0-9a-zA-Z-]", "-");
                    }
                }
                if (str5 == null) {
                }
                string = UUID.randomUUID().toString();
                fileOutputStream2 = new FileOutputStream(file2);
                fileOutputStream2.write(string.getBytes());
                fileOutputStream2.flush();
                h.a(fileOutputStream2);
                r11 = string;
            }
        } catch (Throwable unused14) {
        }
        sb.append(String.format(locale3, "UUID: %s\n", r11));
        Locale locale4 = Locale.US;
        sb.append(String.format(locale4, "Log Type: %s\n", str));
        if (UCrashCallback.TYPE_ANR.equals(str) || UCrashCallback.TYPE_NATIVE.equals(str)) {
            sb.append(String.format(locale4, "Build time: %s\n", Long.valueOf(Build.TIME)));
            sb.append(String.format(locale4, "Build version incremental: %s\n", Build.VERSION.INCREMENTAL));
        }
        sb.append(String.format(locale4, "Activity: %s\n", TextUtils.isEmpty(cVar.c) ? "null" : cVar.c));
        return sb.toString();
    }

    public static String b() {
        int i;
        try {
            Intent intentRegisterReceiver = UMGlobalContext.getAppContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "null\n";
            }
            int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", -1);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", -1);
            int intExtra4 = intentRegisterReceiver.getIntExtra(cl.i, -1);
            int i2 = 0;
            if (intExtra4 == 1) {
                i = -1;
            } else if (intExtra4 == 2) {
                i = 1;
            } else {
                i = intExtra4 == 5 ? 2 : 0;
            }
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", -1);
            if (intExtra5 == 1) {
                i2 = 1;
            } else if (intExtra5 == 2) {
                i2 = 2;
            }
            return "battery info:\nlevel: " + intExtra + "\nscale: " + intentRegisterReceiver.getIntExtra("scale", -1) + "\nhealth: " + intentRegisterReceiver.getIntExtra("health", -1) + "\npluged: " + i2 + "\nstatus: " + i + "\nvoltage: " + intExtra2 + "\ntemperature: " + intExtra3 + "\ntechnology: " + intentRegisterReceiver.getStringExtra("technology") + UMCustomLogInfoBuilder.LINE_SEP;
        } catch (Throwable th) {
            if (d.a) {
                Log.e("UCrash.Utils", "getBatteryInfo", th);
            }
            return "null\n";
        }
    }

    public static String c() {
        Locale locale = Locale.US;
        boolean z = false;
        try {
            String[] strArr = a;
            for (int i = 0; i < 11; i++) {
                if (new File(strArr[i]).exists()) {
                    z = true;
                    break;
                }
            }
        } catch (Exception unused) {
        }
        return String.format(locale, "device status:\nhas root: %s\nbuild tags: %s\n", Boolean.valueOf(z), Build.TAGS);
    }

    public static String d() {
        LinkedHashMap linkedHashMap;
        StringBuilder sb = new StringBuilder();
        b bVar = b.n;
        synchronized (bVar.m) {
            linkedHashMap = new LinkedHashMap(bVar.m);
        }
        String appkey = (String) linkedHashMap.remove(UMCrash.KEY_HEADER_APPKEY);
        if (TextUtils.isEmpty(appkey)) {
            appkey = UMUtils.getAppkey(UMGlobalContext.getAppContext());
        }
        sb.append("um_app_key: ");
        sb.append(appkey);
        sb.append(UMCustomLogInfoBuilder.LINE_SEP);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str);
                sb.append(": ");
                sb.append(str2);
                sb.append(UMCustomLogInfoBuilder.LINE_SEP);
            }
        }
        return sb.toString();
    }

    public static String e() {
        String canonicalPath;
        StringBuilder sb = new StringBuilder();
        try {
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles(new a());
            if (fileArrListFiles != null) {
                sb.append("opened file count: ");
                sb.append(fileArrListFiles.length);
                sb.append(", write limit: ");
                sb.append(0);
                sb.append(UMCustomLogInfoBuilder.LINE_SEP);
                sb.append("opened files:\n");
                for (File file : fileArrListFiles) {
                    try {
                        canonicalPath = Os.readlink(file.getAbsolutePath());
                    } catch (Throwable unused) {
                        canonicalPath = null;
                    }
                    try {
                        if (TextUtils.isEmpty(canonicalPath)) {
                            canonicalPath = file.getCanonicalPath();
                        }
                    } catch (Exception unused2) {
                    }
                    sb.append(file.getName());
                    sb.append(" -> ");
                    sb.append(TextUtils.isEmpty(canonicalPath) ? "" : canonicalPath.trim());
                    sb.append('\n');
                }
            }
        } catch (Throwable unused3) {
        }
        sb.append('\n');
        return sb.toString();
    }

    public static String f() {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder("limits:\n");
        try {
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, "/proc/%d/limits", Integer.valueOf(Process.myPid()))), 1024);
            int i = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line.trim());
                    sb.append(UMCustomLogInfoBuilder.LINE_SEP);
                    i++;
                } catch (Throwable unused) {
                }
            } while (i < 100);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        h.a(bufferedReader);
        sb.append(UMCustomLogInfoBuilder.LINE_SEP);
        return sb.toString();
    }

    public static String g() throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sb = new StringBuilder();
        sb.append("logcat:\n");
        b.n.getClass();
        a(iMyPid, sb, "main", 300, 'D');
        a(iMyPid, sb, "system", 100, 'W');
        a(iMyPid, sb, com.umeng.analytics.pro.g.f223ax, 100, 'I');
        return sb.toString();
    }

    public static String h() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return mainLooper.getThread().getName();
        }
        return null;
    }

    public static String i() {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder("meminfo:\n");
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 1024);
            int i = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line.trim());
                    sb.append(UMCustomLogInfoBuilder.LINE_SEP);
                    i++;
                } catch (Throwable unused) {
                }
            } while (i < 500);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        h.a(bufferedReader);
        sb.append(UMCustomLogInfoBuilder.LINE_SEP);
        return sb.toString();
    }

    public static String j() {
        try {
            StringBuilder sb = new StringBuilder("memory info:\nJavaMax:    ");
            sb.append(Runtime.getRuntime().maxMemory() / 1024);
            sb.append(" kB\nJavaTotal:  ");
            sb.append(Runtime.getRuntime().totalMemory() / 1024);
            sb.append(" kB\nJavaFree:   ");
            sb.append(Runtime.getRuntime().freeMemory() / 1024);
            sb.append(" kB\nNativeHeap: ");
            sb.append(Debug.getNativeHeapSize() / 1024);
            sb.append(" kB\nNativeAllocated: ");
            sb.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb.append(" kB\nNativeFree: ");
            sb.append(Debug.getNativeHeapFreeSize() / 1024);
            sb.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb.append("availMem:   ");
                    sb.append(memoryInfo.availMem / 1024);
                    sb.append(" kB\n");
                    sb.append("threshold:  ");
                    sb.append(memoryInfo.threshold / 1024);
                    sb.append(" kB\n");
                    sb.append("lowMemory:  ");
                    sb.append(memoryInfo.lowMemory);
                }
            } catch (Throwable unused) {
            }
            sb.append(UMCustomLogInfoBuilder.LINE_SEP);
            return sb.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String k() {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder("status:\n");
        try {
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()))), 1024);
            int i = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line.trim());
                    sb.append(UMCustomLogInfoBuilder.LINE_SEP);
                    i++;
                } catch (Throwable unused) {
                }
            } while (i < 200);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        h.a(bufferedReader);
        sb.append(UMCustomLogInfoBuilder.LINE_SEP);
        return sb.toString();
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (!TextUtils.equals(str, key.getName()) && value != null && value.length != 0) {
                sb.append("--- --- --- ---\ntid: ");
                sb.append(key.getId());
                sb.append(", name: ");
                sb.append(key.getName());
                sb.append("\njava stacktrace:\n");
                for (StackTraceElement stackTraceElement : value) {
                    sb.append("\tat ");
                    sb.append(stackTraceElement.toString());
                    sb.append(UMCustomLogInfoBuilder.LINE_SEP);
                }
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder("java stacktrace:\n");
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            if (TextUtils.equals(str, entry.getKey().getName())) {
                StackTraceElement[] value = entry.getValue();
                for (StackTraceElement stackTraceElement : value) {
                    sb.append("\tat ");
                    sb.append(stackTraceElement.toString());
                    sb.append(UMCustomLogInfoBuilder.LINE_SEP);
                }
                break;
            }
        }
        return sb.toString();
    }

    public static ActivityManager.ProcessErrorStateInfo a() {
        ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        for (int i = 0; i < 50; i++) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                if (i % 2 == 0) {
                    String str = "state not null. times:" + (i / 2);
                    if (d.a) {
                        Log.d("UCrash.Utils", str);
                    }
                }
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.condition == 2) {
                        String str2 = "anr info.pid:" + processErrorStateInfo.pid + ", info.condition:" + processErrorStateInfo.condition;
                        if (d.a) {
                            Log.i("UCrash.Utils", str2);
                        }
                        return processErrorStateInfo;
                    }
                }
            } else if (i % 2 == 0) {
                String str3 = "state empty. total:25, times:" + (i / 2);
                if (d.a) {
                    Log.d("UCrash.Utils", str3);
                }
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    public static void a(int i, StringBuilder sb, String str, int i2, char c) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e;
        String string = Integer.toString(i);
        StringBuilder sb2 = new StringBuilder(" ");
        sb2.append(string);
        sb2.append(" ");
        ArrayList arrayList = new ArrayList();
        arrayList.add("/system/bin/logcat");
        arrayList.add("-b");
        arrayList.add(str);
        arrayList.add("-d");
        arrayList.add("-v");
        arrayList.add("threadtime");
        arrayList.add("-t");
        arrayList.add(Integer.toString(i2));
        arrayList.add("--pid");
        arrayList.add(string);
        arrayList.add("*:" + c);
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(new String[0]).command(arrayList).start().getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                            sb.append(UMCustomLogInfoBuilder.LINE_SEP);
                        } else {
                            h.a(bufferedReader);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        if (d.a) {
                            Log.e("UCrash.Utils", "get logcat failed", e);
                        }
                        h.a(bufferedReader);
                        return;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                h.a(i2);
                throw th;
            }
        } catch (Exception e3) {
            bufferedReader = null;
            e = e3;
        } catch (Throwable th3) {
            i2 = 0;
            th = th3;
            h.a(i2);
            throw th;
        }
    }

    public static String a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static String a(String str) {
        try {
            StatFs statFs = new StatFs(str);
            long blockSizeLong = statFs.getBlockSizeLong();
            long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
            long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
            long freeBlocksLong = (ControllerCenter.getGlobalEnvStruct().getCustomController() == null || ControllerCenter.getGlobalEnvStruct().getCustomController().isCanUseRemainingStorageSpace()) ? statFs.getFreeBlocksLong() * blockSizeLong : -1L;
            StringBuilder sb = new StringBuilder("disk info:\n");
            sb.append(str);
            sb.append(":\n  total:      ");
            sb.append(blockCountLong / 1024);
            sb.append(" kB\n  available:  ");
            sb.append(availableBlocksLong / 1024);
            sb.append(" kB\n  free:       ");
            sb.append(freeBlocksLong == -1 ? "null" : Long.valueOf(freeBlocksLong / 1024));
            sb.append(" kB\n  block size: ");
            sb.append(blockSizeLong);
            sb.append(" B\n");
            return sb.toString();
        } catch (Throwable th) {
            if (d.a) {
                Log.e("UCrash.Utils", "getDiskInfoImpl", th);
                return UMCustomLogInfoBuilder.LINE_SEP;
            }
            return UMCustomLogInfoBuilder.LINE_SEP;
        }
    }
}
