package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f1942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f1943b;
    public final ColorStateList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f1944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v2.i f1946f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i3, v2.i iVar, Rect rect) {
        v2.e.k(rect.left);
        v2.e.k(rect.top);
        v2.e.k(rect.right);
        v2.e.k(rect.bottom);
        this.f1942a = rect;
        this.f1943b = colorStateList2;
        this.c = colorStateList;
        this.f1944d = colorStateList3;
        this.f1945e = i3;
        this.f1946f = iVar;
    }

    public static b a(Context context, int i3) {
        if (!(i3 != 0)) {
            throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, s.d.Q);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListA = s2.c.a(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListA2 = s2.c.a(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListA3 = s2.c.a(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        v2.i iVarA = v2.i.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new v2.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, iVarA, rect);
    }

    public void b(TextView textView) {
        v2.f fVar = new v2.f();
        v2.f fVar2 = new v2.f();
        fVar.setShapeAppearanceModel(this.f1946f);
        fVar2.setShapeAppearanceModel(this.f1946f);
        fVar.p(this.c);
        fVar.s(this.f1945e, this.f1944d);
        textView.setTextColor(this.f1943b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f1943b.withAlpha(30), fVar, fVar2);
        Rect rect = this.f1942a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        textView.setBackground(insetDrawable);
    }
}
