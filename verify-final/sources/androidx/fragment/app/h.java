package androidx.fragment.app;

import androidx.fragment.app.y0;

/* JADX INFO: loaded from: classes.dex */
public class h implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0.b f948f;
    public final /* synthetic */ y0.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n.a f950i;

    public h(c cVar, y0.b bVar, y0.b bVar2, boolean z4, n.a aVar) {
        this.f948f = bVar;
        this.g = bVar2;
        this.f949h = z4;
        this.f950i = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        p0.c(this.f948f.c, this.g.c, this.f949h, this.f950i, false);
    }
}
