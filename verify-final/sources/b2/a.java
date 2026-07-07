package b2;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.AppBarLayout;
import v2.f;

/* JADX INFO: loaded from: classes.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f1549a;

    public a(AppBarLayout appBarLayout, f fVar) {
        this.f1549a = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f1549a.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
