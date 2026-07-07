package r;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<p> f3752k;
    public int l;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0038 -> B:17:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(q.d r4, int r5) {
        /*
            r3 = this;
            r3.<init>(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.f3752k = r4
            r3.f3783f = r5
            q.d r4 = r3.f3780b
        Le:
            int r5 = r3.f3783f
            q.d r5 = r4.o(r5)
            if (r5 == 0) goto L18
            r4 = r5
            goto Le
        L18:
            r3.f3780b = r4
            java.util.ArrayList<r.p> r5 = r3.f3752k
            int r0 = r3.f3783f
            r1 = 1
            if (r0 != 0) goto L23
            r0 = r3
            goto L3a
        L23:
            if (r0 != r1) goto L27
            r0 = r3
            goto L3f
        L27:
            r0 = r3
        L28:
            r2 = 0
        L29:
            r5.add(r2)
            int r5 = r0.f3783f
            q.d r4 = r4.n(r5)
            if (r4 == 0) goto L42
            java.util.ArrayList<r.p> r5 = r0.f3752k
            int r2 = r0.f3783f
            if (r2 != 0) goto L3d
        L3a:
            r.l r2 = r4.f3611d
            goto L29
        L3d:
            if (r2 != r1) goto L28
        L3f:
            r.n r2 = r4.f3613e
            goto L29
        L42:
            java.util.ArrayList<r.p> r4 = r0.f3752k
            java.util.Iterator r4 = r4.iterator()
        L48:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L64
            java.lang.Object r5 = r4.next()
            r.p r5 = (r.p) r5
            int r2 = r0.f3783f
            if (r2 != 0) goto L5d
            q.d r5 = r5.f3780b
            r5.f3608b = r0
            goto L48
        L5d:
            if (r2 != r1) goto L48
            q.d r5 = r5.f3780b
            r5.c = r0
            goto L48
        L64:
            int r4 = r0.f3783f
            if (r4 != 0) goto L74
            q.d r4 = r0.f3780b
            q.d r4 = r4.P
            q.e r4 = (q.e) r4
            boolean r4 = r4.f3639p0
            if (r4 == 0) goto L74
            r4 = 1
            goto L75
        L74:
            r4 = 0
        L75:
            if (r4 == 0) goto L90
            java.util.ArrayList<r.p> r4 = r0.f3752k
            int r4 = r4.size()
            if (r4 <= r1) goto L90
            java.util.ArrayList<r.p> r4 = r0.f3752k
            int r5 = r4.size()
            int r5 = r5 - r1
            java.lang.Object r4 = r4.get(r5)
            r.p r4 = (r.p) r4
            q.d r4 = r4.f3780b
            r0.f3780b = r4
        L90:
            int r4 = r0.f3783f
            if (r4 != 0) goto L99
            q.d r4 = r0.f3780b
            int r4 = r4.f3614e0
            goto L9d
        L99:
            q.d r4 = r0.f3780b
            int r4 = r4.f3616f0
        L9d:
            r0.l = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r.c.<init>(q.d, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    @Override // r.p, r.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        int i3;
        int i5;
        int i6;
        int i7;
        int i8;
        float f5;
        boolean z4;
        int i9;
        int i10;
        int i11;
        boolean z5;
        int i12;
        float f6;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        f fVar = this.f3784h;
        if (fVar.f3766j) {
            f fVar2 = this.f3785i;
            if (fVar2.f3766j) {
                q.d dVar2 = this.f3780b.P;
                boolean z6 = (dVar2 == null || !(dVar2 instanceof q.e)) ? false : ((q.e) dVar2).f3639p0;
                int i18 = fVar2.g - fVar.g;
                int size = this.f3752k.size();
                int i19 = 0;
                while (true) {
                    i3 = -1;
                    i5 = 8;
                    if (i19 >= size) {
                        i19 = -1;
                        break;
                    } else if (this.f3752k.get(i19).f3780b.f3610c0 != 8) {
                        break;
                    } else {
                        i19++;
                    }
                }
                int i20 = size - 1;
                int i21 = i20;
                while (true) {
                    if (i21 < 0) {
                        break;
                    }
                    if (this.f3752k.get(i21).f3780b.f3610c0 != 8) {
                        i3 = i21;
                        break;
                    }
                    i21--;
                }
                int i22 = 0;
                while (true) {
                    int i23 = 3;
                    if (i22 >= 2) {
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        f5 = 0.0f;
                        break;
                    }
                    int i24 = 0;
                    i8 = 0;
                    i14 = 0;
                    i15 = 0;
                    f5 = 0.0f;
                    while (i24 < size) {
                        p pVar = this.f3752k.get(i24);
                        q.d dVar3 = pVar.f3780b;
                        if (dVar3.f3610c0 != i5) {
                            i15++;
                            if (i24 > 0 && i24 >= i19) {
                                i8 += pVar.f3784h.f3763f;
                            }
                            g gVar = pVar.f3782e;
                            int i25 = gVar.g;
                            boolean z7 = pVar.f3781d != i23;
                            if (z7) {
                                int i26 = this.f3783f;
                                if (i26 == 0 && !dVar3.f3611d.f3782e.f3766j) {
                                    return;
                                }
                                if (i26 == 1 && !dVar3.f3613e.f3782e.f3766j) {
                                    return;
                                } else {
                                    i16 = i25;
                                }
                            } else {
                                i16 = i25;
                                if (pVar.f3779a == 1 && i22 == 0) {
                                    i17 = gVar.f3768m;
                                    i14++;
                                } else if (gVar.f3766j) {
                                    i17 = i16;
                                }
                                z7 = true;
                                if (z7) {
                                    i14++;
                                    float f7 = dVar3.f3617g0[this.f3783f];
                                    if (f7 >= 0.0f) {
                                        f5 += f7;
                                    }
                                } else {
                                    i8 += i17;
                                }
                                if (i24 >= i20 && i24 < i3) {
                                    i8 += -pVar.f3785i.f3763f;
                                }
                            }
                            i17 = i16;
                            if (z7) {
                            }
                            if (i24 >= i20) {
                            }
                        }
                        i24++;
                        i5 = 8;
                        i23 = 3;
                    }
                    if (i8 < i18 || i14 == 0) {
                        break;
                    }
                    i22++;
                    i5 = 8;
                }
                i6 = i14;
                i7 = i15;
                int i27 = this.f3784h.g;
                if (z6) {
                    i27 = this.f3785i.g;
                }
                if (i8 > i18) {
                    int i28 = (int) (((i8 - i18) / 2.0f) + 0.5f);
                    i27 = z6 ? i27 + i28 : i27 - i28;
                }
                if (i6 > 0) {
                    float f8 = i18 - i8;
                    int i29 = (int) ((f8 / i6) + 0.5f);
                    int i30 = 0;
                    int i31 = 0;
                    while (i30 < size) {
                        p pVar2 = this.f3752k.get(i30);
                        int i32 = i29;
                        q.d dVar4 = pVar2.f3780b;
                        int i33 = i8;
                        int i34 = i27;
                        if (dVar4.f3610c0 != 8 && pVar2.f3781d == 3) {
                            g gVar2 = pVar2.f3782e;
                            if (gVar2.f3766j) {
                                z5 = z6;
                                i12 = i7;
                                f6 = f8;
                            } else {
                                if (f5 > 0.0f) {
                                    z5 = z6;
                                    i13 = (int) (((dVar4.f3617g0[this.f3783f] * f8) / f5) + 0.5f);
                                } else {
                                    z5 = z6;
                                    i13 = i32;
                                }
                                if (this.f3783f == 0) {
                                    int i35 = dVar4.f3628p;
                                    f6 = f8;
                                    i12 = i7;
                                    int iMax = Math.max(dVar4.o, pVar2.f3779a == 1 ? Math.min(i13, gVar2.f3768m) : i13);
                                    if (i35 > 0) {
                                        iMax = Math.min(i35, iMax);
                                    }
                                    if (iMax != i13) {
                                        i31++;
                                        i13 = iMax;
                                    }
                                } else {
                                    i12 = i7;
                                    f6 = f8;
                                    int i36 = dVar4.f3631s;
                                    int iMax2 = Math.max(dVar4.f3630r, pVar2.f3779a == 1 ? Math.min(i13, gVar2.f3768m) : i13);
                                    if (i36 > 0) {
                                        iMax2 = Math.min(i36, iMax2);
                                    }
                                    if (iMax2 != i13) {
                                        i31++;
                                        i13 = iMax2;
                                    }
                                }
                                pVar2.f3782e.c(i13);
                            }
                        }
                        i30++;
                        i29 = i32;
                        i8 = i33;
                        i27 = i34;
                        z6 = z5;
                        f8 = f6;
                        i7 = i12;
                    }
                    z4 = z6;
                    i9 = i7;
                    i10 = i27;
                    int i37 = i8;
                    if (i31 > 0) {
                        i6 -= i31;
                        int i38 = 0;
                        for (int i39 = 0; i39 < size; i39++) {
                            p pVar3 = this.f3752k.get(i39);
                            if (pVar3.f3780b.f3610c0 != 8) {
                                if (i39 > 0 && i39 >= i19) {
                                    i38 += pVar3.f3784h.f3763f;
                                }
                                i38 += pVar3.f3782e.g;
                                if (i39 < i20 && i39 < i3) {
                                    i38 += -pVar3.f3785i.f3763f;
                                }
                            }
                        }
                        i8 = i38;
                    } else {
                        i8 = i37;
                    }
                    i11 = 2;
                    if (this.l == 2 && i31 == 0) {
                        this.l = 0;
                    }
                } else {
                    z4 = z6;
                    i9 = i7;
                    i10 = i27;
                    i11 = 2;
                }
                if (i8 > i18) {
                    this.l = i11;
                }
                if (i9 > 0 && i6 == 0 && i19 == i3) {
                    this.l = i11;
                }
                int i40 = this.l;
                int i41 = i9;
                if (i40 == 1) {
                    int i42 = i41 > 1 ? (i18 - i8) / (i41 - 1) : i41 == 1 ? (i18 - i8) / 2 : 0;
                    if (i6 > 0) {
                        i42 = 0;
                    }
                    int i43 = i10;
                    for (int i44 = 0; i44 < size; i44++) {
                        p pVar4 = this.f3752k.get(z4 ? size - (i44 + 1) : i44);
                        if (pVar4.f3780b.f3610c0 == 8) {
                            pVar4.f3784h.c(i43);
                            pVar4.f3785i.c(i43);
                        } else {
                            if (i44 > 0) {
                                i43 = z4 ? i43 - i42 : i43 + i42;
                            }
                            if (i44 > 0 && i44 >= i19) {
                                int i45 = pVar4.f3784h.f3763f;
                                i43 = z4 ? i43 - i45 : i43 + i45;
                            }
                            (z4 ? pVar4.f3785i : pVar4.f3784h).c(i43);
                            g gVar3 = pVar4.f3782e;
                            int i46 = gVar3.g;
                            if (pVar4.f3781d == 3 && pVar4.f3779a == 1) {
                                i46 = gVar3.f3768m;
                            }
                            i43 = z4 ? i43 - i46 : i43 + i46;
                            (z4 ? pVar4.f3784h : pVar4.f3785i).c(i43);
                            pVar4.g = true;
                            if (i44 < i20 && i44 < i3) {
                                int i47 = -pVar4.f3785i.f3763f;
                                i43 = z4 ? i43 - i47 : i43 + i47;
                            }
                        }
                    }
                    return;
                }
                if (i40 == 0) {
                    int i48 = (i18 - i8) / (i41 + 1);
                    if (i6 > 0) {
                        i48 = 0;
                    }
                    int i49 = i10;
                    for (int i50 = 0; i50 < size; i50++) {
                        p pVar5 = this.f3752k.get(z4 ? size - (i50 + 1) : i50);
                        if (pVar5.f3780b.f3610c0 == 8) {
                            pVar5.f3784h.c(i49);
                            pVar5.f3785i.c(i49);
                        } else {
                            int i51 = z4 ? i49 - i48 : i49 + i48;
                            if (i50 > 0 && i50 >= i19) {
                                int i52 = pVar5.f3784h.f3763f;
                                i51 = z4 ? i51 - i52 : i51 + i52;
                            }
                            (z4 ? pVar5.f3785i : pVar5.f3784h).c(i51);
                            g gVar4 = pVar5.f3782e;
                            int iMin = gVar4.g;
                            if (pVar5.f3781d == 3 && pVar5.f3779a == 1) {
                                iMin = Math.min(iMin, gVar4.f3768m);
                            }
                            i49 = z4 ? i51 - iMin : i51 + iMin;
                            (z4 ? pVar5.f3784h : pVar5.f3785i).c(i49);
                            if (i50 < i20 && i50 < i3) {
                                int i53 = -pVar5.f3785i.f3763f;
                                i49 = z4 ? i49 - i53 : i49 + i53;
                            }
                        }
                    }
                    return;
                }
                if (i40 == 2) {
                    float f9 = this.f3783f == 0 ? this.f3780b.Z : this.f3780b.f3607a0;
                    if (z4) {
                        f9 = 1.0f - f9;
                    }
                    int i54 = (int) (((i18 - i8) * f9) + 0.5f);
                    if (i54 < 0 || i6 > 0) {
                        i54 = 0;
                    }
                    int i55 = z4 ? i10 - i54 : i10 + i54;
                    for (int i56 = 0; i56 < size; i56++) {
                        p pVar6 = this.f3752k.get(z4 ? size - (i56 + 1) : i56);
                        if (pVar6.f3780b.f3610c0 == 8) {
                            pVar6.f3784h.c(i55);
                            pVar6.f3785i.c(i55);
                        } else {
                            if (i56 > 0 && i56 >= i19) {
                                int i57 = pVar6.f3784h.f3763f;
                                i55 = z4 ? i55 - i57 : i55 + i57;
                            }
                            (z4 ? pVar6.f3785i : pVar6.f3784h).c(i55);
                            g gVar5 = pVar6.f3782e;
                            int i58 = gVar5.g;
                            if (pVar6.f3781d == 3 && pVar6.f3779a == 1) {
                                i58 = gVar5.f3768m;
                            }
                            i55 = z4 ? i55 - i58 : i55 + i58;
                            (z4 ? pVar6.f3784h : pVar6.f3785i).c(i55);
                            if (i56 < i20 && i56 < i3) {
                                int i59 = -pVar6.f3785i.f3763f;
                                i55 = z4 ? i55 - i59 : i55 + i59;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[PHI: r0 r1
      0x0078: PHI (r0v15 int) = (r0v10 int), (r0v20 int) binds: [B:29:0x00c4, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r1v3 r.f) = (r1v2 r.f), (r1v7 r.f) binds: [B:29:0x00c4, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // r.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        f fVarI;
        int iD;
        Iterator<p> it = this.f3752k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = this.f3752k.size();
        if (size < 1) {
            return;
        }
        q.d dVar = this.f3752k.get(0).f3780b;
        q.d dVar2 = this.f3752k.get(size - 1).f3780b;
        if (this.f3783f == 0) {
            q.c cVar = dVar.D;
            q.c cVar2 = dVar2.F;
            f fVarI2 = i(cVar, 0);
            int iD2 = cVar.d();
            q.d dVarM = m();
            if (dVarM != null) {
                iD2 = dVarM.D.d();
            }
            if (fVarI2 != null) {
                f fVar = this.f3784h;
                fVar.l.add(fVarI2);
                fVar.f3763f = iD2;
                fVarI2.f3767k.add(fVar);
            }
            fVarI = i(cVar2, 0);
            iD = cVar2.d();
            q.d dVarN = n();
            if (dVarN != null) {
                iD = dVarN.F.d();
            }
            if (fVarI != null) {
                f fVar2 = this.f3785i;
                fVar2.l.add(fVarI);
                fVar2.f3763f = -iD;
                fVarI.f3767k.add(fVar2);
            }
        } else {
            q.c cVar3 = dVar.E;
            q.c cVar4 = dVar2.G;
            f fVarI3 = i(cVar3, 1);
            int iD3 = cVar3.d();
            q.d dVarM2 = m();
            if (dVarM2 != null) {
                iD3 = dVarM2.E.d();
            }
            if (fVarI3 != null) {
                f fVar3 = this.f3784h;
                fVar3.l.add(fVarI3);
                fVar3.f3763f = iD3;
                fVarI3.f3767k.add(fVar3);
            }
            fVarI = i(cVar4, 1);
            iD = cVar4.d();
            q.d dVarN2 = n();
            if (dVarN2 != null) {
                iD = dVarN2.G.d();
            }
            if (fVarI != null) {
            }
        }
        this.f3784h.f3759a = this;
        this.f3785i.f3759a = this;
    }

    @Override // r.p
    public void e() {
        for (int i3 = 0; i3 < this.f3752k.size(); i3++) {
            this.f3752k.get(i3).e();
        }
    }

    @Override // r.p
    public void f() {
        this.c = null;
        Iterator<p> it = this.f3752k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // r.p
    public long j() {
        int size = this.f3752k.size();
        long j3 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = this.f3752k.get(i3);
            j3 = ((long) pVar.f3785i.f3763f) + pVar.j() + j3 + ((long) pVar.f3784h.f3763f);
        }
        return j3;
    }

    @Override // r.p
    public boolean k() {
        int size = this.f3752k.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!this.f3752k.get(i3).k()) {
                return false;
            }
        }
        return true;
    }

    public final q.d m() {
        for (int i3 = 0; i3 < this.f3752k.size(); i3++) {
            q.d dVar = this.f3752k.get(i3).f3780b;
            if (dVar.f3610c0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final q.d n() {
        for (int size = this.f3752k.size() - 1; size >= 0; size--) {
            q.d dVar = this.f3752k.get(size).f3780b;
            if (dVar.f3610c0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("ChainRun ");
        sbL.append(this.f3783f == 0 ? "horizontal : " : "vertical : ");
        String string = sbL.toString();
        for (p pVar : this.f3752k) {
            string = androidx.activity.result.a.i(androidx.activity.result.a.i(string, "<") + pVar, "> ");
        }
        return string;
    }
}
