package s2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.z0;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static ColorStateList a(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (colorStateListA = e.a.a(context, resourceId)) == null) ? typedArray.getColorStateList(i3) : colorStateListA;
    }

    public static ColorStateList b(Context context, z0 z0Var, int i3) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!z0Var.f650b.hasValue(i3) || (resourceId = z0Var.f650b.getResourceId(i3, 0)) == 0 || (colorStateListA = e.a.a(context, resourceId)) == null) ? z0Var.c(i3) : colorStateListA;
    }

    public static Drawable c(Context context, TypedArray typedArray, int i3) {
        int resourceId;
        Drawable drawableB;
        return (!typedArray.hasValue(i3) || (resourceId = typedArray.getResourceId(i3, 0)) == 0 || (drawableB = e.a.b(context, resourceId)) == null) ? typedArray.getDrawable(i3) : drawableB;
    }

    public static boolean d(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean e(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
