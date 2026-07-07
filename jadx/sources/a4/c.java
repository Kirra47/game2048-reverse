package a4;

import a4.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f58a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f59b;
    public final List<a> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f60d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f61e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f62f;

    public c(d dVar, String str) {
        s.d.z(str, "name");
        this.f61e = dVar;
        this.f62f = str;
        this.c = new ArrayList();
    }

    public final void a() {
        byte[] bArr = y3.c.f4554a;
        synchronized (this.f61e) {
            if (b()) {
                this.f61e.e(this);
            }
        }
    }

    public final boolean b() {
        a aVar = this.f59b;
        if (aVar != null) {
            s.d.x(aVar);
            if (aVar.f56d) {
                this.f60d = true;
            }
        }
        boolean z4 = false;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            if (this.c.get(size).f56d) {
                a aVar2 = this.c.get(size);
                Objects.requireNonNull(d.f65j);
                if (d.f64i.isLoggable(Level.FINE)) {
                    s.d.o(aVar2, this, "canceled");
                }
                this.c.remove(size);
                z4 = true;
            }
        }
        return z4;
    }

    public final void c(a aVar, long j3) {
        s.d.z(aVar, "task");
        synchronized (this.f61e) {
            if (!this.f58a) {
                if (d(aVar, j3, false)) {
                    this.f61e.e(this);
                }
            } else if (aVar.f56d) {
                Objects.requireNonNull(d.f65j);
                if (d.f64i.isLoggable(Level.FINE)) {
                    s.d.o(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                Objects.requireNonNull(d.f65j);
                if (d.f64i.isLoggable(Level.FINE)) {
                    s.d.o(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(a aVar, long j3, boolean z4) {
        StringBuilder sb;
        String str;
        c cVar = aVar.f54a;
        if (cVar != this) {
            if (!(cVar == null)) {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
            aVar.f54a = this;
        }
        long jC = this.f61e.g.c();
        long j5 = jC + j3;
        int iIndexOf = this.c.indexOf(aVar);
        if (iIndexOf != -1) {
            if (aVar.f55b <= j5) {
                d.b bVar = d.f65j;
                if (d.f64i.isLoggable(Level.FINE)) {
                    s.d.o(aVar, this, "already scheduled");
                }
                return false;
            }
            this.c.remove(iIndexOf);
        }
        aVar.f55b = j5;
        d.b bVar2 = d.f65j;
        if (d.f64i.isLoggable(Level.FINE)) {
            if (z4) {
                sb = new StringBuilder();
                str = "run again after ";
            } else {
                sb = new StringBuilder();
                str = "scheduled after ";
            }
            sb.append(str);
            sb.append(s.d.J(j5 - jC));
            s.d.o(aVar, this, sb.toString());
        }
        Iterator<a> it = this.c.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (it.next().f55b - jC > j3) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.c.size();
        }
        this.c.add(size, aVar);
        return size == 0;
    }

    public final void e() {
        byte[] bArr = y3.c.f4554a;
        synchronized (this.f61e) {
            this.f58a = true;
            if (b()) {
                this.f61e.e(this);
            }
        }
    }

    public String toString() {
        return this.f62f;
    }
}
