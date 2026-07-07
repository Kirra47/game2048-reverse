package x3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import x3.s;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f4314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<w> f4315b;
    public final List<j> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f4316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SocketFactory f4317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SSLSocketFactory f4318f;
    public final HostnameVerifier g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f4319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f4320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Proxy f4321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ProxySelector f4322k;

    public a(String str, int i3, n nVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, f fVar, b bVar, Proxy proxy, List<? extends w> list, List<j> list2, ProxySelector proxySelector) {
        s.d.z(str, "uriHost");
        s.d.z(nVar, "dns");
        s.d.z(socketFactory, "socketFactory");
        s.d.z(bVar, "proxyAuthenticator");
        s.d.z(list, "protocols");
        s.d.z(list2, "connectionSpecs");
        s.d.z(proxySelector, "proxySelector");
        this.f4316d = nVar;
        this.f4317e = socketFactory;
        this.f4318f = sSLSocketFactory;
        this.g = hostnameVerifier;
        this.f4319h = fVar;
        this.f4320i = bVar;
        this.f4321j = null;
        this.f4322k = proxySelector;
        s.a aVar = new s.a();
        String str2 = "https";
        String str3 = sSLSocketFactory != null ? "https" : "http";
        if (w3.g.o0(str3, "http", true)) {
            str2 = "http";
        } else if (!w3.g.o0(str3, "https", true)) {
            throw new IllegalArgumentException(androidx.activity.result.a.i("unexpected scheme: ", str3));
        }
        aVar.f4401a = str2;
        String strY = v2.e.Y(s.b.d(s.f4393k, str, 0, 0, false, 7));
        if (strY == null) {
            throw new IllegalArgumentException(androidx.activity.result.a.i("unexpected host: ", str));
        }
        aVar.f4403d = strY;
        if (!(1 <= i3 && 65535 >= i3)) {
            throw new IllegalArgumentException(androidx.activity.result.a.f("unexpected port: ", i3).toString());
        }
        aVar.f4404e = i3;
        this.f4314a = aVar.a();
        this.f4315b = y3.c.x(list);
        this.c = y3.c.x(list2);
    }

    public final boolean a(a aVar) {
        s.d.z(aVar, "that");
        return s.d.q(this.f4316d, aVar.f4316d) && s.d.q(this.f4320i, aVar.f4320i) && s.d.q(this.f4315b, aVar.f4315b) && s.d.q(this.c, aVar.c) && s.d.q(this.f4322k, aVar.f4322k) && s.d.q(this.f4321j, aVar.f4321j) && s.d.q(this.f4318f, aVar.f4318f) && s.d.q(this.g, aVar.g) && s.d.q(this.f4319h, aVar.f4319h) && this.f4314a.f4398f == aVar.f4314a.f4398f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (s.d.q(this.f4314a, aVar.f4314a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f4319h) + ((Objects.hashCode(this.g) + ((Objects.hashCode(this.f4318f) + ((Objects.hashCode(this.f4321j) + ((this.f4322k.hashCode() + ((this.c.hashCode() + ((this.f4315b.hashCode() + ((this.f4320i.hashCode() + ((this.f4316d.hashCode() + ((this.f4314a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder sbL;
        Object obj;
        StringBuilder sbL2 = androidx.activity.result.a.l("Address{");
        sbL2.append(this.f4314a.f4397e);
        sbL2.append(':');
        sbL2.append(this.f4314a.f4398f);
        sbL2.append(", ");
        if (this.f4321j != null) {
            sbL = androidx.activity.result.a.l("proxy=");
            obj = this.f4321j;
        } else {
            sbL = androidx.activity.result.a.l("proxySelector=");
            obj = this.f4322k;
        }
        sbL.append(obj);
        sbL2.append(sbL.toString());
        sbL2.append("}");
        return sbL2.toString();
    }
}
