package androidx.lifecycle;

import androidx.lifecycle.a;
import androidx.lifecycle.d;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.C0007a f1137b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1136a = obj;
        this.f1137b = a.c.b(obj.getClass());
    }

    @Override // androidx.lifecycle.e
    public void b(g gVar, d.b bVar) {
        a.C0007a c0007a = this.f1137b;
        Object obj = this.f1136a;
        a.C0007a.a(c0007a.f1144a.get(bVar), gVar, bVar, obj);
        a.C0007a.a(c0007a.f1144a.get(d.b.ON_ANY), gVar, bVar, obj);
    }
}
