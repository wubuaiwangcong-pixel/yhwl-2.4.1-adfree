package com.umeng.commonsdk.statistics.common;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.ArrayList;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class f {
    private static final String a = "TLSv1.2";
    private static final String b = "TLSv1.3";
    private static volatile SSLSocketFactory c;
    private static volatile boolean d;

    public static class a extends SSLSocketFactory {
        private final SSLSocketFactory a;

        public a(SSLSocketFactory sSLSocketFactory) {
            this.a = sSLSocketFactory;
        }

        private Socket a(Socket socket) {
            try {
                if (socket instanceof SSLSocket) {
                    SSLSocket sSLSocket = (SSLSocket) socket;
                    ArrayList arrayList = new ArrayList();
                    String[] supportedProtocols = sSLSocket.getSupportedProtocols();
                    if (supportedProtocols != null) {
                        for (int i = 0; i < supportedProtocols.length; i++) {
                            if (f.a.equals(supportedProtocols[i]) || f.b.equals(supportedProtocols[i])) {
                                arrayList.add(supportedProtocols[i]);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        sSLSocket.setEnabledProtocols((String[]) arrayList.toArray(new String[arrayList.size()]));
                    }
                }
            } catch (Throwable unused) {
            }
            return socket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket() throws IOException {
            return a(this.a.createSocket());
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
            return this.a.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
            return this.a.getSupportedCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
            return a(this.a.createSocket(socket, str, i, z));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i) throws IOException {
            return a(this.a.createSocket(str, i));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
            return a(this.a.createSocket(str, i, inetAddress, i2));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
            return a(this.a.createSocket(inetAddress, i));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
            return a(this.a.createSocket(inetAddress, i, inetAddress2, i2));
        }
    }

    public static boolean a() {
        return true;
    }

    private static SSLSocketFactory b() {
        if (!d) {
            synchronized (f.class) {
                try {
                    if (!d) {
                        c = c();
                        d = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    private static SSLSocketFactory c() {
        try {
            try {
                SSLContext sSLContext = SSLContext.getInstance(a);
                sSLContext.init(null, null, new SecureRandom());
                return new a(sSLContext.getSocketFactory());
            } catch (Throwable unused) {
                SSLContext sSLContext2 = SSLContext.getInstance("TLS");
                sSLContext2.init(null, null, new SecureRandom());
                return sSLContext2.getSocketFactory();
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void a(HttpsURLConnection httpsURLConnection) {
        SSLSocketFactory sSLSocketFactoryB;
        if (httpsURLConnection == null || (sSLSocketFactoryB = b()) == null) {
            return;
        }
        httpsURLConnection.setSSLSocketFactory(sSLSocketFactoryB);
    }
}
