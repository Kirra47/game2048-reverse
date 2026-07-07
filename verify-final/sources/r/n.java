package r;

import java.util.List;
import q.c;

/* JADX INFO: loaded from: classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f3787k;
    public g l;

    public n(q.d dVar) {
        super(dVar);
        f fVar = new f(this);
        this.f3787k = fVar;
        this.l = null;
        this.f3798h.f3776e = 6;
        this.f3799i.f3776e = 7;
        fVar.f3776e = 8;
        this.f3797f = 1;
    }

    @Override // r.p, r.d
    public void a(d dVar) {
        float f5;
        int i3;
        if (p.g.b(this.f3800j) == 3) {
            q.d dVar2 = this.f3794b;
            l(dVar2.E, dVar2.G, 1);
            return;
        }
        g gVar = this.f3796e;
        if (gVar.c && !gVar.f3780j && this.f3795d == 3) {
            q.d dVar3 = this.f3794b;
            int i5 = dVar3.f3640m;
            if (i5 == 2) {
                q.d dVar4 = dVar3.P;
                if (dVar4 != null) {
                    if (dVar4.f3627e.f3796e.f3780j) {
                        f5 = r5.g * dVar3.t;
                        i3 = (int) (f5 + 0.5f);
                    }
                }
            } else if (i5 == 3) {
                if (dVar3.f3625d.f3796e.f3780j) {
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
        f fVar = this.f3798h;
        if (fVar.c) {
            f fVar2 = this.f3799i;
            if (fVar2.c) {
                if (fVar.f3780j && fVar2.f3780j && this.f3796e.f3780j) {
                    return;
                }
                if (!this.f3796e.f3780j && this.f3795d == 3) {
                    q.d dVar5 = this.f3794b;
                    if (dVar5.l == 0 && !dVar5.x()) {
                        f fVar3 = this.f3798h.l.get(0);
                        f fVar4 = this.f3799i.l.get(0);
                        int i7 = fVar3.g;
                        f fVar5 = this.f3798h;
                        int i8 = i7 + fVar5.f3777f;
                        int i9 = fVar4.g + this.f3799i.f3777f;
                        fVar5.c(i8);
                        this.f3799i.c(i9);
                        this.f3796e.c(i9 - i8);
                        return;
                    }
                }
                if (!this.f3796e.f3780j && this.f3795d == 3 && this.f3793a == 1 && this.f3798h.l.size() > 0 && this.f3799i.l.size() > 0) {
                    f fVar6 = this.f3798h.l.get(0);
                    int i10 = (this.f3799i.l.get(0).g + this.f3799i.f3777f) - (fVar6.g + this.f3798h.f3777f);
                    g gVar2 = this.f3796e;
                    int i11 = gVar2.f3782m;
                    if (i10 < i11) {
                        gVar2.c(i10);
                    } else {
                        gVar2.c(i11);
                    }
                }
                if (this.f3796e.f3780j && this.f3798h.l.size() > 0 && this.f3799i.l.size() > 0) {
                    f fVar7 = this.f3798h.l.get(0);
                    f fVar8 = this.f3799i.l.get(0);
                    int i12 = fVar7.g;
                    f fVar9 = this.f3798h;
                    int i13 = fVar9.f3777f + i12;
                    int i14 = fVar8.g;
                    int i15 = this.f3799i.f3777f + i14;
                    float f6 = this.f3794b.f3621a0;
                    if (fVar7 == fVar8) {
                        f6 = 0.5f;
                    } else {
                        i12 = i13;
                        i14 = i15;
                    }
                    fVar9.c((int) ((((i14 - i12) - this.f3796e.g) * f6) + i12 + 0.5f));
                    this.f3799i.c(this.f3798h.g + this.f3796e.g);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0309, code lost:
    
        if (r9.f3794b.f3649y != false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0395, code lost:
    
        if (r9.f3794b.f3649y != false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0397, code lost:
    
        r0 = r9.f3787k;
        r1 = r9.f3798h;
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
        q.d dVar5 = this.f3794b;
        if (dVar5.f3620a) {
            this.f3796e.c(dVar5.l());
        }
        if (!this.f3796e.f3780j) {
            this.f3795d = this.f3794b.q();
            if (this.f3794b.f3649y) {
                this.l = new a(this);
            }
            int i3 = this.f3795d;
            if (i3 != 3) {
                if (i3 == 4 && (dVar4 = this.f3794b.P) != null && dVar4.q() == 1) {
                    int iL = (dVar4.l() - this.f3794b.E.d()) - this.f3794b.G.d();
                    b(this.f3798h, dVar4.f3627e.f3798h, this.f3794b.E.d());
                    b(this.f3799i, dVar4.f3627e.f3799i, -this.f3794b.G.d());
                    this.f3796e.c(iL);
                    return;
                }
                if (this.f3795d == 1) {
                    this.f3796e.c(this.f3794b.l());
                }
            }
        } else if (this.f3795d == 4 && (dVar = this.f3794b.P) != null && dVar.q() == 1) {
            b(this.f3798h, dVar.f3627e.f3798h, this.f3794b.E.d());
            b(this.f3799i, dVar.f3627e.f3799i, -this.f3794b.G.d());
            return;
        }
        g gVar2 = this.f3796e;
        boolean z4 = gVar2.f3780j;
        if (z4) {
            q.d dVar6 = this.f3794b;
            if (dVar6.f3620a) {
                q.c[] cVarArr = dVar6.L;
                if (cVarArr[2].f3610f != null && cVarArr[3].f3610f != null) {
                    if (dVar6.x()) {
                        this.f3798h.f3777f = this.f3794b.L[2].d();
                        this.f3799i.f3777f = -this.f3794b.L[3].d();
                    } else {
                        f fVarH = h(this.f3794b.L[2]);
                        if (fVarH != null) {
                            f fVar3 = this.f3798h;
                            int iD = this.f3794b.L[2].d();
                            fVar3.l.add(fVarH);
                            fVar3.f3777f = iD;
                            fVarH.f3781k.add(fVar3);
                        }
                        f fVarH2 = h(this.f3794b.L[3]);
                        if (fVarH2 != null) {
                            f fVar4 = this.f3799i;
                            int i5 = -this.f3794b.L[3].d();
                            fVar4.l.add(fVarH2);
                            fVar4.f3777f = i5;
                            fVarH2.f3781k.add(fVar4);
                        }
                        this.f3798h.f3774b = true;
                        this.f3799i.f3774b = true;
                    }
                    dVar3 = this.f3794b;
                    if (!dVar3.f3649y) {
                        return;
                    }
                } else if (cVarArr[2].f3610f != null) {
                    f fVarH3 = h(cVarArr[2]);
                    if (fVarH3 == null) {
                        return;
                    }
                    f fVar5 = this.f3798h;
                    int iD2 = this.f3794b.L[2].d();
                    fVar5.l.add(fVarH3);
                    fVar5.f3777f = iD2;
                    fVarH3.f3781k.add(fVar5);
                    b(this.f3799i, this.f3798h, this.f3796e.g);
                    dVar3 = this.f3794b;
                    if (!dVar3.f3649y) {
                        return;
                    }
                } else if (cVarArr[3].f3610f != null) {
                    f fVarH4 = h(cVarArr[3]);
                    if (fVarH4 != null) {
                        f fVar6 = this.f3799i;
                        int i6 = -this.f3794b.L[3].d();
                        fVar6.l.add(fVarH4);
                        fVar6.f3777f = i6;
                        fVarH4.f3781k.add(fVar6);
                        b(this.f3798h, this.f3799i, -this.f3796e.g);
                    }
                    dVar3 = this.f3794b;
                    if (!dVar3.f3649y) {
                        return;
                    }
                } else {
                    if (cVarArr[4].f3610f != null) {
                        f fVarH5 = h(cVarArr[4]);
                        if (fVarH5 != null) {
                            f fVar7 = this.f3787k;
                            fVar7.l.add(fVarH5);
                            fVar7.f3777f = 0;
                            fVarH5.f3781k.add(fVar7);
                            b(this.f3798h, this.f3787k, -this.f3794b.W);
                            b(this.f3799i, this.f3798h, this.f3796e.g);
                            return;
                        }
                        return;
                    }
                    if ((dVar6 instanceof q.g) || dVar6.P == null || dVar6.i(c.a.CENTER).f3610f != null) {
                        return;
                    }
                    q.d dVar7 = this.f3794b;
                    b(this.f3798h, dVar7.P.f3627e.f3798h, dVar7.t());
                    b(this.f3799i, this.f3798h, this.f3796e.g);
                    dVar3 = this.f3794b;
                    if (!dVar3.f3649y) {
                        return;
                    }
                }
                b(this.f3787k, this.f3798h, dVar3.W);
                return;
            }
        }
        if (z4 || this.f3795d != 3) {
            gVar2.f3781k.add(this);
            if (gVar2.f3780j) {
                a(this);
            }
        } else {
            q.d dVar8 = this.f3794b;
            int i7 = dVar8.f3640m;
            if (i7 == 2) {
                q.d dVar9 = dVar8.P;
                if (dVar9 != null) {
                    g gVar3 = dVar9.f3627e.f3796e;
                    gVar2.l.add(gVar3);
                    list = gVar3.f3781k;
                    list.add(this.f3796e);
                    g gVar4 = this.f3796e;
                    gVar4.f3774b = true;
                    gVar4.f3781k.add(this.f3798h);
                    this.f3796e.f3781k.add(this.f3799i);
                }
            } else if (i7 == 3 && !dVar8.x()) {
                q.d dVar10 = this.f3794b;
                if (dVar10.l != 3) {
                    g gVar5 = dVar10.f3625d.f3796e;
                    this.f3796e.l.add(gVar5);
                    list = gVar5.f3781k;
                    list.add(this.f3796e);
                    g gVar42 = this.f3796e;
                    gVar42.f3774b = true;
                    gVar42.f3781k.add(this.f3798h);
                    this.f3796e.f3781k.add(this.f3799i);
                }
            }
        }
        q.d dVar11 = this.f3794b;
        q.c[] cVarArr2 = dVar11.L;
        if (cVarArr2[2].f3610f == null || cVarArr2[3].f3610f == null) {
            if (cVarArr2[2].f3610f != null) {
                f fVarH6 = h(cVarArr2[2]);
                if (fVarH6 != null) {
                    f fVar8 = this.f3798h;
                    int iD3 = this.f3794b.L[2].d();
                    fVar8.l.add(fVarH6);
                    fVar8.f3777f = iD3;
                    fVarH6.f3781k.add(fVar8);
                    c(this.f3799i, this.f3798h, 1, this.f3796e);
                    if (this.f3794b.f3649y) {
                        c(this.f3787k, this.f3798h, 1, this.l);
                    }
                    if (this.f3795d == 3) {
                        q.d dVar12 = this.f3794b;
                        if (dVar12.S > 0.0f) {
                            lVar = dVar12.f3625d;
                            if (lVar.f3795d == 3) {
                                lVar.f3796e.f3781k.add(this.f3796e);
                                this.f3796e.l.add(this.f3794b.f3625d.f3796e);
                                this.f3796e.f3773a = this;
                            }
                        }
                    }
                }
            } else if (cVarArr2[3].f3610f != null) {
                f fVarH7 = h(cVarArr2[3]);
                if (fVarH7 != null) {
                    f fVar9 = this.f3799i;
                    int i8 = -this.f3794b.L[3].d();
                    fVar9.l.add(fVarH7);
                    fVar9.f3777f = i8;
                    fVarH7.f3781k.add(fVar9);
                    c(this.f3798h, this.f3799i, -1, this.f3796e);
                }
            } else if (cVarArr2[4].f3610f != null) {
                f fVarH8 = h(cVarArr2[4]);
                if (fVarH8 != null) {
                    f fVar10 = this.f3787k;
                    fVar10.l.add(fVarH8);
                    fVar10.f3777f = 0;
                    fVarH8.f3781k.add(fVar10);
                    c(this.f3798h, this.f3787k, -1, this.l);
                    fVar = this.f3799i;
                    fVar2 = this.f3798h;
                    gVar = this.f3796e;
                }
            } else if (!(dVar11 instanceof q.g) && (dVar2 = dVar11.P) != null) {
                b(this.f3798h, dVar2.f3627e.f3798h, dVar11.t());
                c(this.f3799i, this.f3798h, 1, this.f3796e);
                if (this.f3794b.f3649y) {
                    c(this.f3787k, this.f3798h, 1, this.l);
                }
                if (this.f3795d == 3) {
                    q.d dVar13 = this.f3794b;
                    if (dVar13.S > 0.0f) {
                        lVar = dVar13.f3625d;
                        if (lVar.f3795d == 3) {
                        }
                    }
                }
            }
            if (this.f3796e.l.size() != 0) {
                this.f3796e.c = true;
                return;
            }
            return;
        }
        if (dVar11.x()) {
            this.f3798h.f3777f = this.f3794b.L[2].d();
            this.f3799i.f3777f = -this.f3794b.L[3].d();
        } else {
            f fVarH9 = h(this.f3794b.L[2]);
            f fVarH10 = h(this.f3794b.L[3]);
            fVarH9.f3781k.add(this);
            if (fVarH9.f3780j) {
                a(this);
            }
            fVarH10.f3781k.add(this);
            if (fVarH10.f3780j) {
                a(this);
            }
            this.f3800j = 4;
        }
        c(fVar, fVar2, 1, gVar);
        if (this.f3796e.l.size() != 0) {
        }
    }

    @Override // r.p
    public void e() {
        f fVar = this.f3798h;
        if (fVar.f3780j) {
            this.f3794b.V = fVar.g;
        }
    }

    @Override // r.p
    public void f() {
        this.c = null;
        this.f3798h.b();
        this.f3799i.b();
        this.f3787k.b();
        this.f3796e.b();
        this.g = false;
    }

    @Override // r.p
    public boolean k() {
        return this.f3795d != 3 || this.f3794b.f3640m == 0;
    }

    public void m() {
        this.g = false;
        this.f3798h.b();
        this.f3798h.f3780j = false;
        this.f3799i.b();
        this.f3799i.f3780j = false;
        this.f3787k.b();
        this.f3787k.f3780j = false;
        this.f3796e.f3780j = false;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("VerticalRun ");
        sbL.append(this.f3794b.f3626d0);
        return sbL.toString();
    }
}
