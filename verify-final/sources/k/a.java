package k;

import java.util.HashMap;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap<K, b.c<K, V>> f3298j = new HashMap<>();

    @Override // k.b
    public b.c<K, V> a(K k5) {
        return this.f3298j.get(k5);
    }

    public boolean contains(K k5) {
        return this.f3298j.containsKey(k5);
    }

    @Override // k.b
    public V d(K k5, V v) {
        b.c<K, V> cVar = this.f3298j.get(k5);
        if (cVar != null) {
            return cVar.g;
        }
        this.f3298j.put(k5, c(k5, v));
        return null;
    }

    @Override // k.b
    public V e(K k5) {
        V v = (V) super.e(k5);
        this.f3298j.remove(k5);
        return v;
    }
}
