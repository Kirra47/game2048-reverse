package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import j2.d;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f2245a;

    public c(FabTransformationBehavior fabTransformationBehavior, d dVar) {
        this.f2245a = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d.e revealInfo = this.f2245a.getRevealInfo();
        revealInfo.c = Float.MAX_VALUE;
        this.f2245a.setRevealInfo(revealInfo);
    }
}
