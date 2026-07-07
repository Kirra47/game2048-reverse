package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.d;
import androidx.appcompat.widget.g;
import com.google.android.material.chip.a;
import g0.o;
import g0.q;
import h0.b;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import q2.k;
import s2.c;
import v2.e;
import v2.f;
import v2.i;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends g implements a.InterfaceC0016a, m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.material.chip.a f1868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InsetDrawable f1869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RippleDrawable f1870k;
    public View.OnClickListener l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f1871m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1872n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1873p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1874q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1875r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1876s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f1877u;
    public final Rect v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f1878w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d f1879x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Rect f1866y = new Rect();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f1867z = {R.attr.state_selected};
    public static final int[] A = {R.attr.state_checkable};

    public class a extends d {
        public a() {
        }

        @Override // androidx.activity.result.d
        public void o(int i3) {
        }

        @Override // androidx.activity.result.d
        public void p(Typeface typeface, boolean z4) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.f1868i;
            chip.setText(aVar.J0 ? aVar.K : chip.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class b extends m0.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // m0.a
        public void m(List<Integer> list) {
            boolean z4 = false;
            list.add(0);
            Chip chip = Chip.this;
            Rect rect = Chip.f1866y;
            if (chip.e()) {
                Chip chip2 = Chip.this;
                com.google.android.material.chip.a aVar = chip2.f1868i;
                if (aVar != null && aVar.Q) {
                    z4 = true;
                }
                if (!z4 || chip2.l == null) {
                    return;
                }
                list.add(1);
            }
        }

        @Override // m0.a
        public boolean p(int i3, int i5, Bundle bundle) {
            boolean z4 = false;
            if (i5 == 16) {
                if (i3 == 0) {
                    return Chip.this.performClick();
                }
                if (i3 == 1) {
                    Chip chip = Chip.this;
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.l;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z4 = true;
                    }
                    chip.f1877u.u(1, 1);
                }
            }
            return z4;
        }

        @Override // m0.a
        public void q(h0.b bVar) {
            bVar.f3054a.setCheckable(Chip.this.f());
            bVar.f3054a.setClickable(Chip.this.isClickable());
            if (Chip.this.f() || Chip.this.isClickable()) {
                bVar.f3054a.setClassName(Chip.this.f() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                bVar.f3054a.setClassName("android.view.View");
            }
            CharSequence text = Chip.this.getText();
            if (Build.VERSION.SDK_INT >= 23) {
                bVar.f3054a.setText(text);
            } else {
                bVar.f3054a.setContentDescription(text);
            }
        }

        @Override // m0.a
        public void r(int i3, h0.b bVar) {
            if (i3 != 1) {
                bVar.f3054a.setContentDescription("");
                bVar.f3054a.setBoundsInParent(Chip.f1866y);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                closeIconContentDescription = context.getString(com.magicalstory.game2048.R.string.mtrl_chip_close_icon_content_description, objArr).trim();
            }
            bVar.f3054a.setContentDescription(closeIconContentDescription);
            bVar.f3054a.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
            bVar.a(b.a.f3056e);
            bVar.f3054a.setEnabled(Chip.this.isEnabled());
        }

        @Override // m0.a
        public void s(int i3, boolean z4) {
            if (i3 == 1) {
                Chip chip = Chip.this;
                chip.f1874q = z4;
                chip.refreshDrawableState();
            }
        }

        public int w(float f5, float f6) {
            Chip chip = Chip.this;
            Rect rect = Chip.f1866y;
            return (chip.e() && Chip.this.getCloseIconTouchBounds().contains(f5, f6)) ? 1 : 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x034c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Chip(Context context, AttributeSet attributeSet) {
        TextUtils.TruncateAt truncateAt;
        boolean zHasValue;
        int resourceId;
        super(z2.a.a(context, attributeSet, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.magicalstory.game2048.R.attr.chipStyle);
        this.v = new Rect();
        this.f1878w = new RectF();
        this.f1879x = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        com.google.android.material.chip.a aVar = new com.google.android.material.chip.a(context2, attributeSet, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
        Context context3 = aVar.f1902k0;
        int[] iArr = s.d.E;
        TypedArray typedArrayD = k.d(context3, attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        aVar.L0 = typedArrayD.hasValue(37);
        ColorStateList colorStateListA = c.a(aVar.f1902k0, typedArrayD, 24);
        if (aVar.D != colorStateListA) {
            aVar.D = colorStateListA;
            aVar.onStateChange(aVar.getState());
        }
        aVar.O(c.a(aVar.f1902k0, typedArrayD, 11));
        aVar.V(typedArrayD.getDimension(19, 0.0f));
        if (typedArrayD.hasValue(12)) {
            aVar.P(typedArrayD.getDimension(12, 0.0f));
        }
        aVar.X(c.a(aVar.f1902k0, typedArrayD, 22));
        aVar.Y(typedArrayD.getDimension(23, 0.0f));
        aVar.i0(c.a(aVar.f1902k0, typedArrayD, 36));
        aVar.j0(typedArrayD.getText(5));
        s2.d dVar = (!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new s2.d(aVar.f1902k0, resourceId);
        dVar.f3854k = typedArrayD.getDimension(1, dVar.f3854k);
        aVar.k0(dVar);
        int i3 = typedArrayD.getInt(3, 0);
        if (i3 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                aVar.U(typedArrayD.getBoolean(18, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    aVar.U(typedArrayD.getBoolean(15, false));
                }
                aVar.R(c.c(aVar.f1902k0, typedArrayD, 14));
                if (typedArrayD.hasValue(17)) {
                    aVar.T(c.a(aVar.f1902k0, typedArrayD, 17));
                }
                aVar.S(typedArrayD.getDimension(16, -1.0f));
                aVar.f0(typedArrayD.getBoolean(31, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    aVar.f0(typedArrayD.getBoolean(26, false));
                }
                aVar.Z(c.c(aVar.f1902k0, typedArrayD, 25));
                aVar.e0(c.a(aVar.f1902k0, typedArrayD, 30));
                aVar.b0(typedArrayD.getDimension(28, 0.0f));
                aVar.K(typedArrayD.getBoolean(6, false));
                aVar.N(typedArrayD.getBoolean(10, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    aVar.N(typedArrayD.getBoolean(8, false));
                }
                aVar.L(c.c(aVar.f1902k0, typedArrayD, 7));
                if (typedArrayD.hasValue(9)) {
                    aVar.M(c.a(aVar.f1902k0, typedArrayD, 9));
                }
                aVar.f1892a0 = a2.g.a(aVar.f1902k0, typedArrayD, 39);
                aVar.f1893b0 = a2.g.a(aVar.f1902k0, typedArrayD, 33);
                aVar.W(typedArrayD.getDimension(21, 0.0f));
                aVar.h0(typedArrayD.getDimension(35, 0.0f));
                aVar.g0(typedArrayD.getDimension(34, 0.0f));
                aVar.m0(typedArrayD.getDimension(41, 0.0f));
                aVar.l0(typedArrayD.getDimension(40, 0.0f));
                aVar.c0(typedArrayD.getDimension(29, 0.0f));
                aVar.a0(typedArrayD.getDimension(27, 0.0f));
                aVar.Q(typedArrayD.getDimension(13, 0.0f));
                aVar.K0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
                typedArrayD.recycle();
                k.a(context2, attributeSet, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
                k.b(context2, attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
                this.f1875r = typedArrayObtainStyledAttributes.getBoolean(32, false);
                this.t = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
                typedArrayObtainStyledAttributes.recycle();
                setChipDrawable(aVar);
                aVar.o(getElevation());
                k.a(context2, attributeSet, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
                k.b(context2, attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
                if (Build.VERSION.SDK_INT < 23) {
                    setTextColor(c.a(context2, typedArrayObtainStyledAttributes2, 2));
                }
                zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
                typedArrayObtainStyledAttributes2.recycle();
                this.f1877u = new b(this);
                h();
                if (!zHasValue) {
                    setOutlineProvider(new i2.a(this));
                }
                setChecked(this.f1872n);
                setText(aVar.K);
                setEllipsize(aVar.I0);
                k();
                if (!this.f1868i.J0) {
                    setLines(1);
                    setHorizontallyScrolling(true);
                }
                setGravity(8388627);
                j();
                if (this.f1875r) {
                    setMinHeight(this.t);
                }
                this.f1876s = getLayoutDirection();
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        aVar.I0 = truncateAt;
        aVar.U(typedArrayD.getBoolean(18, false));
        if (attributeSet != null) {
            aVar.U(typedArrayD.getBoolean(15, false));
        }
        aVar.R(c.c(aVar.f1902k0, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
        }
        aVar.S(typedArrayD.getDimension(16, -1.0f));
        aVar.f0(typedArrayD.getBoolean(31, false));
        if (attributeSet != null) {
            aVar.f0(typedArrayD.getBoolean(26, false));
        }
        aVar.Z(c.c(aVar.f1902k0, typedArrayD, 25));
        aVar.e0(c.a(aVar.f1902k0, typedArrayD, 30));
        aVar.b0(typedArrayD.getDimension(28, 0.0f));
        aVar.K(typedArrayD.getBoolean(6, false));
        aVar.N(typedArrayD.getBoolean(10, false));
        if (attributeSet != null) {
            aVar.N(typedArrayD.getBoolean(8, false));
        }
        aVar.L(c.c(aVar.f1902k0, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
        }
        aVar.f1892a0 = a2.g.a(aVar.f1902k0, typedArrayD, 39);
        aVar.f1893b0 = a2.g.a(aVar.f1902k0, typedArrayD, 33);
        aVar.W(typedArrayD.getDimension(21, 0.0f));
        aVar.h0(typedArrayD.getDimension(35, 0.0f));
        aVar.g0(typedArrayD.getDimension(34, 0.0f));
        aVar.m0(typedArrayD.getDimension(41, 0.0f));
        aVar.l0(typedArrayD.getDimension(40, 0.0f));
        aVar.c0(typedArrayD.getDimension(29, 0.0f));
        aVar.a0(typedArrayD.getDimension(27, 0.0f));
        aVar.Q(typedArrayD.getDimension(13, 0.0f));
        aVar.K0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayD.recycle();
        k.a(context2, attributeSet, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
        k.b(context2, attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
        this.f1875r = typedArrayObtainStyledAttributes3.getBoolean(32, false);
        this.t = (int) Math.ceil(typedArrayObtainStyledAttributes3.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes3.recycle();
        setChipDrawable(aVar);
        aVar.o(getElevation());
        k.a(context2, attributeSet, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
        k.b(context2, attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes22 = context2.obtainStyledAttributes(attributeSet, iArr, com.magicalstory.game2048.R.attr.chipStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_Chip_Action);
        if (Build.VERSION.SDK_INT < 23) {
        }
        zHasValue = typedArrayObtainStyledAttributes22.hasValue(37);
        typedArrayObtainStyledAttributes22.recycle();
        this.f1877u = new b(this);
        h();
        if (!zHasValue) {
        }
        setChecked(this.f1872n);
        setText(aVar.K);
        setEllipsize(aVar.I0);
        k();
        if (!this.f1868i.J0) {
        }
        setGravity(8388627);
        j();
        if (this.f1875r) {
        }
        this.f1876s = getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f1878w.setEmpty();
        if (e() && this.l != null) {
            com.google.android.material.chip.a aVar = this.f1868i;
            aVar.B(aVar.getBounds(), this.f1878w);
        }
        return this.f1878w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.v.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.v;
    }

    private s2.d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.q0.f3732f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z4) {
        if (this.f1873p != z4) {
            this.f1873p = z4;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z4) {
        if (this.o != z4) {
            this.o = z4;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0016a
    public void a() {
        d(this.t);
        requestLayout();
        invalidateOutline();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(int i3) {
        this.t = i3;
        if (!this.f1875r) {
            if (this.f1869j != null) {
                g();
            } else {
                int[] iArr = t2.a.f3967a;
                i();
            }
            return false;
        }
        int iMax = Math.max(0, i3 - ((int) this.f1868i.F));
        int iMax2 = Math.max(0, i3 - this.f1868i.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f1869j != null) {
                g();
            } else {
                int[] iArr2 = t2.a.f3967a;
                i();
            }
            return false;
        }
        int i5 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i6 = iMax > 0 ? iMax / 2 : 0;
        if (this.f1869j != null) {
            Rect rect = new Rect();
            this.f1869j.getPadding(rect);
            if (rect.top != i6 || rect.bottom != i6 || rect.left != i5 || rect.right != i5) {
                if (getMinHeight() != i3) {
                    setMinHeight(i3);
                }
                if (getMinWidth() != i3) {
                    setMinWidth(i3);
                }
                this.f1869j = new InsetDrawable((Drawable) this.f1868i, i5, i6, i5, i6);
            }
        }
        int[] iArr3 = t2.a.f3967a;
        i();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        Field declaredField;
        boolean z4;
        boolean z5;
        int i3;
        if (motionEvent.getAction() == 10) {
            try {
                declaredField = m0.a.class.getDeclaredField("m");
                declaredField.setAccessible(true);
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e5) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e5);
            }
            if (((Integer) declaredField.get(this.f1877u)).intValue() != Integer.MIN_VALUE) {
                Method declaredMethod = m0.a.class.getDeclaredMethod("v", Integer.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f1877u, Integer.MIN_VALUE);
                z4 = true;
            } else {
                z4 = false;
            }
        }
        if (!z4) {
            b bVar = this.f1877u;
            if (bVar.f3385h.isEnabled() && bVar.f3385h.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    int iW = bVar.w(motionEvent.getX(), motionEvent.getY());
                    int i5 = bVar.f3389m;
                    if (i5 != iW) {
                        bVar.f3389m = iW;
                        bVar.u(iW, 128);
                        bVar.u(i5, 256);
                    }
                    if (iW != Integer.MIN_VALUE) {
                        z5 = true;
                    }
                } else {
                    if (action == 10 && (i3 = bVar.f3389m) != Integer.MIN_VALUE) {
                        if (i3 != Integer.MIN_VALUE) {
                            bVar.f3389m = Integer.MIN_VALUE;
                            bVar.u(Integer.MIN_VALUE, 128);
                            bVar.u(i3, 256);
                        }
                        z5 = true;
                    }
                    z5 = false;
                }
                if (z5) {
                }
            } else {
                z5 = false;
                if (z5 && !super.dispatchHoverEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        b bVar = this.f1877u;
        Objects.requireNonNull(bVar);
        boolean zN = false;
        int i3 = 0;
        zN = false;
        zN = false;
        zN = false;
        zN = false;
        zN = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i5 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i5 = 33;
                                } else if (keyCode == 21) {
                                    i5 = 17;
                                } else if (keyCode != 22) {
                                    i5 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z4 = false;
                                while (i3 < repeatCount && bVar.n(i5, null)) {
                                    i3++;
                                    z4 = true;
                                }
                                zN = z4;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                int i6 = bVar.l;
                                if (i6 != Integer.MIN_VALUE) {
                                    bVar.p(i6, 16, null);
                                }
                                zN = true;
                            }
                            break;
                    }
                }
            } else if (keyEvent.hasNoModifiers()) {
                zN = bVar.n(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zN = bVar.n(1, null);
            }
        }
        if (!zN || this.f1877u.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f1868i;
        boolean zD0 = false;
        int i3 = 0;
        zD0 = false;
        if (aVar != null && com.google.android.material.chip.a.H(aVar.R)) {
            com.google.android.material.chip.a aVar2 = this.f1868i;
            ?? IsEnabled = isEnabled();
            int i5 = IsEnabled;
            if (this.f1874q) {
                i5 = IsEnabled + 1;
            }
            int i6 = i5;
            if (this.f1873p) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (this.o) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (isChecked()) {
                i8 = i7 + 1;
            }
            int[] iArr = new int[i8];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i3 = 1;
            }
            if (this.f1874q) {
                iArr[i3] = 16842908;
                i3++;
            }
            if (this.f1873p) {
                iArr[i3] = 16843623;
                i3++;
            }
            if (this.o) {
                iArr[i3] = 16842919;
                i3++;
            }
            if (isChecked()) {
                iArr[i3] = 16842913;
            }
            zD0 = aVar2.d0(iArr);
        }
        if (zD0) {
            invalidate();
        }
    }

    public final boolean e() {
        com.google.android.material.chip.a aVar = this.f1868i;
        return (aVar == null || aVar.E() == null) ? false : true;
    }

    public boolean f() {
        com.google.android.material.chip.a aVar = this.f1868i;
        return aVar != null && aVar.W;
    }

    public final void g() {
        if (this.f1869j != null) {
            this.f1869j = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            int[] iArr = t2.a.f3967a;
            i();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f1869j;
        return insetDrawable == null ? this.f1868i : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.Y;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.Z;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.E;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return Math.max(0.0f, aVar.D());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f1868i;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1901j0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null || (drawable = aVar.M) == 0) {
            return null;
        }
        return drawable instanceof a0.c ? ((a0.c) drawable).a() : drawable;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.O;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.N;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.F;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1894c0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.H;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.I;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.E();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.V;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1900i0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.U;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1899h0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.T;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.I0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        b bVar = this.f1877u;
        if (bVar.l == 1 || bVar.f3388k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public a2.g getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1893b0;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1896e0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1895d0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.J;
        }
        return null;
    }

    public i getShapeAppearanceModel() {
        return this.f1868i.f4100f.f4117a;
    }

    public a2.g getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1892a0;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1898g0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            return aVar.f1897f0;
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        b bVar;
        if (e()) {
            com.google.android.material.chip.a aVar = this.f1868i;
            if ((aVar != null && aVar.Q) && this.l != null) {
                bVar = this.f1877u;
            }
        } else {
            bVar = null;
        }
        o.t(this, bVar);
    }

    public final void i() {
        this.f1870k = new RippleDrawable(t2.a.b(this.f1868i.J), getBackgroundDrawable(), null);
        this.f1868i.n0(false);
        RippleDrawable rippleDrawable = this.f1870k;
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        setBackground(rippleDrawable);
        j();
    }

    public final void j() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f1868i) == null) {
            return;
        }
        int iC = (int) (aVar.C() + aVar.f1901j0 + aVar.f1898g0);
        com.google.android.material.chip.a aVar2 = this.f1868i;
        int iZ = (int) (aVar2.z() + aVar2.f1894c0 + aVar2.f1897f0);
        if (this.f1869j != null) {
            Rect rect = new Rect();
            this.f1869j.getPadding(rect);
            iZ += rect.left;
            iC += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        setPaddingRelative(iZ, paddingTop, iC, paddingBottom);
    }

    public final void k() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        s2.d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.c(getContext(), paint, this.f1879x);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e.S(this, this.f1868i);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(iArrOnCreateDrawableState, f1867z);
        }
        if (f()) {
            CheckBox.mergeDrawableStates(iArrOnCreateDrawableState, A);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z4, int i3, Rect rect) {
        super.onFocusChanged(z4, i3, rect);
        b bVar = this.f1877u;
        int i5 = bVar.l;
        if (i5 != Integer.MIN_VALUE) {
            bVar.k(i5);
        }
        if (z4) {
            bVar.n(i3, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean zContains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                zContains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(zContains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName((f() || isClickable()) ? f() ? "android.widget.CompoundButton" : "android.widget.Button" : "android.view.View");
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.f3706h) {
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    if (i5 >= chipGroup.getChildCount()) {
                        i6 = -1;
                        break;
                    }
                    if (chipGroup.getChildAt(i5) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i5)) == this) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    i5++;
                }
                i3 = i6;
            } else {
                i3 = -1;
            }
            Object tag = getTag(com.magicalstory.game2048.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) b.c.a(!(tag instanceof Integer) ? -1 : ((Integer) tag).intValue(), 1, i3, 1, false, isChecked()).f3066a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i3) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        if (this.f1876s != i3) {
            this.f1876s = i3;
            j();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L25;
     */
    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.o) {
                        if (!zContains) {
                            setCloseIconPressed(false);
                        }
                        z4 = true;
                    }
                }
                z4 = false;
            } else {
                if (this.o) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.l;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.f1877u.u(1, 1);
                    z4 = true;
                }
                setCloseIconPressed(false);
            }
            z4 = false;
            setCloseIconPressed(false);
        } else {
            if (zContains) {
                setCloseIconPressed(true);
                z4 = true;
            }
            z4 = false;
        }
        return z4 || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f1870k) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f1870k) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.g, android.view.View
    public void setBackgroundResource(int i3) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z4) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.K(z4);
        }
    }

    public void setCheckableResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.K(aVar.f1902k0.getResources().getBoolean(i3));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null) {
            this.f1872n = z4;
            return;
        }
        if (aVar.W) {
            boolean zIsChecked = isChecked();
            super.setChecked(z4);
            if (zIsChecked == z4 || (onCheckedChangeListener = this.f1871m) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z4);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.L(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z4) {
        setCheckedIconVisible(z4);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i3) {
        setCheckedIconVisible(i3);
    }

    public void setCheckedIconResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.L(e.a.b(aVar.f1902k0, i3));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.M(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.M(e.a.a(aVar.f1902k0, i3));
        }
    }

    public void setCheckedIconVisible(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.N(aVar.f1902k0.getResources().getBoolean(i3));
        }
    }

    public void setCheckedIconVisible(boolean z4) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.N(z4);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null || aVar.E == colorStateList) {
            return;
        }
        aVar.E = colorStateList;
        aVar.onStateChange(aVar.getState());
    }

    public void setChipBackgroundColorResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.O(e.a.a(aVar.f1902k0, i3));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.P(f5);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.P(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setChipDrawable(com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f1868i;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.H0 = new WeakReference<>(null);
            }
            this.f1868i = aVar;
            aVar.J0 = false;
            Objects.requireNonNull(aVar);
            aVar.H0 = new WeakReference<>(this);
            d(this.t);
        }
    }

    public void setChipEndPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null || aVar.f1901j0 == f5) {
            return;
        }
        aVar.f1901j0 = f5;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setChipEndPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.Q(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.R(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z4) {
        setChipIconVisible(z4);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i3) {
        setChipIconVisible(i3);
    }

    public void setChipIconResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.R(e.a.b(aVar.f1902k0, i3));
        }
    }

    public void setChipIconSize(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.S(f5);
        }
    }

    public void setChipIconSizeResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.S(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.T(colorStateList);
        }
    }

    public void setChipIconTintResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.T(e.a.a(aVar.f1902k0, i3));
        }
    }

    public void setChipIconVisible(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.U(aVar.f1902k0.getResources().getBoolean(i3));
        }
    }

    public void setChipIconVisible(boolean z4) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.U(z4);
        }
    }

    public void setChipMinHeight(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null || aVar.F == f5) {
            return;
        }
        aVar.F = f5;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setChipMinHeightResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.V(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setChipStartPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null || aVar.f1894c0 == f5) {
            return;
        }
        aVar.f1894c0 = f5;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setChipStartPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.W(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.X(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.X(e.a.a(aVar.f1902k0, i3));
        }
    }

    public void setChipStrokeWidth(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.Y(f5);
        }
    }

    public void setChipStrokeWidthResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.Y(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i3) {
        setText(getResources().getString(i3));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.Z(drawable);
        }
        h();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null || aVar.V == charSequence) {
            return;
        }
        e0.a aVarC = e0.a.c();
        aVar.V = aVarC.d(charSequence, aVarC.c, true);
        aVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z4) {
        setCloseIconVisible(z4);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i3) {
        setCloseIconVisible(i3);
    }

    public void setCloseIconEndPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.a0(f5);
        }
    }

    public void setCloseIconEndPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.a0(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.Z(e.a.b(aVar.f1902k0, i3));
        }
        h();
    }

    public void setCloseIconSize(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.b0(f5);
        }
    }

    public void setCloseIconSizeResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.b0(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconStartPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.c0(f5);
        }
    }

    public void setCloseIconStartPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.c0(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.e0(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.e0(e.a.a(aVar.f1902k0, i3));
        }
    }

    public void setCloseIconVisible(int i3) {
        setCloseIconVisible(getResources().getBoolean(i3));
    }

    public void setCloseIconVisible(boolean z4) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.f0(z4);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i5, int i6, int i7) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i3, i5, i6, i7);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i3, int i5, int i6, int i7) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i3, i5, i6, i7);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            f.b bVar = aVar.f4100f;
            if (bVar.o != f5) {
                bVar.o = f5;
                aVar.w();
            }
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f1868i == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.I0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z4) {
        this.f1875r = z4;
        d(this.t);
    }

    @Override // android.widget.TextView
    public void setGravity(int i3) {
        if (i3 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i3);
        }
    }

    public void setHideMotionSpec(a2.g gVar) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.f1893b0 = gVar;
        }
    }

    public void setHideMotionSpecResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.f1893b0 = a2.g.b(aVar.f1902k0, i3);
        }
    }

    public void setIconEndPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.g0(f5);
        }
    }

    public void setIconEndPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.g0(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setIconStartPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.h0(f5);
        }
    }

    public void setIconStartPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.h0(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
        if (this.f1868i == null) {
            return;
        }
        super.setLayoutDirection(i3);
    }

    @Override // android.widget.TextView
    public void setLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i3) {
        super.setMaxWidth(i3);
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.K0 = i3;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i3);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f1871m = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.l = onClickListener;
        h();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.i0(colorStateList);
        }
        if (this.f1868i.F0) {
            return;
        }
        i();
    }

    public void setRippleColorResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.i0(e.a.a(aVar.f1902k0, i3));
            if (this.f1868i.F0) {
                return;
            }
            i();
        }
    }

    @Override // v2.m
    public void setShapeAppearanceModel(i iVar) {
        com.google.android.material.chip.a aVar = this.f1868i;
        aVar.f4100f.f4117a = iVar;
        aVar.invalidateSelf();
    }

    public void setShowMotionSpec(a2.g gVar) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.f1892a0 = gVar;
        }
    }

    public void setShowMotionSpecResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.f1892a0 = a2.g.b(aVar.f1902k0, i3);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z4) {
        if (!z4) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z4);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.J0 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f1868i;
        if (aVar2 != null) {
            aVar2.j0(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i3) {
        super.setTextAppearance(i3);
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.k0(new s2.d(aVar.f1902k0, i3));
        }
        k();
    }

    public void setTextAppearance(s2.d dVar) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.k0(dVar);
        }
        k();
    }

    public void setTextAppearanceResource(int i3) {
        setTextAppearance(getContext(), i3);
    }

    public void setTextEndPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null || aVar.f1898g0 == f5) {
            return;
        }
        aVar.f1898g0 = f5;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setTextEndPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.l0(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    public void setTextStartPadding(float f5) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar == null || aVar.f1897f0 == f5) {
            return;
        }
        aVar.f1897f0 = f5;
        aVar.invalidateSelf();
        aVar.I();
    }

    public void setTextStartPaddingResource(int i3) {
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.m0(aVar.f1902k0.getResources().getDimension(i3));
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        com.google.android.material.chip.a aVar = this.f1868i;
        if (aVar != null) {
            aVar.k0(new s2.d(aVar.f1902k0, i3));
        }
        k();
    }
}
