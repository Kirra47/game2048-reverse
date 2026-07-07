package t0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class t extends s {
    public static boolean X = true;

    @Override // v2.e
    @SuppressLint({"NewApi"})
    public void U(View view, int i3) {
        if (Build.VERSION.SDK_INT == 28) {
            super.U(view, i3);
        } else if (X) {
            try {
                view.setTransitionVisibility(i3);
            } catch (NoSuchMethodError unused) {
                X = false;
            }
        }
    }
}
