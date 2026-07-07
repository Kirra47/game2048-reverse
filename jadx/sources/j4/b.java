package j4;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class b extends z {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f3240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f3241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static b f3242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f3243k = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f3245f;
    public long g;

    public static final class a {
        public a(v2.e eVar) {
        }

        public final b a() throws InterruptedException {
            b bVar = b.f3242j;
            s.d.x(bVar);
            b bVar2 = bVar.f3245f;
            long jNanoTime = System.nanoTime();
            if (bVar2 == null) {
                b.class.wait(b.f3240h);
                b bVar3 = b.f3242j;
                s.d.x(bVar3);
                if (bVar3.f3245f != null || System.nanoTime() - jNanoTime < b.f3241i) {
                    return null;
                }
                return b.f3242j;
            }
            long j3 = bVar2.g - jNanoTime;
            if (j3 > 0) {
                long j5 = j3 / 1000000;
                b.class.wait(j5, (int) (j3 - (1000000 * j5)));
                return null;
            }
            b bVar4 = b.f3242j;
            s.d.x(bVar4);
            bVar4.f3245f = bVar2.f3245f;
            bVar2.f3245f = null;
            return bVar2;
        }
    }

    /* JADX INFO: renamed from: j4.b$b, reason: collision with other inner class name */
    public static final class C0062b extends Thread {
        public C0062b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            b bVarA;
            while (true) {
                try {
                    synchronized (b.class) {
                        bVarA = b.f3243k.a();
                        if (bVarA == b.f3242j) {
                            b.f3242j = null;
                            return;
                        }
                    }
                    if (bVarA != null) {
                        bVarA.k();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f3240h = millis;
        f3241i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x0018, B:12:0x001c, B:13:0x002b, B:16:0x0033, B:18:0x003f, B:21:0x0047, B:22:0x004c, B:24:0x0053, B:28:0x005d, B:30:0x0065, B:20:0x0043, B:33:0x006a, B:34:0x006f), top: B:40:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        long jC;
        b bVar;
        b bVar2;
        if (!(!this.f3244e)) {
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        }
        long jMin = this.c;
        boolean z4 = this.f3282a;
        if (jMin != 0 || z4) {
            this.f3244e = true;
            synchronized (b.class) {
                if (f3242j == null) {
                    f3242j = new b();
                    new C0062b().start();
                }
                long jNanoTime = System.nanoTime();
                if (jMin == 0 || !z4) {
                    if (jMin == 0) {
                        if (!z4) {
                            throw new AssertionError();
                        }
                        jC = c();
                    }
                    this.g = jC;
                    long j3 = jC - jNanoTime;
                    bVar = f3242j;
                    while (true) {
                        s.d.x(bVar);
                        bVar2 = bVar.f3245f;
                        if (bVar2 != null || j3 < bVar2.g - jNanoTime) {
                            break;
                        } else {
                            bVar = bVar2;
                        }
                    }
                    this.f3245f = bVar2;
                    bVar.f3245f = this;
                    if (bVar == f3242j) {
                        b.class.notify();
                    }
                } else {
                    jMin = Math.min(jMin, c() - jNanoTime);
                }
                jC = jMin + jNanoTime;
                this.g = jC;
                long j32 = jC - jNanoTime;
                bVar = f3242j;
                while (true) {
                    s.d.x(bVar);
                    bVar2 = bVar.f3245f;
                    if (bVar2 != null) {
                        break;
                        break;
                    }
                    bVar = bVar2;
                }
                this.f3245f = bVar2;
                bVar.f3245f = this;
                if (bVar == f3242j) {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        r2.f3245f = r4.f3245f;
        r4.f3245f = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i() {
        boolean z4 = false;
        if (!this.f3244e) {
            return false;
        }
        this.f3244e = false;
        synchronized (b.class) {
            b bVar = f3242j;
            while (true) {
                if (bVar == null) {
                    z4 = true;
                    break;
                }
                b bVar2 = bVar.f3245f;
                if (bVar2 == this) {
                    break;
                }
                bVar = bVar2;
            }
        }
        return z4;
    }

    public IOException j(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void k() {
    }
}
