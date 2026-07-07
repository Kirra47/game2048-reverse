package h1;

import h1.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f3118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f3119b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<Class<?>, C0057a<?>> f3120a = new HashMap();

        /* JADX INFO: renamed from: h1.o$a$a, reason: collision with other inner class name */
        public static class C0057a<Model> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List<m<Model, ?>> f3121a;

            public C0057a(List<m<Model, ?>> list) {
                this.f3121a = list;
            }
        }
    }

    public o(f0.c<List<Throwable>> cVar) {
        q qVar = new q(cVar);
        this.f3119b = new a();
        this.f3118a = qVar;
    }

    public final <A> List<m<A, ?>> a(Class<A> cls) {
        ArrayList arrayList;
        a.C0057a<?> c0057a = this.f3119b.f3120a.get(cls);
        List<m<?, ?>> list = c0057a == null ? (List<m<A, ?>>) null : c0057a.f3121a;
        if (list == null) {
            q qVar = this.f3118a;
            synchronized (qVar) {
                try {
                    arrayList = new ArrayList();
                    for (q.b<?, ?> bVar : qVar.f3131a) {
                        if (!qVar.c.contains(bVar) && bVar.f3134a.isAssignableFrom(cls)) {
                            qVar.c.add(bVar);
                            m<? extends Object, ? extends Object> mVarB = bVar.c.b(qVar);
                            Objects.requireNonNull(mVarB, "Argument must not be null");
                            arrayList.add(mVarB);
                            qVar.c.remove(bVar);
                        }
                    }
                } catch (Throwable th) {
                    qVar.c.clear();
                    throw th;
                }
            }
            list = (List<m<A, ?>>) Collections.unmodifiableList(arrayList);
            if (this.f3119b.f3120a.put(cls, new a.C0057a<>(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }
        return (List<m<A, ?>>) list;
    }
}
