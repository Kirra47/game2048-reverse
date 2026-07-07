package q1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<g> f3670f = Collections.newSetFromMap(new WeakHashMap());
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3671h;

    public void a() {
        this.f3671h = true;
        Iterator it = ((ArrayList) x1.h.e(this.f3670f)).iterator();
        while (it.hasNext()) {
            ((g) it.next()).k();
        }
    }

    public void b() {
        this.g = true;
        Iterator it = ((ArrayList) x1.h.e(this.f3670f)).iterator();
        while (it.hasNext()) {
            ((g) it.next()).j();
        }
    }

    public void c() {
        this.g = false;
        Iterator it = ((ArrayList) x1.h.e(this.f3670f)).iterator();
        while (it.hasNext()) {
            ((g) it.next()).f();
        }
    }

    @Override // q1.f
    public void d(g gVar) {
        this.f3670f.add(gVar);
        if (this.f3671h) {
            gVar.k();
        } else if (this.g) {
            gVar.j();
        } else {
            gVar.f();
        }
    }

    @Override // q1.f
    public void e(g gVar) {
        this.f3670f.remove(gVar);
    }
}
