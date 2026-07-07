package r;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q.d f3780b;
    public m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f3782e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3783f = 0;
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f3784h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f3785i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3786j = 1;

    public p(q.d dVar) {
        this.f3780b = dVar;
    }

    @Override // r.d
    public void a(d dVar) {
    }

    public final void b(f fVar, f fVar2, int i3) {
        fVar.l.add(fVar2);
        fVar.f3763f = i3;
        fVar2.f3767k.add(fVar);
    }

    public final void c(f fVar, f fVar2, int i3, g gVar) {
        fVar.l.add(fVar2);
        fVar.l.add(this.f3782e);
        fVar.f3764h = i3;
        fVar.f3765i = gVar;
        fVar2.f3767k.add(fVar);
        gVar.f3767k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i3, int i5) {
        int iMax;
        if (i5 == 0) {
            q.d dVar = this.f3780b;
            int i6 = dVar.f3628p;
            iMax = Math.max(dVar.o, i3);
            if (i6 > 0) {
                iMax = Math.min(i6, i3);
            }
            if (iMax == i3) {
                return i3;
            }
        } else {
            q.d dVar2 = this.f3780b;
            int i7 = dVar2.f3631s;
            iMax = Math.max(dVar2.f3630r, i3);
            if (i7 > 0) {
                iMax = Math.min(i7, i3);
            }
            if (iMax == i3) {
                return i3;
            }
        }
        return iMax;
    }

    public final f h(q.c cVar) {
        p pVar;
        p pVar2;
        q.c cVar2 = cVar.f3596f;
        if (cVar2 == null) {
            return null;
        }
        q.d dVar = cVar2.f3594d;
        int iOrdinal = cVar2.f3595e.ordinal();
        if (iOrdinal == 1) {
            pVar = dVar.f3611d;
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    pVar2 = dVar.f3611d;
                } else {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            return null;
                        }
                        return dVar.f3613e.f3773k;
                    }
                    pVar2 = dVar.f3613e;
                }
                return pVar2.f3785i;
            }
            pVar = dVar.f3613e;
        }
        return pVar.f3784h;
    }

    public final f i(q.c cVar, int i3) {
        q.c cVar2 = cVar.f3596f;
        if (cVar2 == null) {
            return null;
        }
        q.d dVar = cVar2.f3594d;
        p pVar = i3 == 0 ? dVar.f3611d : dVar.f3613e;
        int iOrdinal = cVar2.f3595e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return pVar.f3784h;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return pVar.f3785i;
        }
        return null;
    }

    public long j() {
        if (this.f3782e.f3766j) {
            return r0.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(q.c cVar, q.c cVar2, int i3) {
        int i5;
        int iG;
        f fVarH = h(cVar);
        f fVarH2 = h(cVar2);
        if (fVarH.f3766j && fVarH2.f3766j) {
            int iD = cVar.d() + fVarH.g;
            int iD2 = fVarH2.g - cVar2.d();
            int i6 = iD2 - iD;
            g gVar = this.f3782e;
            if (!gVar.f3766j && this.f3781d == 3) {
                int i7 = this.f3779a;
                if (i7 != 0) {
                    if (i7 == 1) {
                        int iG2 = g(gVar.f3768m, i3);
                        g gVar2 = this.f3782e;
                        iG = Math.min(iG2, i6);
                        gVar = gVar2;
                    } else if (i7 == 2) {
                        q.d dVar = this.f3780b;
                        q.d dVar2 = dVar.P;
                        if (dVar2 != null) {
                            if ((i3 == 0 ? dVar2.f3611d : dVar2.f3613e).f3782e.f3766j) {
                                i5 = (int) ((r6.g * (i3 == 0 ? dVar.f3629q : dVar.t)) + 0.5f);
                            }
                        }
                    } else if (i7 == 3) {
                        q.d dVar3 = this.f3780b;
                        p pVar = dVar3.f3611d;
                        if (pVar.f3781d == 3 && pVar.f3779a == 3) {
                            n nVar = dVar3.f3613e;
                            if (nVar.f3781d != 3 || nVar.f3779a != 3) {
                            }
                        } else {
                            if (i3 == 0) {
                                pVar = dVar3.f3613e;
                            }
                            if (pVar.f3782e.f3766j) {
                                float f5 = dVar3.S;
                                iG = i3 == 1 ? (int) ((r6.g / f5) + 0.5f) : (int) ((f5 * r6.g) + 0.5f);
                            }
                        }
                    }
                    gVar.c(iG);
                } else {
                    i5 = i6;
                }
                iG = g(i5, i3);
                gVar.c(iG);
            }
            g gVar3 = this.f3782e;
            if (gVar3.f3766j) {
                if (gVar3.g == i6) {
                    this.f3784h.c(iD);
                    this.f3785i.c(iD2);
                    return;
                }
                q.d dVar4 = this.f3780b;
                float f6 = i3 == 0 ? dVar4.Z : dVar4.f3607a0;
                if (fVarH == fVarH2) {
                    iD = fVarH.g;
                    iD2 = fVarH2.g;
                    f6 = 0.5f;
                }
                this.f3784h.c((int) ((((iD2 - iD) - r3) * f6) + iD + 0.5f));
                this.f3785i.c(this.f3784h.g + this.f3782e.g);
            }
        }
    }
}
