package q;

import q.c;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {
    public int n0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f3589o0 = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f3590p0 = 0;
    public boolean q0 = false;

    @Override // q.d
    public boolean A() {
        return this.q0;
    }

    public boolean Q() {
        int i3;
        c cVarI;
        c cVarI2;
        c cVarI3;
        int i5;
        int i6;
        c.a aVar = c.a.BOTTOM;
        c.a aVar2 = c.a.TOP;
        c.a aVar3 = c.a.RIGHT;
        c.a aVar4 = c.a.LEFT;
        int i7 = 0;
        boolean z4 = true;
        while (true) {
            i3 = this.f3668m0;
            if (i7 >= i3) {
                break;
            }
            d dVar = this.f3667l0[i7];
            if ((this.f3589o0 || dVar.e()) && ((((i5 = this.n0) == 0 || i5 == 1) && !dVar.z()) || (((i6 = this.n0) == 2 || i6 == 3) && !dVar.A()))) {
                z4 = false;
            }
            i7++;
        }
        if (!z4 || i3 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z5 = false;
        for (int i8 = 0; i8 < this.f3668m0; i8++) {
            d dVar2 = this.f3667l0[i8];
            if (this.f3589o0 || dVar2.e()) {
                if (!z5) {
                    int i9 = this.n0;
                    if (i9 == 0) {
                        cVarI3 = dVar2.i(aVar4);
                    } else if (i9 == 1) {
                        cVarI3 = dVar2.i(aVar3);
                    } else if (i9 == 2) {
                        cVarI3 = dVar2.i(aVar2);
                    } else {
                        if (i9 == 3) {
                            cVarI3 = dVar2.i(aVar);
                        }
                        z5 = true;
                    }
                    iMax = cVarI3.c();
                    z5 = true;
                }
                int i10 = this.n0;
                if (i10 == 0) {
                    cVarI2 = dVar2.i(aVar4);
                } else {
                    if (i10 == 1) {
                        cVarI = dVar2.i(aVar3);
                    } else if (i10 == 2) {
                        cVarI2 = dVar2.i(aVar2);
                    } else if (i10 == 3) {
                        cVarI = dVar2.i(aVar);
                    }
                    iMax = Math.max(iMax, cVarI.c());
                }
                iMax = Math.min(iMax, cVarI2.c());
            }
        }
        int i11 = iMax + this.f3590p0;
        int i12 = this.n0;
        if (i12 == 0 || i12 == 1) {
            F(i11, i11);
        } else {
            G(i11, i11);
        }
        this.q0 = true;
        return true;
    }

    public int R() {
        int i3 = this.n0;
        if (i3 == 0 || i3 == 1) {
            return 0;
        }
        return (i3 == 2 || i3 == 3) ? 1 : -1;
    }

    @Override // q.d
    public void d(p.d dVar, boolean z4) {
        c[] cVarArr;
        boolean z5;
        p.h hVar;
        c cVar;
        int i3;
        int i5;
        int i6;
        p.h hVar2;
        int i7;
        c[] cVarArr2 = this.L;
        cVarArr2[0] = this.D;
        cVarArr2[2] = this.E;
        cVarArr2[1] = this.F;
        cVarArr2[3] = this.G;
        int i8 = 0;
        while (true) {
            cVarArr = this.L;
            if (i8 >= cVarArr.length) {
                break;
            }
            cVarArr[i8].f3612i = dVar.l(cVarArr[i8]);
            i8++;
        }
        int i9 = this.n0;
        if (i9 < 0 || i9 >= 4) {
            return;
        }
        c cVar2 = cVarArr[i9];
        if (!this.q0) {
            Q();
        }
        if (this.q0) {
            this.q0 = false;
            int i10 = this.n0;
            if (i10 == 0 || i10 == 1) {
                dVar.e(this.D.f3612i, this.U);
                hVar2 = this.F.f3612i;
                i7 = this.U;
            } else {
                if (i10 != 2 && i10 != 3) {
                    return;
                }
                dVar.e(this.E.f3612i, this.V);
                hVar2 = this.G.f3612i;
                i7 = this.V;
            }
            dVar.e(hVar2, i7);
            return;
        }
        for (int i11 = 0; i11 < this.f3668m0; i11++) {
            d dVar2 = this.f3667l0[i11];
            if ((this.f3589o0 || dVar2.e()) && ((((i5 = this.n0) == 0 || i5 == 1) && dVar2.m() == 3 && dVar2.D.f3610f != null && dVar2.F.f3610f != null) || (((i6 = this.n0) == 2 || i6 == 3) && dVar2.q() == 3 && dVar2.E.f3610f != null && dVar2.G.f3610f != null))) {
                z5 = true;
                break;
            }
        }
        z5 = false;
        boolean z6 = this.D.e() || this.F.e();
        boolean z7 = this.E.e() || this.G.e();
        int i12 = !z5 && (((i3 = this.n0) == 0 && z6) || ((i3 == 2 && z7) || ((i3 == 1 && z6) || (i3 == 3 && z7)))) ? 5 : 4;
        for (int i13 = 0; i13 < this.f3668m0; i13++) {
            d dVar3 = this.f3667l0[i13];
            if (this.f3589o0 || dVar3.e()) {
                p.h hVarL = dVar.l(dVar3.L[this.n0]);
                c[] cVarArr3 = dVar3.L;
                int i14 = this.n0;
                cVarArr3[i14].f3612i = hVarL;
                int i15 = (cVarArr3[i14].f3610f == null || cVarArr3[i14].f3610f.f3608d != this) ? 0 : cVarArr3[i14].g + 0;
                if (i14 == 0 || i14 == 2) {
                    p.h hVar3 = cVar2.f3612i;
                    int i16 = this.f3590p0 - i15;
                    p.b bVarM = dVar.m();
                    p.h hVarN = dVar.n();
                    hVarN.f3571d = 0;
                    bVarM.f(hVar3, hVarL, hVarN, i16);
                    dVar.c(bVarM);
                } else {
                    p.h hVar4 = cVar2.f3612i;
                    int i17 = this.f3590p0 + i15;
                    p.b bVarM2 = dVar.m();
                    p.h hVarN2 = dVar.n();
                    hVarN2.f3571d = 0;
                    bVarM2.e(hVar4, hVarL, hVarN2, i17);
                    dVar.c(bVarM2);
                }
                dVar.d(cVar2.f3612i, hVarL, this.f3590p0 + i15, i12);
            }
        }
        int i18 = this.n0;
        if (i18 == 0) {
            dVar.d(this.F.f3612i, this.D.f3612i, 0, 8);
            dVar.d(this.D.f3612i, this.P.F.f3612i, 0, 4);
            hVar = this.D.f3612i;
            cVar = this.P.D;
        } else if (i18 == 1) {
            dVar.d(this.D.f3612i, this.F.f3612i, 0, 8);
            dVar.d(this.D.f3612i, this.P.D.f3612i, 0, 4);
            hVar = this.D.f3612i;
            cVar = this.P.F;
        } else if (i18 == 2) {
            dVar.d(this.G.f3612i, this.E.f3612i, 0, 8);
            dVar.d(this.E.f3612i, this.P.G.f3612i, 0, 4);
            hVar = this.E.f3612i;
            cVar = this.P.E;
        } else {
            if (i18 != 3) {
                return;
            }
            dVar.d(this.E.f3612i, this.G.f3612i, 0, 8);
            dVar.d(this.E.f3612i, this.P.E.f3612i, 0, 4);
            hVar = this.E.f3612i;
            cVar = this.P.G;
        }
        dVar.d(hVar, cVar.f3612i, 0, 0);
    }

    @Override // q.d
    public boolean e() {
        return true;
    }

    @Override // q.d
    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("[Barrier] ");
        sbL.append(this.f3626d0);
        sbL.append(" {");
        String string = sbL.toString();
        for (int i3 = 0; i3 < this.f3668m0; i3++) {
            d dVar = this.f3667l0[i3];
            if (i3 > 0) {
                string = androidx.activity.result.a.i(string, ", ");
            }
            StringBuilder sbL2 = androidx.activity.result.a.l(string);
            sbL2.append(dVar.f3626d0);
            string = sbL2.toString();
        }
        return androidx.activity.result.a.i(string, "}");
    }

    @Override // q.d
    public boolean z() {
        return this.q0;
    }
}
