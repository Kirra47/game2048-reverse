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
    public final m f4411f;
    public final d.r g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<t> f4412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<t> f4413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o.b f4414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4415k;
    public final x3.b l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f4416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4417n;
    public final l o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n f4418p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ProxySelector f4419q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final x3.b f4420r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SocketFactory f4421s;
    public final SSLSocketFactory t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final X509TrustManager f4422u;
    public final List<j> v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List<w> f4423w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final HostnameVerifier f4424x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final f f4425y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final androidx.activity.result.d f4426z;
    public static final b G = new b(null);
    public static final List<w> E = y3.c.l(w.HTTP_2, w.HTTP_1_1);
    public static final List<j> F = y3.c.l(j.f4362e, j.f4363f);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public m f4427a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d.r f4428b = new d.r(7);
        public final List<t> c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<t> f4429d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o.b f4430e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4431f;
        public x3.b g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4432h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4433i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public l f4434j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public n f4435k;
        public x3.b l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public SocketFactory f4436m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public SSLSocketFactory f4437n;
        public X509TrustManager o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public List<j> f4438p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List<? extends w> f4439q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public HostnameVerifier f4440r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public f f4441s;
        public androidx.activity.result.d t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f4442u;
        public int v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f4443w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public long f4444x;

        public a() {
            o oVar = o.f4386a;
            byte[] bArr = y3.c.f4568a;
            this.f4430e = new y3.a(oVar);
            this.f4431f = true;
            x3.b bVar = x3.b.c;
            this.g = bVar;
            this.f4432h = true;
            this.f4433i = true;
            this.f4434j = l.f4381d;
            this.f4435k = n.f4385e;
            this.l = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            s.d.y(socketFactory, "SocketFactory.getDefault()");
            this.f4436m = socketFactory;
            b bVar2 = v.G;
            this.f4438p = v.F;
            this.f4439q = v.E;
            this.f4440r = i4.c.f3207a;
            this.f4441s = f.c;
            this.f4442u = 10000;
            this.v = 10000;
            this.f4443w = 10000;
            this.f4444x = 1024L;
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
        this.f4411f = aVar.f4427a;
        this.g = aVar.f4428b;
        this.f4412h = y3.c.x(aVar.c);
        this.f4413i = y3.c.x(aVar.f4429d);
        this.f4414j = aVar.f4430e;
        this.f4415k = aVar.f4431f;
        this.l = aVar.g;
        this.f4416m = aVar.f4432h;
        this.f4417n = aVar.f4433i;
        this.o = aVar.f4434j;
        this.f4418p = aVar.f4435k;
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.f4419q = proxySelector == null ? h4.a.f3160a : proxySelector;
        this.f4420r = aVar.l;
        this.f4421s = aVar.f4436m;
        List<j> list = aVar.f4438p;
        this.v = list;
        this.f4423w = aVar.f4439q;
        this.f4424x = aVar.f4440r;
        this.A = aVar.f4442u;
        this.B = aVar.v;
        this.C = aVar.f4443w;
        this.D = new b4.k();
        if ((list instanceof Collection) && list.isEmpty()) {
            z4 = true;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((j) it.next()).f4364a) {
                    z4 = false;
                    break;
                }
            }
            z4 = true;
        }
        if (z4) {
            this.t = null;
            this.f4426z = null;
            this.f4422u = null;
            fVarB = f.c;
        } else {
            SSLSocketFactory sSLSocketFactory = aVar.f4437n;
            if (sSLSocketFactory != null) {
                this.t = sSLSocketFactory;
                dVarB = aVar.t;
                s.d.x(dVarB);
                this.f4426z = dVarB;
                X509TrustManager x509TrustManager = aVar.o;
                s.d.x(x509TrustManager);
                this.f4422u = x509TrustManager;
                fVar = aVar.f4441s;
            } else {
                h.a aVar2 = f4.h.c;
                X509TrustManager x509TrustManagerN = f4.h.f2919a.n();
                this.f4422u = x509TrustManagerN;
                f4.h hVar = f4.h.f2919a;
                s.d.x(x509TrustManagerN);
                this.t = hVar.m(x509TrustManagerN);
                dVarB = f4.h.f2919a.b(x509TrustManagerN);
                this.f4426z = dVarB;
                fVar = aVar.f4441s;
                s.d.x(dVarB);
            }
            fVarB = fVar.b(dVarB);
        }
        this.f4425y = fVarB;
        Objects.requireNonNull(this.f4412h, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!r5.contains(null))) {
            StringBuilder sbL = androidx.activity.result.a.l("Null interceptor: ");
            sbL.append(this.f4412h);
            throw new IllegalStateException(sbL.toString().toString());
        }
        Objects.requireNonNull(this.f4413i, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!r5.contains(null))) {
            StringBuilder sbL2 = androidx.activity.result.a.l("Null network interceptor: ");
            sbL2.append(this.f4413i);
            throw new IllegalStateException(sbL2.toString().toString());
        }
        List<j> list2 = this.v;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z5 = true;
        } else {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((j) it2.next()).f4364a) {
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
            if (this.f4426z == null) {
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.f4422u == null) {
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
            return;
        }
        if (!(this.t == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f4426z == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f4422u == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!s.d.q(this.f4425y, f.c)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public Object clone() {
        return super.clone();
    }
}
