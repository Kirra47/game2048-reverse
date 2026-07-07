package com.google.android.material.snackbar;

import android.animation.ValueAnimator;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f2081a;

    public d(BaseTransientBottomBar baseTransientBottomBar, int i3) {
        this.f2081a = baseTransientBottomBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        Handler handler = BaseTransientBottomBar.f2049n;
        this.f2081a.c.setTranslationY(iIntValue);
    }
}
