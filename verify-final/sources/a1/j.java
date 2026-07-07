package a1;

import a1.i;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.a<i<?>, Object> f37b = new n.a<>();

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        int i3 = 0;
        while (true) {
            n.a<i<?>, Object> aVar = this.f37b;
            if (i3 >= aVar.f3468h) {
                return;
            }
            i<?> iVarH = aVar.h(i3);
            Object objL = this.f37b.l(i3);
            i.b<?> bVar = iVarH.f35b;
            if (iVarH.f36d == null) {
                iVarH.f36d = iVarH.c.getBytes(h.f32a);
            }
            bVar.a(iVarH.f36d, objL, messageDigest);
            i3++;
        }
    }

    public <T> T c(i<T> iVar) {
        return this.f37b.e(iVar) >= 0 ? (T) this.f37b.getOrDefault(iVar, null) : iVar.f34a;
    }

    public void d(j jVar) {
        this.f37b.i(jVar.f37b);
    }

    @Override // a1.h
    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f37b.equals(((j) obj).f37b);
        }
        return false;
    }

    @Override // a1.h
    public int hashCode() {
        return this.f37b.hashCode();
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Options{values=");
        sbL.append(this.f37b);
        sbL.append('}');
        return sbL.toString();
    }
}
