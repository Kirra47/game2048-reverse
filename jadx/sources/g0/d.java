package g0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2919a;

    public d(Object obj) {
        this.f2919a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f2919a, ((d) obj).f2919a);
    }

    public int hashCode() {
        Object obj = this.f2919a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("DisplayCutoutCompat{");
        sbL.append(this.f2919a);
        sbL.append("}");
        return sbL.toString();
    }
}
