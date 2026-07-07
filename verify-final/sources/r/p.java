package r;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q.d f3794b;
    public m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f3796e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3797f = 0;
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f3798h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f3799i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3800j = 1;

    public p(q.d dVar) {
        this.f3794b = dVar;
    }

    @Override // r.d
    public void a(d dVar) {
    }

    public final void b(f fVar, f fVar2, int i3) {
        fVar.l.add(fVar2);
        fVar.f3777f = i3;
        fVar2.f3781k.add(fVar);
    }

    public final void c(f fVar, f fVar2, int i3, g gVar) {
        fVar.l.add(fVar2);
        fVar.l.add(this.f3796e);
        fVar.f3778h = i3;
        fVar.f3779i = gVar;
        fVar2.f3781k.add(fVar);
        gVar.f3781k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i3, int i5) {
        int iMax;
        if (i5 == 0) {
            q.d dVar = this.f3794b;
            int i6 = dVar.f3642p;
            iMax = Math.max(dVar.o, i3);
            if (i6 > 0) {
                iMax = Math.min(i6, i3);
            }
            if (iMax == i3) {
                return i3;
            }
        } else {
            q.d dVar2 = this.f3794b;
            int i7 = dVar2.f3645s;
            iMax = Math.max(dVar2.f3644r, i3);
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
        q.c cVar2 = cVar.f3610f;
        if (cVar2 == null) {
            return null;
        }
        q.d dVar = cVar2.f3608d;
        int iOrdinal = cVar2.f3609e.ordinal();
        if (iOrdinal == 1) {
            pVar = dVar.f3625d;
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    pVar2 = dVar.f3625d;
                } else {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            return null;
                        }
                        return dVar.f3627e.f3787k;
                    }
                    pVar2 = dVar.f3627e;
                }
                return pVar2.f3799i;
            }
            pVar = dVar.f3627e;
        }
        return pVar.f3798h;
    }

    public final f i(q.c cVar, int i3) {
        q.c cVar2 = cVar.f3610f;
        if (cVar2 == null) {
            return null;
        }
        q.d dVar = cVar2.f3608d;
        p pVar = i3 == 0 ? dVar.f3625d : dVar.f3627e;
        int iOrdinal = cVar2.f3609e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return pVar.f3798h;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return pVar.f3799i;
        }
        return null;
    }

    public long j() {
        if (this.f3796e.f3780j) {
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
        if (fVarH.f3780j && fVarH2.f3780j) {
            int iD = cVar.d() + fVarH.g;
            int iD2 = fVarH2.g - cVar2.d();
            int i6 = iD2 - iD;
            g gVar = this.f3796e;
            if (!gVar.f3780j && this.f3795d == 3) {
                int i7 = this.f3793a;
                if (i7 != 0) {
                    if (i7 == 1) {
                        int iG2 = g(gVar.f3782m, i3);
                        g gVar2 = this.f3796e;
                        iG = Math.min(iG2, i6);
                        gVar = gVar2;
                    } else if (i7 == 2) {
                        q.d dVar = this.f3794b;
                        q.d dVar2 = dVar.P;
                        if (dVar2 != null) {
                            if ((i3 == 0 ? dVar2.f3625d : dVar2.f3627e).f3796e.f3780j) {
                                i5 = (int) ((r6.g * (i3 == 0 ? dVar.f3643q : dVar.t)) + 0.5f);
                            }
                        }
                    } else if (i7 == 3) {
                        q.d dVar3 = this.f3794b;
                        p pVar = dVar3.f3625d;
                        if (pVar.f3795d == 3 && pVar.f3793a == 3) {
                            n nVar = dVar3.f3627e;
                            if (nVar.f3795d != 3 || nVar.f3793a != 3) {
                            }
                        } else {
                            if (i3 == 0) {
                                pVar = dVar3.f3627e;
                            }
                            if (pVar.f3796e.f3780j) {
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
            g gVar3 = this.f3796e;
            if (gVar3.f3780j) {
                if (gVar3.g == i6) {
                    this.f3798h.c(iD);
                    this.f3799i.c(iD2);
                    return;
                }
                q.d dVar4 = this.f3794b;
                float f6 = i3 == 0 ? dVar4.Z : dVar4.f3621a0;
                if (fVarH == fVarH2) {
                    iD = fVarH.g;
                    iD2 = fVarH2.g;
                    f6 = 0.5f;
                }
                this.f3798h.c((int) ((((iD2 - iD) - r3) * f6) + iD + 0.5f));
                this.f3799i.c(this.f3798h.g + this.f3796e.g);
            }
        }
    }
}
