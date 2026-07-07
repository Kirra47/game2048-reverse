package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.i;
import com.magicalstory.game2048.R;
import g0.k;
import g0.o;
import g0.q;
import g0.t;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import q2.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f2064p = "BaseTransientBottomBar";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f2065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2066b;
    public final i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w2.f f2067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2068e;
    public Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2073k;
    public final AccessibilityManager l;
    public static final int[] o = {R.attr.snackbarStyle};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Handler f2063n = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f2069f = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i.b f2074m = new e();

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final f f2075i = new f(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            f fVar = this.f2075i;
            Objects.requireNonNull(fVar);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    com.google.android.material.snackbar.i.b().f(fVar.f2080a);
                }
            } else if (coordinatorLayout.p(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                com.google.android.material.snackbar.i.b().e(fVar.f2080a);
            }
            return super.g(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean s(View view) {
            Objects.requireNonNull(this.f2075i);
            return view instanceof i;
        }
    }

    public static class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 != 0) {
                if (i3 != 1) {
                    return false;
                }
                BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) message.obj;
                int i5 = message.arg1;
                if (!baseTransientBottomBar.f() || baseTransientBottomBar.c.getVisibility() != 0) {
                    baseTransientBottomBar.d(i5);
                } else if (baseTransientBottomBar.c.getAnimationMode() == 1) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(a2.a.f38a);
                    valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.snackbar.b(baseTransientBottomBar));
                    valueAnimatorOfFloat.setDuration(75L);
                    valueAnimatorOfFloat.addListener(new w2.b(baseTransientBottomBar, i5));
                    valueAnimatorOfFloat.start();
                } else {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.setIntValues(0, baseTransientBottomBar.c());
                    valueAnimator.setInterpolator(a2.a.f39b);
                    valueAnimator.setDuration(250L);
                    valueAnimator.addListener(new w2.d(baseTransientBottomBar, i5));
                    valueAnimator.addUpdateListener(new com.google.android.material.snackbar.e(baseTransientBottomBar));
                    valueAnimator.start();
                }
                return true;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
            baseTransientBottomBar2.c.setOnAttachStateChangeListener(new com.google.android.material.snackbar.f(baseTransientBottomBar2));
            if (baseTransientBottomBar2.c.getParent() == null) {
                ViewGroup.LayoutParams layoutParams = baseTransientBottomBar2.c.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f) {
                    CoordinatorLayout.f fVar = (CoordinatorLayout.f) layoutParams;
                    Behavior behavior = new Behavior();
                    f fVar2 = behavior.f2075i;
                    Objects.requireNonNull(fVar2);
                    fVar2.f2080a = baseTransientBottomBar2.f2074m;
                    behavior.f1801b = new com.google.android.material.snackbar.h(baseTransientBottomBar2);
                    fVar.b(behavior);
                    fVar.g = 80;
                }
                baseTransientBottomBar2.h();
                baseTransientBottomBar2.c.setVisibility(4);
                baseTransientBottomBar2.f2065a.addView(baseTransientBottomBar2.c);
            }
            i iVar = baseTransientBottomBar2.c;
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            if (iVar.isLaidOut()) {
                baseTransientBottomBar2.g();
            } else {
                baseTransientBottomBar2.c.setOnLayoutChangeListener(new com.google.android.material.snackbar.g(baseTransientBottomBar2));
            }
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.c == null || (context = baseTransientBottomBar.f2066b) == null) {
                return;
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            int i3 = displayMetrics.heightPixels;
            BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
            int[] iArr = new int[2];
            baseTransientBottomBar2.c.getLocationOnScreen(iArr);
            int height = (i3 - (baseTransientBottomBar2.c.getHeight() + iArr[1])) + ((int) BaseTransientBottomBar.this.c.getTranslationY());
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            if (height >= baseTransientBottomBar3.f2073k) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = baseTransientBottomBar3.c.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Handler handler = BaseTransientBottomBar.f2063n;
                Log.w(BaseTransientBottomBar.f2064p, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i5 = marginLayoutParams.bottomMargin;
            BaseTransientBottomBar baseTransientBottomBar4 = BaseTransientBottomBar.this;
            marginLayoutParams.bottomMargin = (baseTransientBottomBar4.f2073k - height) + i5;
            baseTransientBottomBar4.c.requestLayout();
        }
    }

    public class c implements k {
        public c() {
        }

        @Override // g0.k
        public t a(View view, t tVar) {
            BaseTransientBottomBar.this.f2070h = tVar.a();
            BaseTransientBottomBar.this.f2071i = tVar.b();
            BaseTransientBottomBar.this.f2072j = tVar.c();
            BaseTransientBottomBar.this.h();
            return tVar;
        }
    }

    public class d extends g0.a {
        public d() {
        }

        @Override // g0.a
        public void d(View view, h0.b bVar) {
            this.f2921a.onInitializeAccessibilityNodeInfo(view, bVar.f3068a);
            bVar.f3068a.addAction(1048576);
            bVar.f3068a.setDismissable(true);
        }

        @Override // g0.a
        public boolean g(View view, int i3, Bundle bundle) {
            if (i3 != 1048576) {
                return super.g(view, i3, bundle);
            }
            BaseTransientBottomBar.this.a();
            return true;
        }
    }

    public class e implements i.b {
        public e() {
        }

        @Override // com.google.android.material.snackbar.i.b
        public void a() {
            Handler handler = BaseTransientBottomBar.f2063n;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.i.b
        public void b(int i3) {
            Handler handler = BaseTransientBottomBar.f2063n;
            handler.sendMessage(handler.obtainMessage(1, i3, 0, BaseTransientBottomBar.this));
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i.b f2080a;

        public f(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.f1804f = SwipeDismissBehavior.t(0.0f, 0.1f, 1.0f);
            swipeDismissBehavior.g = SwipeDismissBehavior.t(0.0f, 0.6f, 1.0f);
            swipeDismissBehavior.f1802d = 0;
        }
    }

    public interface g {
    }

    public interface h {
    }

    public static class i extends FrameLayout {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final View.OnTouchListener f2081m = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public h f2082f;
        public g g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2083h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f2084i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float f2085j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ColorStateList f2086k;
        public PorterDuff.Mode l;

        public static class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public i(Context context, AttributeSet attributeSet) {
            Drawable drawableG;
            super(z2.a.a(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, s.d.f3821a0);
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                setElevation(dimensionPixelSize);
            }
            this.f2083h = typedArrayObtainStyledAttributes.getInt(2, 0);
            this.f2084i = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            setBackgroundTintList(s2.c.a(context2, typedArrayObtainStyledAttributes, 4));
            setBackgroundTintMode(n.b(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
            this.f2085j = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f2081m);
            setFocusable(true);
            if (getBackground() == null) {
                float dimension = getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(v2.e.N(v2.e.A(this, R.attr.colorSurface), v2.e.A(this, R.attr.colorOnSurface), getBackgroundOverlayColorAlpha()));
                if (this.f2086k != null) {
                    drawableG = a0.a.g(gradientDrawable);
                    drawableG.setTintList(this.f2086k);
                } else {
                    drawableG = a0.a.g(gradientDrawable);
                }
                WeakHashMap<View, q> weakHashMap2 = o.f2945a;
                setBackground(drawableG);
            }
        }

        public float getActionTextColorAlpha() {
            return this.f2085j;
        }

        public int getAnimationMode() {
            return this.f2083h;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f2084i;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            WindowInsets rootWindowInsets;
            super.onAttachedToWindow();
            g gVar = this.g;
            if (gVar != null) {
                com.google.android.material.snackbar.f fVar = (com.google.android.material.snackbar.f) gVar;
                Objects.requireNonNull(fVar);
                if (Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = fVar.f2097a.c.getRootWindowInsets()) != null) {
                    fVar.f2097a.f2073k = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                    fVar.f2097a.h();
                }
            }
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            requestApplyInsets();
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            boolean z4;
            super.onDetachedFromWindow();
            g gVar = this.g;
            if (gVar != null) {
                com.google.android.material.snackbar.f fVar = (com.google.android.material.snackbar.f) gVar;
                BaseTransientBottomBar baseTransientBottomBar = fVar.f2097a;
                Objects.requireNonNull(baseTransientBottomBar);
                com.google.android.material.snackbar.i iVarB = com.google.android.material.snackbar.i.b();
                i.b bVar = baseTransientBottomBar.f2074m;
                synchronized (iVarB.f2101a) {
                    z4 = iVarB.c(bVar) || iVarB.d(bVar);
                }
                if (z4) {
                    BaseTransientBottomBar.f2063n.post(new w2.e(fVar));
                }
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
            super.onLayout(z4, i3, i5, i6, i7);
            h hVar = this.f2082f;
            if (hVar != null) {
                com.google.android.material.snackbar.g gVar = (com.google.android.material.snackbar.g) hVar;
                gVar.f2098a.c.setOnLayoutChangeListener(null);
                gVar.f2098a.g();
            }
        }

        public void setAnimationMode(int i3) {
            this.f2083h = i3;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f2086k != null) {
                drawable = a0.a.g(drawable.mutate());
                drawable.setTintList(this.f2086k);
                drawable.setTintMode(this.l);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f2086k = colorStateList;
            if (getBackground() != null) {
                Drawable drawableG = a0.a.g(getBackground().mutate());
                drawableG.setTintList(colorStateList);
                drawableG.setTintMode(this.l);
                if (drawableG != getBackground()) {
                    super.setBackgroundDrawable(drawableG);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.l = mode;
            if (getBackground() != null) {
                Drawable drawableG = a0.a.g(getBackground().mutate());
                drawableG.setTintMode(mode);
                if (drawableG != getBackground()) {
                    super.setBackgroundDrawable(drawableG);
                }
            }
        }

        public void setOnAttachStateChangeListener(g gVar) {
            this.g = gVar;
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f2081m);
            super.setOnClickListener(onClickListener);
        }

        public void setOnLayoutChangeListener(h hVar) {
            this.f2082f = hVar;
        }
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, w2.f fVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (fVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f2065a = viewGroup;
        this.f2067d = fVar;
        this.f2066b = context;
        q2.k.c(context, q2.k.f3748a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(o);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        i iVar = (i) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.c = iVar;
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            float actionTextColorAlpha = iVar.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout.g.setTextColor(v2.e.N(v2.e.A(snackbarContentLayout, R.attr.colorSurface), snackbarContentLayout.g.getCurrentTextColor(), actionTextColorAlpha));
            }
        }
        iVar.addView(view);
        ViewGroup.LayoutParams layoutParams = iVar.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.g = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        iVar.setAccessibilityLiveRegion(1);
        iVar.setImportantForAccessibility(1);
        iVar.setFitsSystemWindows(true);
        o.b.d(iVar, new c());
        o.t(iVar, new d());
        this.l = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public void a() {
        b(3);
    }

    public void b(int i3) {
        i.c cVar;
        com.google.android.material.snackbar.i iVarB = com.google.android.material.snackbar.i.b();
        i.b bVar = this.f2074m;
        synchronized (iVarB.f2101a) {
            if (iVarB.c(bVar)) {
                cVar = iVarB.c;
            } else if (iVarB.d(bVar)) {
                cVar = iVarB.f2103d;
            }
            iVarB.a(cVar, i3);
        }
    }

    public final int c() {
        int height = this.c.getHeight();
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    public void d(int i3) {
        com.google.android.material.snackbar.i iVarB = com.google.android.material.snackbar.i.b();
        i.b bVar = this.f2074m;
        synchronized (iVarB.f2101a) {
            if (iVarB.c(bVar)) {
                iVarB.c = null;
                if (iVarB.f2103d != null) {
                    iVarB.h();
                }
            }
        }
        ViewParent parent = this.c.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.c);
        }
    }

    public void e() {
        com.google.android.material.snackbar.i iVarB = com.google.android.material.snackbar.i.b();
        i.b bVar = this.f2074m;
        synchronized (iVarB.f2101a) {
            if (iVarB.c(bVar)) {
                iVarB.g(iVarB.c);
            }
        }
    }

    public boolean f() {
        AccessibilityManager accessibilityManager = this.l;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public final void g() {
        if (f()) {
            this.c.post(new com.google.android.material.snackbar.a(this));
            return;
        }
        if (this.c.getParent() != null) {
            this.c.setVisibility(0);
        }
        e();
    }

    public final void h() {
        Rect rect;
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.g) == null) {
            Log.w(f2064p, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + this.f2070h;
        marginLayoutParams.leftMargin = rect.left + this.f2071i;
        marginLayoutParams.rightMargin = rect.right + this.f2072j;
        this.c.requestLayout();
        if (Build.VERSION.SDK_INT >= 29) {
            boolean z4 = false;
            if (this.f2073k > 0) {
                ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams2).f811a instanceof SwipeDismissBehavior)) {
                    z4 = true;
                }
            }
            if (z4) {
                this.c.removeCallbacks(this.f2069f);
                this.c.post(this.f2069f);
            }
        }
    }
}
