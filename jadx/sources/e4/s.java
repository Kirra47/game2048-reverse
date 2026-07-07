package e4;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f2783b = new int[10];

    public final int a() {
        if ((this.f2782a & 128) != 0) {
            return this.f2783b[7];
        }
        return 65535;
    }

    public final void b(s sVar) {
        s.d.z(sVar, "other");
        for (int i3 = 0; i3 < 10; i3++) {
            if (((1 << i3) & sVar.f2782a) != 0) {
                c(i3, sVar.f2783b[i3]);
            }
        }
    }

    public final s c(int i3, int i5) {
        if (i3 >= 0) {
            int[] iArr = this.f2783b;
            if (i3 < iArr.length) {
                this.f2782a = (1 << i3) | this.f2782a;
                iArr[i3] = i5;
            }
        }
        return this;
    }
}
