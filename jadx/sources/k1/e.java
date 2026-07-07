package k1;

import java.nio.ByteBuffer;
import java.util.Objects;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements a1.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3311b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f3310a = i3;
        this.f3311b = obj;
    }

    @Override // a1.k
    public d1.t a(Object obj, int i3, int i5, a1.j jVar) {
        switch (this.f3310a) {
            case 0:
                int i6 = x1.a.f4282a;
                return ((j) this.f3311b).a(new a.C0090a((ByteBuffer) obj), i3, i5, jVar, j.f3326k);
            default:
                return c.g(((z0.a) obj).c(), (e1.d) this.f3311b);
        }
    }

    @Override // a1.k
    public boolean b(Object obj, a1.j jVar) {
        switch (this.f3310a) {
            case 0:
                Objects.requireNonNull((j) this.f3311b);
                break;
            default:
                break;
        }
        return true;
    }
}
