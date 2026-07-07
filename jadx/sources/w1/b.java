package w1;

import a1.h;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4203b;

    public b(Object obj) {
        Objects.requireNonNull(obj, "Argument must not be null");
        this.f4203b = obj;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f4203b.toString().getBytes(h.f32a));
    }

    @Override // a1.h
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f4203b.equals(((b) obj).f4203b);
        }
        return false;
    }

    @Override // a1.h
    public int hashCode() {
        return this.f4203b.hashCode();
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("ObjectKey{object=");
        sbL.append(this.f4203b);
        sbL.append('}');
        return sbL.toString();
    }
}
