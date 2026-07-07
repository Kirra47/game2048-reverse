package t0;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class u extends t {
    @Override // t0.q, v2.e
    public float I(View view) {
        return view.getTransitionAlpha();
    }

    @Override // t0.s, v2.e
    public void Q(View view, int i3, int i5, int i6, int i7) {
        view.setLeftTopRightBottom(i3, i5, i6, i7);
    }

    @Override // t0.q, v2.e
    public void T(View view, float f5) {
        view.setTransitionAlpha(f5);
    }

    @Override // t0.t, v2.e
    public void U(View view, int i3) {
        view.setTransitionVisibility(i3);
    }

    @Override // t0.r, v2.e
    public void Z(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // t0.r, v2.e
    public void a0(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
