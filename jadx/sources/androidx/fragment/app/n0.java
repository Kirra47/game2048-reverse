package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class n0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f1033f;
    public final /* synthetic */ m g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f1034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n.a f1035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f1036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ r0 f1037k;
    public final /* synthetic */ Rect l;

    public n0(m mVar, m mVar2, boolean z4, n.a aVar, View view, r0 r0Var, Rect rect) {
        this.f1033f = mVar;
        this.g = mVar2;
        this.f1034h = z4;
        this.f1035i = aVar;
        this.f1036j = view;
        this.f1037k = r0Var;
        this.l = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        p0.c(this.f1033f, this.g, this.f1034h, this.f1035i, false);
        View view = this.f1036j;
        if (view != null) {
            this.f1037k.j(view, this.l);
        }
    }
}
