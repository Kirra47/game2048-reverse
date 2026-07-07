package d1;

import java.util.Objects;
import y1.a;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public final class s<Z> implements t<Z>, a.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f0.c<s<?>> f2555j = new a.c(new f0.d(20), new a(), y1.a.f4527a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y1.d f2556f = new d.b();
    public t<Z> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2558i;

    public class a implements a.b<s<?>> {
        @Override // y1.a.b
        public s<?> a() {
            return new s<>();
        }
    }

    public static <Z> s<Z> b(t<Z> tVar) {
        s<Z> sVar = (s) ((a.c) f2555j).b();
        Objects.requireNonNull(sVar, "Argument must not be null");
        sVar.f2558i = false;
        sVar.f2557h = true;
        sVar.g = tVar;
        return sVar;
    }

    @Override // d1.t
    public synchronized void a() {
        this.f2556f.a();
        this.f2558i = true;
        if (!this.f2557h) {
            this.g.a();
            this.g = null;
            ((a.c) f2555j).a(this);
        }
    }

    @Override // d1.t
    public Z c() {
        return this.g.c();
    }

    @Override // d1.t
    public int d() {
        return this.g.d();
    }

    @Override // d1.t
    public Class<Z> e() {
        return this.g.e();
    }

    public synchronized void f() {
        this.f2556f.a();
        if (!this.f2557h) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f2557h = false;
        if (this.f2558i) {
            a();
        }
    }

    @Override // y1.a.d
    public y1.d g() {
        return this.f2556f;
    }
}
