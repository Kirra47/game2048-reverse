package d;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class l implements g0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f2337a;

    public l(k kVar) {
        this.f2337a = kVar;
    }

    @Override // g0.k
    public g0.t a(View view, g0.t tVar) {
        int iD = tVar.d();
        int iX = this.f2337a.X(tVar, null);
        if (iD != iX) {
            tVar = tVar.g(tVar.b(), iX, tVar.c(), tVar.a());
        }
        return g0.o.o(view, tVar);
    }
}
