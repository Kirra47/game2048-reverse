package e4;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a4.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f2747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2748f;
    public final /* synthetic */ b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, boolean z4, String str2, boolean z5, f fVar, int i3, b bVar) {
        super(str2, z5);
        this.f2747e = fVar;
        this.f2748f = i3;
        this.g = bVar;
    }

    @Override // a4.a
    public long a() {
        this.f2747e.f2707q.j(this.f2748f, this.g);
        synchronized (this.f2747e) {
            this.f2747e.G.remove(Integer.valueOf(this.f2748f));
        }
        return -1L;
    }
}
