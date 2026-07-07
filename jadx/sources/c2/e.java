package c2;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f1725f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f1726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f1727i;

    public e(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i3, boolean z4) {
        this.f1727i = bottomAppBar;
        this.f1725f = actionMenuView;
        this.g = i3;
        this.f1726h = z4;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1725f.setTranslationX(this.f1727i.z(r0, this.g, this.f1726h));
    }
}
