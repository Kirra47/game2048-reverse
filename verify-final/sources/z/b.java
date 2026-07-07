package z;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f4573e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4575b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4576d;

    public b(int i3, int i5, int i6, int i7) {
        this.f4574a = i3;
        this.f4575b = i5;
        this.c = i6;
        this.f4576d = i7;
    }

    public static b a(int i3, int i5, int i6, int i7) {
        return (i3 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f4573e : new b(i3, i5, i6, i7);
    }

    public Insets b() {
        return Insets.of(this.f4574a, this.f4575b, this.c, this.f4576d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4576d == bVar.f4576d && this.f4574a == bVar.f4574a && this.c == bVar.c && this.f4575b == bVar.f4575b;
    }

    public int hashCode() {
        return (((((this.f4574a * 31) + this.f4575b) * 31) + this.c) * 31) + this.f4576d;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Insets{left=");
        sbL.append(this.f4574a);
        sbL.append(", top=");
        sbL.append(this.f4575b);
        sbL.append(", right=");
        sbL.append(this.c);
        sbL.append(", bottom=");
        sbL.append(this.f4576d);
        sbL.append('}');
        return sbL.toString();
    }
}
