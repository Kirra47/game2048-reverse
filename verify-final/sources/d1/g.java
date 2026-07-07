package d1;

import d1.h;
import d1.k;
import h1.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p1.c;
import s1.a;
import s1.c;
import x0.g;

/* JADX INFO: loaded from: classes.dex */
public final class g<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<m.a<?>> f2459a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a1.h> f2460b = new ArrayList();
    public x0.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2463f;
    public Class<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h.d f2464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a1.j f2465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map<Class<?>, a1.m<?>> f2466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Class<Transcode> f2467k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2468m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a1.h f2469n;
    public x0.f o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j f2470p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2471q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2472r;

    public List<a1.h> a() {
        if (!this.f2468m) {
            this.f2468m = true;
            this.f2460b.clear();
            List<m.a<?>> listC = c();
            int size = listC.size();
            for (int i3 = 0; i3 < size; i3++) {
                m.a<?> aVar = listC.get(i3);
                if (!this.f2460b.contains(aVar.f3116a)) {
                    this.f2460b.add(aVar.f3116a);
                }
                for (int i5 = 0; i5 < aVar.f3117b.size(); i5++) {
                    if (!this.f2460b.contains(aVar.f3117b.get(i5))) {
                        this.f2460b.add(aVar.f3117b.get(i5));
                    }
                }
            }
        }
        return this.f2460b;
    }

    public f1.a b() {
        return ((k.c) this.f2464h).a();
    }

    public List<m.a<?>> c() {
        if (!this.l) {
            this.l = true;
            this.f2459a.clear();
            ArrayList arrayList = (ArrayList) this.c.f4259b.f(this.f2461d);
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                m.a<?> aVarA = ((h1.m) arrayList.get(i3)).a(this.f2461d, this.f2462e, this.f2463f, this.f2465i);
                if (aVarA != null) {
                    this.f2459a.add(aVarA);
                }
            }
        }
        return this.f2459a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public <Data> r<Data, ?, Transcode> d(Class<Data> cls) {
        r<Data, ?, Transcode> rVar;
        ArrayList arrayList;
        p1.b bVar;
        p1.b bVar2;
        x0.g gVar = this.c.f4259b;
        Class<?> cls2 = this.g;
        Class<Transcode> cls3 = this.f2467k;
        s1.b bVar3 = gVar.f4273i;
        x1.g andSet = bVar3.f3850b.getAndSet(null);
        if (andSet == null) {
            andSet = new x1.g();
        }
        andSet.f4308a = cls;
        andSet.f4309b = cls2;
        andSet.c = cls3;
        synchronized (bVar3.f3849a) {
            rVar = (r) bVar3.f3849a.getOrDefault(andSet, null);
        }
        bVar3.f3850b.set(andSet);
        Objects.requireNonNull(gVar.f4273i);
        if (s1.b.c.equals(rVar)) {
            return null;
        }
        if (rVar != null) {
            return rVar;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls4 : (ArrayList) gVar.c.b(cls, cls2)) {
            for (Class<?> cls5 : (ArrayList) gVar.f4271f.a(cls4, cls3)) {
                s1.c cVar = gVar.c;
                synchronized (cVar) {
                    arrayList = new ArrayList();
                    Iterator<String> it = cVar.f3851a.iterator();
                    while (it.hasNext()) {
                        List<c.a<?, ?>> list = cVar.f3852b.get(it.next());
                        if (list != null) {
                            for (c.a<?, ?> aVar : list) {
                                if (aVar.a(cls, cls4)) {
                                    arrayList.add(aVar.c);
                                }
                            }
                        }
                    }
                }
                p1.c cVar2 = gVar.f4271f;
                synchronized (cVar2) {
                    if (!cls5.isAssignableFrom(cls4)) {
                        for (c.a<?, ?> aVar2 : cVar2.f3582a) {
                            if (aVar2.a(cls4, cls5)) {
                                bVar = aVar2.c;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                    }
                    bVar = s.d.f3829j;
                    bVar2 = bVar;
                }
                arrayList2.add(new i(cls, cls4, cls5, arrayList, bVar2, gVar.f4274j));
            }
        }
        r<Data, ?, Transcode> rVar2 = arrayList2.isEmpty() ? null : new r<>(cls, cls2, cls3, arrayList2, gVar.f4274j);
        s1.b bVar4 = gVar.f4273i;
        synchronized (bVar4.f3849a) {
            bVar4.f3849a.put(new x1.g(cls, cls2, cls3), rVar2 != null ? rVar2 : s1.b.c);
        }
        return rVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        r1 = (a1.d<X>) r3.f3848b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <X> a1.d<X> e(X x4) {
        a1.d<X> dVar;
        s1.a aVar = this.c.f4259b.f4268b;
        Class<?> cls = x4.getClass();
        synchronized (aVar) {
            Iterator<a.C0079a<?>> it = aVar.f3846a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    dVar = null;
                    break;
                }
                a.C0079a<?> next = it.next();
                if (next.f3847a.isAssignableFrom(cls)) {
                    break;
                }
            }
        }
        if (dVar != null) {
            return dVar;
        }
        throw new g.e(x4.getClass());
    }

    public <Z> a1.m<Z> f(Class<Z> cls) {
        a1.m<Z> mVar = (a1.m) this.f2466j.get(cls);
        if (mVar == null) {
            Iterator<Map.Entry<Class<?>, a1.m<?>>> it = this.f2466j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, a1.m<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    mVar = (a1.m) next.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.f2466j.isEmpty() || !this.f2471q) {
            return (j1.a) j1.a.f3245b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean g(Class<?> cls) {
        return d(cls) != null;
    }
}
