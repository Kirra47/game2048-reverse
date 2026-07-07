package t0;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class q extends v2.e {
    public static boolean T = true;

    @Override // v2.e
    @SuppressLint({"NewApi"})
    public float I(View view) {
        if (T) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                T = false;
            }
        }
        return view.getAlpha();
    }

    @Override // v2.e
    public void O(View view) {
    }

    @Override // v2.e
    @SuppressLint({"NewApi"})
    public void T(View view, float f5) {
        if (T) {
            try {
                view.setTransitionAlpha(f5);
                return;
            } catch (NoSuchMethodError unused) {
                T = false;
            }
        }
        view.setAlpha(f5);
    }

    @Override // v2.e
    public void p(View view) {
    }
}
