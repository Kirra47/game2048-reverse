package n3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements Iterator<Integer>, t3.a {
    public abstract int a();

    @Override // java.util.Iterator
    public Integer next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
