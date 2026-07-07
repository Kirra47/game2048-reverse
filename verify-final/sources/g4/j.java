package g4;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f3009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f3010b;

    public interface a {
        boolean a(SSLSocket sSLSocket);

        k b(SSLSocket sSLSocket);
    }

    public j(a aVar) {
        s.d.z(aVar, "socketAdapterFactory");
        this.f3010b = aVar;
    }

    @Override // g4.k
    public boolean a(SSLSocket sSLSocket) {
        return this.f3010b.a(sSLSocket);
    }

    @Override // g4.k
    public boolean b(SSLSocketFactory sSLSocketFactory) {
        return false;
    }

    @Override // g4.k
    public String c(SSLSocket sSLSocket) {
        k kVarG = g(sSLSocket);
        if (kVarG != null) {
            return kVarG.c(sSLSocket);
        }
        return null;
    }

    @Override // g4.k
    public X509TrustManager d(SSLSocketFactory sSLSocketFactory) {
        return null;
    }

    @Override // g4.k
    public boolean e() {
        return true;
    }

    @Override // g4.k
    public void f(SSLSocket sSLSocket, String str, List<? extends w> list) {
        k kVarG = g(sSLSocket);
        if (kVarG != null) {
            kVarG.f(sSLSocket, str, list);
        }
    }

    public final synchronized k g(SSLSocket sSLSocket) {
        if (this.f3009a == null && this.f3010b.a(sSLSocket)) {
            this.f3009a = this.f3010b.b(sSLSocket);
        }
        return this.f3009a;
    }
}
