package s1;

import a1.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f3837a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<a<?, ?>>> f3838b = new HashMap();

    public static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f3839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<R> f3840b;
        public final k<T, R> c;

        public a(Class<T> cls, Class<R> cls2, k<T, R> kVar) {
            this.f3839a = cls;
            this.f3840b = cls2;
            this.c = kVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f3839a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f3840b);
        }
    }

    public final synchronized List<a<?, ?>> a(String str) {
        List<a<?, ?>> arrayList;
        if (!this.f3837a.contains(str)) {
            this.f3837a.add(str);
        }
        arrayList = this.f3838b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f3838b.put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f3837a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f3838b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f3840b);
                    }
                }
            }
        }
        return arrayList;
    }
}
