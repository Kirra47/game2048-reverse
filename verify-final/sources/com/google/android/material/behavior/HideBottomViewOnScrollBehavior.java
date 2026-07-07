package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1797b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewPropertyAnimator f1798d;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f1798d = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f1796a = 0;
        this.f1797b = 2;
        this.c = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1796a = 0;
        this.f1797b = 2;
        this.c = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v, int i3) {
        this.f1796a = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void l(CoordinatorLayout coordinatorLayout, V v, View view, int i3, int i5, int i6, int i7, int i8, int[] iArr) {
        if (i5 > 0) {
            if (this.f1797b == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f1798d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v.clearAnimation();
            }
            this.f1797b = 1;
            s(v, this.f1796a + this.c, 175L, a2.a.c);
            return;
        }
        if (i5 >= 0 || this.f1797b == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f1798d;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            v.clearAnimation();
        }
        this.f1797b = 2;
        s(v, 0, 225L, a2.a.f40d);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i3, int i5) {
        return i3 == 2;
    }

    public final void s(V v, int i3, long j3, TimeInterpolator timeInterpolator) {
        this.f1798d = v.animate().translationY(i3).setInterpolator(timeInterpolator).setDuration(j3).setListener(new a());
    }
}
