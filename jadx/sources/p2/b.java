package p2;

import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f3572f;

    public b(d dVar) {
        this.f3572f = dVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        d dVar = this.f3572f;
        float rotation = dVar.f2036s.getRotation();
        if (dVar.f2031m == rotation) {
            return true;
        }
        dVar.f2031m = rotation;
        dVar.r();
        return true;
    }
}
