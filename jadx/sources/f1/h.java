package f1;

import d1.t;
import f1.i;

/* JADX INFO: loaded from: classes.dex */
public class h extends x1.e<a1.h, t<?>> implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i.a f2843d;

    public h(long j3) {
        super(j3);
    }

    @Override // x1.e
    public int b(t<?> tVar) {
        t<?> tVar2 = tVar;
        if (tVar2 == null) {
            return 1;
        }
        return tVar2.d();
    }

    @Override // x1.e
    public void c(a1.h hVar, t<?> tVar) {
        t<?> tVar2 = tVar;
        i.a aVar = this.f2843d;
        if (aVar == null || tVar2 == null) {
            return;
        }
        x1.h.a();
        ((d1.k) aVar).f2490e.a(tVar2);
    }
}
