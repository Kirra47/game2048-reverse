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
    public final d f2461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0.c<h<?>> f2462j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x0.e f2464m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a1.h f2465n;
    public x0.f o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public n f2466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2468r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f2469s;
    public a1.j t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a<R> f2470u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2471w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2472x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f2473y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2474z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g<R> f2459f = new g<>();
    public final List<Throwable> g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y1.d f2460h = new d.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c<?> f2463k = new c<>();
    public final e l = new e();

    public interface a<R> {
    }

    public final class b<Z> implements i.a<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a1.a f2475a;

        public b(a1.a aVar) {
            this.f2475a = aVar;
        }
    }

    public static class c<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a1.h f2477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a1.l<Z> f2478b;
        public s<Z> c;

        public void a(d dVar, a1.j jVar) {
            int i3 = c0.b.f1704a;
            Trace.beginSection("DecodeJob.encode");
            try {
                ((k.c) dVar).a().b(this.f2477a, new d1.e(this.f2478b, this.c, jVar));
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
        public boolean f2479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2480b;
        public boolean c;

        public final boolean a(boolean z4) {
            return (this.c || z4 || this.f2480b) && this.f2479a;
        }
    }

    public h(d dVar, f0.c<h<?>> cVar) {
        this.f2461i = dVar;
        this.f2462j = cVar;
    }

    public final <Data> t<R> a(b1.c<?> cVar, Data data, a1.a aVar) {
        if (data == null) {
            return null;
        }
        try {
            int i3 = x1.d.f4290b;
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
        this.f2472x = 2;
        ((l) this.f2470u).c(this);
    }

    @Override // d1.f.a
    public void c(a1.h hVar, Exception exc, b1.c<?> cVar, a1.a aVar) {
        cVar.b();
        p pVar = new p("Fetching data failed", exc);
        Class<?> clsA = cVar.a();
        pVar.g = hVar;
        pVar.f2535h = aVar;
        pVar.f2536i = clsA;
        this.g.add(pVar);
        if (Thread.currentThread() == this.A) {
            m();
        } else {
            this.f2472x = 2;
            ((l) this.f2470u).c(this);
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
            this.f2472x = 3;
            ((l) this.f2470u).c(this);
            return;
        }
        int i3 = c0.b.f1704a;
        Trace.beginSection("DecodeJob.decodeFromRetrievedData");
        try {
            f();
        } finally {
            Trace.endSection();
        }
    }

    public final <Data> t<R> e(Data data, a1.a aVar) {
        b1.d<Data> dVarB;
        r<Data, ?, R> rVarD = this.f2459f.d(data.getClass());
        a1.j jVar = this.t;
        if (Build.VERSION.SDK_INT >= 26) {
            a1.i<Boolean> iVar = k1.j.f3324i;
            if (jVar.c(iVar) == null && (aVar == a1.a.RESOURCE_DISK_CACHE || this.f2459f.f2458r)) {
                jVar = new a1.j();
                jVar.d(this.t);
                jVar.f37b.put(iVar, Boolean.TRUE);
            }
        }
        a1.j jVar2 = jVar;
        b1.e eVar = this.f2464m.f4245b.f4256e;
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
            return rVarD.a(dVarB, jVar2, this.f2467q, this.f2468r, new b(aVar));
        } finally {
            dVarB.b();
        }
    }

    public final void f() {
        s sVarA;
        boolean zA;
        if (Log.isLoggable("DecodeJob", 2)) {
            long j3 = this.f2473y;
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
            e5.f2535h = aVar;
            e5.f2536i = null;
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
        if (this.f2463k.c != null) {
            sVarB = s.b(sVarA);
            sVarA = sVarB;
        }
        o();
        l lVar = (l) this.f2470u;
        lVar.t = sVarA;
        lVar.f2516u = aVar2;
        l.D.obtainMessage(1, lVar).sendToTarget();
        this.f2471w = 5;
        try {
            c<?> cVar = this.f2463k;
            if (cVar.c != null) {
                cVar.a(this.f2461i, this.t);
            }
            e eVar = this.l;
            synchronized (eVar) {
                eVar.f2480b = true;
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
        return this.f2460h;
    }

    public final f h() {
        int iB = p.g.b(this.f2471w);
        if (iB == 1) {
            return new u(this.f2459f, this);
        }
        if (iB == 2) {
            return new d1.c(this.f2459f, this);
        }
        if (iB == 3) {
            return new x(this.f2459f, this);
        }
        if (iB == 5) {
            return null;
        }
        StringBuilder sbL = androidx.activity.result.a.l("Unrecognized stage: ");
        sbL.append(androidx.activity.result.a.p(this.f2471w));
        throw new IllegalStateException(sbL.toString());
    }

    public final int i(int i3) {
        if (i3 == 0) {
            throw null;
        }
        int i5 = i3 - 1;
        if (i5 == 0) {
            if (this.f2469s.b()) {
                return 2;
            }
            return i(2);
        }
        if (i5 == 1) {
            if (this.f2469s.a()) {
                return 3;
            }
            return i(3);
        }
        if (i5 == 2) {
            return this.f2474z ? 6 : 4;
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
        sbA.append(this.f2466p);
        sbA.append(str2 != null ? androidx.activity.result.a.i(", ", str2) : "");
        sbA.append(", thread: ");
        sbA.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbA.toString());
    }

    public final void k() {
        boolean zA;
        o();
        p pVar = new p("Failed to load resource", new ArrayList(this.g));
        l lVar = (l) this.f2470u;
        lVar.f2517w = pVar;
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
            eVar.f2480b = false;
            eVar.f2479a = false;
            eVar.c = false;
        }
        c<?> cVar = this.f2463k;
        cVar.f2477a = null;
        cVar.f2478b = null;
        cVar.c = null;
        g<R> gVar = this.f2459f;
        gVar.c = null;
        gVar.f2447d = null;
        gVar.f2455n = null;
        gVar.g = null;
        gVar.f2453k = null;
        gVar.f2451i = null;
        gVar.o = null;
        gVar.f2452j = null;
        gVar.f2456p = null;
        gVar.f2445a.clear();
        gVar.l = false;
        gVar.f2446b.clear();
        gVar.f2454m = false;
        this.H = false;
        this.f2464m = null;
        this.f2465n = null;
        this.t = null;
        this.o = null;
        this.f2466p = null;
        this.f2470u = null;
        this.f2471w = 0;
        this.G = null;
        this.A = null;
        this.B = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.f2473y = 0L;
        this.I = false;
        this.g.clear();
        this.f2462j.a(this);
    }

    public final void m() {
        this.A = Thread.currentThread();
        int i3 = x1.d.f4290b;
        this.f2473y = SystemClock.elapsedRealtimeNanos();
        boolean zA = false;
        while (!this.I && this.G != null && !(zA = this.G.a())) {
            this.f2471w = i(this.f2471w);
            this.G = h();
            if (this.f2471w == 4) {
                this.f2472x = 2;
                ((l) this.f2470u).c(this);
                return;
            }
        }
        if ((this.f2471w == 6 || this.I) && !zA) {
            k();
        }
    }

    public final void n() {
        int iB = p.g.b(this.f2472x);
        if (iB == 0) {
            this.f2471w = i(1);
            this.G = h();
        } else if (iB != 1) {
            if (iB == 2) {
                f();
                return;
            } else {
                StringBuilder sbL = androidx.activity.result.a.l("Unrecognized run reason: ");
                sbL.append(androidx.activity.result.a.o(this.f2472x));
                throw new IllegalStateException(sbL.toString());
            }
        }
        m();
    }

    public final void o() {
        this.f2460h.a();
        if (this.H) {
            throw new IllegalStateException("Already notified");
        }
        this.H = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i3 = c0.b.f1704a;
        Trace.beginSection("DecodeJob#run");
        b1.c<?> cVar = this.F;
        try {
        } catch (Throwable th) {
            try {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.I + ", stage: " + androidx.activity.result.a.p(this.f2471w), th);
                }
                if (this.f2471w != 5) {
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
