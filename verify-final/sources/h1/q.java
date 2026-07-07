package h1;

import h1.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import x0.g;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f3129e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m<Object, Object> f3130f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<b<?, ?>> f3131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f3132b;
    public final Set<b<?, ?>> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0.c<List<Throwable>> f3133d;

    public static class a implements m<Object, Object> {
        @Override // h1.m
        public m.a<Object> a(Object obj, int i3, int i5, a1.j jVar) {
            return null;
        }

        @Override // h1.m
        public boolean b(Object obj) {
            return false;
        }
    }

    public static class b<Model, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Model> f3134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<Data> f3135b;
        public final n<? extends Model, ? extends Data> c;

        public b(Class<Model> cls, Class<Data> cls2, n<? extends Model, ? extends Data> nVar) {
            this.f3134a = cls;
            this.f3135b = cls2;
            this.c = nVar;
        }
    }

    public static class c {
    }

    public q(f0.c<List<Throwable>> cVar) {
        c cVar2 = f3129e;
        this.f3131a = new ArrayList();
        this.c = new HashSet();
        this.f3133d = cVar;
        this.f3132b = cVar2;
    }

    public final <Model, Data> m<Model, Data> a(b<?, ?> bVar) {
        m<Model, Data> mVar = (m<Model, Data>) bVar.c.b(this);
        Objects.requireNonNull(mVar, "Argument must not be null");
        return mVar;
    }

    public synchronized <Model, Data> m<Model, Data> b(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z4 = false;
            for (b<?, ?> bVar : this.f3131a) {
                if (this.c.contains(bVar)) {
                    z4 = true;
                } else if (bVar.f3134a.isAssignableFrom(cls) && bVar.f3135b.isAssignableFrom(cls2)) {
                    this.c.add(bVar);
                    arrayList.add(a(bVar));
                    this.c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                c cVar = this.f3132b;
                f0.c<List<Throwable>> cVar2 = this.f3133d;
                Objects.requireNonNull(cVar);
                return new p(arrayList, cVar2);
            }
            if (arrayList.size() == 1) {
                return (m) arrayList.get(0);
            }
            if (z4) {
                return (m<Model, Data>) f3130f;
            }
            throw new g.c(cls, cls2);
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f3131a) {
            if (!arrayList.contains(bVar.f3135b) && bVar.f3134a.isAssignableFrom(cls)) {
                arrayList.add(bVar.f3135b);
            }
        }
        return arrayList;
    }
}
