package g4;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class l extends f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f3011j = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class<? super SSLSocketFactory> f3012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class<?> f3013i;

    public static final class a {
        public a(v2.e eVar) {
        }
    }

    public l(Class<? super SSLSocket> cls, Class<? super SSLSocketFactory> cls2, Class<?> cls3) {
        super(cls);
        this.f3012h = cls2;
        this.f3013i = cls3;
    }

    @Override // g4.f, g4.k
    public boolean b(SSLSocketFactory sSLSocketFactory) {
        return this.f3012h.isInstance(sSLSocketFactory);
    }

    @Override // g4.f, g4.k
    public X509TrustManager d(SSLSocketFactory sSLSocketFactory) throws IllegalAccessException {
        Object objS = y3.c.s(sSLSocketFactory, this.f3013i, "sslParameters");
        s.d.x(objS);
        X509TrustManager x509TrustManager = (X509TrustManager) y3.c.s(objS, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) y3.c.s(objS, X509TrustManager.class, "trustManager");
    }
}
