package g4;

import f4.d;
import g4.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public final class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j.a f3008a = new a();

    public static final class a implements j.a {
        @Override // g4.j.a
        public boolean a(SSLSocket sSLSocket) {
            s.d.z(sSLSocket, "sslSocket");
            d.a aVar = f4.d.f2905f;
            return f4.d.f2904e && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // g4.j.a
        public k b(SSLSocket sSLSocket) {
            s.d.z(sSLSocket, "sslSocket");
            return new i();
        }
    }

    @Override // g4.k
    public boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // g4.k
    public boolean b(SSLSocketFactory sSLSocketFactory) {
        return false;
    }

    @Override // g4.k
    public String c(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // g4.k
    public X509TrustManager d(SSLSocketFactory sSLSocketFactory) {
        return null;
    }

    @Override // g4.k
    public boolean e() {
        d.a aVar = f4.d.f2905f;
        return f4.d.f2904e;
    }

    @Override // g4.k
    public void f(SSLSocket sSLSocket, String str, List<? extends w> list) {
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = ((ArrayList) f4.h.c.a(list)).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }
}
