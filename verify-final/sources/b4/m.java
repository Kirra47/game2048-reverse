package b4;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import x3.b0;
import x3.o;
import x3.s;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<? extends Proxy> f1708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1709b;
    public List<? extends InetSocketAddress> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<b0> f1710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x3.a f1711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f1712f;
    public final x3.d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f1713h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<b0> f1715b;

        public a(List<b0> list) {
            this.f1715b = list;
        }

        public final boolean a() {
            return this.f1714a < this.f1715b.size();
        }

        public final b0 b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            List<b0> list = this.f1715b;
            int i3 = this.f1714a;
            this.f1714a = i3 + 1;
            return list.get(i3);
        }
    }

    public m(x3.a aVar, k kVar, x3.d dVar, o oVar) {
        List<? extends Proxy> listL;
        s.d.z(aVar, "address");
        s.d.z(kVar, "routeDatabase");
        s.d.z(dVar, "call");
        s.d.z(oVar, "eventListener");
        this.f1711e = aVar;
        this.f1712f = kVar;
        this.g = dVar;
        this.f1713h = oVar;
        n3.j jVar = n3.j.f3483f;
        this.f1708a = jVar;
        this.c = jVar;
        this.f1710d = new ArrayList();
        s sVar = aVar.f4314a;
        Proxy proxy = aVar.f4321j;
        s.d.z(sVar, "url");
        if (proxy != null) {
            listL = s.d.S(proxy);
        } else {
            URI uriG = sVar.g();
            if (uriG.getHost() == null) {
                listL = y3.c.l(Proxy.NO_PROXY);
            } else {
                List<Proxy> listSelect = aVar.f4322k.select(uriG);
                listL = listSelect == null || listSelect.isEmpty() ? y3.c.l(Proxy.NO_PROXY) : y3.c.x(listSelect);
            }
        }
        this.f1708a = listL;
        this.f1709b = 0;
    }

    public final boolean a() {
        return b() || (this.f1710d.isEmpty() ^ true);
    }

    public final boolean b() {
        return this.f1709b < this.f1708a.size();
    }
}
