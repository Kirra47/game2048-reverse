package n3;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<E> implements Collection<E>, t3.a {

    /* JADX INFO: renamed from: n3.a$a, reason: collision with other inner class name */
    public static final class C0072a extends s3.c implements r3.b<E, CharSequence> {
        public C0072a() {
            super(1);
        }

        @Override // r3.b
        public CharSequence m(Object obj) {
            return obj == a.this ? "(this Collection)" : String.valueOf(obj);
        }
    }

    public abstract int a();

    @Override // java.util.Collection
    public boolean add(E e5) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        Iterator<E> it = ((b) this).iterator();
        while (it.hasNext()) {
            if (s.d.q(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        s.d.z(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return a() == 0;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return v2.e.W(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        s.d.z(tArr, "array");
        return (T[]) v2.e.X(this, tArr);
    }

    public String toString() {
        C0072a c0072a = new C0072a();
        StringBuilder sb = new StringBuilder();
        h.p0(this, sb, ", ", "[", "]", -1, "...", c0072a);
        String string = sb.toString();
        s.d.y(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }
}
