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
    public List<? extends Proxy> f1694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1695b;
    public List<? extends InetSocketAddress> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<b0> f1696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x3.a f1697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f1698f;
    public final x3.d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f1699h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<b0> f1701b;

        public a(List<b0> list) {
            this.f1701b = list;
        }

        public final boolean a() {
            return this.f1700a < this.f1701b.size();
        }

        public final b0 b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            List<b0> list = this.f1701b;
            int i3 = this.f1700a;
            this.f1700a = i3 + 1;
            return list.get(i3);
        }
    }

    public m(x3.a aVar, k kVar, x3.d dVar, o oVar) {
        List<? extends Proxy> listL;
        s.d.z(aVar, "address");
        s.d.z(kVar, "routeDatabase");
        s.d.z(dVar, "call");
        s.d.z(oVar, "eventListener");
        this.f1697e = aVar;
        this.f1698f = kVar;
        this.g = dVar;
        this.f1699h = oVar;
        n3.j jVar = n3.j.f3469f;
        this.f1694a = jVar;
        this.c = jVar;
        this.f1696d = new ArrayList();
        s sVar = aVar.f4300a;
        Proxy proxy = aVar.f4307j;
        s.d.z(sVar, "url");
        if (proxy != null) {
            listL = s.d.S(proxy);
        } else {
            URI uriG = sVar.g();
            if (uriG.getHost() == null) {
                listL = y3.c.l(Proxy.NO_PROXY);
            } else {
                List<Proxy> listSelect = aVar.f4308k.select(uriG);
                listL = listSelect == null || listSelect.isEmpty() ? y3.c.l(Proxy.NO_PROXY) : y3.c.x(listSelect);
            }
        }
        this.f1694a = listL;
        this.f1695b = 0;
    }

    public final boolean a() {
        return b() || (this.f1696d.isEmpty() ^ true);
    }

    public final boolean b() {
        return this.f1695b < this.f1694a.size();
    }
}
