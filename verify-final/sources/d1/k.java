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
    public final y f2501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s.d f2502b;
    public final f1.i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f2504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f2505f;
    public final d1.a g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h.d f2506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f0.c<h<?>> f2507b = y1.a.a(150, new C0029a());
        public int c;

        /* JADX INFO: renamed from: d1.k$a$a, reason: collision with other inner class name */
        public class C0029a implements a.b<h<?>> {
            public C0029a() {
            }

            @Override // y1.a.b
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.f2506a, aVar.f2507b);
            }
        }

        public a(h.d dVar) {
            this.f2506a = dVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g1.a f2509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g1.a f2510b;
        public final g1.a c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g1.a f2511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final m f2512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final f0.c<l<?>> f2513f = y1.a.a(150, new a());

        public class a implements a.b<l<?>> {
            public a() {
            }

            @Override // y1.a.b
            public l<?> a() {
                b bVar = b.this;
                return new l<>(bVar.f2509a, bVar.f2510b, bVar.c, bVar.f2511d, bVar.f2512e, bVar.f2513f);
            }
        }

        public b(g1.a aVar, g1.a aVar2, g1.a aVar3, g1.a aVar4, m mVar) {
            this.f2509a = aVar;
            this.f2510b = aVar2;
            this.c = aVar3;
            this.f2511d = aVar4;
            this.f2512e = mVar;
        }
    }

    public static class c implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0040a f2515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile f1.a f2516b;

        public c(a.InterfaceC0040a interfaceC0040a) {
            this.f2515a = interfaceC0040a;
        }

        public f1.a a() {
            if (this.f2516b == null) {
                synchronized (this) {
                    if (this.f2516b == null) {
                        f1.d dVar = (f1.d) this.f2515a;
                        f1.f fVar = (f1.f) dVar.f2850b;
                        File cacheDir = fVar.f2855a.getCacheDir();
                        f1.e eVar = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else if (fVar.f2856b != null) {
                            cacheDir = new File(cacheDir, fVar.f2856b);
                        }
                        if (cacheDir != null && (cacheDir.mkdirs() || (cacheDir.exists() && cacheDir.isDirectory()))) {
                            eVar = new f1.e(cacheDir, dVar.f2849a);
                        }
                        this.f2516b = eVar;
                    }
                    if (this.f2516b == null) {
                        this.f2516b = new f1.b();
                    }
                }
            }
            return this.f2516b;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<?> f2517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t1.e f2518b;

        public d(t1.e eVar, l<?> lVar) {
            this.f2518b = eVar;
            this.f2517a = lVar;
        }
    }

    public k(f1.i iVar, a.InterfaceC0040a interfaceC0040a, g1.a aVar, g1.a aVar2, g1.a aVar3, g1.a aVar4, boolean z4) {
        this.c = iVar;
        c cVar = new c(interfaceC0040a);
        d1.a aVar5 = new d1.a(z4);
        this.g = aVar5;
        aVar5.f2443d = this;
        this.f2502b = new s.d();
        this.f2501a = new y(1);
        this.f2503d = new b(aVar, aVar2, aVar3, aVar4, this);
        this.f2505f = new a(cVar);
        this.f2504e = new w();
        ((f1.h) iVar).f2857d = this;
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
        y yVar = this.f2501a;
        Objects.requireNonNull(yVar);
        Map mapA = yVar.a(lVar.f2529s);
        if (lVar.equals(mapA.get(hVar))) {
            mapA.remove(hVar);
        }
    }

    public void c(l<?> lVar, a1.h hVar, o<?> oVar) {
        x1.h.a();
        if (oVar != null) {
            oVar.f2544i = hVar;
            oVar.f2543h = this;
            if (oVar.f2542f) {
                this.g.a(hVar, oVar);
            }
        }
        y yVar = this.f2501a;
        Objects.requireNonNull(yVar);
        Map mapA = yVar.a(lVar.f2529s);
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
        if (oVar.f2542f) {
            ((f1.h) this.c).d(hVar, oVar);
        } else {
            this.f2504e.a(oVar);
        }
    }
}
