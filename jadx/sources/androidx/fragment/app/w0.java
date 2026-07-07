package androidx.fragment.app;

import androidx.fragment.app.y0;

/* JADX INFO: loaded from: classes.dex */
public class w0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0.a f1099f;
    public final /* synthetic */ y0 g;

    public w0(y0 y0Var, y0.a aVar) {
        this.g = y0Var;
        this.f1099f = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.g.f1107b.contains(this.f1099f)) {
            y0.a aVar = this.f1099f;
            androidx.activity.result.a.a(aVar.f1111a, aVar.c.J);
        }
    }
}
