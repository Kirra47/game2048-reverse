package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.i;
import com.magicalstory.game2048.R;
import g0.o;
import g0.t;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements e0, g0.h, g0.i {
    public static final int[] G = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public OverScroller A;
    public ViewPropertyAnimator B;
    public final AnimatorListenerAdapter C;
    public final Runnable D;
    public final Runnable E;
    public final g0.j F;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f294f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ContentFrameLayout f295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActionBarContainer f296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f0 f297j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f298k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f300n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f301p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f303r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f304s;
    public final Rect t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f305u;
    public g0.t v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public g0.t f306w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public g0.t f307x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public g0.t f308y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d f309z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.B = null;
            actionBarOverlayLayout.f301p = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.B = null;
            actionBarOverlayLayout.f301p = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.B = actionBarOverlayLayout.f296i.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.C);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.B = actionBarOverlayLayout.f296i.animate().translationY(-ActionBarOverlayLayout.this.f296i.getHeight()).setListener(ActionBarOverlayLayout.this.C);
        }
    }

    public interface d {
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(int i3, int i5) {
            super(i3, i5);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 0;
        this.f304s = new Rect();
        this.t = new Rect();
        this.f305u = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        g0.t tVar = g0.t.f2960b;
        this.v = tVar;
        this.f306w = tVar;
        this.f307x = tVar;
        this.f308y = tVar;
        this.C = new a();
        this.D = new b();
        this.E = new c();
        r(context);
        this.F = new g0.j();
    }

    @Override // androidx.appcompat.widget.e0
    public void a(Menu menu, i.a aVar) {
        s();
        this.f297j.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.e0
    public boolean b() {
        s();
        return this.f297j.b();
    }

    @Override // androidx.appcompat.widget.e0
    public boolean c() {
        s();
        return this.f297j.c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.e0
    public boolean d() {
        s();
        return this.f297j.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f298k == null || this.l) {
            return;
        }
        if (this.f296i.getVisibility() == 0) {
            translationY = (int) (this.f296i.getTranslationY() + this.f296i.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f298k.setBounds(0, translationY, getWidth(), this.f298k.getIntrinsicHeight() + translationY);
        this.f298k.draw(canvas);
    }

    @Override // androidx.appcompat.widget.e0
    public boolean e() {
        s();
        return this.f297j.e();
    }

    @Override // androidx.appcompat.widget.e0
    public void f() {
        s();
        this.f297j.f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.e0
    public boolean g() {
        s();
        return this.f297j.g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f296i;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.F.a();
    }

    public CharSequence getTitle() {
        s();
        return this.f297j.getTitle();
    }

    @Override // g0.h
    public void h(View view, View view2, int i3, int i5) {
        if (i5 == 0) {
            onNestedScrollAccepted(view, view2, i3);
        }
    }

    @Override // g0.h
    public void i(View view, int i3) {
        if (i3 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // g0.h
    public void j(View view, int i3, int i5, int[] iArr, int i6) {
        if (i6 == 0) {
            onNestedPreScroll(view, i3, i5, iArr);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public void k(int i3) {
        s();
        if (i3 == 2) {
            this.f297j.r();
        } else if (i3 == 5) {
            this.f297j.t();
        } else {
            if (i3 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.e0
    public void l() {
        s();
        this.f297j.h();
    }

    @Override // g0.i
    public void m(View view, int i3, int i5, int i6, int i7, int i8, int[] iArr) {
        if (i8 == 0) {
            onNestedScroll(view, i3, i5, i6, i7);
        }
    }

    @Override // g0.h
    public void n(View view, int i3, int i5, int i6, int i7, int i8) {
        if (i8 == 0) {
            onNestedScroll(view, i3, i5, i6, i7);
        }
    }

    @Override // g0.h
    public boolean o(View view, View view2, int i3, int i5) {
        return i5 == 0 && onStartNestedScroll(view, view2, i3);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        s();
        g0.t tVarJ = g0.t.j(windowInsets, this);
        boolean zP = p(this.f296i, new Rect(tVarJ.b(), tVarJ.d(), tVarJ.c(), tVarJ.a()), true, true, false, true);
        Rect rect = this.f304s;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        o.b.b(this, tVarJ, rect);
        Rect rect2 = this.f304s;
        g0.t tVarI = tVarJ.f2961a.i(rect2.left, rect2.top, rect2.right, rect2.bottom);
        this.v = tVarI;
        boolean z4 = true;
        if (!this.f306w.equals(tVarI)) {
            this.f306w = this.v;
            zP = true;
        }
        if (this.t.equals(this.f304s)) {
            z4 = zP;
        } else {
            this.t.set(this.f304s);
        }
        if (z4) {
            requestLayout();
        }
        return tVarJ.f2961a.a().f2961a.c().f2961a.b().h();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i10 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i9, i10, measuredWidth + i9, measuredHeight + i10);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i5) {
        int measuredHeight;
        g0.t tVarB;
        s();
        measureChildWithMargins(this.f296i, i3, 0, i5, 0);
        e eVar = (e) this.f296i.getLayoutParams();
        int iMax = Math.max(0, this.f296i.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f296i.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f296i.getMeasuredState());
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        boolean z4 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z4) {
            measuredHeight = this.f294f;
            if (this.f300n && this.f296i.getTabContainer() != null) {
                measuredHeight += this.f294f;
            }
        } else {
            measuredHeight = this.f296i.getVisibility() != 8 ? this.f296i.getMeasuredHeight() : 0;
        }
        this.f305u.set(this.f304s);
        g0.t tVar = this.v;
        this.f307x = tVar;
        if (this.f299m || z4) {
            z.b bVarA = z.b.a(tVar.b(), this.f307x.d() + measuredHeight, this.f307x.c(), this.f307x.a() + 0);
            g0.t tVar2 = this.f307x;
            int i6 = Build.VERSION.SDK_INT;
            t.e dVar = i6 >= 30 ? new t.d(tVar2) : i6 >= 29 ? new t.c(tVar2) : new t.b(tVar2);
            dVar.d(bVarA);
            tVarB = dVar.b();
        } else {
            Rect rect = this.f305u;
            rect.top += measuredHeight;
            rect.bottom += 0;
            tVarB = tVar.f2961a.i(0, measuredHeight, 0, 0);
        }
        this.f307x = tVarB;
        p(this.f295h, this.f305u, true, true, true, true);
        if (!this.f308y.equals(this.f307x)) {
            g0.t tVar3 = this.f307x;
            this.f308y = tVar3;
            g0.o.e(this.f295h, tVar3);
        }
        measureChildWithMargins(this.f295h, i3, 0, i5, 0);
        e eVar2 = (e) this.f295h.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f295h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f295h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f295h.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i3, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z4) {
        if (!this.o || !z4) {
            return false;
        }
        this.A.fling(0, 0, 0, (int) f6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.A.getFinalY() > this.f296i.getHeight()) {
            q();
            this.E.run();
        } else {
            q();
            this.D.run();
        }
        this.f301p = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i5, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i5, int i6, int i7) {
        int i8 = this.f302q + i5;
        this.f302q = i8;
        setActionBarHideOffset(i8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        d.v vVar;
        h.g gVar;
        this.F.f2941a = i3;
        this.f302q = getActionBarHideOffset();
        q();
        d dVar = this.f309z;
        if (dVar == null || (gVar = (vVar = (d.v) dVar).t) == null) {
            return;
        }
        gVar.a();
        vVar.t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        if ((i3 & 2) == 0 || this.f296i.getVisibility() != 0) {
            return false;
        }
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.o && !this.f301p) {
            if (this.f302q <= this.f296i.getHeight()) {
                q();
                postDelayed(this.D, 600L);
            } else {
                q();
                postDelayed(this.E, 600L);
            }
        }
        d dVar = this.f309z;
        if (dVar != null) {
            Objects.requireNonNull(dVar);
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i3) {
        super.onWindowSystemUiVisibilityChanged(i3);
        s();
        int i5 = this.f303r ^ i3;
        this.f303r = i3;
        boolean z4 = (i3 & 4) == 0;
        boolean z5 = (i3 & 256) != 0;
        d dVar = this.f309z;
        if (dVar != null) {
            ((d.v) dVar).f2392p = !z5;
            if (z4 || !z5) {
                d.v vVar = (d.v) dVar;
                if (vVar.f2393q) {
                    vVar.f2393q = false;
                    vVar.g(true);
                }
            } else {
                d.v vVar2 = (d.v) dVar;
                if (!vVar2.f2393q) {
                    vVar2.f2393q = true;
                    vVar2.g(true);
                }
            }
        }
        if ((i5 & 256) == 0 || this.f309z == null) {
            return;
        }
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        this.g = i3;
        d dVar = this.f309z;
        if (dVar != null) {
            ((d.v) dVar).o = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(View view, Rect rect, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        e eVar = (e) view.getLayoutParams();
        if (z4) {
            int i3 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i5 = rect.left;
            if (i3 != i5) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i5;
                z8 = true;
            } else {
                z8 = false;
            }
        }
        if (z5) {
            int i6 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i7 = rect.top;
            if (i6 != i7) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i7;
                z8 = true;
            }
        }
        if (z7) {
            int i8 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i9 = rect.right;
            if (i8 != i9) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i9;
                z8 = true;
            }
        }
        if (z6) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i11 = rect.bottom;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i11;
                return true;
            }
        }
        return z8;
    }

    public void q() {
        removeCallbacks(this.D);
        removeCallbacks(this.E);
        ViewPropertyAnimator viewPropertyAnimator = this.B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(G);
        this.f294f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f298k = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.l = context.getApplicationInfo().targetSdkVersion < 19;
        this.A = new OverScroller(context);
    }

    public void s() {
        f0 wrapper;
        if (this.f295h == null) {
            this.f295h = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f296i = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof f0) {
                wrapper = (f0) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    StringBuilder sbL = androidx.activity.result.a.l("Can't make a decor toolbar out of ");
                    sbL.append(callbackFindViewById.getClass().getSimpleName());
                    throw new IllegalStateException(sbL.toString());
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f297j = wrapper;
        }
    }

    public void setActionBarHideOffset(int i3) {
        q();
        this.f296i.setTranslationY(-Math.max(0, Math.min(i3, this.f296i.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f309z = dVar;
        if (getWindowToken() != null) {
            ((d.v) this.f309z).o = this.g;
            int i3 = this.f303r;
            if (i3 != 0) {
                onWindowSystemUiVisibilityChanged(i3);
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z4) {
        this.f300n = z4;
    }

    public void setHideOnContentScrollEnabled(boolean z4) {
        if (z4 != this.o) {
            this.o = z4;
            if (z4) {
                return;
            }
            q();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i3) {
        s();
        this.f297j.setIcon(i3);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.f297j.setIcon(drawable);
    }

    public void setLogo(int i3) {
        s();
        this.f297j.k(i3);
    }

    public void setOverlayMode(boolean z4) {
        this.f299m = z4;
        this.l = z4 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z4) {
    }

    public void setUiOptions(int i3) {
    }

    @Override // androidx.appcompat.widget.e0
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.f297j.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.e0
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.f297j.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
