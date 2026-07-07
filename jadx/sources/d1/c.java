package d1;

import b1.c;
import d1.f;
import h1.m;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c implements f, c.a<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<a1.h> f2435f;
    public final g<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f.a f2436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a1.h f2438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<h1.m<File, ?>> f2439k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile m.a<?> f2440m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public File f2441n;

    public c(g<?> gVar, f.a aVar) {
        List<a1.h> listA = gVar.a();
        this.f2437i = -1;
        this.f2435f = listA;
        this.g = gVar;
        this.f2436h = aVar;
    }

    public c(List<a1.h> list, g<?> gVar, f.a aVar) {
        this.f2437i = -1;
        this.f2435f = list;
        this.g = gVar;
        this.f2436h = aVar;
    }

    @Override // d1.f
    public boolean a() {
        while (true) {
            List<h1.m<File, ?>> list = this.f2439k;
            if (list != null) {
                if (this.l < list.size()) {
                    this.f2440m = null;
                    boolean z4 = false;
                    while (!z4) {
                        if (!(this.l < this.f2439k.size())) {
                            break;
                        }
                        List<h1.m<File, ?>> list2 = this.f2439k;
                        int i3 = this.l;
                        this.l = i3 + 1;
                        h1.m<File, ?> mVar = list2.get(i3);
                        File file = this.f2441n;
                        g<?> gVar = this.g;
                        this.f2440m = mVar.a(file, gVar.f2448e, gVar.f2449f, gVar.f2451i);
                        if (this.f2440m != null && this.g.g(this.f2440m.c.a())) {
                            this.f2440m.c.c(this.g.o, this);
                            z4 = true;
                        }
                    }
                    return z4;
                }
            }
            int i5 = this.f2437i + 1;
            this.f2437i = i5;
            if (i5 >= this.f2435f.size()) {
                return false;
            }
            a1.h hVar = this.f2435f.get(this.f2437i);
            g<?> gVar2 = this.g;
            File fileA = gVar2.b().a(new d(hVar, gVar2.f2455n));
            this.f2441n = fileA;
            if (fileA != null) {
                this.f2438j = hVar;
                this.f2439k = this.g.c.f4245b.f(fileA);
                this.l = 0;
            }
        }
    }

    @Override // d1.f
    public void cancel() {
        m.a<?> aVar = this.f2440m;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // b1.c.a
    public void e(Exception exc) {
        this.f2436h.c(this.f2438j, exc, this.f2440m.c, a1.a.DATA_DISK_CACHE);
    }

    @Override // b1.c.a
    public void f(Object obj) {
        this.f2436h.d(this.f2438j, obj, this.f2440m.c, a1.a.DATA_DISK_CACHE, this.f2438j);
    }
}
