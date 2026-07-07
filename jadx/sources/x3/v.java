package x3;

import f4.h;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import x3.o;

/* JADX INFO: loaded from: classes.dex */
public class v implements Cloneable {
    public final int A;
    public final int B;
    public final int C;
    public final b4.k D;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f4397f;
    public final d.r g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<t> f4398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<t> f4399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o.b f4400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4401k;
    public final x3.b l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f4402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4403n;
    public final l o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n f4404p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ProxySelector f4405q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final x3.b f4406r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SocketFactory f4407s;
    public final SSLSocketFactory t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final X509TrustManager f4408u;
    public final List<j> v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List<w> f4409w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final HostnameVerifier f4410x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final f f4411y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final androidx.activity.result.d f4412z;
    public static final b G = new b(null);
    public static final List<w> E = y3.c.l(w.HTTP_2, w.HTTP_1_1);
    public static final List<j> F = y3.c.l(j.f4348e, j.f4349f);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public m f4413a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d.r f4414b = new d.r(7);
        public final List<t> c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<t> f4415d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o.b f4416e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4417f;
        public x3.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4418h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4419i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public l f4420j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public n f4421k;
        public x3.b l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public SocketFactory f4422m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public SSLSocketFactory f4423n;
        public X509TrustManager o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public List<j> f4424p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List<? extends w> f4425q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public HostnameVerifier f4426r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public f f4427s;
        public androidx.activity.result.d t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f4428u;
        public int v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f4429w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public long f4430x;

        public a() {
            o oVar = o.f4372a;
            byte[] bArr = y3.c.f4554a;
            this.f4416e = new y3.a(oVar);
            this.f4417f = true;
            x3.b bVar = x3.b.c;
            this.g = bVar;
            this.f4418h = true;
            this.f4419i = true;
            this.f4420j = l.f4367d;
            this.f4421k = n.f4371e;
            this.l = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            s.d.y(socketFactory, "SocketFactory.getDefault()");
            this.f4422m = socketFactory;
            b bVar2 = v.G;
            this.f4424p = v.F;
            this.f4425q = v.E;
            this.f4426r = i4.c.f3193a;
            this.f4427s = f.c;
            this.f4428u = 10000;
            this.v = 10000;
            this.f4429w = 10000;
            this.f4430x = 1024L;
        }
    }

    public static final class b {
        public b(v2.e eVar) {
        }
    }

    public v() {
        this(new a());
    }

    public v(a aVar) {
        boolean z4;
        androidx.activity.result.d dVarB;
        f fVar;
        f fVarB;
        boolean z5;
        this.f4397f = aVar.f4413a;
        this.g = aVar.f4414b;
        this.f4398h = y3.c.x(aVar.c);
        this.f4399i = y3.c.x(aVar.f4415d);
        this.f4400j = aVar.f4416e;
        this.f4401k = aVar.f4417f;
        this.l = aVar.g;
        this.f4402m = aVar.f4418h;
        this.f4403n = aVar.f4419i;
        this.o = aVar.f4420j;
        this.f4404p = aVar.f4421k;
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.f4405q = proxySelector == null ? h4.a.f3146a : proxySelector;
        this.f4406r = aVar.l;
        this.f4407s = aVar.f4422m;
        List<j> list = aVar.f4424p;
        this.v = list;
        this.f4409w = aVar.f4425q;
        this.f4410x = aVar.f4426r;
        this.A = aVar.f4428u;
        this.B = aVar.v;
        this.C = aVar.f4429w;
        this.D = new b4.k();
        if ((list instanceof Collection) && list.isEmpty()) {
            z4 = true;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((j) it.next()).f4350a) {
                    z4 = false;
                    break;
                }
            }
            z4 = true;
        }
        if (z4) {
            this.t = null;
            this.f4412z = null;
            this.f4408u = null;
            fVarB = f.c;
        } else {
            SSLSocketFactory sSLSocketFactory = aVar.f4423n;
            if (sSLSocketFactory != null) {
                this.t = sSLSocketFactory;
                dVarB = aVar.t;
                s.d.x(dVarB);
                this.f4412z = dVarB;
                X509TrustManager x509TrustManager = aVar.o;
                s.d.x(x509TrustManager);
                this.f4408u = x509TrustManager;
                fVar = aVar.f4427s;
            } else {
                h.a aVar2 = f4.h.c;
                X509TrustManager x509TrustManagerN = f4.h.f2905a.n();
                this.f4408u = x509TrustManagerN;
                f4.h hVar = f4.h.f2905a;
                s.d.x(x509TrustManagerN);
                this.t = hVar.m(x509TrustManagerN);
                dVarB = f4.h.f2905a.b(x509TrustManagerN);
                this.f4412z = dVarB;
                fVar = aVar.f4427s;
                s.d.x(dVarB);
            }
            fVarB = fVar.b(dVarB);
        }
        this.f4411y = fVarB;
        Objects.requireNonNull(this.f4398h, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!r5.contains(null))) {
            StringBuilder sbL = androidx.activity.result.a.l("Null interceptor: ");
            sbL.append(this.f4398h);
            throw new IllegalStateException(sbL.toString().toString());
        }
        Objects.requireNonNull(this.f4399i, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!r5.contains(null))) {
            StringBuilder sbL2 = androidx.activity.result.a.l("Null network interceptor: ");
            sbL2.append(this.f4399i);
            throw new IllegalStateException(sbL2.toString().toString());
        }
        List<j> list2 = this.v;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z5 = true;
        } else {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((j) it2.next()).f4350a) {
                    z5 = false;
                    break;
                }
            }
            z5 = true;
        }
        if (!z5) {
            if (this.t == null) {
                throw new IllegalStateException("sslSocketFactory == null".toString());
            }
            if (this.f4412z == null) {
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.f4408u == null) {
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
            return;
        }
        if (!(this.t == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f4412z == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f4408u == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!s.d.q(this.f4411y, f.c)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public Object clone() {
        return super.clone();
    }
}
