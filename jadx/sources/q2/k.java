package q2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f3734a = {R.attr.colorPrimary};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f3735b = {R.attr.colorPrimaryVariant};

    public static void a(Context context, AttributeSet attributeSet, int i3, int i5) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3811e0, i3, i5);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z4) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                c(context, f3735b, "Theme.MaterialComponents");
            }
        }
        c(context, f3734a, "Theme.AppCompat");
    }

    public static void b(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i5, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3811e0, i3, i5);
        boolean z4 = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 != null && iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i3, i5);
            for (int i6 : iArr2) {
                if (typedArrayObtainStyledAttributes2.getResourceId(i6, -1) == -1) {
                    typedArrayObtainStyledAttributes2.recycle();
                    break;
                }
            }
            typedArrayObtainStyledAttributes2.recycle();
            z4 = true;
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z4 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!z4) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    public static void c(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        boolean z4 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= iArr.length) {
                typedArrayObtainStyledAttributes.recycle();
                z4 = true;
                break;
            } else {
                if (!typedArrayObtainStyledAttributes.hasValue(i3)) {
                    typedArrayObtainStyledAttributes.recycle();
                    break;
                }
                i3++;
            }
        }
        if (!z4) {
            throw new IllegalArgumentException(androidx.activity.result.a.j("The style on this component requires your app theme to be ", str, " (or a descendant)."));
        }
    }

    public static TypedArray d(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i5, int... iArr2) {
        a(context, attributeSet, i3, i5);
        b(context, attributeSet, iArr, i3, i5, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i3, i5);
    }
}
