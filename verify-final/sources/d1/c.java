package d1;

import b1.c;
import d1.f;
import h1.m;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c implements f, c.a<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<a1.h> f2449f;
    public final g<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f.a f2450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a1.h f2452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<h1.m<File, ?>> f2453k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile m.a<?> f2454m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public File f2455n;

    public c(g<?> gVar, f.a aVar) {
        List<a1.h> listA = gVar.a();
        this.f2451i = -1;
        this.f2449f = listA;
        this.g = gVar;
        this.f2450h = aVar;
    }

    public c(List<a1.h> list, g<?> gVar, f.a aVar) {
        this.f2451i = -1;
        this.f2449f = list;
        this.g = gVar;
        this.f2450h = aVar;
    }

    @Override // d1.f
    public boolean a() {
        while (true) {
            List<h1.m<File, ?>> list = this.f2453k;
            if (list != null) {
                if (this.l < list.size()) {
                    this.f2454m = null;
                    boolean z4 = false;
                    while (!z4) {
                        if (!(this.l < this.f2453k.size())) {
                            break;
                        }
                        List<h1.m<File, ?>> list2 = this.f2453k;
                        int i3 = this.l;
                        this.l = i3 + 1;
                        h1.m<File, ?> mVar = list2.get(i3);
                        File file = this.f2455n;
                        g<?> gVar = this.g;
                        this.f2454m = mVar.a(file, gVar.f2462e, gVar.f2463f, gVar.f2465i);
                        if (this.f2454m != null && this.g.g(this.f2454m.c.a())) {
                            this.f2454m.c.c(this.g.o, this);
                            z4 = true;
                        }
                    }
                    return z4;
                }
            }
            int i5 = this.f2451i + 1;
            this.f2451i = i5;
            if (i5 >= this.f2449f.size()) {
                return false;
            }
            a1.h hVar = this.f2449f.get(this.f2451i);
            g<?> gVar2 = this.g;
            File fileA = gVar2.b().a(new d(hVar, gVar2.f2469n));
            this.f2455n = fileA;
            if (fileA != null) {
                this.f2452j = hVar;
                this.f2453k = this.g.c.f4259b.f(fileA);
                this.l = 0;
            }
        }
    }

    @Override // d1.f
    public void cancel() {
        m.a<?> aVar = this.f2454m;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // b1.c.a
    public void e(Exception exc) {
        this.f2450h.c(this.f2452j, exc, this.f2454m.c, a1.a.DATA_DISK_CACHE);
    }

    @Override // b1.c.a
    public void f(Object obj) {
        this.f2450h.d(this.f2452j, obj, this.f2454m.c, a1.a.DATA_DISK_CACHE, this.f2452j);
    }
}
