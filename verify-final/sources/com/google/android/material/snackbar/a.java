package com.google.android.material.snackbar;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f2092f;

    public a(BaseTransientBottomBar baseTransientBottomBar) {
        this.f2092f = baseTransientBottomBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseTransientBottomBar.i iVar = this.f2092f.c;
        if (iVar == null) {
            return;
        }
        if (iVar.getParent() != null) {
            this.f2092f.c.setVisibility(0);
        }
        if (this.f2092f.c.getAnimationMode() != 1) {
            BaseTransientBottomBar baseTransientBottomBar = this.f2092f;
            int iC = baseTransientBottomBar.c();
            baseTransientBottomBar.c.setTranslationY(iC);
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(iC, 0);
            valueAnimator.setInterpolator(a2.a.f39b);
            valueAnimator.setDuration(250L);
            valueAnimator.addListener(new w2.c(baseTransientBottomBar));
            valueAnimator.addUpdateListener(new d(baseTransientBottomBar, iC));
            valueAnimator.start();
            return;
        }
        BaseTransientBottomBar baseTransientBottomBar2 = this.f2092f;
        Objects.requireNonNull(baseTransientBottomBar2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(a2.a.f38a);
        valueAnimatorOfFloat.addUpdateListener(new b(baseTransientBottomBar2));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(a2.a.f40d);
        valueAnimatorOfFloat2.addUpdateListener(new c(baseTransientBottomBar2));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new w2.a(baseTransientBottomBar2));
        animatorSet.start();
    }
}
