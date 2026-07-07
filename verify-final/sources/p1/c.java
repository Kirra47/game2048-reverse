package p1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a<?, ?>> f3582a = new ArrayList();

    public static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<Z> f3583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f3584b;
        public final b<Z, R> c;

        public a(Class<Z> cls, Class<R> cls2, b<Z, R> bVar) {
            this.f3583a = cls;
            this.f3584b = cls2;
            this.c = bVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f3583a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f3584b);
        }
    }

    public synchronized <Z, R> List<Class<R>> a(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator<a<?, ?>> it = this.f3582a.iterator();
        while (it.hasNext()) {
            if (it.next().a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }
}
