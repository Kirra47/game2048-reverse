package g3;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2991b;
    public int c;

    public void a() {
        this.f2990a = -16777217;
        this.f2991b = -1;
        this.c = -1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a aVar = (a) obj;
        return this.f2990a == aVar.f2990a && this.f2991b == aVar.f2991b && this.c == aVar.c;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2990a), Integer.valueOf(this.f2991b), Integer.valueOf(this.c));
    }
}
