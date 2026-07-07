package w2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f4209b;

    public d(BaseTransientBottomBar baseTransientBottomBar, int i3) {
        this.f4209b = baseTransientBottomBar;
        this.f4208a = i3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f4209b.d(this.f4208a);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) this.f4209b.f2053d;
        snackbarContentLayout.f2075f.setAlpha(1.0f);
        long j3 = 180;
        long j5 = 0;
        snackbarContentLayout.f2075f.animate().alpha(0.0f).setDuration(j3).setStartDelay(j5).start();
        if (snackbarContentLayout.g.getVisibility() == 0) {
            snackbarContentLayout.g.setAlpha(1.0f);
            snackbarContentLayout.g.animate().alpha(0.0f).setDuration(j3).setStartDelay(j5).start();
        }
    }
}
