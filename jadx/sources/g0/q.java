package g0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import d.v;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<View> f2942a;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r f2943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f2944b;

        public a(q qVar, r rVar, View view) {
            this.f2943a = rVar;
            this.f2944b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2943a.m(this.f2944b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2943a.h(this.f2944b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f2943a.k(this.f2944b);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s f2945a;

        public b(q qVar, s sVar, View view) {
            this.f2945a = sVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((View) v.this.f2369d.getParent()).invalidate();
        }
    }

    public q(View view) {
        this.f2942a = new WeakReference<>(view);
    }

    public q a(float f5) {
        View view = this.f2942a.get();
        if (view != null) {
            view.animate().alpha(f5);
        }
        return this;
    }

    public void b() {
        View view = this.f2942a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public q c(long j3) {
        View view = this.f2942a.get();
        if (view != null) {
            view.animate().setDuration(j3);
        }
        return this;
    }

    public q d(r rVar) {
        View view = this.f2942a.get();
        if (view != null) {
            e(view, rVar);
        }
        return this;
    }

    public final void e(View view, r rVar) {
        if (rVar != null) {
            view.animate().setListener(new a(this, rVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public q f(s sVar) {
        View view = this.f2942a.get();
        if (view != null) {
            view.animate().setUpdateListener(sVar != null ? new b(this, sVar, view) : null);
        }
        return this;
    }

    public q g(float f5) {
        View view = this.f2942a.get();
        if (view != null) {
            view.animate().translationY(f5);
        }
        return this;
    }
}
