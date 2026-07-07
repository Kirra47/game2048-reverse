package u3;

import java.util.Iterator;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterable<Integer>, t3.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4077f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4078h;

    public a(int i3, int i5, int i6) {
        if (i6 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i6 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f4077f = i3;
        if (i6 > 0) {
            if (i3 < i5) {
                i5 -= d.U(d.U(i5, i6) - d.U(i3, i6), i6);
            }
        } else {
            if (i6 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i3 > i5) {
                int i7 = -i6;
                i5 += d.U(d.U(i3, i7) - d.U(i5, i7), i7);
            }
        }
        this.g = i5;
        this.f4078h = i6;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f4077f != aVar.f4077f || this.g != aVar.g || this.f4078h != aVar.f4078h) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f4077f * 31) + this.g) * 31) + this.f4078h;
    }

    public boolean isEmpty() {
        if (this.f4078h > 0) {
            if (this.f4077f > this.g) {
                return true;
            }
        } else if (this.f4077f < this.g) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<Integer> iterator() {
        return new b(this.f4077f, this.g, this.f4078h);
    }

    public String toString() {
        StringBuilder sb;
        int i3;
        if (this.f4078h > 0) {
            sb = new StringBuilder();
            sb.append(this.f4077f);
            sb.append("..");
            sb.append(this.g);
            sb.append(" step ");
            i3 = this.f4078h;
        } else {
            sb = new StringBuilder();
            sb.append(this.f4077f);
            sb.append(" downTo ");
            sb.append(this.g);
            sb.append(" step ");
            i3 = -this.f4078h;
        }
        sb.append(i3);
        return sb.toString();
    }
}
