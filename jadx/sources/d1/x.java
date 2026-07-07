package d1;

import android.os.SystemClock;
import android.util.Log;
import b1.c;
import d1.f;
import h1.m;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class x implements f, c.a<Object>, f.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g<?> f2561f;
    public final f.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2562h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f2563i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f2564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile m.a<?> f2565k;
    public d l;

    public x(g<?> gVar, f.a aVar) {
        this.f2561f = gVar;
        this.g = aVar;
    }

    @Override // d1.f
    public boolean a() {
        Object obj = this.f2564j;
        if (obj != null) {
            this.f2564j = null;
            int i3 = x1.d.f4290b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                a1.d<X> dVarE = this.f2561f.e(obj);
                e eVar = new e(dVarE, obj, this.f2561f.f2451i);
                a1.h hVar = this.f2565k.f3102a;
                g<?> gVar = this.f2561f;
                this.l = new d(hVar, gVar.f2455n);
                gVar.b().b(this.l, eVar);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.l + ", data: " + obj + ", encoder: " + dVarE + ", duration: " + x1.d.a(jElapsedRealtimeNanos));
                }
                this.f2565k.c.b();
                this.f2563i = new c(Collections.singletonList(this.f2565k.f3102a), this.f2561f, this);
            } catch (Throwable th) {
                this.f2565k.c.b();
                throw th;
            }
        }
        c cVar = this.f2563i;
        if (cVar != null && cVar.a()) {
            return true;
        }
        this.f2563i = null;
        this.f2565k = null;
        boolean z4 = false;
        while (!z4) {
            if (!(this.f2562h < this.f2561f.c().size())) {
                break;
            }
            List<m.a<?>> listC = this.f2561f.c();
            int i5 = this.f2562h;
            this.f2562h = i5 + 1;
            this.f2565k = listC.get(i5);
            if (this.f2565k != null && (this.f2561f.f2456p.c(this.f2565k.c.d()) || this.f2561f.g(this.f2565k.c.a()))) {
                this.f2565k.c.c(this.f2561f.o, this);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // d1.f.a
    public void b() {
        throw new UnsupportedOperationException();
    }

    @Override // d1.f.a
    public void c(a1.h hVar, Exception exc, b1.c<?> cVar, a1.a aVar) {
        this.g.c(hVar, exc, cVar, this.f2565k.c.d());
    }

    @Override // d1.f
    public void cancel() {
        m.a<?> aVar = this.f2565k;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // d1.f.a
    public void d(a1.h hVar, Object obj, b1.c<?> cVar, a1.a aVar, a1.h hVar2) {
        this.g.d(hVar, obj, cVar, this.f2565k.c.d(), hVar);
    }

    @Override // b1.c.a
    public void e(Exception exc) {
        this.g.c(this.l, exc, this.f2565k.c, this.f2565k.c.d());
    }

    @Override // b1.c.a
    public void f(Object obj) {
        j jVar = this.f2561f.f2456p;
        if (obj == null || !jVar.c(this.f2565k.c.d())) {
            this.g.d(this.f2565k.f3102a, obj, this.f2565k.c, this.f2565k.c.d(), this.l);
        } else {
            this.f2564j = obj;
            this.g.b();
        }
    }
}
