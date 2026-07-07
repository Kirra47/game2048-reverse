package g3;

import java.util.Objects;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f2993b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f2994d;

    public b() {
        a aVar = new a();
        aVar.a();
        this.f2993b = aVar;
        a aVar2 = new a();
        aVar2.a();
        this.f2994d = aVar2;
    }

    public final b a() {
        this.f2992a = false;
        a aVar = this.f2993b;
        aVar.f2990a = 0;
        aVar.f2991b = -1;
        aVar.c = -1;
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        b bVar = (b) obj;
        return this.c == bVar.c && d.q(this.f2993b, bVar.f2993b) && d.q(this.f2994d, bVar.f2994d) && this.f2992a == bVar.f2992a;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.c), Boolean.valueOf(this.f2992a), this.f2993b, this.f2994d);
    }
}
