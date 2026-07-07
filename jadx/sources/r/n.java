package r;

import java.util.List;
import q.c;

/* JADX INFO: loaded from: classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f3773k;
    public g l;

    public n(q.d dVar) {
        super(dVar);
        f fVar = new f(this);
        this.f3773k = fVar;
        this.l = null;
        this.f3784h.f3762e = 6;
        this.f3785i.f3762e = 7;
        fVar.f3762e = 8;
        this.f3783f = 1;
    }

    @Override // r.p, r.d
    public void a(d dVar) {
        float f5;
        int i3;
        if (p.g.b(this.f3786j) == 3) {
            q.d dVar2 = this.f3780b;
            l(dVar2.E, dVar2.G, 1);
            return;
        }
        g gVar = this.f3782e;
        if (gVar.c && !gVar.f3766j && this.f3781d == 3) {
            q.d dVar3 = this.f3780b;
            int i5 = dVar3.f3626m;
            if (i5 == 2) {
                q.d dVar4 = dVar3.P;
                if (dVar4 != null) {
                    if (dVar4.f3613e.f3782e.f3766j) {
                        f5 = r5.g * dVar3.t;
                        i3 = (int) (f5 + 0.5f);
                    }
                }
            } else if (i5 == 3) {
                if (dVar3.f3611d.f3782e.f3766j) {
                    int i6 = dVar3.T;
                    if (i6 == -1) {
                        f5 = r5.g / dVar3.S;
                        i3 = (int) (f5 + 0.5f);
                    } else if (i6 != 0) {
                        if (i6 != 1) {
                            i3 = 0;
                        }
                        f5 = r5.g / dVar3.S;
                        i3 = (int) (f5 + 0.5f);
                    } else {
                        f5 = r5.g * dVar3.S;
                        i3 = (int) (f5 + 0.5f);
                    }
                }
            }
            gVar.c(i3);
        }
        f fVar = this.f3784h;
        if (fVar.c) {
            f fVar2 = this.f3785i;
            if (fVar2.c) {
                if (fVar.f3766j && fVar2.f3766j && this.f3782e.f3766j) {
                    return;
                }
                if (!this.f3782e.f3766j && this.f3781d == 3) {
                    q.d dVar5 = this.f3780b;
                    if (dVar5.l == 0 && !dVar5.x()) {
                        f fVar3 = this.f3784h.l.get(0);
                        f fVar4 = this.f3785i.l.get(0);
                        int i7 = fVar3.g;
                        f fVar5 = this.f3784h;
                        int i8 = i7 + fVar5.f3763f;
                        int i9 = fVar4.g + this.f3785i.f3763f;
                        fVar5.c(i8);
                        this.f3785i.c(i9);
                        this.f3782e.c(i9 - i8);
                        return;
                    }
                }
                if (!this.f3782e.f3766j && this.f3781d == 3 && this.f3779a == 1 && this.f3784h.l.size() > 0 && this.f3785i.l.size() > 0) {
                    f fVar6 = this.f3784h.l.get(0);
                    int i10 = (this.f3785i.l.get(0).g + this.f3785i.f3763f) - (fVar6.g + this.f3784h.f3763f);
                    g gVar2 = this.f3782e;
                    int i11 = gVar2.f3768m;
                    if (i10 < i11) {
                        gVar2.c(i10);
                    } else {
                        gVar2.c(i11);
                    }
                }
                if (this.f3782e.f3766j && this.f3784h.l.size() > 0 && this.f3785i.l.size() > 0) {
                    f fVar7 = this.f3784h.l.get(0);
                    f fVar8 = this.f3785i.l.get(0);
                    int i12 = fVar7.g;
                    f fVar9 = this.f3784h;
                    int i13 = fVar9.f3763f + i12;
                    int i14 = fVar8.g;
                    int i15 = this.f3785i.f3763f + i14;
                    float f6 = this.f3780b.f3607a0;
                    if (fVar7 == fVar8) {
                        f6 = 0.5f;
                    } else {
                        i12 = i13;
                        i14 = i15;
                    }
                    fVar9.c((int) ((((i14 - i12) - this.f3782e.g) * f6) + i12 + 0.5f));
                    this.f3785i.c(this.f3784h.g + this.f3782e.g);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0309, code lost:
    
        if (r9.f3780b.f3635y != false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0395, code lost:
    
        if (r9.f3780b.f3635y != false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0397, code lost:
    
        r0 = r9.f3773k;
        r1 = r9.f3784h;
        r3 = r9.l;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x040c A[PHI: r0
      0x040c: PHI (r0v30 r.l) = (r0v17 r.l), (r0v44 r.l) binds: [B:158:0x040a, B:131:0x035c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    @Override // r.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        q.d dVar;
        q.d dVar2;
        l lVar;
        f fVar;
        f fVar2;
        g gVar;
        List<d> list;
        q.d dVar3;
        q.d dVar4;
        q.d dVar5 = this.f3780b;
        if (dVar5.f3606a) {
            this.f3782e.c(dVar5.l());
        }
        if (!this.f3782e.f3766j) {
            this.f3781d = this.f3780b.q();
            if (this.f3780b.f3635y) {
                this.l = new a(this);
            }
            int i3 = this.f3781d;
            if (i3 != 3) {
                if (i3 == 4 && (dVar4 = this.f3780b.P) != null && dVar4.q() == 1) {
                    int iL = (dVar4.l() - this.f3780b.E.d()) - this.f3780b.G.d();
                    b(this.f3784h, dVar4.f3613e.f3784h, this.f3780b.E.d());
                    b(this.f3785i, dVar4.f3613e.f3785i, -this.f3780b.G.d());
                    this.f3782e.c(iL);
                    return;
                }
                if (this.f3781d == 1) {
                    this.f3782e.c(this.f3780b.l());
                }
            }
        } else if (this.f3781d == 4 && (dVar = this.f3780b.P) != null && dVar.q() == 1) {
            b(this.f3784h, dVar.f3613e.f3784h, this.f3780b.E.d());
            b(this.f3785i, dVar.f3613e.f3785i, -this.f3780b.G.d());
            return;
        }
        g gVar2 = this.f3782e;
        boolean z4 = gVar2.f3766j;
        if (z4) {
            q.d dVar6 = this.f3780b;
            if (dVar6.f3606a) {
                q.c[] cVarArr = dVar6.L;
                if (cVarArr[2].f3596f != null && cVarArr[3].f3596f != null) {
                    if (dVar6.x()) {
                        this.f3784h.f3763f = this.f3780b.L[2].d();
                        this.f3785i.f3763f = -this.f3780b.L[3].d();
                    } else {
                        f fVarH = h(this.f3780b.L[2]);
                        if (fVarH != null) {
                            f fVar3 = this.f3784h;
                            int iD = this.f3780b.L[2].d();
                            fVar3.l.add(fVarH);
                            fVar3.f3763f = iD;
                            fVarH.f3767k.add(fVar3);
                        }
                        f fVarH2 = h(this.f3780b.L[3]);
                        if (fVarH2 != null) {
                            f fVar4 = this.f3785i;
                            int i5 = -this.f3780b.L[3].d();
                            fVar4.l.add(fVarH2);
                            fVar4.f3763f = i5;
                            fVarH2.f3767k.add(fVar4);
                        }
                        this.f3784h.f3760b = true;
                        this.f3785i.f3760b = true;
                    }
                    dVar3 = this.f3780b;
                    if (!dVar3.f3635y) {
                        return;
                    }
                } else if (cVarArr[2].f3596f != null) {
                    f fVarH3 = h(cVarArr[2]);
                    if (fVarH3 == null) {
                        return;
                    }
                    f fVar5 = this.f3784h;
                    int iD2 = this.f3780b.L[2].d();
                    fVar5.l.add(fVarH3);
                    fVar5.f3763f = iD2;
                    fVarH3.f3767k.add(fVar5);
                    b(this.f3785i, this.f3784h, this.f3782e.g);
                    dVar3 = this.f3780b;
                    if (!dVar3.f3635y) {
                        return;
                    }
                } else if (cVarArr[3].f3596f != null) {
                    f fVarH4 = h(cVarArr[3]);
                    if (fVarH4 != null) {
                        f fVar6 = this.f3785i;
                        int i6 = -this.f3780b.L[3].d();
                        fVar6.l.add(fVarH4);
                        fVar6.f3763f = i6;
                        fVarH4.f3767k.add(fVar6);
                        b(this.f3784h, this.f3785i, -this.f3782e.g);
                    }
                    dVar3 = this.f3780b;
                    if (!dVar3.f3635y) {
                        return;
                    }
                } else {
                    if (cVarArr[4].f3596f != null) {
                        f fVarH5 = h(cVarArr[4]);
                        if (fVarH5 != null) {
                            f fVar7 = this.f3773k;
                            fVar7.l.add(fVarH5);
                            fVar7.f3763f = 0;
                            fVarH5.f3767k.add(fVar7);
                            b(this.f3784h, this.f3773k, -this.f3780b.W);
                            b(this.f3785i, this.f3784h, this.f3782e.g);
                            return;
                        }
                        return;
                    }
                    if ((dVar6 instanceof q.g) || dVar6.P == null || dVar6.i(c.a.CENTER).f3596f != null) {
                        return;
                    }
                    q.d dVar7 = this.f3780b;
                    b(this.f3784h, dVar7.P.f3613e.f3784h, dVar7.t());
                    b(this.f3785i, this.f3784h, this.f3782e.g);
                    dVar3 = this.f3780b;
                    if (!dVar3.f3635y) {
                        return;
                    }
                }
                b(this.f3773k, this.f3784h, dVar3.W);
                return;
            }
        }
        if (z4 || this.f3781d != 3) {
            gVar2.f3767k.add(this);
            if (gVar2.f3766j) {
                a(this);
            }
        } else {
            q.d dVar8 = this.f3780b;
            int i7 = dVar8.f3626m;
            if (i7 == 2) {
                q.d dVar9 = dVar8.P;
                if (dVar9 != null) {
                    g gVar3 = dVar9.f3613e.f3782e;
                    gVar2.l.add(gVar3);
                    list = gVar3.f3767k;
                    list.add(this.f3782e);
                    g gVar4 = this.f3782e;
                    gVar4.f3760b = true;
                    gVar4.f3767k.add(this.f3784h);
                    this.f3782e.f3767k.add(this.f3785i);
                }
            } else if (i7 == 3 && !dVar8.x()) {
                q.d dVar10 = this.f3780b;
                if (dVar10.l != 3) {
                    g gVar5 = dVar10.f3611d.f3782e;
                    this.f3782e.l.add(gVar5);
                    list = gVar5.f3767k;
                    list.add(this.f3782e);
                    g gVar42 = this.f3782e;
                    gVar42.f3760b = true;
                    gVar42.f3767k.add(this.f3784h);
                    this.f3782e.f3767k.add(this.f3785i);
                }
            }
        }
        q.d dVar11 = this.f3780b;
        q.c[] cVarArr2 = dVar11.L;
        if (cVarArr2[2].f3596f == null || cVarArr2[3].f3596f == null) {
            if (cVarArr2[2].f3596f != null) {
                f fVarH6 = h(cVarArr2[2]);
                if (fVarH6 != null) {
                    f fVar8 = this.f3784h;
                    int iD3 = this.f3780b.L[2].d();
                    fVar8.l.add(fVarH6);
                    fVar8.f3763f = iD3;
                    fVarH6.f3767k.add(fVar8);
                    c(this.f3785i, this.f3784h, 1, this.f3782e);
                    if (this.f3780b.f3635y) {
                        c(this.f3773k, this.f3784h, 1, this.l);
                    }
                    if (this.f3781d == 3) {
                        q.d dVar12 = this.f3780b;
                        if (dVar12.S > 0.0f) {
                            lVar = dVar12.f3611d;
                            if (lVar.f3781d == 3) {
                                lVar.f3782e.f3767k.add(this.f3782e);
                                this.f3782e.l.add(this.f3780b.f3611d.f3782e);
                                this.f3782e.f3759a = this;
                            }
                        }
                    }
                }
            } else if (cVarArr2[3].f3596f != null) {
                f fVarH7 = h(cVarArr2[3]);
                if (fVarH7 != null) {
                    f fVar9 = this.f3785i;
                    int i8 = -this.f3780b.L[3].d();
                    fVar9.l.add(fVarH7);
                    fVar9.f3763f = i8;
                    fVarH7.f3767k.add(fVar9);
                    c(this.f3784h, this.f3785i, -1, this.f3782e);
                }
            } else if (cVarArr2[4].f3596f != null) {
                f fVarH8 = h(cVarArr2[4]);
                if (fVarH8 != null) {
                    f fVar10 = this.f3773k;
                    fVar10.l.add(fVarH8);
                    fVar10.f3763f = 0;
                    fVarH8.f3767k.add(fVar10);
                    c(this.f3784h, this.f3773k, -1, this.l);
                    fVar = this.f3785i;
                    fVar2 = this.f3784h;
                    gVar = this.f3782e;
                }
            } else if (!(dVar11 instanceof q.g) && (dVar2 = dVar11.P) != null) {
                b(this.f3784h, dVar2.f3613e.f3784h, dVar11.t());
                c(this.f3785i, this.f3784h, 1, this.f3782e);
                if (this.f3780b.f3635y) {
                    c(this.f3773k, this.f3784h, 1, this.l);
                }
                if (this.f3781d == 3) {
                    q.d dVar13 = this.f3780b;
                    if (dVar13.S > 0.0f) {
                        lVar = dVar13.f3611d;
                        if (lVar.f3781d == 3) {
                        }
                    }
                }
            }
            if (this.f3782e.l.size() != 0) {
                this.f3782e.c = true;
                return;
            }
            return;
        }
        if (dVar11.x()) {
            this.f3784h.f3763f = this.f3780b.L[2].d();
            this.f3785i.f3763f = -this.f3780b.L[3].d();
        } else {
            f fVarH9 = h(this.f3780b.L[2]);
            f fVarH10 = h(this.f3780b.L[3]);
            fVarH9.f3767k.add(this);
            if (fVarH9.f3766j) {
                a(this);
            }
            fVarH10.f3767k.add(this);
            if (fVarH10.f3766j) {
                a(this);
            }
            this.f3786j = 4;
        }
        c(fVar, fVar2, 1, gVar);
        if (this.f3782e.l.size() != 0) {
        }
    }

    @Override // r.p
    public void e() {
        f fVar = this.f3784h;
        if (fVar.f3766j) {
            this.f3780b.V = fVar.g;
        }
    }

    @Override // r.p
    public void f() {
        this.c = null;
        this.f3784h.b();
        this.f3785i.b();
        this.f3773k.b();
        this.f3782e.b();
        this.g = false;
    }

    @Override // r.p
    public boolean k() {
        return this.f3781d != 3 || this.f3780b.f3626m == 0;
    }

    public void m() {
        this.g = false;
        this.f3784h.b();
        this.f3784h.f3766j = false;
        this.f3785i.b();
        this.f3785i.f3766j = false;
        this.f3773k.b();
        this.f3773k.f3766j = false;
        this.f3782e.f3766j = false;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("VerticalRun ");
        sbL.append(this.f3780b.f3612d0);
        return sbL.toString();
    }
}
