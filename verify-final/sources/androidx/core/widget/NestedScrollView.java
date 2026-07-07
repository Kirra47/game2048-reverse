package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.appcompat.app.AlertController;
import g0.f;
import g0.g;
import g0.i;
import g0.j;
import g0.o;
import g0.q;
import h0.b;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements i, f {
    public static final a F = new a();
    public static final int[] G = {R.attr.fillViewport};
    public c A;
    public final j B;
    public final g C;
    public float D;
    public b E;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f840f;
    public final Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public OverScroller f841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EdgeEffect f842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public EdgeEffect f843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f844k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f846n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public VelocityTracker f847p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f848q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f849r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f850s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f851u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int[] f852w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f853x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f854y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f855z;

    public static class a extends g0.a {
        @Override // g0.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            this.f2921a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
        }

        @Override // g0.a
        public void d(View view, h0.b bVar) {
            int scrollRange;
            this.f2921a.onInitializeAccessibilityNodeInfo(view, bVar.f3068a);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            bVar.f3068a.setClassName(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            bVar.f3068a.setScrollable(true);
            if (nestedScrollView.getScrollY() > 0) {
                bVar.a(b.a.g);
                bVar.a(b.a.f3075k);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                bVar.a(b.a.f3071f);
                bVar.a(b.a.l);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[RETURN] */
        @Override // g0.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean g(View view, int i3, Bundle bundle) {
            int iMin;
            if (super.g(view, i3, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i3 == 4096) {
                iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                if (iMin == nestedScrollView.getScrollY()) {
                    return false;
                }
            } else if (i3 == 8192 || i3 == 16908344) {
                iMin = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                if (iMin == nestedScrollView.getScrollY()) {
                    return false;
                }
            } else {
                if (i3 != 16908346) {
                    return false;
                }
                iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                if (iMin == nestedScrollView.getScrollY()) {
                }
            }
            nestedScrollView.B(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), 250, true);
            return true;
        }
    }

    public interface b {
    }

    public static class c extends View.BaseSavedState {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f856f;

        public class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public c[] newArray(int i3) {
                return new c[i3];
            }
        }

        public c(Parcel parcel) {
            super(parcel);
            this.f856f = parcel.readInt();
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("HorizontalScrollView.SavedState{");
            sbL.append(Integer.toHexString(System.identityHashCode(this)));
            sbL.append(" scrollPosition=");
            sbL.append(this.f856f);
            sbL.append("}");
            return sbL.toString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f856f);
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = new Rect();
        this.l = true;
        this.f845m = false;
        this.f846n = null;
        this.o = false;
        this.f849r = true;
        this.v = -1;
        this.f852w = new int[2];
        this.f853x = new int[2];
        this.f841h = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f850s = viewConfiguration.getScaledTouchSlop();
        this.t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f851u = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, G, 0, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.B = new j();
        this.C = new g(this);
        setNestedScrollingEnabled(true);
        o.t(this, F);
    }

    public static int c(int i3, int i5, int i6) {
        if (i5 >= i6 || i3 < 0) {
            return 0;
        }
        return i5 + i3 > i6 ? i6 - i5 : i3;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.D == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.D = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.D;
    }

    public static boolean s(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && s((View) parent, view2);
    }

    public final void A(View view) {
        view.getDrawingRect(this.g);
        offsetDescendantRectToMyCoords(view, this.g);
        int iD = d(this.g);
        if (iD != 0) {
            scrollBy(0, iD);
        }
    }

    public final void B(int i3, int i5, int i6, boolean z4) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f840f > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f841h.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i5 + scrollY, Math.max(0, height - height2))) - scrollY, i6);
            y(z4);
        } else {
            if (!this.f841h.isFinished()) {
                a();
            }
            scrollBy(i3, i5);
        }
        this.f840f = AnimationUtils.currentAnimationTimeMillis();
    }

    public boolean C(int i3, int i5) {
        return this.C.i(i3, i5);
    }

    public final void a() {
        this.f841h.abortAnimation();
        this.C.j(1);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i3);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i3, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }

    public boolean b(int i3) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !t(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i3 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i3 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i3 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            f(maxScrollAmount);
        } else {
            viewFindNextFocus.getDrawingRect(this.g);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.g);
            f(d(this.g));
            viewFindNextFocus.requestFocus(i3);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!t(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        EdgeEffect edgeEffect;
        if (this.f841h.isFinished()) {
            return;
        }
        this.f841h.computeScrollOffset();
        int currY = this.f841h.getCurrY();
        int i3 = currY - this.f855z;
        this.f855z = currY;
        int[] iArr = this.f853x;
        boolean z4 = false;
        iArr[1] = 0;
        e(0, i3, iArr, null, 1);
        int i5 = i3 - this.f853x[1];
        int scrollRange = getScrollRange();
        if (i5 != 0) {
            int scrollY = getScrollY();
            w(0, i5, getScrollX(), scrollY, 0, scrollRange, 0, 0);
            int scrollY2 = getScrollY() - scrollY;
            int i6 = i5 - scrollY2;
            int[] iArr2 = this.f853x;
            iArr2[1] = 0;
            this.C.f(0, scrollY2, 0, i6, this.f852w, 1, iArr2);
            i5 = i6 - this.f853x[1];
        }
        if (i5 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                z4 = true;
            }
            if (z4) {
                k();
                if (i5 < 0) {
                    if (this.f842i.isFinished()) {
                        edgeEffect = this.f842i;
                        edgeEffect.onAbsorb((int) this.f841h.getCurrVelocity());
                    }
                } else if (this.f843j.isFinished()) {
                    edgeEffect = this.f843j;
                    edgeEffect.onAbsorb((int) this.f841h.getCurrVelocity());
                }
            }
            a();
        }
        if (this.f841h.isFinished()) {
            this.C.j(1);
        } else {
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public int d(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i3 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i5 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i3 - verticalFadingEdgeLength : i3;
        int i6 = rect.bottom;
        if (i6 > i5 && rect.top > scrollY) {
            return Math.min((rect.height() > height ? rect.top - scrollY : rect.bottom - i5) + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        }
        if (rect.top >= scrollY || i6 >= i5) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i5 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || l(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f5, float f6, boolean z4) {
        return this.C.a(f5, f6, z4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f5, float f6) {
        return this.C.b(f5, f6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i3, int i5, int[] iArr, int[] iArr2) {
        return e(i3, i5, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i3, int i5, int i6, int i7, int[] iArr) {
        return this.C.e(i3, i5, i6, i7, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        if (this.f842i != null) {
            int scrollY = getScrollY();
            int paddingLeft2 = 0;
            if (!this.f842i.isFinished()) {
                int iSave = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int iMin = Math.min(0, scrollY);
                if (getClipToPadding()) {
                    width -= getPaddingRight() + getPaddingLeft();
                    paddingLeft = getPaddingLeft() + 0;
                } else {
                    paddingLeft = 0;
                }
                if (getClipToPadding()) {
                    height -= getPaddingBottom() + getPaddingTop();
                    iMin += getPaddingTop();
                }
                canvas.translate(paddingLeft, iMin);
                this.f842i.setSize(width, height);
                if (this.f842i.draw(canvas)) {
                    WeakHashMap<View, q> weakHashMap = o.f2945a;
                    postInvalidateOnAnimation();
                }
                canvas.restoreToCount(iSave);
            }
            if (this.f843j.isFinished()) {
                return;
            }
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int iMax = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                paddingLeft2 = 0 + getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                iMax -= getPaddingBottom();
            }
            canvas.translate(paddingLeft2 - width2, iMax);
            canvas.rotate(180.0f, width2, 0.0f);
            this.f843j.setSize(width2, height2);
            if (this.f843j.draw(canvas)) {
                WeakHashMap<View, q> weakHashMap2 = o.f2945a;
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave2);
        }
    }

    public boolean e(int i3, int i5, int[] iArr, int[] iArr2, int i6) {
        return this.C.c(i3, i5, iArr, iArr2, i6);
    }

    public final void f(int i3) {
        if (i3 != 0) {
            if (this.f849r) {
                B(0, i3, 250, false);
            } else {
                scrollBy(0, i3);
            }
        }
    }

    public final void g() {
        this.o = false;
        x();
        this.C.j(0);
        EdgeEffect edgeEffect = this.f842i;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            this.f843j.onRelease();
        }
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.B.a();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // g0.h
    public void h(View view, View view2, int i3, int i5) {
        j jVar = this.B;
        if (i5 == 1) {
            jVar.f2942b = i3;
        } else {
            jVar.f2941a = i3;
        }
        C(2, i5);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return r(0);
    }

    @Override // g0.h
    public void i(View view, int i3) {
        j jVar = this.B;
        if (i3 == 1) {
            jVar.f2942b = 0;
        } else {
            jVar.f2941a = 0;
        }
        this.C.j(i3);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.C.f2939d;
    }

    @Override // g0.h
    public void j(View view, int i3, int i5, int[] iArr, int i6) {
        e(i3, i5, iArr, null, i6);
    }

    public final void k() {
        if (getOverScrollMode() == 2) {
            this.f842i = null;
            this.f843j = null;
        } else if (this.f842i == null) {
            Context context = getContext();
            this.f842i = new EdgeEffect(context);
            this.f843j = new EdgeEffect(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean l(KeyEvent keyEvent) {
        boolean z4;
        Rect rect;
        int i3;
        this.g.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            z4 = (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
        }
        if (!z4) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return !keyEvent.isAltPressed() ? b(33) : q(33);
        }
        if (keyCode == 20) {
            return !keyEvent.isAltPressed() ? b(130) : q(130);
        }
        if (keyCode != 62) {
            return false;
        }
        int i5 = keyEvent.isShiftPressed() ? 33 : 130;
        boolean z5 = i5 == 130;
        int height = getHeight();
        if (z5) {
            this.g.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt2 = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt2.getBottom() + ((FrameLayout.LayoutParams) childAt2.getLayoutParams()).bottomMargin;
                rect = this.g;
                if (rect.top + height > paddingBottom) {
                    i3 = paddingBottom - height;
                    rect.top = i3;
                }
            }
        } else {
            this.g.top = getScrollY() - height;
            rect = this.g;
            if (rect.top < 0) {
                i3 = 0;
                rect.top = i3;
            }
        }
        Rect rect2 = this.g;
        int i6 = rect2.top;
        int i7 = height + i6;
        rect2.bottom = i7;
        z(i5, i6, i7);
        return false;
    }

    @Override // g0.i
    public void m(View view, int i3, int i5, int i6, int i7, int i8, int[] iArr) {
        u(i7, i8, iArr);
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i3, int i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i3, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // g0.h
    public void n(View view, int i3, int i5, int i6, int i7, int i8) {
        u(i7, i8, null);
    }

    @Override // g0.h
    public boolean o(View view, View view2, int i3, int i5) {
        return (i3 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f845m = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.o) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i3 = scrollY - verticalScrollFactorCompat;
                if (i3 < 0) {
                    scrollRange = 0;
                } else if (i3 <= scrollRange) {
                    scrollRange = i3;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.o) {
            return true;
        }
        int i3 = action & 255;
        if (i3 == 0) {
            int y4 = (int) motionEvent.getY();
            int x4 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                boolean z4 = y4 >= childAt.getTop() - scrollY && y4 < childAt.getBottom() - scrollY && x4 >= childAt.getLeft() && x4 < childAt.getRight();
                if (z4) {
                    this.f844k = y4;
                    this.v = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker = this.f847p;
                    if (velocityTracker == null) {
                        this.f847p = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    this.f847p.addMovement(motionEvent);
                    this.f841h.computeScrollOffset();
                    this.o = !this.f841h.isFinished();
                    C(2, 0);
                } else {
                    this.o = false;
                    x();
                }
            }
        } else if (i3 == 1) {
            this.o = false;
            this.v = -1;
            x();
            if (this.f841h.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                postInvalidateOnAnimation();
            }
            this.C.j(0);
        } else if (i3 == 2) {
            int i5 = this.v;
            if (i5 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i5);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i5 + " in onInterceptTouchEvent");
                } else {
                    int y5 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y5 - this.f844k) > this.f850s && (2 & getNestedScrollAxes()) == 0) {
                        this.o = true;
                        this.f844k = y5;
                        if (this.f847p == null) {
                            this.f847p = VelocityTracker.obtain();
                        }
                        this.f847p.addMovement(motionEvent);
                        this.f854y = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i3 != 3) {
            if (i3 == 6) {
                v(motionEvent);
            }
        }
        return this.o;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        super.onLayout(z4, i3, i5, i6, i7);
        int measuredHeight = 0;
        this.l = false;
        View view = this.f846n;
        if (view != null && s(view, this)) {
            A(this.f846n);
        }
        this.f846n = null;
        if (!this.f845m) {
            if (this.A != null) {
                scrollTo(getScrollX(), this.A.f856f);
                this.A = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i7 - i5) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iC = c(scrollY, paddingTop, measuredHeight);
            if (iC != scrollY) {
                scrollTo(getScrollX(), iC);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f845m = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i5) {
        super.onMeasure(i3, i5);
        if (this.f848q && View.MeasureSpec.getMode(i5) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(FrameLayout.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z4) {
        if (z4) {
            return false;
        }
        dispatchNestedFling(0.0f, f6, true);
        p((int) f6);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        return dispatchNestedPreFling(f5, f6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i5, int[] iArr) {
        e(i3, i5, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i5, int i6, int i7) {
        u(i7, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        this.B.f2941a = i3;
        C(2, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i3, int i5, boolean z4, boolean z5) {
        super.scrollTo(i3, i5);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (i3 == 2) {
            i3 = 130;
        } else if (i3 == 1) {
            i3 = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i3) : focusFinder.findNextFocusFromRect(this, rect, i3);
        if (viewFindNextFocus == null || (true ^ t(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i3, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        this.A = cVar;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f856f = getScrollY();
        return cVar;
    }

    @Override // android.view.View
    public void onScrollChanged(int i3, int i5, int i6, int i7) {
        super.onScrollChanged(i3, i5, i6, i7);
        b bVar = this.E;
        if (bVar != null) {
            d.b bVar2 = (d.b) bVar;
            AlertController.c(this, bVar2.f2293a, bVar2.f2294b);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i5, int i6, int i7) {
        super.onSizeChanged(i3, i5, i6, i7);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !t(viewFindFocus, 0, i7)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.g);
        offsetDescendantRectToMyCoords(viewFindFocus, this.g);
        f(d(this.g));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        return (i3 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.B.f2941a = 0;
        this.C.j(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x020b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        if (this.f847p == null) {
            this.f847p = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f854y = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f854y);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f847p;
                velocityTracker.computeCurrentVelocity(1000, this.f851u);
                int yVelocity = (int) velocityTracker.getYVelocity(this.v);
                if (Math.abs(yVelocity) >= this.t) {
                    int i3 = -yVelocity;
                    float f5 = i3;
                    if (!dispatchNestedPreFling(0.0f, f5)) {
                        dispatchNestedFling(0.0f, f5, true);
                        p(i3);
                    }
                } else if (this.f841h.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                }
                this.v = -1;
                g();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.v);
                if (iFindPointerIndex == -1) {
                    StringBuilder sbL = androidx.activity.result.a.l("Invalid pointerId=");
                    sbL.append(this.v);
                    sbL.append(" in onTouchEvent");
                    Log.e("NestedScrollView", sbL.toString());
                } else {
                    int y4 = (int) motionEvent.getY(iFindPointerIndex);
                    int i5 = this.f844k - y4;
                    if (!this.o && Math.abs(i5) > this.f850s) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.o = true;
                        int i6 = this.f850s;
                        i5 = i5 > 0 ? i5 - i6 : i5 + i6;
                    }
                    int i7 = i5;
                    if (this.o) {
                        if (e(0, i7, this.f853x, this.f852w, 0)) {
                            i7 -= this.f853x[1];
                            this.f854y += this.f852w[1];
                        }
                        int i8 = i7;
                        this.f844k = y4 - this.f852w[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z4 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (w(0, i8, 0, getScrollY(), 0, scrollRange, 0, 0) && !r(0)) {
                            this.f847p.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.f853x;
                        iArr[1] = 0;
                        this.C.f(0, scrollY2, 0, i8 - scrollY2, this.f852w, 0, iArr);
                        int i9 = this.f844k;
                        int[] iArr2 = this.f852w;
                        this.f844k = i9 - iArr2[1];
                        this.f854y += iArr2[1];
                        if (z4) {
                            int i10 = i8 - this.f853x[1];
                            k();
                            int i11 = scrollY + i10;
                            if (i11 < 0) {
                                this.f842i.onPull(i10 / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!this.f843j.isFinished()) {
                                    edgeEffect = this.f843j;
                                    edgeEffect.onRelease();
                                }
                                edgeEffect2 = this.f842i;
                                if (edgeEffect2 != null && (!edgeEffect2.isFinished() || !this.f843j.isFinished())) {
                                    WeakHashMap<View, q> weakHashMap = o.f2945a;
                                    postInvalidateOnAnimation();
                                }
                            } else {
                                if (i11 > scrollRange) {
                                    this.f843j.onPull(i10 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                    if (!this.f842i.isFinished()) {
                                        edgeEffect = this.f842i;
                                        edgeEffect.onRelease();
                                    }
                                }
                                edgeEffect2 = this.f842i;
                                if (edgeEffect2 != null) {
                                    WeakHashMap<View, q> weakHashMap2 = o.f2945a;
                                    postInvalidateOnAnimation();
                                }
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.o && getChildCount() > 0 && this.f841h.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, q> weakHashMap3 = o.f2945a;
                    postInvalidateOnAnimation();
                }
                this.v = -1;
                g();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f844k = (int) motionEvent.getY(actionIndex);
                this.v = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                v(motionEvent);
                this.f844k = (int) motionEvent.getY(motionEvent.findPointerIndex(this.v));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            boolean z5 = !this.f841h.isFinished();
            this.o = z5;
            if (z5 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f841h.isFinished()) {
                a();
            }
            this.f844k = (int) motionEvent.getY();
            this.v = motionEvent.getPointerId(0);
            C(2, 0);
        }
        VelocityTracker velocityTracker2 = this.f847p;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public void p(int i3) {
        if (getChildCount() > 0) {
            this.f841h.fling(getScrollX(), getScrollY(), 0, i3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            y(true);
        }
    }

    public boolean q(int i3) {
        int childCount;
        boolean z4 = i3 == 130;
        int height = getHeight();
        Rect rect = this.g;
        rect.top = 0;
        rect.bottom = height;
        if (z4 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.g.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            Rect rect2 = this.g;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.g;
        return z(i3, rect3.top, rect3.bottom);
    }

    public boolean r(int i3) {
        return this.C.g(i3) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.l) {
            this.f846n = view2;
        } else {
            A(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iD = d(rect);
        boolean z5 = iD != 0;
        if (z5) {
            if (z4) {
                scrollBy(0, iD);
            } else {
                B(0, iD, 250, false);
            }
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        if (z4) {
            x();
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.l = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i3, int i5) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iC = c(i3, width, width2);
            int iC2 = c(i5, height, height2);
            if (iC == getScrollX() && iC2 == getScrollY()) {
                return;
            }
            super.scrollTo(iC, iC2);
        }
    }

    public void setFillViewport(boolean z4) {
        if (z4 != this.f848q) {
            this.f848q = z4;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        g gVar = this.C;
        if (gVar.f2939d) {
            View view = gVar.c;
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            view.stopNestedScroll();
        }
        gVar.f2939d = z4;
    }

    public void setOnScrollChangeListener(b bVar) {
        this.E = bVar;
    }

    public void setSmoothScrollingEnabled(boolean z4) {
        this.f849r = z4;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i3) {
        return this.C.i(i3, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.C.j(0);
    }

    public final boolean t(View view, int i3, int i5) {
        view.getDrawingRect(this.g);
        offsetDescendantRectToMyCoords(view, this.g);
        return this.g.bottom + i3 >= getScrollY() && this.g.top - i3 <= getScrollY() + i5;
    }

    public final void u(int i3, int i5, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i3);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.C.d(0, scrollY2, 0, i3 - scrollY2, null, i5, iArr);
    }

    public final void v(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.v) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f844k = (int) motionEvent.getY(i3);
            this.v = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f847p;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean w(int i3, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        boolean z4;
        boolean z5;
        int overScrollMode = getOverScrollMode();
        boolean z6 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z7 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z8 = overScrollMode == 0 || (overScrollMode == 1 && z6);
        boolean z9 = overScrollMode == 0 || (overScrollMode == 1 && z7);
        int i12 = i6 + i3;
        int i13 = !z8 ? 0 : i10;
        int i14 = i7 + i5;
        int i15 = !z9 ? 0 : i11;
        int i16 = -i13;
        int i17 = i13 + i8;
        int i18 = -i15;
        int i19 = i15 + i9;
        if (i12 > i17) {
            i12 = i17;
        } else {
            if (i12 >= i16) {
                z4 = false;
                if (i14 <= i19) {
                    i14 = i19;
                } else {
                    if (i14 >= i18) {
                        z5 = false;
                        if (z5 && !r(1)) {
                            this.f841h.springBack(i12, i14, 0, 0, 0, getScrollRange());
                        }
                        onOverScrolled(i12, i14, z4, z5);
                        return !z4 || z5;
                    }
                    i14 = i18;
                }
                z5 = true;
                if (z5) {
                    this.f841h.springBack(i12, i14, 0, 0, 0, getScrollRange());
                }
                onOverScrolled(i12, i14, z4, z5);
                if (z4) {
                }
            }
            i12 = i16;
        }
        z4 = true;
        if (i14 <= i19) {
        }
        z5 = true;
        if (z5) {
        }
        onOverScrolled(i12, i14, z4, z5);
        if (z4) {
        }
    }

    public final void x() {
        VelocityTracker velocityTracker = this.f847p;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f847p = null;
        }
    }

    public final void y(boolean z4) {
        if (z4) {
            C(2, 1);
        } else {
            this.C.j(1);
        }
        this.f855z = getScrollY();
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z(int i3, int i5, int i6) {
        boolean z4;
        int height = getHeight();
        int scrollY = getScrollY();
        int i7 = height + scrollY;
        boolean z5 = i3 == 33;
        ArrayList focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z6 = false;
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = (View) focusables.get(i8);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i5 < bottom && top < i6) {
                boolean z7 = i5 < top && bottom < i6;
                if (view == null) {
                    view = view2;
                    z6 = z7;
                } else {
                    boolean z8 = (z5 && top < view.getTop()) || (!z5 && bottom > view.getBottom());
                    if (z6) {
                        if (z7 && z8) {
                            view = view2;
                        }
                    } else if (z7) {
                        view = view2;
                        z6 = true;
                    } else if (z8) {
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i5 < scrollY || i6 > i7) {
            f(z5 ? i5 - scrollY : i6 - i7);
            z4 = true;
        } else {
            z4 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i3);
        }
        return z4;
    }
}
