package y2;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.a f4533a;

    public c(com.google.android.material.textfield.a aVar) {
        this.f4533a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4533a.c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
