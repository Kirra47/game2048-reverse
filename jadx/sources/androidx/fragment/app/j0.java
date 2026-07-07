package androidx.fragment.app;

import androidx.fragment.app.a0;
import androidx.fragment.app.p0;

/* JADX INFO: loaded from: classes.dex */
public class j0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0.a f973f;
    public final /* synthetic */ m g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c0.a f974h;

    public j0(p0.a aVar, m mVar, c0.a aVar2) {
        this.f973f = aVar;
        this.g = mVar;
        this.f974h = aVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((a0.d) this.f973f).a(this.g, this.f974h);
    }
}
