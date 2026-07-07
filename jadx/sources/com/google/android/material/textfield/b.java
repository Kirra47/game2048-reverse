package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.Objects;
import java.util.WeakHashMap;
import q2.j;
import v2.f;
import v2.i;
import y2.g;
import y2.h;
import y2.i;
import y2.k;

/* JADX INFO: loaded from: classes.dex */
public class b extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f2155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View.OnFocusChangeListener f2156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout.e f2157f;
    public final TextInputLayout.f g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"ClickableViewAccessibility"})
    public final TextInputLayout.g f2158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2161k;
    public StateListDrawable l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public v2.f f2162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AccessibilityManager f2163n;
    public ValueAnimator o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f2164p;

    public class a extends j {

        /* JADX INFO: renamed from: com.google.android.material.textfield.b$a$a, reason: collision with other inner class name */
        public class RunnableC0022a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f2166f;

            public RunnableC0022a(AutoCompleteTextView autoCompleteTextView) {
                this.f2166f = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f2166f.isPopupShowing();
                b.f(b.this, zIsPopupShowing);
                b.this.f2159i = zIsPopupShowing;
            }
        }

        public a() {
        }

        @Override // q2.j, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView autoCompleteTextViewD = b.d(b.this.f4525a.getEditText());
            if (b.this.f2163n.isTouchExplorationEnabled() && b.e(autoCompleteTextViewD) && !b.this.c.hasFocus()) {
                autoCompleteTextViewD.dismissDropDown();
            }
            autoCompleteTextViewD.post(new RunnableC0022a(autoCompleteTextViewD));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.b$b, reason: collision with other inner class name */
    public class ViewOnFocusChangeListenerC0023b implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0023b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z4) {
            b.this.f4525a.setEndIconActivated(z4);
            if (z4) {
                return;
            }
            b.f(b.this, false);
            b.this.f2159i = false;
        }
    }

    public class c extends TextInputLayout.e {
        public c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, g0.a
        public void d(View view, h0.b bVar) {
            boolean zIsShowingHintText;
            super.d(view, bVar);
            if (!b.e(b.this.f4525a.getEditText())) {
                bVar.f3054a.setClassName(Spinner.class.getName());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                zIsShowingHintText = bVar.f3054a.isShowingHintText();
            } else {
                Bundle bundleF = bVar.f();
                zIsShowingHintText = bundleF != null && (bundleF.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) == 4;
            }
            if (zIsShowingHintText) {
                bVar.k(null);
            }
        }

        @Override // g0.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            this.f2907a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            AutoCompleteTextView autoCompleteTextViewD = b.d(b.this.f4525a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && b.this.f2163n.isTouchExplorationEnabled() && !b.e(b.this.f4525a.getEditText())) {
                b.g(b.this, autoCompleteTextViewD);
            }
        }
    }

    public class d implements TextInputLayout.f {
        public d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0107  */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(TextInputLayout textInputLayout) {
            Drawable drawable;
            AutoCompleteTextView autoCompleteTextViewD = b.d(textInputLayout.getEditText());
            b bVar = b.this;
            int boxBackgroundMode = bVar.f4525a.getBoxBackgroundMode();
            if (boxBackgroundMode != 2) {
                if (boxBackgroundMode == 1) {
                    drawable = bVar.l;
                }
                b bVar2 = b.this;
                Objects.requireNonNull(bVar2);
                if (!(autoCompleteTextViewD.getKeyListener() == null)) {
                    int boxBackgroundMode2 = bVar2.f4525a.getBoxBackgroundMode();
                    v2.f boxBackground = bVar2.f4525a.getBoxBackground();
                    int iA = v2.e.A(autoCompleteTextViewD, R.attr.colorControlHighlight);
                    int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
                    if (boxBackgroundMode2 == 2) {
                        int iA2 = v2.e.A(autoCompleteTextViewD, R.attr.colorSurface);
                        v2.f fVar = new v2.f(boxBackground.f4100f.f4117a);
                        int iN = v2.e.N(iA, iA2, 0.1f);
                        fVar.p(new ColorStateList(iArr, new int[]{iN, 0}));
                        fVar.setTint(iA2);
                        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iN, iA2});
                        v2.f fVar2 = new v2.f(boxBackground.f4100f.f4117a);
                        fVar2.setTint(-1);
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, fVar, fVar2), boxBackground});
                        WeakHashMap<View, q> weakHashMap = o.f2931a;
                        autoCompleteTextViewD.setBackground(layerDrawable);
                    } else if (boxBackgroundMode2 == 1) {
                        int boxBackgroundColor = bVar2.f4525a.getBoxBackgroundColor();
                        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{v2.e.N(iA, boxBackgroundColor, 0.1f), boxBackgroundColor}), boxBackground, boxBackground);
                        WeakHashMap<View, q> weakHashMap2 = o.f2931a;
                        autoCompleteTextViewD.setBackground(rippleDrawable);
                    }
                }
                b bVar3 = b.this;
                Objects.requireNonNull(bVar3);
                autoCompleteTextViewD.setOnTouchListener(new h(bVar3, autoCompleteTextViewD));
                autoCompleteTextViewD.setOnFocusChangeListener(bVar3.f2156e);
                autoCompleteTextViewD.setOnDismissListener(new i(bVar3));
                autoCompleteTextViewD.setThreshold(0);
                autoCompleteTextViewD.removeTextChangedListener(b.this.f2155d);
                autoCompleteTextViewD.addTextChangedListener(b.this.f2155d);
                textInputLayout.setEndIconCheckable(true);
                textInputLayout.setErrorIconDrawable((Drawable) null);
                if (!(autoCompleteTextViewD.getKeyListener() != null)) {
                    CheckableImageButton checkableImageButton = b.this.c;
                    WeakHashMap<View, q> weakHashMap3 = o.f2931a;
                    checkableImageButton.setImportantForAccessibility(2);
                }
                textInputLayout.setTextInputAccessibilityDelegate(b.this.f2157f);
                textInputLayout.setEndIconVisible(true);
            }
            drawable = bVar.f2162m;
            autoCompleteTextViewD.setDropDownBackgroundDrawable(drawable);
            b bVar22 = b.this;
            Objects.requireNonNull(bVar22);
            if (!(autoCompleteTextViewD.getKeyListener() == null)) {
            }
            b bVar32 = b.this;
            Objects.requireNonNull(bVar32);
            autoCompleteTextViewD.setOnTouchListener(new h(bVar32, autoCompleteTextViewD));
            autoCompleteTextViewD.setOnFocusChangeListener(bVar32.f2156e);
            autoCompleteTextViewD.setOnDismissListener(new i(bVar32));
            autoCompleteTextViewD.setThreshold(0);
            autoCompleteTextViewD.removeTextChangedListener(b.this.f2155d);
            autoCompleteTextViewD.addTextChangedListener(b.this.f2155d);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!(autoCompleteTextViewD.getKeyListener() != null)) {
            }
            textInputLayout.setTextInputAccessibilityDelegate(b.this.f2157f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class e implements TextInputLayout.g {

        public class a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f2171f;

            public a(AutoCompleteTextView autoCompleteTextView) {
                this.f2171f = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2171f.removeTextChangedListener(b.this.f2155d);
            }
        }

        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i3) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i3 != 3) {
                return;
            }
            autoCompleteTextView.post(new a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == b.this.f2156e) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            autoCompleteTextView.setOnDismissListener(null);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.g(b.this, (AutoCompleteTextView) b.this.f4525a.getEditText());
        }
    }

    public b(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2155d = new a();
        this.f2156e = new ViewOnFocusChangeListenerC0023b();
        this.f2157f = new c(this.f4525a);
        this.g = new d();
        this.f2158h = new e();
        this.f2159i = false;
        this.f2160j = false;
        this.f2161k = Long.MAX_VALUE;
    }

    public static AutoCompleteTextView d(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static boolean e(EditText editText) {
        return editText.getKeyListener() != null;
    }

    public static void f(b bVar, boolean z4) {
        if (bVar.f2160j != z4) {
            bVar.f2160j = z4;
            bVar.f2164p.cancel();
            bVar.o.start();
        }
    }

    public static void g(b bVar, AutoCompleteTextView autoCompleteTextView) {
        Objects.requireNonNull(bVar);
        if (autoCompleteTextView == null) {
            return;
        }
        if (bVar.i()) {
            bVar.f2159i = false;
        }
        if (bVar.f2159i) {
            bVar.f2159i = false;
            return;
        }
        boolean z4 = bVar.f2160j;
        boolean z5 = !z4;
        if (z4 != z5) {
            bVar.f2160j = z5;
            bVar.f2164p.cancel();
            bVar.o.start();
        }
        if (!bVar.f2160j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    @Override // y2.k
    public void a() {
        float dimensionPixelOffset = this.f4526b.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f4526b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f4526b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        v2.f fVarH = h(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        v2.f fVarH2 = h(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f2162m = fVarH;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.l = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, fVarH);
        this.l.addState(new int[0], fVarH2);
        this.f4525a.setEndIconDrawable(e.a.b(this.f4526b, R.drawable.mtrl_dropdown_arrow));
        TextInputLayout textInputLayout = this.f4525a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        this.f4525a.setEndIconOnClickListener(new f());
        this.f4525a.a(this.g);
        this.f4525a.f2110k0.add(this.f2158h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = a2.a.f38a;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new g(this));
        this.f2164p = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new g(this));
        this.o = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new y2.j(this));
        this.f2163n = (AccessibilityManager) this.f4526b.getSystemService("accessibility");
    }

    @Override // y2.k
    public boolean b(int i3) {
        return i3 != 0;
    }

    public final v2.f h(float f5, float f6, float f7, int i3) {
        i.b bVar = new i.b();
        bVar.e(f5);
        bVar.f(f5);
        bVar.c(f6);
        bVar.d(f6);
        v2.i iVarA = bVar.a();
        Context context = this.f4526b;
        String str = v2.f.B;
        int iC = s2.b.c(context, R.attr.colorSurface, v2.f.class.getSimpleName());
        v2.f fVar = new v2.f();
        fVar.f4100f.f4118b = new n2.a(context);
        fVar.w();
        fVar.p(ColorStateList.valueOf(iC));
        f.b bVar2 = fVar.f4100f;
        if (bVar2.o != f7) {
            bVar2.o = f7;
            fVar.w();
        }
        fVar.f4100f.f4117a = iVarA;
        fVar.invalidateSelf();
        f.b bVar3 = fVar.f4100f;
        if (bVar3.f4123i == null) {
            bVar3.f4123i = new Rect();
        }
        fVar.f4100f.f4123i.set(0, i3, 0, i3);
        fVar.invalidateSelf();
        return fVar;
    }

    public final boolean i() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f2161k;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }
}
