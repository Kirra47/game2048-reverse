package n;

/* JADX INFO: loaded from: classes.dex */
public class d<E> implements Cloneable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f3429j = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3430f = false;
    public long[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f3431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3432i;

    public d() {
        int iL = v2.e.L(10);
        this.g = new long[iL];
        this.f3431h = new Object[iL];
    }

    public void a(long j3, E e5) {
        int i3 = this.f3432i;
        if (i3 != 0 && j3 <= this.g[i3 - 1]) {
            g(j3, e5);
            return;
        }
        if (this.f3430f && i3 >= this.g.length) {
            d();
        }
        int i5 = this.f3432i;
        if (i5 >= this.g.length) {
            int iL = v2.e.L(i5 + 1);
            long[] jArr = new long[iL];
            Object[] objArr = new Object[iL];
            long[] jArr2 = this.g;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f3431h;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.g = jArr;
            this.f3431h = objArr;
        }
        this.g[i5] = j3;
        this.f3431h[i5] = e5;
        this.f3432i = i5 + 1;
    }

    public void b() {
        int i3 = this.f3432i;
        Object[] objArr = this.f3431h;
        for (int i5 = 0; i5 < i3; i5++) {
            objArr[i5] = null;
        }
        this.f3432i = 0;
        this.f3430f = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d<E> clone() {
        try {
            d<E> dVar = (d) super.clone();
            dVar.g = (long[]) this.g.clone();
            dVar.f3431h = (Object[]) this.f3431h.clone();
            return dVar;
        } catch (CloneNotSupportedException e5) {
            throw new AssertionError(e5);
        }
    }

    public final void d() {
        int i3 = this.f3432i;
        long[] jArr = this.g;
        Object[] objArr = this.f3431h;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            Object obj = objArr[i6];
            if (obj != f3429j) {
                if (i6 != i5) {
                    jArr[i5] = jArr[i6];
                    objArr[i5] = obj;
                    objArr[i6] = null;
                }
                i5++;
            }
        }
        this.f3430f = false;
        this.f3432i = i5;
    }

    public E e(long j3) {
        return f(j3, null);
    }

    public E f(long j3, E e5) {
        int iJ = v2.e.j(this.g, this.f3432i, j3);
        if (iJ >= 0) {
            Object[] objArr = this.f3431h;
            if (objArr[iJ] != f3429j) {
                return (E) objArr[iJ];
            }
        }
        return e5;
    }

    public void g(long j3, E e5) {
        int iJ = v2.e.j(this.g, this.f3432i, j3);
        if (iJ >= 0) {
            this.f3431h[iJ] = e5;
            return;
        }
        int i3 = ~iJ;
        int i5 = this.f3432i;
        if (i3 < i5) {
            Object[] objArr = this.f3431h;
            if (objArr[i3] == f3429j) {
                this.g[i3] = j3;
                objArr[i3] = e5;
                return;
            }
        }
        if (this.f3430f && i5 >= this.g.length) {
            d();
            i3 = ~v2.e.j(this.g, this.f3432i, j3);
        }
        int i6 = this.f3432i;
        if (i6 >= this.g.length) {
            int iL = v2.e.L(i6 + 1);
            long[] jArr = new long[iL];
            Object[] objArr2 = new Object[iL];
            long[] jArr2 = this.g;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f3431h;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.g = jArr;
            this.f3431h = objArr2;
        }
        int i7 = this.f3432i;
        if (i7 - i3 != 0) {
            long[] jArr3 = this.g;
            int i8 = i3 + 1;
            System.arraycopy(jArr3, i3, jArr3, i8, i7 - i3);
            Object[] objArr4 = this.f3431h;
            System.arraycopy(objArr4, i3, objArr4, i8, this.f3432i - i3);
        }
        this.g[i3] = j3;
        this.f3431h[i3] = e5;
        this.f3432i++;
    }

    public int h() {
        if (this.f3430f) {
            d();
        }
        return this.f3432i;
    }

    public E i(int i3) {
        if (this.f3430f) {
            d();
        }
        return (E) this.f3431h[i3];
    }

    public String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3432i * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f3432i; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            if (this.f3430f) {
                d();
            }
            sb.append(this.g[i3]);
            sb.append('=');
            E eI = i(i3);
            if (eI != this) {
                sb.append(eI);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
