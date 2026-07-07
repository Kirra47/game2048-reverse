package n;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import n.f;

/* JADX INFO: loaded from: classes.dex */
public final class c<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f3436j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object[] f3437k = new Object[0];
    public static Object[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f3438m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Object[] f3439n;
    public static int o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3440f = f3436j;
    public Object[] g = f3437k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3441h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f<E, E> f3442i;

    public static void b(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (c.class) {
                if (o < 10) {
                    objArr[0] = f3439n;
                    objArr[1] = iArr;
                    for (int i5 = i3 - 1; i5 >= 2; i5--) {
                        objArr[i5] = null;
                    }
                    f3439n = objArr;
                    o++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (c.class) {
                if (f3438m < 10) {
                    objArr[0] = l;
                    objArr[1] = iArr;
                    for (int i6 = i3 - 1; i6 >= 2; i6--) {
                        objArr[i6] = null;
                    }
                    l = objArr;
                    f3438m++;
                }
            }
        }
    }

    public final void a(int i3) {
        if (i3 == 8) {
            synchronized (c.class) {
                Object[] objArr = f3439n;
                if (objArr != null) {
                    this.g = objArr;
                    f3439n = (Object[]) objArr[0];
                    this.f3440f = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    o--;
                    return;
                }
            }
        } else if (i3 == 4) {
            synchronized (c.class) {
                Object[] objArr2 = l;
                if (objArr2 != null) {
                    this.g = objArr2;
                    l = (Object[]) objArr2[0];
                    this.f3440f = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3438m--;
                    return;
                }
            }
        }
        this.f3440f = new int[i3];
        this.g = new Object[i3];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e5) {
        int i3;
        int iC;
        if (e5 == null) {
            iC = d();
            i3 = 0;
        } else {
            int iHashCode = e5.hashCode();
            i3 = iHashCode;
            iC = c(e5, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i5 = ~iC;
        int i6 = this.f3441h;
        int[] iArr = this.f3440f;
        if (i6 >= iArr.length) {
            int i7 = 4;
            if (i6 >= 8) {
                i7 = (i6 >> 1) + i6;
            } else if (i6 >= 4) {
                i7 = 8;
            }
            Object[] objArr = this.g;
            a(i7);
            int[] iArr2 = this.f3440f;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.g, 0, objArr.length);
            }
            b(iArr, objArr, this.f3441h);
        }
        int i8 = this.f3441h;
        if (i5 < i8) {
            int[] iArr3 = this.f3440f;
            int i9 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i9, i8 - i5);
            Object[] objArr2 = this.g;
            System.arraycopy(objArr2, i5, objArr2, i9, this.f3441h - i5);
        }
        this.f3440f[i5] = i3;
        this.g[i5] = e5;
        this.f3441h++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size() + this.f3441h;
        int[] iArr = this.f3440f;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.g;
            a(size);
            int i3 = this.f3441h;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f3440f, 0, i3);
                System.arraycopy(objArr, 0, this.g, 0, this.f3441h);
            }
            b(iArr, objArr, this.f3441h);
        }
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final int c(Object obj, int i3) {
        int i5 = this.f3441h;
        if (i5 == 0) {
            return -1;
        }
        int i6 = v2.e.i(this.f3440f, i5, i3);
        if (i6 < 0 || obj.equals(this.g[i6])) {
            return i6;
        }
        int i7 = i6 + 1;
        while (i7 < i5 && this.f3440f[i7] == i3) {
            if (obj.equals(this.g[i7])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = i6 - 1; i8 >= 0 && this.f3440f[i8] == i3; i8--) {
            if (obj.equals(this.g[i8])) {
                return i8;
            }
        }
        return ~i7;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i3 = this.f3441h;
        if (i3 != 0) {
            b(this.f3440f, this.g, i3);
            this.f3440f = f3436j;
            this.g = f3437k;
            this.f3441h = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int d() {
        int i3 = this.f3441h;
        if (i3 == 0) {
            return -1;
        }
        int i5 = v2.e.i(this.f3440f, i3, 0);
        if (i5 < 0 || this.g[i5] == null) {
            return i5;
        }
        int i6 = i5 + 1;
        while (i6 < i3 && this.f3440f[i6] == 0) {
            if (this.g[i6] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = i5 - 1; i7 >= 0 && this.f3440f[i7] == 0; i7--) {
            if (this.g[i7] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public E e(int i3) {
        Object[] objArr = this.g;
        E e5 = (E) objArr[i3];
        int i5 = this.f3441h;
        if (i5 <= 1) {
            b(this.f3440f, objArr, i5);
            this.f3440f = f3436j;
            this.g = f3437k;
            this.f3441h = 0;
        } else {
            int[] iArr = this.f3440f;
            if (iArr.length <= 8 || i5 >= iArr.length / 3) {
                int i6 = i5 - 1;
                this.f3441h = i6;
                if (i3 < i6) {
                    int i7 = i3 + 1;
                    System.arraycopy(iArr, i7, iArr, i3, i6 - i3);
                    Object[] objArr2 = this.g;
                    System.arraycopy(objArr2, i7, objArr2, i3, this.f3441h - i3);
                }
                this.g[this.f3441h] = null;
            } else {
                a(i5 > 8 ? i5 + (i5 >> 1) : 8);
                this.f3441h--;
                if (i3 > 0) {
                    System.arraycopy(iArr, 0, this.f3440f, 0, i3);
                    System.arraycopy(objArr, 0, this.g, 0, i3);
                }
                int i8 = this.f3441h;
                if (i3 < i8) {
                    int i9 = i3 + 1;
                    System.arraycopy(iArr, i9, this.f3440f, i3, i8 - i3);
                    System.arraycopy(objArr, i9, this.g, i3, this.f3441h - i3);
                }
            }
        }
        return e5;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f3441h != set.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f3441h; i3++) {
                try {
                    if (!set.contains(this.g[i3])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f3440f;
        int i3 = this.f3441h;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 += iArr[i6];
        }
        return i5;
    }

    public int indexOf(Object obj) {
        return obj == null ? d() : c(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f3441h <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        if (this.f3442i == null) {
            this.f3442i = new b(this);
        }
        f<E, E> fVar = this.f3442i;
        if (fVar.f3453b == null) {
            fVar.f3453b = new f.c();
        }
        return fVar.f3453b.iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z4 = false;
        for (int i3 = this.f3441h - 1; i3 >= 0; i3--) {
            if (!collection.contains(this.g[i3])) {
                e(i3);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f3441h;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i3 = this.f3441h;
        Object[] objArr = new Object[i3];
        System.arraycopy(this.g, 0, objArr, 0, i3);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f3441h) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f3441h));
        }
        System.arraycopy(this.g, 0, tArr, 0, this.f3441h);
        int length = tArr.length;
        int i3 = this.f3441h;
        if (length > i3) {
            tArr[i3] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3441h * 14);
        sb.append('{');
        for (int i3 = 0; i3 < this.f3441h; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.g[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
