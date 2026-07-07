package d1;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d implements a1.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a1.h f2442b;
    public final a1.h c;

    public d(a1.h hVar, a1.h hVar2) {
        this.f2442b = hVar;
        this.c = hVar2;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        this.f2442b.a(messageDigest);
        this.c.a(messageDigest);
    }

    @Override // a1.h
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2442b.equals(dVar.f2442b) && this.c.equals(dVar.c);
    }

    @Override // a1.h
    public int hashCode() {
        return this.c.hashCode() + (this.f2442b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("DataCacheKey{sourceKey=");
        sbL.append(this.f2442b);
        sbL.append(", signature=");
        sbL.append(this.c);
        sbL.append('}');
        return sbL.toString();
    }
}
