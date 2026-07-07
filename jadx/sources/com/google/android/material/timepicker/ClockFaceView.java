package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.material.timepicker.ClockHandView;
import com.magicalstory.game2048.R;
import g0.o;
import h0.b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends c implements ClockHandView.c {
    public final Rect A;
    public final RectF B;
    public final SparseArray<TextView> C;
    public final g0.a D;
    public final int[] E;
    public final float[] F;
    public final int G;
    public String[] H;
    public float I;
    public final ColorStateList J;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ClockHandView f2183z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.A = new Rect();
        this.B = new RectF();
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.C = sparseArray;
        this.F = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.G, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListA = s2.c.a(context, typedArrayObtainStyledAttributes, 1);
        this.J = colorStateListA;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f2183z = clockHandView;
        this.G = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListA.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.E = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.f2187j.add(this);
        int defaultColor = e.a.a(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListA2 = s2.c.a(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.D = new b(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.H = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        for (int i3 = 0; i3 < Math.max(this.H.length, size); i3++) {
            TextView textView = this.C.get(i3);
            if (i3 >= this.H.length) {
                removeView(textView);
                this.C.remove(i3);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    this.C.put(i3, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.H[i3]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i3));
                o.t(textView, this.D);
                textView.setTextColor(this.J);
            }
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void a(float f5, boolean z4) {
        if (Math.abs(this.I - f5) > 0.001f) {
            this.I = f5;
            l();
        }
    }

    public final void l() {
        RectF rectF = this.f2183z.f2190n;
        for (int i3 = 0; i3 < this.C.size(); i3++) {
            TextView textView = this.C.get(i3);
            if (textView != null) {
                textView.getDrawingRect(this.A);
                this.A.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.A);
                this.B.set(this.A);
                textView.getPaint().setShader(!RectF.intersects(rectF, this.B) ? null : new RadialGradient(rectF.centerX() - this.B.left, rectF.centerY() - this.B.top, 0.5f * rectF.width(), this.E, this.F, Shader.TileMode.CLAMP));
                textView.invalidate();
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) b.C0050b.a(1, this.H.length, false, 1).f3065a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        super.onLayout(z4, i3, i5, i6, i7);
        l();
    }
}
