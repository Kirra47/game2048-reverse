package d;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class o extends s.d {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ k f2341f0;

    public o(k kVar) {
        this.f2341f0 = kVar;
    }

    @Override // g0.r
    public void h(View view) {
        this.f2341f0.t.setAlpha(1.0f);
        this.f2341f0.f2309w.d(null);
        this.f2341f0.f2309w = null;
    }

    @Override // s.d, g0.r
    public void k(View view) {
        this.f2341f0.t.setVisibility(0);
        this.f2341f0.t.sendAccessibilityEvent(32);
        if (this.f2341f0.t.getParent() instanceof View) {
            View view2 = (View) this.f2341f0.t.getParent();
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            view2.requestApplyInsets();
        }
    }
}
