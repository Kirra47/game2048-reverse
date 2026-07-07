package r;

/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3782m;

    public g(p pVar) {
        super(pVar);
        this.f3776e = pVar instanceof l ? 2 : 3;
    }

    @Override // r.f
    public void c(int i3) {
        if (this.f3780j) {
            return;
        }
        this.f3780j = true;
        this.g = i3;
        for (d dVar : this.f3781k) {
            dVar.a(dVar);
        }
    }
}
