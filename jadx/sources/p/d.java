package p;

import java.util.Arrays;
import java.util.Objects;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f3533p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f3534q = 1000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static long f3535r;
    public a c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b[] f3540f;
    public final c l;
    public a o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3536a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3537b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3538d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3539e = 32;
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f3541h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3542i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3543j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3544k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h[] f3545m = new h[f3534q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3546n = 0;

    public interface a {
        h a(d dVar, boolean[] zArr);

        void b(h hVar);

        void clear();

        boolean isEmpty();
    }

    public d() {
        this.f3540f = null;
        this.f3540f = new b[32];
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
        hVar.f3561i = i3;
        int i5 = this.f3546n;
        int i6 = f3534q;
        if (i5 >= i6) {
            int i7 = i6 * 2;
            f3534q = i7;
            this.f3545m = (h[]) Arrays.copyOf(this.f3545m, i7);
        }
        h[] hVarArr = this.f3545m;
        int i8 = this.f3546n;
        this.f3546n = i8 + 1;
        hVarArr[i8] = hVar;
        return hVar;
    }

    public void b(h hVar, h hVar2, int i3, float f5, h hVar3, h hVar4, int i5, int i6) {
        int i7;
        float f6;
        b bVarM = m();
        if (hVar2 == hVar3) {
            bVarM.f3528d.f(hVar, 1.0f);
            bVarM.f3528d.f(hVar4, 1.0f);
            bVarM.f3528d.f(hVar2, -2.0f);
        } else {
            if (f5 == 0.5f) {
                bVarM.f3528d.f(hVar, 1.0f);
                bVarM.f3528d.f(hVar2, -1.0f);
                bVarM.f3528d.f(hVar3, -1.0f);
                bVarM.f3528d.f(hVar4, 1.0f);
                if (i3 > 0 || i5 > 0) {
                    i7 = (-i3) + i5;
                    f6 = i7;
                }
            } else if (f5 <= 0.0f) {
                bVarM.f3528d.f(hVar, -1.0f);
                bVarM.f3528d.f(hVar2, 1.0f);
                f6 = i3;
            } else if (f5 >= 1.0f) {
                bVarM.f3528d.f(hVar4, -1.0f);
                bVarM.f3528d.f(hVar3, 1.0f);
                i7 = -i5;
                f6 = i7;
            } else {
                float f7 = 1.0f - f5;
                bVarM.f3528d.f(hVar, f7 * 1.0f);
                bVarM.f3528d.f(hVar2, f7 * (-1.0f));
                bVarM.f3528d.f(hVar3, (-1.0f) * f5);
                bVarM.f3528d.f(hVar4, 1.0f * f5);
                if (i3 > 0 || i5 > 0) {
                    bVarM.f3527b = (i5 * f5) + ((-i3) * f7);
                }
            }
            bVarM.f3527b = f6;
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
        if (this.f3543j + 1 >= this.f3544k || this.f3542i + 1 >= this.f3539e) {
            p();
        }
        if (bVar.f3529e) {
            z4 = false;
        } else {
            if (this.f3540f.length != 0) {
                boolean z8 = false;
                while (!z8) {
                    int iK = bVar.f3528d.k();
                    for (int i3 = 0; i3 < iK; i3++) {
                        h hVarD = bVar.f3528d.d(i3);
                        if (hVarD.c != -1 || hVarD.f3559f) {
                            bVar.c.add(hVarD);
                        }
                    }
                    int size = bVar.c.size();
                    if (size > 0) {
                        for (int i5 = 0; i5 < size; i5++) {
                            h hVar2 = bVar.c.get(i5);
                            if (hVar2.f3559f) {
                                bVar.k(this, hVar2, true);
                            } else {
                                bVar.l(this, this.f3540f[hVar2.c], true);
                            }
                        }
                        bVar.c.clear();
                    } else {
                        z8 = true;
                    }
                }
                if (bVar.f3526a != null && bVar.f3528d.k() == 0) {
                    bVar.f3529e = true;
                    this.f3536a = true;
                }
            }
            if (bVar.isEmpty()) {
                return;
            }
            float f5 = bVar.f3527b;
            if (f5 < 0.0f) {
                bVar.f3527b = f5 * (-1.0f);
                bVar.f3528d.j();
            }
            int iK2 = bVar.f3528d.k();
            h hVar3 = null;
            h hVar4 = null;
            float f6 = 0.0f;
            boolean zH = false;
            float f7 = 0.0f;
            boolean zH2 = false;
            for (int i6 = 0; i6 < iK2; i6++) {
                float fA = bVar.f3528d.a(i6);
                h hVarD2 = bVar.f3528d.d(i6);
                if (hVarD2.f3561i == 1) {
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
            if (bVar.f3528d.k() == 0) {
                bVar.f3529e = true;
            }
            if (z5) {
                if (this.f3542i + 1 >= this.f3539e) {
                    p();
                }
                h hVarA = a(3, null);
                int i7 = this.f3537b + 1;
                this.f3537b = i7;
                this.f3542i++;
                hVarA.f3556b = i7;
                ((h[]) this.l.f3532d)[i7] = hVarA;
                bVar.f3526a = hVarA;
                int i8 = this.f3543j;
                i(bVar);
                if (this.f3543j == i8 + 1) {
                    b bVar2 = (b) this.o;
                    Objects.requireNonNull(bVar2);
                    bVar2.f3526a = null;
                    bVar2.f3528d.clear();
                    for (int i9 = 0; i9 < bVar.f3528d.k(); i9++) {
                        bVar2.f3528d.i(bVar.f3528d.d(i9), bVar.f3528d.a(i9), true);
                    }
                    s(this.o);
                    if (hVarA.c == -1) {
                        if (bVar.f3526a == hVarA && (hVarI = bVar.i(null, hVarA)) != null) {
                            bVar.j(hVarI);
                        }
                        if (!bVar.f3529e) {
                            bVar.f3526a.e(this, bVar);
                        }
                        ((e) this.l.f3531b).a(bVar);
                        this.f3543j--;
                    }
                    z6 = true;
                }
                hVar = bVar.f3526a;
                if (hVar != null) {
                    z7 = false;
                    if (z7) {
                    }
                }
            } else {
                z6 = false;
                hVar = bVar.f3526a;
                if (hVar != null || (hVar.f3561i != 1 && bVar.f3527b < 0.0f)) {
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
        if (i5 == 8 && hVar2.f3559f && hVar.c == -1) {
            hVar.d(this, hVar2.f3558e + i3);
            return null;
        }
        b bVarM = m();
        boolean z4 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z4 = true;
            }
            bVarM.f3527b = i3;
        }
        if (z4) {
            bVarM.f3528d.f(hVar, 1.0f);
            bVarM.f3528d.f(hVar2, -1.0f);
        } else {
            bVarM.f3528d.f(hVar, -1.0f);
            bVarM.f3528d.f(hVar2, 1.0f);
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
            for (int i6 = 0; i6 < this.f3537b + 1; i6++) {
                h hVar2 = ((h[]) this.l.f3532d)[i6];
            }
            return;
        }
        if (i5 != -1) {
            b bVar = this.f3540f[i5];
            if (!bVar.f3529e) {
                if (bVar.f3528d.k() == 0) {
                    bVar.f3529e = true;
                } else {
                    bVarM = m();
                    if (i3 < 0) {
                        bVarM.f3527b = i3 * (-1);
                        aVar = bVarM.f3528d;
                        f5 = 1.0f;
                    } else {
                        bVarM.f3527b = i3;
                        aVar = bVarM.f3528d;
                        f5 = -1.0f;
                    }
                    aVar.f(hVar, f5);
                }
            }
            bVar.f3527b = i3;
            return;
        }
        bVarM = m();
        bVarM.f3526a = hVar;
        float f6 = i3;
        hVar.f3558e = f6;
        bVarM.f3527b = f6;
        bVarM.f3529e = true;
        c(bVarM);
    }

    public void f(h hVar, h hVar2, int i3, int i5) {
        b bVarM = m();
        h hVarN = n();
        hVarN.f3557d = 0;
        bVarM.e(hVar, hVar2, hVarN, i3);
        if (i5 != 8) {
            bVarM.f3528d.f(k(i5, null), (int) (bVarM.f3528d.e(hVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public void g(h hVar, h hVar2, int i3, int i5) {
        b bVarM = m();
        h hVarN = n();
        hVarN.f3557d = 0;
        bVarM.f(hVar, hVar2, hVarN, i3);
        if (i5 != 8) {
            bVarM.f3528d.f(k(i5, null), (int) (bVarM.f3528d.e(hVarN) * (-1.0f)));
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
        if (bVar.f3529e) {
            bVar.f3526a.d(this, bVar.f3527b);
        } else {
            b[] bVarArr = this.f3540f;
            int i5 = this.f3543j;
            bVarArr[i5] = bVar;
            h hVar = bVar.f3526a;
            hVar.c = i5;
            this.f3543j = i5 + 1;
            hVar.e(this, bVar);
        }
        if (this.f3536a) {
            int i6 = 0;
            while (i6 < this.f3543j) {
                if (this.f3540f[i6] == null) {
                    System.out.println("WTF");
                }
                b[] bVarArr2 = this.f3540f;
                if (bVarArr2[i6] != null && bVarArr2[i6].f3529e) {
                    b bVar2 = bVarArr2[i6];
                    bVar2.f3526a.d(this, bVar2.f3527b);
                    ((e) this.l.f3531b).a(bVar2);
                    this.f3540f[i6] = null;
                    int i7 = i6 + 1;
                    int i8 = i7;
                    while (true) {
                        i3 = this.f3543j;
                        if (i7 >= i3) {
                            break;
                        }
                        b[] bVarArr3 = this.f3540f;
                        int i9 = i7 - 1;
                        bVarArr3[i9] = bVarArr3[i7];
                        if (bVarArr3[i9].f3526a.c == i7) {
                            bVarArr3[i9].f3526a.c = i9;
                        }
                        i8 = i7;
                        i7++;
                    }
                    if (i8 < i3) {
                        this.f3540f[i8] = null;
                    }
                    this.f3543j = i3 - 1;
                    i6--;
                }
                i6++;
            }
            this.f3536a = false;
        }
    }

    public final void j() {
        for (int i3 = 0; i3 < this.f3543j; i3++) {
            b bVar = this.f3540f[i3];
            bVar.f3526a.f3558e = bVar.f3527b;
        }
    }

    public h k(int i3, String str) {
        if (this.f3542i + 1 >= this.f3539e) {
            p();
        }
        h hVarA = a(4, str);
        int i5 = this.f3537b + 1;
        this.f3537b = i5;
        this.f3542i++;
        hVarA.f3556b = i5;
        hVarA.f3557d = i3;
        ((h[]) this.l.f3532d)[i5] = hVarA;
        this.c.b(hVarA);
        return hVarA;
    }

    public h l(Object obj) {
        h hVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f3542i + 1 >= this.f3539e) {
            p();
        }
        if (obj instanceof q.c) {
            q.c cVar = (q.c) obj;
            hVar = cVar.f3598i;
            if (hVar == null) {
                cVar.i();
                hVar = cVar.f3598i;
            }
            int i3 = hVar.f3556b;
            if (i3 == -1 || i3 > this.f3537b || ((h[]) this.l.f3532d)[i3] == null) {
                if (i3 != -1) {
                    hVar.c();
                }
                int i5 = this.f3537b + 1;
                this.f3537b = i5;
                this.f3542i++;
                hVar.f3556b = i5;
                hVar.f3561i = 1;
                ((h[]) this.l.f3532d)[i5] = hVar;
            }
        }
        return hVar;
    }

    public b m() {
        b bVar = (b) ((e) this.l.f3531b).b();
        if (bVar == null) {
            bVar = new b(this.l);
            f3535r++;
        } else {
            bVar.f3526a = null;
            bVar.f3528d.clear();
            bVar.f3527b = 0.0f;
            bVar.f3529e = false;
        }
        h.f3554m++;
        return bVar;
    }

    public h n() {
        if (this.f3542i + 1 >= this.f3539e) {
            p();
        }
        h hVarA = a(3, null);
        int i3 = this.f3537b + 1;
        this.f3537b = i3;
        this.f3542i++;
        hVarA.f3556b = i3;
        ((h[]) this.l.f3532d)[i3] = hVarA;
        return hVarA;
    }

    public int o(Object obj) {
        h hVar = ((q.c) obj).f3598i;
        if (hVar != null) {
            return (int) (hVar.f3558e + 0.5f);
        }
        return 0;
    }

    public final void p() {
        int i3 = this.f3538d * 2;
        this.f3538d = i3;
        this.f3540f = (b[]) Arrays.copyOf(this.f3540f, i3);
        c cVar = this.l;
        cVar.f3532d = (h[]) Arrays.copyOf((h[]) cVar.f3532d, this.f3538d);
        int i5 = this.f3538d;
        this.f3541h = new boolean[i5];
        this.f3539e = i5;
        this.f3544k = i5;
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
                if (i3 >= this.f3543j) {
                    z4 = true;
                    break;
                } else if (!this.f3540f[i3].f3529e) {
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
            if (i5 >= this.f3543j) {
                z4 = false;
                break;
            }
            b[] bVarArr = this.f3540f;
            if (bVarArr[i5].f3526a.f3561i != 1 && bVarArr[i5].f3527b < 0.0f) {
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
                while (i7 < this.f3543j) {
                    b bVar = this.f3540f[i7];
                    if (bVar.f3526a.f3561i != i3 && !bVar.f3529e && bVar.f3527b < f5) {
                        int iK = bVar.f3528d.k();
                        int i11 = 0;
                        while (i11 < iK) {
                            h hVarD = bVar.f3528d.d(i11);
                            float fE = bVar.f3528d.e(hVarD);
                            if (fE > f5) {
                                for (int i12 = 0; i12 < 9; i12++) {
                                    float f7 = hVarD.g[i12] / fE;
                                    if ((f7 < f6 && i12 == i10) || i12 > i10) {
                                        i9 = hVarD.f3556b;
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
                    b bVar2 = this.f3540f[i8];
                    bVar2.f3526a.c = -1;
                    bVar2.j(((h[]) this.l.f3532d)[i9]);
                    h hVar = bVar2.f3526a;
                    hVar.c = i8;
                    hVar.e(this, bVar2);
                } else {
                    z5 = true;
                }
                if (i6 > this.f3542i / 2) {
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
        for (int i3 = 0; i3 < this.f3542i; i3++) {
            this.f3541h[i3] = false;
        }
        boolean z4 = false;
        int i5 = 0;
        while (!z4) {
            i5++;
            if (i5 >= this.f3542i * 2) {
                return i5;
            }
            h hVar = ((b) aVar).f3526a;
            if (hVar != null) {
                this.f3541h[hVar.f3556b] = true;
            }
            h hVarA = aVar.a(this, this.f3541h);
            if (hVarA != null) {
                boolean[] zArr = this.f3541h;
                int i6 = hVarA.f3556b;
                if (zArr[i6]) {
                    return i5;
                }
                zArr[i6] = true;
            }
            if (hVarA != null) {
                float f5 = Float.MAX_VALUE;
                int i7 = -1;
                for (int i8 = 0; i8 < this.f3543j; i8++) {
                    b bVar = this.f3540f[i8];
                    if (bVar.f3526a.f3561i != 1 && !bVar.f3529e && bVar.f3528d.g(hVarA)) {
                        float fE = bVar.f3528d.e(hVarA);
                        if (fE < 0.0f) {
                            float f6 = (-bVar.f3527b) / fE;
                            if (f6 < f5) {
                                i7 = i8;
                                f5 = f6;
                            }
                        }
                    }
                }
                if (i7 > -1) {
                    b bVar2 = this.f3540f[i7];
                    bVar2.f3526a.c = -1;
                    bVar2.j(hVarA);
                    h hVar2 = bVar2.f3526a;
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
        for (int i3 = 0; i3 < this.f3543j; i3++) {
            b bVar = this.f3540f[i3];
            if (bVar != null) {
                ((e) this.l.f3531b).a(bVar);
            }
            this.f3540f[i3] = null;
        }
    }

    public void u() {
        c cVar;
        int i3 = 0;
        while (true) {
            cVar = this.l;
            Object obj = cVar.f3532d;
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
        h[] hVarArr = this.f3545m;
        int length = this.f3546n;
        Objects.requireNonNull(eVar);
        if (length > hVarArr.length) {
            length = hVarArr.length;
        }
        for (int i5 = 0; i5 < length; i5++) {
            h hVar2 = hVarArr[i5];
            int i6 = eVar.c;
            Object[] objArr = eVar.f3548b;
            if (i6 < objArr.length) {
                objArr[i6] = hVar2;
                eVar.c = i6 + 1;
            }
        }
        this.f3546n = 0;
        Arrays.fill((h[]) this.l.f3532d, (Object) null);
        this.f3537b = 0;
        this.c.clear();
        this.f3542i = 1;
        for (int i7 = 0; i7 < this.f3543j; i7++) {
            b[] bVarArr = this.f3540f;
            if (bVarArr[i7] != null) {
                Objects.requireNonNull(bVarArr[i7]);
            }
        }
        t();
        this.f3543j = 0;
        this.o = new b(this.l);
    }
}
