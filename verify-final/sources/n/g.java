package n;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g<K, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Object[] f3464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f3465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Object[] f3466k;
    public static int l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3467f;
    public Object[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3468h;

    public g() {
        this.f3467f = v2.e.J;
        this.g = v2.e.L;
        this.f3468h = 0;
    }

    public g(int i3) {
        if (i3 == 0) {
            this.f3467f = v2.e.J;
            this.g = v2.e.L;
        } else {
            a(i3);
        }
        this.f3468h = 0;
    }

    private void a(int i3) {
        if (i3 == 8) {
            synchronized (g.class) {
                Object[] objArr = f3466k;
                if (objArr != null) {
                    this.g = objArr;
                    f3466k = (Object[]) objArr[0];
                    this.f3467f = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    l--;
                    return;
                }
            }
        } else if (i3 == 4) {
            synchronized (g.class) {
                Object[] objArr2 = f3464i;
                if (objArr2 != null) {
                    this.g = objArr2;
                    f3464i = (Object[]) objArr2[0];
                    this.f3467f = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3465j--;
                    return;
                }
            }
        }
        this.f3467f = new int[i3];
        this.g = new Object[i3 << 1];
    }

    public static void c(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (g.class) {
                if (l < 10) {
                    objArr[0] = f3466k;
                    objArr[1] = iArr;
                    for (int i5 = (i3 << 1) - 1; i5 >= 2; i5--) {
                        objArr[i5] = null;
                    }
                    f3466k = objArr;
                    l++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (g.class) {
                if (f3465j < 10) {
                    objArr[0] = f3464i;
                    objArr[1] = iArr;
                    for (int i6 = (i3 << 1) - 1; i6 >= 2; i6--) {
                        objArr[i6] = null;
                    }
                    f3464i = objArr;
                    f3465j++;
                }
            }
        }
    }

    public void b(int i3) {
        int i5 = this.f3468h;
        int[] iArr = this.f3467f;
        if (iArr.length < i3) {
            Object[] objArr = this.g;
            a(i3);
            if (this.f3468h > 0) {
                System.arraycopy(iArr, 0, this.f3467f, 0, i5);
                System.arraycopy(objArr, 0, this.g, 0, i5 << 1);
            }
            c(iArr, objArr, i5);
        }
        if (this.f3468h != i5) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i3 = this.f3468h;
        if (i3 > 0) {
            int[] iArr = this.f3467f;
            Object[] objArr = this.g;
            this.f3467f = v2.e.J;
            this.g = v2.e.L;
            this.f3468h = 0;
            c(iArr, objArr, i3);
        }
        if (this.f3468h > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    public int d(Object obj, int i3) {
        int i5 = this.f3468h;
        if (i5 == 0) {
            return -1;
        }
        try {
            int i6 = v2.e.i(this.f3467f, i5, i3);
            if (i6 < 0 || obj.equals(this.g[i6 << 1])) {
                return i6;
            }
            int i7 = i6 + 1;
            while (i7 < i5 && this.f3467f[i7] == i3) {
                if (obj.equals(this.g[i7 << 1])) {
                    return i7;
                }
                i7++;
            }
            for (int i8 = i6 - 1; i8 >= 0 && this.f3467f[i8] == i3; i8--) {
                if (obj.equals(this.g[i8 << 1])) {
                    return i8;
                }
            }
            return ~i7;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public int e(Object obj) {
        return obj == null ? f() : d(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f3468h != gVar.f3468h) {
                return false;
            }
            for (int i3 = 0; i3 < this.f3468h; i3++) {
                try {
                    K kH = h(i3);
                    V vL = l(i3);
                    Object obj2 = gVar.get(kH);
                    if (vL == null) {
                        if (obj2 != null || !gVar.containsKey(kH)) {
                            return false;
                        }
                    } else if (!vL.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f3468h != map.size()) {
                return false;
            }
            for (int i5 = 0; i5 < this.f3468h; i5++) {
                try {
                    K kH2 = h(i5);
                    V vL2 = l(i5);
                    Object obj3 = map.get(kH2);
                    if (vL2 == null) {
                        if (obj3 != null || !map.containsKey(kH2)) {
                            return false;
                        }
                    } else if (!vL2.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f() {
        int i3 = this.f3468h;
        if (i3 == 0) {
            return -1;
        }
        try {
            int i5 = v2.e.i(this.f3467f, i3, 0);
            if (i5 < 0 || this.g[i5 << 1] == null) {
                return i5;
            }
            int i6 = i5 + 1;
            while (i6 < i3 && this.f3467f[i6] == 0) {
                if (this.g[i6 << 1] == null) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = i5 - 1; i7 >= 0 && this.f3467f[i7] == 0; i7--) {
                if (this.g[i7 << 1] == null) {
                    return i7;
                }
            }
            return ~i6;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public int g(Object obj) {
        int i3 = this.f3468h * 2;
        Object[] objArr = this.g;
        if (obj == null) {
            for (int i5 = 1; i5 < i3; i5 += 2) {
                if (objArr[i5] == null) {
                    return i5 >> 1;
                }
            }
            return -1;
        }
        for (int i6 = 1; i6 < i3; i6 += 2) {
            if (obj.equals(objArr[i6])) {
                return i6 >> 1;
            }
        }
        return -1;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v) {
        int iE = e(obj);
        return iE >= 0 ? (V) this.g[(iE << 1) + 1] : v;
    }

    public K h(int i3) {
        return (K) this.g[i3 << 1];
    }

    public int hashCode() {
        int[] iArr = this.f3467f;
        Object[] objArr = this.g;
        int i3 = this.f3468h;
        int i5 = 1;
        int i6 = 0;
        int iHashCode = 0;
        while (i6 < i3) {
            Object obj = objArr[i5];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i6];
            i6++;
            i5 += 2;
        }
        return iHashCode;
    }

    public void i(g<? extends K, ? extends V> gVar) {
        int i3 = gVar.f3468h;
        b(this.f3468h + i3);
        if (this.f3468h != 0) {
            for (int i5 = 0; i5 < i3; i5++) {
                put(gVar.h(i5), gVar.l(i5));
            }
        } else if (i3 > 0) {
            System.arraycopy(gVar.f3467f, 0, this.f3467f, 0, i3);
            System.arraycopy(gVar.g, 0, this.g, 0, i3 << 1);
            this.f3468h = i3;
        }
    }

    public boolean isEmpty() {
        return this.f3468h <= 0;
    }

    public V j(int i3) {
        Object[] objArr = this.g;
        int i5 = i3 << 1;
        V v = (V) objArr[i5 + 1];
        int i6 = this.f3468h;
        int i7 = 0;
        if (i6 <= 1) {
            c(this.f3467f, objArr, i6);
            this.f3467f = v2.e.J;
            this.g = v2.e.L;
        } else {
            int i8 = i6 - 1;
            int[] iArr = this.f3467f;
            if (iArr.length <= 8 || i6 >= iArr.length / 3) {
                if (i3 < i8) {
                    int i9 = i3 + 1;
                    int i10 = i8 - i3;
                    System.arraycopy(iArr, i9, iArr, i3, i10);
                    Object[] objArr2 = this.g;
                    System.arraycopy(objArr2, i9 << 1, objArr2, i5, i10 << 1);
                }
                Object[] objArr3 = this.g;
                int i11 = i8 << 1;
                objArr3[i11] = null;
                objArr3[i11 + 1] = null;
            } else {
                a(i6 > 8 ? i6 + (i6 >> 1) : 8);
                if (i6 != this.f3468h) {
                    throw new ConcurrentModificationException();
                }
                if (i3 > 0) {
                    System.arraycopy(iArr, 0, this.f3467f, 0, i3);
                    System.arraycopy(objArr, 0, this.g, 0, i5);
                }
                if (i3 < i8) {
                    int i12 = i3 + 1;
                    int i13 = i8 - i3;
                    System.arraycopy(iArr, i12, this.f3467f, i3, i13);
                    System.arraycopy(objArr, i12 << 1, this.g, i5, i13 << 1);
                }
            }
            i7 = i8;
        }
        if (i6 != this.f3468h) {
            throw new ConcurrentModificationException();
        }
        this.f3468h = i7;
        return v;
    }

    public V k(int i3, V v) {
        int i5 = (i3 << 1) + 1;
        Object[] objArr = this.g;
        V v4 = (V) objArr[i5];
        objArr[i5] = v;
        return v4;
    }

    public V l(int i3) {
        return (V) this.g[(i3 << 1) + 1];
    }

    public V put(K k5, V v) {
        int i3;
        int iD;
        int i5 = this.f3468h;
        if (k5 == null) {
            iD = f();
            i3 = 0;
        } else {
            int iHashCode = k5.hashCode();
            i3 = iHashCode;
            iD = d(k5, iHashCode);
        }
        if (iD >= 0) {
            int i6 = (iD << 1) + 1;
            Object[] objArr = this.g;
            V v4 = (V) objArr[i6];
            objArr[i6] = v;
            return v4;
        }
        int i7 = ~iD;
        int[] iArr = this.f3467f;
        if (i5 >= iArr.length) {
            int i8 = 4;
            if (i5 >= 8) {
                i8 = (i5 >> 1) + i5;
            } else if (i5 >= 4) {
                i8 = 8;
            }
            Object[] objArr2 = this.g;
            a(i8);
            if (i5 != this.f3468h) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f3467f;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.g, 0, objArr2.length);
            }
            c(iArr, objArr2, i5);
        }
        if (i7 < i5) {
            int[] iArr3 = this.f3467f;
            int i9 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i9, i5 - i7);
            Object[] objArr3 = this.g;
            System.arraycopy(objArr3, i7 << 1, objArr3, i9 << 1, (this.f3468h - i7) << 1);
        }
        int i10 = this.f3468h;
        if (i5 == i10) {
            int[] iArr4 = this.f3467f;
            if (i7 < iArr4.length) {
                iArr4[i7] = i3;
                Object[] objArr4 = this.g;
                int i11 = i7 << 1;
                objArr4[i11] = k5;
                objArr4[i11 + 1] = v;
                this.f3468h = i10 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k5, V v) {
        V orDefault = getOrDefault(k5, null);
        return orDefault == null ? put(k5, v) : orDefault;
    }

    public V remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return j(iE);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        V vL = l(iE);
        if (obj2 != vL && (obj2 == null || !obj2.equals(vL))) {
            return false;
        }
        j(iE);
        return true;
    }

    public V replace(K k5, V v) {
        int iE = e(k5);
        if (iE >= 0) {
            return k(iE, v);
        }
        return null;
    }

    public boolean replace(K k5, V v, V v4) {
        int iE = e(k5);
        if (iE < 0) {
            return false;
        }
        V vL = l(iE);
        if (vL != v && (v == null || !v.equals(vL))) {
            return false;
        }
        k(iE, v4);
        return true;
    }

    public int size() {
        return this.f3468h;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3468h * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f3468h; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            K kH = h(i3);
            if (kH != this) {
                sb.append(kH);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vL = l(i3);
            if (vL != this) {
                sb.append(vL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
