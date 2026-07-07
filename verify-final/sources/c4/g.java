package c4;

import x3.a0;
import x3.u;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1762f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j4.g f1763h;

    public g(String str, long j3, j4.g gVar) {
        this.f1762f = str;
        this.g = j3;
        this.f1763h = gVar;
    }

    @Override // x3.a0
    public u A() {
        String str = this.f1762f;
        if (str == null) {
            return null;
        }
        u uVar = u.f4408e;
        try {
            return u.a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // x3.a0
    public j4.g B() {
        return this.f1763h;
    }

    @Override // x3.a0
    public long z() {
        return this.g;
    }
}
