package e4;

import j4.h;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j4.h f2659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j4.h f2660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j4.h f2661f;
    public static final j4.h g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j4.h f2662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j4.h f2663i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j4.h f2665b;
    public final j4.h c;

    static {
        h.a aVar = j4.h.f3250j;
        f2659d = aVar.b(":");
        f2660e = aVar.b(":status");
        f2661f = aVar.b(":method");
        g = aVar.b(":path");
        f2662h = aVar.b(":scheme");
        f2663i = aVar.b(":authority");
    }

    public c(j4.h hVar, j4.h hVar2) {
        s.d.z(hVar, "name");
        s.d.z(hVar2, "value");
        this.f2665b = hVar;
        this.c = hVar2;
        this.f2664a = hVar.c() + 32 + hVar2.c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(j4.h hVar, String str) {
        this(hVar, j4.h.f3250j.b(str));
        s.d.z(hVar, "name");
        s.d.z(str, "value");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, String str2) {
        s.d.z(str, "name");
        s.d.z(str2, "value");
        h.a aVar = j4.h.f3250j;
        this(aVar.b(str), aVar.b(str2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return s.d.q(this.f2665b, cVar.f2665b) && s.d.q(this.c, cVar.c);
    }

    public int hashCode() {
        j4.h hVar = this.f2665b;
        int iHashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        j4.h hVar2 = this.c;
        return iHashCode + (hVar2 != null ? hVar2.hashCode() : 0);
    }

    public String toString() {
        return this.f2665b.j() + ": " + this.c.j();
    }
}
