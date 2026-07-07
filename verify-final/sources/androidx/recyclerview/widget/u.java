package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class u extends a0 {
    public s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f1476d;

    @Override // androidx.recyclerview.widget.a0
    public int[] a(RecyclerView.l lVar, View view) {
        int[] iArr = new int[2];
        if (lVar.e()) {
            iArr[0] = c(view, e(lVar));
        } else {
            iArr[0] = 0;
        }
        if (lVar.f()) {
            iArr[1] = c(view, f(lVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final int c(View view, s sVar) {
        return ((sVar.c(view) / 2) + sVar.e(view)) - ((sVar.l() / 2) + sVar.k());
    }

    public final View d(RecyclerView.l lVar, s sVar) {
        int iX = lVar.x();
        View view = null;
        if (iX == 0) {
            return null;
        }
        int iL = (sVar.l() / 2) + sVar.k();
        int i3 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < iX; i5++) {
            View viewW = lVar.w(i5);
            int iAbs = Math.abs(((sVar.c(viewW) / 2) + sVar.e(viewW)) - iL);
            if (iAbs < i3) {
                view = viewW;
                i3 = iAbs;
            }
        }
        return view;
    }

    public final s e(RecyclerView.l lVar) {
        s sVar = this.f1476d;
        if (sVar == null || sVar.f1473a != lVar) {
            this.f1476d = new q(lVar);
        }
        return this.f1476d;
    }

    public final s f(RecyclerView.l lVar) {
        s sVar = this.c;
        if (sVar == null || sVar.f1473a != lVar) {
            this.c = new r(lVar);
        }
        return this.c;
    }
}
