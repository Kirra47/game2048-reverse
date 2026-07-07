package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.f;
import g0.o;
import g0.q;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import q2.k;
import q2.n;
import s.d;
import v2.e;
import v2.f;
import v2.i;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends f implements Checkable, m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f1838u = {R.attr.state_checkable};
    public static final int[] v = {R.attr.state_checked};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f2.a f1839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet<a> f1840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f1841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f1842k;
    public ColorStateList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f1843m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1844n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1845p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1846q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1847r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1848s;
    public int t;

    public interface a {
        void a(MaterialButton materialButton, boolean z4);
    }

    public interface b {
    }

    public static class c extends l0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1849h;

        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new c[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                c.class.getClassLoader();
            }
            this.f1849h = parcel.readInt() == 1;
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3359f, i3);
            parcel.writeInt(this.f1849h ? 1 : 0);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(z2.a.a(context, attributeSet, com.magicalstory.game2048.R.attr.materialButtonStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Button), attributeSet, com.magicalstory.game2048.R.attr.materialButtonStyle);
        this.f1840i = new LinkedHashSet<>();
        this.f1847r = false;
        this.f1848s = false;
        Context context2 = getContext();
        TypedArray typedArrayD = k.d(context2, attributeSet, d.N, com.magicalstory.game2048.R.attr.materialButtonStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f1846q = typedArrayD.getDimensionPixelSize(12, 0);
        this.f1842k = n.b(typedArrayD.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.l = s2.c.a(getContext(), typedArrayD, 14);
        this.f1843m = s2.c.c(getContext(), typedArrayD, 10);
        this.t = typedArrayD.getInteger(11, 1);
        this.f1844n = typedArrayD.getDimensionPixelSize(13, 0);
        f2.a aVar = new f2.a(this, i.b(context2, attributeSet, com.magicalstory.game2048.R.attr.materialButtonStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Button).a());
        this.f1839h = aVar;
        aVar.c = typedArrayD.getDimensionPixelOffset(1, 0);
        aVar.f2857d = typedArrayD.getDimensionPixelOffset(2, 0);
        aVar.f2858e = typedArrayD.getDimensionPixelOffset(3, 0);
        aVar.f2859f = typedArrayD.getDimensionPixelOffset(4, 0);
        if (typedArrayD.hasValue(8)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(8, -1);
            aVar.g = dimensionPixelSize;
            aVar.e(aVar.f2856b.e(dimensionPixelSize));
            aVar.f2866p = true;
        }
        aVar.f2860h = typedArrayD.getDimensionPixelSize(20, 0);
        aVar.f2861i = n.b(typedArrayD.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        aVar.f2862j = s2.c.a(getContext(), typedArrayD, 6);
        aVar.f2863k = s2.c.a(getContext(), typedArrayD, 19);
        aVar.l = s2.c.a(getContext(), typedArrayD, 16);
        aVar.f2867q = typedArrayD.getBoolean(5, false);
        aVar.f2869s = typedArrayD.getDimensionPixelSize(9, 0);
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(0)) {
            aVar.o = true;
            setSupportBackgroundTintList(aVar.f2862j);
            setSupportBackgroundTintMode(aVar.f2861i);
        } else {
            aVar.g();
        }
        setPaddingRelative(paddingStart + aVar.c, paddingTop + aVar.f2858e, paddingEnd + aVar.f2857d, paddingBottom + aVar.f2859f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.f1846q);
        g(this.f1843m != null);
    }

    private String getA11yClassName() {
        return (a() ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    public boolean a() {
        f2.a aVar = this.f1839h;
        return aVar != null && aVar.f2867q;
    }

    public final boolean b() {
        int i3 = this.t;
        return i3 == 3 || i3 == 4;
    }

    public final boolean c() {
        int i3 = this.t;
        return i3 == 1 || i3 == 2;
    }

    public final boolean d() {
        int i3 = this.t;
        return i3 == 16 || i3 == 32;
    }

    public final boolean e() {
        f2.a aVar = this.f1839h;
        return (aVar == null || aVar.o) ? false : true;
    }

    public final void f() {
        if (c()) {
            setCompoundDrawablesRelative(this.f1843m, null, null, null);
        } else if (b()) {
            setCompoundDrawablesRelative(null, null, this.f1843m, null);
        } else if (d()) {
            setCompoundDrawablesRelative(null, this.f1843m, null, null);
        }
    }

    public final void g(boolean z4) {
        Drawable drawable = this.f1843m;
        if (drawable != null) {
            Drawable drawableMutate = a0.a.g(drawable).mutate();
            this.f1843m = drawableMutate;
            drawableMutate.setTintList(this.l);
            PorterDuff.Mode mode = this.f1842k;
            if (mode != null) {
                this.f1843m.setTintMode(mode);
            }
            int intrinsicWidth = this.f1844n;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f1843m.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f1844n;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f1843m.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f1843m;
            int i3 = this.o;
            int i5 = this.f1845p;
            drawable2.setBounds(i3, i5, intrinsicWidth + i3, intrinsicHeight + i5);
        }
        if (z4) {
            f();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z5 = false;
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((c() && drawable3 != this.f1843m) || ((b() && drawable5 != this.f1843m) || (d() && drawable4 != this.f1843m))) {
            z5 = true;
        }
        if (z5) {
            f();
        }
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (e()) {
            return this.f1839h.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f1843m;
    }

    public int getIconGravity() {
        return this.t;
    }

    public int getIconPadding() {
        return this.f1846q;
    }

    public int getIconSize() {
        return this.f1844n;
    }

    public ColorStateList getIconTint() {
        return this.l;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f1842k;
    }

    public int getInsetBottom() {
        return this.f1839h.f2859f;
    }

    public int getInsetTop() {
        return this.f1839h.f2858e;
    }

    public ColorStateList getRippleColor() {
        if (e()) {
            return this.f1839h.l;
        }
        return null;
    }

    public i getShapeAppearanceModel() {
        if (e()) {
            return this.f1839h.f2856b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (e()) {
            return this.f1839h.f2863k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (e()) {
            return this.f1839h.f2860h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.f
    public ColorStateList getSupportBackgroundTintList() {
        return e() ? this.f1839h.f2862j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return e() ? this.f1839h.f2861i : super.getSupportBackgroundTintMode();
    }

    public final void h(int i3, int i5) {
        if (this.f1843m == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.o = 0;
                if (this.t == 16) {
                    this.f1845p = 0;
                    g(false);
                    return;
                }
                int intrinsicHeight = this.f1844n;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f1843m.getIntrinsicHeight();
                }
                int textHeight = (((((i5 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f1846q) - getPaddingBottom()) / 2;
                if (this.f1845p != textHeight) {
                    this.f1845p = textHeight;
                    g(false);
                }
                return;
            }
            return;
        }
        this.f1845p = 0;
        int i6 = this.t;
        if (i6 == 1 || i6 == 3) {
            this.o = 0;
            g(false);
            return;
        }
        int intrinsicWidth = this.f1844n;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f1843m.getIntrinsicWidth();
        }
        int textWidth = i3 - getTextWidth();
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        int paddingEnd = ((((textWidth - getPaddingEnd()) - intrinsicWidth) - this.f1846q) - getPaddingStart()) / 2;
        if ((getLayoutDirection() == 1) != (this.t == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.o != paddingEnd) {
            this.o = paddingEnd;
            g(false);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f1847r;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (e()) {
            e.S(this, this.f1839h.b());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (a()) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, f1838u);
        }
        if (isChecked()) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        f2.a aVar;
        super.onLayout(z4, i3, i5, i6, i7);
        if (Build.VERSION.SDK_INT != 21 || (aVar = this.f1839h) == null) {
            return;
        }
        int i8 = i7 - i5;
        int i9 = i6 - i3;
        Drawable drawable = aVar.f2864m;
        if (drawable != null) {
            drawable.setBounds(aVar.c, aVar.f2858e, i9 - aVar.f2857d, i8 - aVar.f2859f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f3359f);
        setChecked(cVar.f1849h);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f1849h = this.f1847r;
        return cVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i5, int i6, int i7) {
        super.onSizeChanged(i3, i5, i6, i7);
        h(i3, i5);
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
        super.onTextChanged(charSequence, i3, i5, i6);
        h(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        if (!e()) {
            super.setBackgroundColor(i3);
            return;
        }
        f2.a aVar = this.f1839h;
        if (aVar.b() != null) {
            aVar.b().setTint(i3);
        }
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (e()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            f2.a aVar = this.f1839h;
            aVar.o = true;
            aVar.f2855a.setSupportBackgroundTintList(aVar.f2862j);
            aVar.f2855a.setSupportBackgroundTintMode(aVar.f2861i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundResource(int i3) {
        setBackgroundDrawable(i3 != 0 ? e.a.b(getContext(), i3) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z4) {
        if (e()) {
            this.f1839h.f2867q = z4;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z4) {
        if (a() && isEnabled() && this.f1847r != z4) {
            this.f1847r = z4;
            refreshDrawableState();
            if (this.f1848s) {
                return;
            }
            this.f1848s = true;
            Iterator<a> it = this.f1840i.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.f1847r);
            }
            this.f1848s = false;
        }
    }

    public void setCornerRadius(int i3) {
        if (e()) {
            f2.a aVar = this.f1839h;
            if (aVar.f2866p && aVar.g == i3) {
                return;
            }
            aVar.g = i3;
            aVar.f2866p = true;
            aVar.e(aVar.f2856b.e(i3));
        }
    }

    public void setCornerRadiusResource(int i3) {
        if (e()) {
            setCornerRadius(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        if (e()) {
            v2.f fVarB = this.f1839h.b();
            f.b bVar = fVarB.f4100f;
            if (bVar.o != f5) {
                bVar.o = f5;
                fVarB.w();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f1843m != drawable) {
            this.f1843m = drawable;
            g(true);
            h(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i3) {
        if (this.t != i3) {
            this.t = i3;
            h(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i3) {
        if (this.f1846q != i3) {
            this.f1846q = i3;
            setCompoundDrawablePadding(i3);
        }
    }

    public void setIconResource(int i3) {
        setIcon(i3 != 0 ? e.a.b(getContext(), i3) : null);
    }

    public void setIconSize(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f1844n != i3) {
            this.f1844n = i3;
            g(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            g(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f1842k != mode) {
            this.f1842k = mode;
            g(false);
        }
    }

    public void setIconTintResource(int i3) {
        setIconTint(e.a.a(getContext(), i3));
    }

    public void setInsetBottom(int i3) {
        f2.a aVar = this.f1839h;
        aVar.f(aVar.f2858e, i3);
    }

    public void setInsetTop(int i3) {
        f2.a aVar = this.f1839h;
        aVar.f(i3, aVar.f2859f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f1841j = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z4) {
        b bVar = this.f1841j;
        if (bVar != null) {
            MaterialButtonToggleGroup.this.invalidate();
        }
        super.setPressed(z4);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (e()) {
            f2.a aVar = this.f1839h;
            if (aVar.l != colorStateList) {
                aVar.l = colorStateList;
                if (aVar.f2855a.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) aVar.f2855a.getBackground()).setColor(t2.a.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i3) {
        if (e()) {
            setRippleColor(e.a.a(getContext(), i3));
        }
    }

    @Override // v2.m
    public void setShapeAppearanceModel(i iVar) {
        if (!e()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f1839h.e(iVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z4) {
        if (e()) {
            f2.a aVar = this.f1839h;
            aVar.f2865n = z4;
            aVar.h();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (e()) {
            f2.a aVar = this.f1839h;
            if (aVar.f2863k != colorStateList) {
                aVar.f2863k = colorStateList;
                aVar.h();
            }
        }
    }

    public void setStrokeColorResource(int i3) {
        if (e()) {
            setStrokeColor(e.a.a(getContext(), i3));
        }
    }

    public void setStrokeWidth(int i3) {
        if (e()) {
            f2.a aVar = this.f1839h;
            if (aVar.f2860h != i3) {
                aVar.f2860h = i3;
                aVar.h();
            }
        }
    }

    public void setStrokeWidthResource(int i3) {
        if (e()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!e()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        f2.a aVar = this.f1839h;
        if (aVar.f2862j != colorStateList) {
            aVar.f2862j = colorStateList;
            if (aVar.b() != null) {
                aVar.b().setTintList(aVar.f2862j);
            }
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!e()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        f2.a aVar = this.f1839h;
        if (aVar.f2861i != mode) {
            aVar.f2861i = mode;
            if (aVar.b() == null || aVar.f2861i == null) {
                return;
            }
            aVar.b().setTintMode(aVar.f2861i);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f1847r);
    }
}
