package r;

import java.util.HashSet;
import java.util.Iterator;
import q.c;
import r.b;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b.a f3783a = new b.a();

    public static boolean a(q.d dVar) {
        int iM = dVar.m();
        int iQ = dVar.q();
        q.d dVar2 = dVar.P;
        q.e eVar = dVar2 != null ? (q.e) dVar2 : null;
        if (eVar != null) {
            eVar.m();
        }
        if (eVar != null) {
            eVar.q();
        }
        boolean z4 = iM == 1 || iM == 2 || (iM == 3 && dVar.l == 0 && dVar.S == 0.0f && dVar.u(0)) || dVar.z();
        boolean z5 = iQ == 1 || iQ == 2 || (iQ == 3 && dVar.f3640m == 0 && dVar.S == 0.0f && dVar.u(1)) || dVar.A();
        if (dVar.S <= 0.0f || !(z4 || z5)) {
            return z4 && z5;
        }
        return true;
    }

    public static void b(q.d dVar, b.InterfaceC0077b interfaceC0077b, boolean z4) {
        HashSet<q.c> hashSet;
        q.c cVar;
        q.c cVar2;
        q.c cVar3;
        q.c cVar4;
        q.c cVar5;
        if (!(dVar instanceof q.e) && dVar.y() && a(dVar)) {
            q.e.X(dVar, interfaceC0077b, new b.a(), 0);
        }
        q.c cVarI = dVar.i(c.a.LEFT);
        q.c cVarI2 = dVar.i(c.a.RIGHT);
        int iC = cVarI.c();
        int iC2 = cVarI2.c();
        HashSet<q.c> hashSet2 = cVarI.f3606a;
        if (hashSet2 != null && cVarI.c) {
            Iterator<q.c> it = hashSet2.iterator();
            while (it.hasNext()) {
                q.c next = it.next();
                q.d dVar2 = next.f3608d;
                boolean zA = a(dVar2);
                if (dVar2.y() && zA) {
                    q.e.X(dVar2, interfaceC0077b, new b.a(), 0);
                }
                if (dVar2.m() != 3 || zA) {
                    if (!dVar2.y()) {
                        q.c cVar6 = dVar2.D;
                        if (next == cVar6 && dVar2.F.f3610f == null) {
                            int iD = cVar6.d() + iC;
                            dVar2.F(iD, dVar2.r() + iD);
                        } else {
                            q.c cVar7 = dVar2.F;
                            if (next == cVar7 && cVar6.f3610f == null) {
                                int iD2 = iC - cVar7.d();
                                dVar2.F(iD2 - dVar2.r(), iD2);
                            } else if (next == cVar6 && (cVar3 = cVar7.f3610f) != null && cVar3.c && !dVar2.w()) {
                                c(interfaceC0077b, dVar2, z4);
                            }
                        }
                        b(dVar2, interfaceC0077b, z4);
                    }
                } else if (dVar2.m() == 3 && dVar2.f3642p >= 0 && dVar2.o >= 0 && (dVar2.f3624c0 == 8 || (dVar2.l == 0 && dVar2.S == 0.0f))) {
                    if (!dVar2.w() && !dVar2.A) {
                        q.c cVar8 = dVar2.D;
                        if (((next == cVar8 && (cVar5 = dVar2.F.f3610f) != null && cVar5.c) || (next == dVar2.F && (cVar4 = cVar8.f3610f) != null && cVar4.c)) && !dVar2.w()) {
                            d(dVar, interfaceC0077b, dVar2, z4);
                        }
                    }
                }
            }
        }
        if ((dVar instanceof q.f) || (hashSet = cVarI2.f3606a) == null || !cVarI2.c) {
            return;
        }
        Iterator<q.c> it2 = hashSet.iterator();
        while (it2.hasNext()) {
            q.c next2 = it2.next();
            q.d dVar3 = next2.f3608d;
            boolean zA2 = a(dVar3);
            if (dVar3.y() && zA2) {
                q.e.X(dVar3, interfaceC0077b, new b.a(), 0);
            }
            q.c cVar9 = dVar3.D;
            boolean z5 = (next2 == cVar9 && (cVar2 = dVar3.F.f3610f) != null && cVar2.c) || (next2 == dVar3.F && (cVar = cVar9.f3610f) != null && cVar.c);
            if (dVar3.m() != 3 || zA2) {
                if (!dVar3.y()) {
                    q.c cVar10 = dVar3.D;
                    if (next2 == cVar10 && dVar3.F.f3610f == null) {
                        int iD3 = cVar10.d() + iC2;
                        dVar3.F(iD3, dVar3.r() + iD3);
                    } else {
                        q.c cVar11 = dVar3.F;
                        if (next2 == cVar11 && cVar10.f3610f == null) {
                            int iD4 = iC2 - cVar11.d();
                            dVar3.F(iD4 - dVar3.r(), iD4);
                        } else if (z5 && !dVar3.w()) {
                            c(interfaceC0077b, dVar3, z4);
                        }
                    }
                    b(dVar3, interfaceC0077b, z4);
                }
            } else if (dVar3.m() == 3 && dVar3.f3642p >= 0 && dVar3.o >= 0 && (dVar3.f3624c0 == 8 || (dVar3.l == 0 && dVar3.S == 0.0f))) {
                if (!dVar3.w() && !dVar3.A && z5 && !dVar3.w()) {
                    d(dVar, interfaceC0077b, dVar3, z4);
                }
            }
        }
    }

    public static void c(b.InterfaceC0077b interfaceC0077b, q.d dVar, boolean z4) {
        float f5 = dVar.Z;
        int iC = dVar.D.f3610f.c();
        int iC2 = dVar.F.f3610f.c();
        int iD = dVar.D.d() + iC;
        int iD2 = iC2 - dVar.F.d();
        if (iC == iC2) {
            f5 = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int iR = dVar.r();
        int i3 = (iC2 - iC) - iR;
        if (iC > iC2) {
            i3 = (iC - iC2) - iR;
        }
        int i5 = ((int) ((f5 * i3) + 0.5f)) + iC;
        int i6 = i5 + iR;
        if (iC > iC2) {
            i6 = i5 - iR;
        }
        dVar.F(i5, i6);
        b(dVar, interfaceC0077b, z4);
    }

    public static void d(q.d dVar, b.InterfaceC0077b interfaceC0077b, q.d dVar2, boolean z4) {
        float f5 = dVar2.Z;
        int iD = dVar2.D.d() + dVar2.D.f3610f.c();
        int iC = dVar2.F.f3610f.c() - dVar2.F.d();
        if (iC >= iD) {
            int iR = dVar2.r();
            if (dVar2.f3624c0 != 8) {
                int i3 = dVar2.l;
                if (i3 == 2) {
                    if (!(dVar instanceof q.e)) {
                        dVar = dVar.P;
                    }
                    iR = (int) (dVar2.Z * 0.5f * dVar.r());
                } else if (i3 == 0) {
                    iR = iC - iD;
                }
                iR = Math.max(dVar2.o, iR);
                int i5 = dVar2.f3642p;
                if (i5 > 0) {
                    iR = Math.min(i5, iR);
                }
            }
            int i6 = iD + ((int) ((f5 * ((iC - iD) - iR)) + 0.5f));
            dVar2.F(i6, iR + i6);
            b(dVar2, interfaceC0077b, z4);
        }
    }

    public static void e(b.InterfaceC0077b interfaceC0077b, q.d dVar) {
        float f5 = dVar.f3621a0;
        int iC = dVar.E.f3610f.c();
        int iC2 = dVar.G.f3610f.c();
        int iD = dVar.E.d() + iC;
        int iD2 = iC2 - dVar.G.d();
        if (iC == iC2) {
            f5 = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int iL = dVar.l();
        int i3 = (iC2 - iC) - iL;
        if (iC > iC2) {
            i3 = (iC - iC2) - iL;
        }
        int i5 = (int) ((f5 * i3) + 0.5f);
        int i6 = iC + i5;
        int i7 = i6 + iL;
        if (iC > iC2) {
            i6 = iC - i5;
            i7 = i6 - iL;
        }
        dVar.G(i6, i7);
        g(dVar, interfaceC0077b);
    }

    public static void f(q.d dVar, b.InterfaceC0077b interfaceC0077b, q.d dVar2) {
        float f5 = dVar2.f3621a0;
        int iD = dVar2.E.d() + dVar2.E.f3610f.c();
        int iC = dVar2.G.f3610f.c() - dVar2.G.d();
        if (iC >= iD) {
            int iL = dVar2.l();
            if (dVar2.f3624c0 != 8) {
                int i3 = dVar2.f3640m;
                if (i3 == 2) {
                    if (!(dVar instanceof q.e)) {
                        dVar = dVar.P;
                    }
                    iL = (int) (f5 * 0.5f * dVar.l());
                } else if (i3 == 0) {
                    iL = iC - iD;
                }
                iL = Math.max(dVar2.f3644r, iL);
                int i5 = dVar2.f3645s;
                if (i5 > 0) {
                    iL = Math.min(i5, iL);
                }
            }
            int i6 = iD + ((int) ((f5 * ((iC - iD) - iL)) + 0.5f));
            dVar2.G(i6, iL + i6);
            g(dVar2, interfaceC0077b);
        }
    }

    public static void g(q.d dVar, b.InterfaceC0077b interfaceC0077b) {
        q.c cVar;
        q.c cVar2;
        q.c cVar3;
        q.c cVar4;
        q.c cVar5;
        if (!(dVar instanceof q.e) && dVar.y() && a(dVar)) {
            q.e.X(dVar, interfaceC0077b, new b.a(), 0);
        }
        q.c cVarI = dVar.i(c.a.TOP);
        q.c cVarI2 = dVar.i(c.a.BOTTOM);
        int iC = cVarI.c();
        int iC2 = cVarI2.c();
        HashSet<q.c> hashSet = cVarI.f3606a;
        if (hashSet != null && cVarI.c) {
            Iterator<q.c> it = hashSet.iterator();
            while (it.hasNext()) {
                q.c next = it.next();
                q.d dVar2 = next.f3608d;
                boolean zA = a(dVar2);
                if (dVar2.y() && zA) {
                    q.e.X(dVar2, interfaceC0077b, new b.a(), 0);
                }
                if (dVar2.q() != 3 || zA) {
                    if (!dVar2.y()) {
                        q.c cVar6 = dVar2.E;
                        if (next == cVar6 && dVar2.G.f3610f == null) {
                            int iD = cVar6.d() + iC;
                            dVar2.G(iD, dVar2.l() + iD);
                        } else {
                            q.c cVar7 = dVar2.G;
                            if (next == cVar7 && cVar7.f3610f == null) {
                                int iD2 = iC - cVar7.d();
                                dVar2.G(iD2 - dVar2.l(), iD2);
                            } else if (next == cVar6 && (cVar3 = cVar7.f3610f) != null && cVar3.c) {
                                e(interfaceC0077b, dVar2);
                            }
                        }
                        g(dVar2, interfaceC0077b);
                    }
                } else if (dVar2.q() == 3 && dVar2.f3645s >= 0 && dVar2.f3644r >= 0 && (dVar2.f3624c0 == 8 || (dVar2.f3640m == 0 && dVar2.S == 0.0f))) {
                    if (!dVar2.x() && !dVar2.A) {
                        q.c cVar8 = dVar2.E;
                        if (((next == cVar8 && (cVar5 = dVar2.G.f3610f) != null && cVar5.c) || (next == dVar2.G && (cVar4 = cVar8.f3610f) != null && cVar4.c)) && !dVar2.x()) {
                            f(dVar, interfaceC0077b, dVar2);
                        }
                    }
                }
            }
        }
        if (dVar instanceof q.f) {
            return;
        }
        HashSet<q.c> hashSet2 = cVarI2.f3606a;
        if (hashSet2 != null && cVarI2.c) {
            Iterator<q.c> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                q.c next2 = it2.next();
                q.d dVar3 = next2.f3608d;
                boolean zA2 = a(dVar3);
                if (dVar3.y() && zA2) {
                    q.e.X(dVar3, interfaceC0077b, new b.a(), 0);
                }
                q.c cVar9 = dVar3.E;
                boolean z4 = (next2 == cVar9 && (cVar2 = dVar3.G.f3610f) != null && cVar2.c) || (next2 == dVar3.G && (cVar = cVar9.f3610f) != null && cVar.c);
                if (dVar3.q() != 3 || zA2) {
                    if (!dVar3.y()) {
                        q.c cVar10 = dVar3.E;
                        if (next2 == cVar10 && dVar3.G.f3610f == null) {
                            int iD3 = cVar10.d() + iC2;
                            dVar3.G(iD3, dVar3.l() + iD3);
                        } else {
                            q.c cVar11 = dVar3.G;
                            if (next2 == cVar11 && cVar10.f3610f == null) {
                                int iD4 = iC2 - cVar11.d();
                                dVar3.G(iD4 - dVar3.l(), iD4);
                            } else if (z4 && !dVar3.x()) {
                                e(interfaceC0077b, dVar3);
                            }
                        }
                        g(dVar3, interfaceC0077b);
                    }
                } else if (dVar3.q() == 3 && dVar3.f3645s >= 0 && dVar3.f3644r >= 0 && (dVar3.f3624c0 == 8 || (dVar3.f3640m == 0 && dVar3.S == 0.0f))) {
                    if (!dVar3.x() && !dVar3.A && z4 && !dVar3.x()) {
                        f(dVar, interfaceC0077b, dVar3);
                    }
                }
            }
        }
        q.c cVarI3 = dVar.i(c.a.BASELINE);
        if (cVarI3.f3606a == null || !cVarI3.c) {
            return;
        }
        int iC3 = cVarI3.c();
        for (q.c cVar12 : cVarI3.f3606a) {
            q.d dVar4 = cVar12.f3608d;
            boolean zA3 = a(dVar4);
            if (dVar4.y() && zA3) {
                q.e.X(dVar4, interfaceC0077b, new b.a(), 0);
            }
            if (dVar4.q() != 3 || zA3) {
                if (!dVar4.y() && cVar12 == dVar4.H) {
                    if (dVar4.f3649y) {
                        int i3 = iC3 - dVar4.W;
                        int i5 = dVar4.R + i3;
                        dVar4.V = i3;
                        dVar4.E.j(i3);
                        dVar4.G.j(i5);
                        q.c cVar13 = dVar4.H;
                        cVar13.f3607b = iC3;
                        cVar13.c = true;
                        dVar4.f3634i = true;
                    }
                    g(dVar4, interfaceC0077b);
                }
            }
        }
    }
}
