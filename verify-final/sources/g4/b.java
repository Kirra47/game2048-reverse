package g4;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.activity.result.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X509TrustManager f2995f;
    public final X509TrustManagerExtensions g;

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f2995f = x509TrustManager;
        this.g = x509TrustManagerExtensions;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f2995f == this.f2995f;
    }

    public int hashCode() {
        return System.identityHashCode(this.f2995f);
    }

    @Override // androidx.activity.result.d
    public List<Certificate> i(List<? extends Certificate> list, String str) throws SSLPeerUnverifiedException {
        s.d.z(list, "chain");
        s.d.z(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        try {
            List<X509Certificate> listCheckServerTrusted = this.g.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            s.d.y(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e5) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e5.getMessage());
            sSLPeerUnverifiedException.initCause(e5);
            throw sSLPeerUnverifiedException;
        }
    }
}
