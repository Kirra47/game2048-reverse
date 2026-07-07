package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.z f1392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1393b;
    public final /* synthetic */ View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f1396f;

    public h(k kVar, RecyclerView.z zVar, int i3, View view, int i5, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1396f = kVar;
        this.f1392a = zVar;
        this.f1393b = i3;
        this.c = view;
        this.f1394d = i5;
        this.f1395e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (this.f1393b != 0) {
            this.c.setTranslationX(0.0f);
        }
        if (this.f1394d != 0) {
            this.c.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1395e.setListener(null);
        this.f1396f.c(this.f1392a);
        this.f1396f.f1410p.remove(this.f1392a);
        this.f1396f.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        Objects.requireNonNull(this.f1396f);
    }
}
