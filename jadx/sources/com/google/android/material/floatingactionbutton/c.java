package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.f f2018b;
    public final /* synthetic */ d c;

    public c(d dVar, boolean z4, d.f fVar) {
        this.c = dVar;
        this.f2017a = z4;
        this.f2018b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d dVar = this.c;
        dVar.o = 0;
        dVar.f2029j = null;
        d.f fVar = this.f2018b;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f2012a.b(aVar.f2013b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.c.f2036s.b(0, this.f2017a);
        d dVar = this.c;
        dVar.o = 2;
        dVar.f2029j = animator;
    }
}
