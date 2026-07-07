package androidx.fragment.app;

import androidx.fragment.app.c;

/* JADX INFO: loaded from: classes.dex */
public class k implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c.d f975f;

    public k(c cVar, c.d dVar) {
        this.f975f = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f975f.a();
    }
}
