package t0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class r extends q {
    public static boolean U = true;
    public static boolean V = true;

    @Override // v2.e
    @SuppressLint({"NewApi"})
    public void Z(View view, Matrix matrix) {
        if (U) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                U = false;
            }
        }
    }

    @Override // v2.e
    @SuppressLint({"NewApi"})
    public void a0(View view, Matrix matrix) {
        if (V) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                V = false;
            }
        }
    }
}
