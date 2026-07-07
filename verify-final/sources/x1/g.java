package x1;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class<?> f4308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f4309b;
    public Class<?> c;

    public g() {
    }

    public g(Class<?> cls, Class<?> cls2) {
        this.f4308a = cls;
        this.f4309b = cls2;
        this.c = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f4308a.equals(gVar.f4308a) && this.f4309b.equals(gVar.f4309b) && h.b(this.c, gVar.c);
    }

    public int hashCode() {
        int iHashCode = (this.f4309b.hashCode() + (this.f4308a.hashCode() * 31)) * 31;
        Class<?> cls = this.c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("MultiClassKey{first=");
        sbL.append(this.f4308a);
        sbL.append(", second=");
        sbL.append(this.f4309b);
        sbL.append('}');
        return sbL.toString();
    }

    public g(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f4308a = cls;
        this.f4309b = cls2;
        this.c = cls3;
    }
}
