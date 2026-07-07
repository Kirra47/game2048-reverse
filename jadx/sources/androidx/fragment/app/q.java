package androidx.fragment.app;

import android.view.View;
import c0.a;

/* JADX INFO: loaded from: classes.dex */
public class q implements a.InterfaceC0012a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f1060a;

    public q(m mVar) {
        this.f1060a = mVar;
    }

    @Override // c0.a.InterfaceC0012a
    public void a() {
        if (this.f1060a.i() != null) {
            View viewI = this.f1060a.i();
            this.f1060a.Y(null);
            viewI.clearAnimation();
        }
        this.f1060a.a0(null);
    }
}
