package com.bsdk.stime;

import android.os.Build;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Instant;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class STimeReportUtil {
    private static final String API_AES_KEY_HEX = "84f5c4f40f52580e9267dcf44f4296e4d6282d6bf5e969f6daf27f5f171ab5c3";
    private static final int API_AES_NONCE_SIZE = 12;
    private static final String API_SIGN_SECRET = "sdk-startup-report-secret";
    private static final String APP_VERSION = "1.2.3";
    private static final int CONNECT_TIMEOUT_MS = 10000;
    private static final String PACKAGE_NAME = "com.demo.app";
    private static final int READ_TIMEOUT_MS = 10000;
    public static final String TAG = "ST_REPORT";
    private static final String TARGET_URL = "https://bugreport.bangcle.com/bug/report";
    private static STimeReportUtil sTimeReportUtil;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        /* JADX INFO: renamed from: com.bsdk.stime.STimeReportUtil$a$a, reason: collision with other inner class name */
        class C0009a implements STCallBack {
            C0009a() {
            }

            @Override // com.bsdk.stime.STCallBack
            public void call(int i, String str) {
                if (i != 200) {
                    new StringBuilder().append("ERROR:").append(str);
                } else {
                    new StringBuilder().append("OK:").append(str);
                    d.a(a.this.b);
                }
            }
        }

        a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                STimeReportUtil.sendOnce(this.a, new C0009a());
            } catch (Exception e) {
                new StringBuilder().append("send Error :").append(e.toString());
                e.printStackTrace();
            }
        }
    }

    private static String buildRequestBody(String str, String str2, String str3) throws Exception {
        String str4 = String.format("{\"user_id\":\"%s\",\"package_name\":\"%s\",\"app_version\":\"%s\"}", str, str2, str3);
        new StringBuilder().append("buildRequestBody-String: ").append(str4);
        byte[] bytes = str4.getBytes(StandardCharsets.UTF_8);
        byte[] bArr = new byte[12];
        new SecureRandom().nextBytes(bArr);
        byte[] bArrHexToBytes = hexToBytes(API_AES_KEY_HEX);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, new SecretKeySpec(bArrHexToBytes, "AES"), new GCMParameterSpec(128, bArr));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        byte[] bArr2 = new byte[bArrDoFinal.length + 12];
        System.arraycopy(bArr, 0, bArr2, 0, 12);
        System.arraycopy(bArrDoFinal, 0, bArr2, 12, bArrDoFinal.length);
        String strEncodeToString = Base64.encodeToString(bArr2, 2);
        long epochSecond = Build.VERSION.SDK_INT >= 26 ? Instant.now().getEpochSecond() : System.currentTimeMillis() / 1000;
        return "{\"timestamp\":" + epochSecond + ",\"data\":\"" + escapeJson(strEncodeToString) + "\",\"sign\":\"" + hmacSha256Hex(API_SIGN_SECRET, epochSecond + "." + strEncodeToString) + "\"}";
    }

    private static String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b & UByte.MAX_VALUE)));
        }
        return sb.toString();
    }

    private static String escapeJson(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public static STimeReportUtil getInstance() {
        STimeReportUtil sTimeReportUtil2 = sTimeReportUtil;
        return sTimeReportUtil2 == null ? new STimeReportUtil() : sTimeReportUtil2;
    }

    private static byte[] hexToBytes(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        int i = 0;
        while (i < length) {
            int i2 = i + 2;
            bArr[i / 2] = (byte) Integer.parseInt(str.substring(i, i2), 16);
            i = i2;
        }
        return bArr;
    }

    private static String hmacSha256Hex(String str, String str2) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(str.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        return bytesToHex(mac.doFinal(str2.getBytes(StandardCharsets.UTF_8)));
    }

    public static void report(String str, String str2, String str3) {
        try {
            new Thread(new a(buildRequestBody(str, str2, str3), str)).start();
        } catch (Exception e) {
            new StringBuilder().append("").append(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendOnce(String str, STCallBack sTCallBack) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(TARGET_URL).openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        try {
            outputStream.write(bytes);
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    errorStream.close();
                    sTCallBack.call(responseCode, sb.toString());
                    httpURLConnection.disconnect();
                    return;
                }
                sb.append(line);
            }
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
