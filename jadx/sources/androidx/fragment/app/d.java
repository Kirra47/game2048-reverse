package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.c;
import androidx.fragment.app.y0;

/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f919b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0.b f920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c.b f921e;

    public d(c cVar, ViewGroup viewGroup, View view, boolean z4, y0.b bVar, c.b bVar2) {
        this.f918a = viewGroup;
        this.f919b = view;
        this.c = z4;
        this.f920d = bVar;
        this.f921e = bVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f918a.endViewTransition(this.f919b);
        if (this.c) {
            androidx.activity.result.a.a(this.f920d.f1111a, this.f919b);
        }
        this.f921e.a();
    }
}
