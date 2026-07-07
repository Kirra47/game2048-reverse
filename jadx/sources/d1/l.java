package d1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d1.h;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import y1.a;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public class l<R> implements h.a<R>, a.d {
    public static final a C = new a();
    public static final Handler D = new Handler(Looper.getMainLooper(), new b());
    public h<R> A;
    public volatile boolean B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<t1.e> f2505f;
    public final y1.d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0.c<l<?>> f2506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f2507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f2508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g1.a f2509k;
    public final g1.a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g1.a f2510m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g1.a f2511n;
    public a1.h o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2512p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2513q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2514r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2515s;
    public t<?> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a1.a f2516u;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p f2517w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2518x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List<t1.e> f2519y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public o<?> f2520z;

    public static class a {
    }

    public static class b implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            l<?> lVar = (l) message.obj;
            int i3 = message.what;
            if (i3 == 1) {
                lVar.g.a();
                if (lVar.B) {
                    lVar.t.a();
                } else {
                    if (lVar.f2505f.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (lVar.v) {
                        throw new IllegalStateException("Already have resource");
                    }
                    a aVar = lVar.f2507i;
                    t<?> tVar = lVar.t;
                    boolean z4 = lVar.f2512p;
                    Objects.requireNonNull(aVar);
                    o<?> oVar = new o<>(tVar, z4, true);
                    lVar.f2520z = oVar;
                    lVar.v = true;
                    oVar.b();
                    ((k) lVar.f2508j).c(lVar, lVar.o, lVar.f2520z);
                    int size = lVar.f2505f.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        t1.e eVar = lVar.f2505f.get(i5);
                        List<t1.e> list = lVar.f2519y;
                        if (!(list != null && list.contains(eVar))) {
                            lVar.f2520z.b();
                            eVar.f(lVar.f2520z, lVar.f2516u);
                        }
                    }
                    lVar.f2520z.f();
                }
                lVar.b(false);
            } else if (i3 == 2) {
                lVar.g.a();
                if (!lVar.B) {
                    if (lVar.f2505f.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (lVar.f2518x) {
                        throw new IllegalStateException("Already failed once");
                    }
                    lVar.f2518x = true;
                    ((k) lVar.f2508j).c(lVar, lVar.o, null);
                    for (t1.e eVar2 : lVar.f2505f) {
                        List<t1.e> list2 = lVar.f2519y;
                        if (!(list2 != null && list2.contains(eVar2))) {
                            eVar2.i(lVar.f2517w);
                        }
                    }
                }
                lVar.b(false);
            } else {
                if (i3 != 3) {
                    StringBuilder sbL = androidx.activity.result.a.l("Unrecognized message: ");
                    sbL.append(message.what);
                    throw new IllegalStateException(sbL.toString());
                }
                lVar.g.a();
                if (!lVar.B) {
                    throw new IllegalStateException("Not cancelled");
                }
                ((k) lVar.f2508j).b(lVar, lVar.o);
                lVar.b(false);
            }
            return true;
        }
    }

    public l(g1.a aVar, g1.a aVar2, g1.a aVar3, g1.a aVar4, m mVar, f0.c<l<?>> cVar) {
        a aVar5 = C;
        this.f2505f = new ArrayList(2);
        this.g = new d.b();
        this.f2509k = aVar;
        this.l = aVar2;
        this.f2510m = aVar3;
        this.f2511n = aVar4;
        this.f2508j = mVar;
        this.f2506h = cVar;
        this.f2507i = aVar5;
    }

    public void a(t1.e eVar) {
        x1.h.a();
        this.g.a();
        if (this.v) {
            eVar.f(this.f2520z, this.f2516u);
        } else if (this.f2518x) {
            eVar.i(this.f2517w);
        } else {
            this.f2505f.add(eVar);
        }
    }

    public final void b(boolean z4) {
        boolean zA;
        x1.h.a();
        this.f2505f.clear();
        this.o = null;
        this.f2520z = null;
        this.t = null;
        List<t1.e> list = this.f2519y;
        if (list != null) {
            list.clear();
        }
        this.f2518x = false;
        this.B = false;
        this.v = false;
        h<R> hVar = this.A;
        h.e eVar = hVar.l;
        synchronized (eVar) {
            eVar.f2479a = true;
            zA = eVar.a(z4);
        }
        if (zA) {
            hVar.l();
        }
        this.A = null;
        this.f2517w = null;
        this.f2516u = null;
        this.f2506h.a(this);
    }

    public void c(h<?> hVar) {
        (this.f2513q ? this.f2510m : this.f2514r ? this.f2511n : this.l).f2969a.execute(hVar);
    }

    @Override // y1.a.d
    public y1.d g() {
        return this.g;
    }
}
