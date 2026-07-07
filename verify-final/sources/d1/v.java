package d1;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class v implements a1.h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x1.e<Class<?>, byte[]> f2566j = new x1.e<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e1.b f2567b;
    public final a1.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1.h f2568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2570f;
    public final Class<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a1.j f2571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a1.m<?> f2572i;

    public v(e1.b bVar, a1.h hVar, a1.h hVar2, int i3, int i5, a1.m<?> mVar, Class<?> cls, a1.j jVar) {
        this.f2567b = bVar;
        this.c = hVar;
        this.f2568d = hVar2;
        this.f2569e = i3;
        this.f2570f = i5;
        this.f2572i = mVar;
        this.g = cls;
        this.f2571h = jVar;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f2567b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f2569e).putInt(this.f2570f).array();
        this.f2568d.a(messageDigest);
        this.c.a(messageDigest);
        messageDigest.update(bArr);
        a1.m<?> mVar = this.f2572i;
        if (mVar != null) {
            mVar.a(messageDigest);
        }
        this.f2571h.a(messageDigest);
        x1.e<Class<?>, byte[]> eVar = f2566j;
        byte[] bArrA = eVar.a(this.g);
        if (bArrA == null) {
            bArrA = this.g.getName().getBytes(a1.h.f32a);
            eVar.d(this.g, bArrA);
        }
        messageDigest.update(bArrA);
        this.f2567b.d(bArr);
    }

    @Override // a1.h
    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f2570f == vVar.f2570f && this.f2569e == vVar.f2569e && x1.h.b(this.f2572i, vVar.f2572i) && this.g.equals(vVar.g) && this.c.equals(vVar.c) && this.f2568d.equals(vVar.f2568d) && this.f2571h.equals(vVar.f2571h);
    }

    @Override // a1.h
    public int hashCode() {
        int iHashCode = ((((this.f2568d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.f2569e) * 31) + this.f2570f;
        a1.m<?> mVar = this.f2572i;
        if (mVar != null) {
            iHashCode = (iHashCode * 31) + mVar.hashCode();
        }
        return this.f2571h.hashCode() + ((this.g.hashCode() + (iHashCode * 31)) * 31);
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("ResourceCacheKey{sourceKey=");
        sbL.append(this.c);
        sbL.append(", signature=");
        sbL.append(this.f2568d);
        sbL.append(", width=");
        sbL.append(this.f2569e);
        sbL.append(", height=");
        sbL.append(this.f2570f);
        sbL.append(", decodedResourceClass=");
        sbL.append(this.g);
        sbL.append(", transformation='");
        sbL.append(this.f2572i);
        sbL.append('\'');
        sbL.append(", options=");
        sbL.append(this.f2571h);
        sbL.append('}');
        return sbL.toString();
    }
}
