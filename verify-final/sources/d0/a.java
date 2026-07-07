package d0;

import android.graphics.Typeface;
import y.e;
import z.d;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2.e f2407f;
    public final /* synthetic */ Typeface g;

    public a(c cVar, v2.e eVar, Typeface typeface) {
        this.f2407f = eVar;
        this.g = typeface;
    }

    @Override // java.lang.Runnable
    public void run() {
        v2.e eVar = this.f2407f;
        Typeface typeface = this.g;
        e.a aVar = ((d.a) eVar).T;
        if (aVar != null) {
            aVar.e(typeface);
        }
    }
}
