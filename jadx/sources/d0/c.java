package d0;

import android.os.Handler;
import d0.j;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v2.e f2395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2396b;

    public c(v2.e eVar, Handler handler) {
        this.f2395a = eVar;
        this.f2396b = handler;
    }

    public void a(j.a aVar) {
        int i3 = aVar.f2414b;
        if (!(i3 == 0)) {
            this.f2396b.post(new b(this, this.f2395a, i3));
        } else {
            this.f2396b.post(new a(this, this.f2395a, aVar.f2413a));
        }
    }
}
