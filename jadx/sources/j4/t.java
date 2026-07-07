package j4;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f3272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3273b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t f3276f;
    public t g;

    public t() {
        this.f3272a = new byte[8192];
        this.f3275e = true;
        this.f3274d = false;
    }

    public t(byte[] bArr, int i3, int i5, boolean z4, boolean z5) {
        s.d.z(bArr, "data");
        this.f3272a = bArr;
        this.f3273b = i3;
        this.c = i5;
        this.f3274d = z4;
        this.f3275e = z5;
    }

    public final t a() {
        t tVar = this.f3276f;
        if (tVar == this) {
            tVar = null;
        }
        t tVar2 = this.g;
        s.d.x(tVar2);
        tVar2.f3276f = this.f3276f;
        t tVar3 = this.f3276f;
        s.d.x(tVar3);
        tVar3.g = this.g;
        this.f3276f = null;
        this.g = null;
        return tVar;
    }

    public final t b(t tVar) {
        tVar.g = this;
        tVar.f3276f = this.f3276f;
        t tVar2 = this.f3276f;
        s.d.x(tVar2);
        tVar2.g = tVar;
        this.f3276f = tVar;
        return tVar;
    }

    public final t c() {
        this.f3274d = true;
        return new t(this.f3272a, this.f3273b, this.c, true, false);
    }

    public final void d(t tVar, int i3) {
        if (!tVar.f3275e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i5 = tVar.c;
        int i6 = i5 + i3;
        if (i6 > 8192) {
            if (tVar.f3274d) {
                throw new IllegalArgumentException();
            }
            int i7 = tVar.f3273b;
            if (i6 - i7 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = tVar.f3272a;
            n3.d.j0(bArr, bArr, 0, i7, i5, 2);
            tVar.c -= tVar.f3273b;
            tVar.f3273b = 0;
        }
        byte[] bArr2 = this.f3272a;
        byte[] bArr3 = tVar.f3272a;
        int i8 = tVar.c;
        int i9 = this.f3273b;
        n3.d.i0(bArr2, bArr3, i8, i9, i9 + i3);
        tVar.c += i3;
        this.f3273b += i3;
    }
}
