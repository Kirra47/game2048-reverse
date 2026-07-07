package r;

import java.util.List;
import q.c;

/* JADX INFO: loaded from: classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f3784k = new int[2];

    public l(q.d dVar) {
        super(dVar);
        this.f3798h.f3776e = 4;
        this.f3799i.f3776e = 5;
        this.f3797f = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0255, code lost:
    
        if (r15 != 1) goto L127;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0143  */
    @Override // r.p, r.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        float f5;
        int iG;
        int iG2;
        float f6;
        int iG3;
        int iG4;
        float f7;
        float f8;
        if (p.g.b(this.f3800j) == 3) {
            q.d dVar2 = this.f3794b;
            l(dVar2.D, dVar2.F, 0);
            return;
        }
        g gVar = this.f3796e;
        if (!gVar.f3780j && this.f3795d == 3) {
            q.d dVar3 = this.f3794b;
            int i3 = dVar3.l;
            if (i3 == 2) {
                q.d dVar4 = dVar3.P;
                if (dVar4 != null) {
                    if (dVar4.f3625d.f3796e.f3780j) {
                        f5 = r2.g * dVar3.f3643q;
                        iG = (int) (f5 + 0.5f);
                    }
                }
            } else if (i3 == 3) {
                int i5 = dVar3.f3640m;
                if (i5 == 0 || i5 == 3) {
                    n nVar = dVar3.f3627e;
                    f fVar = nVar.f3798h;
                    f fVar2 = nVar.f3799i;
                    boolean z4 = dVar3.D.f3610f != null;
                    boolean z5 = dVar3.E.f3610f != null;
                    boolean z6 = dVar3.F.f3610f != null;
                    boolean z7 = dVar3.G.f3610f != null;
                    int i6 = dVar3.T;
                    if (z4 && z5 && z6 && z7) {
                        float f9 = dVar3.S;
                        if (fVar.f3780j && fVar2.f3780j) {
                            f fVar3 = this.f3798h;
                            if (fVar3.c && this.f3799i.c) {
                                int i7 = fVar3.l.get(0).g + this.f3798h.f3777f;
                                int i8 = this.f3799i.l.get(0).g - this.f3799i.f3777f;
                                int i9 = fVar.g + fVar.f3777f;
                                int i10 = fVar2.g - fVar2.f3777f;
                                int[] iArr = f3784k;
                                m(iArr, i7, i8, i9, i10, f9, i6);
                                this.f3796e.c(iArr[0]);
                                this.f3794b.f3627e.f3796e.c(iArr[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f3798h;
                        if (fVar4.f3780j) {
                            f fVar5 = this.f3799i;
                            if (!fVar5.f3780j) {
                                f8 = f9;
                            } else {
                                if (!fVar.c || !fVar2.c) {
                                    return;
                                }
                                int i11 = fVar4.g + fVar4.f3777f;
                                int i12 = fVar5.g - fVar5.f3777f;
                                int i13 = fVar.l.get(0).g + fVar.f3777f;
                                int i14 = fVar2.l.get(0).g - fVar2.f3777f;
                                int[] iArr2 = f3784k;
                                f8 = f9;
                                m(iArr2, i11, i12, i13, i14, f9, i6);
                                this.f3796e.c(iArr2[0]);
                                this.f3794b.f3627e.f3796e.c(iArr2[1]);
                            }
                            f fVar6 = this.f3798h;
                            if (!fVar6.c || !this.f3799i.c || !fVar.c || !fVar2.c) {
                                return;
                            }
                            int i15 = fVar6.l.get(0).g + this.f3798h.f3777f;
                            int i16 = this.f3799i.l.get(0).g - this.f3799i.f3777f;
                            int i17 = fVar.l.get(0).g + fVar.f3777f;
                            int i18 = fVar2.l.get(0).g - fVar2.f3777f;
                            int[] iArr3 = f3784k;
                            m(iArr3, i15, i16, i17, i18, f8, i6);
                            this.f3796e.c(iArr3[0]);
                            gVar = this.f3794b.f3627e.f3796e;
                            iG = iArr3[1];
                        }
                    } else if (z4 && z6) {
                        f fVar7 = this.f3798h;
                        if (!fVar7.c || !this.f3799i.c) {
                            return;
                        }
                        float f10 = dVar3.S;
                        int i19 = fVar7.l.get(0).g + this.f3798h.f3777f;
                        int i20 = this.f3799i.l.get(0).g - this.f3799i.f3777f;
                        if (i6 == -1 || i6 == 0) {
                            iG3 = g(i20 - i19, 0);
                            int i21 = (int) ((iG3 * f10) + 0.5f);
                            iG4 = g(i21, 1);
                            if (i21 != iG4) {
                                f7 = iG4 / f10;
                                iG3 = (int) (f7 + 0.5f);
                            }
                            this.f3796e.c(iG3);
                            this.f3794b.f3627e.f3796e.c(iG4);
                        } else if (i6 == 1) {
                            iG3 = g(i20 - i19, 0);
                            int i22 = (int) ((iG3 / f10) + 0.5f);
                            iG4 = g(i22, 1);
                            if (i22 != iG4) {
                                f7 = iG4 * f10;
                                iG3 = (int) (f7 + 0.5f);
                            }
                            this.f3796e.c(iG3);
                            this.f3794b.f3627e.f3796e.c(iG4);
                        }
                    } else if (z5 && z7) {
                        if (!fVar.c || !fVar2.c) {
                            return;
                        }
                        float f11 = dVar3.S;
                        int i23 = fVar.l.get(0).g + fVar.f3777f;
                        int i24 = fVar2.l.get(0).g - fVar2.f3777f;
                        if (i6 == -1) {
                            iG = g(i24 - i23, 1);
                            int i25 = (int) ((iG / f11) + 0.5f);
                            iG2 = g(i25, 0);
                            if (i25 != iG2) {
                                f6 = iG2 * f11;
                                iG = (int) (f6 + 0.5f);
                            }
                            this.f3796e.c(iG2);
                            gVar = this.f3794b.f3627e.f3796e;
                        } else if (i6 == 0) {
                            iG = g(i24 - i23, 1);
                            int i26 = (int) ((iG * f11) + 0.5f);
                            iG2 = g(i26, 0);
                            if (i26 != iG2) {
                                f6 = iG2 / f11;
                                iG = (int) (f6 + 0.5f);
                            }
                            this.f3796e.c(iG2);
                            gVar = this.f3794b.f3627e.f3796e;
                        }
                    }
                } else {
                    int i27 = dVar3.T;
                    if (i27 == -1) {
                        f5 = dVar3.f3627e.f3796e.g * dVar3.S;
                        iG = (int) (f5 + 0.5f);
                    } else if (i27 != 0) {
                        if (i27 != 1) {
                            iG = 0;
                        }
                        f5 = dVar3.f3627e.f3796e.g * dVar3.S;
                        iG = (int) (f5 + 0.5f);
                    } else {
                        f5 = dVar3.f3627e.f3796e.g / dVar3.S;
                        iG = (int) (f5 + 0.5f);
                    }
                }
            }
            gVar.c(iG);
        }
        f fVar8 = this.f3798h;
        if (fVar8.c) {
            f fVar9 = this.f3799i;
            if (fVar9.c) {
                if (fVar8.f3780j && fVar9.f3780j && this.f3796e.f3780j) {
                    return;
                }
                if (!this.f3796e.f3780j && this.f3795d == 3) {
                    q.d dVar5 = this.f3794b;
                    if (dVar5.l == 0 && !dVar5.w()) {
                        f fVar10 = this.f3798h.l.get(0);
                        f fVar11 = this.f3799i.l.get(0);
                        int i28 = fVar10.g;
                        f fVar12 = this.f3798h;
                        int i29 = i28 + fVar12.f3777f;
                        int i30 = fVar11.g + this.f3799i.f3777f;
                        fVar12.c(i29);
                        this.f3799i.c(i30);
                        this.f3796e.c(i30 - i29);
                        return;
                    }
                }
                if (!this.f3796e.f3780j && this.f3795d == 3 && this.f3793a == 1 && this.f3798h.l.size() > 0 && this.f3799i.l.size() > 0) {
                    int iMin = Math.min((this.f3799i.l.get(0).g + this.f3799i.f3777f) - (this.f3798h.l.get(0).g + this.f3798h.f3777f), this.f3796e.f3782m);
                    q.d dVar6 = this.f3794b;
                    int i31 = dVar6.f3642p;
                    int iMax = Math.max(dVar6.o, iMin);
                    if (i31 > 0) {
                        iMax = Math.min(i31, iMax);
                    }
                    this.f3796e.c(iMax);
                }
                if (this.f3796e.f3780j) {
                    f fVar13 = this.f3798h.l.get(0);
                    f fVar14 = this.f3799i.l.get(0);
                    int i32 = fVar13.g;
                    f fVar15 = this.f3798h;
                    int i33 = fVar15.f3777f + i32;
                    int i34 = fVar14.g;
                    int i35 = this.f3799i.f3777f + i34;
                    float f12 = this.f3794b.Z;
                    if (fVar13 == fVar14) {
                        f12 = 0.5f;
                    } else {
                        i32 = i33;
                        i34 = i35;
                    }
                    fVar15.c((int) ((((i34 - i32) - this.f3796e.g) * f12) + i32 + 0.5f));
                    this.f3799i.c(this.f3798h.g + this.f3796e.g);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01d3  */
    @Override // r.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        q.d dVar;
        q.d dVar2;
        f fVar;
        q.c cVar;
        List<d> list;
        d dVar3;
        f fVar2;
        f fVar3;
        f fVar4;
        int i3;
        q.d dVar4;
        q.d dVar5 = this.f3794b;
        if (dVar5.f3620a) {
            this.f3796e.c(dVar5.r());
        }
        if (!this.f3796e.f3780j) {
            int iM = this.f3794b.m();
            this.f3795d = iM;
            if (iM != 3) {
                if (iM == 4 && (((dVar4 = this.f3794b.P) != null && dVar4.m() == 1) || dVar4.m() == 4)) {
                    int iR = (dVar4.r() - this.f3794b.D.d()) - this.f3794b.F.d();
                    b(this.f3798h, dVar4.f3625d.f3798h, this.f3794b.D.d());
                    b(this.f3799i, dVar4.f3625d.f3799i, -this.f3794b.F.d());
                    this.f3796e.c(iR);
                    return;
                }
                if (this.f3795d == 1) {
                    this.f3796e.c(this.f3794b.r());
                }
            }
        } else if (this.f3795d == 4 && (((dVar = this.f3794b.P) != null && dVar.m() == 1) || dVar.m() == 4)) {
            b(this.f3798h, dVar.f3625d.f3798h, this.f3794b.D.d());
            b(this.f3799i, dVar.f3625d.f3799i, -this.f3794b.F.d());
            return;
        }
        g gVar = this.f3796e;
        if (gVar.f3780j) {
            q.d dVar6 = this.f3794b;
            if (dVar6.f3620a) {
                q.c[] cVarArr = dVar6.L;
                if (cVarArr[0].f3610f == null || cVarArr[1].f3610f == null) {
                    if (cVarArr[0].f3610f != null) {
                        f fVarH = h(cVarArr[0]);
                        if (fVarH == null) {
                            return;
                        }
                        f fVar5 = this.f3798h;
                        int iD = this.f3794b.L[0].d();
                        fVar5.l.add(fVarH);
                        fVar5.f3777f = iD;
                        fVarH.f3781k.add(fVar5);
                    } else {
                        if (cVarArr[1].f3610f != null) {
                            f fVarH2 = h(cVarArr[1]);
                            if (fVarH2 != null) {
                                f fVar6 = this.f3799i;
                                int i5 = -this.f3794b.L[1].d();
                                fVar6.l.add(fVarH2);
                                fVar6.f3777f = i5;
                                fVarH2.f3781k.add(fVar6);
                                fVar3 = this.f3798h;
                                fVar4 = this.f3799i;
                                i3 = -this.f3796e.g;
                                b(fVar3, fVar4, i3);
                                return;
                            }
                            return;
                        }
                        if ((dVar6 instanceof q.g) || dVar6.P == null || dVar6.i(c.a.CENTER).f3610f != null) {
                            return;
                        }
                        q.d dVar7 = this.f3794b;
                        b(this.f3798h, dVar7.P.f3625d.f3798h, dVar7.s());
                    }
                    fVar3 = this.f3799i;
                    fVar4 = this.f3798h;
                    i3 = this.f3796e.g;
                    b(fVar3, fVar4, i3);
                    return;
                }
                if (!dVar6.w()) {
                    f fVarH3 = h(this.f3794b.L[0]);
                    if (fVarH3 != null) {
                        f fVar7 = this.f3798h;
                        int iD2 = this.f3794b.L[0].d();
                        fVar7.l.add(fVarH3);
                        fVar7.f3777f = iD2;
                        fVarH3.f3781k.add(fVar7);
                    }
                    f fVarH4 = h(this.f3794b.L[1]);
                    if (fVarH4 != null) {
                        f fVar8 = this.f3799i;
                        int i6 = -this.f3794b.L[1].d();
                        fVar8.l.add(fVarH4);
                        fVar8.f3777f = i6;
                        fVarH4.f3781k.add(fVar8);
                    }
                    this.f3798h.f3774b = true;
                    this.f3799i.f3774b = true;
                    return;
                }
                this.f3798h.f3777f = this.f3794b.L[0].d();
                fVar = this.f3799i;
                cVar = this.f3794b.L[1];
            } else {
                if (this.f3795d == 3) {
                    q.d dVar8 = this.f3794b;
                    int i7 = dVar8.l;
                    if (i7 == 2) {
                        q.d dVar9 = dVar8.P;
                        if (dVar9 != null) {
                            g gVar2 = dVar9.f3627e.f3796e;
                            gVar.l.add(gVar2);
                            gVar2.f3781k.add(this.f3796e);
                            g gVar3 = this.f3796e;
                            gVar3.f3774b = true;
                            gVar3.f3781k.add(this.f3798h);
                            list = this.f3796e.f3781k;
                            dVar3 = this.f3799i;
                            list.add(dVar3);
                        }
                    } else if (i7 == 3) {
                        if (dVar8.f3640m == 3) {
                            this.f3798h.f3773a = this;
                            this.f3799i.f3773a = this;
                            n nVar = dVar8.f3627e;
                            nVar.f3798h.f3773a = this;
                            nVar.f3799i.f3773a = this;
                            gVar.f3773a = this;
                            if (dVar8.x()) {
                                this.f3796e.l.add(this.f3794b.f3627e.f3796e);
                                this.f3794b.f3627e.f3796e.f3781k.add(this.f3796e);
                                n nVar2 = this.f3794b.f3627e;
                                nVar2.f3796e.f3773a = this;
                                this.f3796e.l.add(nVar2.f3798h);
                                this.f3796e.l.add(this.f3794b.f3627e.f3799i);
                                this.f3794b.f3627e.f3798h.f3781k.add(this.f3796e);
                                list = this.f3794b.f3627e.f3799i.f3781k;
                                dVar3 = this.f3796e;
                                list.add(dVar3);
                            } else if (this.f3794b.w()) {
                                this.f3794b.f3627e.f3796e.l.add(this.f3796e);
                                list = this.f3796e.f3781k;
                                dVar3 = this.f3794b.f3627e.f3796e;
                                list.add(dVar3);
                            } else {
                                fVar2 = this.f3794b.f3627e.f3796e;
                            }
                        } else {
                            g gVar4 = dVar8.f3627e.f3796e;
                            gVar.l.add(gVar4);
                            gVar4.f3781k.add(this.f3796e);
                            this.f3794b.f3627e.f3798h.f3781k.add(this.f3796e);
                            this.f3794b.f3627e.f3799i.f3781k.add(this.f3796e);
                            g gVar5 = this.f3796e;
                            gVar5.f3774b = true;
                            gVar5.f3781k.add(this.f3798h);
                            this.f3796e.f3781k.add(this.f3799i);
                            this.f3798h.l.add(this.f3796e);
                            fVar2 = this.f3799i;
                        }
                        list = fVar2.l;
                        dVar3 = this.f3796e;
                        list.add(dVar3);
                    }
                }
                q.d dVar10 = this.f3794b;
                q.c[] cVarArr2 = dVar10.L;
                if (cVarArr2[0].f3610f == null || cVarArr2[1].f3610f == null) {
                    if (cVarArr2[0].f3610f != null) {
                        f fVarH5 = h(cVarArr2[0]);
                        if (fVarH5 == null) {
                            return;
                        }
                        f fVar9 = this.f3798h;
                        int iD3 = this.f3794b.L[0].d();
                        fVar9.l.add(fVarH5);
                        fVar9.f3777f = iD3;
                        fVarH5.f3781k.add(fVar9);
                    } else {
                        if (cVarArr2[1].f3610f != null) {
                            f fVarH6 = h(cVarArr2[1]);
                            if (fVarH6 != null) {
                                f fVar10 = this.f3799i;
                                int i8 = -this.f3794b.L[1].d();
                                fVar10.l.add(fVarH6);
                                fVar10.f3777f = i8;
                                fVarH6.f3781k.add(fVar10);
                                c(this.f3798h, this.f3799i, -1, this.f3796e);
                                return;
                            }
                            return;
                        }
                        if ((dVar10 instanceof q.g) || (dVar2 = dVar10.P) == null) {
                            return;
                        } else {
                            b(this.f3798h, dVar2.f3625d.f3798h, dVar10.s());
                        }
                    }
                    c(this.f3799i, this.f3798h, 1, this.f3796e);
                    return;
                }
                if (!dVar10.w()) {
                    f fVarH7 = h(this.f3794b.L[0]);
                    f fVarH8 = h(this.f3794b.L[1]);
                    fVarH7.f3781k.add(this);
                    if (fVarH7.f3780j) {
                        a(this);
                    }
                    fVarH8.f3781k.add(this);
                    if (fVarH8.f3780j) {
                        a(this);
                    }
                    this.f3800j = 4;
                    return;
                }
                this.f3798h.f3777f = this.f3794b.L[0].d();
                fVar = this.f3799i;
                cVar = this.f3794b.L[1];
            }
        }
        fVar.f3777f = -cVar.d();
    }

    @Override // r.p
    public void e() {
        f fVar = this.f3798h;
        if (fVar.f3780j) {
            this.f3794b.U = fVar.g;
        }
    }

    @Override // r.p
    public void f() {
        this.c = null;
        this.f3798h.b();
        this.f3799i.b();
        this.f3796e.b();
        this.g = false;
    }

    @Override // r.p
    public boolean k() {
        return this.f3795d != 3 || this.f3794b.l == 0;
    }

    public final void m(int[] iArr, int i3, int i5, int i6, int i7, float f5, int i8) {
        int i9 = i5 - i3;
        int i10 = i7 - i6;
        if (i8 != -1) {
            if (i8 == 0) {
                iArr[0] = (int) ((i10 * f5) + 0.5f);
                iArr[1] = i10;
                return;
            } else {
                if (i8 != 1) {
                    return;
                }
                iArr[0] = i9;
                iArr[1] = (int) ((i9 * f5) + 0.5f);
                return;
            }
        }
        int i11 = (int) ((i10 * f5) + 0.5f);
        int i12 = (int) ((i9 / f5) + 0.5f);
        if (i11 <= i9) {
            iArr[0] = i11;
            iArr[1] = i10;
        } else if (i12 <= i10) {
            iArr[0] = i9;
            iArr[1] = i12;
        }
    }

    public void n() {
        this.g = false;
        this.f3798h.b();
        this.f3798h.f3780j = false;
        this.f3799i.b();
        this.f3799i.f3780j = false;
        this.f3796e.f3780j = false;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("HorizontalRun ");
        sbL.append(this.f3794b.f3626d0);
        return sbL.toString();
    }
}
