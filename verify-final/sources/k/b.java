package k;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c<K, V> f3299f;
    public c<K, V> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakHashMap<f<K, V>, Boolean> f3300h = new WeakHashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3301i = 0;

    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // k.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f3304i;
        }

        @Override // k.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f3303h;
        }
    }

    /* JADX INFO: renamed from: k.b$b, reason: collision with other inner class name */
    public static class C0063b<K, V> extends e<K, V> {
        public C0063b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // k.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f3303h;
        }

        @Override // k.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f3304i;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final K f3302f;
        public final V g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c<K, V> f3303h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public c<K, V> f3304i;

        public c(K k5, V v) {
            this.f3302f = k5;
            this.g = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f3302f.equals(cVar.f3302f) && this.g.equals(cVar.g);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f3302f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f3302f.hashCode() ^ this.g.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f3302f + "=" + this.g;
        }
    }

    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c<K, V> f3305f;
        public boolean g = true;

        public d() {
        }

        @Override // k.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f3305f;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f3304i;
                this.f3305f = cVar3;
                this.g = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.g) {
                return b.this.f3299f != null;
            }
            c<K, V> cVar = this.f3305f;
            return (cVar == null || cVar.f3303h == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar;
            if (this.g) {
                this.g = false;
                cVar = b.this.f3299f;
            } else {
                c<K, V> cVar2 = this.f3305f;
                cVar = cVar2 != null ? cVar2.f3303h : null;
            }
            this.f3305f = cVar;
            return cVar;
        }
    }

    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c<K, V> f3307f;
        public c<K, V> g;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f3307f = cVar2;
            this.g = cVar;
        }

        @Override // k.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVarC = null;
            if (this.f3307f == cVar && cVar == this.g) {
                this.g = null;
                this.f3307f = null;
            }
            c<K, V> cVar2 = this.f3307f;
            if (cVar2 == cVar) {
                this.f3307f = b(cVar2);
            }
            c<K, V> cVar3 = this.g;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f3307f;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarC = c(cVar3);
                }
                this.g = cVarC;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.g != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar = this.g;
            c<K, V> cVar2 = this.f3307f;
            this.g = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
            return cVar;
        }
    }

    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public c<K, V> a(K k5) {
        c<K, V> cVar = this.f3299f;
        while (cVar != null && !cVar.f3302f.equals(k5)) {
            cVar = cVar.f3303h;
        }
        return cVar;
    }

    public b<K, V>.d b() {
        b<K, V>.d dVar = new d();
        this.f3300h.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public c<K, V> c(K k5, V v) {
        c<K, V> cVar = new c<>(k5, v);
        this.f3301i++;
        c<K, V> cVar2 = this.g;
        if (cVar2 == null) {
            this.f3299f = cVar;
        } else {
            cVar2.f3303h = cVar;
            cVar.f3304i = cVar2;
        }
        this.g = cVar;
        return cVar;
    }

    public V d(K k5, V v) {
        c<K, V> cVarA = a(k5);
        if (cVarA != null) {
            return cVarA.g;
        }
        c(k5, v);
        return null;
    }

    public V e(K k5) {
        c<K, V> cVarA = a(k5);
        if (cVarA == null) {
            return null;
        }
        this.f3301i--;
        if (!this.f3300h.isEmpty()) {
            Iterator<f<K, V>> it = this.f3300h.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarA);
            }
        }
        c<K, V> cVar = cVarA.f3304i;
        c<K, V> cVar2 = cVarA.f3303h;
        if (cVar != null) {
            cVar.f3303h = cVar2;
        } else {
            this.f3299f = cVar2;
        }
        c<K, V> cVar3 = cVarA.f3303h;
        if (cVar3 != null) {
            cVar3.f3304i = cVar;
        } else {
            this.g = cVar;
        }
        cVarA.f3303h = null;
        cVarA.f3304i = null;
        return cVarA.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
    
        if (((k.b.e) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f3301i != bVar.f3301i) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                break;
            }
        }
        return false;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f3299f, this.g);
        this.f3300h.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sbL.append("]");
                return sbL.toString();
            }
            sbL.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sbL.append(", ");
            }
        }
    }
}
