package j4;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f3254f;

    public j(y yVar) {
        this.f3254f = yVar;
    }

    @Override // j4.y
    public z c() {
        return this.f3254f.c();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f3254f + ')';
    }
}
