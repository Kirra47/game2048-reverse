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
    public final List<t1.e> f2519f;
    public final y1.d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0.c<l<?>> f2520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f2521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f2522j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g1.a f2523k;
    public final g1.a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g1.a f2524m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g1.a f2525n;
    public a1.h o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2526p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2527q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2528r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2529s;
    public t<?> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a1.a f2530u;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p f2531w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2532x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List<t1.e> f2533y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public o<?> f2534z;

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
                    if (lVar.f2519f.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (lVar.v) {
                        throw new IllegalStateException("Already have resource");
                    }
                    a aVar = lVar.f2521i;
                    t<?> tVar = lVar.t;
                    boolean z4 = lVar.f2526p;
                    Objects.requireNonNull(aVar);
                    o<?> oVar = new o<>(tVar, z4, true);
                    lVar.f2534z = oVar;
                    lVar.v = true;
                    oVar.b();
                    ((k) lVar.f2522j).c(lVar, lVar.o, lVar.f2534z);
                    int size = lVar.f2519f.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        t1.e eVar = lVar.f2519f.get(i5);
                        List<t1.e> list = lVar.f2533y;
                        if (!(list != null && list.contains(eVar))) {
                            lVar.f2534z.b();
                            eVar.f(lVar.f2534z, lVar.f2530u);
                        }
                    }
                    lVar.f2534z.f();
                }
                lVar.b(false);
            } else if (i3 == 2) {
                lVar.g.a();
                if (!lVar.B) {
                    if (lVar.f2519f.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (lVar.f2532x) {
                        throw new IllegalStateException("Already failed once");
                    }
                    lVar.f2532x = true;
                    ((k) lVar.f2522j).c(lVar, lVar.o, null);
                    for (t1.e eVar2 : lVar.f2519f) {
                        List<t1.e> list2 = lVar.f2533y;
                        if (!(list2 != null && list2.contains(eVar2))) {
                            eVar2.i(lVar.f2531w);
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
                ((k) lVar.f2522j).b(lVar, lVar.o);
                lVar.b(false);
            }
            return true;
        }
    }

    public l(g1.a aVar, g1.a aVar2, g1.a aVar3, g1.a aVar4, m mVar, f0.c<l<?>> cVar) {
        a aVar5 = C;
        this.f2519f = new ArrayList(2);
        this.g = new d.b();
        this.f2523k = aVar;
        this.l = aVar2;
        this.f2524m = aVar3;
        this.f2525n = aVar4;
        this.f2522j = mVar;
        this.f2520h = cVar;
        this.f2521i = aVar5;
    }

    public void a(t1.e eVar) {
        x1.h.a();
        this.g.a();
        if (this.v) {
            eVar.f(this.f2534z, this.f2530u);
        } else if (this.f2532x) {
            eVar.i(this.f2531w);
        } else {
            this.f2519f.add(eVar);
        }
    }

    public final void b(boolean z4) {
        boolean zA;
        x1.h.a();
        this.f2519f.clear();
        this.o = null;
        this.f2534z = null;
        this.t = null;
        List<t1.e> list = this.f2533y;
        if (list != null) {
            list.clear();
        }
        this.f2532x = false;
        this.B = false;
        this.v = false;
        h<R> hVar = this.A;
        h.e eVar = hVar.l;
        synchronized (eVar) {
            eVar.f2493a = true;
            zA = eVar.a(z4);
        }
        if (zA) {
            hVar.l();
        }
        this.A = null;
        this.f2531w = null;
        this.f2530u = null;
        this.f2520h.a(this);
    }

    public void c(h<?> hVar) {
        (this.f2527q ? this.f2524m : this.f2528r ? this.f2525n : this.l).f2983a.execute(hVar);
    }

    @Override // y1.a.d
    public y1.d g() {
        return this.g;
    }
}
