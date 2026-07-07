package d1;

import android.os.Looper;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class o<Z> implements t<Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2528f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f2529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a1.h f2530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2532k;
    public final t<Z> l;

    public interface a {
    }

    public o(t<Z> tVar, boolean z4, boolean z5) {
        Objects.requireNonNull(tVar, "Argument must not be null");
        this.l = tVar;
        this.f2528f = z4;
        this.g = z5;
    }

    @Override // d1.t
    public void a() {
        if (this.f2531j > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f2532k) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f2532k = true;
        if (this.g) {
            this.l.a();
        }
    }

    public void b() {
        if (this.f2532k) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        if (!Looper.getMainLooper().equals(Looper.myLooper())) {
            throw new IllegalThreadStateException("Must call acquire on the main thread");
        }
        this.f2531j++;
    }

    @Override // d1.t
    public Z c() {
        return this.l.c();
    }

    @Override // d1.t
    public int d() {
        return this.l.d();
    }

    @Override // d1.t
    public Class<Z> e() {
        return this.l.e();
    }

    public void f() {
        if (this.f2531j <= 0) {
            throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
        }
        if (!Looper.getMainLooper().equals(Looper.myLooper())) {
            throw new IllegalThreadStateException("Must call release on the main thread");
        }
        int i3 = this.f2531j - 1;
        this.f2531j = i3;
        if (i3 == 0) {
            ((k) this.f2529h).d(this.f2530i, this);
        }
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("EngineResource{isCacheable=");
        sbL.append(this.f2528f);
        sbL.append(", listener=");
        sbL.append(this.f2529h);
        sbL.append(", key=");
        sbL.append(this.f2530i);
        sbL.append(", acquired=");
        sbL.append(this.f2531j);
        sbL.append(", isRecycled=");
        sbL.append(this.f2532k);
        sbL.append(", resource=");
        sbL.append(this.l);
        sbL.append('}');
        return sbL.toString();
    }
}
