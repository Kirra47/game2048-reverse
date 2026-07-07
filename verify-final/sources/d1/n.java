package d1;

import java.security.MessageDigest;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class n implements a1.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2535b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<?> f2537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class<?> f2538f;
    public final a1.h g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<Class<?>, a1.m<?>> f2539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a1.j f2540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2541j;

    public n(Object obj, a1.h hVar, int i3, int i5, Map<Class<?>, a1.m<?>> map, Class<?> cls, Class<?> cls2, a1.j jVar) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f2535b = obj;
        Objects.requireNonNull(hVar, "Signature must not be null");
        this.g = hVar;
        this.c = i3;
        this.f2536d = i5;
        Objects.requireNonNull(map, "Argument must not be null");
        this.f2539h = map;
        Objects.requireNonNull(cls, "Resource class must not be null");
        this.f2537e = cls;
        Objects.requireNonNull(cls2, "Transcode class must not be null");
        this.f2538f = cls2;
        Objects.requireNonNull(jVar, "Argument must not be null");
        this.f2540i = jVar;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // a1.h
    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f2535b.equals(nVar.f2535b) && this.g.equals(nVar.g) && this.f2536d == nVar.f2536d && this.c == nVar.c && this.f2539h.equals(nVar.f2539h) && this.f2537e.equals(nVar.f2537e) && this.f2538f.equals(nVar.f2538f) && this.f2540i.equals(nVar.f2540i);
    }

    @Override // a1.h
    public int hashCode() {
        if (this.f2541j == 0) {
            int iHashCode = this.f2535b.hashCode();
            this.f2541j = iHashCode;
            int iHashCode2 = this.g.hashCode() + (iHashCode * 31);
            this.f2541j = iHashCode2;
            int i3 = (iHashCode2 * 31) + this.c;
            this.f2541j = i3;
            int i5 = (i3 * 31) + this.f2536d;
            this.f2541j = i5;
            int iHashCode3 = this.f2539h.hashCode() + (i5 * 31);
            this.f2541j = iHashCode3;
            int iHashCode4 = this.f2537e.hashCode() + (iHashCode3 * 31);
            this.f2541j = iHashCode4;
            int iHashCode5 = this.f2538f.hashCode() + (iHashCode4 * 31);
            this.f2541j = iHashCode5;
            this.f2541j = this.f2540i.hashCode() + (iHashCode5 * 31);
        }
        return this.f2541j;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("EngineKey{model=");
        sbL.append(this.f2535b);
        sbL.append(", width=");
        sbL.append(this.c);
        sbL.append(", height=");
        sbL.append(this.f2536d);
        sbL.append(", resourceClass=");
        sbL.append(this.f2537e);
        sbL.append(", transcodeClass=");
        sbL.append(this.f2538f);
        sbL.append(", signature=");
        sbL.append(this.g);
        sbL.append(", hashCode=");
        sbL.append(this.f2541j);
        sbL.append(", transformations=");
        sbL.append(this.f2539h);
        sbL.append(", options=");
        sbL.append(this.f2540i);
        sbL.append('}');
        return sbL.toString();
    }
}
