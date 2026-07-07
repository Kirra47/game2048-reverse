package androidx.fragment.app;

import androidx.fragment.app.y0;

/* JADX INFO: loaded from: classes.dex */
public class x0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0.a f1103f;
    public final /* synthetic */ y0 g;

    public x0(y0 y0Var, y0.a aVar) {
        this.g = y0Var;
        this.f1103f = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.g.f1107b.remove(this.f1103f);
        this.g.c.remove(this.f1103f);
    }
}
