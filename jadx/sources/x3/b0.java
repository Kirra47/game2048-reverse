package x3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f4309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f4310b;
    public final InetSocketAddress c;

    public b0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        s.d.z(aVar, "address");
        s.d.z(inetSocketAddress, "socketAddress");
        this.f4309a = aVar;
        this.f4310b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean a() {
        return this.f4309a.f4304f != null && this.f4310b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (s.d.q(b0Var.f4309a, this.f4309a) && s.d.q(b0Var.f4310b, this.f4310b) && s.d.q(b0Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() + ((this.f4310b.hashCode() + ((this.f4309a.hashCode() + 527) * 31)) * 31);
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Route{");
        sbL.append(this.c);
        sbL.append('}');
        return sbL.toString();
    }
}
