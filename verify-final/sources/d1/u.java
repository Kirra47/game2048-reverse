package d1;

import androidx.appcompat.widget.y;
import b1.c;
import d1.f;
import h1.m;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class u implements f, c.a<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f.a f2559f;
    public final g<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2561i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a1.h f2562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<h1.m<File, ?>> f2563k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile m.a<?> f2564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public File f2565n;
    public v o;

    public u(g<?> gVar, f.a aVar) {
        this.g = gVar;
        this.f2559f = aVar;
    }

    @Override // d1.f
    public boolean a() {
        List list;
        List<Class<?>> listC;
        List<a1.h> listA = this.g.a();
        if (listA.isEmpty()) {
            return false;
        }
        g<?> gVar = this.g;
        x0.g gVar2 = gVar.c.f4259b;
        Class<?> cls = gVar.f2461d.getClass();
        Class<?> cls2 = gVar.g;
        Class<?> cls3 = gVar.f2467k;
        y yVar = gVar2.f4272h;
        x1.g gVar3 = (x1.g) ((AtomicReference) yVar.f635f).getAndSet(null);
        if (gVar3 == null) {
            gVar3 = new x1.g(cls, cls2);
        } else {
            gVar3.f4308a = cls;
            gVar3.f4309b = cls2;
            gVar3.c = null;
        }
        synchronized (((n.a) yVar.g)) {
            list = (List) ((n.a) yVar.g).getOrDefault(gVar3, null);
        }
        ((AtomicReference) yVar.f635f).set(gVar3);
        List list2 = list;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            h1.o oVar = gVar2.f4267a;
            synchronized (oVar) {
                listC = oVar.f3118a.c(cls);
            }
            Iterator it = ((ArrayList) listC).iterator();
            while (it.hasNext()) {
                for (Class cls4 : (ArrayList) gVar2.c.b((Class) it.next(), cls2)) {
                    if (!((ArrayList) gVar2.f4271f.a(cls4, cls3)).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            y yVar2 = gVar2.f4272h;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (((n.a) yVar2.g)) {
                ((n.a) yVar2.g).put(new x1.g(cls, cls2), listUnmodifiableList);
            }
            list2 = arrayList;
        }
        while (true) {
            List<h1.m<File, ?>> list3 = this.f2563k;
            if (list3 != null) {
                if (this.l < list3.size()) {
                    this.f2564m = null;
                    boolean z4 = false;
                    while (!z4) {
                        if (!(this.l < this.f2563k.size())) {
                            break;
                        }
                        List<h1.m<File, ?>> list4 = this.f2563k;
                        int i3 = this.l;
                        this.l = i3 + 1;
                        h1.m<File, ?> mVar = list4.get(i3);
                        File file = this.f2565n;
                        g<?> gVar4 = this.g;
                        this.f2564m = mVar.a(file, gVar4.f2462e, gVar4.f2463f, gVar4.f2465i);
                        if (this.f2564m != null && this.g.g(this.f2564m.c.a())) {
                            this.f2564m.c.c(this.g.o, this);
                            z4 = true;
                        }
                    }
                    return z4;
                }
            }
            int i5 = this.f2561i + 1;
            this.f2561i = i5;
            if (i5 >= list2.size()) {
                int i6 = this.f2560h + 1;
                this.f2560h = i6;
                if (i6 >= listA.size()) {
                    return false;
                }
                this.f2561i = 0;
            }
            a1.h hVar = listA.get(this.f2560h);
            Class cls5 = (Class) list2.get(this.f2561i);
            a1.m<Z> mVarF = this.g.f(cls5);
            g<?> gVar5 = this.g;
            this.o = new v(gVar5.c.f4258a, hVar, gVar5.f2469n, gVar5.f2462e, gVar5.f2463f, mVarF, cls5, gVar5.f2465i);
            File fileA = gVar5.b().a(this.o);
            this.f2565n = fileA;
            if (fileA != null) {
                this.f2562j = hVar;
                this.f2563k = this.g.c.f4259b.f(fileA);
                this.l = 0;
            }
        }
    }

    @Override // d1.f
    public void cancel() {
        m.a<?> aVar = this.f2564m;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // b1.c.a
    public void e(Exception exc) {
        this.f2559f.c(this.o, exc, this.f2564m.c, a1.a.RESOURCE_DISK_CACHE);
    }

    @Override // b1.c.a
    public void f(Object obj) {
        this.f2559f.d(this.f2562j, obj, this.f2564m.c, a1.a.RESOURCE_DISK_CACHE, this.o);
    }
}
