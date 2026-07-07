package j4;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f3253f;

    public i(w wVar) {
        this.f3253f = wVar;
    }

    @Override // j4.w
    public z c() {
        return this.f3253f.c();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f3253f + ')';
    }
}
