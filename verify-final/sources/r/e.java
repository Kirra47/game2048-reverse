package r;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import r.b;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q.e f3767a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q.e f3769d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b.InterfaceC0077b f3771f;
    public b.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<m> f3772h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3768b = true;
    public boolean c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<p> f3770e = new ArrayList<>();

    public e(q.e eVar) {
        new ArrayList();
        this.f3771f = null;
        this.g = new b.a();
        this.f3772h = new ArrayList<>();
        this.f3767a = eVar;
        this.f3769d = eVar;
    }

    public final void a(f fVar, int i3, int i5, f fVar2, ArrayList<m> arrayList, m mVar) {
        p pVar = fVar.f3775d;
        if (pVar.c == null) {
            q.e eVar = this.f3767a;
            if (pVar == eVar.f3625d || pVar == eVar.f3627e) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i5);
                arrayList.add(mVar);
            }
            pVar.c = mVar;
            mVar.f3786b.add(pVar);
            for (d dVar : pVar.f3798h.f3781k) {
                if (dVar instanceof f) {
                    a((f) dVar, i3, 0, fVar2, arrayList, mVar);
                }
            }
            for (d dVar2 : pVar.f3799i.f3781k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i3, 1, fVar2, arrayList, mVar);
                }
            }
            if (i3 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f3787k.f3781k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i3, 2, fVar2, arrayList, mVar);
                    }
                }
            }
            Iterator<f> it = pVar.f3798h.l.iterator();
            while (it.hasNext()) {
                a(it.next(), i3, 0, fVar2, arrayList, mVar);
            }
            Iterator<f> it2 = pVar.f3799i.l.iterator();
            while (it2.hasNext()) {
                a(it2.next(), i3, 1, fVar2, arrayList, mVar);
            }
            if (i3 == 1 && (pVar instanceof n)) {
                Iterator<f> it3 = ((n) pVar).f3787k.l.iterator();
                while (it3.hasNext()) {
                    a(it3.next(), i3, 2, fVar2, arrayList, mVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(q.e eVar) {
        int iR;
        int i3;
        int iL;
        int i5;
        e eVar2;
        q.d dVar;
        g gVar;
        int iL2;
        for (q.d dVar2 : eVar.f3669l0) {
            int[] iArr = dVar2.O;
            int i6 = iArr[0];
            int i7 = iArr[1];
            if (dVar2.f3624c0 != 8) {
                float f5 = dVar2.f3643q;
                if (f5 < 1.0f && i6 == 3) {
                    dVar2.l = 2;
                }
                float f6 = dVar2.t;
                if (f6 < 1.0f && i7 == 3) {
                    dVar2.f3640m = 2;
                }
                if (dVar2.S > 0.0f) {
                    if (i6 == 3 && (i7 == 2 || i7 == 1)) {
                        dVar2.l = 3;
                    } else if (i7 != 3 || (i6 != 2 && i6 != 1)) {
                        if (i6 == 3 && i7 == 3) {
                            if (dVar2.l == 0) {
                                dVar2.l = 3;
                            }
                            if (dVar2.f3640m == 0) {
                                dVar2.f3640m = 3;
                            }
                        }
                    }
                }
                int i8 = (i6 == 3 && dVar2.l == 1 && (dVar2.D.f3610f == null || dVar2.F.f3610f == null)) ? 2 : i6;
                int i9 = (i7 == 3 && dVar2.f3640m == 1 && (dVar2.E.f3610f == null || dVar2.G.f3610f == null)) ? 2 : i7;
                l lVar = dVar2.f3625d;
                lVar.f3795d = i8;
                int i10 = dVar2.l;
                lVar.f3793a = i10;
                n nVar = dVar2.f3627e;
                nVar.f3795d = i9;
                int i11 = dVar2.f3640m;
                nVar.f3793a = i11;
                if ((i8 == 4 || i8 == 1 || i8 == 2) && (i9 == 4 || i9 == 1 || i9 == 2)) {
                    int iR2 = dVar2.r();
                    if (i8 == 4) {
                        iR = (eVar.r() - dVar2.D.g) - dVar2.F.g;
                        i3 = 1;
                    } else {
                        iR = iR2;
                        i3 = i8;
                    }
                    int iL3 = dVar2.l();
                    if (i9 == 4) {
                        iL = (eVar.l() - dVar2.E.g) - dVar2.G.g;
                        i5 = 1;
                        eVar2 = this;
                        dVar = dVar2;
                        eVar2.f(dVar, i3, iR, i5, iL);
                        dVar2.f3625d.f3796e.c(dVar2.r());
                        dVar2.f3627e.f3796e.c(dVar2.l());
                    } else {
                        iL = iL3;
                        i5 = i9;
                        eVar2 = this;
                        dVar = dVar2;
                        eVar2.f(dVar, i3, iR, i5, iL);
                        dVar2.f3625d.f3796e.c(dVar2.r());
                        dVar2.f3627e.f3796e.c(dVar2.l());
                    }
                } else if (i8 == 3 && (i9 == 2 || i9 == 1)) {
                    if (i10 == 3) {
                        if (i9 == 2) {
                            f(dVar2, 2, 0, 2, 0);
                        }
                        int iL4 = dVar2.l();
                        iL = iL4;
                        iR = (int) ((iL4 * dVar2.S) + 0.5f);
                        i5 = 1;
                    } else if (i10 == 1) {
                        f(dVar2, 2, 0, i9, 0);
                        gVar = dVar2.f3625d.f3796e;
                        iL2 = dVar2.r();
                        gVar.f3782m = iL2;
                    } else {
                        if (i10 == 2) {
                            int[] iArr2 = eVar.O;
                            if (iArr2[0] == 1 || iArr2[0] == 4) {
                                iR = (int) ((f5 * eVar.r()) + 0.5f);
                                iL = dVar2.l();
                                i5 = i9;
                            }
                        } else {
                            q.c[] cVarArr = dVar2.L;
                            if (cVarArr[0].f3610f == null || cVarArr[1].f3610f == null) {
                            }
                            i5 = i9;
                            i3 = 2;
                            iR = 0;
                            iL = 0;
                            eVar2 = this;
                            dVar = dVar2;
                            eVar2.f(dVar, i3, iR, i5, iL);
                            dVar2.f3625d.f3796e.c(dVar2.r());
                            dVar2.f3627e.f3796e.c(dVar2.l());
                        }
                        if (i9 == 3) {
                            if (i8 == 3) {
                            }
                        }
                    }
                    i3 = 1;
                    eVar2 = this;
                    dVar = dVar2;
                    eVar2.f(dVar, i3, iR, i5, iL);
                    dVar2.f3625d.f3796e.c(dVar2.r());
                    dVar2.f3627e.f3796e.c(dVar2.l());
                } else if (i9 == 3 || !(i8 == 2 || i8 == 1)) {
                    if (i8 == 3 && i9 == 3) {
                        if (i10 == 1 || i11 == 1) {
                            f(dVar2, 2, 0, 2, 0);
                            dVar2.f3625d.f3796e.f3782m = dVar2.r();
                            gVar = dVar2.f3627e.f3796e;
                            iL2 = dVar2.l();
                            gVar.f3782m = iL2;
                        } else if (i11 == 2 && i10 == 2) {
                            int[] iArr3 = eVar.O;
                            if (iArr3[0] == 1 || iArr3[0] == 1) {
                                if (iArr3[1] == 1 || iArr3[1] == 1) {
                                    iR = (int) ((f5 * eVar.r()) + 0.5f);
                                    iL = (int) ((f6 * eVar.l()) + 0.5f);
                                    i5 = 1;
                                    eVar2 = this;
                                    dVar = dVar2;
                                    i3 = 1;
                                    eVar2.f(dVar, i3, iR, i5, iL);
                                    dVar2.f3625d.f3796e.c(dVar2.r());
                                    dVar2.f3627e.f3796e.c(dVar2.l());
                                }
                            }
                        }
                    }
                } else if (i11 == 3) {
                    if (i8 == 2) {
                        f(dVar2, 2, 0, 2, 0);
                    }
                    iR = dVar2.r();
                    float f7 = dVar2.S;
                    if (dVar2.T == -1) {
                        f7 = 1.0f / f7;
                    }
                    iL = (int) ((iR * f7) + 0.5f);
                    i5 = 1;
                    eVar2 = this;
                    dVar = dVar2;
                    i3 = 1;
                    eVar2.f(dVar, i3, iR, i5, iL);
                    dVar2.f3625d.f3796e.c(dVar2.r());
                    dVar2.f3627e.f3796e.c(dVar2.l());
                } else if (i11 == 1) {
                    f(dVar2, i8, 0, 2, 0);
                    gVar = dVar2.f3627e.f3796e;
                    iL2 = dVar2.l();
                    gVar.f3782m = iL2;
                } else {
                    if (i11 == 2) {
                        int[] iArr4 = eVar.O;
                        if (iArr4[1] == 1 || iArr4[1] == 4) {
                            iR = dVar2.r();
                            iL = (int) ((f6 * eVar.l()) + 0.5f);
                            i3 = i8;
                            i5 = 1;
                            eVar2 = this;
                            dVar = dVar2;
                            eVar2.f(dVar, i3, iR, i5, iL);
                            dVar2.f3625d.f3796e.c(dVar2.r());
                            dVar2.f3627e.f3796e.c(dVar2.l());
                        }
                    } else {
                        q.c[] cVarArr2 = dVar2.L;
                        if (cVarArr2[2].f3610f == null || cVarArr2[3].f3610f == null) {
                            i5 = i9;
                            i3 = 2;
                            iR = 0;
                            iL = 0;
                            eVar2 = this;
                            dVar = dVar2;
                            eVar2.f(dVar, i3, iR, i5, iL);
                            dVar2.f3625d.f3796e.c(dVar2.r());
                            dVar2.f3627e.f3796e.c(dVar2.l());
                        }
                    }
                    if (i8 == 3) {
                    }
                }
            }
            dVar2.f3620a = true;
        }
        return false;
    }

    public void c() {
        p jVar;
        ArrayList<p> arrayList = this.f3770e;
        arrayList.clear();
        this.f3769d.f3625d.f();
        this.f3769d.f3627e.f();
        arrayList.add(this.f3769d.f3625d);
        arrayList.add(this.f3769d.f3627e);
        HashSet hashSet = null;
        for (q.d dVar : this.f3769d.f3669l0) {
            if (dVar instanceof q.f) {
                jVar = new j(dVar);
            } else {
                if (dVar.w()) {
                    if (dVar.f3622b == null) {
                        dVar.f3622b = new c(dVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f3622b);
                } else {
                    arrayList.add(dVar.f3625d);
                }
                if (dVar.x()) {
                    if (dVar.c == null) {
                        dVar.c = new c(dVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.c);
                } else {
                    arrayList.add(dVar.f3627e);
                }
                if (dVar instanceof q.h) {
                    jVar = new k(dVar);
                }
            }
            arrayList.add(jVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (p pVar : arrayList) {
            if (pVar.f3794b != this.f3769d) {
                pVar.d();
            }
        }
        this.f3772h.clear();
        m.c = 0;
        e(this.f3767a.f3625d, 0, this.f3772h);
        e(this.f3767a.f3627e, 1, this.f3772h);
        this.f3768b = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(q.e eVar, int i3) {
        long j3;
        long jB;
        e eVar2 = this;
        q.e eVar3 = eVar;
        int size = eVar2.f3772h.size();
        long jMax = 0;
        long j5 = 0;
        int i5 = 0;
        while (i5 < size) {
            m mVar = eVar2.f3772h.get(i5);
            p pVar = mVar.f3785a;
            if (pVar instanceof c) {
                if (((c) pVar).f3797f == i3) {
                    f fVar = (i3 == 0 ? eVar3.f3625d : eVar3.f3627e).f3798h;
                    f fVar2 = (i3 == 0 ? eVar3.f3625d : eVar3.f3627e).f3799i;
                    boolean zContains = pVar.f3798h.l.contains(fVar);
                    boolean zContains2 = mVar.f3785a.f3799i.l.contains(fVar2);
                    long j6 = mVar.f3785a.j();
                    if (zContains && zContains2) {
                        long jB2 = mVar.b(mVar.f3785a.f3798h, j5);
                        long jA = mVar.a(mVar.f3785a.f3799i, j5);
                        long j7 = jB2 - j6;
                        p pVar2 = mVar.f3785a;
                        int i6 = pVar2.f3799i.f3777f;
                        if (j7 >= (-i6)) {
                            j7 += (long) i6;
                        }
                        long j8 = (-jA) - j6;
                        long j9 = pVar2.f3798h.f3777f;
                        long j10 = j8 - j9;
                        if (j10 >= j9) {
                            j10 -= j9;
                        }
                        q.d dVar = pVar2.f3794b;
                        Objects.requireNonNull(dVar);
                        float f5 = i3 == 0 ? dVar.Z : i3 == 1 ? dVar.f3621a0 : -1.0f;
                        float f6 = f5 > 0.0f ? (long) ((j7 / (1.0f - f5)) + (j10 / f5)) : 0L;
                        long jD = ((long) ((f6 * f5) + 0.5f)) + j6 + ((long) androidx.activity.result.a.d(1.0f, f5, f6, 0.5f));
                        p pVar3 = mVar.f3785a;
                        j5 = (((long) pVar3.f3798h.f3777f) + jD) - ((long) pVar3.f3799i.f3777f);
                    } else {
                        p pVar4 = mVar.f3785a;
                        if (zContains) {
                            jB = mVar.b(pVar4.f3798h, r0.f3777f);
                            j3 = ((long) mVar.f3785a.f3798h.f3777f) + j6;
                        } else if (zContains2) {
                            long jA2 = mVar.a(pVar4.f3799i, r0.f3777f);
                            j3 = ((long) (-mVar.f3785a.f3799i.f3777f)) + j6;
                            jB = -jA2;
                        } else {
                            j5 = (pVar4.j() + ((long) pVar4.f3798h.f3777f)) - ((long) mVar.f3785a.f3799i.f3777f);
                        }
                        j5 = Math.max(jB, j3);
                    }
                }
            } else if (i3 == 0) {
                if (!(pVar instanceof l)) {
                }
            } else if (!(pVar instanceof n)) {
            }
            jMax = Math.max(jMax, j5);
            i5++;
            j5 = 0;
            eVar2 = this;
            eVar3 = eVar;
        }
        return (int) jMax;
    }

    public final void e(p pVar, int i3, ArrayList<m> arrayList) {
        for (d dVar : pVar.f3798h.f3781k) {
            if (dVar instanceof f) {
                a((f) dVar, i3, 0, pVar.f3799i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f3798h, i3, 0, pVar.f3799i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f3799i.f3781k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i3, 1, pVar.f3798h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f3799i, i3, 1, pVar.f3798h, arrayList, null);
            }
        }
        if (i3 == 1) {
            for (d dVar3 : ((n) pVar).f3787k.f3781k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i3, 2, null, arrayList, null);
                }
            }
        }
    }

    public final void f(q.d dVar, int i3, int i5, int i6, int i7) {
        b.a aVar = this.g;
        aVar.f3758a = i3;
        aVar.f3759b = i6;
        aVar.c = i5;
        aVar.f3760d = i7;
        ((ConstraintLayout.b) this.f3771f).b(dVar, aVar);
        dVar.M(this.g.f3761e);
        dVar.H(this.g.f3762f);
        b.a aVar2 = this.g;
        dVar.f3649y = aVar2.f3763h;
        dVar.E(aVar2.g);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r10 == 3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r8 == 3) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        r2.f3782m = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        r2.c(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g() {
        g gVar;
        int iR;
        g gVar2;
        for (q.d dVar : this.f3767a.f3669l0) {
            if (!dVar.f3620a) {
                int[] iArr = dVar.O;
                boolean z4 = false;
                int i3 = iArr[0];
                int i5 = iArr[1];
                int i6 = dVar.l;
                int i7 = dVar.f3640m;
                boolean z5 = i3 == 2 || (i3 == 3 && i6 == 1);
                if (i5 == 2 || (i5 == 3 && i7 == 1)) {
                    z4 = true;
                }
                g gVar3 = dVar.f3625d.f3796e;
                boolean z6 = gVar3.f3780j;
                g gVar4 = dVar.f3627e.f3796e;
                boolean z7 = gVar4.f3780j;
                if (z6 && z7) {
                    f(dVar, 1, gVar3.g, 1, gVar4.g);
                } else if (z6 && z4) {
                    f(dVar, 1, gVar3.g, 2, gVar4.g);
                    gVar = dVar.f3627e.f3796e;
                    iR = dVar.l();
                } else {
                    if (z7 && z5) {
                        f(dVar, 2, gVar3.g, 1, gVar4.g);
                        gVar = dVar.f3625d.f3796e;
                        iR = dVar.r();
                    }
                    if (!dVar.f3620a && (gVar2 = dVar.f3627e.l) != null) {
                        gVar2.c(dVar.W);
                    }
                }
                dVar.f3620a = true;
                if (!dVar.f3620a) {
                }
            }
        }
    }
}
