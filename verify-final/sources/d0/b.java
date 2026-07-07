package d0;

import y.e;
import z.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2.e f2408f;
    public final /* synthetic */ int g;

    public b(c cVar, v2.e eVar, int i3) {
        this.f2408f = eVar;
        this.g = i3;
    }

    @Override // java.lang.Runnable
    public void run() {
        v2.e eVar = this.f2408f;
        int i3 = this.g;
        e.a aVar = ((d.a) eVar).T;
        if (aVar != null) {
            aVar.d(i3);
        }
    }
}
