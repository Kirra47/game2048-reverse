package k1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class a implements a1.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3305a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3306b;
    public final Object c;

    public a(Resources resources, a1.k kVar) {
        this.c = resources;
        this.f3306b = kVar;
    }

    @Override // a1.k
    public d1.t a(Object obj, int i3, int i5, a1.j jVar) {
        switch (this.f3305a) {
            case 0:
                return c.f((Resources) this.c, ((a1.k) this.f3306b).a(obj, i3, i5, jVar));
            default:
                d1.t tVarC = ((m1.d) this.f3306b).c((Uri) obj);
                if (tVarC == null) {
                    return null;
                }
                return k.a((e1.d) this.c, (Drawable) ((m1.b) tVarC).c(), i3, i5);
        }
    }

    @Override // a1.k
    public boolean b(Object obj, a1.j jVar) {
        switch (this.f3305a) {
            case 0:
                return ((a1.k) this.f3306b).b(obj, jVar);
            default:
                return "android.resource".equals(((Uri) obj).getScheme());
        }
    }

    public a(m1.d dVar, e1.d dVar2) {
        this.f3306b = dVar;
        this.c = dVar2;
    }
}
