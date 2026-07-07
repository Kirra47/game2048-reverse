package d;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class n implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f2353f;

    public class a extends s.d {
        public a() {
        }

        @Override // g0.r
        public void h(View view) {
            n.this.f2353f.t.setAlpha(1.0f);
            n.this.f2353f.f2323w.d(null);
            n.this.f2353f.f2323w = null;
        }

        @Override // s.d, g0.r
        public void k(View view) {
            n.this.f2353f.t.setVisibility(0);
        }
    }

    public n(k kVar) {
        this.f2353f = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f2353f;
        kVar.f2322u.showAtLocation(kVar.t, 55, 0, 0);
        this.f2353f.I();
        if (!this.f2353f.V()) {
            this.f2353f.t.setAlpha(1.0f);
            this.f2353f.t.setVisibility(0);
            return;
        }
        this.f2353f.t.setAlpha(0.0f);
        k kVar2 = this.f2353f;
        g0.q qVarB = g0.o.b(kVar2.t);
        qVarB.a(1.0f);
        kVar2.f2323w = qVarB;
        g0.q qVar = this.f2353f.f2323w;
        a aVar = new a();
        View view = qVar.f2956a.get();
        if (view != null) {
            qVar.e(view, aVar);
        }
    }
}
