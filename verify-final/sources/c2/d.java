package c2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f1736b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f1737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f1738e;

    public d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i3, boolean z4) {
        this.f1738e = bottomAppBar;
        this.f1736b = actionMenuView;
        this.c = i3;
        this.f1737d = z4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f1735a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f1735a) {
            return;
        }
        BottomAppBar bottomAppBar = this.f1738e;
        int i3 = bottomAppBar.f1813b0;
        boolean z4 = i3 != 0;
        if (i3 != 0) {
            bottomAppBar.f1813b0 = 0;
            bottomAppBar.getMenu().clear();
            bottomAppBar.n(i3);
        }
        BottomAppBar bottomAppBar2 = this.f1738e;
        ActionMenuView actionMenuView = this.f1736b;
        int i5 = this.c;
        boolean z5 = this.f1737d;
        Objects.requireNonNull(bottomAppBar2);
        e eVar = new e(bottomAppBar2, actionMenuView, i5, z5);
        if (z4) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }
}
