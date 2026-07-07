package b3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.magicalstory.game2048.HealthSignInStarAnimView;

/* JADX INFO: loaded from: classes.dex */
public class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f1578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HealthSignInStarAnimView f1579b;

    public g(HealthSignInStarAnimView healthSignInStarAnimView, View view) {
        this.f1579b = healthSignInStarAnimView;
        this.f1578a = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.f1579b.removeView(this.f1578a);
    }
}
