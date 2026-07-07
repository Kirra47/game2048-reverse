package p;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3531b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3532d;

    public c(int i3) {
        if (i3 == 1) {
            this.f3530a = new e(10, 1);
            this.f3531b = new n.g();
            this.c = new ArrayList();
            this.f3532d = new HashSet();
            return;
        }
        if (i3 != 2) {
            this.f3530a = new e(256, 0);
            this.f3531b = new e(256, 0);
            this.c = new e(256, 0);
            this.f3532d = new h[32];
            return;
        }
        this.f3530a = new n.a();
        this.f3531b = new SparseArray();
        this.c = new n.d();
        this.f3532d = new n.a();
    }

    public void a(Object obj) {
        if (((n.g) this.f3531b).e(obj) >= 0) {
            return;
        }
        ((n.g) this.f3531b).put(obj, null);
    }

    public void b(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((n.g) this.f3531b).getOrDefault(obj, null);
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
        ArrayList arrayList = (ArrayList) ((f0.c) this.f3530a).b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        ((f0.c) this.f3530a).a(arrayList);
    }
}
