package androidx.lifecycle;

import androidx.lifecycle.d;

/* JADX INFO: loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f1119a;

    public CompositeGeneratedAdaptersObserver(c[] cVarArr) {
        this.f1119a = cVarArr;
    }

    @Override // androidx.lifecycle.e
    public void b(g gVar, d.b bVar) {
        d.r rVar = new d.r(1);
        for (c cVar : this.f1119a) {
            cVar.a(gVar, bVar, false, rVar);
        }
        for (c cVar2 : this.f1119a) {
            cVar2.a(gVar, bVar, true, rVar);
        }
    }
}
