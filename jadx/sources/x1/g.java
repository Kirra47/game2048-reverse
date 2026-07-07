package x1;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class<?> f4294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f4295b;
    public Class<?> c;

    public g() {
    }

    public g(Class<?> cls, Class<?> cls2) {
        this.f4294a = cls;
        this.f4295b = cls2;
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
        return this.f4294a.equals(gVar.f4294a) && this.f4295b.equals(gVar.f4295b) && h.b(this.c, gVar.c);
    }

    public int hashCode() {
        int iHashCode = (this.f4295b.hashCode() + (this.f4294a.hashCode() * 31)) * 31;
        Class<?> cls = this.c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("MultiClassKey{first=");
        sbL.append(this.f4294a);
        sbL.append(", second=");
        sbL.append(this.f4295b);
        sbL.append('}');
        return sbL.toString();
    }

    public g(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f4294a = cls;
        this.f4295b = cls2;
        this.c = cls3;
    }
}
