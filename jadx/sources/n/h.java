package n;

/* JADX INFO: loaded from: classes.dex */
public class h<E> implements Cloneable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f3455i = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3456f;
    public Object[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3457h;

    public h() {
        int iK = v2.e.K(10);
        this.f3456f = new int[iK];
        this.g = new Object[iK];
    }

    public void a(int i3, E e5) {
        int i5 = this.f3457h;
        if (i5 != 0 && i3 <= this.f3456f[i5 - 1]) {
            f(i3, e5);
            return;
        }
        if (i5 >= this.f3456f.length) {
            int iK = v2.e.K(i5 + 1);
            int[] iArr = new int[iK];
            Object[] objArr = new Object[iK];
            int[] iArr2 = this.f3456f;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.g;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3456f = iArr;
            this.g = objArr;
        }
        this.f3456f[i5] = i3;
        this.g[i5] = e5;
        this.f3457h = i5 + 1;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f3456f = (int[]) this.f3456f.clone();
            hVar.g = (Object[]) this.g.clone();
            return hVar;
        } catch (CloneNotSupportedException e5) {
            throw new AssertionError(e5);
        }
    }

    public E c(int i3) {
        return d(i3, null);
    }

    public E d(int i3, E e5) {
        int i5 = v2.e.i(this.f3456f, this.f3457h, i3);
        if (i5 >= 0) {
            Object[] objArr = this.g;
            if (objArr[i5] != f3455i) {
                return (E) objArr[i5];
            }
        }
        return e5;
    }

    public int e(int i3) {
        return this.f3456f[i3];
    }

    public void f(int i3, E e5) {
        int i5 = v2.e.i(this.f3456f, this.f3457h, i3);
        if (i5 >= 0) {
            this.g[i5] = e5;
            return;
        }
        int i6 = ~i5;
        int i7 = this.f3457h;
        if (i6 < i7) {
            Object[] objArr = this.g;
            if (objArr[i6] == f3455i) {
                this.f3456f[i6] = i3;
                objArr[i6] = e5;
                return;
            }
        }
        if (i7 >= this.f3456f.length) {
            int iK = v2.e.K(i7 + 1);
            int[] iArr = new int[iK];
            Object[] objArr2 = new Object[iK];
            int[] iArr2 = this.f3456f;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.g;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3456f = iArr;
            this.g = objArr2;
        }
        int i8 = this.f3457h - i6;
        if (i8 != 0) {
            int[] iArr3 = this.f3456f;
            int i9 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i9, i8);
            Object[] objArr4 = this.g;
            System.arraycopy(objArr4, i6, objArr4, i9, this.f3457h - i6);
        }
        this.f3456f[i6] = i3;
        this.g[i6] = e5;
        this.f3457h++;
    }

    public int g() {
        return this.f3457h;
    }

    public E h(int i3) {
        return (E) this.g[i3];
    }

    public String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3457h * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f3457h; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(e(i3));
            sb.append('=');
            E eH = h(i3);
            if (eH != this) {
                sb.append(eH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
