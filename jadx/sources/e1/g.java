package e1;

import e1.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g<K extends k, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<K, V> f2620a = new a<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<K, a<K, V>> f2621b = new HashMap();

    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f2622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<V> f2623b;
        public a<K, V> c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a<K, V> f2624d;

        public a() {
            this(null);
        }

        public a(K k5) {
            this.f2624d = this;
            this.c = this;
            this.f2622a = k5;
        }

        public V a() {
            List<V> list = this.f2623b;
            int size = list != null ? list.size() : 0;
            if (size > 0) {
                return this.f2623b.remove(size - 1);
            }
            return null;
        }
    }

    public V a(K k5) {
        a<K, V> aVar = this.f2621b.get(k5);
        if (aVar == null) {
            aVar = new a<>(k5);
            this.f2621b.put(k5, aVar);
        } else {
            k5.a();
        }
        a<K, V> aVar2 = aVar.f2624d;
        aVar2.c = aVar.c;
        aVar.c.f2624d = aVar2;
        a<K, V> aVar3 = this.f2620a;
        aVar.f2624d = aVar3;
        a<K, V> aVar4 = aVar3.c;
        aVar.c = aVar4;
        aVar4.f2624d = aVar;
        aVar.f2624d.c = aVar;
        return aVar.a();
    }

    public void b(K k5, V v) {
        a<K, V> aVar = this.f2621b.get(k5);
        if (aVar == null) {
            aVar = new a<>(k5);
            a<K, V> aVar2 = aVar.f2624d;
            aVar2.c = aVar.c;
            aVar.c.f2624d = aVar2;
            a<K, V> aVar3 = this.f2620a;
            aVar.f2624d = aVar3.f2624d;
            aVar.c = aVar3;
            aVar3.f2624d = aVar;
            aVar.f2624d.c = aVar;
            this.f2621b.put(k5, aVar);
        } else {
            k5.a();
        }
        if (aVar.f2623b == null) {
            aVar.f2623b = new ArrayList();
        }
        aVar.f2623b.add(v);
    }

    public V c() {
        a aVar = this.f2620a;
        while (true) {
            aVar = aVar.f2624d;
            if (aVar.equals(this.f2620a)) {
                return null;
            }
            V v = (V) aVar.a();
            if (v != null) {
                return v;
            }
            a<K, V> aVar2 = aVar.f2624d;
            aVar2.c = aVar.c;
            aVar.c.f2624d = aVar2;
            this.f2621b.remove(aVar.f2622a);
            ((k) aVar.f2622a).a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z4 = false;
        for (a aVar = this.f2620a.c; !aVar.equals(this.f2620a); aVar = aVar.c) {
            z4 = true;
            sb.append('{');
            sb.append(aVar.f2622a);
            sb.append(':');
            List<V> list = aVar.f2623b;
            sb.append(list != null ? list.size() : 0);
            sb.append("}, ");
        }
        if (z4) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
