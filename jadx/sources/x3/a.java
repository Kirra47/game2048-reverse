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
    public final s f4300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<w> f4301b;
    public final List<j> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f4302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SocketFactory f4303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SSLSocketFactory f4304f;
    public final HostnameVerifier g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f4305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f4306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Proxy f4307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ProxySelector f4308k;

    public a(String str, int i3, n nVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, f fVar, b bVar, Proxy proxy, List<? extends w> list, List<j> list2, ProxySelector proxySelector) {
        s.d.z(str, "uriHost");
        s.d.z(nVar, "dns");
        s.d.z(socketFactory, "socketFactory");
        s.d.z(bVar, "proxyAuthenticator");
        s.d.z(list, "protocols");
        s.d.z(list2, "connectionSpecs");
        s.d.z(proxySelector, "proxySelector");
        this.f4302d = nVar;
        this.f4303e = socketFactory;
        this.f4304f = sSLSocketFactory;
        this.g = hostnameVerifier;
        this.f4305h = fVar;
        this.f4306i = bVar;
        this.f4307j = null;
        this.f4308k = proxySelector;
        s.a aVar = new s.a();
        String str2 = "https";
        String str3 = sSLSocketFactory != null ? "https" : "http";
        if (w3.g.o0(str3, "http", true)) {
            str2 = "http";
        } else if (!w3.g.o0(str3, "https", true)) {
            throw new IllegalArgumentException(androidx.activity.result.a.i("unexpected scheme: ", str3));
        }
        aVar.f4387a = str2;
        String strY = v2.e.Y(s.b.d(s.f4379k, str, 0, 0, false, 7));
        if (strY == null) {
            throw new IllegalArgumentException(androidx.activity.result.a.i("unexpected host: ", str));
        }
        aVar.f4389d = strY;
        if (!(1 <= i3 && 65535 >= i3)) {
            throw new IllegalArgumentException(androidx.activity.result.a.f("unexpected port: ", i3).toString());
        }
        aVar.f4390e = i3;
        this.f4300a = aVar.a();
        this.f4301b = y3.c.x(list);
        this.c = y3.c.x(list2);
    }

    public final boolean a(a aVar) {
        s.d.z(aVar, "that");
        return s.d.q(this.f4302d, aVar.f4302d) && s.d.q(this.f4306i, aVar.f4306i) && s.d.q(this.f4301b, aVar.f4301b) && s.d.q(this.c, aVar.c) && s.d.q(this.f4308k, aVar.f4308k) && s.d.q(this.f4307j, aVar.f4307j) && s.d.q(this.f4304f, aVar.f4304f) && s.d.q(this.g, aVar.g) && s.d.q(this.f4305h, aVar.f4305h) && this.f4300a.f4384f == aVar.f4300a.f4384f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (s.d.q(this.f4300a, aVar.f4300a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f4305h) + ((Objects.hashCode(this.g) + ((Objects.hashCode(this.f4304f) + ((Objects.hashCode(this.f4307j) + ((this.f4308k.hashCode() + ((this.c.hashCode() + ((this.f4301b.hashCode() + ((this.f4306i.hashCode() + ((this.f4302d.hashCode() + ((this.f4300a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder sbL;
        Object obj;
        StringBuilder sbL2 = androidx.activity.result.a.l("Address{");
        sbL2.append(this.f4300a.f4383e);
        sbL2.append(':');
        sbL2.append(this.f4300a.f4384f);
        sbL2.append(", ");
        if (this.f4307j != null) {
            sbL = androidx.activity.result.a.l("proxy=");
            obj = this.f4307j;
        } else {
            sbL = androidx.activity.result.a.l("proxySelector=");
            obj = this.f4308k;
        }
        sbL.append(obj);
        sbL2.append(sbL.toString());
        sbL2.append("}");
        return sbL2.toString();
    }
}
