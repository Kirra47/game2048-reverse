package s3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements Iterator<T>, t3.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3861f;
    public final T[] g;

    public a(T[] tArr) {
        this.g = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f3861f < this.g.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.g;
            int i3 = this.f3861f;
            this.f3861f = i3 + 1;
            return tArr[i3];
        } catch (ArrayIndexOutOfBoundsException e5) {
            this.f3861f--;
            throw new NoSuchElementException(e5.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
