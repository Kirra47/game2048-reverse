package n;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import n.f.b;
import n.f.c;
import n.f.e;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends g<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f<K, V> f3433m;

    /* JADX INFO: renamed from: n.a$a, reason: collision with other inner class name */
    public class C0071a extends f<K, V> {
        public C0071a() {
        }

        @Override // n.f
        public void a() {
            a.this.clear();
        }

        @Override // n.f
        public Object b(int i3, int i5) {
            return a.this.g[(i3 << 1) + i5];
        }

        @Override // n.f
        public Map<K, V> c() {
            return a.this;
        }

        @Override // n.f
        public int d() {
            return a.this.f3468h;
        }

        @Override // n.f
        public int e(Object obj) {
            return a.this.e(obj);
        }

        @Override // n.f
        public int f(Object obj) {
            return a.this.g(obj);
        }

        @Override // n.f
        public void g(K k5, V v) {
            a.this.put(k5, v);
        }

        @Override // n.f
        public void h(int i3) {
            a.this.j(i3);
        }

        @Override // n.f
        public V i(int i3, V v) {
            int i5 = (i3 << 1) + 1;
            Object[] objArr = a.this.g;
            V v4 = (V) objArr[i5];
            objArr[i5] = v;
            return v4;
        }
    }

    public a() {
    }

    public a(int i3) {
        super(i3);
    }

    public a(g gVar) {
        if (gVar != null) {
            i(gVar);
        }
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        f<K, V> fVarM = m();
        if (fVarM.f3452a == null) {
            fVarM.f3452a = fVarM.new b();
        }
        return fVarM.f3452a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        f<K, V> fVarM = m();
        if (fVarM.f3453b == null) {
            fVarM.f3453b = fVarM.new c();
        }
        return fVarM.f3453b;
    }

    public final f<K, V> m() {
        if (this.f3433m == null) {
            this.f3433m = new C0071a();
        }
        return this.f3433m;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f3468h);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        f<K, V> fVarM = m();
        if (fVarM.c == null) {
            fVarM.c = fVarM.new e();
        }
        return fVarM.c;
    }
}
