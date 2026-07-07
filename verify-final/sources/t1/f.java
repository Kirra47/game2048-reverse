package t1;

import a1.m;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.widget.y;
import d1.a;
import d1.g;
import d1.h;
import d1.j;
import d1.k;
import d1.l;
import d1.n;
import d1.o;
import d1.p;
import d1.t;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import x1.h;
import y1.a;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public final class f<R> implements t1.a, u1.e, e, a.d {
    public static final f0.c<f<?>> F = y1.a.a(150, new a());
    public static final boolean G = Log.isLoggable("Request", 2);
    public Drawable A;
    public Drawable B;
    public Drawable C;
    public int D;
    public int E;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3965f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y1.d f3966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c<R> f3967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f3968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f3969k;
    public x0.e l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f3970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Class<R> f3971n;
    public d o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3972p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3973q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public x0.f f3974r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u1.f<R> f3975s;
    public c<R> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public k f3976u;
    public v1.c<? super R> v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public t<R> f3977w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public k.d f3978x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f3979y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3980z;

    public class a implements a.b<f<?>> {
        @Override // y1.a.b
        public f<?> a() {
            return new f<>();
        }
    }

    public f() {
        this.g = G ? String.valueOf(hashCode()) : null;
        this.f3966h = new d.b();
    }

    @Override // t1.a
    public void a() {
        j();
        this.f3969k = null;
        this.l = null;
        this.f3970m = null;
        this.f3971n = null;
        this.o = null;
        this.f3972p = -1;
        this.f3973q = -1;
        this.f3975s = null;
        this.t = null;
        this.f3967i = null;
        this.f3968j = null;
        this.v = null;
        this.f3978x = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = -1;
        this.E = -1;
        ((a.c) F).a(this);
    }

    @Override // t1.a
    public boolean b() {
        int i3 = this.f3980z;
        return i3 == 6 || i3 == 7;
    }

    @Override // t1.a
    public void c() {
        clear();
        this.f3980z = 8;
    }

    @Override // t1.a
    public void clear() {
        h.a();
        j();
        this.f3966h.a();
        if (this.f3980z == 7) {
            return;
        }
        j();
        this.f3966h.a();
        this.f3975s.b(this);
        this.f3980z = 6;
        k.d dVar = this.f3978x;
        boolean z4 = true;
        if (dVar != null) {
            l<?> lVar = dVar.f2517a;
            e eVar = dVar.f2518b;
            Objects.requireNonNull(lVar);
            h.a();
            lVar.g.a();
            if (lVar.v || lVar.f2532x) {
                if (lVar.f2533y == null) {
                    lVar.f2533y = new ArrayList(2);
                }
                if (!lVar.f2533y.contains(eVar)) {
                    lVar.f2533y.add(eVar);
                }
            } else {
                lVar.f2519f.remove(eVar);
                if (lVar.f2519f.isEmpty() && !lVar.f2532x && !lVar.v && !lVar.B) {
                    lVar.B = true;
                    d1.h<?> hVar = lVar.A;
                    hVar.I = true;
                    d1.f fVar = hVar.G;
                    if (fVar != null) {
                        fVar.cancel();
                    }
                    ((k) lVar.f2522j).b(lVar, lVar.o);
                }
            }
            this.f3978x = null;
        }
        t<R> tVar = this.f3977w;
        if (tVar != null) {
            r(tVar);
        }
        b bVar = this.f3968j;
        if (bVar != null && !bVar.b(this)) {
            z4 = false;
        }
        if (z4) {
            this.f3975s.i(l());
        }
        this.f3980z = 7;
    }

    @Override // t1.a
    public void d() {
        j();
        this.f3966h.a();
        int i3 = x1.d.f4304b;
        this.f3979y = SystemClock.elapsedRealtimeNanos();
        if (this.f3970m == null) {
            if (h.i(this.f3972p, this.f3973q)) {
                this.D = this.f3972p;
                this.E = this.f3973q;
            }
            q(new p("Received null model"), k() == null ? 5 : 3);
            return;
        }
        int i5 = this.f3980z;
        if (i5 == 2) {
            throw new IllegalArgumentException("Cannot restart a running request");
        }
        if (i5 == 4) {
            f(this.f3977w, a1.a.MEMORY_CACHE);
            return;
        }
        this.f3980z = 3;
        if (h.i(this.f3972p, this.f3973q)) {
            h(this.f3972p, this.f3973q);
        } else {
            this.f3975s.h(this);
        }
        int i6 = this.f3980z;
        if (i6 == 2 || i6 == 3) {
            b bVar = this.f3968j;
            if (bVar == null || bVar.a(this)) {
                this.f3975s.d(l());
            }
        }
        if (G) {
            StringBuilder sbL = androidx.activity.result.a.l("finished run method in ");
            sbL.append(x1.d.a(this.f3979y));
            p(sbL.toString());
        }
    }

    @Override // t1.a
    public boolean e() {
        return this.f3980z == 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:26:0x00b9, B:28:0x00bd, B:30:0x00ca, B:32:0x00ce, B:34:0x00db), top: B:52:0x00b9 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // t1.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(t<?> tVar, a1.a aVar) {
        this.f3966h.a();
        this.f3978x = null;
        if (tVar == 0) {
            StringBuilder sbL = androidx.activity.result.a.l("Expected to receive a Resource<R> with an object of ");
            sbL.append(this.f3971n);
            sbL.append(" inside, but instead got null.");
            q(new p(sbL.toString()), 5);
            return;
        }
        Object objC = tVar.c();
        if (objC == null || !this.f3971n.isAssignableFrom(objC.getClass())) {
            r(tVar);
            StringBuilder sbL2 = androidx.activity.result.a.l("Expected to receive an object of ");
            sbL2.append(this.f3971n);
            sbL2.append(" but instead got ");
            sbL2.append(objC != null ? objC.getClass() : "");
            sbL2.append("{");
            sbL2.append(objC);
            sbL2.append("} inside Resource{");
            sbL2.append(tVar);
            sbL2.append("}.");
            sbL2.append(objC == null ? " To indicate failure return a null Resource object, rather than a Resource object containing null data." : "");
            q(new p(sbL2.toString()), 5);
            return;
        }
        b bVar = this.f3968j;
        if (!(bVar == null || bVar.c(this))) {
            r(tVar);
            this.f3980z = 4;
            return;
        }
        boolean zN = n();
        this.f3980z = 4;
        this.f3977w = tVar;
        if (this.l.g <= 3) {
            StringBuilder sbL3 = androidx.activity.result.a.l("Finished loading ");
            sbL3.append(objC.getClass().getSimpleName());
            sbL3.append(" from ");
            sbL3.append(aVar);
            sbL3.append(" for ");
            sbL3.append(this.f3970m);
            sbL3.append(" with size [");
            sbL3.append(this.D);
            sbL3.append("x");
            sbL3.append(this.E);
            sbL3.append("] in ");
            sbL3.append(x1.d.a(this.f3979y));
            sbL3.append(" ms");
            Log.d("Glide", sbL3.toString());
        }
        this.f3965f = true;
        try {
            c<R> cVar = this.t;
            if (cVar != null) {
                if (!cVar.a((R) objC, this.f3970m, this.f3975s, aVar, zN)) {
                    c<R> cVar2 = this.f3967i;
                    if (cVar2 == 0 || !cVar2.a(objC, this.f3970m, this.f3975s, aVar, zN)) {
                        Objects.requireNonNull(this.v);
                        this.f3975s.a(objC, v1.a.f4093a);
                    }
                }
            }
            this.f3965f = false;
            b bVar2 = this.f3968j;
            if (bVar2 != null) {
                bVar2.f(this);
            }
        } catch (Throwable th) {
            this.f3965f = false;
            throw th;
        }
    }

    @Override // y1.a.d
    public y1.d g() {
        return this.f3966h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u1.e
    public void h(int i3, int i5) {
        n nVar;
        o<?> oVar;
        f fVar;
        Object objRemove;
        a1.h hVar;
        int i6;
        o<?> oVar2;
        int i7;
        k.d dVar;
        String str;
        int iRound = i3;
        this.f3966h.a();
        boolean z4 = G;
        if (z4) {
            StringBuilder sbL = androidx.activity.result.a.l("Got onSizeReady in ");
            sbL.append(x1.d.a(this.f3979y));
            p(sbL.toString());
        }
        if (this.f3980z != 3) {
            return;
        }
        this.f3980z = 2;
        float f5 = this.o.g;
        if (iRound != Integer.MIN_VALUE) {
            iRound = Math.round(iRound * f5);
        }
        this.D = iRound;
        this.E = i5 == Integer.MIN_VALUE ? i5 : Math.round(f5 * i5);
        if (z4) {
            StringBuilder sbL2 = androidx.activity.result.a.l("finished setup for calling load in ");
            sbL2.append(x1.d.a(this.f3979y));
            p(sbL2.toString());
        }
        k kVar = this.f3976u;
        x0.e eVar = this.l;
        Object obj = this.f3970m;
        d dVar2 = this.o;
        a1.h hVar2 = dVar2.f3957q;
        int i8 = this.D;
        int i9 = this.E;
        Class<?> cls = dVar2.f3962x;
        Class<R> cls2 = this.f3971n;
        x0.f fVar2 = this.f3974r;
        j jVar = dVar2.f3950h;
        Map<Class<?>, m<?>> map = dVar2.f3961w;
        boolean z5 = dVar2.f3958r;
        boolean z6 = dVar2.D;
        a1.j jVar2 = dVar2.v;
        boolean z7 = dVar2.f3955n;
        boolean z8 = dVar2.B;
        boolean z9 = dVar2.E;
        boolean z10 = dVar2.C;
        Objects.requireNonNull(kVar);
        a1.a aVar = a1.a.MEMORY_CACHE;
        h.a();
        int i10 = x1.d.f4304b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        Objects.requireNonNull(kVar.f2502b);
        n nVar2 = new n(obj, hVar2, i8, i9, map, cls, cls2, jVar2);
        if (z7) {
            d1.a aVar2 = kVar.g;
            nVar = nVar2;
            a.b bVar = aVar2.c.get(nVar);
            if (bVar == null) {
                oVar = null;
            } else {
                o<?> oVar3 = bVar.get();
                if (oVar3 == null) {
                    aVar2.b(bVar);
                }
                oVar = oVar3;
            }
            if (oVar != null) {
                oVar.b();
            }
        } else {
            oVar = null;
            nVar = nVar2;
        }
        if (oVar != null) {
            fVar = this;
            fVar.f(oVar, aVar);
            if (Log.isLoggable("Engine", 2)) {
                str = "Loaded resource from active resources";
                k.a(str, jElapsedRealtimeNanos, nVar);
            }
            dVar = null;
            i7 = 2;
        } else {
            fVar = this;
            if (z7) {
                f1.h hVar3 = (f1.h) kVar.c;
                synchronized (hVar3) {
                    objRemove = hVar3.f4305a.remove(nVar);
                    if (objRemove != null) {
                        hVar = hVar2;
                        i6 = i8;
                        hVar3.c -= (long) hVar3.b(objRemove);
                    } else {
                        hVar = hVar2;
                        i6 = i8;
                    }
                }
                t tVar = (t) objRemove;
                oVar2 = tVar == null ? null : tVar instanceof o ? (o) tVar : new o<>(tVar, true, true);
                if (oVar2 != null) {
                    oVar2.b();
                    kVar.g.a(nVar, oVar2);
                }
            } else {
                oVar2 = null;
                hVar = hVar2;
                i6 = i8;
            }
            if (oVar2 != null) {
                fVar.f(oVar2, aVar);
                if (Log.isLoggable("Engine", 2)) {
                    str = "Loaded resource from cache";
                    k.a(str, jElapsedRealtimeNanos, nVar);
                }
                dVar = null;
                i7 = 2;
            } else {
                l lVar = (l) kVar.f2501a.a(z10).get(nVar);
                if (lVar != null) {
                    lVar.a(fVar);
                    if (Log.isLoggable("Engine", 2)) {
                        k.a("Added to existing load", jElapsedRealtimeNanos, nVar);
                    }
                    dVar = new k.d(fVar, lVar);
                    i7 = 2;
                } else {
                    l<?> lVarB = kVar.f2503d.f2513f.b();
                    Objects.requireNonNull(lVarB, "Argument must not be null");
                    lVarB.o = nVar;
                    lVarB.f2526p = z7;
                    lVarB.f2527q = z8;
                    lVarB.f2528r = z9;
                    lVarB.f2529s = z10;
                    k.a aVar3 = kVar.f2505f;
                    d1.h<R> hVar4 = (d1.h) aVar3.f2507b.b();
                    Objects.requireNonNull(hVar4, "Argument must not be null");
                    int i11 = aVar3.c;
                    aVar3.c = i11 + 1;
                    g<R> gVar = hVar4.f2473f;
                    h.d dVar3 = hVar4.f2475i;
                    gVar.c = eVar;
                    gVar.f2461d = obj;
                    a1.h hVar5 = hVar;
                    gVar.f2469n = hVar5;
                    int i12 = i6;
                    gVar.f2462e = i12;
                    gVar.f2463f = i9;
                    gVar.f2470p = jVar;
                    gVar.g = cls;
                    gVar.f2464h = dVar3;
                    gVar.f2467k = cls2;
                    gVar.o = fVar2;
                    gVar.f2465i = jVar2;
                    gVar.f2466j = map;
                    gVar.f2471q = z5;
                    gVar.f2472r = z6;
                    hVar4.f2478m = eVar;
                    hVar4.f2479n = hVar5;
                    hVar4.o = fVar2;
                    hVar4.f2480p = nVar;
                    hVar4.f2481q = i12;
                    hVar4.f2482r = i9;
                    hVar4.f2483s = jVar;
                    hVar4.f2488z = z10;
                    hVar4.t = jVar2;
                    hVar4.f2484u = lVarB;
                    hVar4.v = i11;
                    hVar4.f2486x = 1;
                    y yVar = kVar.f2501a;
                    Objects.requireNonNull(yVar);
                    yVar.a(lVarB.f2529s).put(nVar, lVarB);
                    lVarB.a(fVar);
                    lVarB.A = hVar4;
                    int i13 = hVar4.i(1);
                    (i13 == 2 || i13 == 3 ? lVarB.f2523k : lVarB.f2527q ? lVarB.f2524m : lVarB.f2528r ? lVarB.f2525n : lVarB.l).f2983a.execute(hVar4);
                    i7 = 2;
                    if (Log.isLoggable("Engine", 2)) {
                        k.a("Started new load", jElapsedRealtimeNanos, nVar);
                    }
                    dVar = new k.d(fVar, lVarB);
                }
            }
        }
        fVar.f3978x = dVar;
        if (fVar.f3980z != i7) {
            fVar.f3978x = null;
        }
        if (z4) {
            StringBuilder sbL3 = androidx.activity.result.a.l("finished onSizeReady in ");
            sbL3.append(x1.d.a(fVar.f3979y));
            fVar.p(sbL3.toString());
        }
    }

    @Override // t1.e
    public void i(p pVar) {
        q(pVar, 5);
    }

    @Override // t1.a
    public boolean isRunning() {
        int i3 = this.f3980z;
        return i3 == 2 || i3 == 3;
    }

    public final void j() {
        if (this.f3965f) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    public final Drawable k() {
        int i3;
        if (this.C == null) {
            d dVar = this.o;
            Drawable drawable = dVar.t;
            this.C = drawable;
            if (drawable == null && (i3 = dVar.f3960u) > 0) {
                this.C = o(i3);
            }
        }
        return this.C;
    }

    public final Drawable l() {
        int i3;
        if (this.B == null) {
            d dVar = this.o;
            Drawable drawable = dVar.l;
            this.B = drawable;
            if (drawable == null && (i3 = dVar.f3954m) > 0) {
                this.B = o(i3);
            }
        }
        return this.B;
    }

    public boolean m(t1.a aVar) {
        if (!(aVar instanceof f)) {
            return false;
        }
        f fVar = (f) aVar;
        if (this.f3972p != fVar.f3972p || this.f3973q != fVar.f3973q) {
            return false;
        }
        Object obj = this.f3970m;
        Object obj2 = fVar.f3970m;
        char[] cArr = x1.h.f4310a;
        if (!(obj == null ? obj2 == null : obj instanceof h1.k ? ((h1.k) obj).a(obj2) : obj.equals(obj2)) || !this.f3971n.equals(fVar.f3971n) || !this.o.equals(fVar.o) || this.f3974r != fVar.f3974r) {
            return false;
        }
        c<R> cVar = this.t;
        c<R> cVar2 = fVar.t;
        if (cVar != null) {
            if (cVar2 == null) {
                return false;
            }
        } else if (cVar2 != null) {
            return false;
        }
        return true;
    }

    public final boolean n() {
        b bVar = this.f3968j;
        return bVar == null || !bVar.d();
    }

    public final Drawable o(int i3) {
        Resources.Theme theme = this.o.f3964z;
        if (theme == null) {
            theme = this.f3969k.getTheme();
        }
        return m1.a.a(this.l, i3, theme);
    }

    public final void p(String str) {
        StringBuilder sbA = p.g.a(str, " this: ");
        sbA.append(this.g);
        Log.v("Request", sbA.toString());
    }

    public final void q(p pVar, int i3) {
        c<R> cVar;
        this.f3966h.a();
        int i5 = this.l.g;
        if (i5 <= i3) {
            StringBuilder sbL = androidx.activity.result.a.l("Load failed for ");
            sbL.append(this.f3970m);
            sbL.append(" with size [");
            sbL.append(this.D);
            sbL.append("x");
            sbL.append(this.E);
            sbL.append("]");
            Log.w("Glide", sbL.toString(), pVar);
            if (i5 <= 4) {
                Objects.requireNonNull(pVar);
                ArrayList arrayList = new ArrayList();
                pVar.a(pVar, arrayList);
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    StringBuilder sbL2 = androidx.activity.result.a.l("Root cause (");
                    int i7 = i6 + 1;
                    sbL2.append(i7);
                    sbL2.append(" of ");
                    sbL2.append(size);
                    sbL2.append(")");
                    Log.i("Glide", sbL2.toString(), (Throwable) arrayList.get(i6));
                    i6 = i7;
                }
            }
        }
        this.f3978x = null;
        this.f3980z = 5;
        this.f3965f = true;
        try {
            c<R> cVar2 = this.t;
            if ((cVar2 == null || !cVar2.b(pVar, this.f3970m, this.f3975s, n())) && ((cVar = this.f3967i) == null || !cVar.b(pVar, this.f3970m, this.f3975s, n()))) {
                s();
            }
            this.f3965f = false;
            b bVar = this.f3968j;
            if (bVar != null) {
                bVar.e(this);
            }
        } catch (Throwable th) {
            this.f3965f = false;
            throw th;
        }
    }

    public final void r(t<?> tVar) {
        Objects.requireNonNull(this.f3976u);
        x1.h.a();
        if (!(tVar instanceof o)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((o) tVar).f();
        this.f3977w = null;
    }

    public final void s() {
        int i3;
        b bVar = this.f3968j;
        if (bVar == null || bVar.a(this)) {
            Drawable drawableK = this.f3970m == null ? k() : null;
            if (drawableK == null) {
                if (this.A == null) {
                    d dVar = this.o;
                    Drawable drawable = dVar.f3952j;
                    this.A = drawable;
                    if (drawable == null && (i3 = dVar.f3953k) > 0) {
                        this.A = o(i3);
                    }
                }
                drawableK = this.A;
            }
            if (drawableK == null) {
                drawableK = l();
            }
            this.f3975s.e(drawableK);
        }
    }
}
