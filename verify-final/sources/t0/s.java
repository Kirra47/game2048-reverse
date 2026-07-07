package t0;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class s extends r {
    public static boolean W = true;

    @Override // v2.e
    @SuppressLint({"NewApi"})
    public void Q(View view, int i3, int i5, int i6, int i7) {
        if (W) {
            try {
                view.setLeftTopRightBottom(i3, i5, i6, i7);
            } catch (NoSuchMethodError unused) {
                W = false;
            }
        }
    }
}
