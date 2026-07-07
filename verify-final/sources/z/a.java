package z;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    static {
        new ThreadLocal();
    }

    public static int a(int i3, int i5) {
        int iAlpha = Color.alpha(i5);
        int iAlpha2 = Color.alpha(i3);
        int i6 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i6, b(Color.red(i3), iAlpha2, Color.red(i5), iAlpha, i6), b(Color.green(i3), iAlpha2, Color.green(i5), iAlpha, i6), b(Color.blue(i3), iAlpha2, Color.blue(i5), iAlpha, i6));
    }

    public static int b(int i3, int i5, int i6, int i7, int i8) {
        if (i8 == 0) {
            return 0;
        }
        return (((255 - i5) * (i6 * i7)) + ((i3 * 255) * i5)) / (i8 * 255);
    }

    public static int c(int i3, int i5) {
        if (i5 < 0 || i5 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i3 & 16777215) | (i5 << 24);
    }
}
