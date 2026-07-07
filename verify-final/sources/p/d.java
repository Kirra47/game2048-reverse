package p;

import java.util.Arrays;
import java.util.Objects;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f3547p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f3548q = 1000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static long f3549r;
    public a c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b[] f3554f;
    public final c l;
    public a o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3550a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3551b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3552d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3553e = 32;
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f3555h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3556i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3557j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3558k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h[] f3559m = new h[f3548q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3560n = 0;

    public interface a {
        h a(d dVar, boolean[] zArr);

        void b(h hVar);

        void clear();

        boolean isEmpty();
    }

    public d() {
        this.f3554f = null;
        this.f3554f = new b[32];
        t();
        c cVar = new c(0);
        this.l = cVar;
        this.c = new f(cVar);
        this.o = new b(cVar);
    }

    public final h a(int i3, String str) {
        h hVar = (h) ((e) this.l.c).b();
        if (hVar == null) {
            hVar = new h(i3);
        } else {
            hVar.c();
        }
        hVar.f3575i = i3;
        int i5 = this.f3560n;
        int i6 = f3548q;
        if (i5 >= i6) {
            int i7 = i6 * 2;
            f3548q = i7;
            this.f3559m = (h[]) Arrays.copyOf(this.f3559m, i7);
        }
        h[] hVarArr = this.f3559m;
        int i8 = this.f3560n;
        this.f3560n = i8 + 1;
        hVarArr[i8] = hVar;
        return hVar;
    }

    public void b(h hVar, h hVar2, int i3, float f5, h hVar3, h hVar4, int i5, int i6) {
        int i7;
        float f6;
        b bVarM = m();
        if (hVar2 == hVar3) {
            bVarM.f3542d.f(hVar, 1.0f);
            bVarM.f3542d.f(hVar4, 1.0f);
            bVarM.f3542d.f(hVar2, -2.0f);
        } else {
            if (f5 == 0.5f) {
                bVarM.f3542d.f(hVar, 1.0f);
                bVarM.f3542d.f(hVar2, -1.0f);
                bVarM.f3542d.f(hVar3, -1.0f);
                bVarM.f3542d.f(hVar4, 1.0f);
                if (i3 > 0 || i5 > 0) {
                    i7 = (-i3) + i5;
                    f6 = i7;
                }
            } else if (f5 <= 0.0f) {
                bVarM.f3542d.f(hVar, -1.0f);
                bVarM.f3542d.f(hVar2, 1.0f);
                f6 = i3;
            } else if (f5 >= 1.0f) {
                bVarM.f3542d.f(hVar4, -1.0f);
                bVarM.f3542d.f(hVar3, 1.0f);
                i7 = -i5;
                f6 = i7;
            } else {
                float f7 = 1.0f - f5;
                bVarM.f3542d.f(hVar, f7 * 1.0f);
                bVarM.f3542d.f(hVar2, f7 * (-1.0f));
                bVarM.f3542d.f(hVar3, (-1.0f) * f5);
                bVarM.f3542d.f(hVar4, 1.0f * f5);
                if (i3 > 0 || i5 > 0) {
                    bVarM.f3541b = (i5 * f5) + ((-i3) * f7);
                }
            }
            bVarM.f3541b = f6;
        }
        if (i6 != 8) {
            bVarM.c(this, i6);
        }
        c(bVarM);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(b bVar) {
        boolean z4;
        boolean z5;
        boolean z6;
        h hVar;
        h hVarI;
        boolean z7 = true;
        if (this.f3557j + 1 >= this.f3558k || this.f3556i + 1 >= this.f3553e) {
            p();
        }
        if (bVar.f3543e) {
            z4 = false;
        } else {
            if (this.f3554f.length != 0) {
                boolean z8 = false;
                while (!z8) {
                    int iK = bVar.f3542d.k();
                    for (int i3 = 0; i3 < iK; i3++) {
                        h hVarD = bVar.f3542d.d(i3);
                        if (hVarD.c != -1 || hVarD.f3573f) {
                            bVar.c.add(hVarD);
                        }
                    }
                    int size = bVar.c.size();
                    if (size > 0) {
                        for (int i5 = 0; i5 < size; i5++) {
                            h hVar2 = bVar.c.get(i5);
                            if (hVar2.f3573f) {
                                bVar.k(this, hVar2, true);
                            } else {
                                bVar.l(this, this.f3554f[hVar2.c], true);
                            }
                        }
                        bVar.c.clear();
                    } else {
                        z8 = true;
                    }
                }
                if (bVar.f3540a != null && bVar.f3542d.k() == 0) {
                    bVar.f3543e = true;
                    this.f3550a = true;
                }
            }
            if (bVar.isEmpty()) {
                return;
            }
            float f5 = bVar.f3541b;
            if (f5 < 0.0f) {
                bVar.f3541b = f5 * (-1.0f);
                bVar.f3542d.j();
            }
            int iK2 = bVar.f3542d.k();
            h hVar3 = null;
            h hVar4 = null;
            float f6 = 0.0f;
            boolean zH = false;
            float f7 = 0.0f;
            boolean zH2 = false;
            for (int i6 = 0; i6 < iK2; i6++) {
                float fA = bVar.f3542d.a(i6);
                h hVarD2 = bVar.f3542d.d(i6);
                if (hVarD2.f3575i == 1) {
                    if (hVar3 == null || f6 > fA) {
                        zH = bVar.h(hVarD2);
                        hVar3 = hVarD2;
                        f6 = fA;
                    } else if (!zH && bVar.h(hVarD2)) {
                        hVar3 = hVarD2;
                        f6 = fA;
                        zH = true;
                    }
                } else if (hVar3 == null && fA < 0.0f) {
                    if (hVar4 == null || f7 > fA) {
                        zH2 = bVar.h(hVarD2);
                        hVar4 = hVarD2;
                        f7 = fA;
                    } else if (!zH2 && bVar.h(hVarD2)) {
                        hVar4 = hVarD2;
                        f7 = fA;
                        zH2 = true;
                    }
                }
            }
            if (hVar3 == null) {
                hVar3 = hVar4;
            }
            if (hVar3 == null) {
                z5 = true;
            } else {
                bVar.j(hVar3);
                z5 = false;
            }
            if (bVar.f3542d.k() == 0) {
                bVar.f3543e = true;
            }
            if (z5) {
                if (this.f3556i + 1 >= this.f3553e) {
                    p();
                }
                h hVarA = a(3, null);
                int i7 = this.f3551b + 1;
                this.f3551b = i7;
                this.f3556i++;
                hVarA.f3570b = i7;
                ((h[]) this.l.f3546d)[i7] = hVarA;
                bVar.f3540a = hVarA;
                int i8 = this.f3557j;
                i(bVar);
                if (this.f3557j == i8 + 1) {
                    b bVar2 = (b) this.o;
                    Objects.requireNonNull(bVar2);
                    bVar2.f3540a = null;
                    bVar2.f3542d.clear();
                    for (int i9 = 0; i9 < bVar.f3542d.k(); i9++) {
                        bVar2.f3542d.i(bVar.f3542d.d(i9), bVar.f3542d.a(i9), true);
                    }
                    s(this.o);
                    if (hVarA.c == -1) {
                        if (bVar.f3540a == hVarA && (hVarI = bVar.i(null, hVarA)) != null) {
                            bVar.j(hVarI);
                        }
                        if (!bVar.f3543e) {
                            bVar.f3540a.e(this, bVar);
                        }
                        ((e) this.l.f3545b).a(bVar);
                        this.f3557j--;
                    }
                    z6 = true;
                }
                hVar = bVar.f3540a;
                if (hVar != null) {
                    z7 = false;
                    if (z7) {
                    }
                }
            } else {
                z6 = false;
                hVar = bVar.f3540a;
                if (hVar != null || (hVar.f3575i != 1 && bVar.f3541b < 0.0f)) {
                    z7 = false;
                }
                if (z7) {
                    return;
                } else {
                    z4 = z6;
                }
            }
        }
        if (z4) {
            return;
        }
        i(bVar);
    }

    public b d(h hVar, h hVar2, int i3, int i5) {
        if (i5 == 8 && hVar2.f3573f && hVar.c == -1) {
            hVar.d(this, hVar2.f3572e + i3);
            return null;
        }
        b bVarM = m();
        boolean z4 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z4 = true;
            }
            bVarM.f3541b = i3;
        }
        if (z4) {
            bVarM.f3542d.f(hVar, 1.0f);
            bVarM.f3542d.f(hVar2, -1.0f);
        } else {
            bVarM.f3542d.f(hVar, -1.0f);
            bVarM.f3542d.f(hVar2, 1.0f);
        }
        if (i5 != 8) {
            bVarM.c(this, i5);
        }
        c(bVarM);
        return bVarM;
    }

    public void e(h hVar, int i3) {
        b bVarM;
        b.a aVar;
        float f5;
        int i5 = hVar.c;
        if (i5 == -1) {
            hVar.d(this, i3);
            for (int i6 = 0; i6 < this.f3551b + 1; i6++) {
                h hVar2 = ((h[]) this.l.f3546d)[i6];
            }
            return;
        }
        if (i5 != -1) {
            b bVar = this.f3554f[i5];
            if (!bVar.f3543e) {
                if (bVar.f3542d.k() == 0) {
                    bVar.f3543e = true;
                } else {
                    bVarM = m();
                    if (i3 < 0) {
                        bVarM.f3541b = i3 * (-1);
                        aVar = bVarM.f3542d;
                        f5 = 1.0f;
                    } else {
                        bVarM.f3541b = i3;
                        aVar = bVarM.f3542d;
                        f5 = -1.0f;
                    }
                    aVar.f(hVar, f5);
                }
            }
            bVar.f3541b = i3;
            return;
        }
        bVarM = m();
        bVarM.f3540a = hVar;
        float f6 = i3;
        hVar.f3572e = f6;
        bVarM.f3541b = f6;
        bVarM.f3543e = true;
        c(bVarM);
    }

    public void f(h hVar, h hVar2, int i3, int i5) {
        b bVarM = m();
        h hVarN = n();
        hVarN.f3571d = 0;
        bVarM.e(hVar, hVar2, hVarN, i3);
        if (i5 != 8) {
            bVarM.f3542d.f(k(i5, null), (int) (bVarM.f3542d.e(hVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public void g(h hVar, h hVar2, int i3, int i5) {
        b bVarM = m();
        h hVarN = n();
        hVarN.f3571d = 0;
        bVarM.f(hVar, hVar2, hVarN, i3);
        if (i5 != 8) {
            bVarM.f3542d.f(k(i5, null), (int) (bVarM.f3542d.e(hVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public void h(h hVar, h hVar2, h hVar3, h hVar4, float f5, int i3) {
        b bVarM = m();
        bVarM.d(hVar, hVar2, hVar3, hVar4, f5);
        if (i3 != 8) {
            bVarM.c(this, i3);
        }
        c(bVarM);
    }

    public final void i(b bVar) {
        int i3;
        if (bVar.f3543e) {
            bVar.f3540a.d(this, bVar.f3541b);
        } else {
            b[] bVarArr = this.f3554f;
            int i5 = this.f3557j;
            bVarArr[i5] = bVar;
            h hVar = bVar.f3540a;
            hVar.c = i5;
            this.f3557j = i5 + 1;
            hVar.e(this, bVar);
        }
        if (this.f3550a) {
            int i6 = 0;
            while (i6 < this.f3557j) {
                if (this.f3554f[i6] == null) {
                    System.out.println("WTF");
                }
                b[] bVarArr2 = this.f3554f;
                if (bVarArr2[i6] != null && bVarArr2[i6].f3543e) {
                    b bVar2 = bVarArr2[i6];
                    bVar2.f3540a.d(this, bVar2.f3541b);
                    ((e) this.l.f3545b).a(bVar2);
                    this.f3554f[i6] = null;
                    int i7 = i6 + 1;
                    int i8 = i7;
                    while (true) {
                        i3 = this.f3557j;
                        if (i7 >= i3) {
                            break;
                        }
                        b[] bVarArr3 = this.f3554f;
                        int i9 = i7 - 1;
                        bVarArr3[i9] = bVarArr3[i7];
                        if (bVarArr3[i9].f3540a.c == i7) {
                            bVarArr3[i9].f3540a.c = i9;
                        }
                        i8 = i7;
                        i7++;
                    }
                    if (i8 < i3) {
                        this.f3554f[i8] = null;
                    }
                    this.f3557j = i3 - 1;
                    i6--;
                }
                i6++;
            }
            this.f3550a = false;
        }
    }

    public final void j() {
        for (int i3 = 0; i3 < this.f3557j; i3++) {
            b bVar = this.f3554f[i3];
            bVar.f3540a.f3572e = bVar.f3541b;
        }
    }

    public h k(int i3, String str) {
        if (this.f3556i + 1 >= this.f3553e) {
            p();
        }
        h hVarA = a(4, str);
        int i5 = this.f3551b + 1;
        this.f3551b = i5;
        this.f3556i++;
        hVarA.f3570b = i5;
        hVarA.f3571d = i3;
        ((h[]) this.l.f3546d)[i5] = hVarA;
        this.c.b(hVarA);
        return hVarA;
    }

    public h l(Object obj) {
        h hVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f3556i + 1 >= this.f3553e) {
            p();
        }
        if (obj instanceof q.c) {
            q.c cVar = (q.c) obj;
            hVar = cVar.f3612i;
            if (hVar == null) {
                cVar.i();
                hVar = cVar.f3612i;
            }
            int i3 = hVar.f3570b;
            if (i3 == -1 || i3 > this.f3551b || ((h[]) this.l.f3546d)[i3] == null) {
                if (i3 != -1) {
                    hVar.c();
                }
                int i5 = this.f3551b + 1;
                this.f3551b = i5;
                this.f3556i++;
                hVar.f3570b = i5;
                hVar.f3575i = 1;
                ((h[]) this.l.f3546d)[i5] = hVar;
            }
        }
        return hVar;
    }

    public b m() {
        b bVar = (b) ((e) this.l.f3545b).b();
        if (bVar == null) {
            bVar = new b(this.l);
            f3549r++;
        } else {
            bVar.f3540a = null;
            bVar.f3542d.clear();
            bVar.f3541b = 0.0f;
            bVar.f3543e = false;
        }
        h.f3568m++;
        return bVar;
    }

    public h n() {
        if (this.f3556i + 1 >= this.f3553e) {
            p();
        }
        h hVarA = a(3, null);
        int i3 = this.f3551b + 1;
        this.f3551b = i3;
        this.f3556i++;
        hVarA.f3570b = i3;
        ((h[]) this.l.f3546d)[i3] = hVarA;
        return hVarA;
    }

    public int o(Object obj) {
        h hVar = ((q.c) obj).f3612i;
        if (hVar != null) {
            return (int) (hVar.f3572e + 0.5f);
        }
        return 0;
    }

    public final void p() {
        int i3 = this.f3552d * 2;
        this.f3552d = i3;
        this.f3554f = (b[]) Arrays.copyOf(this.f3554f, i3);
        c cVar = this.l;
        cVar.f3546d = (h[]) Arrays.copyOf((h[]) cVar.f3546d, this.f3552d);
        int i5 = this.f3552d;
        this.f3555h = new boolean[i5];
        this.f3553e = i5;
        this.f3558k = i5;
    }

    public void q() {
        if (this.c.isEmpty()) {
            j();
            return;
        }
        if (this.g) {
            boolean z4 = false;
            int i3 = 0;
            while (true) {
                if (i3 >= this.f3557j) {
                    z4 = true;
                    break;
                } else if (!this.f3554f[i3].f3543e) {
                    break;
                } else {
                    i3++;
                }
            }
            if (z4) {
                j();
                return;
            }
        }
        r(this.c);
    }

    public void r(a aVar) {
        float f5;
        int i3;
        boolean z4;
        int i5 = 0;
        while (true) {
            f5 = 0.0f;
            i3 = 1;
            if (i5 >= this.f3557j) {
                z4 = false;
                break;
            }
            b[] bVarArr = this.f3554f;
            if (bVarArr[i5].f3540a.f3575i != 1 && bVarArr[i5].f3541b < 0.0f) {
                z4 = true;
                break;
            }
            i5++;
        }
        if (z4) {
            boolean z5 = false;
            int i6 = 0;
            while (!z5) {
                i6 += i3;
                float f6 = Float.MAX_VALUE;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                int i10 = 0;
                while (i7 < this.f3557j) {
                    b bVar = this.f3554f[i7];
                    if (bVar.f3540a.f3575i != i3 && !bVar.f3543e && bVar.f3541b < f5) {
                        int iK = bVar.f3542d.k();
                        int i11 = 0;
                        while (i11 < iK) {
                            h hVarD = bVar.f3542d.d(i11);
                            float fE = bVar.f3542d.e(hVarD);
                            if (fE > f5) {
                                for (int i12 = 0; i12 < 9; i12++) {
                                    float f7 = hVarD.g[i12] / fE;
                                    if ((f7 < f6 && i12 == i10) || i12 > i10) {
                                        i9 = hVarD.f3570b;
                                        i10 = i12;
                                        f6 = f7;
                                        i8 = i7;
                                    }
                                }
                            }
                            i11++;
                            f5 = 0.0f;
                        }
                    }
                    i7++;
                    f5 = 0.0f;
                    i3 = 1;
                }
                if (i8 != -1) {
                    b bVar2 = this.f3554f[i8];
                    bVar2.f3540a.c = -1;
                    bVar2.j(((h[]) this.l.f3546d)[i9]);
                    h hVar = bVar2.f3540a;
                    hVar.c = i8;
                    hVar.e(this, bVar2);
                } else {
                    z5 = true;
                }
                if (i6 > this.f3556i / 2) {
                    z5 = true;
                }
                f5 = 0.0f;
                i3 = 1;
            }
        }
        s(aVar);
        j();
    }

    public final int s(a aVar) {
        for (int i3 = 0; i3 < this.f3556i; i3++) {
            this.f3555h[i3] = false;
        }
        boolean z4 = false;
        int i5 = 0;
        while (!z4) {
            i5++;
            if (i5 >= this.f3556i * 2) {
                return i5;
            }
            h hVar = ((b) aVar).f3540a;
            if (hVar != null) {
                this.f3555h[hVar.f3570b] = true;
            }
            h hVarA = aVar.a(this, this.f3555h);
            if (hVarA != null) {
                boolean[] zArr = this.f3555h;
                int i6 = hVarA.f3570b;
                if (zArr[i6]) {
                    return i5;
                }
                zArr[i6] = true;
            }
            if (hVarA != null) {
                float f5 = Float.MAX_VALUE;
                int i7 = -1;
                for (int i8 = 0; i8 < this.f3557j; i8++) {
                    b bVar = this.f3554f[i8];
                    if (bVar.f3540a.f3575i != 1 && !bVar.f3543e && bVar.f3542d.g(hVarA)) {
                        float fE = bVar.f3542d.e(hVarA);
                        if (fE < 0.0f) {
                            float f6 = (-bVar.f3541b) / fE;
                            if (f6 < f5) {
                                i7 = i8;
                                f5 = f6;
                            }
                        }
                    }
                }
                if (i7 > -1) {
                    b bVar2 = this.f3554f[i7];
                    bVar2.f3540a.c = -1;
                    bVar2.j(hVarA);
                    h hVar2 = bVar2.f3540a;
                    hVar2.c = i7;
                    hVar2.e(this, bVar2);
                }
            } else {
                z4 = true;
            }
        }
        return i5;
    }

    public final void t() {
        for (int i3 = 0; i3 < this.f3557j; i3++) {
            b bVar = this.f3554f[i3];
            if (bVar != null) {
                ((e) this.l.f3545b).a(bVar);
            }
            this.f3554f[i3] = null;
        }
    }

    public void u() {
        c cVar;
        int i3 = 0;
        while (true) {
            cVar = this.l;
            Object obj = cVar.f3546d;
            if (i3 >= ((h[]) obj).length) {
                break;
            }
            h hVar = ((h[]) obj)[i3];
            if (hVar != null) {
                hVar.c();
            }
            i3++;
        }
        e eVar = (e) cVar.c;
        h[] hVarArr = this.f3559m;
        int length = this.f3560n;
        Objects.requireNonNull(eVar);
        if (length > hVarArr.length) {
            length = hVarArr.length;
        }
        for (int i5 = 0; i5 < length; i5++) {
            h hVar2 = hVarArr[i5];
            int i6 = eVar.c;
            Object[] objArr = eVar.f3562b;
            if (i6 < objArr.length) {
                objArr[i6] = hVar2;
                eVar.c = i6 + 1;
            }
        }
        this.f3560n = 0;
        Arrays.fill((h[]) this.l.f3546d, (Object) null);
        this.f3551b = 0;
        this.c.clear();
        this.f3556i = 1;
        for (int i7 = 0; i7 < this.f3557j; i7++) {
            b[] bVarArr = this.f3554f;
            if (bVarArr[i7] != null) {
                Objects.requireNonNull(bVarArr[i7]);
            }
        }
        t();
        this.f3557j = 0;
        this.o = new b(this.l);
    }
}
