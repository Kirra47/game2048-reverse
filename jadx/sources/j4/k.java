package j4;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class k extends z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z f3255e;

    public k(z zVar) {
        s.d.z(zVar, "delegate");
        this.f3255e = zVar;
    }

    @Override // j4.z
    public z a() {
        return this.f3255e.a();
    }

    @Override // j4.z
    public z b() {
        return this.f3255e.b();
    }

    @Override // j4.z
    public long c() {
        return this.f3255e.c();
    }

    @Override // j4.z
    public z d(long j3) {
        return this.f3255e.d(j3);
    }

    @Override // j4.z
    public boolean e() {
        return this.f3255e.e();
    }

    @Override // j4.z
    public void f() throws InterruptedIOException {
        this.f3255e.f();
    }

    @Override // j4.z
    public z g(long j3, TimeUnit timeUnit) {
        s.d.z(timeUnit, "unit");
        return this.f3255e.g(j3, timeUnit);
    }
}
