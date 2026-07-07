package m3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c<A, B> implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A f3415f;
    public final B g;

    public c(A a5, B b5) {
        this.f3415f = a5;
        this.g = b5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return s.d.q(this.f3415f, cVar.f3415f) && s.d.q(this.g, cVar.g);
    }

    public int hashCode() {
        A a5 = this.f3415f;
        int iHashCode = (a5 != null ? a5.hashCode() : 0) * 31;
        B b5 = this.g;
        return iHashCode + (b5 != null ? b5.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f3415f + ", " + this.g + ')';
    }
}
