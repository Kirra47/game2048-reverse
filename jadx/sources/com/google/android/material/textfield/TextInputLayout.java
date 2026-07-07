package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.j;
import androidx.appcompat.widget.z0;
import com.google.android.material.internal.CheckableImageButton;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import q2.n;
import v2.i;
import y2.k;
import y2.l;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public final TextView A;
    public int A0;
    public CharSequence B;
    public ColorStateList B0;
    public final TextView C;
    public int C0;
    public boolean D;
    public int D0;
    public CharSequence E;
    public int E0;
    public boolean F;
    public int F0;
    public v2.f G;
    public int G0;
    public v2.f H;
    public boolean H0;
    public i I;
    public final q2.c I0;
    public final int J;
    public boolean J0;
    public int K;
    public boolean K0;
    public int L;
    public ValueAnimator L0;
    public int M;
    public boolean M0;
    public int N;
    public boolean N0;
    public int O;
    public int P;
    public int Q;
    public final Rect R;
    public final Rect S;
    public final RectF T;
    public Typeface U;
    public final CheckableImageButton V;
    public ColorStateList W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f2095a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public PorterDuff.Mode f2096b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f2097c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Drawable f2098d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f2099e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f2100f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View.OnLongClickListener f2101f0;
    public final LinearLayout g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final LinkedHashSet<f> f2102g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f2103h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f2104h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FrameLayout f2105i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final SparseArray<k> f2106i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EditText f2107j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CheckableImageButton f2108j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f2109k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final LinkedHashSet<g> f2110k0;
    public final l l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ColorStateList f2111l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2112m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f2113m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2114n;
    public PorterDuff.Mode n0;
    public boolean o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f2115o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f2116p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Drawable f2117p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2118q;
    public int q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2119r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Drawable f2120r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f2121s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public View.OnLongClickListener f2122s0;
    public boolean t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public View.OnLongClickListener f2123t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f2124u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final CheckableImageButton f2125u0;
    public ColorStateList v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorStateList f2126v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2127w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ColorStateList f2128w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ColorStateList f2129x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f2130x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f2131y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f2132y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f2133z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f2134z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.y(!r0.N0, false);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f2112m) {
                textInputLayout.t(editable.length());
            }
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.t) {
                textInputLayout2.z(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f2108j0.performClick();
            TextInputLayout.this.f2108j0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f2107j.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.I0.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends g0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final TextInputLayout f2139d;

        public e(TextInputLayout textInputLayout) {
            this.f2139d = textInputLayout;
        }

        @Override // g0.a
        public void d(View view, h0.b bVar) {
            this.f2907a.onInitializeAccessibilityNodeInfo(view, bVar.f3054a);
            EditText editText = this.f2139d.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f2139d.getHint();
            CharSequence error = this.f2139d.getError();
            CharSequence placeholderText = this.f2139d.getPlaceholderText();
            int counterMaxLength = this.f2139d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f2139d.getCounterOverflowDescription();
            boolean z4 = !TextUtils.isEmpty(text);
            boolean z5 = !TextUtils.isEmpty(hint);
            boolean z6 = !this.f2139d.H0;
            boolean z7 = !TextUtils.isEmpty(error);
            boolean z8 = z7 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z5 ? hint.toString() : "";
            if (z4) {
                bVar.f3054a.setText(text);
            } else if (!TextUtils.isEmpty(string)) {
                bVar.f3054a.setText(string);
                if (z6 && placeholderText != null) {
                    placeholderText = string + ", " + ((Object) placeholderText);
                    bVar.f3054a.setText(placeholderText);
                }
            } else if (placeholderText != null) {
                bVar.f3054a.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 26) {
                    bVar.k(string);
                } else {
                    if (z4) {
                        string = ((Object) text) + ", " + string;
                    }
                    bVar.f3054a.setText(string);
                }
                boolean z9 = !z4;
                if (i3 >= 26) {
                    bVar.f3054a.setShowingHintText(z9);
                } else {
                    bVar.h(4, z9);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            bVar.f3054a.setMaxTextLength(counterMaxLength);
            if (z8) {
                if (!z7) {
                    error = counterOverflowDescription;
                }
                bVar.f3054a.setError(error);
            }
            if (editText != null) {
                editText.setLabelFor(R.id.textinput_helper_text);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i3);
    }

    public static class h extends l0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f2140h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2141i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f2142j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f2143k;
        public CharSequence l;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new h[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2140h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2141i = parcel.readInt() == 1;
            this.f2142j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2143k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("TextInputLayout.SavedState{");
            sbL.append(Integer.toHexString(System.identityHashCode(this)));
            sbL.append(" error=");
            sbL.append((Object) this.f2140h);
            sbL.append(" hint=");
            sbL.append((Object) this.f2142j);
            sbL.append(" helperText=");
            sbL.append((Object) this.f2143k);
            sbL.append(" placeholderText=");
            sbL.append((Object) this.l);
            sbL.append("}");
            return sbL.toString();
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3359f, i3);
            TextUtils.writeToParcel(this.f2140h, parcel, i3);
            parcel.writeInt(this.f2141i ? 1 : 0);
            TextUtils.writeToParcel(this.f2142j, parcel, i3);
            TextUtils.writeToParcel(this.f2143k, parcel, i3);
            TextUtils.writeToParcel(this.l, parcel, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x04da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInputLayout(Context context, AttributeSet attributeSet) {
        int i3;
        AttributeSet attributeSet2;
        int colorForState;
        super(z2.a.a(context, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout), attributeSet, R.attr.textInputStyle);
        this.l = new l(this);
        this.R = new Rect();
        this.S = new Rect();
        this.T = new RectF();
        this.f2102g0 = new LinkedHashSet<>();
        this.f2104h0 = 0;
        SparseArray<k> sparseArray = new SparseArray<>();
        this.f2106i0 = sparseArray;
        this.f2110k0 = new LinkedHashSet<>();
        q2.c cVar = new q2.c(this);
        this.I0 = cVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f2100f = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.g = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f2103h = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f2105i = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = a2.a.f38a;
        cVar.H = timeInterpolator;
        cVar.k();
        cVar.G = timeInterpolator;
        cVar.k();
        cVar.n(8388659);
        int[] iArr = s.d.f3810d0;
        q2.k.a(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        q2.k.b(context2, attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout, 18, 16, 31, 36, 40);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        z0 z0Var = new z0(context2, typedArrayObtainStyledAttributes);
        this.D = z0Var.a(39, true);
        setHint(z0Var.n(2));
        this.K0 = z0Var.a(38, true);
        this.J0 = z0Var.a(33, true);
        this.I = i.b(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout).a();
        this.J = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.L = z0Var.e(5, 0);
        this.N = z0Var.f(12, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.O = z0Var.f(13, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.M = this.N;
        float fD = z0Var.d(9, -1.0f);
        float fD2 = z0Var.d(8, -1.0f);
        float fD3 = z0Var.d(6, -1.0f);
        float fD4 = z0Var.d(7, -1.0f);
        i iVar = this.I;
        Objects.requireNonNull(iVar);
        i.b bVar = new i.b(iVar);
        if (fD >= 0.0f) {
            bVar.e(fD);
        }
        if (fD2 >= 0.0f) {
            bVar.f(fD2);
        }
        if (fD3 >= 0.0f) {
            bVar.d(fD3);
        }
        if (fD4 >= 0.0f) {
            bVar.c(fD4);
        }
        this.I = bVar.a();
        ColorStateList colorStateListB = s2.c.b(context2, z0Var, 3);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.C0 = defaultColor;
            this.Q = defaultColor;
            if (colorStateListB.isStateful()) {
                i3 = -1;
                this.D0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.E0 = colorStateListB.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                colorForState = colorStateListB.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                i3 = -1;
                this.E0 = this.C0;
                ColorStateList colorStateListA = e.a.a(context2, R.color.mtrl_filled_background_color);
                this.D0 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListA.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
            this.F0 = colorForState;
        } else {
            i3 = -1;
            this.Q = 0;
            this.C0 = 0;
            this.D0 = 0;
            this.E0 = 0;
            this.F0 = 0;
        }
        if (z0Var.o(1)) {
            ColorStateList colorStateListC = z0Var.c(1);
            this.f2130x0 = colorStateListC;
            this.f2128w0 = colorStateListC;
        }
        ColorStateList colorStateListB2 = s2.c.b(context2, z0Var, 10);
        this.A0 = z0Var.b(10, 0);
        this.f2132y0 = x.a.b(context2, R.color.mtrl_textinput_default_box_stroke_color);
        this.G0 = x.a.b(context2, R.color.mtrl_textinput_disabled_color);
        this.f2134z0 = x.a.b(context2, R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        if (z0Var.o(11)) {
            setBoxStrokeErrorColor(s2.c.b(context2, z0Var, 11));
        }
        if (z0Var.l(40, i3) != i3) {
            setHintTextAppearance(z0Var.l(40, 0));
        }
        int iL = z0Var.l(31, 0);
        CharSequence charSequenceN = z0Var.n(26);
        boolean zA = z0Var.a(27, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout2, false);
        this.f2125u0 = checkableImageButton;
        checkableImageButton.setId(R.id.text_input_error_icon);
        checkableImageButton.setVisibility(8);
        if (s2.c.d(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        if (z0Var.o(28)) {
            setErrorIconDrawable(z0Var.g(28));
        }
        if (z0Var.o(29)) {
            setErrorIconTintList(s2.c.b(context2, z0Var, 29));
        }
        if (z0Var.o(30)) {
            setErrorIconTintMode(n.b(z0Var.j(30, i3), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iL2 = z0Var.l(36, 0);
        boolean zA2 = z0Var.a(35, false);
        CharSequence charSequenceN2 = z0Var.n(34);
        int iL3 = z0Var.l(48, 0);
        CharSequence charSequenceN3 = z0Var.n(47);
        int iL4 = z0Var.l(51, 0);
        CharSequence charSequenceN4 = z0Var.n(50);
        int iL5 = z0Var.l(61, 0);
        CharSequence charSequenceN5 = z0Var.n(60);
        boolean zA3 = z0Var.a(14, false);
        setCounterMaxLength(z0Var.j(15, -1));
        this.f2119r = z0Var.l(18, 0);
        this.f2118q = z0Var.l(16, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) linearLayout, false);
        this.V = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (s2.c.d(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginEnd(0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (z0Var.o(57)) {
            setStartIconDrawable(z0Var.g(57));
            if (z0Var.o(56)) {
                setStartIconContentDescription(z0Var.n(56));
            }
            setStartIconCheckable(z0Var.a(55, true));
        }
        if (z0Var.o(58)) {
            setStartIconTintList(s2.c.b(context2, z0Var, 58));
        }
        if (z0Var.o(59)) {
            setStartIconTintMode(n.b(z0Var.j(59, -1), null));
        }
        setBoxBackgroundMode(z0Var.j(4, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.f2108j0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (s2.c.d(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams()).setMarginStart(0);
        }
        sparseArray.append(-1, new y2.e(this));
        sparseArray.append(0, new y2.o(this));
        sparseArray.append(1, new com.google.android.material.textfield.c(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new com.google.android.material.textfield.b(this));
        if (z0Var.o(23)) {
            setEndIconMode(z0Var.j(23, 0));
            if (z0Var.o(22)) {
                setEndIconDrawable(z0Var.g(22));
            }
            if (z0Var.o(21)) {
                setEndIconContentDescription(z0Var.n(21));
            }
            setEndIconCheckable(z0Var.a(20, true));
        } else if (z0Var.o(44)) {
            setEndIconMode(z0Var.a(44, false) ? 1 : 0);
            setEndIconDrawable(z0Var.g(43));
            setEndIconContentDescription(z0Var.n(42));
            if (z0Var.o(45)) {
                setEndIconTintList(s2.c.b(context2, z0Var, 45));
            }
            if (z0Var.o(46)) {
                setEndIconTintMode(n.b(z0Var.j(46, -1), null));
            }
        }
        if (z0Var.o(44)) {
            attributeSet2 = null;
        } else {
            if (z0Var.o(24)) {
                setEndIconTintList(s2.c.b(context2, z0Var, 24));
            }
            if (z0Var.o(25)) {
                attributeSet2 = null;
                setEndIconTintMode(n.b(z0Var.j(25, -1), null));
            }
        }
        b0 b0Var = new b0(context2, attributeSet2);
        this.A = b0Var;
        b0Var.setId(R.id.textinput_prefix_text);
        b0Var.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        b0Var.setAccessibilityLiveRegion(1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(b0Var);
        b0 b0Var2 = new b0(context2, attributeSet2);
        this.C = b0Var2;
        b0Var2.setId(R.id.textinput_suffix_text);
        b0Var2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        b0Var2.setAccessibilityLiveRegion(1);
        linearLayout2.addView(b0Var2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceN2);
        setHelperTextTextAppearance(iL2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iL);
        setErrorContentDescription(charSequenceN);
        setCounterTextAppearance(this.f2119r);
        setCounterOverflowTextAppearance(this.f2118q);
        setPlaceholderText(charSequenceN3);
        setPlaceholderTextAppearance(iL3);
        setPrefixText(charSequenceN4);
        setPrefixTextAppearance(iL4);
        setSuffixText(charSequenceN5);
        setSuffixTextAppearance(iL5);
        if (z0Var.o(32)) {
            setErrorTextColor(z0Var.c(32));
        }
        if (z0Var.o(37)) {
            setHelperTextColor(z0Var.c(37));
        }
        if (z0Var.o(41)) {
            setHintTextColor(z0Var.c(41));
        }
        if (z0Var.o(19)) {
            setCounterTextColor(z0Var.c(19));
        }
        if (z0Var.o(17)) {
            setCounterOverflowTextColor(z0Var.c(17));
        }
        if (z0Var.o(49)) {
            setPlaceholderTextColor(z0Var.c(49));
        }
        if (z0Var.o(52)) {
            setPrefixTextColor(z0Var.c(52));
        }
        if (z0Var.o(62)) {
            setSuffixTextColor(z0Var.c(62));
        }
        setCounterEnabled(zA3);
        setEnabled(z0Var.a(0, true));
        typedArrayObtainStyledAttributes.recycle();
        setImportantForAccessibility(2);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 26 || i5 < 26) {
            return;
        }
        setImportantForAutofill(1);
    }

    private k getEndIconDelegate() {
        k kVar = this.f2106i0.get(this.f2104h0);
        return kVar != null ? kVar : this.f2106i0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f2125u0.getVisibility() == 0) {
            return this.f2125u0;
        }
        if (j() && k()) {
            return this.f2108j0;
        }
        return null;
    }

    public static void n(ViewGroup viewGroup, boolean z4) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            childAt.setEnabled(z4);
            if (childAt instanceof ViewGroup) {
                n((ViewGroup) childAt, z4);
            }
        }
    }

    public static void q(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z4 = onLongClickListener != null;
        boolean z5 = zHasOnClickListeners || z4;
        checkableImageButton.setFocusable(z5);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z4);
        checkableImageButton.setImportantForAccessibility(z5 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        if (this.f2107j != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f2104h0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f2107j = editText;
        l();
        setTextInputAccessibilityDelegate(new e(this));
        this.I0.q(this.f2107j.getTypeface());
        q2.c cVar = this.I0;
        float textSize = this.f2107j.getTextSize();
        if (cVar.f3689i != textSize) {
            cVar.f3689i = textSize;
            cVar.k();
        }
        int gravity = this.f2107j.getGravity();
        this.I0.n((gravity & (-113)) | 48);
        q2.c cVar2 = this.I0;
        if (cVar2.g != gravity) {
            cVar2.g = gravity;
            cVar2.k();
        }
        this.f2107j.addTextChangedListener(new a());
        if (this.f2128w0 == null) {
            this.f2128w0 = this.f2107j.getHintTextColors();
        }
        if (this.D) {
            if (TextUtils.isEmpty(this.E)) {
                CharSequence hint = this.f2107j.getHint();
                this.f2109k = hint;
                setHint(hint);
                this.f2107j.setHint((CharSequence) null);
            }
            this.F = true;
        }
        if (this.f2116p != null) {
            t(this.f2107j.getText().length());
        }
        w();
        this.l.b();
        this.g.bringToFront();
        this.f2103h.bringToFront();
        this.f2105i.bringToFront();
        this.f2125u0.bringToFront();
        Iterator<f> it = this.f2102g0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        A();
        D();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        y(false, true);
    }

    private void setErrorIconVisible(boolean z4) {
        this.f2125u0.setVisibility(z4 ? 0 : 8);
        this.f2105i.setVisibility(z4 ? 8 : 0);
        D();
        if (j()) {
            return;
        }
        v();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.E)) {
            return;
        }
        this.E = charSequence;
        q2.c cVar = this.I0;
        if (charSequence == null || !TextUtils.equals(cVar.f3699w, charSequence)) {
            cVar.f3699w = charSequence;
            cVar.f3700x = null;
            Bitmap bitmap = cVar.f3702z;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.f3702z = null;
            }
            cVar.k();
        }
        if (this.H0) {
            return;
        }
        m();
    }

    private void setPlaceholderTextEnabled(boolean z4) {
        if (this.t == z4) {
            return;
        }
        if (z4) {
            b0 b0Var = new b0(getContext(), null);
            this.f2124u = b0Var;
            b0Var.setId(R.id.textinput_placeholder);
            TextView textView = this.f2124u;
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            textView.setAccessibilityLiveRegion(1);
            setPlaceholderTextAppearance(this.f2127w);
            setPlaceholderTextColor(this.v);
            TextView textView2 = this.f2124u;
            if (textView2 != null) {
                this.f2100f.addView(textView2);
                this.f2124u.setVisibility(0);
            }
        } else {
            TextView textView3 = this.f2124u;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            this.f2124u = null;
        }
        this.t = z4;
    }

    public final void A() {
        if (this.f2107j == null) {
            return;
        }
        int paddingStart = 0;
        if (!(this.V.getVisibility() == 0)) {
            EditText editText = this.f2107j;
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            paddingStart = editText.getPaddingStart();
        }
        TextView textView = this.A;
        int compoundPaddingTop = this.f2107j.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = this.f2107j.getCompoundPaddingBottom();
        WeakHashMap<View, q> weakHashMap2 = o.f2931a;
        textView.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void B() {
        this.A.setVisibility((this.f2133z == null || this.H0) ? 8 : 0);
        v();
    }

    public final void C(boolean z4, boolean z5) {
        int defaultColor = this.B0.getDefaultColor();
        int colorForState = this.B0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.B0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z4) {
            this.P = colorForState2;
        } else if (z5) {
            this.P = colorForState;
        } else {
            this.P = defaultColor;
        }
    }

    public final void D() {
        if (this.f2107j == null) {
            return;
        }
        int paddingEnd = 0;
        if (!k()) {
            if (!(this.f2125u0.getVisibility() == 0)) {
                EditText editText = this.f2107j;
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                paddingEnd = editText.getPaddingEnd();
            }
        }
        TextView textView = this.C;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = this.f2107j.getPaddingTop();
        int paddingBottom = this.f2107j.getPaddingBottom();
        WeakHashMap<View, q> weakHashMap2 = o.f2931a;
        textView.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void E() {
        int visibility = this.C.getVisibility();
        boolean z4 = (this.B == null || this.H0) ? false : true;
        this.C.setVisibility(z4 ? 0 : 8);
        if (visibility != this.C.getVisibility()) {
            getEndIconDelegate().c(z4);
        }
        v();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void F() {
        int currentTextColor;
        TextView textView;
        k endIconDelegate;
        EditText editText;
        EditText editText2;
        if (this.G == null || this.K == 0) {
            return;
        }
        boolean z4 = false;
        boolean z5 = isFocused() || ((editText2 = this.f2107j) != null && editText2.hasFocus());
        boolean z6 = isHovered() || ((editText = this.f2107j) != null && editText.isHovered());
        if (isEnabled()) {
            if (this.l.e()) {
                if (this.B0 == null) {
                    currentTextColor = this.l.g();
                }
                C(z5, z6);
            } else if (!this.o || (textView = this.f2116p) == null) {
                currentTextColor = z5 ? this.A0 : z6 ? this.f2134z0 : this.f2132y0;
            } else {
                if (this.B0 == null) {
                    currentTextColor = textView.getCurrentTextColor();
                }
                C(z5, z6);
            }
            if (getErrorIconDrawable() != null) {
                l lVar = this.l;
                if (lVar.f4535k && lVar.e()) {
                    z4 = true;
                }
            }
            setErrorIconVisible(z4);
            p(this.f2125u0, this.f2126v0);
            p(this.V, this.W);
            o();
            endIconDelegate = getEndIconDelegate();
            Objects.requireNonNull(endIconDelegate);
            if (endIconDelegate instanceof com.google.android.material.textfield.b) {
                if (!this.l.e() || getEndIconDrawable() == null) {
                    d();
                } else {
                    Drawable drawableMutate = a0.a.g(getEndIconDrawable()).mutate();
                    drawableMutate.setTint(this.l.g());
                    this.f2108j0.setImageDrawable(drawableMutate);
                }
            }
            this.M = (z5 || !isEnabled()) ? this.N : this.O;
            if (this.K == 1) {
                this.Q = !isEnabled() ? this.D0 : (!z6 || z5) ? z5 ? this.E0 : this.C0 : this.F0;
            }
            c();
        }
        currentTextColor = this.G0;
        this.P = currentTextColor;
        if (getErrorIconDrawable() != null) {
        }
        setErrorIconVisible(z4);
        p(this.f2125u0, this.f2126v0);
        p(this.V, this.W);
        o();
        endIconDelegate = getEndIconDelegate();
        Objects.requireNonNull(endIconDelegate);
        if (endIconDelegate instanceof com.google.android.material.textfield.b) {
        }
        this.M = (z5 || !isEnabled()) ? this.N : this.O;
        if (this.K == 1) {
        }
        c();
    }

    public void a(f fVar) {
        this.f2102g0.add(fVar);
        if (this.f2107j != null) {
            fVar.a(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i3, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f2100f.addView(view, layoutParams2);
        this.f2100f.setLayoutParams(layoutParams);
        x();
        setEditText((EditText) view);
    }

    public void b(float f5) {
        if (this.I0.c == f5) {
            return;
        }
        if (this.L0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.L0 = valueAnimator;
            valueAnimator.setInterpolator(a2.a.f39b);
            this.L0.setDuration(167L);
            this.L0.addUpdateListener(new d());
        }
        this.L0.setFloatValues(this.I0.c, f5);
        this.L0.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        boolean z4;
        v2.f fVar = this.G;
        if (fVar == null) {
            return;
        }
        fVar.setShapeAppearanceModel(this.I);
        boolean z5 = false;
        if (this.K != 2) {
            z4 = false;
        } else {
            if (this.M > -1 && this.P != 0) {
                z4 = true;
            }
        }
        if (z4) {
            this.G.r(this.M, this.P);
        }
        int iA = this.Q;
        if (this.K == 1) {
            iA = z.a.a(this.Q, v2.e.z(getContext(), R.attr.colorSurface, 0));
        }
        this.Q = iA;
        this.G.p(ColorStateList.valueOf(iA));
        if (this.f2104h0 == 3) {
            this.f2107j.getBackground().invalidateSelf();
        }
        v2.f fVar2 = this.H;
        if (fVar2 != null) {
            if (this.M > -1 && this.P != 0) {
                z5 = true;
            }
            if (z5) {
                fVar2.p(ColorStateList.valueOf(this.P));
            }
            invalidate();
        }
        invalidate();
    }

    public final void d() {
        e(this.f2108j0, this.f2113m0, this.f2111l0, this.f2115o0, this.n0);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i3) {
        EditText editText = this.f2107j;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i3);
            return;
        }
        if (this.f2109k != null) {
            boolean z4 = this.F;
            this.F = false;
            CharSequence hint = editText.getHint();
            this.f2107j.setHint(this.f2109k);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i3);
                return;
            } finally {
                this.f2107j.setHint(hint);
                this.F = z4;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i3);
        onProvideAutofillVirtualStructure(viewStructure, i3);
        viewStructure.setChildCount(this.f2100f.getChildCount());
        for (int i5 = 0; i5 < this.f2100f.getChildCount(); i5++) {
            View childAt = this.f2100f.getChildAt(i5);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i5);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i3);
            if (childAt == this.f2107j) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.N0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.N0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.D) {
            q2.c cVar = this.I0;
            Objects.requireNonNull(cVar);
            int iSave = canvas.save();
            if (cVar.f3700x != null && cVar.f3684b) {
                cVar.N.getLineLeft(0);
                cVar.E.setTextSize(cVar.B);
                float f5 = cVar.f3695q;
                float f6 = cVar.f3696r;
                float f7 = cVar.A;
                if (f7 != 1.0f) {
                    canvas.scale(f7, f7, f5, f6);
                }
                canvas.translate(f5, f6);
                cVar.N.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        v2.f fVar = this.H;
        if (fVar != null) {
            Rect bounds = fVar.getBounds();
            bounds.top = bounds.bottom - this.M;
            this.H.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        boolean z4;
        ColorStateList colorStateList;
        boolean z5;
        if (this.M0) {
            return;
        }
        this.M0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        q2.c cVar = this.I0;
        if (cVar != null) {
            cVar.C = drawableState;
            ColorStateList colorStateList2 = cVar.l;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.f3691k) != null && colorStateList.isStateful())) {
                cVar.k();
                z5 = true;
            } else {
                z5 = false;
            }
            z4 = z5 | false;
        } else {
            z4 = false;
        }
        if (this.f2107j != null) {
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            y(isLaidOut() && isEnabled(), false);
        }
        w();
        F();
        if (z4) {
            invalidate();
        }
        this.M0 = false;
    }

    public final void e(CheckableImageButton checkableImageButton, boolean z4, ColorStateList colorStateList, boolean z5, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z4 || z5)) {
            drawable = a0.a.g(drawable).mutate();
            if (z4) {
                drawable.setTintList(colorStateList);
            }
            if (z5) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public final int f() {
        float f5;
        if (!this.D) {
            return 0;
        }
        int i3 = this.K;
        if (i3 == 0 || i3 == 1) {
            f5 = this.I0.f();
        } else {
            if (i3 != 2) {
                return 0;
            }
            f5 = this.I0.f() / 2.0f;
        }
        return (int) f5;
    }

    public final boolean g() {
        return this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof y2.f);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f2107j;
        if (editText == null) {
            return super.getBaseline();
        }
        return f() + getPaddingTop() + editText.getBaseline();
    }

    public v2.f getBoxBackground() {
        int i3 = this.K;
        if (i3 == 1 || i3 == 2) {
            return this.G;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.Q;
    }

    public int getBoxBackgroundMode() {
        return this.K;
    }

    public float getBoxCornerRadiusBottomEnd() {
        v2.f fVar = this.G;
        return fVar.f4100f.f4117a.f4139h.a(fVar.h());
    }

    public float getBoxCornerRadiusBottomStart() {
        v2.f fVar = this.G;
        return fVar.f4100f.f4117a.g.a(fVar.h());
    }

    public float getBoxCornerRadiusTopEnd() {
        v2.f fVar = this.G;
        return fVar.f4100f.f4117a.f4138f.a(fVar.h());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.G.l();
    }

    public int getBoxStrokeColor() {
        return this.A0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.B0;
    }

    public int getBoxStrokeWidth() {
        return this.N;
    }

    public int getBoxStrokeWidthFocused() {
        return this.O;
    }

    public int getCounterMaxLength() {
        return this.f2114n;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f2112m && this.o && (textView = this.f2116p) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f2129x;
    }

    public ColorStateList getCounterTextColor() {
        return this.f2129x;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f2128w0;
    }

    public EditText getEditText() {
        return this.f2107j;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f2108j0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f2108j0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f2104h0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f2108j0;
    }

    public CharSequence getError() {
        l lVar = this.l;
        if (lVar.f4535k) {
            return lVar.f4534j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.l.f4536m;
    }

    public int getErrorCurrentTextColors() {
        return this.l.g();
    }

    public Drawable getErrorIconDrawable() {
        return this.f2125u0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.l.g();
    }

    public CharSequence getHelperText() {
        l lVar = this.l;
        if (lVar.f4539q) {
            return lVar.f4538p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        TextView textView = this.l.f4540r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.I0.f();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.I0.g();
    }

    public ColorStateList getHintTextColor() {
        return this.f2130x0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f2108j0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f2108j0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.t) {
            return this.f2121s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f2127w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.v;
    }

    public CharSequence getPrefixText() {
        return this.f2133z;
    }

    public ColorStateList getPrefixTextColor() {
        return this.A.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.A;
    }

    public CharSequence getStartIconContentDescription() {
        return this.V.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.V.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.B;
    }

    public ColorStateList getSuffixTextColor() {
        return this.C.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.C;
    }

    public Typeface getTypeface() {
        return this.U;
    }

    public final int h(int i3, boolean z4) {
        int compoundPaddingLeft = this.f2107j.getCompoundPaddingLeft() + i3;
        return (this.f2133z == null || z4) ? compoundPaddingLeft : (compoundPaddingLeft - this.A.getMeasuredWidth()) + this.A.getPaddingLeft();
    }

    public final int i(int i3, boolean z4) {
        int compoundPaddingRight = i3 - this.f2107j.getCompoundPaddingRight();
        return (this.f2133z == null || !z4) ? compoundPaddingRight : compoundPaddingRight + (this.A.getMeasuredWidth() - this.A.getPaddingRight());
    }

    public final boolean j() {
        return this.f2104h0 != 0;
    }

    public boolean k() {
        return this.f2105i.getVisibility() == 0 && this.f2108j0.getVisibility() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        EditText editText;
        EditText editText2;
        int paddingStart;
        int dimensionPixelSize;
        int paddingEnd;
        Resources resources;
        int i3;
        Resources resources2;
        int i5;
        int i6 = this.K;
        if (i6 == 0) {
            this.G = null;
        } else {
            if (i6 == 1) {
                this.G = new v2.f(this.I);
                this.H = new v2.f();
                editText = this.f2107j;
                if (editText == null && this.G != null && editText.getBackground() == null && this.K != 0) {
                    EditText editText3 = this.f2107j;
                    v2.f fVar = this.G;
                    WeakHashMap<View, q> weakHashMap = o.f2931a;
                    editText3.setBackground(fVar);
                }
                F();
                if (this.K == 1) {
                    if (s2.c.e(getContext())) {
                        resources2 = getResources();
                        i5 = R.dimen.material_font_2_0_box_collapsed_padding_top;
                    } else if (s2.c.d(getContext())) {
                        resources2 = getResources();
                        i5 = R.dimen.material_font_1_3_box_collapsed_padding_top;
                    }
                    this.L = resources2.getDimensionPixelSize(i5);
                }
                if (this.f2107j != null && this.K == 1) {
                    if (!s2.c.e(getContext())) {
                        editText2 = this.f2107j;
                        WeakHashMap<View, q> weakHashMap2 = o.f2931a;
                        paddingStart = editText2.getPaddingStart();
                        dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top);
                        paddingEnd = this.f2107j.getPaddingEnd();
                        resources = getResources();
                        i3 = R.dimen.material_filled_edittext_font_2_0_padding_bottom;
                    } else if (s2.c.d(getContext())) {
                        editText2 = this.f2107j;
                        WeakHashMap<View, q> weakHashMap3 = o.f2931a;
                        paddingStart = editText2.getPaddingStart();
                        dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top);
                        paddingEnd = this.f2107j.getPaddingEnd();
                        resources = getResources();
                        i3 = R.dimen.material_filled_edittext_font_1_3_padding_bottom;
                    }
                    editText2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i3));
                }
                if (this.K == 0) {
                    x();
                    return;
                }
                return;
            }
            if (i6 != 2) {
                throw new IllegalArgumentException(this.K + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.G = (!this.D || (this.G instanceof y2.f)) ? new v2.f(this.I) : new y2.f(this.I);
        }
        this.H = null;
        editText = this.f2107j;
        if (editText == null && this.G != null && editText.getBackground() == null && this.K != 0) {
        }
        F();
        if (this.K == 1) {
        }
        if (this.f2107j != null) {
            if (!s2.c.e(getContext())) {
            }
            editText2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i3));
        }
        if (this.K == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        float f5;
        float fB;
        float f6;
        if (g()) {
            RectF rectF = this.T;
            q2.c cVar = this.I0;
            int width = this.f2107j.getWidth();
            int gravity = this.f2107j.getGravity();
            boolean zC = cVar.c(cVar.f3699w);
            cVar.f3701y = zC;
            if (gravity == 17 || (gravity & 7) == 1) {
                f5 = width / 2.0f;
                fB = cVar.b() / 2.0f;
            } else {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? zC : !zC) {
                    f6 = cVar.f3686e.left;
                    rectF.left = f6;
                    Rect rect = cVar.f3686e;
                    rectF.top = rect.top;
                    rectF.right = (gravity != 17 || (gravity & 7) == 1) ? (width / 2.0f) + (cVar.b() / 2.0f) : ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !cVar.f3701y : cVar.f3701y) ? rect.right : cVar.b() + f6;
                    float f7 = cVar.f() + cVar.f3686e.top;
                    rectF.bottom = f7;
                    float f8 = rectF.left;
                    float f9 = this.J;
                    rectF.left = f8 - f9;
                    rectF.top -= f9;
                    rectF.right += f9;
                    rectF.bottom = f7 + f9;
                    rectF.offset(-getPaddingLeft(), -getPaddingTop());
                    y2.f fVar = (y2.f) this.G;
                    Objects.requireNonNull(fVar);
                    fVar.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
                }
                f5 = cVar.f3686e.right;
                fB = cVar.b();
            }
            f6 = f5 - fB;
            rectF.left = f6;
            Rect rect2 = cVar.f3686e;
            rectF.top = rect2.top;
            rectF.right = (gravity != 17 || (gravity & 7) == 1) ? (width / 2.0f) + (cVar.b() / 2.0f) : ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !cVar.f3701y : cVar.f3701y) ? rect2.right : cVar.b() + f6;
            float f72 = cVar.f() + cVar.f3686e.top;
            rectF.bottom = f72;
            float f82 = rectF.left;
            float f92 = this.J;
            rectF.left = f82 - f92;
            rectF.top -= f92;
            rectF.right += f92;
            rectF.bottom = f72 + f92;
            rectF.offset(-getPaddingLeft(), -getPaddingTop());
            y2.f fVar2 = (y2.f) this.G;
            Objects.requireNonNull(fVar2);
            fVar2.x(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public void o() {
        p(this.f2108j0, this.f2111l0);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0175  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        super.onLayout(z4, i3, i5, i6, i7);
        EditText editText = this.f2107j;
        if (editText == null) {
            return;
        }
        Rect rect = this.R;
        q2.d.a(this, editText, rect);
        v2.f fVar = this.H;
        if (fVar != null) {
            int i13 = rect.bottom;
            fVar.setBounds(rect.left, i13 - this.O, rect.right, i13);
        }
        if (!this.D) {
            return;
        }
        q2.c cVar = this.I0;
        float textSize = this.f2107j.getTextSize();
        if (cVar.f3689i != textSize) {
            cVar.f3689i = textSize;
            cVar.k();
        }
        int gravity = this.f2107j.getGravity();
        this.I0.n((gravity & (-113)) | 48);
        q2.c cVar2 = this.I0;
        if (cVar2.g != gravity) {
            cVar2.g = gravity;
            cVar2.k();
        }
        q2.c cVar3 = this.I0;
        if (this.f2107j == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.S;
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        boolean z5 = false;
        boolean z6 = getLayoutDirection() == 1;
        rect2.bottom = rect.bottom;
        int i14 = this.K;
        if (i14 == 1) {
            rect2.left = h(rect.left, z6);
            paddingTop = rect.top + this.L;
        } else {
            if (i14 == 2) {
                rect2.left = this.f2107j.getPaddingLeft() + rect.left;
                rect2.top = rect.top - f();
                i8 = rect.right - this.f2107j.getPaddingRight();
                rect2.right = i8;
                Objects.requireNonNull(cVar3);
                i9 = rect2.left;
                i10 = rect2.top;
                i11 = rect2.right;
                i12 = rect2.bottom;
                if (!q2.c.l(cVar3.f3686e, i9, i10, i11, i12)) {
                    cVar3.f3686e.set(i9, i10, i11, i12);
                    cVar3.D = true;
                    cVar3.j();
                }
                q2.c cVar4 = this.I0;
                if (this.f2107j != null) {
                    throw new IllegalStateException();
                }
                Rect rect3 = this.S;
                TextPaint textPaint = cVar4.F;
                textPaint.setTextSize(cVar4.f3689i);
                textPaint.setTypeface(cVar4.t);
                textPaint.setLetterSpacing(0.0f);
                float f5 = -cVar4.F.ascent();
                rect3.left = this.f2107j.getCompoundPaddingLeft() + rect.left;
                rect3.top = this.K == 1 && this.f2107j.getMinLines() <= 1 ? (int) (rect.centerY() - (f5 / 2.0f)) : rect.top + this.f2107j.getCompoundPaddingTop();
                rect3.right = rect.right - this.f2107j.getCompoundPaddingRight();
                if (this.K == 1 && this.f2107j.getMinLines() <= 1) {
                    z5 = true;
                }
                int compoundPaddingBottom = z5 ? (int) (rect3.top + f5) : rect.bottom - this.f2107j.getCompoundPaddingBottom();
                rect3.bottom = compoundPaddingBottom;
                int i15 = rect3.left;
                int i16 = rect3.top;
                int i17 = rect3.right;
                if (!q2.c.l(cVar4.f3685d, i15, i16, i17, compoundPaddingBottom)) {
                    cVar4.f3685d.set(i15, i16, i17, compoundPaddingBottom);
                    cVar4.D = true;
                    cVar4.j();
                }
                this.I0.k();
                if (!g() || this.H0) {
                    return;
                }
                m();
                return;
            }
            rect2.left = h(rect.left, z6);
            paddingTop = getPaddingTop();
        }
        rect2.top = paddingTop;
        i8 = i(rect.right, z6);
        rect2.right = i8;
        Objects.requireNonNull(cVar3);
        i9 = rect2.left;
        i10 = rect2.top;
        i11 = rect2.right;
        i12 = rect2.bottom;
        if (!q2.c.l(cVar3.f3686e, i9, i10, i11, i12)) {
        }
        q2.c cVar42 = this.I0;
        if (this.f2107j != null) {
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i5) {
        EditText editText;
        int iMax;
        super.onMeasure(i3, i5);
        boolean z4 = false;
        if (this.f2107j != null && this.f2107j.getMeasuredHeight() < (iMax = Math.max(this.f2103h.getMeasuredHeight(), this.g.getMeasuredHeight()))) {
            this.f2107j.setMinimumHeight(iMax);
            z4 = true;
        }
        boolean zV = v();
        if (z4 || zV) {
            this.f2107j.post(new c());
        }
        if (this.f2124u != null && (editText = this.f2107j) != null) {
            this.f2124u.setGravity(editText.getGravity());
            this.f2124u.setPadding(this.f2107j.getCompoundPaddingLeft(), this.f2107j.getCompoundPaddingTop(), this.f2107j.getCompoundPaddingRight(), this.f2107j.getCompoundPaddingBottom());
        }
        A();
        D();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f3359f);
        setError(hVar.f2140h);
        if (hVar.f2141i) {
            this.f2108j0.post(new b());
        }
        setHint(hVar.f2142j);
        setHelperText(hVar.f2143k);
        setPlaceholderText(hVar.l);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.l.e()) {
            hVar.f2140h = getError();
        }
        hVar.f2141i = j() && this.f2108j0.isChecked();
        hVar.f2142j = getHint();
        hVar.f2143k = getHelperText();
        hVar.l = getPlaceholderText();
        return hVar;
    }

    public final void p(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = a0.a.g(drawable).mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r(TextView textView, int i3) {
        boolean z4 = true;
        try {
            j0.f.f(textView, i3);
            if (Build.VERSION.SDK_INT >= 23) {
                if (textView.getTextColors().getDefaultColor() != -65281) {
                    z4 = false;
                }
            }
        } catch (Exception unused) {
        }
        if (z4) {
            j0.f.f(textView, R.style.TextAppearance_AppCompat_Caption);
            textView.setTextColor(x.a.b(getContext(), R.color.design_error));
        }
    }

    public final void s() {
        if (this.f2116p != null) {
            EditText editText = this.f2107j;
            t(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setBoxBackgroundColor(int i3) {
        if (this.Q != i3) {
            this.Q = i3;
            this.C0 = i3;
            this.E0 = i3;
            this.F0 = i3;
            c();
        }
    }

    public void setBoxBackgroundColorResource(int i3) {
        setBoxBackgroundColor(x.a.b(getContext(), i3));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.C0 = defaultColor;
        this.Q = defaultColor;
        this.D0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.F0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i3) {
        if (i3 == this.K) {
            return;
        }
        this.K = i3;
        if (this.f2107j != null) {
            l();
        }
    }

    public void setBoxStrokeColor(int i3) {
        if (this.A0 != i3) {
            this.A0 = i3;
            F();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.A0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            F();
        } else {
            this.f2132y0 = colorStateList.getDefaultColor();
            this.G0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f2134z0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        }
        this.A0 = defaultColor;
        F();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.B0 != colorStateList) {
            this.B0 = colorStateList;
            F();
        }
    }

    public void setBoxStrokeWidth(int i3) {
        this.N = i3;
        F();
    }

    public void setBoxStrokeWidthFocused(int i3) {
        this.O = i3;
        F();
    }

    public void setBoxStrokeWidthFocusedResource(int i3) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i3));
    }

    public void setBoxStrokeWidthResource(int i3) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i3));
    }

    public void setCounterEnabled(boolean z4) {
        if (this.f2112m != z4) {
            if (z4) {
                b0 b0Var = new b0(getContext(), null);
                this.f2116p = b0Var;
                b0Var.setId(R.id.textinput_counter);
                Typeface typeface = this.U;
                if (typeface != null) {
                    this.f2116p.setTypeface(typeface);
                }
                this.f2116p.setMaxLines(1);
                this.l.a(this.f2116p, 2);
                ((ViewGroup.MarginLayoutParams) this.f2116p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                u();
                s();
            } else {
                this.l.j(this.f2116p, 2);
                this.f2116p = null;
            }
            this.f2112m = z4;
        }
    }

    public void setCounterMaxLength(int i3) {
        if (this.f2114n != i3) {
            if (i3 <= 0) {
                i3 = -1;
            }
            this.f2114n = i3;
            if (this.f2112m) {
                s();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i3) {
        if (this.f2118q != i3) {
            this.f2118q = i3;
            u();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f2131y != colorStateList) {
            this.f2131y = colorStateList;
            u();
        }
    }

    public void setCounterTextAppearance(int i3) {
        if (this.f2119r != i3) {
            this.f2119r = i3;
            u();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f2129x != colorStateList) {
            this.f2129x = colorStateList;
            u();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f2128w0 = colorStateList;
        this.f2130x0 = colorStateList;
        if (this.f2107j != null) {
            y(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        n(this, z4);
        super.setEnabled(z4);
    }

    public void setEndIconActivated(boolean z4) {
        this.f2108j0.setActivated(z4);
    }

    public void setEndIconCheckable(boolean z4) {
        this.f2108j0.setCheckable(z4);
    }

    public void setEndIconContentDescription(int i3) {
        setEndIconContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f2108j0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i3) {
        setEndIconDrawable(i3 != 0 ? e.a.b(getContext(), i3) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f2108j0.setImageDrawable(drawable);
        o();
    }

    public void setEndIconMode(int i3) {
        int i5 = this.f2104h0;
        this.f2104h0 = i3;
        Iterator<g> it = this.f2110k0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i5);
        }
        setEndIconVisible(i3 != 0);
        if (getEndIconDelegate().b(this.K)) {
            getEndIconDelegate().a();
            d();
        } else {
            StringBuilder sbL = androidx.activity.result.a.l("The current box background mode ");
            sbL.append(this.K);
            sbL.append(" is not supported by the end icon mode ");
            sbL.append(i3);
            throw new IllegalStateException(sbL.toString());
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f2108j0;
        View.OnLongClickListener onLongClickListener = this.f2122s0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2122s0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2108j0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f2111l0 != colorStateList) {
            this.f2111l0 = colorStateList;
            this.f2113m0 = true;
            d();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.n0 != mode) {
            this.n0 = mode;
            this.f2115o0 = true;
            d();
        }
    }

    public void setEndIconVisible(boolean z4) {
        if (k() != z4) {
            this.f2108j0.setVisibility(z4 ? 0 : 8);
            D();
            v();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.l.f4535k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.l.i();
            return;
        }
        l lVar = this.l;
        lVar.c();
        lVar.f4534j = charSequence;
        lVar.l.setText(charSequence);
        int i3 = lVar.f4532h;
        if (i3 != 1) {
            lVar.f4533i = 1;
        }
        lVar.l(i3, lVar.f4533i, lVar.k(lVar.l, charSequence));
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        l lVar = this.l;
        lVar.f4536m = charSequence;
        TextView textView = lVar.l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z4) {
        l lVar = this.l;
        if (lVar.f4535k == z4) {
            return;
        }
        lVar.c();
        if (z4) {
            b0 b0Var = new b0(lVar.f4527a, null);
            lVar.l = b0Var;
            b0Var.setId(R.id.textinput_error);
            lVar.l.setTextAlignment(5);
            Typeface typeface = lVar.f4542u;
            if (typeface != null) {
                lVar.l.setTypeface(typeface);
            }
            int i3 = lVar.f4537n;
            lVar.f4537n = i3;
            TextView textView = lVar.l;
            if (textView != null) {
                lVar.f4528b.r(textView, i3);
            }
            ColorStateList colorStateList = lVar.o;
            lVar.o = colorStateList;
            TextView textView2 = lVar.l;
            if (textView2 != null && colorStateList != null) {
                textView2.setTextColor(colorStateList);
            }
            CharSequence charSequence = lVar.f4536m;
            lVar.f4536m = charSequence;
            TextView textView3 = lVar.l;
            if (textView3 != null) {
                textView3.setContentDescription(charSequence);
            }
            lVar.l.setVisibility(4);
            TextView textView4 = lVar.l;
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            textView4.setAccessibilityLiveRegion(1);
            lVar.a(lVar.l, 0);
        } else {
            lVar.i();
            lVar.j(lVar.l, 0);
            lVar.l = null;
            lVar.f4528b.w();
            lVar.f4528b.F();
        }
        lVar.f4535k = z4;
    }

    public void setErrorIconDrawable(int i3) {
        setErrorIconDrawable(i3 != 0 ? e.a.b(getContext(), i3) : null);
        p(this.f2125u0, this.f2126v0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f2125u0;
        View.OnLongClickListener onLongClickListener = this.f2123t0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2123t0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f2125u0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f2126v0 = colorStateList;
        Drawable drawable = this.f2125u0.getDrawable();
        if (drawable != null) {
            drawable = a0.a.g(drawable).mutate();
            drawable.setTintList(colorStateList);
        }
        if (this.f2125u0.getDrawable() != drawable) {
            this.f2125u0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f2125u0.getDrawable();
        if (drawable != null) {
            drawable = a0.a.g(drawable).mutate();
            drawable.setTintMode(mode);
        }
        if (this.f2125u0.getDrawable() != drawable) {
            this.f2125u0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i3) {
        l lVar = this.l;
        lVar.f4537n = i3;
        TextView textView = lVar.l;
        if (textView != null) {
            lVar.f4528b.r(textView, i3);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        l lVar = this.l;
        lVar.o = colorStateList;
        TextView textView = lVar.l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z4) {
        if (this.J0 != z4) {
            this.J0 = z4;
            y(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (this.l.f4539q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!this.l.f4539q) {
            setHelperTextEnabled(true);
        }
        l lVar = this.l;
        lVar.c();
        lVar.f4538p = charSequence;
        lVar.f4540r.setText(charSequence);
        int i3 = lVar.f4532h;
        if (i3 != 2) {
            lVar.f4533i = 2;
        }
        lVar.l(i3, lVar.f4533i, lVar.k(lVar.f4540r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        l lVar = this.l;
        lVar.t = colorStateList;
        TextView textView = lVar.f4540r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z4) {
        l lVar = this.l;
        if (lVar.f4539q == z4) {
            return;
        }
        lVar.c();
        if (z4) {
            b0 b0Var = new b0(lVar.f4527a, null);
            lVar.f4540r = b0Var;
            b0Var.setId(R.id.textinput_helper_text);
            lVar.f4540r.setTextAlignment(5);
            Typeface typeface = lVar.f4542u;
            if (typeface != null) {
                lVar.f4540r.setTypeface(typeface);
            }
            lVar.f4540r.setVisibility(4);
            TextView textView = lVar.f4540r;
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            textView.setAccessibilityLiveRegion(1);
            int i3 = lVar.f4541s;
            lVar.f4541s = i3;
            TextView textView2 = lVar.f4540r;
            if (textView2 != null) {
                j0.f.f(textView2, i3);
            }
            ColorStateList colorStateList = lVar.t;
            lVar.t = colorStateList;
            TextView textView3 = lVar.f4540r;
            if (textView3 != null && colorStateList != null) {
                textView3.setTextColor(colorStateList);
            }
            lVar.a(lVar.f4540r, 1);
        } else {
            lVar.c();
            int i5 = lVar.f4532h;
            if (i5 == 2) {
                lVar.f4533i = 0;
            }
            lVar.l(i5, lVar.f4533i, lVar.k(lVar.f4540r, null));
            lVar.j(lVar.f4540r, 1);
            lVar.f4540r = null;
            lVar.f4528b.w();
            lVar.f4528b.F();
        }
        lVar.f4539q = z4;
    }

    public void setHelperTextTextAppearance(int i3) {
        l lVar = this.l;
        lVar.f4541s = i3;
        TextView textView = lVar.f4540r;
        if (textView != null) {
            j0.f.f(textView, i3);
        }
    }

    public void setHint(int i3) {
        setHint(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z4) {
        this.K0 = z4;
    }

    public void setHintEnabled(boolean z4) {
        if (z4 != this.D) {
            this.D = z4;
            if (z4) {
                CharSequence hint = this.f2107j.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        setHint(hint);
                    }
                    this.f2107j.setHint((CharSequence) null);
                }
                this.F = true;
            } else {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.f2107j.getHint())) {
                    this.f2107j.setHint(this.E);
                }
                setHintInternal(null);
            }
            if (this.f2107j != null) {
                x();
            }
        }
    }

    public void setHintTextAppearance(int i3) {
        q2.c cVar = this.I0;
        s2.d dVar = new s2.d(cVar.f3683a.getContext(), i3);
        ColorStateList colorStateList = dVar.f3846a;
        if (colorStateList != null) {
            cVar.l = colorStateList;
        }
        float f5 = dVar.f3854k;
        if (f5 != 0.0f) {
            cVar.f3690j = f5;
        }
        ColorStateList colorStateList2 = dVar.f3847b;
        if (colorStateList2 != null) {
            cVar.L = colorStateList2;
        }
        cVar.J = dVar.f3850f;
        cVar.K = dVar.g;
        cVar.I = dVar.f3851h;
        cVar.M = dVar.f3853j;
        s2.a aVar = cVar.v;
        if (aVar != null) {
            aVar.f3845h = true;
        }
        q2.b bVar = new q2.b(cVar);
        dVar.a();
        cVar.v = new s2.a(bVar, dVar.f3856n);
        dVar.b(cVar.f3683a.getContext(), cVar.v);
        cVar.k();
        this.f2130x0 = this.I0.l;
        if (this.f2107j != null) {
            y(false, false);
            x();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f2130x0 != colorStateList) {
            if (this.f2128w0 == null) {
                q2.c cVar = this.I0;
                if (cVar.l != colorStateList) {
                    cVar.l = colorStateList;
                    cVar.k();
                }
            }
            this.f2130x0 = colorStateList;
            if (this.f2107j != null) {
                y(false, false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i3) {
        setPasswordVisibilityToggleContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f2108j0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i3) {
        setPasswordVisibilityToggleDrawable(i3 != 0 ? e.a.b(getContext(), i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f2108j0.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z4) {
        if (z4 && this.f2104h0 != 1) {
            setEndIconMode(1);
        } else {
            if (z4) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f2111l0 = colorStateList;
        this.f2113m0 = true;
        d();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.n0 = mode;
        this.f2115o0 = true;
        d();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.t && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.t) {
                setPlaceholderTextEnabled(true);
            }
            this.f2121s = charSequence;
        }
        EditText editText = this.f2107j;
        z(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(int i3) {
        this.f2127w = i3;
        TextView textView = this.f2124u;
        if (textView != null) {
            j0.f.f(textView, i3);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            TextView textView = this.f2124u;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f2133z = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.A.setText(charSequence);
        B();
    }

    public void setPrefixTextAppearance(int i3) {
        j0.f.f(this.A, i3);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.A.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z4) {
        this.V.setCheckable(z4);
    }

    public void setStartIconContentDescription(int i3) {
        setStartIconContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.V.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i3) {
        setStartIconDrawable(i3 != 0 ? e.a.b(getContext(), i3) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.V.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            p(this.V, this.W);
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.V;
        View.OnLongClickListener onLongClickListener = this.f2101f0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2101f0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.V;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.W != colorStateList) {
            this.W = colorStateList;
            this.f2095a0 = true;
            e(this.V, true, colorStateList, this.f2097c0, this.f2096b0);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f2096b0 != mode) {
            this.f2096b0 = mode;
            this.f2097c0 = true;
            e(this.V, this.f2095a0, this.W, true, mode);
        }
    }

    public void setStartIconVisible(boolean z4) {
        if ((this.V.getVisibility() == 0) != z4) {
            this.V.setVisibility(z4 ? 0 : 8);
            A();
            v();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.B = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.C.setText(charSequence);
        E();
    }

    public void setSuffixTextAppearance(int i3) {
        j0.f.f(this.C, i3);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.C.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f2107j;
        if (editText != null) {
            o.t(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.U) {
            this.U = typeface;
            this.I0.q(typeface);
            l lVar = this.l;
            if (typeface != lVar.f4542u) {
                lVar.f4542u = typeface;
                TextView textView = lVar.l;
                if (textView != null) {
                    textView.setTypeface(typeface);
                }
                TextView textView2 = lVar.f4540r;
                if (textView2 != null) {
                    textView2.setTypeface(typeface);
                }
            }
            TextView textView3 = this.f2116p;
            if (textView3 != null) {
                textView3.setTypeface(typeface);
            }
        }
    }

    public void t(int i3) {
        boolean z4 = this.o;
        int i5 = this.f2114n;
        if (i5 == -1) {
            this.f2116p.setText(String.valueOf(i3));
            this.f2116p.setContentDescription(null);
            this.o = false;
        } else {
            this.o = i3 > i5;
            Context context = getContext();
            this.f2116p.setContentDescription(context.getString(this.o ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i3), Integer.valueOf(this.f2114n)));
            if (z4 != this.o) {
                u();
            }
            e0.a aVarC = e0.a.c();
            TextView textView = this.f2116p;
            String string = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i3), Integer.valueOf(this.f2114n));
            textView.setText(string != null ? aVarC.d(string, aVarC.c, true).toString() : null);
        }
        if (this.f2107j == null || z4 == this.o) {
            return;
        }
        y(false, false);
        F();
        w();
    }

    public final void u() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f2116p;
        if (textView != null) {
            r(textView, this.o ? this.f2118q : this.f2119r);
            if (!this.o && (colorStateList2 = this.f2129x) != null) {
                this.f2116p.setTextColor(colorStateList2);
            }
            if (!this.o || (colorStateList = this.f2131y) == null) {
                return;
            }
            this.f2116p.setTextColor(colorStateList);
        }
    }

    public final boolean v() {
        boolean z4;
        if (this.f2107j == null) {
            return false;
        }
        boolean z5 = true;
        if (!(getStartIconDrawable() == null && this.f2133z == null) && this.g.getMeasuredWidth() > 0) {
            int measuredWidth = this.g.getMeasuredWidth() - this.f2107j.getPaddingLeft();
            if (this.f2098d0 == null || this.f2099e0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f2098d0 = colorDrawable;
                this.f2099e0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f2107j.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.f2098d0;
            if (drawable != drawable2) {
                this.f2107j.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z4 = true;
            }
            z4 = false;
        } else {
            if (this.f2098d0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f2107j.getCompoundDrawablesRelative();
                this.f2107j.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.f2098d0 = null;
                z4 = true;
            }
            z4 = false;
        }
        if ((this.f2125u0.getVisibility() == 0 || ((j() && k()) || this.B != null)) && this.f2103h.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.C.getMeasuredWidth() - this.f2107j.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative3 = this.f2107j.getCompoundDrawablesRelative();
            Drawable drawable3 = this.f2117p0;
            if (drawable3 == null || this.q0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f2117p0 = colorDrawable2;
                    this.q0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = compoundDrawablesRelative3[2];
                Drawable drawable5 = this.f2117p0;
                if (drawable4 != drawable5) {
                    this.f2120r0 = compoundDrawablesRelative3[2];
                    this.f2107j.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                } else {
                    z5 = z4;
                }
            } else {
                this.q0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f2107j.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f2117p0, compoundDrawablesRelative3[3]);
            }
        } else {
            if (this.f2117p0 == null) {
                return z4;
            }
            Drawable[] compoundDrawablesRelative4 = this.f2107j.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.f2117p0) {
                this.f2107j.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f2120r0, compoundDrawablesRelative4[3]);
            } else {
                z5 = z4;
            }
            this.f2117p0 = null;
        }
        return z5;
    }

    public void w() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f2107j;
        if (editText == null || this.K != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (g0.a(background)) {
            background = background.mutate();
        }
        if (this.l.e()) {
            currentTextColor = this.l.g();
        } else {
            if (!this.o || (textView = this.f2116p) == null) {
                a0.a.a(background);
                this.f2107j.refreshDrawableState();
                return;
            }
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(j.c(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public final void x() {
        if (this.K != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2100f.getLayoutParams();
            int iF = f();
            if (iF != layoutParams.topMargin) {
                layoutParams.topMargin = iF;
                this.f2100f.requestLayout();
            }
        }
    }

    public final void y(boolean z4, boolean z5) {
        ColorStateList textColors;
        q2.c cVar;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f2107j;
        boolean z6 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f2107j;
        boolean z7 = editText2 != null && editText2.hasFocus();
        boolean zE = this.l.e();
        ColorStateList colorStateList = this.f2128w0;
        if (colorStateList != null) {
            q2.c cVar2 = this.I0;
            if (cVar2.l != colorStateList) {
                cVar2.l = colorStateList;
                cVar2.k();
            }
            q2.c cVar3 = this.I0;
            ColorStateList colorStateList2 = this.f2128w0;
            if (cVar3.f3691k != colorStateList2) {
                cVar3.f3691k = colorStateList2;
                cVar3.k();
            }
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f2128w0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.G0) : this.G0;
            this.I0.m(ColorStateList.valueOf(colorForState));
            q2.c cVar4 = this.I0;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorForState);
            if (cVar4.f3691k != colorStateListValueOf) {
                cVar4.f3691k = colorStateListValueOf;
                cVar4.k();
            }
        } else if (zE) {
            q2.c cVar5 = this.I0;
            TextView textView2 = this.l.l;
            cVar5.m(textView2 != null ? textView2.getTextColors() : null);
        } else {
            if (this.o && (textView = this.f2116p) != null) {
                cVar = this.I0;
                textColors = textView.getTextColors();
            } else if (z7 && (textColors = this.f2130x0) != null) {
                cVar = this.I0;
            }
            cVar.m(textColors);
        }
        if (z6 || !this.J0 || (isEnabled() && z7)) {
            if (z5 || this.H0) {
                ValueAnimator valueAnimator = this.L0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.L0.cancel();
                }
                if (z4 && this.K0) {
                    b(1.0f);
                } else {
                    this.I0.o(1.0f);
                }
                this.H0 = false;
                if (g()) {
                    m();
                }
                EditText editText3 = this.f2107j;
                z(editText3 != null ? editText3.getText().length() : 0);
                B();
                E();
                return;
            }
            return;
        }
        if (z5 || !this.H0) {
            ValueAnimator valueAnimator2 = this.L0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.L0.cancel();
            }
            if (z4 && this.K0) {
                b(0.0f);
            } else {
                this.I0.o(0.0f);
            }
            if (g() && (!((y2.f) this.G).E.isEmpty()) && g()) {
                ((y2.f) this.G).x(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.H0 = true;
            TextView textView3 = this.f2124u;
            if (textView3 != null && this.t) {
                textView3.setText((CharSequence) null);
                this.f2124u.setVisibility(4);
            }
            B();
            E();
        }
    }

    public final void z(int i3) {
        if (i3 != 0 || this.H0) {
            TextView textView = this.f2124u;
            if (textView == null || !this.t) {
                return;
            }
            textView.setText((CharSequence) null);
            this.f2124u.setVisibility(4);
            return;
        }
        TextView textView2 = this.f2124u;
        if (textView2 == null || !this.t) {
            return;
        }
        textView2.setText(this.f2121s);
        this.f2124u.setVisibility(0);
        this.f2124u.bringToFront();
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f2125u0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.l.f4535k);
    }
}
