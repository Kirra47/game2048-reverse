package a4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f63h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Logger f64i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f65j = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f67b;
    public long c;
    public final a g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66a = 10000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<a4.c> f68d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<a4.c> f69e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f70f = new RunnableC0000d();

    public interface a {
        void a(d dVar, long j3);

        void b(d dVar);

        long c();

        void execute(Runnable runnable);
    }

    public static final class b {
        public b(e eVar) {
        }
    }

    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadPoolExecutor f71a;

        public c(ThreadFactory threadFactory) {
            this.f71a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // a4.d.a
        public void a(d dVar, long j3) throws InterruptedException {
            long j5 = j3 / 1000000;
            long j6 = j3 - (1000000 * j5);
            if (j5 > 0 || j3 > 0) {
                dVar.wait(j5, (int) j6);
            }
        }

        @Override // a4.d.a
        public void b(d dVar) {
            dVar.notify();
        }

        @Override // a4.d.a
        public long c() {
            return System.nanoTime();
        }

        @Override // a4.d.a
        public void execute(Runnable runnable) {
            s.d.z(runnable, "runnable");
            this.f71a.execute(runnable);
        }
    }

    /* JADX INFO: renamed from: a4.d$d, reason: collision with other inner class name */
    public static final class RunnableC0000d implements Runnable {
        public RunnableC0000d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a4.a aVarC;
            while (true) {
                synchronized (d.this) {
                    aVarC = d.this.c();
                }
                if (aVarC == null) {
                    return;
                }
                a4.c cVar = aVarC.f54a;
                s.d.x(cVar);
                long jC = -1;
                b bVar = d.f65j;
                boolean zIsLoggable = d.f64i.isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jC = cVar.f61e.g.c();
                    s.d.o(aVarC, cVar, "starting");
                }
                try {
                    d.a(d.this, aVarC);
                    if (zIsLoggable) {
                        long jC2 = cVar.f61e.g.c() - jC;
                        StringBuilder sbL = androidx.activity.result.a.l("finished run in ");
                        sbL.append(s.d.J(jC2));
                        s.d.o(aVarC, cVar, sbL.toString());
                    }
                } finally {
                }
            }
        }
    }

    static {
        String str = y3.c.g + " TaskRunner";
        s.d.z(str, "name");
        f63h = new d(new c(new y3.b(str, true)));
        Logger logger = Logger.getLogger(d.class.getName());
        s.d.y(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        f64i = logger;
    }

    public d(a aVar) {
        this.g = aVar;
    }

    public static final void a(d dVar, a4.a aVar) {
        Objects.requireNonNull(dVar);
        byte[] bArr = y3.c.f4554a;
        Thread threadCurrentThread = Thread.currentThread();
        s.d.y(threadCurrentThread, "currentThread");
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.c);
        try {
            long jA = aVar.a();
            synchronized (dVar) {
                dVar.b(aVar, jA);
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (dVar) {
                dVar.b(aVar, -1L);
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(a4.a aVar, long j3) {
        byte[] bArr = y3.c.f4554a;
        a4.c cVar = aVar.f54a;
        s.d.x(cVar);
        if (!(cVar.f59b == aVar)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z4 = cVar.f60d;
        cVar.f60d = false;
        cVar.f59b = null;
        this.f68d.remove(cVar);
        if (j3 != -1 && !z4 && !cVar.f58a) {
            cVar.d(aVar, j3, true);
        }
        if (!cVar.c.isEmpty()) {
            this.f69e.add(cVar);
        }
    }

    public final a4.a c() {
        boolean z4;
        byte[] bArr = y3.c.f4554a;
        while (!this.f69e.isEmpty()) {
            long jC = this.g.c();
            long jMin = Long.MAX_VALUE;
            Iterator<a4.c> it = this.f69e.iterator();
            a4.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z4 = false;
                    break;
                }
                a4.a aVar2 = it.next().c.get(0);
                long jMax = Math.max(0L, aVar2.f55b - jC);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z4 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                byte[] bArr2 = y3.c.f4554a;
                aVar.f55b = -1L;
                a4.c cVar = aVar.f54a;
                s.d.x(cVar);
                cVar.c.remove(aVar);
                this.f69e.remove(cVar);
                cVar.f59b = aVar;
                this.f68d.add(cVar);
                if (z4 || (!this.f67b && (!this.f69e.isEmpty()))) {
                    this.g.execute(this.f70f);
                }
                return aVar;
            }
            if (this.f67b) {
                if (jMin < this.c - jC) {
                    this.g.b(this);
                }
                return null;
            }
            this.f67b = true;
            this.c = jC + jMin;
            try {
                try {
                    this.g.a(this, jMin);
                } catch (InterruptedException unused) {
                    d();
                }
            } finally {
                this.f67b = false;
            }
        }
        return null;
    }

    public final void d() {
        for (int size = this.f68d.size() - 1; size >= 0; size--) {
            this.f68d.get(size).b();
        }
        for (int size2 = this.f69e.size() - 1; size2 >= 0; size2--) {
            a4.c cVar = this.f69e.get(size2);
            cVar.b();
            if (cVar.c.isEmpty()) {
                this.f69e.remove(size2);
            }
        }
    }

    public final void e(a4.c cVar) {
        byte[] bArr = y3.c.f4554a;
        if (cVar.f59b == null) {
            if (!cVar.c.isEmpty()) {
                List<a4.c> list = this.f69e;
                s.d.z(list, "$this$addIfAbsent");
                if (!list.contains(cVar)) {
                    list.add(cVar);
                }
            } else {
                this.f69e.remove(cVar);
            }
        }
        if (this.f67b) {
            this.g.b(this);
        } else {
            this.g.execute(this.f70f);
        }
    }

    public final a4.c f() {
        int i3;
        synchronized (this) {
            i3 = this.f66a;
            this.f66a = i3 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i3);
        return new a4.c(this, sb.toString());
    }
}
