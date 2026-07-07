package g4;

import g4.f;
import g4.j;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class e implements j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2999a;

    public e(String str) {
        this.f2999a = str;
    }

    @Override // g4.j.a
    public boolean a(SSLSocket sSLSocket) {
        s.d.z(sSLSocket, "sslSocket");
        return w3.g.v0(sSLSocket.getClass().getName(), this.f2999a + '.', false, 2);
    }

    @Override // g4.j.a
    public k b(SSLSocket sSLSocket) {
        s.d.z(sSLSocket, "sslSocket");
        f.a aVar = f.g;
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!s.d.q(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new f(superclass);
    }
}
