package t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c extends w {

    public class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f3888a;

        public a(c cVar, View view) {
            this.f3888a = view;
        }

        @Override // t0.g.d
        public void b(g gVar) {
            View view = this.f3888a;
            v2.e eVar = p.f3933a;
            eVar.T(view, 1.0f);
            eVar.p(this.f3888a);
            gVar.v(this);
        }
    }

    public static class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f3889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3890b = false;

        public b(View view) {
            this.f3889a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.f3933a.T(this.f3889a, 1.0f);
            if (this.f3890b) {
                this.f3889a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f3889a;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            if (view.hasOverlappingRendering() && this.f3889a.getLayerType() == 0) {
                this.f3890b = true;
                this.f3889a.setLayerType(2, null);
            }
        }
    }

    public c(int i3) {
        if ((i3 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.C = i3;
    }

    @Override // t0.w
    public Animator J(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        p.f3933a.O(view);
        Float f5 = (Float) nVar.f3930a.get("android:fade:transitionAlpha");
        return K(view, f5 != null ? f5.floatValue() : 1.0f, 0.0f);
    }

    public final Animator K(View view, float f5, float f6) {
        if (f5 == f6) {
            return null;
        }
        p.f3933a.T(view, f5);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, p.f3934b, f6);
        objectAnimatorOfFloat.addListener(new b(view));
        a(new a(this, view));
        return objectAnimatorOfFloat;
    }

    @Override // t0.g
    public void g(n nVar) {
        H(nVar);
        nVar.f3930a.put("android:fade:transitionAlpha", Float.valueOf(p.a(nVar.f3931b)));
    }
}
