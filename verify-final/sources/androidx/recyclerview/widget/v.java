package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.b;

/* JADX INFO: loaded from: classes.dex */
public class v implements b.InterfaceC0010b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1477a;

    public v(RecyclerView recyclerView) {
        this.f1477a = recyclerView;
    }

    public View a(int i3) {
        return this.f1477a.getChildAt(i3);
    }

    public int b() {
        return this.f1477a.getChildCount();
    }

    public void c(int i3) {
        View childAt = this.f1477a.getChildAt(i3);
        if (childAt != null) {
            this.f1477a.p(childAt);
            childAt.clearAnimation();
        }
        this.f1477a.removeViewAt(i3);
    }
}
