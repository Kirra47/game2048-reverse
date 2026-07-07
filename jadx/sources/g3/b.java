package g3;

import java.util.Objects;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f2979b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f2980d;

    public b() {
        a aVar = new a();
        aVar.a();
        this.f2979b = aVar;
        a aVar2 = new a();
        aVar2.a();
        this.f2980d = aVar2;
    }

    public final b a() {
        this.f2978a = false;
        a aVar = this.f2979b;
        aVar.f2976a = 0;
        aVar.f2977b = -1;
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
        return this.c == bVar.c && d.q(this.f2979b, bVar.f2979b) && d.q(this.f2980d, bVar.f2980d) && this.f2978a == bVar.f2978a;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.c), Boolean.valueOf(this.f2978a), this.f2979b, this.f2980d);
    }
}
