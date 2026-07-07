package androidx.fragment.app;

import androidx.lifecycle.d;

/* JADX INFO: loaded from: classes.dex */
public class u0 implements androidx.savedstate.c, androidx.lifecycle.t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.s f1094f;
    public androidx.lifecycle.h g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.savedstate.b f1095h = null;

    public u0(m mVar, androidx.lifecycle.s sVar) {
        this.f1094f = sVar;
    }

    @Override // androidx.lifecycle.g
    public androidx.lifecycle.d a() {
        e();
        return this.g;
    }

    @Override // androidx.savedstate.c
    public androidx.savedstate.a c() {
        e();
        return this.f1095h.f1491b;
    }

    public void d(d.b bVar) {
        androidx.lifecycle.h hVar = this.g;
        hVar.c("handleLifecycleEvent");
        hVar.f(bVar.a());
    }

    public void e() {
        if (this.g == null) {
            this.g = new androidx.lifecycle.h(this);
            this.f1095h = new androidx.savedstate.b(this);
        }
    }

    @Override // androidx.lifecycle.t
    public androidx.lifecycle.s h() {
        e();
        return this.f1094f;
    }
}
