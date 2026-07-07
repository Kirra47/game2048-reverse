package u3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f4082i = new c(1, 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f4083j = null;

    public c(int i3, int i5) {
        super(i3, i5, 1);
    }

    @Override // u3.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f4077f != cVar.f4077f || this.g != cVar.g) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // u3.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f4077f * 31) + this.g;
    }

    @Override // u3.a
    public boolean isEmpty() {
        return this.f4077f > this.g;
    }

    @Override // u3.a
    public String toString() {
        return this.f4077f + ".." + this.g;
    }
}
