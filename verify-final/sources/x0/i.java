package x0;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import q1.b;
import q1.k;
import q1.l;
import q1.n;

/* JADX INFO: loaded from: classes.dex */
public class i implements q1.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t1.d f4284k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0.c f4285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4286b;
    public final q1.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f4287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f4288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f4289f;
    public final Runnable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f4290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q1.b f4291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t1.d f4292j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.c.d(iVar);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ u1.f f4294f;

        public b(u1.f fVar) {
            this.f4294f = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.l(this.f4294f);
        }
    }

    public static class c implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f4295a;

        public c(l lVar) {
            this.f4295a = lVar;
        }
    }

    static {
        t1.d dVarD = new t1.d().d(Bitmap.class);
        dVarD.f3963y = true;
        f4284k = dVarD;
        new t1.d().d(o1.c.class).f3963y = true;
        new t1.d().e(d1.j.f2500b).i(f.LOW).m(true);
    }

    public i(x0.c cVar, q1.f fVar, k kVar, Context context) {
        l lVar = new l();
        q1.c cVar2 = cVar.l;
        this.f4289f = new n();
        a aVar = new a();
        this.g = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f4290h = handler;
        this.f4285a = cVar;
        this.c = fVar;
        this.f4288e = kVar;
        this.f4287d = lVar;
        this.f4286b = context;
        Context applicationContext = context.getApplicationContext();
        c cVar3 = new c(lVar);
        Objects.requireNonNull((q1.e) cVar2);
        boolean z4 = x.a.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z4 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        q1.b dVar = z4 ? new q1.d(applicationContext, cVar3) : new q1.h();
        this.f4291i = dVar;
        if (x1.h.g()) {
            handler.post(aVar);
        } else {
            fVar.d(this);
        }
        fVar.d(dVar);
        t1.d dVarClone = cVar.f4242h.f4260d.clone();
        dVarClone.b();
        this.f4292j = dVarClone;
        synchronized (cVar.f4246m) {
            if (cVar.f4246m.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            cVar.f4246m.add(this);
        }
    }

    @Override // q1.g
    public void f() {
        x1.h.a();
        l lVar = this.f4287d;
        lVar.c = true;
        for (t1.a aVar : (ArrayList) x1.h.e(lVar.f3688a)) {
            if (aVar.isRunning()) {
                aVar.c();
                lVar.f3689b.add(aVar);
            }
        }
        this.f4289f.f();
    }

    @Override // q1.g
    public void j() {
        x1.h.a();
        l lVar = this.f4287d;
        lVar.c = false;
        for (t1.a aVar : (ArrayList) x1.h.e(lVar.f3688a)) {
            if (!aVar.e() && !aVar.b() && !aVar.isRunning()) {
                aVar.d();
            }
        }
        lVar.f3689b.clear();
        this.f4289f.j();
    }

    @Override // q1.g
    public void k() {
        this.f4289f.k();
        Iterator it = ((ArrayList) x1.h.e(this.f4289f.f3694a)).iterator();
        while (it.hasNext()) {
            l((u1.f) it.next());
        }
        this.f4289f.f3694a.clear();
        l lVar = this.f4287d;
        Iterator it2 = ((ArrayList) x1.h.e(lVar.f3688a)).iterator();
        while (it2.hasNext()) {
            lVar.a((t1.a) it2.next(), false);
        }
        lVar.f3689b.clear();
        this.c.e(this);
        this.c.e(this.f4291i);
        this.f4290h.removeCallbacks(this.g);
        x0.c cVar = this.f4285a;
        synchronized (cVar.f4246m) {
            if (!cVar.f4246m.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            cVar.f4246m.remove(this);
        }
    }

    public void l(u1.f<?> fVar) {
        boolean z4;
        if (fVar == null) {
            return;
        }
        if (!x1.h.h()) {
            this.f4290h.post(new b(fVar));
            return;
        }
        if (m(fVar)) {
            return;
        }
        x0.c cVar = this.f4285a;
        synchronized (cVar.f4246m) {
            Iterator<i> it = cVar.f4246m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z4 = false;
                    break;
                } else if (it.next().m(fVar)) {
                    z4 = true;
                    break;
                }
            }
        }
        if (z4 || fVar.g() == null) {
            return;
        }
        t1.a aVarG = fVar.g();
        fVar.c(null);
        aVarG.clear();
    }

    public boolean m(u1.f<?> fVar) {
        t1.a aVarG = fVar.g();
        if (aVarG == null) {
            return true;
        }
        if (!this.f4287d.a(aVarG, true)) {
            return false;
        }
        this.f4289f.f3694a.remove(fVar);
        fVar.c(null);
        return true;
    }

    public String toString() {
        return super.toString() + "{tracker=" + this.f4287d + ", treeNode=" + this.f4288e + "}";
    }
}
