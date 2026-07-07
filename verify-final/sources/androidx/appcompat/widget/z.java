package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import y.e;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x0 f637b;
    public x0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x0 f638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x0 f639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x0 f640f;
    public x0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x0 f641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c0 f642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f643j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f644k = -1;
    public Typeface l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f645m;

    public class a extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f647b;
        public final /* synthetic */ WeakReference c;

        public a(int i3, int i5, WeakReference weakReference) {
            this.f646a = i3;
            this.f647b = i5;
            this.c = weakReference;
        }

        @Override // y.e.a
        public void d(int i3) {
        }

        @Override // y.e.a
        public void e(Typeface typeface) {
            int i3;
            if (Build.VERSION.SDK_INT >= 28 && (i3 = this.f646a) != -1) {
                typeface = Typeface.create(typeface, i3, (this.f647b & 2) != 0);
            }
            z zVar = z.this;
            WeakReference weakReference = this.c;
            if (zVar.f645m) {
                zVar.l = typeface;
                TextView textView = (TextView) weakReference.get();
                if (textView != null) {
                    WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                    if (textView.isAttachedToWindow()) {
                        textView.post(new a0(zVar, textView, typeface, zVar.f643j));
                    } else {
                        textView.setTypeface(typeface, zVar.f643j);
                    }
                }
            }
        }
    }

    public z(TextView textView) {
        this.f636a = textView;
        this.f642i = new c0(textView);
    }

    public static x0 c(Context context, j jVar, int i3) {
        ColorStateList colorStateListD = jVar.d(context, i3);
        if (colorStateListD == null) {
            return null;
        }
        x0 x0Var = new x0();
        x0Var.f634d = true;
        x0Var.f632a = colorStateListD;
        return x0Var;
    }

    public final void a(Drawable drawable, x0 x0Var) {
        if (drawable == null || x0Var == null) {
            return;
        }
        j.f(drawable, x0Var, this.f636a.getDrawableState());
    }

    public void b() {
        if (this.f637b != null || this.c != null || this.f638d != null || this.f639e != null) {
            Drawable[] compoundDrawables = this.f636a.getCompoundDrawables();
            a(compoundDrawables[0], this.f637b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.f638d);
            a(compoundDrawables[3], this.f639e);
        }
        if (this.f640f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f636a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f640f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public boolean d() {
        c0 c0Var = this.f642i;
        return c0Var.i() && c0Var.f453a != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(AttributeSet attributeSet, int i3) {
        boolean zA;
        String strM;
        boolean z4;
        ColorStateList colorStateListC;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        String strM2;
        j jVar;
        int i5;
        j jVar2;
        int i6;
        Drawable drawableB;
        ColorStateList colorStateList;
        int resourceId;
        int resourceId2;
        int i7;
        int i8;
        Context context = this.f636a.getContext();
        j jVarA = j.a();
        int[] iArr = v2.e.f4103m;
        z0 z0VarQ = z0.q(context, attributeSet, iArr, i3, 0);
        TextView textView = this.f636a;
        g0.o.s(textView, textView.getContext(), iArr, attributeSet, z0VarQ.f650b, i3, 0);
        int iL = z0VarQ.l(0, -1);
        if (z0VarQ.o(3)) {
            this.f637b = c(context, jVarA, z0VarQ.l(3, 0));
        }
        if (z0VarQ.o(1)) {
            this.c = c(context, jVarA, z0VarQ.l(1, 0));
        }
        if (z0VarQ.o(4)) {
            this.f638d = c(context, jVarA, z0VarQ.l(4, 0));
        }
        if (z0VarQ.o(2)) {
            this.f639e = c(context, jVarA, z0VarQ.l(2, 0));
        }
        int i9 = Build.VERSION.SDK_INT;
        if (z0VarQ.o(5)) {
            this.f640f = c(context, jVarA, z0VarQ.l(5, 0));
        }
        if (z0VarQ.o(6)) {
            this.g = c(context, jVarA, z0VarQ.l(6, 0));
        }
        z0VarQ.f650b.recycle();
        boolean z5 = this.f636a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iL != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iL, v2.e.A);
            z0 z0Var = new z0(context, typedArrayObtainStyledAttributes);
            if (z5 || !z0Var.o(14)) {
                zA = false;
                z4 = false;
            } else {
                zA = z0Var.a(14, false);
                z4 = true;
            }
            m(context, z0Var);
            if (i9 < 23) {
                colorStateListC = z0Var.o(3) ? z0Var.c(3) : null;
                colorStateListC2 = z0Var.o(4) ? z0Var.c(4) : null;
                if (z0Var.o(5)) {
                    colorStateListC3 = z0Var.c(5);
                    i7 = 15;
                }
                if (z0Var.o(i7)) {
                    i8 = 26;
                    strM2 = null;
                } else {
                    strM2 = z0Var.m(i7);
                    i8 = 26;
                }
                strM = (i9 >= i8 || !z0Var.o(13)) ? null : z0Var.m(13);
                typedArrayObtainStyledAttributes.recycle();
            } else {
                colorStateListC = null;
                colorStateListC2 = null;
            }
            i7 = 15;
            colorStateListC3 = null;
            if (z0Var.o(i7)) {
            }
            if (i9 >= i8) {
                typedArrayObtainStyledAttributes.recycle();
            }
        } else {
            zA = false;
            strM = null;
            z4 = false;
            colorStateListC = null;
            colorStateListC2 = null;
            colorStateListC3 = null;
            strM2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, v2.e.A, i3, 0);
        z0 z0Var2 = new z0(context, typedArrayObtainStyledAttributes2);
        if (!z5 && z0Var2.o(14)) {
            zA = z0Var2.a(14, false);
            z4 = true;
        }
        if (i9 < 23) {
            if (z0Var2.o(3)) {
                colorStateListC = z0Var2.c(3);
            }
            if (z0Var2.o(4)) {
                colorStateListC2 = z0Var2.c(4);
            }
            if (z0Var2.o(5)) {
                colorStateListC3 = z0Var2.c(5);
            }
        }
        ColorStateList colorStateList2 = colorStateListC;
        ColorStateList colorStateList3 = colorStateListC2;
        ColorStateList colorStateList4 = colorStateListC3;
        if (z0Var2.o(15)) {
            strM2 = z0Var2.m(15);
        }
        String str = strM2;
        if (i9 >= 26 && z0Var2.o(13)) {
            strM = z0Var2.m(13);
        }
        if (i9 < 28 || !z0Var2.o(0)) {
            jVar = jVarA;
        } else {
            jVar = jVarA;
            if (z0Var2.f(0, -1) == 0) {
                this.f636a.setTextSize(0, 0.0f);
            }
        }
        m(context, z0Var2);
        typedArrayObtainStyledAttributes2.recycle();
        if (colorStateList2 != null) {
            this.f636a.setTextColor(colorStateList2);
        }
        if (colorStateList3 != null) {
            this.f636a.setHintTextColor(colorStateList3);
        }
        if (colorStateList4 != null) {
            this.f636a.setLinkTextColor(colorStateList4);
        }
        if (!z5 && z4) {
            this.f636a.setAllCaps(zA);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.f644k == -1) {
                this.f636a.setTypeface(typeface, this.f643j);
            } else {
                this.f636a.setTypeface(typeface);
            }
        }
        if (strM != null) {
            this.f636a.setFontVariationSettings(strM);
        }
        if (str == null) {
            i5 = 0;
        } else if (i9 >= 24) {
            this.f636a.setTextLocales(LocaleList.forLanguageTags(str));
            i5 = 0;
        } else {
            i5 = 0;
            this.f636a.setTextLocale(Locale.forLanguageTag(str.substring(0, str.indexOf(44))));
        }
        c0 c0Var = this.f642i;
        Context context2 = c0Var.f460j;
        int[] iArr2 = v2.e.f4104n;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr2, i3, i5);
        TextView textView2 = c0Var.f459i;
        g0.o.s(textView2, textView2.getContext(), iArr2, attributeSet, typedArrayObtainStyledAttributes3, i3, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c0Var.f453a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr3 = new int[length];
            if (length > 0) {
                for (int i10 = 0; i10 < length; i10++) {
                    iArr3[i10] = typedArrayObtainTypedArray.getDimensionPixelSize(i10, -1);
                }
                c0Var.f457f = c0Var.b(iArr3);
                c0Var.h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c0Var.i()) {
            c0Var.f453a = 0;
        } else if (c0Var.f453a == 1) {
            if (!c0Var.g) {
                DisplayMetrics displayMetrics = c0Var.f460j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c0Var.j(dimension2, dimension3, dimension);
            }
            c0Var.g();
        }
        if (j0.b.f3233b) {
            c0 c0Var2 = this.f642i;
            if (c0Var2.f453a != 0) {
                int[] iArr4 = c0Var2.f457f;
                if (iArr4.length > 0) {
                    if (this.f636a.getAutoSizeStepGranularity() != -1.0f) {
                        this.f636a.setAutoSizeTextTypeUniformWithConfiguration(Math.round(this.f642i.f455d), Math.round(this.f642i.f456e), Math.round(this.f642i.c), 0);
                    } else {
                        this.f636a.setAutoSizeTextTypeUniformWithPresetSizes(iArr4, 0);
                    }
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, v2.e.f4104n);
        int resourceId3 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        if (resourceId3 != -1) {
            jVar2 = jVar;
            drawableB = jVar2.b(context, resourceId3);
            i6 = 13;
        } else {
            jVar2 = jVar;
            i6 = 13;
            drawableB = null;
        }
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(i6, -1);
        Drawable drawableB2 = resourceId4 != -1 ? jVar2.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId5 != -1 ? jVar2.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId6 != -1 ? jVar2.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId7 != -1 ? jVar2.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId8 != -1 ? jVar2.b(context, resourceId8) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = this.f636a.getCompoundDrawablesRelative();
            TextView textView3 = this.f636a;
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView3.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = this.f636a.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = this.f636a.getCompoundDrawables();
                TextView textView4 = this.f636a;
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView4.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                TextView textView5 = this.f636a;
                Drawable drawable = compoundDrawablesRelative2[0];
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable2 = compoundDrawablesRelative2[2];
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView5.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = e.a.a(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            TextView textView6 = this.f636a;
            Objects.requireNonNull(textView6);
            if (Build.VERSION.SDK_INT >= 24) {
                textView6.setCompoundDrawableTintList(colorStateList);
            } else if (textView6 instanceof j0.h) {
                ((j0.h) textView6).setSupportCompoundDrawablesTintList(colorStateList);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            PorterDuff.Mode modeC = g0.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null);
            TextView textView7 = this.f636a;
            Objects.requireNonNull(textView7);
            if (Build.VERSION.SDK_INT >= 24) {
                textView7.setCompoundDrawableTintMode(modeC);
            } else if (textView7 instanceof j0.h) {
                ((j0.h) textView7).setSupportCompoundDrawablesTintMode(modeC);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(14, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(17, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
            j0.f.b(this.f636a, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            j0.f.c(this.f636a, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            j0.f.d(this.f636a, dimensionPixelSize3);
        }
    }

    public void f(Context context, int i3) {
        String strM;
        ColorStateList colorStateListC;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, v2.e.A);
        z0 z0Var = new z0(context, typedArrayObtainStyledAttributes);
        if (z0Var.o(14)) {
            this.f636a.setAllCaps(z0Var.a(14, false));
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 23) {
            if (z0Var.o(3) && (colorStateListC3 = z0Var.c(3)) != null) {
                this.f636a.setTextColor(colorStateListC3);
            }
            if (z0Var.o(5) && (colorStateListC2 = z0Var.c(5)) != null) {
                this.f636a.setLinkTextColor(colorStateListC2);
            }
            if (z0Var.o(4) && (colorStateListC = z0Var.c(4)) != null) {
                this.f636a.setHintTextColor(colorStateListC);
            }
        }
        if (z0Var.o(0) && z0Var.f(0, -1) == 0) {
            this.f636a.setTextSize(0, 0.0f);
        }
        m(context, z0Var);
        if (i5 >= 26 && z0Var.o(13) && (strM = z0Var.m(13)) != null) {
            this.f636a.setFontVariationSettings(strM);
        }
        typedArrayObtainStyledAttributes.recycle();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.f636a.setTypeface(typeface, this.f643j);
        }
    }

    public void g(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i3 >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        Objects.requireNonNull(text);
        if (i3 >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        int i5 = editorInfo.initialSelStart;
        int i6 = editorInfo.initialSelEnd;
        int i7 = i5 > i6 ? i6 + 0 : i5 + 0;
        int i8 = i5 > i6 ? i5 - 0 : i6 + 0;
        int length = text.length();
        if (i7 >= 0 && i8 <= length) {
            int i9 = editorInfo.inputType & 4095;
            if (!(i9 == 129 || i9 == 225 || i9 == 18)) {
                if (length <= 2048) {
                    i0.a.b(editorInfo, text, i7, i8);
                    return;
                }
                int i10 = i8 - i7;
                int i11 = i10 > 1024 ? 0 : i10;
                int i12 = 2048 - i11;
                int iMin = Math.min(text.length() - i8, i12 - Math.min(i7, (int) (((double) i12) * 0.8d)));
                int iMin2 = Math.min(i7, i12 - iMin);
                int i13 = i7 - iMin2;
                if (i0.a.a(text, i13, 0)) {
                    i13++;
                    iMin2--;
                }
                if (i0.a.a(text, (i8 + iMin) - 1, 1)) {
                    iMin--;
                }
                CharSequence charSequenceConcat = i11 != i10 ? TextUtils.concat(text.subSequence(i13, i13 + iMin2), text.subSequence(i8, iMin + i8)) : text.subSequence(i13, iMin2 + i11 + iMin + i13);
                int i14 = iMin2 + 0;
                i0.a.b(editorInfo, charSequenceConcat, i14, i11 + i14);
                return;
            }
        }
        i0.a.b(editorInfo, null, 0, 0);
    }

    public void h(int i3, int i5, int i6, int i7) {
        c0 c0Var = this.f642i;
        if (c0Var.i()) {
            DisplayMetrics displayMetrics = c0Var.f460j.getResources().getDisplayMetrics();
            c0Var.j(TypedValue.applyDimension(i7, i3, displayMetrics), TypedValue.applyDimension(i7, i5, displayMetrics), TypedValue.applyDimension(i7, i6, displayMetrics));
            if (c0Var.g()) {
                c0Var.a();
            }
        }
    }

    public void i(int[] iArr, int i3) {
        c0 c0Var = this.f642i;
        if (c0Var.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i3 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c0Var.f460j.getResources().getDisplayMetrics();
                    for (int i5 = 0; i5 < length; i5++) {
                        iArrCopyOf[i5] = Math.round(TypedValue.applyDimension(i3, iArr[i5], displayMetrics));
                    }
                }
                c0Var.f457f = c0Var.b(iArrCopyOf);
                if (!c0Var.h()) {
                    StringBuilder sbL = androidx.activity.result.a.l("None of the preset sizes is valid: ");
                    sbL.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(sbL.toString());
                }
            } else {
                c0Var.g = false;
            }
            if (c0Var.g()) {
                c0Var.a();
            }
        }
    }

    public void j(int i3) {
        c0 c0Var = this.f642i;
        if (c0Var.i()) {
            if (i3 == 0) {
                c0Var.f453a = 0;
                c0Var.f455d = -1.0f;
                c0Var.f456e = -1.0f;
                c0Var.c = -1.0f;
                c0Var.f457f = new int[0];
                c0Var.f454b = false;
                return;
            }
            if (i3 != 1) {
                throw new IllegalArgumentException(androidx.activity.result.a.f("Unknown auto-size text type: ", i3));
            }
            DisplayMetrics displayMetrics = c0Var.f460j.getResources().getDisplayMetrics();
            c0Var.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c0Var.g()) {
                c0Var.a();
            }
        }
    }

    public void k(ColorStateList colorStateList) {
        if (this.f641h == null) {
            this.f641h = new x0();
        }
        x0 x0Var = this.f641h;
        x0Var.f632a = colorStateList;
        x0Var.f634d = colorStateList != null;
        this.f637b = x0Var;
        this.c = x0Var;
        this.f638d = x0Var;
        this.f639e = x0Var;
        this.f640f = x0Var;
        this.g = x0Var;
    }

    public void l(PorterDuff.Mode mode) {
        if (this.f641h == null) {
            this.f641h = new x0();
        }
        x0 x0Var = this.f641h;
        x0Var.f633b = mode;
        x0Var.c = mode != null;
        this.f637b = x0Var;
        this.c = x0Var;
        this.f638d = x0Var;
        this.f639e = x0Var;
        this.f640f = x0Var;
        this.g = x0Var;
    }

    public final void m(Context context, z0 z0Var) {
        String strM;
        Typeface typefaceCreate;
        Typeface typeface;
        this.f643j = z0Var.j(2, this.f643j);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            int iJ = z0Var.j(11, -1);
            this.f644k = iJ;
            if (iJ != -1) {
                this.f643j = (this.f643j & 2) | 0;
            }
        }
        if (!z0Var.o(10) && !z0Var.o(12)) {
            if (z0Var.o(1)) {
                this.f645m = false;
                int iJ2 = z0Var.j(1, 1);
                if (iJ2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iJ2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iJ2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.l = typeface;
                return;
            }
            return;
        }
        this.l = null;
        int i5 = z0Var.o(12) ? 12 : 10;
        int i6 = this.f644k;
        int i7 = this.f643j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = z0Var.i(i5, this.f643j, new a(i6, i7, new WeakReference(this.f636a)));
                if (typefaceI != null) {
                    if (i3 >= 28 && this.f644k != -1) {
                        typefaceI = Typeface.create(Typeface.create(typefaceI, 0), this.f644k, (this.f643j & 2) != 0);
                    }
                    this.l = typefaceI;
                }
                this.f645m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strM = z0Var.m(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f644k == -1) {
            typefaceCreate = Typeface.create(strM, this.f643j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strM, 0), this.f644k, (this.f643j & 2) != 0);
        }
        this.l = typefaceCreate;
    }
}
