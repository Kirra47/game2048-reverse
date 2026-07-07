package j4;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f3286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3287b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t f3290f;
    public t g;

    public t() {
        this.f3286a = new byte[8192];
        this.f3289e = true;
        this.f3288d = false;
    }

    public t(byte[] bArr, int i3, int i5, boolean z4, boolean z5) {
        s.d.z(bArr, "data");
        this.f3286a = bArr;
        this.f3287b = i3;
        this.c = i5;
        this.f3288d = z4;
        this.f3289e = z5;
    }

    public final t a() {
        t tVar = this.f3290f;
        if (tVar == this) {
            tVar = null;
        }
        t tVar2 = this.g;
        s.d.x(tVar2);
        tVar2.f3290f = this.f3290f;
        t tVar3 = this.f3290f;
        s.d.x(tVar3);
        tVar3.g = this.g;
        this.f3290f = null;
        this.g = null;
        return tVar;
    }

    public final t b(t tVar) {
        tVar.g = this;
        tVar.f3290f = this.f3290f;
        t tVar2 = this.f3290f;
        s.d.x(tVar2);
        tVar2.g = tVar;
        this.f3290f = tVar;
        return tVar;
    }

    public final t c() {
        this.f3288d = true;
        return new t(this.f3286a, this.f3287b, this.c, true, false);
    }

    public final void d(t tVar, int i3) {
        if (!tVar.f3289e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i5 = tVar.c;
        int i6 = i5 + i3;
        if (i6 > 8192) {
            if (tVar.f3288d) {
                throw new IllegalArgumentException();
            }
            int i7 = tVar.f3287b;
            if (i6 - i7 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = tVar.f3286a;
            n3.d.j0(bArr, bArr, 0, i7, i5, 2);
            tVar.c -= tVar.f3287b;
            tVar.f3287b = 0;
        }
        byte[] bArr2 = this.f3286a;
        byte[] bArr3 = tVar.f3286a;
        int i8 = tVar.c;
        int i9 = this.f3287b;
        n3.d.i0(bArr2, bArr3, i8, i9, i9 + i3);
        tVar.c += i3;
        this.f3287b += i3;
    }
}
