package q2;

import android.graphics.PorterDuff;
import android.view.View;
import g0.q;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class n {

    public interface a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3739b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3740d;

        public b(int i3, int i5, int i6, int i7) {
            this.f3738a = i3;
            this.f3739b = i5;
            this.c = i6;
            this.f3740d = i7;
        }
    }

    public static boolean a(View view) {
        WeakHashMap<View, q> weakHashMap = g0.o.f2931a;
        return view.getLayoutDirection() == 1;
    }

    public static PorterDuff.Mode b(int i3, PorterDuff.Mode mode) {
        if (i3 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i3 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i3 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i3) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
