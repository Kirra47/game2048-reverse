package y2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f4538a;

    public j(com.google.android.material.textfield.b bVar) {
        this.f4538a = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        com.google.android.material.textfield.b bVar = this.f4538a;
        bVar.c.setChecked(bVar.f2174j);
        this.f4538a.f2178p.start();
    }
}
