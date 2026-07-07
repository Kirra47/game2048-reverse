package m;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f3379a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f5, float f6, boolean z4) {
        if (!z4) {
            return f5;
        }
        return (float) (((1.0d - f3379a) * ((double) f6)) + ((double) f5));
    }

    public static float b(float f5, float f6, boolean z4) {
        float f7 = f5 * 1.5f;
        if (!z4) {
            return f7;
        }
        return (float) (((1.0d - f3379a) * ((double) f6)) + ((double) f7));
    }
}
