package com.google.android.material.appbar;

import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.magicalstory.game2048.R;
import g0.f;
import g0.o;
import g0.q;
import h0.b;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;
import n.g;
import s.d;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1767f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1771k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1772m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1773n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference<View> f1774p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f1775q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int[] f1776r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f1777s;

    public static class BaseBehavior<T extends AppBarLayout> extends b2.b<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1778j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1779k;
        public ValueAnimator l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1780m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f1781n;
        public float o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public WeakReference<View> f1782p;

        public static class a extends l0.a {
            public static final Parcelable.Creator<a> CREATOR = new C0014a();

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f1783h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public float f1784i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f1785j;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a, reason: collision with other inner class name */
            public static class C0014a implements Parcelable.ClassLoaderCreator<a> {
                @Override // android.os.Parcelable.Creator
                public Object createFromParcel(Parcel parcel) {
                    return new a(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                public Object[] newArray(int i3) {
                    return new a[i3];
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new a(parcel, classLoader);
                }
            }

            public a(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f1783h = parcel.readInt();
                this.f1784i = parcel.readFloat();
                this.f1785j = parcel.readByte() != 0;
            }

            public a(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // l0.a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i3) {
                parcel.writeParcelable(this.f3373f, i3);
                parcel.writeInt(this.f1783h);
                parcel.writeFloat(this.f1784i);
                parcel.writeByte(this.f1785j ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
            this.f1780m = -1;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1780m = -1;
        }

        public static boolean E(int i3, int i5) {
            return (i3 & i5) == i5;
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
        @Override // b2.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int C(CoordinatorLayout coordinatorLayout, View view, int i3, int i5, int i6) {
            int top;
            boolean zU;
            List list;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iY = y();
            int i7 = 0;
            if (i5 == 0 || iY < i5 || iY > i6) {
                this.f1778j = 0;
            } else {
                int iC = d.C(i3, i5, i6);
                if (iY != iC) {
                    if (appBarLayout.f1770j) {
                        int iAbs = Math.abs(iC);
                        int childCount = appBarLayout.getChildCount();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= childCount) {
                                break;
                            }
                            View childAt = appBarLayout.getChildAt(i8);
                            a aVar = (a) childAt.getLayoutParams();
                            Interpolator interpolator = aVar.f1787b;
                            if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                                i8++;
                            } else if (interpolator != null) {
                                int i9 = aVar.f1786a;
                                if ((i9 & 1) != 0) {
                                    topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0;
                                    if ((i9 & 2) != 0) {
                                        WeakHashMap<View, q> weakHashMap = o.f2945a;
                                        topInset -= childAt.getMinimumHeight();
                                    }
                                } else {
                                    topInset = 0;
                                }
                                WeakHashMap<View, q> weakHashMap2 = o.f2945a;
                                if (childAt.getFitsSystemWindows()) {
                                    topInset -= appBarLayout.getTopInset();
                                }
                                if (topInset > 0) {
                                    float f5 = topInset;
                                    top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f5) * f5)) * Integer.signum(iC);
                                }
                            }
                        }
                        top = iC;
                        zU = u(top);
                        int i10 = iY - iC;
                        this.f1778j = iC - top;
                        if (!zU && appBarLayout.f1770j && (list = (List) ((g) coordinatorLayout.g.f3545b).getOrDefault(appBarLayout, null)) != null && !list.isEmpty()) {
                            while (i7 < list.size()) {
                                View view2 = (View) list.get(i7);
                                CoordinatorLayout.c cVar = ((CoordinatorLayout.f) view2.getLayoutParams()).f811a;
                                if (cVar != null) {
                                    cVar.d(coordinatorLayout, view2, appBarLayout);
                                }
                                i7++;
                            }
                        }
                        appBarLayout.f1767f = s();
                        if (!appBarLayout.willNotDraw()) {
                            WeakHashMap<View, q> weakHashMap3 = o.f2945a;
                            appBarLayout.postInvalidateOnAnimation();
                        }
                        J(coordinatorLayout, appBarLayout, iC, iC >= iY ? -1 : 1, false);
                        i7 = i10;
                    } else {
                        top = iC;
                        zU = u(top);
                        int i102 = iY - iC;
                        this.f1778j = iC - top;
                        if (!zU) {
                            while (i7 < list.size()) {
                            }
                        }
                        appBarLayout.f1767f = s();
                        if (!appBarLayout.willNotDraw()) {
                        }
                        J(coordinatorLayout, appBarLayout, iC, iC >= iY ? -1 : 1, false);
                        i7 = i102;
                    }
                }
            }
            I(coordinatorLayout, appBarLayout);
            return i7;
        }

        public final void D(CoordinatorLayout coordinatorLayout, T t, int i3, float f5) {
            int iAbs = Math.abs(y() - i3);
            float fAbs = Math.abs(f5);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t.getHeight()) + 1.0f) * 150.0f);
            int iY = y();
            if (iY == i3) {
                ValueAnimator valueAnimator = this.l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.l = valueAnimator3;
                valueAnimator3.setInterpolator(a2.a.f41e);
                this.l.addUpdateListener(new com.google.android.material.appbar.a(this, coordinatorLayout, t));
            } else {
                valueAnimator2.cancel();
            }
            this.l.setDuration(Math.min(iRound, 600));
            this.l.setIntValues(iY, i3);
            this.l.start();
        }

        public final View F(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if ((childAt instanceof f) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        public void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3, int[] iArr) {
            int i5;
            int downNestedPreScrollRange;
            if (i3 != 0) {
                if (i3 < 0) {
                    int i6 = -appBarLayout.getTotalScrollRange();
                    i5 = i6;
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i6;
                } else {
                    i5 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                if (i5 != downNestedPreScrollRange) {
                    iArr[1] = A(coordinatorLayout, appBarLayout, i3, i5, downNestedPreScrollRange);
                }
            }
            if (appBarLayout.f1773n) {
                appBarLayout.c(appBarLayout.d(view));
            }
        }

        public final void H(CoordinatorLayout coordinatorLayout, T t) {
            int iY = y();
            int childCount = t.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    i3 = -1;
                    break;
                }
                View childAt = t.getChildAt(i3);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                a aVar = (a) childAt.getLayoutParams();
                if (E(aVar.f1786a, 32)) {
                    top -= ((LinearLayout.LayoutParams) aVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) aVar).bottomMargin;
                }
                int i5 = -iY;
                if (top <= i5 && bottom >= i5) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                View childAt2 = t.getChildAt(i3);
                a aVar2 = (a) childAt2.getLayoutParams();
                int i6 = aVar2.f1786a;
                if ((i6 & 17) == 17) {
                    int i7 = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i3 == t.getChildCount() - 1) {
                        minimumHeight += t.getTopInset();
                    }
                    if (E(i6, 2)) {
                        WeakHashMap<View, q> weakHashMap = o.f2945a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if (E(i6, 5)) {
                        WeakHashMap<View, q> weakHashMap2 = o.f2945a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iY < minimumHeight2) {
                            i7 = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if (E(i6, 32)) {
                        i7 += ((LinearLayout.LayoutParams) aVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                    }
                    if (iY < (minimumHeight + i7) / 2) {
                        i7 = minimumHeight;
                    }
                    D(coordinatorLayout, t, d.C(i7, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        public final void I(CoordinatorLayout coordinatorLayout, T t) {
            b.a aVar = b.a.f3071f;
            o.q(aVar.a(), coordinatorLayout);
            o.l(coordinatorLayout, 0);
            b.a aVar2 = b.a.g;
            o.q(aVar2.a(), coordinatorLayout);
            o.l(coordinatorLayout, 0);
            View viewF = F(coordinatorLayout);
            if (viewF == null || t.getTotalScrollRange() == 0 || !(((CoordinatorLayout.f) viewF.getLayoutParams()).f811a instanceof ScrollingViewBehavior)) {
                return;
            }
            if (y() != (-t.getTotalScrollRange()) && viewF.canScrollVertically(1)) {
                o.r(coordinatorLayout, aVar, null, new c(this, t, false));
            }
            if (y() != 0) {
                if (!viewF.canScrollVertically(-1)) {
                    o.r(coordinatorLayout, aVar2, null, new c(this, t, true));
                    return;
                }
                int i3 = -t.getDownNestedPreScrollRange();
                if (i3 != 0) {
                    o.r(coordinatorLayout, aVar2, null, new b(this, coordinatorLayout, t, viewF, i3));
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void J(CoordinatorLayout coordinatorLayout, T t, int i3, int i5, boolean z4) {
            View childAt;
            boolean zD;
            int iAbs = Math.abs(i3);
            int childCount = t.getChildCount();
            boolean z5 = false;
            int i6 = 0;
            while (true) {
                if (i6 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = t.getChildAt(i6);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (childAt != null) {
                int i7 = ((a) childAt.getLayoutParams()).f1786a;
                if ((i7 & 1) != 0) {
                    WeakHashMap<View, q> weakHashMap = o.f2945a;
                    int minimumHeight = childAt.getMinimumHeight();
                    zD = i5 <= 0 || (i7 & 12) == 0 ? !((i7 & 2) == 0 || (-i3) < (childAt.getBottom() - minimumHeight) - t.getTopInset()) : (-i3) >= (childAt.getBottom() - minimumHeight) - t.getTopInset();
                }
                if (t.f1773n) {
                    zD = t.d(F(coordinatorLayout));
                }
                boolean zC = t.c(zD);
                if (!z4) {
                    if (!zC) {
                        return;
                    }
                    List<View> listE = coordinatorLayout.e(t);
                    int size = listE.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size) {
                            break;
                        }
                        CoordinatorLayout.c cVar = ((CoordinatorLayout.f) listE.get(i8).getLayoutParams()).f811a;
                        if (!(cVar instanceof ScrollingViewBehavior)) {
                            i8++;
                        } else if (((ScrollingViewBehavior) cVar).f1559f != 0) {
                            z5 = true;
                        }
                    }
                    if (!z5) {
                        return;
                    }
                }
                t.jumpDrawablesToCurrentState();
            }
        }

        @Override // b2.d, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.h(coordinatorLayout, appBarLayout, i3);
            int pendingAction = appBarLayout.getPendingAction();
            int i5 = this.f1780m;
            if (i5 >= 0 && (pendingAction & 8) == 0) {
                View childAt = appBarLayout.getChildAt(i5);
                int i6 = -childAt.getBottom();
                B(coordinatorLayout, appBarLayout, this.f1781n ? appBarLayout.getTopInset() + childAt.getMinimumHeight() + i6 : Math.round(childAt.getHeight() * this.o) + i6);
            } else if (pendingAction != 0) {
                boolean z4 = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i7 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z4) {
                        D(coordinatorLayout, appBarLayout, i7, 0.0f);
                    } else {
                        B(coordinatorLayout, appBarLayout, i7);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z4) {
                        D(coordinatorLayout, appBarLayout, 0, 0.0f);
                    } else {
                        B(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.f1771k = 0;
            this.f1780m = -1;
            u(d.C(s(), -appBarLayout.getTotalScrollRange(), 0));
            J(coordinatorLayout, appBarLayout, s(), 0, true);
            appBarLayout.f1767f = s();
            if (!appBarLayout.willNotDraw()) {
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                appBarLayout.postInvalidateOnAnimation();
            }
            I(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean i(CoordinatorLayout coordinatorLayout, View view, int i3, int i5, int i6, int i7) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.s(appBarLayout, i3, i5, View.MeasureSpec.makeMeasureSpec(0, 0), i7);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i5, int[] iArr, int i6) {
            G(coordinatorLayout, (AppBarLayout) view, view2, i5, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i5, int i6, int i7, int i8, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i7 < 0) {
                iArr[1] = A(coordinatorLayout, appBarLayout, i7, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i7 == 0) {
                I(coordinatorLayout, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void n(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            if (!(parcelable instanceof a)) {
                this.f1780m = -1;
                return;
            }
            a aVar = (a) parcelable;
            this.f1780m = aVar.f1783h;
            this.o = aVar.f1784i;
            this.f1781n = aVar.f1785j;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public Parcelable o(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            int iS = s();
            int childCount = appBarLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = appBarLayout.getChildAt(i3);
                int bottom = childAt.getBottom() + iS;
                if (childAt.getTop() + iS <= 0 && bottom >= 0) {
                    a aVar = new a(absSavedState);
                    aVar.f1783h = i3;
                    WeakHashMap<View, q> weakHashMap = o.f2945a;
                    aVar.f1785j = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    aVar.f1784i = bottom / childAt.getHeight();
                    return aVar;
                }
            }
            return absSavedState;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i5) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i6 = i3 & 2;
            boolean z4 = true;
            if (i6 == 0) {
                z4 = false;
            } else if (!appBarLayout.f1773n) {
                if (!((appBarLayout.getTotalScrollRange() != 0) && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight())) {
                }
            }
            if (z4 && (valueAnimator = this.l) != null) {
                valueAnimator.cancel();
            }
            this.f1782p = null;
            this.f1779k = i5;
            return z4;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f1779k == 0 || i3 == 1) {
                H(coordinatorLayout, appBarLayout);
                if (appBarLayout.f1773n) {
                    appBarLayout.c(appBarLayout.d(view2));
                }
            }
            this.f1782p = new WeakReference<>(view2);
        }

        @Override // b2.b
        public boolean v(View view) {
            WeakReference<View> weakReference = this.f1782p;
            if (weakReference == null) {
                return true;
            }
            View view2 = weakReference.get();
            return (view2 == null || !view2.isShown() || view2.canScrollVertically(-1)) ? false : true;
        }

        @Override // b2.b
        public int w(View view) {
            return -((AppBarLayout) view).getDownNestedScrollRange();
        }

        @Override // b2.b
        public int x(View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        @Override // b2.b
        public int y() {
            return s() + this.f1778j;
        }

        @Override // b2.b
        public void z(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            H(coordinatorLayout, appBarLayout);
            if (appBarLayout.f1773n) {
                appBarLayout.c(appBarLayout.d(F(coordinatorLayout)));
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends b2.c {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Y);
            this.f1559f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) view2.getLayoutParams()).f811a;
            if (cVar instanceof BaseBehavior) {
                o.n(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) cVar).f1778j) + this.f1558e) - w(view2));
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f1773n) {
                return false;
            }
            appBarLayout.c(appBarLayout.d(view));
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                o.q(b.a.f3071f.a(), coordinatorLayout);
                o.l(coordinatorLayout, 0);
                o.q(b.a.g.a(), coordinatorLayout);
                o.l(coordinatorLayout, 0);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean m(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z4) {
            AppBarLayout appBarLayoutV = v(coordinatorLayout.d(view));
            if (appBarLayoutV != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.c;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    appBarLayoutV.b(false, !z4);
                    return true;
                }
            }
            return false;
        }

        @Override // b2.c
        public float x(View view) {
            int i3;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f811a;
                int iY = cVar instanceof BaseBehavior ? ((BaseBehavior) cVar).y() : 0;
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iY > downNestedPreScrollRange) && (i3 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iY / i3) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // b2.c
        public int y(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : view.getMeasuredHeight();
        }

        @Override // b2.c
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public AppBarLayout v(List<View> list) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view = list.get(i3);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }
    }

    public static class a extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Interpolator f1787b;

        public a(int i3, int i5) {
            super(i3, i5);
            this.f1786a = 1;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1786a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.C);
            this.f1786a = typedArrayObtainStyledAttributes.getInt(0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.f1787b = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1786a = 1;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1786a = 1;
        }

        public a(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1786a = 1;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new a((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    public void b(boolean z4, boolean z5) {
        this.f1771k = (z4 ? 1 : 2) | (z5 ? 4 : 0) | 8;
        requestLayout();
    }

    public boolean c(boolean z4) {
        if (this.f1772m == z4) {
            return false;
        }
        this.f1772m = z4;
        refreshDrawableState();
        if (this.f1773n && (getBackground() instanceof v2.f)) {
            v2.f fVar = (v2.f) getBackground();
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            float f5 = z4 ? 0.0f : dimension;
            if (!z4) {
                dimension = 0.0f;
            }
            ValueAnimator valueAnimator = this.f1775q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f5, dimension);
            this.f1775q = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f1775q.setInterpolator(a2.a.f38a);
            this.f1775q.addUpdateListener(new b2.a(this, fVar));
            this.f1775q.start();
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public boolean d(View view) {
        int i3;
        if (this.f1774p == null && (i3 = this.o) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i3) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.o);
            }
            if (viewFindViewById != null) {
                this.f1774p = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f1774p;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1777s != null && getTopInset() > 0) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f1767f);
            this.f1777s.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1777s;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        return !childAt.getFitsSystemWindows();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    public int getDownNestedPreScrollRange() {
        int minimumHeight;
        int i3 = this.f1768h;
        if (i3 != -1) {
            return i3;
        }
        int i5 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i6 = aVar.f1786a;
            if ((i6 & 5) != 5) {
                if (i5 > 0) {
                    break;
                }
            } else {
                int i7 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                if ((i6 & 8) != 0) {
                    WeakHashMap<View, q> weakHashMap = o.f2945a;
                    minimumHeight = i7 + childAt.getMinimumHeight();
                } else if ((i6 & 2) != 0) {
                    WeakHashMap<View, q> weakHashMap2 = o.f2945a;
                    minimumHeight = i7 + (measuredHeight - childAt.getMinimumHeight());
                } else {
                    minimumHeight = i7 + measuredHeight;
                }
                if (childCount == 0) {
                    WeakHashMap<View, q> weakHashMap3 = o.f2945a;
                    if (childAt.getFitsSystemWindows()) {
                        minimumHeight = Math.min(minimumHeight, measuredHeight - getTopInset());
                    }
                }
                i5 += minimumHeight;
            }
        }
        int iMax = Math.max(0, i5);
        this.f1768h = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i3 = this.f1769i;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int i5 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + childAt.getMeasuredHeight();
            int i6 = aVar.f1786a;
            if ((i6 & 1) == 0) {
                break;
            }
            minimumHeight += measuredHeight;
            if ((i6 & 2) != 0) {
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
            i5++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f1769i = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.o;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f1771k;
    }

    public Drawable getStatusBarForeground() {
        return this.f1777s;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        return 0;
    }

    public final int getTotalScrollRange() {
        int i3 = this.g;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int i5 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i6 = aVar.f1786a;
            if ((i6 & 1) == 0) {
                break;
            }
            int topInset = measuredHeight + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + minimumHeight;
            if (i5 == 0) {
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                if (childAt.getFitsSystemWindows()) {
                    topInset -= getTopInset();
                }
            }
            minimumHeight = topInset;
            if ((i6 & 2) != 0) {
                WeakHashMap<View, q> weakHashMap2 = o.f2945a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
            i5++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.g = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof v2.f) {
            e.S(this, (v2.f) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i3) {
        if (this.f1776r == null) {
            this.f1776r = new int[4];
        }
        int[] iArr = this.f1776r;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + iArr.length);
        boolean z4 = this.l;
        iArr[0] = z4 ? R.attr.state_liftable : -2130903758;
        iArr[1] = (z4 && this.f1772m) ? R.attr.state_lifted : -2130903759;
        iArr[2] = z4 ? R.attr.state_collapsible : -2130903756;
        iArr[3] = (z4 && this.f1772m) ? R.attr.state_collapsed : -2130903755;
        return LinearLayout.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f1774p;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f1774p = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        boolean z5;
        super.onLayout(z4, i3, i5, i6, i7);
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        boolean z6 = true;
        if (getFitsSystemWindows() && e()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                o.n(getChildAt(childCount), topInset);
            }
        }
        this.g = -1;
        this.f1768h = -1;
        this.f1769i = -1;
        this.f1770j = false;
        int childCount2 = getChildCount();
        int i8 = 0;
        while (true) {
            if (i8 >= childCount2) {
                break;
            }
            if (((a) getChildAt(i8).getLayoutParams()).f1787b != null) {
                this.f1770j = true;
                break;
            }
            i8++;
        }
        Drawable drawable = this.f1777s;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f1773n) {
            int childCount3 = getChildCount();
            int i9 = 0;
            while (true) {
                if (i9 >= childCount3) {
                    z5 = false;
                    break;
                }
                int i10 = ((a) getChildAt(i9).getLayoutParams()).f1786a;
                if ((i10 & 1) == 1 && (i10 & 10) != 0) {
                    z5 = true;
                    break;
                }
                i9++;
            }
            if (!z5) {
                z6 = false;
            }
        }
        if (this.l != z6) {
            this.l = z6;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i5) {
        super.onMeasure(i3, i5);
        int mode = View.MeasureSpec.getMode(i5);
        if (mode != 1073741824) {
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            if (getFitsSystemWindows() && e()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = d.C(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i5));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        this.g = -1;
        this.f1768h = -1;
        this.f1769i = -1;
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        e.P(this, f5);
    }

    public void setExpanded(boolean z4) {
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        b(z4, isLaidOut());
    }

    public void setLiftOnScroll(boolean z4) {
        this.f1773n = z4;
    }

    public void setLiftOnScrollTargetViewId(int i3) {
        this.o = i3;
        WeakReference<View> weakReference = this.f1774p;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f1774p = null;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i3) {
        if (i3 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i3);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f1777s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1777s = drawableMutate;
            boolean z4 = false;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1777s.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1777s;
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                a0.a.c(drawable3, getLayoutDirection());
                this.f1777s.setVisible(getVisibility() == 0, false);
                this.f1777s.setCallback(this);
            }
            if (this.f1777s != null && getTopInset() > 0) {
                z4 = true;
            }
            setWillNotDraw(!z4);
            WeakHashMap<View, q> weakHashMap2 = o.f2945a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i3) {
        setStatusBarForeground(new ColorDrawable(i3));
    }

    public void setStatusBarForegroundResource(int i3) {
        setStatusBarForeground(e.a.b(getContext(), i3));
    }

    @Deprecated
    public void setTargetElevation(float f5) {
        int integer = getResources().getInteger(R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j3 = integer;
        stateListAnimator.addState(new int[]{android.R.attr.enabled, R.attr.state_liftable, -2130903759}, ObjectAnimator.ofFloat(this, "elevation", 0.0f).setDuration(j3));
        stateListAnimator.addState(new int[]{android.R.attr.enabled}, ObjectAnimator.ofFloat(this, "elevation", f5).setDuration(j3));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(this, "elevation", 0.0f).setDuration(0L));
        setStateListAnimator(stateListAnimator);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z4 = i3 == 0;
        Drawable drawable = this.f1777s;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1777s;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }
}
