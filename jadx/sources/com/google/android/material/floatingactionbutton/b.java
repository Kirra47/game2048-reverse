package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: classes.dex */
public class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2015b;
    public final /* synthetic */ d.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f2016d;

    public b(d dVar, boolean z4, d.f fVar) {
        this.f2016d = dVar;
        this.f2015b = z4;
        this.c = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f2014a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d dVar = this.f2016d;
        dVar.o = 0;
        dVar.f2029j = null;
        if (this.f2014a) {
            return;
        }
        FloatingActionButton floatingActionButton = dVar.f2036s;
        boolean z4 = this.f2015b;
        floatingActionButton.b(z4 ? 8 : 4, z4);
        d.f fVar = this.c;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f2012a.a(aVar.f2013b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f2016d.f2036s.b(0, this.f2015b);
        d dVar = this.f2016d;
        dVar.o = 1;
        dVar.f2029j = animator;
        this.f2014a = false;
    }
}
