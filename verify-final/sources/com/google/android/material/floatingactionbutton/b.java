package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: classes.dex */
public class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2029b;
    public final /* synthetic */ d.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f2030d;

    public b(d dVar, boolean z4, d.f fVar) {
        this.f2030d = dVar;
        this.f2029b = z4;
        this.c = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f2028a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d dVar = this.f2030d;
        dVar.o = 0;
        dVar.f2043j = null;
        if (this.f2028a) {
            return;
        }
        FloatingActionButton floatingActionButton = dVar.f2050s;
        boolean z4 = this.f2029b;
        floatingActionButton.b(z4 ? 8 : 4, z4);
        d.f fVar = this.c;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f2026a.a(aVar.f2027b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f2030d.f2050s.b(0, this.f2029b);
        d dVar = this.f2030d;
        dVar.o = 1;
        dVar.f2043j = animator;
        this.f2028a = false;
    }
}
