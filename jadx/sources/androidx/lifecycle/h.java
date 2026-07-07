package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.lifecycle.d;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public class h extends d {
    public final WeakReference<g> c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k.a<f, a> f1155a = new k.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1157d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1158e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1159f = false;
    public ArrayList<d.c> g = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d.c f1156b = d.c.INITIALIZED;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1160h = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d.c f1161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f1162b;

        public a(f fVar, d.c cVar) {
            e reflectiveGenericLifecycleObserver;
            Map<Class<?>, Integer> map = j.f1163a;
            boolean z4 = fVar instanceof e;
            boolean z5 = fVar instanceof b;
            if (z4 && z5) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) fVar, (e) fVar);
            } else if (z5) {
                reflectiveGenericLifecycleObserver = new FullLifecycleObserverAdapter((b) fVar, null);
            } else if (z4) {
                reflectiveGenericLifecycleObserver = (e) fVar;
            } else {
                Class<?> cls = fVar.getClass();
                if (j.c(cls) == 2) {
                    List list = (List) ((HashMap) j.f1164b).get(cls);
                    if (list.size() == 1) {
                        reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(j.a((Constructor) list.get(0), fVar));
                    } else {
                        c[] cVarArr = new c[list.size()];
                        for (int i3 = 0; i3 < list.size(); i3++) {
                            cVarArr[i3] = j.a((Constructor) list.get(i3), fVar);
                        }
                        reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(cVarArr);
                    }
                } else {
                    reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(fVar);
                }
            }
            this.f1162b = reflectiveGenericLifecycleObserver;
            this.f1161a = cVar;
        }

        public void a(g gVar, d.b bVar) {
            d.c cVarA = bVar.a();
            this.f1161a = h.e(this.f1161a, cVarA);
            this.f1162b.b(gVar, bVar);
            this.f1161a = cVarA;
        }
    }

    public h(g gVar) {
        this.c = new WeakReference<>(gVar);
    }

    public static d.c e(d.c cVar, d.c cVar2) {
        return (cVar2 == null || cVar2.compareTo(cVar) >= 0) ? cVar : cVar2;
    }

    @Override // androidx.lifecycle.d
    public void a(f fVar) {
        g gVar;
        c("addObserver");
        d.c cVar = this.f1156b;
        d.c cVar2 = d.c.DESTROYED;
        if (cVar != cVar2) {
            cVar2 = d.c.INITIALIZED;
        }
        a aVar = new a(fVar, cVar2);
        if (this.f1155a.d(fVar, aVar) == null && (gVar = this.c.get()) != null) {
            boolean z4 = this.f1157d != 0 || this.f1158e;
            d.c cVarB = b(fVar);
            this.f1157d++;
            while (aVar.f1161a.compareTo(cVarB) < 0 && this.f1155a.f3284j.containsKey(fVar)) {
                this.g.add(aVar.f1161a);
                d.b bVarB = d.b.b(aVar.f1161a);
                if (bVarB == null) {
                    StringBuilder sbL = androidx.activity.result.a.l("no event up from ");
                    sbL.append(aVar.f1161a);
                    throw new IllegalStateException(sbL.toString());
                }
                aVar.a(gVar, bVarB);
                g();
                cVarB = b(fVar);
            }
            if (!z4) {
                h();
            }
            this.f1157d--;
        }
    }

    public final d.c b(f fVar) {
        k.a<f, a> aVar = this.f1155a;
        d.c cVar = null;
        b.c<f, a> cVar2 = aVar.f3284j.containsKey(fVar) ? aVar.f3284j.get(fVar).f3290i : null;
        d.c cVar3 = cVar2 != null ? cVar2.g.f1161a : null;
        if (!this.g.isEmpty()) {
            cVar = this.g.get(r0.size() - 1);
        }
        return e(e(this.f1156b, cVar3), cVar);
    }

    @SuppressLint({"RestrictedApi"})
    public final void c(String str) {
        if (this.f1160h && !j.a.t().m()) {
            throw new IllegalStateException(androidx.activity.result.a.j("Method ", str, " must be called on the main thread"));
        }
    }

    public void d(d.b bVar) {
        c("handleLifecycleEvent");
        f(bVar.a());
    }

    public final void f(d.c cVar) {
        if (this.f1156b == cVar) {
            return;
        }
        this.f1156b = cVar;
        if (this.f1158e || this.f1157d != 0) {
            this.f1159f = true;
            return;
        }
        this.f1158e = true;
        h();
        this.f1158e = false;
    }

    public final void g() {
        this.g.remove(r0.size() - 1);
    }

    public final void h() {
        g gVar = this.c.get();
        if (gVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            k.a<f, a> aVar = this.f1155a;
            boolean z4 = true;
            if (aVar.f3287i != 0) {
                d.c cVar = aVar.f3285f.g.f1161a;
                d.c cVar2 = aVar.g.g.f1161a;
                if (cVar != cVar2 || this.f1156b != cVar2) {
                    z4 = false;
                }
            }
            this.f1159f = false;
            if (z4) {
                return;
            }
            if (this.f1156b.compareTo(aVar.f3285f.g.f1161a) < 0) {
                k.a<f, a> aVar2 = this.f1155a;
                b.C0063b c0063b = new b.C0063b(aVar2.g, aVar2.f3285f);
                aVar2.f3286h.put(c0063b, Boolean.FALSE);
                while (c0063b.hasNext() && !this.f1159f) {
                    Map.Entry entry = (Map.Entry) c0063b.next();
                    a aVar3 = (a) entry.getValue();
                    while (aVar3.f1161a.compareTo(this.f1156b) > 0 && !this.f1159f && this.f1155a.contains((f) entry.getKey())) {
                        int iOrdinal = aVar3.f1161a.ordinal();
                        d.b bVar = iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? null : d.b.ON_PAUSE : d.b.ON_STOP : d.b.ON_DESTROY;
                        if (bVar == null) {
                            StringBuilder sbL = androidx.activity.result.a.l("no event down from ");
                            sbL.append(aVar3.f1161a);
                            throw new IllegalStateException(sbL.toString());
                        }
                        this.g.add(bVar.a());
                        aVar3.a(gVar, bVar);
                        g();
                    }
                }
            }
            b.c<f, a> cVar3 = this.f1155a.g;
            if (!this.f1159f && cVar3 != null && this.f1156b.compareTo(cVar3.g.f1161a) > 0) {
                k.b<f, a>.d dVarB = this.f1155a.b();
                while (dVarB.hasNext() && !this.f1159f) {
                    Map.Entry entry2 = (Map.Entry) dVarB.next();
                    a aVar4 = (a) entry2.getValue();
                    while (aVar4.f1161a.compareTo(this.f1156b) < 0 && !this.f1159f && this.f1155a.contains((f) entry2.getKey())) {
                        this.g.add(aVar4.f1161a);
                        d.b bVarB = d.b.b(aVar4.f1161a);
                        if (bVarB == null) {
                            StringBuilder sbL2 = androidx.activity.result.a.l("no event up from ");
                            sbL2.append(aVar4.f1161a);
                            throw new IllegalStateException(sbL2.toString());
                        }
                        aVar4.a(gVar, bVarB);
                        g();
                    }
                }
            }
        }
    }
}
