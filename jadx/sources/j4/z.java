package j4;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f3281d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3283b;
    public long c;

    public static final class a extends z {
        @Override // j4.z
        public z d(long j3) {
            return this;
        }

        @Override // j4.z
        public void f() {
        }

        @Override // j4.z
        public z g(long j3, TimeUnit timeUnit) {
            s.d.z(timeUnit, "unit");
            return this;
        }
    }

    public z a() {
        this.f3282a = false;
        return this;
    }

    public z b() {
        this.c = 0L;
        return this;
    }

    public long c() {
        if (this.f3282a) {
            return this.f3283b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public z d(long j3) {
        this.f3282a = true;
        this.f3283b = j3;
        return this;
    }

    public boolean e() {
        return this.f3282a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f3282a && this.f3283b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public z g(long j3, TimeUnit timeUnit) {
        s.d.z(timeUnit, "unit");
        if (!(j3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("timeout < 0: ", j3).toString());
        }
        this.c = timeUnit.toNanos(j3);
        return this;
    }
}
