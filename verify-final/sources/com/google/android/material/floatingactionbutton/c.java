package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.f f2032b;
    public final /* synthetic */ d c;

    public c(d dVar, boolean z4, d.f fVar) {
        this.c = dVar;
        this.f2031a = z4;
        this.f2032b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d dVar = this.c;
        dVar.o = 0;
        dVar.f2043j = null;
        d.f fVar = this.f2032b;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f2026a.b(aVar.f2027b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.c.f2050s.b(0, this.f2031a);
        d dVar = this.c;
        dVar.o = 2;
        dVar.f2043j = animator;
    }
}
