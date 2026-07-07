package b2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class d<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f1560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1561b;

    public d() {
        this.f1561b = 0;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1561b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v, int i3) {
        t(coordinatorLayout, v, i3);
        if (this.f1560a == null) {
            this.f1560a = new e(v);
        }
        e eVar = this.f1560a;
        eVar.f1563b = eVar.f1562a.getTop();
        eVar.c = eVar.f1562a.getLeft();
        this.f1560a.a();
        int i5 = this.f1561b;
        if (i5 == 0) {
            return true;
        }
        e eVar2 = this.f1560a;
        if (eVar2.f1564d != i5) {
            eVar2.f1564d = i5;
            eVar2.a();
        }
        this.f1561b = 0;
        return true;
    }

    public int s() {
        e eVar = this.f1560a;
        if (eVar != null) {
            return eVar.f1564d;
        }
        return 0;
    }

    public void t(CoordinatorLayout coordinatorLayout, V v, int i3) {
        coordinatorLayout.r(v, i3);
    }

    public boolean u(int i3) {
        e eVar = this.f1560a;
        if (eVar == null) {
            this.f1561b = i3;
            return false;
        }
        if (eVar.f1564d == i3) {
            return false;
        }
        eVar.f1564d = i3;
        eVar.a();
        return true;
    }
}
