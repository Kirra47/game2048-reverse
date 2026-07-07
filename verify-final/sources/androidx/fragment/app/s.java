package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.fragment.app.m;
import androidx.fragment.app.p0;

/* JADX INFO: loaded from: classes.dex */
public class s extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1080b;
    public final /* synthetic */ m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0.a f1081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0.a f1082e;

    public s(ViewGroup viewGroup, View view, m mVar, p0.a aVar, c0.a aVar2) {
        this.f1079a = viewGroup;
        this.f1080b = view;
        this.c = mVar;
        this.f1081d = aVar;
        this.f1082e = aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1079a.endViewTransition(this.f1080b);
        m mVar = this.c;
        m.b bVar = mVar.M;
        Animator animator2 = bVar == null ? null : bVar.f1014b;
        mVar.a0(null);
        if (animator2 == null || this.f1079a.indexOfChild(this.f1080b) >= 0) {
            return;
        }
        ((a0.d) this.f1081d).a(this.c, this.f1082e);
    }
}
