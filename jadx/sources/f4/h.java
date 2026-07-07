package f4;

import android.util.Log;
import f4.b;
import f4.c;
import f4.d;
import f4.f;
import f4.g;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import x3.v;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile h f2905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f2906b;
    public static final a c;

    public static final class a {
        public a(v2.e eVar) {
        }

        public final List<String> a(List<? extends w> list) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((w) obj) != w.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(n3.d.h0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((w) it.next()).f4436f);
            }
            return arrayList2;
        }

        public final byte[] b(List<? extends w> list) {
            j4.e eVar = new j4.e();
            for (String str : (ArrayList) a(list)) {
                eVar.M(str.length());
                eVar.Q(str);
            }
            return eVar.t(eVar.g);
        }

        public final boolean c() {
            return s.d.q("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    static {
        h fVar;
        a aVar = new a(null);
        c = aVar;
        if (aVar.c()) {
            g4.c cVar = g4.c.c;
            for (Map.Entry<String, String> entry : g4.c.f2983b.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Logger logger = Logger.getLogger(key);
                if (g4.c.f2982a.add(logger)) {
                    s.d.y(logger, "logger");
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(value, 3) ? Level.FINE : Log.isLoggable(value, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(g4.d.f2984a);
                }
            }
            f4.a aVar2 = f4.a.f2880f;
            fVar = f4.a.f2879e ? new f4.a() : null;
            if (fVar == null) {
                b.a aVar3 = b.g;
                eVar = b.f2882f ? new b() : null;
                s.d.x(eVar);
            }
        } else {
            Provider provider = Security.getProviders()[0];
            s.d.y(provider, "Security.getProviders()[0]");
            if (s.d.q("Conscrypt", provider.getName())) {
                d.a aVar4 = d.f2891f;
                fVar = d.f2890e ? new d() : null;
                if (fVar == null) {
                    Provider provider2 = Security.getProviders()[0];
                    s.d.y(provider2, "Security.getProviders()[0]");
                    if (s.d.q("BC", provider2.getName())) {
                        c.a aVar5 = c.f2888f;
                        fVar = c.f2887e ? new c() : null;
                        if (fVar == null) {
                            Provider provider3 = Security.getProviders()[0];
                            s.d.y(provider3, "Security.getProviders()[0]");
                            if (s.d.q("OpenJSSE", provider3.getName())) {
                                g.a aVar6 = g.f2903f;
                                fVar = g.f2902e ? new g() : null;
                                if (fVar == null) {
                                    f.a aVar7 = f.f2901e;
                                    fVar = f.f2900d ? new f() : null;
                                    if (fVar == null) {
                                        String property = System.getProperty("java.specification.version", "unknown");
                                        try {
                                            s.d.y(property, "jvmVersion");
                                        } catch (NumberFormatException unused) {
                                        }
                                        if (Integer.parseInt(property) < 9) {
                                            try {
                                                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                                Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                                Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                                                Method method2 = cls.getMethod("get", SSLSocket.class);
                                                Method method3 = cls.getMethod("remove", SSLSocket.class);
                                                s.d.y(method, "putMethod");
                                                s.d.y(method2, "getMethod");
                                                s.d.y(method3, "removeMethod");
                                                s.d.y(cls3, "clientProviderClass");
                                                s.d.y(cls4, "serverProviderClass");
                                                eVar = new e(method, method2, method3, cls3, cls4);
                                            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                                            }
                                        }
                                        fVar = eVar != null ? eVar : new h();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        f2905a = fVar;
        f2906b = Logger.getLogger(v.class.getName());
    }

    public static /* synthetic */ void j(h hVar, String str, int i3, Throwable th, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 4;
        }
        hVar.i(str, i3, null);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public androidx.activity.result.d b(X509TrustManager x509TrustManager) {
        return new i4.a(c(x509TrustManager));
    }

    public i4.d c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        s.d.y(acceptedIssuers, "trustManager.acceptedIssuers");
        return new i4.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List<w> list) {
        s.d.z(list, "protocols");
    }

    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i3) throws IOException {
        s.d.z(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i3);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g(String str) {
        if (f2906b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean h(String str) {
        s.d.z(str, "hostname");
        return true;
    }

    public void i(String str, int i3, Throwable th) {
        s.d.z(str, "message");
        f2906b.log(i3 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void k(String str, Object obj) {
        s.d.z(str, "message");
        if (obj == null) {
            str = androidx.activity.result.a.i(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(str, 5, (Throwable) obj);
    }

    public SSLContext l() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        s.d.y(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory m(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextL = l();
            sSLContextL.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextL.getSocketFactory();
            s.d.y(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e5) {
            throw new AssertionError("No System TLS: " + e5, e5);
        }
    }

    public X509TrustManager n() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        s.d.x(trustManagers);
        if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
            TrustManager trustManager = trustManagers[0];
            Objects.requireNonNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            return (X509TrustManager) trustManager;
        }
        StringBuilder sbL = androidx.activity.result.a.l("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        s.d.y(string, "java.util.Arrays.toString(this)");
        sbL.append(string);
        throw new IllegalStateException(sbL.toString().toString());
    }

    public X509TrustManager o(SSLSocketFactory sSLSocketFactory) throws IllegalAccessException {
        try {
            Object objS = y3.c.s(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), "context");
            if (objS != null) {
                return (X509TrustManager) y3.c.s(objS, X509TrustManager.class, "trustManager");
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
