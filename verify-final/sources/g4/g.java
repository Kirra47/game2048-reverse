package g4;

import f4.c;
import g4.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public final class g implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j.a f3005a = new a();

    public static final class a implements j.a {
        @Override // g4.j.a
        public boolean a(SSLSocket sSLSocket) {
            s.d.z(sSLSocket, "sslSocket");
            c.a aVar = f4.c.f2902f;
            return f4.c.f2901e && (sSLSocket instanceof BCSSLSocket);
        }

        @Override // g4.j.a
        public k b(SSLSocket sSLSocket) {
            s.d.z(sSLSocket, "sslSocket");
            return new g();
        }
    }

    @Override // g4.k
    public boolean a(SSLSocket sSLSocket) {
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // g4.k
    public boolean b(SSLSocketFactory sSLSocketFactory) {
        return false;
    }

    @Override // g4.k
    public String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // g4.k
    public X509TrustManager d(SSLSocketFactory sSLSocketFactory) {
        return null;
    }

    @Override // g4.k
    public boolean e() {
        c.a aVar = f4.c.f2902f;
        return f4.c.f2901e;
    }

    @Override // g4.k
    public void f(SSLSocket sSLSocket, String str, List<? extends w> list) {
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            s.d.y(parameters, "sslParameters");
            Object[] array = ((ArrayList) f4.h.c.a(list)).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
        }
    }
}
