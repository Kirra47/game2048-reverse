package d1;

import java.security.MessageDigest;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class n implements a1.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2521b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<?> f2523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class<?> f2524f;
    public final a1.h g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<Class<?>, a1.m<?>> f2525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a1.j f2526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2527j;

    public n(Object obj, a1.h hVar, int i3, int i5, Map<Class<?>, a1.m<?>> map, Class<?> cls, Class<?> cls2, a1.j jVar) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f2521b = obj;
        Objects.requireNonNull(hVar, "Signature must not be null");
        this.g = hVar;
        this.c = i3;
        this.f2522d = i5;
        Objects.requireNonNull(map, "Argument must not be null");
        this.f2525h = map;
        Objects.requireNonNull(cls, "Resource class must not be null");
        this.f2523e = cls;
        Objects.requireNonNull(cls2, "Transcode class must not be null");
        this.f2524f = cls2;
        Objects.requireNonNull(jVar, "Argument must not be null");
        this.f2526i = jVar;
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
        return this.f2521b.equals(nVar.f2521b) && this.g.equals(nVar.g) && this.f2522d == nVar.f2522d && this.c == nVar.c && this.f2525h.equals(nVar.f2525h) && this.f2523e.equals(nVar.f2523e) && this.f2524f.equals(nVar.f2524f) && this.f2526i.equals(nVar.f2526i);
    }

    @Override // a1.h
    public int hashCode() {
        if (this.f2527j == 0) {
            int iHashCode = this.f2521b.hashCode();
            this.f2527j = iHashCode;
            int iHashCode2 = this.g.hashCode() + (iHashCode * 31);
            this.f2527j = iHashCode2;
            int i3 = (iHashCode2 * 31) + this.c;
            this.f2527j = i3;
            int i5 = (i3 * 31) + this.f2522d;
            this.f2527j = i5;
            int iHashCode3 = this.f2525h.hashCode() + (i5 * 31);
            this.f2527j = iHashCode3;
            int iHashCode4 = this.f2523e.hashCode() + (iHashCode3 * 31);
            this.f2527j = iHashCode4;
            int iHashCode5 = this.f2524f.hashCode() + (iHashCode4 * 31);
            this.f2527j = iHashCode5;
            this.f2527j = this.f2526i.hashCode() + (iHashCode5 * 31);
        }
        return this.f2527j;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("EngineKey{model=");
        sbL.append(this.f2521b);
        sbL.append(", width=");
        sbL.append(this.c);
        sbL.append(", height=");
        sbL.append(this.f2522d);
        sbL.append(", resourceClass=");
        sbL.append(this.f2523e);
        sbL.append(", transcodeClass=");
        sbL.append(this.f2524f);
        sbL.append(", signature=");
        sbL.append(this.g);
        sbL.append(", hashCode=");
        sbL.append(this.f2527j);
        sbL.append(", transformations=");
        sbL.append(this.f2525h);
        sbL.append(", options=");
        sbL.append(this.f2526i);
        sbL.append('}');
        return sbL.toString();
    }
}
