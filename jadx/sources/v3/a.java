package v3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements c<T>, b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<T> f4180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4181b;

    /* JADX INFO: renamed from: v3.a$a, reason: collision with other inner class name */
    public static final class C0088a implements Iterator<T>, t3.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Iterator<T> f4182f;
        public int g;

        public C0088a(a aVar) {
            this.f4182f = aVar.f4180a.iterator();
            this.g = aVar.f4181b;
        }

        public final void a() {
            while (this.g > 0 && this.f4182f.hasNext()) {
                this.f4182f.next();
                this.g--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f4182f.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            return this.f4182f.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(c<? extends T> cVar, int i3) {
        s.d.z(cVar, "sequence");
        this.f4180a = cVar;
        this.f4181b = i3;
        if (i3 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i3 + '.').toString());
    }

    @Override // v3.b
    public c<T> a(int i3) {
        int i5 = this.f4181b + i3;
        return i5 < 0 ? new a(this, i3) : new a(this.f4180a, i5);
    }

    @Override // v3.c
    public Iterator<T> iterator() {
        return new C0088a(this);
    }
}
