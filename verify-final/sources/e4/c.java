package e4;

import j4.h;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j4.h f2673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j4.h f2674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j4.h f2675f;
    public static final j4.h g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j4.h f2676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j4.h f2677i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j4.h f2679b;
    public final j4.h c;

    static {
        h.a aVar = j4.h.f3264j;
        f2673d = aVar.b(":");
        f2674e = aVar.b(":status");
        f2675f = aVar.b(":method");
        g = aVar.b(":path");
        f2676h = aVar.b(":scheme");
        f2677i = aVar.b(":authority");
    }

    public c(j4.h hVar, j4.h hVar2) {
        s.d.z(hVar, "name");
        s.d.z(hVar2, "value");
        this.f2679b = hVar;
        this.c = hVar2;
        this.f2678a = hVar.c() + 32 + hVar2.c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(j4.h hVar, String str) {
        this(hVar, j4.h.f3264j.b(str));
        s.d.z(hVar, "name");
        s.d.z(str, "value");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, String str2) {
        s.d.z(str, "name");
        s.d.z(str2, "value");
        h.a aVar = j4.h.f3264j;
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
        return s.d.q(this.f2679b, cVar.f2679b) && s.d.q(this.c, cVar.c);
    }

    public int hashCode() {
        j4.h hVar = this.f2679b;
        int iHashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        j4.h hVar2 = this.c;
        return iHashCode + (hVar2 != null ? hVar2.hashCode() : 0);
    }

    public String toString() {
        return this.f2679b.j() + ": " + this.c.j();
    }
}
