package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements w2.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f2075f;
    public Button g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2077i;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3807a0);
        this.f2076h = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f2077i = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(int i3, int i5, int i6) {
        boolean z4;
        if (i3 != getOrientation()) {
            setOrientation(i3);
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.f2075f.getPaddingTop() == i5 && this.f2075f.getPaddingBottom() == i6) {
            return z4;
        }
        TextView textView = this.f2075f;
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i5, textView.getPaddingEnd(), i6);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i5, textView.getPaddingRight(), i6);
        return true;
    }

    public Button getActionView() {
        return this.g;
    }

    public TextView getMessageView() {
        return this.f2075f;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f2075f = (TextView) findViewById(R.id.snackbar_text);
        this.g = (Button) findViewById(R.id.snackbar_action);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i3, int i5) {
        super.onMeasure(i3, i5);
        if (this.f2076h > 0) {
            int measuredWidth = getMeasuredWidth();
            int i6 = this.f2076h;
            if (measuredWidth > i6) {
                i3 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                super.onMeasure(i3, i5);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        boolean z4 = false;
        boolean z5 = this.f2075f.getLayout().getLineCount() > 1;
        if (!z5 || this.f2077i <= 0 || this.g.getMeasuredWidth() <= this.f2077i) {
            if (!z5) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (a(0, dimensionPixelSize, dimensionPixelSize)) {
                z4 = true;
            }
        } else if (a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
        }
        if (z4) {
            super.onMeasure(i3, i5);
        }
    }

    public void setMaxInlineActionWidth(int i3) {
        this.f2077i = i3;
    }
}
