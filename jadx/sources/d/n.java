package d;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class n implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f2339f;

    public class a extends s.d {
        public a() {
        }

        @Override // g0.r
        public void h(View view) {
            n.this.f2339f.t.setAlpha(1.0f);
            n.this.f2339f.f2309w.d(null);
            n.this.f2339f.f2309w = null;
        }

        @Override // s.d, g0.r
        public void k(View view) {
            n.this.f2339f.t.setVisibility(0);
        }
    }

    public n(k kVar) {
        this.f2339f = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f2339f;
        kVar.f2308u.showAtLocation(kVar.t, 55, 0, 0);
        this.f2339f.I();
        if (!this.f2339f.V()) {
            this.f2339f.t.setAlpha(1.0f);
            this.f2339f.t.setVisibility(0);
            return;
        }
        this.f2339f.t.setAlpha(0.0f);
        k kVar2 = this.f2339f;
        g0.q qVarB = g0.o.b(kVar2.t);
        qVarB.a(1.0f);
        kVar2.f2309w = qVarB;
        g0.q qVar = this.f2339f.f2309w;
        a aVar = new a();
        View view = qVar.f2942a.get();
        if (view != null) {
            qVar.e(view, aVar);
        }
    }
}
