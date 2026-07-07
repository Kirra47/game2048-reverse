package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f972f;

    public j(c cVar, ArrayList arrayList) {
        this.f972f = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        p0.o(this.f972f, 4);
    }
}
