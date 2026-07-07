package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class o extends RecyclerView.v {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f1468k;
    public final DisplayMetrics l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1470n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f1466i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f1467j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1469m = false;
    public int o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1471p = 0;

    public o(Context context) {
        this.l = context.getResources().getDisplayMetrics();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    @Override // androidx.recyclerview.widget.RecyclerView.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(View view, RecyclerView.w wVar, RecyclerView.v.a aVar) {
        int i3;
        int iE;
        int i5;
        PointF pointF = this.f1468k;
        int iE2 = 0;
        if (pointF != null) {
            float f5 = pointF.x;
            i3 = f5 == 0.0f ? 0 : f5 > 0.0f ? 1 : -1;
        }
        RecyclerView.l lVar = this.c;
        if (lVar == null || !lVar.e()) {
            iE = 0;
        } else {
            RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
            iE = e(lVar.C(view) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin, lVar.F(view) + ((ViewGroup.MarginLayoutParams) mVar).rightMargin, lVar.N(), lVar.f1260n - lVar.O(), i3);
        }
        PointF pointF2 = this.f1468k;
        if (pointF2 != null) {
            float f6 = pointF2.y;
            i5 = f6 == 0.0f ? 0 : f6 > 0.0f ? 1 : -1;
        }
        RecyclerView.l lVar2 = this.c;
        if (lVar2 != null && lVar2.f()) {
            RecyclerView.m mVar2 = (RecyclerView.m) view.getLayoutParams();
            iE2 = e(lVar2.G(view) - ((ViewGroup.MarginLayoutParams) mVar2).topMargin, lVar2.A(view) + ((ViewGroup.MarginLayoutParams) mVar2).bottomMargin, lVar2.P(), lVar2.o - lVar2.M(), i5);
        }
        int iCeil = (int) Math.ceil(((double) g((int) Math.sqrt((iE2 * iE2) + (iE * iE)))) / 0.3356d);
        if (iCeil > 0) {
            aVar.b(-iE, -iE2, iCeil, this.f1467j);
        }
    }

    public int e(int i3, int i5, int i6, int i7, int i8) {
        if (i8 == -1) {
            return i6 - i3;
        }
        if (i8 != 0) {
            if (i8 == 1) {
                return i7 - i5;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i9 = i6 - i3;
        if (i9 > 0) {
            return i9;
        }
        int i10 = i7 - i5;
        if (i10 < 0) {
            return i10;
        }
        return 0;
    }

    public float f(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int g(int i3) {
        float fAbs = Math.abs(i3);
        if (!this.f1469m) {
            this.f1470n = f(this.l);
            this.f1469m = true;
        }
        return (int) Math.ceil(fAbs * this.f1470n);
    }
}
