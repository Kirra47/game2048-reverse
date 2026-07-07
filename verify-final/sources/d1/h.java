package d1;

import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import b1.d;
import d1.f;
import d1.i;
import d1.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import y1.a;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public class h<R> implements f.a, Runnable, Comparable<h<?>>, a.d {
    public Thread A;
    public a1.h B;
    public a1.h C;
    public Object D;
    public a1.a E;
    public b1.c<?> F;
    public volatile f G;
    public volatile boolean H;
    public volatile boolean I;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f2475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0.c<h<?>> f2476j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x0.e f2478m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a1.h f2479n;
    public x0.f o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public n f2480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2481q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f2483s;
    public a1.j t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a<R> f2484u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2485w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2486x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f2487y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2488z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g<R> f2473f = new g<>();
    public final List<Throwable> g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y1.d f2474h = new d.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c<?> f2477k = new c<>();
    public final e l = new e();

    public interface a<R> {
    }

    public final class b<Z> implements i.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a1.a f2489a;

        public b(a1.a aVar) {
            this.f2489a = aVar;
        }
    }

    public static class c<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a1.h f2491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a1.l<Z> f2492b;
        public s<Z> c;

        public void a(d dVar, a1.j jVar) {
            int i3 = c0.b.f1718a;
            Trace.beginSection("DecodeJob.encode");
            try {
                ((k.c) dVar).a().b(this.f2491a, new d1.e(this.f2492b, this.c, jVar));
            } finally {
                this.c.f();
                Trace.endSection();
            }
        }
    }

    public interface d {
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2494b;
        public boolean c;

        public final boolean a(boolean z4) {
            return (this.c || z4 || this.f2494b) && this.f2493a;
        }
    }

    public h(d dVar, f0.c<h<?>> cVar) {
        this.f2475i = dVar;
        this.f2476j = cVar;
    }

    public final <Data> t<R> a(b1.c<?> cVar, Data data, a1.a aVar) {
        if (data == null) {
            return null;
        }
        try {
            int i3 = x1.d.f4304b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            t<R> tVarE = e(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                j("Decoded result " + tVarE, jElapsedRealtimeNanos, null);
            }
            return tVarE;
        } finally {
            cVar.b();
        }
    }

    @Override // d1.f.a
    public void b() {
        this.f2486x = 2;
        ((l) this.f2484u).c(this);
    }

    @Override // d1.f.a
    public void c(a1.h hVar, Exception exc, b1.c<?> cVar, a1.a aVar) {
        cVar.b();
        p pVar = new p("Fetching data failed", exc);
        Class<?> clsA = cVar.a();
        pVar.g = hVar;
        pVar.f2549h = aVar;
        pVar.f2550i = clsA;
        this.g.add(pVar);
        if (Thread.currentThread() == this.A) {
            m();
        } else {
            this.f2486x = 2;
            ((l) this.f2484u).c(this);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(h<?> hVar) {
        h<?> hVar2 = hVar;
        int iOrdinal = this.o.ordinal() - hVar2.o.ordinal();
        return iOrdinal == 0 ? this.v - hVar2.v : iOrdinal;
    }

    @Override // d1.f.a
    public void d(a1.h hVar, Object obj, b1.c<?> cVar, a1.a aVar, a1.h hVar2) {
        this.B = hVar;
        this.D = obj;
        this.F = cVar;
        this.E = aVar;
        this.C = hVar2;
        if (Thread.currentThread() != this.A) {
            this.f2486x = 3;
            ((l) this.f2484u).c(this);
            return;
        }
        int i3 = c0.b.f1718a;
        Trace.beginSection("DecodeJob.decodeFromRetrievedData");
        try {
            f();
        } finally {
            Trace.endSection();
        }
    }

    public final <Data> t<R> e(Data data, a1.a aVar) {
        b1.d<Data> dVarB;
        r<Data, ?, R> rVarD = this.f2473f.d(data.getClass());
        a1.j jVar = this.t;
        if (Build.VERSION.SDK_INT >= 26) {
            a1.i<Boolean> iVar = k1.j.f3338i;
            if (jVar.c(iVar) == null && (aVar == a1.a.RESOURCE_DISK_CACHE || this.f2473f.f2472r)) {
                jVar = new a1.j();
                jVar.d(this.t);
                jVar.f37b.put(iVar, Boolean.TRUE);
            }
        }
        a1.j jVar2 = jVar;
        b1.e eVar = this.f2478m.f4259b.f4270e;
        synchronized (eVar) {
            d.a<?> aVar2 = eVar.f1533a.get(data.getClass());
            if (aVar2 == null) {
                Iterator<d.a<?>> it = eVar.f1533a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    d.a<?> next = it.next();
                    if (next.a().isAssignableFrom(data.getClass())) {
                        aVar2 = next;
                        break;
                    }
                }
            }
            if (aVar2 == null) {
                aVar2 = b1.e.f1532b;
            }
            dVarB = aVar2.b(data);
        }
        try {
            return rVarD.a(dVarB, jVar2, this.f2481q, this.f2482r, new b(aVar));
        } finally {
            dVarB.b();
        }
    }

    public final void f() {
        s sVarA;
        boolean zA;
        if (Log.isLoggable("DecodeJob", 2)) {
            long j3 = this.f2487y;
            StringBuilder sbL = androidx.activity.result.a.l("data: ");
            sbL.append(this.D);
            sbL.append(", cache key: ");
            sbL.append(this.B);
            sbL.append(", fetcher: ");
            sbL.append(this.F);
            j("Retrieved data", j3, sbL.toString());
        }
        s sVarB = null;
        try {
            sVarA = a(this.F, this.D, this.E);
        } catch (p e5) {
            a1.h hVar = this.C;
            a1.a aVar = this.E;
            e5.g = hVar;
            e5.f2549h = aVar;
            e5.f2550i = null;
            this.g.add(e5);
            sVarA = null;
        }
        if (sVarA == null) {
            m();
            return;
        }
        a1.a aVar2 = this.E;
        if (sVarA instanceof q) {
            ((q) sVarA).b();
        }
        if (this.f2477k.c != null) {
            sVarB = s.b(sVarA);
            sVarA = sVarB;
        }
        o();
        l lVar = (l) this.f2484u;
        lVar.t = sVarA;
        lVar.f2530u = aVar2;
        l.D.obtainMessage(1, lVar).sendToTarget();
        this.f2485w = 5;
        try {
            c<?> cVar = this.f2477k;
            if (cVar.c != null) {
                cVar.a(this.f2475i, this.t);
            }
            e eVar = this.l;
            synchronized (eVar) {
                eVar.f2494b = true;
                zA = eVar.a(false);
            }
            if (zA) {
                l();
            }
        } finally {
            if (sVarB != null) {
                sVarB.f();
            }
        }
    }

    @Override // y1.a.d
    public y1.d g() {
        return this.f2474h;
    }

    public final f h() {
        int iB = p.g.b(this.f2485w);
        if (iB == 1) {
            return new u(this.f2473f, this);
        }
        if (iB == 2) {
            return new d1.c(this.f2473f, this);
        }
        if (iB == 3) {
            return new x(this.f2473f, this);
        }
        if (iB == 5) {
            return null;
        }
        StringBuilder sbL = androidx.activity.result.a.l("Unrecognized stage: ");
        sbL.append(androidx.activity.result.a.p(this.f2485w));
        throw new IllegalStateException(sbL.toString());
    }

    public final int i(int i3) {
        if (i3 == 0) {
            throw null;
        }
        int i5 = i3 - 1;
        if (i5 == 0) {
            if (this.f2483s.b()) {
                return 2;
            }
            return i(2);
        }
        if (i5 == 1) {
            if (this.f2483s.a()) {
                return 3;
            }
            return i(3);
        }
        if (i5 == 2) {
            return this.f2488z ? 6 : 4;
        }
        if (i5 == 3 || i5 == 5) {
            return 6;
        }
        throw new IllegalArgumentException("Unrecognized stage: " + androidx.activity.result.a.p(i3));
    }

    public final void j(String str, long j3, String str2) {
        StringBuilder sbA = p.g.a(str, " in ");
        sbA.append(x1.d.a(j3));
        sbA.append(", load key: ");
        sbA.append(this.f2480p);
        sbA.append(str2 != null ? androidx.activity.result.a.i(", ", str2) : "");
        sbA.append(", thread: ");
        sbA.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbA.toString());
    }

    public final void k() {
        boolean zA;
        o();
        p pVar = new p("Failed to load resource", new ArrayList(this.g));
        l lVar = (l) this.f2484u;
        lVar.f2531w = pVar;
        l.D.obtainMessage(2, lVar).sendToTarget();
        e eVar = this.l;
        synchronized (eVar) {
            eVar.c = true;
            zA = eVar.a(false);
        }
        if (zA) {
            l();
        }
    }

    public final void l() {
        e eVar = this.l;
        synchronized (eVar) {
            eVar.f2494b = false;
            eVar.f2493a = false;
            eVar.c = false;
        }
        c<?> cVar = this.f2477k;
        cVar.f2491a = null;
        cVar.f2492b = null;
        cVar.c = null;
        g<R> gVar = this.f2473f;
        gVar.c = null;
        gVar.f2461d = null;
        gVar.f2469n = null;
        gVar.g = null;
        gVar.f2467k = null;
        gVar.f2465i = null;
        gVar.o = null;
        gVar.f2466j = null;
        gVar.f2470p = null;
        gVar.f2459a.clear();
        gVar.l = false;
        gVar.f2460b.clear();
        gVar.f2468m = false;
        this.H = false;
        this.f2478m = null;
        this.f2479n = null;
        this.t = null;
        this.o = null;
        this.f2480p = null;
        this.f2484u = null;
        this.f2485w = 0;
        this.G = null;
        this.A = null;
        this.B = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.f2487y = 0L;
        this.I = false;
        this.g.clear();
        this.f2476j.a(this);
    }

    public final void m() {
        this.A = Thread.currentThread();
        int i3 = x1.d.f4304b;
        this.f2487y = SystemClock.elapsedRealtimeNanos();
        boolean zA = false;
        while (!this.I && this.G != null && !(zA = this.G.a())) {
            this.f2485w = i(this.f2485w);
            this.G = h();
            if (this.f2485w == 4) {
                this.f2486x = 2;
                ((l) this.f2484u).c(this);
                return;
            }
        }
        if ((this.f2485w == 6 || this.I) && !zA) {
            k();
        }
    }

    public final void n() {
        int iB = p.g.b(this.f2486x);
        if (iB == 0) {
            this.f2485w = i(1);
            this.G = h();
        } else if (iB != 1) {
            if (iB == 2) {
                f();
                return;
            } else {
                StringBuilder sbL = androidx.activity.result.a.l("Unrecognized run reason: ");
                sbL.append(androidx.activity.result.a.o(this.f2486x));
                throw new IllegalStateException(sbL.toString());
            }
        }
        m();
    }

    public final void o() {
        this.f2474h.a();
        if (this.H) {
            throw new IllegalStateException("Already notified");
        }
        this.H = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i3 = c0.b.f1718a;
        Trace.beginSection("DecodeJob#run");
        b1.c<?> cVar = this.F;
        try {
        } catch (Throwable th) {
            try {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.I + ", stage: " + androidx.activity.result.a.p(this.f2485w), th);
                }
                if (this.f2485w != 5) {
                    this.g.add(th);
                    k();
                }
                if (!this.I) {
                    throw th;
                }
                if (cVar != null) {
                }
            } catch (Throwable th2) {
                if (cVar != null) {
                    cVar.b();
                }
                Trace.endSection();
                throw th2;
            }
        }
        if (this.I) {
            k();
            if (cVar != null) {
                cVar.b();
            }
            Trace.endSection();
            return;
        }
        n();
        if (cVar != null) {
            cVar.b();
        }
        Trace.endSection();
    }
}
