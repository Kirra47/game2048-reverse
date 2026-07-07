package d1;

import android.util.Log;
import androidx.appcompat.widget.y;
import d1.a;
import d1.h;
import d1.o;
import f1.a;
import f1.i;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import y1.a;

/* JADX INFO: loaded from: classes.dex */
public class k implements m, i.a, o.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f2487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s.d f2488b;
    public final f1.i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f2490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f2491f;
    public final d1.a g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h.d f2492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f0.c<h<?>> f2493b = y1.a.a(150, new C0029a());
        public int c;

        /* JADX INFO: renamed from: d1.k$a$a, reason: collision with other inner class name */
        public class C0029a implements a.b<h<?>> {
            public C0029a() {
            }

            @Override // y1.a.b
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.f2492a, aVar.f2493b);
            }
        }

        public a(h.d dVar) {
            this.f2492a = dVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g1.a f2495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g1.a f2496b;
        public final g1.a c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g1.a f2497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final m f2498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final f0.c<l<?>> f2499f = y1.a.a(150, new a());

        public class a implements a.b<l<?>> {
            public a() {
            }

            @Override // y1.a.b
            public l<?> a() {
                b bVar = b.this;
                return new l<>(bVar.f2495a, bVar.f2496b, bVar.c, bVar.f2497d, bVar.f2498e, bVar.f2499f);
            }
        }

        public b(g1.a aVar, g1.a aVar2, g1.a aVar3, g1.a aVar4, m mVar) {
            this.f2495a = aVar;
            this.f2496b = aVar2;
            this.c = aVar3;
            this.f2497d = aVar4;
            this.f2498e = mVar;
        }
    }

    public static class c implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0040a f2501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile f1.a f2502b;

        public c(a.InterfaceC0040a interfaceC0040a) {
            this.f2501a = interfaceC0040a;
        }

        public f1.a a() {
            if (this.f2502b == null) {
                synchronized (this) {
                    if (this.f2502b == null) {
                        f1.d dVar = (f1.d) this.f2501a;
                        f1.f fVar = (f1.f) dVar.f2836b;
                        File cacheDir = fVar.f2841a.getCacheDir();
                        f1.e eVar = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else if (fVar.f2842b != null) {
                            cacheDir = new File(cacheDir, fVar.f2842b);
                        }
                        if (cacheDir != null && (cacheDir.mkdirs() || (cacheDir.exists() && cacheDir.isDirectory()))) {
                            eVar = new f1.e(cacheDir, dVar.f2835a);
                        }
                        this.f2502b = eVar;
                    }
                    if (this.f2502b == null) {
                        this.f2502b = new f1.b();
                    }
                }
            }
            return this.f2502b;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<?> f2503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t1.e f2504b;

        public d(t1.e eVar, l<?> lVar) {
            this.f2504b = eVar;
            this.f2503a = lVar;
        }
    }

    public k(f1.i iVar, a.InterfaceC0040a interfaceC0040a, g1.a aVar, g1.a aVar2, g1.a aVar3, g1.a aVar4, boolean z4) {
        this.c = iVar;
        c cVar = new c(interfaceC0040a);
        d1.a aVar5 = new d1.a(z4);
        this.g = aVar5;
        aVar5.f2429d = this;
        this.f2488b = new s.d();
        this.f2487a = new y(1);
        this.f2489d = new b(aVar, aVar2, aVar3, aVar4, this);
        this.f2491f = new a(cVar);
        this.f2490e = new w();
        ((f1.h) iVar).f2843d = this;
    }

    public static void a(String str, long j3, a1.h hVar) {
        StringBuilder sbA = p.g.a(str, " in ");
        sbA.append(x1.d.a(j3));
        sbA.append("ms, key: ");
        sbA.append(hVar);
        Log.v("Engine", sbA.toString());
    }

    public void b(l<?> lVar, a1.h hVar) {
        x1.h.a();
        y yVar = this.f2487a;
        Objects.requireNonNull(yVar);
        Map mapA = yVar.a(lVar.f2515s);
        if (lVar.equals(mapA.get(hVar))) {
            mapA.remove(hVar);
        }
    }

    public void c(l<?> lVar, a1.h hVar, o<?> oVar) {
        x1.h.a();
        if (oVar != null) {
            oVar.f2530i = hVar;
            oVar.f2529h = this;
            if (oVar.f2528f) {
                this.g.a(hVar, oVar);
            }
        }
        y yVar = this.f2487a;
        Objects.requireNonNull(yVar);
        Map mapA = yVar.a(lVar.f2515s);
        if (lVar.equals(mapA.get(hVar))) {
            mapA.remove(hVar);
        }
    }

    public void d(a1.h hVar, o<?> oVar) {
        x1.h.a();
        a.b bVarRemove = this.g.c.remove(hVar);
        if (bVarRemove != null) {
            bVarRemove.c = null;
            bVarRemove.clear();
        }
        if (oVar.f2528f) {
            ((f1.h) this.c).d(hVar, oVar);
        } else {
            this.f2490e.a(oVar);
        }
    }
}
