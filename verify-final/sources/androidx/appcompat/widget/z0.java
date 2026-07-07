package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import y.e;

/* JADX INFO: loaded from: classes.dex */
public class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f650b;
    public TypedValue c;

    public z0(Context context, TypedArray typedArray) {
        this.f649a = context;
        this.f650b = typedArray;
    }

    public static z0 p(Context context, AttributeSet attributeSet, int[] iArr) {
        return new z0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static z0 q(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i5) {
        return new z0(context, context.obtainStyledAttributes(attributeSet, iArr, i3, i5));
    }

    public boolean a(int i3, boolean z4) {
        return this.f650b.getBoolean(i3, z4);
    }

    public int b(int i3, int i5) {
        return this.f650b.getColor(i3, i5);
    }

    public ColorStateList c(int i3) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f650b.hasValue(i3) || (resourceId = this.f650b.getResourceId(i3, 0)) == 0 || (colorStateListA = e.a.a(this.f649a, resourceId)) == null) ? this.f650b.getColorStateList(i3) : colorStateListA;
    }

    public float d(int i3, float f5) {
        return this.f650b.getDimension(i3, f5);
    }

    public int e(int i3, int i5) {
        return this.f650b.getDimensionPixelOffset(i3, i5);
    }

    public int f(int i3, int i5) {
        return this.f650b.getDimensionPixelSize(i3, i5);
    }

    public Drawable g(int i3) {
        int resourceId;
        return (!this.f650b.hasValue(i3) || (resourceId = this.f650b.getResourceId(i3, 0)) == 0) ? this.f650b.getDrawable(i3) : e.a.b(this.f649a, resourceId);
    }

    public Drawable h(int i3) {
        int resourceId;
        Drawable drawableG;
        if (!this.f650b.hasValue(i3) || (resourceId = this.f650b.getResourceId(i3, 0)) == 0) {
            return null;
        }
        j jVarA = j.a();
        Context context = this.f649a;
        synchronized (jVarA) {
            drawableG = jVarA.f510a.g(context, resourceId, true);
        }
        return drawableG;
    }

    public Typeface i(int i3, int i5, e.a aVar) {
        int resourceId = this.f650b.getResourceId(i3, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.c == null) {
            this.c = new TypedValue();
        }
        Context context = this.f649a;
        TypedValue typedValue = this.c;
        if (context.isRestricted()) {
            return null;
        }
        return y.e.a(context, resourceId, typedValue, i5, aVar, null, true, false);
    }

    public int j(int i3, int i5) {
        return this.f650b.getInt(i3, i5);
    }

    public int k(int i3, int i5) {
        return this.f650b.getLayoutDimension(i3, i5);
    }

    public int l(int i3, int i5) {
        return this.f650b.getResourceId(i3, i5);
    }

    public String m(int i3) {
        return this.f650b.getString(i3);
    }

    public CharSequence n(int i3) {
        return this.f650b.getText(i3);
    }

    public boolean o(int i3) {
        return this.f650b.hasValue(i3);
    }
}
