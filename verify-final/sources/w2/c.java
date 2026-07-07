package w2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f4221a;

    public c(BaseTransientBottomBar baseTransientBottomBar) {
        this.f4221a = baseTransientBottomBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f4221a.e();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) this.f4221a.f2067d;
        snackbarContentLayout.f2089f.setAlpha(0.0f);
        long j3 = 180;
        long j5 = 70;
        snackbarContentLayout.f2089f.animate().alpha(1.0f).setDuration(j3).setStartDelay(j5).start();
        if (snackbarContentLayout.g.getVisibility() == 0) {
            snackbarContentLayout.g.setAlpha(0.0f);
            snackbarContentLayout.g.animate().alpha(1.0f).setDuration(j3).setStartDelay(j5).start();
        }
    }
}
