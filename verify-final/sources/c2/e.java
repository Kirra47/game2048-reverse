package c2;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f1739f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f1740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f1741i;

    public e(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i3, boolean z4) {
        this.f1741i = bottomAppBar;
        this.f1739f = actionMenuView;
        this.g = i3;
        this.f1740h = z4;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1739f.setTranslationX(this.f1741i.z(r0, this.g, this.f1740h));
    }
}
