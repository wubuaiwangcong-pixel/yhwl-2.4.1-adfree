package com.tencent.mm.opensdk.a;

import com.tencent.mm.opensdk.utils.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class b implements a {
    private final List<f> E = new ArrayList();
    private final ExecutorService D = Executors.newFixedThreadPool(2, new c(this));

    public static /* synthetic */ void a(b bVar) throws Throwable {
        synchronized (bVar.E) {
            try {
                if (bVar.E.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList(bVar.E);
                bVar.E.clear();
                a(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String b(String str) {
        try {
            return "keyid=" + URLEncoder.encode("d6880084-9937-4c04-a690-87c49087742a", "UTF-8") + "&events=" + URLEncoder.encode(str, "UTF-8");
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "buildBody fail: " + th.getMessage());
            return null;
        }
    }

    @Override // com.tencent.mm.opensdk.a.a
    public final void flush() {
        try {
            this.D.execute(new e(this));
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "flush drop: " + th.getMessage());
        }
    }

    private static void a(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            try {
                do {
                } while (inputStream.read(new byte[512]) != -1);
                inputStream.close();
            } catch (Throwable unused) {
                inputStream.close();
            }
        } catch (Throwable unused2) {
        }
    }

    private static String b(List<f> list) {
        JSONObject jSONObjectB;
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < list.size(); i++) {
                f fVar = list.get(i);
                if (fVar != null && (jSONObjectB = fVar.b()) != null) {
                    jSONArray.put(jSONObjectB);
                }
            }
            if (jSONArray.length() == 0) {
                return null;
            }
            return jSONArray.toString();
        } catch (Throwable th) {
            Log.w("MicroMsg.SDK.PayReport", "buildEventsJson fail: " + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[SYNTHETIC] */
    private static boolean c(String str) throws Throwable {
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        outputStream = null;
        outputStream = null;
        OutputStream outputStream2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL("https://log.wechatpay.cn/mmpayendpointreport/opensdkreport").openConnection();
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                boolean z = true;
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                byte[] bytes = str.getBytes("UTF-8");
                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
                outputStream2 = httpURLConnection.getOutputStream();
                outputStream2.write(bytes);
                outputStream2.flush();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    z = false;
                }
                a(z ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream());
                if (!z) {
                    Log.w("MicroMsg.SDK.PayReport", "report http code=".concat(String.valueOf(responseCode)));
                }
                try {
                    outputStream2.close();
                } catch (Throwable unused) {
                }
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused2) {
                }
                return z;
            } catch (IOException e) {
                e = e;
                try {
                    Log.w("MicroMsg.SDK.PayReport", "report io ex: " + e.getMessage());
                    if (outputStream2 != null) {
                        try {
                            outputStream2.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused4) {
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    HttpURLConnection httpURLConnection3 = httpURLConnection;
                    outputStream = outputStream2;
                    httpURLConnection2 = httpURLConnection3;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    if (httpURLConnection2 != null) {
                        throw th;
                    }
                    try {
                        httpURLConnection2.disconnect();
                        throw th;
                    } catch (Throwable unused6) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream = outputStream2;
                httpURLConnection2 = httpURLConnection;
                try {
                    Log.w("MicroMsg.SDK.PayReport", "report ex: " + th.getMessage());
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable unused7) {
                        }
                    }
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Throwable unused8) {
                        }
                    }
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection2 != null) {
                        throw th;
                    }
                    httpURLConnection2.disconnect();
                    throw th;
                }
            }
        } catch (IOException e2) {
            e = e2;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            outputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(List<f> list) throws Throwable {
        String strB;
        String strB2 = b(list);
        if (strB2 == null || (strB = b(strB2)) == null) {
            return;
        }
        c(strB);
    }

    @Override // com.tencent.mm.opensdk.a.a
    public final void a(List<f> list, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            if (z) {
                this.D.execute(new d(this, new ArrayList(list)));
                return;
            }
            synchronized (this.E) {
                try {
                    this.E.addAll(list);
                    while (this.E.size() > 200) {
                        this.E.remove(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            Log.w("MicroMsg.SDK.PayReport", "report drop: " + th2.getMessage());
        }
    }
}
