package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f528f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f532k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f533m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f534n;
    public int[] o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f537r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f538s;
    public int t;

    public static class a extends LinearLayout.LayoutParams {
        public a(int i3, int i5) {
            super(i3, i5);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public k0(Context context) {
        this(context, null);
    }

    public k0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public k0(Context context, AttributeSet attributeSet, int i3) {
        int resourceId;
        super(context, attributeSet, i3);
        this.f528f = true;
        this.g = -1;
        this.f529h = 0;
        this.f531j = 8388659;
        int[] iArr = v2.e.f4107r;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        g0.o.s(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
        int i5 = typedArrayObtainStyledAttributes.getInt(1, -1);
        if (i5 >= 0) {
            setOrientation(i5);
        }
        int i6 = typedArrayObtainStyledAttributes.getInt(0, -1);
        if (i6 >= 0) {
            setGravity(i6);
        }
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        if (!z4) {
            setBaselineAligned(z4);
        }
        this.l = typedArrayObtainStyledAttributes.getFloat(4, -1.0f);
        this.g = typedArrayObtainStyledAttributes.getInt(3, -1);
        this.f533m = typedArrayObtainStyledAttributes.getBoolean(7, false);
        setDividerDrawable((!typedArrayObtainStyledAttributes.hasValue(5) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(5) : e.a.b(context, resourceId));
        this.f538s = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public void f(Canvas canvas, int i3) {
        this.f535p.setBounds(getPaddingLeft() + this.t, i3, (getWidth() - getPaddingRight()) - this.t, this.f537r + i3);
        this.f535p.draw(canvas);
    }

    public void g(Canvas canvas, int i3) {
        this.f535p.setBounds(i3, getPaddingTop() + this.t, this.f536q + i3, (getHeight() - getPaddingBottom()) - this.t);
        this.f535p.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i3;
        if (this.g < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i5 = this.g;
        if (childCount <= i5) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i5);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.g == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f529h;
        if (this.f530i == 1 && (i3 = this.f531j & 112) != 48) {
            if (i3 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f532k) / 2;
            } else if (i3 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f532k;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.g;
    }

    public Drawable getDividerDrawable() {
        return this.f535p;
    }

    public int getDividerPadding() {
        return this.t;
    }

    public int getDividerWidth() {
        return this.f536q;
    }

    public int getGravity() {
        return this.f531j;
    }

    public int getOrientation() {
        return this.f530i;
    }

    public int getShowDividers() {
        return this.f538s;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.l;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i3 = this.f530i;
        if (i3 == 0) {
            return new a(-2, -2);
        }
        if (i3 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public boolean k(int i3) {
        if (i3 == 0) {
            return (this.f538s & 1) != 0;
        }
        if (i3 == getChildCount()) {
            return (this.f538s & 4) != 0;
        }
        if ((this.f538s & 2) == 0) {
            return false;
        }
        for (int i5 = i3 - 1; i5 >= 0; i5--) {
            if (getChildAt(i5).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        if (this.f535p == null) {
            return;
        }
        int i3 = 0;
        if (this.f530i == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i3 < virtualChildCount) {
                View childAt = getChildAt(i3);
                if (childAt != null && childAt.getVisibility() != 8 && k(i3)) {
                    f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin) - this.f537r);
                }
                i3++;
            }
            if (k(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                f(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f537r : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((a) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zB = g1.b(this);
        while (i3 < virtualChildCount2) {
            View childAt3 = getChildAt(i3);
            if (childAt3 != null && childAt3.getVisibility() != 8 && k(i3)) {
                a aVar = (a) childAt3.getLayoutParams();
                g(canvas, zB ? childAt3.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f536q);
            }
            i3++;
        }
        if (k(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                a aVar2 = (a) childAt4.getLayoutParams();
                if (zB) {
                    left = childAt4.getLeft();
                    paddingRight = ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    right = (left - paddingRight) - this.f536q;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.f536q;
            }
            g(canvas, right);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int measuredHeight;
        int i15;
        int i16;
        int i17 = 8;
        int i18 = 5;
        if (this.f530i == 1) {
            int paddingLeft = getPaddingLeft();
            int i19 = i6 - i3;
            int paddingRight = i19 - getPaddingRight();
            int paddingRight2 = (i19 - paddingLeft) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i20 = this.f531j;
            int i21 = i20 & 112;
            int i22 = 8388615 & i20;
            int paddingTop = i21 != 16 ? i21 != 80 ? getPaddingTop() : ((getPaddingTop() + i7) - i5) - this.f532k : getPaddingTop() + (((i7 - i5) - this.f532k) / 2);
            int i23 = 0;
            while (i23 < virtualChildCount) {
                View childAt = getChildAt(i23);
                if (childAt == null) {
                    paddingTop += 0;
                } else if (childAt.getVisibility() != i17) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    a aVar = (a) childAt.getLayoutParams();
                    int i24 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i24 < 0) {
                        i24 = i22;
                    }
                    WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i24, getLayoutDirection()) & 7;
                    if (absoluteGravity == 1) {
                        i15 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                    } else if (absoluteGravity != i18) {
                        i16 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        if (k(i23)) {
                            paddingTop += this.f537r;
                        }
                        int i25 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        int i26 = i25 + 0;
                        childAt.layout(i16, i26, measuredWidth + i16, measuredHeight2 + i26);
                        i23 += 0;
                        paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0 + i25;
                    } else {
                        i15 = paddingRight - measuredWidth;
                    }
                    i16 = i15 - ((LinearLayout.LayoutParams) aVar).rightMargin;
                    if (k(i23)) {
                    }
                    int i252 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    int i262 = i252 + 0;
                    childAt.layout(i16, i262, measuredWidth + i16, measuredHeight2 + i262);
                    i23 += 0;
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0 + i252;
                }
                i23++;
                i17 = 8;
                i18 = 5;
            }
            return;
        }
        boolean zB = g1.b(this);
        int paddingTop2 = getPaddingTop();
        int i27 = i7 - i5;
        int paddingBottom = i27 - getPaddingBottom();
        int paddingBottom2 = (i27 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i28 = this.f531j;
        int i29 = 8388615 & i28;
        int i30 = i28 & 112;
        boolean z5 = this.f528f;
        int[] iArr = this.f534n;
        int[] iArr2 = this.o;
        WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2945a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i29, getLayoutDirection());
        int paddingLeft2 = absoluteGravity2 != 1 ? absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i6) - i3) - this.f532k : getPaddingLeft() + (((i6 - i3) - this.f532k) / 2);
        if (zB) {
            i8 = virtualChildCount2 - 1;
            i9 = -1;
        } else {
            i8 = 0;
            i9 = 1;
        }
        int i31 = paddingLeft2;
        int i32 = 0;
        while (i32 < virtualChildCount2) {
            int i33 = (i9 * i32) + i8;
            View childAt2 = getChildAt(i33);
            if (childAt2 == null) {
                i31 += 0;
            } else {
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    a aVar2 = (a) childAt2.getLayoutParams();
                    i10 = i8;
                    if (z5) {
                        i11 = virtualChildCount2;
                        int baseline = ((LinearLayout.LayoutParams) aVar2).height != -1 ? childAt2.getBaseline() : -1;
                        i12 = ((LinearLayout.LayoutParams) aVar2).gravity;
                        if (i12 < 0) {
                            i12 = i30;
                        }
                        i13 = i12 & 112;
                        i14 = i30;
                        if (i13 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) aVar2).topMargin) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                        } else if (i13 == 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) aVar2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i13 != 80) {
                            measuredHeight = paddingTop2;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (k(i33)) {
                            i31 += this.f536q;
                        }
                        int i34 = i31 + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                        int i35 = i34 + 0;
                        childAt2.layout(i35, measuredHeight, measuredWidth2 + i35, measuredHeight3 + measuredHeight);
                        i31 = measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + i34;
                        i32 += 0;
                    } else {
                        i11 = virtualChildCount2;
                    }
                    i12 = ((LinearLayout.LayoutParams) aVar2).gravity;
                    if (i12 < 0) {
                    }
                    i13 = i12 & 112;
                    i14 = i30;
                    if (i13 != 16) {
                    }
                    if (k(i33)) {
                    }
                    int i342 = i31 + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    int i352 = i342 + 0;
                    childAt2.layout(i352, measuredHeight, measuredWidth2 + i352, measuredHeight3 + measuredHeight);
                    i31 = measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + i342;
                    i32 += 0;
                }
                i32++;
                i8 = i10;
                virtualChildCount2 = i11;
                i30 = i14;
            }
            i10 = i8;
            i11 = virtualChildCount2;
            i14 = i30;
            i32++;
            i8 = i10;
            virtualChildCount2 = i11;
            i30 = i14;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:439:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i3, int i5) {
        char c;
        int i6;
        int i7;
        float f5;
        int iCombineMeasuredStates;
        int i8;
        int i9;
        int i10;
        char c5;
        int i11;
        int i12;
        int i13;
        float f6;
        int i14;
        int baseline;
        int measuredWidth;
        int i15;
        int i16;
        int i17;
        float f7;
        int i18;
        int i19;
        int iMax;
        int i20;
        int i21;
        boolean z4;
        boolean z5;
        a aVar;
        boolean z6;
        int i22;
        boolean z7;
        int i23;
        int i24;
        int baseline2;
        int i25;
        int i26;
        int i27;
        int i28;
        boolean z8;
        int measuredHeight;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        a aVar2;
        boolean z9;
        int i35;
        boolean z10;
        int iMax2;
        int i36 = -2;
        int i37 = Integer.MIN_VALUE;
        int i38 = 8;
        float f8 = 0.0f;
        int i39 = 1073741824;
        int i40 = 0;
        if (this.f530i == 1) {
            this.f532k = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i5);
            int i41 = this.g;
            boolean z11 = this.f533m;
            int i42 = 0;
            int i43 = 0;
            int iMax3 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            float f9 = 0.0f;
            boolean z12 = false;
            boolean z13 = true;
            boolean z14 = false;
            int i44 = 0;
            while (i42 < virtualChildCount) {
                View childAt = getChildAt(i42);
                if (childAt == null) {
                    this.f532k += i40;
                } else if (childAt.getVisibility() == i38) {
                    i42 += 0;
                } else {
                    if (k(i42)) {
                        this.f532k += this.f537r;
                    }
                    a aVar3 = (a) childAt.getLayoutParams();
                    float f10 = ((LinearLayout.LayoutParams) aVar3).weight;
                    f9 += f10;
                    if (mode2 == i39 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f10 > f8) {
                        int i45 = this.f532k;
                        this.f532k = Math.max(i45, ((LinearLayout.LayoutParams) aVar3).topMargin + i45 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        i30 = i41;
                        i32 = mode2;
                        i33 = mode;
                        i34 = virtualChildCount;
                        aVar2 = aVar3;
                        z9 = true;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f10 <= f8) {
                            i29 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = i36;
                            i29 = 0;
                        }
                        if (f9 == f8) {
                            i31 = this.f532k;
                            i30 = i41;
                        } else {
                            i30 = i41;
                            i31 = 0;
                        }
                        i32 = mode2;
                        i33 = mode;
                        i34 = virtualChildCount;
                        aVar2 = aVar3;
                        measureChildWithMargins(childAt, i3, 0, i5, i31);
                        if (i29 != i37) {
                            ((LinearLayout.LayoutParams) aVar2).height = i29;
                        }
                        int measuredHeight2 = childAt.getMeasuredHeight();
                        int i46 = this.f532k;
                        this.f532k = Math.max(i46, i46 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + 0);
                        int i47 = iMax3;
                        if (z11) {
                            iMax3 = Math.max(measuredHeight2, i47);
                        }
                        z9 = z12;
                    }
                    if (i30 >= 0 && i30 == i42 + 1) {
                        this.f529h = this.f532k;
                    }
                    if (i42 < i30 && ((LinearLayout.LayoutParams) aVar2).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    i35 = i33;
                    if (i35 == 1073741824 || ((LinearLayout.LayoutParams) aVar2).width != -1) {
                        z10 = false;
                    } else {
                        z10 = true;
                        z14 = true;
                    }
                    int i48 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                    int measuredWidth2 = childAt.getMeasuredWidth() + i48;
                    iMax2 = Math.max(i43, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i44, childAt.getMeasuredState());
                    boolean z15 = z13 && ((LinearLayout.LayoutParams) aVar2).width == -1;
                    if (((LinearLayout.LayoutParams) aVar2).weight > 0.0f) {
                        if (!z10) {
                            i48 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i48);
                    } else {
                        int i49 = iMax5;
                        if (!z10) {
                            i48 = measuredWidth2;
                        }
                        iMax4 = Math.max(iMax4, i48);
                        iMax5 = i49;
                    }
                    i42 += 0;
                    z12 = z9;
                    z13 = z15;
                    i44 = iCombineMeasuredStates2;
                    i42++;
                    mode = i35;
                    i43 = iMax2;
                    i41 = i30;
                    mode2 = i32;
                    virtualChildCount = i34;
                    i40 = 0;
                    i36 = -2;
                    i37 = Integer.MIN_VALUE;
                    i38 = 8;
                    f8 = 0.0f;
                    i39 = 1073741824;
                }
                i30 = i41;
                i32 = mode2;
                i35 = mode;
                i34 = virtualChildCount;
                iMax2 = i43;
                i42++;
                mode = i35;
                i43 = iMax2;
                i41 = i30;
                mode2 = i32;
                virtualChildCount = i34;
                i40 = 0;
                i36 = -2;
                i37 = Integer.MIN_VALUE;
                i38 = 8;
                f8 = 0.0f;
                i39 = 1073741824;
            }
            int i50 = mode2;
            int i51 = mode;
            int i52 = virtualChildCount;
            int iMax6 = i43;
            int i53 = iMax3;
            int iMax7 = iMax4;
            int i54 = iMax5;
            int iCombineMeasuredStates3 = i44;
            if (this.f532k > 0 && k(i52)) {
                this.f532k += this.f537r;
            }
            int i55 = i50;
            if (z11 && (i55 == Integer.MIN_VALUE || i55 == 0)) {
                int i56 = 0;
                this.f532k = 0;
                int i57 = 0;
                while (i57 < i52) {
                    View childAt2 = getChildAt(i57);
                    if (childAt2 == null) {
                        this.f532k += i56;
                    } else if (childAt2.getVisibility() == 8) {
                        i57 += 0;
                    } else {
                        a aVar4 = (a) childAt2.getLayoutParams();
                        int i58 = this.f532k;
                        this.f532k = Math.max(i58, i58 + i53 + ((LinearLayout.LayoutParams) aVar4).topMargin + ((LinearLayout.LayoutParams) aVar4).bottomMargin + 0);
                    }
                    i57++;
                    i56 = 0;
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f532k;
            this.f532k = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i5, 0);
            int i59 = (16777215 & iResolveSizeAndState) - this.f532k;
            if (z12 || (i59 != 0 && f9 > 0.0f)) {
                float f11 = this.l;
                if (f11 > 0.0f) {
                    f9 = f11;
                }
                this.f532k = 0;
                int i60 = 0;
                while (i60 < i52) {
                    View childAt3 = getChildAt(i60);
                    if (childAt3.getVisibility() == 8) {
                        i26 = i55;
                    } else {
                        a aVar5 = (a) childAt3.getLayoutParams();
                        float f12 = ((LinearLayout.LayoutParams) aVar5).weight;
                        if (f12 > 0.0f) {
                            int i61 = (int) ((i59 * f12) / f9);
                            f9 -= f12;
                            int i62 = i59 - i61;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) aVar5).leftMargin + ((LinearLayout.LayoutParams) aVar5).rightMargin, ((LinearLayout.LayoutParams) aVar5).width);
                            if (((LinearLayout.LayoutParams) aVar5).height == 0 && i55 == 1073741824) {
                                if (i61 > 0) {
                                    measuredHeight = i61;
                                }
                                childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
                                iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt3.getMeasuredState() & (-256));
                                i59 = i62;
                            } else {
                                measuredHeight = childAt3.getMeasuredHeight() + i61;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
                                iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt3.getMeasuredState() & (-256));
                                i59 = i62;
                            }
                        }
                        int i63 = ((LinearLayout.LayoutParams) aVar5).leftMargin + ((LinearLayout.LayoutParams) aVar5).rightMargin;
                        int measuredWidth3 = childAt3.getMeasuredWidth() + i63;
                        iMax6 = Math.max(iMax6, measuredWidth3);
                        i26 = i55;
                        if (i51 != 1073741824) {
                            i27 = i59;
                            i28 = -1;
                            z8 = ((LinearLayout.LayoutParams) aVar5).width == -1;
                            if (!z8) {
                                i63 = measuredWidth3;
                            }
                            iMax7 = Math.max(iMax7, i63);
                            boolean z16 = !z13 && ((LinearLayout.LayoutParams) aVar5).width == i28;
                            int i64 = this.f532k;
                            this.f532k = Math.max(i64, childAt3.getMeasuredHeight() + i64 + ((LinearLayout.LayoutParams) aVar5).topMargin + ((LinearLayout.LayoutParams) aVar5).bottomMargin + 0);
                            z13 = z16;
                            i59 = i27;
                        } else {
                            i27 = i59;
                            i28 = -1;
                        }
                        if (!z8) {
                        }
                        iMax7 = Math.max(iMax7, i63);
                        if (z13) {
                            int i642 = this.f532k;
                            this.f532k = Math.max(i642, childAt3.getMeasuredHeight() + i642 + ((LinearLayout.LayoutParams) aVar5).topMargin + ((LinearLayout.LayoutParams) aVar5).bottomMargin + 0);
                            z13 = z16;
                            i59 = i27;
                        }
                    }
                    i60++;
                    i55 = i26;
                }
                this.f532k = getPaddingBottom() + getPaddingTop() + this.f532k;
            } else {
                iMax7 = Math.max(iMax7, i54);
                if (z11 && i55 != 1073741824) {
                    for (int i65 = 0; i65 < i52; i65++) {
                        View childAt4 = getChildAt(i65);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i53, 1073741824));
                        }
                    }
                }
            }
            int i66 = iMax6;
            if (z13 || i51 == 1073741824) {
                iMax7 = i66;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax7, getSuggestedMinimumWidth()), i3, iCombineMeasuredStates3), iResolveSizeAndState);
            if (z14) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i67 = 0; i67 < i52; i67++) {
                    View childAt5 = getChildAt(i67);
                    if (childAt5.getVisibility() != 8) {
                        a aVar6 = (a) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) aVar6).width == -1) {
                            int i68 = ((LinearLayout.LayoutParams) aVar6).height;
                            ((LinearLayout.LayoutParams) aVar6).height = childAt5.getMeasuredHeight();
                            measureChildWithMargins(childAt5, iMakeMeasureSpec, 0, i5, 0);
                            ((LinearLayout.LayoutParams) aVar6).height = i68;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.f532k = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i3);
        int mode4 = View.MeasureSpec.getMode(i5);
        if (this.f534n == null || this.o == null) {
            this.f534n = new int[4];
            this.o = new int[4];
        }
        int[] iArr = this.f534n;
        int[] iArr2 = this.o;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z17 = this.f528f;
        boolean z18 = this.f533m;
        boolean z19 = mode3 == 1073741824;
        int iMax8 = 0;
        float f13 = 0.0f;
        int i69 = 0;
        int i70 = 0;
        int iMax9 = 0;
        int i71 = 0;
        int iMax10 = 0;
        boolean z20 = false;
        boolean z21 = true;
        boolean z22 = false;
        while (i70 < virtualChildCount2) {
            View childAt6 = getChildAt(i70);
            if (childAt6 == null) {
                this.f532k += 0;
                i16 = iMax8;
                i17 = i69;
            } else {
                i16 = iMax8;
                i17 = i69;
                if (childAt6.getVisibility() == 8) {
                    i70 += 0;
                } else {
                    if (k(i70)) {
                        this.f532k += this.f536q;
                    }
                    a aVar7 = (a) childAt6.getLayoutParams();
                    float f14 = ((LinearLayout.LayoutParams) aVar7).weight;
                    float f15 = f13 + f14;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) aVar7).width == 0 && f14 > 0.0f) {
                        if (z19) {
                            i25 = i70;
                            this.f532k = ((LinearLayout.LayoutParams) aVar7).leftMargin + ((LinearLayout.LayoutParams) aVar7).rightMargin + this.f532k;
                        } else {
                            i25 = i70;
                            int i72 = this.f532k;
                            this.f532k = Math.max(i72, ((LinearLayout.LayoutParams) aVar7).leftMargin + i72 + ((LinearLayout.LayoutParams) aVar7).rightMargin);
                        }
                        if (z17) {
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                            aVar = aVar7;
                            i19 = i16;
                            iMax = i17;
                            i21 = i25;
                            z4 = z18;
                            z5 = z17;
                        } else {
                            aVar = aVar7;
                            i19 = i16;
                            iMax = i17;
                            i21 = i25;
                            i22 = 1073741824;
                            z4 = z18;
                            z5 = z17;
                            z6 = true;
                            if (mode4 == i22 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                                z7 = true;
                                z22 = true;
                            } else {
                                z7 = false;
                            }
                            i23 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            int measuredHeight3 = childAt6.getMeasuredHeight() + i23;
                            int iCombineMeasuredStates4 = View.combineMeasuredStates(i71, childAt6.getMeasuredState());
                            if (z5 || (baseline2 = childAt6.getBaseline()) == -1) {
                                i24 = i23;
                            } else {
                                int i73 = ((LinearLayout.LayoutParams) aVar).gravity;
                                if (i73 < 0) {
                                    i73 = this.f531j;
                                }
                                int i74 = (((i73 & 112) >> 4) & (-2)) >> 1;
                                i24 = i23;
                                iArr[i74] = Math.max(iArr[i74], baseline2);
                                iArr2[i74] = Math.max(iArr2[i74], measuredHeight3 - baseline2);
                            }
                            int iMax11 = Math.max(iMax10, measuredHeight3);
                            boolean z23 = !z21 && ((LinearLayout.LayoutParams) aVar).height == -1;
                            if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                                if (z7) {
                                    measuredHeight3 = i24;
                                }
                                iMax8 = Math.max(i19, measuredHeight3);
                            } else {
                                int i75 = i19;
                                if (z7) {
                                    measuredHeight3 = i24;
                                }
                                iMax = Math.max(iMax, measuredHeight3);
                                iMax8 = i75;
                            }
                            i70 = i21 + 0;
                            iMax10 = iMax11;
                            i71 = iCombineMeasuredStates4;
                            z20 = z6;
                            z21 = z23;
                            f13 = f15;
                            i69 = iMax;
                            i70++;
                            z18 = z4;
                            z17 = z5;
                        }
                    } else {
                        int i76 = i70;
                        if (((LinearLayout.LayoutParams) aVar7).width == 0) {
                            f7 = 0.0f;
                            if (f14 > 0.0f) {
                                ((LinearLayout.LayoutParams) aVar7).width = -2;
                                i18 = 0;
                            }
                            i19 = i16;
                            iMax = i17;
                            i20 = i18;
                            i21 = i76;
                            z4 = z18;
                            z5 = z17;
                            measureChildWithMargins(childAt6, i3, f15 != f7 ? this.f532k : 0, i5, 0);
                            if (i20 == Integer.MIN_VALUE) {
                                aVar = aVar7;
                                ((LinearLayout.LayoutParams) aVar).width = i20;
                            } else {
                                aVar = aVar7;
                            }
                            int measuredWidth4 = childAt6.getMeasuredWidth();
                            if (z19) {
                                int i77 = this.f532k;
                                this.f532k = Math.max(i77, i77 + measuredWidth4 + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + 0);
                            } else {
                                this.f532k = ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth4 + ((LinearLayout.LayoutParams) aVar).rightMargin + 0 + this.f532k;
                            }
                            if (z4) {
                                iMax9 = Math.max(measuredWidth4, iMax9);
                            }
                        } else {
                            f7 = 0.0f;
                        }
                        i18 = Integer.MIN_VALUE;
                        i19 = i16;
                        iMax = i17;
                        i20 = i18;
                        i21 = i76;
                        z4 = z18;
                        z5 = z17;
                        measureChildWithMargins(childAt6, i3, f15 != f7 ? this.f532k : 0, i5, 0);
                        if (i20 == Integer.MIN_VALUE) {
                        }
                        int measuredWidth42 = childAt6.getMeasuredWidth();
                        if (z19) {
                        }
                        if (z4) {
                        }
                    }
                    z6 = z20;
                    i22 = 1073741824;
                    if (mode4 == i22) {
                        z7 = false;
                        i23 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        int measuredHeight32 = childAt6.getMeasuredHeight() + i23;
                        int iCombineMeasuredStates42 = View.combineMeasuredStates(i71, childAt6.getMeasuredState());
                        if (z5) {
                            i24 = i23;
                            int iMax112 = Math.max(iMax10, measuredHeight32);
                            if (z21) {
                                if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                                }
                                i70 = i21 + 0;
                                iMax10 = iMax112;
                                i71 = iCombineMeasuredStates42;
                                z20 = z6;
                                z21 = z23;
                                f13 = f15;
                                i69 = iMax;
                            }
                        }
                    }
                    i70++;
                    z18 = z4;
                    z17 = z5;
                }
            }
            z5 = z17;
            iMax8 = i16;
            i69 = i17;
            z4 = z18;
            i70++;
            z18 = z4;
            z17 = z5;
        }
        boolean z24 = z18;
        boolean z25 = z17;
        int i78 = i69;
        int i79 = iMax8;
        int iMax12 = i78;
        if (this.f532k > 0 && k(virtualChildCount2)) {
            this.f532k += this.f536q;
        }
        if (iArr[1] == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c = 3;
            if (iArr[3] == -1) {
                i6 = i71;
            }
            if (z24 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                int i80 = 0;
                this.f532k = 0;
                i15 = 0;
                while (i15 < virtualChildCount2) {
                    View childAt7 = getChildAt(i15);
                    if (childAt7 == null) {
                        this.f532k += i80;
                    } else if (childAt7.getVisibility() == 8) {
                        i15 += 0;
                    } else {
                        a aVar8 = (a) childAt7.getLayoutParams();
                        if (z19) {
                            this.f532k = ((LinearLayout.LayoutParams) aVar8).leftMargin + iMax9 + ((LinearLayout.LayoutParams) aVar8).rightMargin + 0 + this.f532k;
                        } else {
                            int i81 = this.f532k;
                            this.f532k = Math.max(i81, i81 + iMax9 + ((LinearLayout.LayoutParams) aVar8).leftMargin + ((LinearLayout.LayoutParams) aVar8).rightMargin + 0);
                        }
                    }
                    i15++;
                    i80 = 0;
                }
            }
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.f532k;
            this.f532k = paddingRight;
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i3, 0);
            i7 = (16777215 & iResolveSizeAndState2) - this.f532k;
            if (!z20 || (i7 != 0 && f13 > 0.0f)) {
                f5 = this.l;
                if (f5 > 0.0f) {
                    f13 = f5;
                }
                iArr[3] = -1;
                iArr[2] = -1;
                iArr[1] = -1;
                iArr[0] = -1;
                iArr2[3] = -1;
                iArr2[2] = -1;
                iArr2[1] = -1;
                iArr2[0] = -1;
                this.f532k = 0;
                int i82 = i7;
                iCombineMeasuredStates = i6;
                int iMax13 = -1;
                i8 = 0;
                while (i8 < virtualChildCount2) {
                    View childAt8 = getChildAt(i8);
                    if (childAt8 == null || childAt8.getVisibility() == 8) {
                        i11 = virtualChildCount2;
                        i12 = i82;
                    } else {
                        a aVar9 = (a) childAt8.getLayoutParams();
                        float f16 = ((LinearLayout.LayoutParams) aVar9).weight;
                        if (f16 > 0.0f) {
                            i11 = virtualChildCount2;
                            int i83 = (int) ((i82 * f16) / f13);
                            float f17 = f13 - f16;
                            int i84 = i82 - i83;
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i5, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) aVar9).topMargin + ((LinearLayout.LayoutParams) aVar9).bottomMargin, ((LinearLayout.LayoutParams) aVar9).height);
                            if (((LinearLayout.LayoutParams) aVar9).width == 0 && mode3 == 1073741824) {
                                if (i83 > 0) {
                                    measuredWidth = i83;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec2);
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt8.getMeasuredState() & (-16777216));
                                f13 = f17;
                                i13 = i84;
                            } else {
                                measuredWidth = childAt8.getMeasuredWidth() + i83;
                                if (measuredWidth < 0) {
                                    measuredWidth = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec2);
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt8.getMeasuredState() & (-16777216));
                                f13 = f17;
                                i13 = i84;
                            }
                        } else {
                            i13 = i82;
                            i11 = virtualChildCount2;
                        }
                        if (z19) {
                            f6 = f13;
                            this.f532k = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar9).leftMargin + ((LinearLayout.LayoutParams) aVar9).rightMargin + 0 + this.f532k;
                            i12 = i13;
                        } else {
                            f6 = f13;
                            int i85 = this.f532k;
                            i12 = i13;
                            this.f532k = Math.max(i85, childAt8.getMeasuredWidth() + i85 + ((LinearLayout.LayoutParams) aVar9).leftMargin + ((LinearLayout.LayoutParams) aVar9).rightMargin + 0);
                        }
                        boolean z26 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) aVar9).height == -1;
                        int i86 = ((LinearLayout.LayoutParams) aVar9).topMargin + ((LinearLayout.LayoutParams) aVar9).bottomMargin;
                        int measuredHeight4 = childAt8.getMeasuredHeight() + i86;
                        iMax13 = Math.max(iMax13, measuredHeight4);
                        if (!z26) {
                            i86 = measuredHeight4;
                        }
                        iMax12 = Math.max(iMax12, i86);
                        if (z21) {
                            i14 = -1;
                            boolean z27 = ((LinearLayout.LayoutParams) aVar9).height == -1;
                            if (!z25 && (baseline = childAt8.getBaseline()) != i14) {
                                int i87 = ((LinearLayout.LayoutParams) aVar9).gravity;
                                if (i87 < 0) {
                                    i87 = this.f531j;
                                }
                                int i88 = (((i87 & 112) >> 4) & (-2)) >> 1;
                                iArr[i88] = Math.max(iArr[i88], baseline);
                                iArr2[i88] = Math.max(iArr2[i88], measuredHeight4 - baseline);
                            }
                            z21 = z27;
                            f13 = f6;
                        } else {
                            i14 = -1;
                        }
                        if (!z25) {
                            z21 = z27;
                            f13 = f6;
                        }
                    }
                    i8++;
                    virtualChildCount2 = i11;
                    i82 = i12;
                }
                i9 = i5;
                i10 = virtualChildCount2;
                this.f532k = getPaddingRight() + getPaddingLeft() + this.f532k;
                if (iArr[1] != -1 && iArr[0] == -1 && iArr[2] == -1) {
                    c5 = 3;
                    if (iArr[3] == -1) {
                        iMax10 = iMax13;
                    }
                } else {
                    c5 = 3;
                }
                iMax10 = Math.max(iMax13, Math.max(iArr2[c5], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c5], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
                if (z21 || mode4 == 1073741824) {
                    iMax12 = iMax10;
                }
                setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax12, getSuggestedMinimumHeight()), i9, iCombineMeasuredStates << 16));
                if (z22) {
                    int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                    int i89 = i10;
                    for (int i90 = 0; i90 < i89; i90++) {
                        View childAt9 = getChildAt(i90);
                        if (childAt9.getVisibility() != 8) {
                            a aVar10 = (a) childAt9.getLayoutParams();
                            if (((LinearLayout.LayoutParams) aVar10).height == -1) {
                                int i91 = ((LinearLayout.LayoutParams) aVar10).width;
                                ((LinearLayout.LayoutParams) aVar10).width = childAt9.getMeasuredWidth();
                                measureChildWithMargins(childAt9, i3, 0, iMakeMeasureSpec3, 0);
                                ((LinearLayout.LayoutParams) aVar10).width = i91;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            iMax12 = Math.max(iMax12, i79);
            if (z24 && mode3 != 1073741824) {
                for (int i92 = 0; i92 < virtualChildCount2; i92++) {
                    View childAt10 = getChildAt(i92);
                    if (childAt10 != null && childAt10.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt10.getLayoutParams())).weight > 0.0f) {
                        childAt10.measure(View.MeasureSpec.makeMeasureSpec(iMax9, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt10.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i9 = i5;
            i10 = virtualChildCount2;
            iCombineMeasuredStates = i6;
            if (z21) {
                iMax12 = iMax10;
            }
            setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax12, getSuggestedMinimumHeight()), i9, iCombineMeasuredStates << 16));
            if (z22) {
            }
        } else {
            c = 3;
        }
        i6 = i71;
        iMax10 = Math.max(iMax10, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z24) {
            int i802 = 0;
            this.f532k = 0;
            i15 = 0;
            while (i15 < virtualChildCount2) {
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.f532k;
        this.f532k = paddingRight2;
        int iResolveSizeAndState22 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i3, 0);
        i7 = (16777215 & iResolveSizeAndState22) - this.f532k;
        if (z20) {
            f5 = this.l;
            if (f5 > 0.0f) {
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.f532k = 0;
            int i822 = i7;
            iCombineMeasuredStates = i6;
            int iMax132 = -1;
            i8 = 0;
            while (i8 < virtualChildCount2) {
            }
            i9 = i5;
            i10 = virtualChildCount2;
            this.f532k = getPaddingRight() + getPaddingLeft() + this.f532k;
            if (iArr[1] != -1) {
                c5 = 3;
                iMax10 = Math.max(iMax132, Math.max(iArr2[c5], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c5], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            }
        }
        if (z21) {
        }
        setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState22, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax12, getSuggestedMinimumHeight()), i9, iCombineMeasuredStates << 16));
        if (z22) {
        }
    }

    public void setBaselineAligned(boolean z4) {
        this.f528f = z4;
    }

    public void setBaselineAlignedChildIndex(int i3) {
        if (i3 >= 0 && i3 < getChildCount()) {
            this.g = i3;
            return;
        }
        StringBuilder sbL = androidx.activity.result.a.l("base aligned child index out of range (0, ");
        sbL.append(getChildCount());
        sbL.append(")");
        throw new IllegalArgumentException(sbL.toString());
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f535p) {
            return;
        }
        this.f535p = drawable;
        if (drawable != null) {
            this.f536q = drawable.getIntrinsicWidth();
            this.f537r = drawable.getIntrinsicHeight();
        } else {
            this.f536q = 0;
            this.f537r = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i3) {
        this.t = i3;
    }

    public void setGravity(int i3) {
        if (this.f531j != i3) {
            if ((8388615 & i3) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & 112) == 0) {
                i3 |= 48;
            }
            this.f531j = i3;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i3) {
        int i5 = i3 & 8388615;
        int i6 = this.f531j;
        if ((8388615 & i6) != i5) {
            this.f531j = i5 | ((-8388616) & i6);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z4) {
        this.f533m = z4;
    }

    public void setOrientation(int i3) {
        if (this.f530i != i3) {
            this.f530i = i3;
            requestLayout();
        }
    }

    public void setShowDividers(int i3) {
        if (i3 != this.f538s) {
            requestLayout();
        }
        this.f538s = i3;
    }

    public void setVerticalGravity(int i3) {
        int i5 = i3 & 112;
        int i6 = this.f531j;
        if ((i6 & 112) != i5) {
            this.f531j = i5 | (i6 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f5) {
        this.l = Math.max(0.0f, f5);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
