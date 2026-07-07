package d1;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class v implements a1.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x1.e<Class<?>, byte[]> f2552j = new x1.e<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e1.b f2553b;
    public final a1.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1.h f2554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2556f;
    public final Class<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a1.j f2557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a1.m<?> f2558i;

    public v(e1.b bVar, a1.h hVar, a1.h hVar2, int i3, int i5, a1.m<?> mVar, Class<?> cls, a1.j jVar) {
        this.f2553b = bVar;
        this.c = hVar;
        this.f2554d = hVar2;
        this.f2555e = i3;
        this.f2556f = i5;
        this.f2558i = mVar;
        this.g = cls;
        this.f2557h = jVar;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f2553b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f2555e).putInt(this.f2556f).array();
        this.f2554d.a(messageDigest);
        this.c.a(messageDigest);
        messageDigest.update(bArr);
        a1.m<?> mVar = this.f2558i;
        if (mVar != null) {
            mVar.a(messageDigest);
        }
        this.f2557h.a(messageDigest);
        x1.e<Class<?>, byte[]> eVar = f2552j;
        byte[] bArrA = eVar.a(this.g);
        if (bArrA == null) {
            bArrA = this.g.getName().getBytes(a1.h.f32a);
            eVar.d(this.g, bArrA);
        }
        messageDigest.update(bArrA);
        this.f2553b.d(bArr);
    }

    @Override // a1.h
    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f2556f == vVar.f2556f && this.f2555e == vVar.f2555e && x1.h.b(this.f2558i, vVar.f2558i) && this.g.equals(vVar.g) && this.c.equals(vVar.c) && this.f2554d.equals(vVar.f2554d) && this.f2557h.equals(vVar.f2557h);
    }

    @Override // a1.h
    public int hashCode() {
        int iHashCode = ((((this.f2554d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.f2555e) * 31) + this.f2556f;
        a1.m<?> mVar = this.f2558i;
        if (mVar != null) {
            iHashCode = (iHashCode * 31) + mVar.hashCode();
        }
        return this.f2557h.hashCode() + ((this.g.hashCode() + (iHashCode * 31)) * 31);
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("ResourceCacheKey{sourceKey=");
        sbL.append(this.c);
        sbL.append(", signature=");
        sbL.append(this.f2554d);
        sbL.append(", width=");
        sbL.append(this.f2555e);
        sbL.append(", height=");
        sbL.append(this.f2556f);
        sbL.append(", decodedResourceClass=");
        sbL.append(this.g);
        sbL.append(", transformation='");
        sbL.append(this.f2558i);
        sbL.append('\'');
        sbL.append(", options=");
        sbL.append(this.f2557h);
        sbL.append('}');
        return sbL.toString();
    }
}
