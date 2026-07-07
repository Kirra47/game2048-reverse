package q1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<t1.a> f3674a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<t1.a> f3675b = new ArrayList();
    public boolean c;

    public final boolean a(t1.a aVar, boolean z4) {
        boolean z5 = true;
        if (aVar == null) {
            return true;
        }
        boolean zRemove = this.f3674a.remove(aVar);
        if (!this.f3675b.remove(aVar) && !zRemove) {
            z5 = false;
        }
        if (z5) {
            aVar.clear();
            if (z4) {
                aVar.a();
            }
        }
        return z5;
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f3674a.size() + ", isPaused=" + this.c + "}";
    }
}
