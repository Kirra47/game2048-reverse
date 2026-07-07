package g3;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2977b;
    public int c;

    public void a() {
        this.f2976a = -16777217;
        this.f2977b = -1;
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
        return this.f2976a == aVar.f2976a && this.f2977b == aVar.f2977b && this.c == aVar.c;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2976a), Integer.valueOf(this.f2977b), Integer.valueOf(this.c));
    }
}
