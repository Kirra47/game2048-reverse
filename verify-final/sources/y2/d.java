package y2;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.a f4534a;

    public d(com.google.android.material.textfield.a aVar) {
        this.f4534a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f4534a.c.setScaleX(fFloatValue);
        this.f4534a.c.setScaleY(fFloatValue);
    }
}
