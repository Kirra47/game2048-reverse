package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1949b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f1950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f1951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f1952f;
    public final b g;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(s2.b.c(context, R.attr.materialCalendarStyle, g.class.getCanonicalName()), s.d.P);
        this.f1948a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.f1949b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListA = s2.c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f1950d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f1951e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f1952f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        new Paint().setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
