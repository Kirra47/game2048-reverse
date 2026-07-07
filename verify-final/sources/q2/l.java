package q2;

import android.view.View;
import g0.t;
import q2.n;

/* JADX INFO: loaded from: classes.dex */
public final class l implements g0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n.a f3750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n.b f3751b;

    public l(n.a aVar, n.b bVar) {
        this.f3750a = aVar;
        this.f3751b = bVar;
    }

    @Override // g0.k
    public t a(View view, t tVar) {
        n.a aVar = this.f3750a;
        int i3 = this.f3751b.f3752a;
        e2.b bVar = (e2.b) aVar;
        bVar.f2663a.f1829j = tVar.f2961a.f().f4576d;
        bVar.f2663a.J(false);
        return tVar;
    }
}
