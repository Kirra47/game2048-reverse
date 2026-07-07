package w0;

import android.graphics.Rect;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import g0.k;
import g0.o;
import g0.t;

/* JADX INFO: loaded from: classes.dex */
public class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f4214a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPager f4215b;

    public b(ViewPager viewPager) {
        this.f4215b = viewPager;
    }

    @Override // g0.k
    public t a(View view, t tVar) {
        t tVarO = o.o(view, tVar);
        if (tVarO.f()) {
            return tVarO;
        }
        Rect rect = this.f4214a;
        rect.left = tVarO.b();
        rect.top = tVarO.d();
        rect.right = tVarO.c();
        rect.bottom = tVarO.a();
        int childCount = this.f4215b.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            t tVarE = o.e(this.f4215b.getChildAt(i3), tVarO);
            rect.left = Math.min(tVarE.b(), rect.left);
            rect.top = Math.min(tVarE.d(), rect.top);
            rect.right = Math.min(tVarE.c(), rect.right);
            rect.bottom = Math.min(tVarE.a(), rect.bottom);
        }
        return tVarO.g(rect.left, rect.top, rect.right, rect.bottom);
    }
}
