package f4;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import g4.f;
import g4.i;
import g4.j;
import g4.k;
import g4.l;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f2896f;
    public static final a g = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<k> f2897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g4.h f2898e;

    public static final class a {
        public a(v2.e eVar) {
        }
    }

    /* JADX INFO: renamed from: f4.b$b, reason: collision with other inner class name */
    public static final class C0042b implements i4.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X509TrustManager f2899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f2900b;

        public C0042b(X509TrustManager x509TrustManager, Method method) {
            this.f2899a = x509TrustManager;
            this.f2900b = method;
        }

        @Override // i4.d
        public X509Certificate a(X509Certificate x509Certificate) {
            try {
                Object objInvoke = this.f2900b.invoke(this.f2899a, x509Certificate);
                if (objInvoke != null) {
                    return ((TrustAnchor) objInvoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e5) {
                throw new AssertionError("unable to get issues and signature", e5);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0042b)) {
                return false;
            }
            C0042b c0042b = (C0042b) obj;
            return s.d.q(this.f2899a, c0042b.f2899a) && s.d.q(this.f2900b, c0042b.f2900b);
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f2899a;
            int iHashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f2900b;
            return iHashCode + (method != null ? method.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("CustomTrustRootIndex(trustManager=");
            sbL.append(this.f2899a);
            sbL.append(", findByIssuerAndSignatureMethod=");
            sbL.append(this.f2900b);
            sbL.append(")");
            return sbL.toString();
        }
    }

    static {
        boolean z4 = false;
        if (h.c.c() && Build.VERSION.SDK_INT < 30) {
            z4 = true;
        }
        f2896f = z4;
    }

    public b() throws NoSuchMethodException {
        l lVar;
        Method method;
        Method method2;
        k[] kVarArr = new k[4];
        l.a aVar = l.f3011j;
        Method method3 = null;
        try {
            lVar = new l(Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl"), Class.forName("com.android.org.conscrypt.OpenSSLSocketFactoryImpl"), Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
        } catch (Exception e5) {
            h.f2919a.i("unable to load android socket classes", 5, e5);
            lVar = null;
        }
        kVarArr[0] = lVar;
        f.a aVar2 = g4.f.g;
        kVarArr[1] = new j(g4.f.f3000f);
        kVarArr[2] = new j(i.f3008a);
        kVarArr[3] = new j(g4.g.f3005a);
        List listT = s.d.T(kVarArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : (ArrayList) listT) {
            if (((k) obj).e()) {
                arrayList.add(obj);
            }
        }
        this.f2897d = arrayList;
        try {
            Class<?> cls = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls.getMethod("get", new Class[0]);
            method2 = cls.getMethod("open", String.class);
            method = cls.getMethod("warnIfOpen", new Class[0]);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.f2898e = new g4.h(method3, method2, method);
    }

    @Override // f4.h
    public androidx.activity.result.d b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        g4.b bVar = x509TrustManagerExtensions != null ? new g4.b(x509TrustManager, x509TrustManagerExtensions) : null;
        return bVar != null ? bVar : new i4.a(c(x509TrustManager));
    }

    @Override // f4.h
    public i4.d c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            s.d.y(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new C0042b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // f4.h
    public void d(SSLSocket sSLSocket, String str, List<w> list) {
        Object next;
        s.d.z(list, "protocols");
        Iterator<T> it = this.f2897d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((k) next).a(sSLSocket)) {
                    break;
                }
            }
        }
        k kVar = (k) next;
        if (kVar != null) {
            kVar.f(sSLSocket, str, list);
        }
    }

    @Override // f4.h
    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i3) throws IOException {
        s.d.z(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i3);
        } catch (ClassCastException e5) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e5;
            }
            throw new IOException("Exception in connect", e5);
        }
    }

    @Override // f4.h
    public String f(SSLSocket sSLSocket) {
        Object next;
        Iterator<T> it = this.f2897d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((k) next).a(sSLSocket)) {
                break;
            }
        }
        k kVar = (k) next;
        if (kVar != null) {
            return kVar.c(sSLSocket);
        }
        return null;
    }

    @Override // f4.h
    public Object g(String str) {
        g4.h hVar = this.f2898e;
        Objects.requireNonNull(hVar);
        Method method = hVar.f3006a;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, new Object[0]);
            Method method2 = hVar.f3007b;
            s.d.x(method2);
            method2.invoke(objInvoke, str);
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // f4.h
    public boolean h(String str) {
        s.d.z(str, "hostname");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i3 < 23) {
            return true;
        }
        NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        s.d.y(networkSecurityPolicy, "NetworkSecurityPolicy.getInstance()");
        return networkSecurityPolicy.isCleartextTrafficPermitted();
    }

    @Override // f4.h
    public void k(String str, Object obj) {
        s.d.z(str, "message");
        g4.h hVar = this.f2898e;
        Objects.requireNonNull(hVar);
        boolean z4 = false;
        if (obj != null) {
            try {
                Method method = hVar.c;
                s.d.x(method);
                method.invoke(obj, new Object[0]);
                z4 = true;
            } catch (Exception unused) {
            }
        }
        if (z4) {
            return;
        }
        h.j(this, str, 5, null, 4, null);
    }

    @Override // f4.h
    public X509TrustManager o(SSLSocketFactory sSLSocketFactory) {
        Object next;
        Iterator<T> it = this.f2897d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((k) next).b(sSLSocketFactory)) {
                break;
            }
        }
        k kVar = (k) next;
        if (kVar != null) {
            return kVar.d(sSLSocketFactory);
        }
        return null;
    }
}
