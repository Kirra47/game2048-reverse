package r;

/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3768m;

    public g(p pVar) {
        super(pVar);
        this.f3762e = pVar instanceof l ? 2 : 3;
    }

    @Override // r.f
    public void c(int i3) {
        if (this.f3766j) {
            return;
        }
        this.f3766j = true;
        this.g = i3;
        for (d dVar : this.f3767k) {
            dVar.a(dVar);
        }
    }
}
