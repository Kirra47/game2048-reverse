package k1;

import java.nio.ByteBuffer;
import java.util.Objects;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements a1.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3325b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f3324a = i3;
        this.f3325b = obj;
    }

    @Override // a1.k
    public d1.t a(Object obj, int i3, int i5, a1.j jVar) {
        switch (this.f3324a) {
            case 0:
                int i6 = x1.a.f4296a;
                return ((j) this.f3325b).a(new a.C0090a((ByteBuffer) obj), i3, i5, jVar, j.f3340k);
            default:
                return c.g(((z0.a) obj).c(), (e1.d) this.f3325b);
        }
    }

    @Override // a1.k
    public boolean b(Object obj, a1.j jVar) {
        switch (this.f3324a) {
            case 0:
                Objects.requireNonNull((j) this.f3325b);
                break;
            default:
                break;
        }
        return true;
    }
}
