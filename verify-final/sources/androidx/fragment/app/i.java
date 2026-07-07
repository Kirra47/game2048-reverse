package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class i implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f953f;
    public final /* synthetic */ View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Rect f954h;

    public i(c cVar, r0 r0Var, View view, Rect rect) {
        this.f953f = r0Var;
        this.g = view;
        this.f954h = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f953f.j(this.g, this.f954h);
    }
}
