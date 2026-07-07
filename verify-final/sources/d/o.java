package d;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class o extends s.d {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ k f2355f0;

    public o(k kVar) {
        this.f2355f0 = kVar;
    }

    @Override // g0.r
    public void h(View view) {
        this.f2355f0.t.setAlpha(1.0f);
        this.f2355f0.f2323w.d(null);
        this.f2355f0.f2323w = null;
    }

    @Override // s.d, g0.r
    public void k(View view) {
        this.f2355f0.t.setVisibility(0);
        this.f2355f0.t.sendAccessibilityEvent(32);
        if (this.f2355f0.t.getParent() instanceof View) {
            View view2 = (View) this.f2355f0.t.getParent();
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            view2.requestApplyInsets();
        }
    }
}
