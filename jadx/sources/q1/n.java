package q1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<u1.f<?>> f3680a = Collections.newSetFromMap(new WeakHashMap());

    @Override // q1.g
    public void f() {
        Iterator it = ((ArrayList) x1.h.e(this.f3680a)).iterator();
        while (it.hasNext()) {
            ((u1.f) it.next()).f();
        }
    }

    @Override // q1.g
    public void j() {
        Iterator it = ((ArrayList) x1.h.e(this.f3680a)).iterator();
        while (it.hasNext()) {
            ((u1.f) it.next()).j();
        }
    }

    @Override // q1.g
    public void k() {
        Iterator it = ((ArrayList) x1.h.e(this.f3680a)).iterator();
        while (it.hasNext()) {
            ((u1.f) it.next()).k();
        }
    }
}
