package p;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3545b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3546d;

    public c(int i3) {
        if (i3 == 1) {
            this.f3544a = new e(10, 1);
            this.f3545b = new n.g();
            this.c = new ArrayList();
            this.f3546d = new HashSet();
            return;
        }
        if (i3 != 2) {
            this.f3544a = new e(256, 0);
            this.f3545b = new e(256, 0);
            this.c = new e(256, 0);
            this.f3546d = new h[32];
            return;
        }
        this.f3544a = new n.a();
        this.f3545b = new SparseArray();
        this.c = new n.d();
        this.f3546d = new n.a();
    }

    public void a(Object obj) {
        if (((n.g) this.f3545b).e(obj) >= 0) {
            return;
        }
        ((n.g) this.f3545b).put(obj, null);
    }

    public void b(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((n.g) this.f3545b).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                b(arrayList2.get(i3), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public ArrayList c() {
        ArrayList arrayList = (ArrayList) ((f0.c) this.f3544a).b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        ((f0.c) this.f3544a).a(arrayList);
    }
}
