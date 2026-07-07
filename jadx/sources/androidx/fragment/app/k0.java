package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class k0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f976f;

    public k0(ArrayList arrayList) {
        this.f976f = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        p0.o(this.f976f, 4);
    }
}
