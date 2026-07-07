package q;

import q.c;

/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f3649l0 = -1.0f;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f3650m0 = -1;
    public int n0 = -1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public c f3651o0 = this.E;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f3652p0 = 0;
    public boolean q0;

    public f() {
        this.M.clear();
        this.M.add(this.f3651o0);
        int length = this.L.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.L[i3] = this.f3651o0;
        }
    }

    @Override // q.d
    public boolean A() {
        return this.q0;
    }

    @Override // q.d
    public void O(p.d dVar, boolean z4) {
        if (this.P == null) {
            return;
        }
        int iO = dVar.o(this.f3651o0);
        if (this.f3652p0 == 1) {
            this.U = iO;
            this.V = 0;
            H(this.P.l());
            M(0);
            return;
        }
        this.U = 0;
        this.V = iO;
        M(this.P.r());
        H(0);
    }

    public void P(int i3) {
        c cVar = this.f3651o0;
        cVar.f3593b = i3;
        cVar.c = true;
        this.q0 = true;
    }

    public void Q(int i3) {
        if (this.f3652p0 == i3) {
            return;
        }
        this.f3652p0 = i3;
        this.M.clear();
        this.f3651o0 = this.f3652p0 == 1 ? this.D : this.E;
        this.M.add(this.f3651o0);
        int length = this.L.length;
        for (int i5 = 0; i5 < length; i5++) {
            this.L[i5] = this.f3651o0;
        }
    }

    @Override // q.d
    public void d(p.d dVar, boolean z4) {
        p.h hVarL;
        p.h hVarL2;
        p.h hVarL3;
        e eVar = (e) this.P;
        if (eVar == null) {
            return;
        }
        Object objI = eVar.i(c.a.LEFT);
        Object objI2 = eVar.i(c.a.RIGHT);
        d dVar2 = this.P;
        boolean z5 = dVar2 != null && dVar2.O[0] == 2;
        if (this.f3652p0 == 0) {
            objI = eVar.i(c.a.TOP);
            objI2 = eVar.i(c.a.BOTTOM);
            d dVar3 = this.P;
            z5 = dVar3 != null && dVar3.O[1] == 2;
        }
        if (this.q0) {
            c cVar = this.f3651o0;
            if (cVar.c) {
                p.h hVarL4 = dVar.l(cVar);
                dVar.e(hVarL4, this.f3651o0.c());
                if (this.f3650m0 != -1) {
                    if (z5) {
                        hVarL3 = dVar.l(objI2);
                        dVar.f(hVarL3, hVarL4, 0, 5);
                    }
                } else if (this.n0 != -1 && z5) {
                    p.h hVarL5 = dVar.l(objI2);
                    dVar.f(hVarL4, dVar.l(objI), 0, 5);
                    hVarL3 = hVarL5;
                    dVar.f(hVarL3, hVarL4, 0, 5);
                }
                this.q0 = false;
                return;
            }
        }
        if (this.f3650m0 != -1) {
            hVarL = dVar.l(this.f3651o0);
            dVar.d(hVarL, dVar.l(objI), this.f3650m0, 8);
            if (!z5) {
                return;
            } else {
                hVarL2 = dVar.l(objI2);
            }
        } else {
            if (this.n0 == -1) {
                if (this.f3649l0 != -1.0f) {
                    p.h hVarL6 = dVar.l(this.f3651o0);
                    p.h hVarL7 = dVar.l(objI2);
                    float f5 = this.f3649l0;
                    p.b bVarM = dVar.m();
                    bVarM.f3528d.f(hVarL6, -1.0f);
                    bVarM.f3528d.f(hVarL7, f5);
                    dVar.c(bVarM);
                    return;
                }
                return;
            }
            hVarL = dVar.l(this.f3651o0);
            p.h hVarL8 = dVar.l(objI2);
            dVar.d(hVarL, hVarL8, -this.n0, 8);
            if (!z5) {
                return;
            }
            dVar.f(hVarL, dVar.l(objI), 0, 5);
            hVarL2 = hVarL8;
        }
        dVar.f(hVarL2, hVarL, 0, 5);
    }

    @Override // q.d
    public boolean e() {
        return true;
    }

    @Override // q.d
    public c i(c.a aVar) {
        switch (aVar) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
            case RIGHT:
                if (this.f3652p0 == 1) {
                    return this.f3651o0;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.f3652p0 == 0) {
                    return this.f3651o0;
                }
                break;
        }
        throw new AssertionError(aVar.name());
    }

    @Override // q.d
    public boolean z() {
        return this.q0;
    }
}
