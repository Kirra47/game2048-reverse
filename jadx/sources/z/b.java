package z;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f4559e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4561b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4562d;

    public b(int i3, int i5, int i6, int i7) {
        this.f4560a = i3;
        this.f4561b = i5;
        this.c = i6;
        this.f4562d = i7;
    }

    public static b a(int i3, int i5, int i6, int i7) {
        return (i3 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f4559e : new b(i3, i5, i6, i7);
    }

    public Insets b() {
        return Insets.of(this.f4560a, this.f4561b, this.c, this.f4562d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4562d == bVar.f4562d && this.f4560a == bVar.f4560a && this.c == bVar.c && this.f4561b == bVar.f4561b;
    }

    public int hashCode() {
        return (((((this.f4560a * 31) + this.f4561b) * 31) + this.c) * 31) + this.f4562d;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Insets{left=");
        sbL.append(this.f4560a);
        sbL.append(", top=");
        sbL.append(this.f4561b);
        sbL.append(", right=");
        sbL.append(this.c);
        sbL.append(", bottom=");
        sbL.append(this.f4562d);
        sbL.append('}');
        return sbL.toString();
    }
}
