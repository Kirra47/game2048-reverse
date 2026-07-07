package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class y {
    public static int a(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z4) {
        if (lVar.x() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z4) {
            return Math.abs(lVar.Q(view) - lVar.Q(view2)) + 1;
        }
        return Math.min(sVar.l(), sVar.b(view2) - sVar.e(view));
    }

    public static int b(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z4, boolean z5) {
        if (lVar.x() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z5 ? Math.max(0, (wVar.b() - Math.max(lVar.Q(view), lVar.Q(view2))) - 1) : Math.max(0, Math.min(lVar.Q(view), lVar.Q(view2)));
        if (z4) {
            return Math.round((iMax * (Math.abs(sVar.b(view2) - sVar.e(view)) / (Math.abs(lVar.Q(view) - lVar.Q(view2)) + 1))) + (sVar.k() - sVar.e(view)));
        }
        return iMax;
    }

    public static int c(RecyclerView.w wVar, s sVar, View view, View view2, RecyclerView.l lVar, boolean z4) {
        if (lVar.x() == 0 || wVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z4) {
            return wVar.b();
        }
        return (int) (((sVar.b(view2) - sVar.e(view)) / (Math.abs(lVar.Q(view) - lVar.Q(view2)) + 1)) * wVar.b());
    }
}
