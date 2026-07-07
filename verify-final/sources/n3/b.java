package n3;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<E> extends n3.a<E> implements List<E> {

    public class a implements Iterator<E>, t3.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3476f;

        public a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3476f < b.this.a();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            b bVar = b.this;
            int i3 = this.f3476f;
            this.f3476f = i3 + 1;
            return (E) bVar.get(i3);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: n3.b$b, reason: collision with other inner class name */
    public class C0073b extends b<E>.a implements ListIterator<E> {
        public C0073b(int i3) {
            super();
            int iA = b.this.a();
            if (i3 >= 0 && i3 <= iA) {
                this.f3476f = i3;
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i3 + ", size: " + iA);
        }

        @Override // java.util.ListIterator
        public void add(E e5) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f3476f > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f3476f;
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            b bVar = b.this;
            int i3 = this.f3476f - 1;
            this.f3476f = i3;
            return (E) bVar.get(i3);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f3476f - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e5) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final class c<E> extends b<E> implements RandomAccess {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3478f;
        public final b<E> g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f3479h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(b<? extends E> bVar, int i3, int i5) {
            this.g = bVar;
            this.f3479h = i3;
            int iA = bVar.a();
            if (i3 < 0 || i5 > iA) {
                throw new IndexOutOfBoundsException("fromIndex: " + i3 + ", toIndex: " + i5 + ", size: " + iA);
            }
            if (i3 <= i5) {
                this.f3478f = i5 - i3;
                return;
            }
            throw new IllegalArgumentException("fromIndex: " + i3 + " > toIndex: " + i5);
        }

        @Override // n3.a
        public int a() {
            return this.f3478f;
        }

        @Override // n3.b, java.util.List
        public E get(int i3) {
            int i5 = this.f3478f;
            if (i3 >= 0 && i3 < i5) {
                return this.g.get(this.f3479h + i3);
            }
            throw new IndexOutOfBoundsException("index: " + i3 + ", size: " + i5);
        }
    }

    @Override // java.util.List
    public void add(int i3, E e5) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i3, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection collection = (Collection) obj;
        s.d.z(collection, "other");
        if (size() == collection.size()) {
            Iterator<E> it = collection.iterator();
            Iterator<E> it2 = iterator();
            while (it2.hasNext()) {
                if (!s.d.q(it2.next(), it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract E get(int i3);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        Iterator<E> it = iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            E next = it.next();
            iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
        Iterator<E> it = iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (s.d.q(it.next(), obj)) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new a();
    }

    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (s.d.q(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C0073b(0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i3) {
        return new C0073b(i3);
    }

    @Override // java.util.List
    public E remove(int i3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i3, E e5) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i3, int i5) {
        return new c(this, i3, i5);
    }
}
