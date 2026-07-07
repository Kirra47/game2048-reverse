package q2;

import android.view.View;
import g0.t;
import q2.n;

/* JADX INFO: loaded from: classes.dex */
public final class l implements g0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n.a f3736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n.b f3737b;

    public l(n.a aVar, n.b bVar) {
        this.f3736a = aVar;
        this.f3737b = bVar;
    }

    @Override // g0.k
    public t a(View view, t tVar) {
        n.a aVar = this.f3736a;
        int i3 = this.f3737b.f3738a;
        e2.b bVar = (e2.b) aVar;
        bVar.f2649a.f1815j = tVar.f2947a.f().f4562d;
        bVar.f2649a.J(false);
        return tVar;
    }
}
