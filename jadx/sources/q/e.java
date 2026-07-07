package q;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import q.c;
import r.b;
import r.o;
import r.p;

/* JADX INFO: loaded from: classes.dex */
public class e extends j {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f3640r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f3641s0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public r.b f3637m0 = new r.b(this);
    public r.e n0 = new r.e(this);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public b.InterfaceC0077b f3638o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f3639p0 = false;
    public p.d q0 = new p.d();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f3642t0 = 0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f3643u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public b[] f3644v0 = new b[4];

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public b[] f3645w0 = new b[4];

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f3646x0 = 257;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f3647y0 = false;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f3648z0 = false;
    public WeakReference<c> A0 = null;
    public WeakReference<c> B0 = null;
    public WeakReference<c> C0 = null;
    public WeakReference<c> D0 = null;
    public b.a E0 = new b.a();

    public static boolean X(d dVar, b.InterfaceC0077b interfaceC0077b, b.a aVar, int i3) {
        int i5;
        int i6;
        if (interfaceC0077b == null) {
            return false;
        }
        aVar.f3744a = dVar.m();
        aVar.f3745b = dVar.q();
        aVar.c = dVar.r();
        aVar.f3746d = dVar.l();
        aVar.f3750i = false;
        aVar.f3751j = i3;
        boolean z4 = aVar.f3744a == 3;
        boolean z5 = aVar.f3745b == 3;
        boolean z6 = z4 && dVar.S > 0.0f;
        boolean z7 = z5 && dVar.S > 0.0f;
        if (z4 && dVar.u(0) && dVar.l == 0 && !z6) {
            aVar.f3744a = 2;
            if (z5 && dVar.f3626m == 0) {
                aVar.f3744a = 1;
            }
            z4 = false;
        }
        if (z5 && dVar.u(1) && dVar.f3626m == 0 && !z7) {
            aVar.f3745b = 2;
            if (z4 && dVar.l == 0) {
                aVar.f3745b = 1;
            }
            z5 = false;
        }
        if (dVar.z()) {
            aVar.f3744a = 1;
            z4 = false;
        }
        if (dVar.A()) {
            aVar.f3745b = 1;
            z5 = false;
        }
        if (z6) {
            if (dVar.f3627n[0] == 4) {
                aVar.f3744a = 1;
            } else if (!z5) {
                if (aVar.f3745b == 1) {
                    i6 = aVar.f3746d;
                } else {
                    aVar.f3744a = 2;
                    ((ConstraintLayout.b) interfaceC0077b).b(dVar, aVar);
                    i6 = aVar.f3748f;
                }
                aVar.f3744a = 1;
                int i7 = dVar.T;
                aVar.c = (int) ((i7 == 0 || i7 == -1) ? dVar.S * i6 : dVar.S / i6);
            }
        }
        if (z7) {
            if (dVar.f3627n[1] == 4) {
                aVar.f3745b = 1;
            } else if (!z4) {
                if (aVar.f3744a == 1) {
                    i5 = aVar.c;
                } else {
                    aVar.f3745b = 2;
                    ((ConstraintLayout.b) interfaceC0077b).b(dVar, aVar);
                    i5 = aVar.f3747e;
                }
                aVar.f3745b = 1;
                int i8 = dVar.T;
                aVar.f3746d = (int) ((i8 == 0 || i8 == -1) ? i5 / dVar.S : i5 * dVar.S);
            }
        }
        ((ConstraintLayout.b) interfaceC0077b).b(dVar, aVar);
        dVar.M(aVar.f3747e);
        dVar.H(aVar.f3748f);
        dVar.f3635y = aVar.f3749h;
        dVar.E(aVar.g);
        aVar.f3751j = 0;
        return aVar.f3750i;
    }

    @Override // q.j, q.d
    public void B() {
        this.q0.u();
        this.f3640r0 = 0;
        this.f3641s0 = 0;
        super.B();
    }

    @Override // q.d
    public void N(boolean z4, boolean z5) {
        super.N(z4, z5);
        int size = this.f3655l0.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3655l0.get(i3).N(z4, z5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0615 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x087c  */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // q.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void P() {
        int i3;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        p.d dVar;
        int i9;
        boolean z5;
        int i10;
        int i11;
        boolean z6;
        boolean z7;
        boolean z8;
        ?? r6;
        boolean z9;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iC;
        int iC2;
        ArrayList arrayList;
        Object obj;
        Object obj2;
        boolean z12;
        int i16;
        int iR;
        int i17;
        int iL;
        this.U = 0;
        this.V = 0;
        this.f3647y0 = false;
        this.f3648z0 = false;
        int size = this.f3655l0.size();
        int iMax = Math.max(0, r());
        int iMax2 = Math.max(0, l());
        int[] iArr = this.O;
        int i18 = iArr[1];
        int i19 = iArr[0];
        if (s.d.H(this.f3646x0, 1)) {
            b.InterfaceC0077b interfaceC0077b = this.f3638o0;
            int iM = m();
            int iQ = q();
            C();
            ArrayList<d> arrayList2 = this.f3655l0;
            int size2 = arrayList2.size();
            for (int i20 = 0; i20 < size2; i20++) {
                arrayList2.get(i20).C();
            }
            boolean z13 = this.f3639p0;
            if (iM == 1) {
                F(0, r());
            } else {
                c cVar = this.D;
                cVar.f3593b = 0;
                cVar.c = true;
                this.U = 0;
            }
            boolean z14 = false;
            boolean z15 = false;
            for (int i21 = 0; i21 < size2; i21++) {
                d dVar2 = arrayList2.get(i21);
                if (dVar2 instanceof f) {
                    f fVar = (f) dVar2;
                    if (fVar.f3652p0 == 1) {
                        int iR2 = fVar.f3650m0;
                        if (iR2 == -1) {
                            if (fVar.n0 == -1 || !z()) {
                                if (z()) {
                                    iR2 = (int) ((fVar.f3649l0 * r()) + 0.5f);
                                }
                                z14 = true;
                            } else {
                                iR2 = r() - fVar.n0;
                            }
                            fVar.P(iR2);
                            z14 = true;
                        } else {
                            fVar.P(iR2);
                            z14 = true;
                        }
                    }
                } else if ((dVar2 instanceof a) && ((a) dVar2).R() == 0) {
                    z15 = true;
                }
            }
            if (z14) {
                for (int i22 = 0; i22 < size2; i22++) {
                    d dVar3 = arrayList2.get(i22);
                    if (dVar3 instanceof f) {
                        f fVar2 = (f) dVar3;
                        if (fVar2.f3652p0 == 1) {
                            r.h.b(fVar2, interfaceC0077b, z13);
                        }
                    }
                }
            }
            r.h.b(this, interfaceC0077b, z13);
            if (z15) {
                for (int i23 = 0; i23 < size2; i23++) {
                    d dVar4 = arrayList2.get(i23);
                    if (dVar4 instanceof a) {
                        a aVar = (a) dVar4;
                        if (aVar.R() == 0 && aVar.Q()) {
                            r.h.b(aVar, interfaceC0077b, z13);
                        }
                    }
                }
            }
            if (iQ == 1) {
                G(0, l());
            } else {
                c cVar2 = this.E;
                cVar2.f3593b = 0;
                cVar2.c = true;
                this.V = 0;
            }
            boolean z16 = false;
            boolean z17 = false;
            for (int i24 = 0; i24 < size2; i24++) {
                d dVar5 = arrayList2.get(i24);
                if (dVar5 instanceof f) {
                    f fVar3 = (f) dVar5;
                    if (fVar3.f3652p0 == 0) {
                        int iL2 = fVar3.f3650m0;
                        if (iL2 == -1) {
                            if (fVar3.n0 == -1 || !A()) {
                                if (A()) {
                                    iL2 = (int) ((fVar3.f3649l0 * l()) + 0.5f);
                                }
                                z16 = true;
                            } else {
                                iL2 = l() - fVar3.n0;
                            }
                            fVar3.P(iL2);
                            z16 = true;
                        } else {
                            fVar3.P(iL2);
                            z16 = true;
                        }
                    }
                } else if ((dVar5 instanceof a) && ((a) dVar5).R() == 1) {
                    z17 = true;
                }
            }
            if (z16) {
                for (int i25 = 0; i25 < size2; i25++) {
                    d dVar6 = arrayList2.get(i25);
                    if (dVar6 instanceof f) {
                        f fVar4 = (f) dVar6;
                        if (fVar4.f3652p0 == 0) {
                            r.h.g(fVar4, interfaceC0077b);
                        }
                    }
                }
            }
            r.h.g(this, interfaceC0077b);
            if (z17) {
                for (int i26 = 0; i26 < size2; i26++) {
                    d dVar7 = arrayList2.get(i26);
                    if (dVar7 instanceof a) {
                        a aVar2 = (a) dVar7;
                        if (aVar2.R() == 1 && aVar2.Q()) {
                            r.h.g(aVar2, interfaceC0077b);
                        }
                    }
                }
            }
            for (int i27 = 0; i27 < size2; i27++) {
                d dVar8 = arrayList2.get(i27);
                if (dVar8.y() && r.h.a(dVar8)) {
                    X(dVar8, interfaceC0077b, r.h.f3769a, 0);
                    r.h.b(dVar8, interfaceC0077b, z13);
                    r.h.g(dVar8, interfaceC0077b);
                }
            }
            for (int i28 = 0; i28 < size; i28++) {
                d dVar9 = this.f3655l0.get(i28);
                if (dVar9.y() && !(dVar9 instanceof f) && !(dVar9 instanceof a) && !(dVar9 instanceof i) && !dVar9.A) {
                    if (!(dVar9.k(0) == 3 && dVar9.l != 1 && dVar9.k(1) == 3 && dVar9.f3626m != 1)) {
                        X(dVar9, this.f3638o0, new b.a(), 0);
                    }
                }
            }
        }
        if (size <= 2 || !((i19 == 2 || i18 == 2) && s.d.H(this.f3646x0, 1024))) {
            i3 = size;
            i5 = i19;
            i6 = iMax;
            i7 = iMax2;
            i8 = i18;
        } else {
            b.InterfaceC0077b interfaceC0077b2 = this.f3638o0;
            c.a aVar3 = c.a.CENTER;
            ArrayList<d> arrayList3 = this.f3655l0;
            int size3 = arrayList3.size();
            int i29 = 0;
            while (true) {
                if (i29 >= size3) {
                    ArrayList arrayList4 = null;
                    int i30 = 0;
                    ArrayList<h> arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList<h> arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    while (i30 < size3) {
                        int i31 = size;
                        d dVar10 = arrayList3.get(i30);
                        int i32 = iMax2;
                        int i33 = i18;
                        int i34 = iMax;
                        int i35 = i19;
                        if (!r.i.c(m(), q(), dVar10.m(), dVar10.q())) {
                            X(dVar10, interfaceC0077b2, this.E0, 0);
                        }
                        boolean z18 = dVar10 instanceof f;
                        if (z18) {
                            f fVar5 = (f) dVar10;
                            if (fVar5.f3652p0 == 0) {
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(fVar5);
                            }
                            if (fVar5.f3652p0 == 1) {
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(fVar5);
                            }
                        }
                        if (dVar10 instanceof h) {
                            if (dVar10 instanceof a) {
                                a aVar4 = (a) dVar10;
                                if (aVar4.R() == 0) {
                                    if (arrayList5 == null) {
                                        arrayList5 = new ArrayList();
                                    }
                                    arrayList5.add(aVar4);
                                }
                                int iR3 = aVar4.R();
                                obj = aVar4;
                                if (iR3 == 1) {
                                    if (arrayList7 == null) {
                                        arrayList = new ArrayList();
                                        obj2 = aVar4;
                                        arrayList7 = arrayList;
                                        obj = obj2;
                                    }
                                    arrayList7.add(obj);
                                }
                            } else {
                                h hVar = (h) dVar10;
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(hVar);
                                obj = hVar;
                                if (arrayList7 == null) {
                                    arrayList = new ArrayList();
                                    obj2 = hVar;
                                    arrayList7 = arrayList;
                                    obj = obj2;
                                }
                                arrayList7.add(obj);
                            }
                        }
                        if (dVar10.D.f3596f == null && dVar10.F.f3596f == null && !z18 && !(dVar10 instanceof a)) {
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            arrayList8.add(dVar10);
                        }
                        if (dVar10.E.f3596f == null && dVar10.G.f3596f == null && dVar10.H.f3596f == null && !z18 && !(dVar10 instanceof a)) {
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            ArrayList arrayList10 = arrayList9;
                            arrayList10.add(dVar10);
                            arrayList9 = arrayList10;
                        }
                        i30++;
                        iMax2 = i32;
                        size = i31;
                        i18 = i33;
                        iMax = i34;
                        i19 = i35;
                    }
                    i12 = iMax;
                    i3 = size;
                    i13 = iMax2;
                    i14 = i19;
                    i15 = i18;
                    ArrayList<o> arrayList11 = new ArrayList<>();
                    if (arrayList4 != null) {
                        Iterator it = arrayList4.iterator();
                        while (it.hasNext()) {
                            r.i.a((f) it.next(), 0, arrayList11, null);
                        }
                    }
                    o oVar = null;
                    int i36 = 0;
                    if (arrayList5 != null) {
                        for (h hVar2 : arrayList5) {
                            o oVarA = r.i.a(hVar2, i36, arrayList11, oVar);
                            hVar2.P(arrayList11, i36, oVarA);
                            oVarA.b(arrayList11);
                            oVar = null;
                            i36 = 0;
                        }
                    }
                    HashSet<c> hashSet = i(c.a.LEFT).f3592a;
                    if (hashSet != null) {
                        Iterator<c> it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            r.i.a(it2.next().f3594d, 0, arrayList11, null);
                        }
                    }
                    HashSet<c> hashSet2 = i(c.a.RIGHT).f3592a;
                    if (hashSet2 != null) {
                        Iterator<c> it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            r.i.a(it3.next().f3594d, 0, arrayList11, null);
                        }
                    }
                    HashSet<c> hashSet3 = i(aVar3).f3592a;
                    if (hashSet3 != null) {
                        Iterator<c> it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            r.i.a(it4.next().f3594d, 0, arrayList11, null);
                        }
                    }
                    o oVar2 = null;
                    if (arrayList8 != null) {
                        Iterator it5 = arrayList8.iterator();
                        while (it5.hasNext()) {
                            r.i.a((d) it5.next(), 0, arrayList11, null);
                        }
                    }
                    if (arrayList6 != null) {
                        Iterator it6 = arrayList6.iterator();
                        while (it6.hasNext()) {
                            r.i.a((f) it6.next(), 1, arrayList11, null);
                        }
                    }
                    int i37 = 1;
                    if (arrayList7 != null) {
                        for (h hVar3 : arrayList7) {
                            o oVarA2 = r.i.a(hVar3, i37, arrayList11, oVar2);
                            hVar3.P(arrayList11, i37, oVarA2);
                            oVarA2.b(arrayList11);
                            oVar2 = null;
                            i37 = 1;
                        }
                    }
                    HashSet<c> hashSet4 = i(c.a.TOP).f3592a;
                    if (hashSet4 != null) {
                        Iterator<c> it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            r.i.a(it7.next().f3594d, 1, arrayList11, null);
                        }
                    }
                    HashSet<c> hashSet5 = i(c.a.BASELINE).f3592a;
                    if (hashSet5 != null) {
                        Iterator<c> it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            r.i.a(it8.next().f3594d, 1, arrayList11, null);
                        }
                    }
                    HashSet<c> hashSet6 = i(c.a.BOTTOM).f3592a;
                    if (hashSet6 != null) {
                        Iterator<c> it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            r.i.a(it9.next().f3594d, 1, arrayList11, null);
                        }
                    }
                    HashSet<c> hashSet7 = i(aVar3).f3592a;
                    if (hashSet7 != null) {
                        Iterator<c> it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            r.i.a(it10.next().f3594d, 1, arrayList11, null);
                        }
                    }
                    char c = 1;
                    if (arrayList9 != null) {
                        Iterator it11 = arrayList9.iterator();
                        while (it11.hasNext()) {
                            r.i.a((d) it11.next(), 1, arrayList11, null);
                        }
                    }
                    int i38 = 0;
                    while (i38 < size3) {
                        d dVar11 = arrayList3.get(i38);
                        int[] iArr2 = dVar11.O;
                        if (iArr2[0] == 3 && iArr2[c] == 3) {
                            o oVarB = r.i.b(arrayList11, dVar11.f3623j0);
                            o oVarB2 = r.i.b(arrayList11, dVar11.f3625k0);
                            if (oVarB != null && oVarB2 != null) {
                                oVarB.d(0, oVarB2);
                                oVarB2.c = 2;
                                arrayList11.remove(oVarB);
                            }
                        }
                        i38++;
                        c = 1;
                    }
                    if (arrayList11.size() > 1) {
                        if (m() == 2) {
                            o oVar3 = null;
                            int i39 = 0;
                            for (o oVar4 : arrayList11) {
                                if (oVar4.c != 1 && (iC2 = oVar4.c(this.q0, 0)) > i39) {
                                    oVar3 = oVar4;
                                    i39 = iC2;
                                }
                            }
                            if (oVar3 != null) {
                                this.O[0] = 1;
                                M(i39);
                            } else {
                                oVar3 = null;
                            }
                            if (q() == 2) {
                                o oVar5 = null;
                                int i40 = 0;
                                for (o oVar6 : arrayList11) {
                                    if (oVar6.c != 0 && (iC = oVar6.c(this.q0, 1)) > i40) {
                                        oVar5 = oVar6;
                                        i40 = iC;
                                    }
                                }
                                if (oVar5 != null) {
                                    this.O[1] = 1;
                                    H(i40);
                                } else {
                                    oVar5 = null;
                                }
                                z12 = (oVar3 == null && oVar5 == null) ? false : true;
                            }
                        }
                    }
                    boolean z19 = Y(64) || Y(128);
                    dVar = this.q0;
                    Objects.requireNonNull(dVar);
                    dVar.g = false;
                    if (this.f3646x0 != 0 && z19) {
                        dVar.g = true;
                    }
                    ArrayList<d> arrayList12 = this.f3655l0;
                    if (m() == 2 || q() == 2) {
                        i9 = 0;
                        z5 = true;
                    } else {
                        i9 = 0;
                        z5 = false;
                    }
                    this.f3642t0 = i9;
                    this.f3643u0 = i9;
                    i10 = i3;
                    for (i11 = 0; i11 < i10; i11++) {
                        d dVar12 = this.f3655l0.get(i11);
                        if (dVar12 instanceof j) {
                            ((j) dVar12).P();
                        }
                    }
                    boolean zY = Y(64);
                    z6 = z4;
                    int i41 = 0;
                    z7 = true;
                    while (z7) {
                        int i42 = i41 + 1;
                        try {
                            this.q0.u();
                            this.f3642t0 = 0;
                            this.f3643u0 = 0;
                            g(this.q0);
                            for (int i43 = 0; i43 < i10; i43++) {
                                this.f3655l0.get(i43).g(this.q0);
                            }
                            R(this.q0);
                            try {
                                WeakReference<c> weakReference = this.A0;
                                if (weakReference != null && weakReference.get() != null) {
                                    this.q0.f(this.q0.l(this.A0.get()), this.q0.l(this.E), 0, 5);
                                    this.A0 = null;
                                }
                                WeakReference<c> weakReference2 = this.C0;
                                if (weakReference2 != null && weakReference2.get() != null) {
                                    this.q0.f(this.q0.l(this.G), this.q0.l(this.C0.get()), 0, 5);
                                    this.C0 = null;
                                }
                                WeakReference<c> weakReference3 = this.B0;
                                if (weakReference3 != null && weakReference3.get() != null) {
                                    this.q0.f(this.q0.l(this.B0.get()), this.q0.l(this.D), 0, 5);
                                    this.B0 = null;
                                }
                                WeakReference<c> weakReference4 = this.D0;
                                if (weakReference4 != null && weakReference4.get() != null) {
                                    this.q0.f(this.q0.l(this.F), this.q0.l(this.D0.get()), 0, 5);
                                    try {
                                        this.D0 = null;
                                    } catch (Exception e5) {
                                        e = e5;
                                        z7 = true;
                                        e.printStackTrace();
                                        System.out.println("EXCEPTION : " + e);
                                    }
                                }
                                this.q0.q();
                                z7 = true;
                            } catch (Exception e6) {
                                e = e6;
                            }
                        } catch (Exception e7) {
                            e = e7;
                        }
                        p.d dVar13 = this.q0;
                        if (z7) {
                            s.d.f3816k[2] = false;
                            boolean zY2 = Y(64);
                            O(dVar13, zY2);
                            int size4 = this.f3655l0.size();
                            for (int i44 = 0; i44 < size4; i44++) {
                                this.f3655l0.get(i44).O(dVar13, zY2);
                            }
                        } else {
                            O(dVar13, zY);
                            for (int i45 = 0; i45 < i10; i45++) {
                                this.f3655l0.get(i45).O(this.q0, zY);
                            }
                        }
                        if (z5 && i42 < 8 && s.d.f3816k[2]) {
                            int iMax3 = 0;
                            int iMax4 = 0;
                            for (int i46 = 0; i46 < i10; i46++) {
                                d dVar14 = this.f3655l0.get(i46);
                                iMax3 = Math.max(iMax3, dVar14.r() + dVar14.U);
                                iMax4 = Math.max(iMax4, dVar14.l() + dVar14.V);
                            }
                            int iMax5 = Math.max(this.X, iMax3);
                            int iMax6 = Math.max(this.Y, iMax4);
                            if (i5 != 2 || r() >= iMax5) {
                                z8 = false;
                            } else {
                                M(iMax5);
                                this.O[0] = 2;
                                z8 = true;
                                z6 = true;
                            }
                            if (i8 == 2 && l() < iMax6) {
                                H(iMax6);
                                this.O[1] = 2;
                                z8 = true;
                                z6 = true;
                            }
                        } else {
                            z8 = false;
                        }
                        int iMax7 = Math.max(this.X, r());
                        if (iMax7 > r()) {
                            M(iMax7);
                            r6 = 1;
                            this.O[0] = 1;
                            z8 = true;
                            z9 = true;
                        } else {
                            r6 = 1;
                            z9 = z6;
                        }
                        int iMax8 = Math.max(this.Y, l());
                        if (iMax8 > l()) {
                            H(iMax8);
                            this.O[r6] = r6;
                            z11 = true;
                            z10 = true;
                        } else {
                            z10 = z8;
                            z11 = z9;
                        }
                        if (!z11) {
                            if (this.O[0] == 2 && i6 > 0 && r() > i6) {
                                this.f3647y0 = r6;
                                this.O[0] = r6;
                                M(i6);
                                z11 = true;
                                z10 = true;
                            }
                            if (this.O[r6] == 2 && i7 > 0 && l() > i7) {
                                this.f3648z0 = r6;
                                this.O[r6] = r6;
                                H(i7);
                                z6 = true;
                                z7 = true;
                            }
                            i41 = i42;
                        }
                        z7 = z10;
                        z6 = z11;
                        i41 = i42;
                    }
                    this.f3655l0 = arrayList12;
                    if (z6) {
                        int[] iArr3 = this.O;
                        iArr3[0] = i5;
                        iArr3[1] = i8;
                    }
                    D(this.q0.l);
                }
                d dVar15 = arrayList3.get(i29);
                if (!r.i.c(m(), q(), dVar15.m(), dVar15.q())) {
                    i12 = iMax;
                    i3 = size;
                    i13 = iMax2;
                    i14 = i19;
                    i15 = i18;
                    break;
                }
                i29++;
            }
            if (z12) {
                i5 = i14;
                if (i5 == 2) {
                    i16 = i12;
                    if (i16 >= r() || i16 <= 0) {
                        iR = r();
                        i8 = i15;
                        if (i8 != 2) {
                            i17 = i13;
                            if (i17 >= l() || i17 <= 0) {
                                iL = l();
                                i7 = iL;
                                i6 = iR;
                                z4 = true;
                                if (Y(64)) {
                                }
                                dVar = this.q0;
                                Objects.requireNonNull(dVar);
                                dVar.g = false;
                                if (this.f3646x0 != 0) {
                                    dVar.g = true;
                                }
                                ArrayList<d> arrayList122 = this.f3655l0;
                                if (m() == 2) {
                                    i9 = 0;
                                    z5 = true;
                                }
                                this.f3642t0 = i9;
                                this.f3643u0 = i9;
                                i10 = i3;
                                while (i11 < i10) {
                                }
                                boolean zY3 = Y(64);
                                z6 = z4;
                                int i412 = 0;
                                z7 = true;
                                while (z7) {
                                }
                                this.f3655l0 = arrayList122;
                                if (z6) {
                                }
                                D(this.q0.l);
                            }
                            H(i17);
                            this.f3648z0 = true;
                        } else {
                            i17 = i13;
                        }
                        iL = i17;
                        i7 = iL;
                        i6 = iR;
                        z4 = true;
                        if (Y(64)) {
                        }
                        dVar = this.q0;
                        Objects.requireNonNull(dVar);
                        dVar.g = false;
                        if (this.f3646x0 != 0) {
                        }
                        ArrayList<d> arrayList1222 = this.f3655l0;
                        if (m() == 2) {
                        }
                        this.f3642t0 = i9;
                        this.f3643u0 = i9;
                        i10 = i3;
                        while (i11 < i10) {
                        }
                        boolean zY32 = Y(64);
                        z6 = z4;
                        int i4122 = 0;
                        z7 = true;
                        while (z7) {
                        }
                        this.f3655l0 = arrayList1222;
                        if (z6) {
                        }
                        D(this.q0.l);
                    }
                    M(i16);
                    this.f3647y0 = true;
                } else {
                    i16 = i12;
                }
                iR = i16;
                i8 = i15;
                if (i8 != 2) {
                }
                iL = i17;
                i7 = iL;
                i6 = iR;
                z4 = true;
                if (Y(64)) {
                }
                dVar = this.q0;
                Objects.requireNonNull(dVar);
                dVar.g = false;
                if (this.f3646x0 != 0) {
                }
                ArrayList<d> arrayList12222 = this.f3655l0;
                if (m() == 2) {
                }
                this.f3642t0 = i9;
                this.f3643u0 = i9;
                i10 = i3;
                while (i11 < i10) {
                }
                boolean zY322 = Y(64);
                z6 = z4;
                int i41222 = 0;
                z7 = true;
                while (z7) {
                }
                this.f3655l0 = arrayList12222;
                if (z6) {
                }
                D(this.q0.l);
            }
            i7 = i13;
            i8 = i15;
            i6 = i12;
            i5 = i14;
        }
        z4 = false;
        if (Y(64)) {
        }
        dVar = this.q0;
        Objects.requireNonNull(dVar);
        dVar.g = false;
        if (this.f3646x0 != 0) {
        }
        ArrayList<d> arrayList122222 = this.f3655l0;
        if (m() == 2) {
        }
        this.f3642t0 = i9;
        this.f3643u0 = i9;
        i10 = i3;
        while (i11 < i10) {
        }
        boolean zY3222 = Y(64);
        z6 = z4;
        int i412222 = 0;
        z7 = true;
        while (z7) {
        }
        this.f3655l0 = arrayList122222;
        if (z6) {
        }
        D(this.q0.l);
    }

    public void Q(d dVar, int i3) {
        if (i3 == 0) {
            int i5 = this.f3642t0 + 1;
            b[] bVarArr = this.f3645w0;
            if (i5 >= bVarArr.length) {
                this.f3645w0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f3645w0;
            int i6 = this.f3642t0;
            bVarArr2[i6] = new b(dVar, 0, this.f3639p0);
            this.f3642t0 = i6 + 1;
            return;
        }
        if (i3 == 1) {
            int i7 = this.f3643u0 + 1;
            b[] bVarArr3 = this.f3644v0;
            if (i7 >= bVarArr3.length) {
                this.f3644v0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f3644v0;
            int i8 = this.f3643u0;
            bVarArr4[i8] = new b(dVar, 1, this.f3639p0);
            this.f3643u0 = i8 + 1;
        }
    }

    public boolean R(p.d dVar) {
        boolean zY = Y(64);
        d(dVar, zY);
        int size = this.f3655l0.size();
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar2 = this.f3655l0.get(i3);
            boolean[] zArr = dVar2.N;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar2 instanceof a) {
                z4 = true;
            }
        }
        if (z4) {
            for (int i5 = 0; i5 < size; i5++) {
                d dVar3 = this.f3655l0.get(i5);
                if (dVar3 instanceof a) {
                    a aVar = (a) dVar3;
                    for (int i6 = 0; i6 < aVar.f3654m0; i6++) {
                        d dVar4 = aVar.f3653l0[i6];
                        int i7 = aVar.n0;
                        if (i7 == 0 || i7 == 1) {
                            dVar4.N[0] = true;
                        } else if (i7 == 2 || i7 == 3) {
                            dVar4.N[1] = true;
                        }
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            d dVar5 = this.f3655l0.get(i8);
            if (dVar5.c()) {
                dVar5.d(dVar, zY);
            }
        }
        if (p.d.f3533p) {
            HashSet<d> hashSet = new HashSet<>();
            for (int i9 = 0; i9 < size; i9++) {
                d dVar6 = this.f3655l0.get(i9);
                if (!dVar6.c()) {
                    hashSet.add(dVar6);
                }
            }
            b(this, dVar, hashSet, m() == 2 ? 0 : 1, false);
            for (d dVar7 : hashSet) {
                s.d.w(this, dVar, dVar7);
                dVar7.d(dVar, zY);
            }
        } else {
            for (int i10 = 0; i10 < size; i10++) {
                d dVar8 = this.f3655l0.get(i10);
                if (dVar8 instanceof e) {
                    int[] iArr = dVar8.O;
                    int i11 = iArr[0];
                    int i12 = iArr[1];
                    if (i11 == 2) {
                        iArr[0] = 1;
                    }
                    if (i12 == 2) {
                        iArr[1] = 1;
                    }
                    dVar8.d(dVar, zY);
                    if (i11 == 2) {
                        dVar8.I(i11);
                    }
                    if (i12 == 2) {
                        dVar8.L(i12);
                    }
                } else {
                    s.d.w(this, dVar, dVar8);
                    if (!dVar8.c()) {
                        dVar8.d(dVar, zY);
                    }
                }
            }
        }
        if (this.f3642t0 > 0) {
            v2.e.e(this, dVar, null, 0);
        }
        if (this.f3643u0 > 0) {
            v2.e.e(this, dVar, null, 1);
        }
        return true;
    }

    public void S(c cVar) {
        WeakReference<c> weakReference = this.D0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.D0.get().c()) {
            this.D0 = new WeakReference<>(cVar);
        }
    }

    public void T(c cVar) {
        WeakReference<c> weakReference = this.C0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.C0.get().c()) {
            this.C0 = new WeakReference<>(cVar);
        }
    }

    public void U(c cVar) {
        WeakReference<c> weakReference = this.A0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.A0.get().c()) {
            this.A0 = new WeakReference<>(cVar);
        }
    }

    public boolean V(boolean z4, int i3) {
        int i5;
        r.g gVar;
        boolean z5;
        r.g gVar2;
        int iL;
        r.e eVar = this.n0;
        boolean z6 = true;
        boolean z7 = z4 & true;
        int iK = eVar.f3753a.k(0);
        int iK2 = eVar.f3753a.k(1);
        int iS = eVar.f3753a.s();
        int iT = eVar.f3753a.t();
        if (z7 && (iK == 2 || iK2 == 2)) {
            Iterator<p> it = eVar.f3756e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p next = it.next();
                if (next.f3783f == i3 && !next.k()) {
                    z7 = false;
                    break;
                }
            }
            if (i3 == 0) {
                if (z7 && iK == 2) {
                    e eVar2 = eVar.f3753a;
                    eVar2.O[0] = 1;
                    eVar2.M(eVar.d(eVar2, 0));
                    e eVar3 = eVar.f3753a;
                    gVar2 = eVar3.f3611d.f3782e;
                    iL = eVar3.r();
                    gVar2.c(iL);
                }
            } else if (z7 && iK2 == 2) {
                e eVar4 = eVar.f3753a;
                eVar4.O[1] = 1;
                eVar4.H(eVar.d(eVar4, 1));
                e eVar5 = eVar.f3753a;
                gVar2 = eVar5.f3613e.f3782e;
                iL = eVar5.l();
                gVar2.c(iL);
            }
        }
        e eVar6 = eVar.f3753a;
        int[] iArr = eVar6.O;
        if (i3 == 0) {
            if (iArr[0] == 1 || iArr[0] == 4) {
                int iR = eVar6.r() + iS;
                eVar.f3753a.f3611d.f3785i.c(iR);
                gVar = eVar.f3753a.f3611d.f3782e;
                i5 = iR - iS;
                gVar.c(i5);
                z5 = true;
            }
            z5 = false;
        } else {
            if (iArr[1] == 1 || iArr[1] == 4) {
                int iL2 = eVar6.l() + iT;
                eVar.f3753a.f3613e.f3785i.c(iL2);
                i5 = iL2 - iT;
                gVar = eVar.f3753a.f3613e.f3782e;
                gVar.c(i5);
                z5 = true;
            }
            z5 = false;
        }
        eVar.g();
        for (p pVar : eVar.f3756e) {
            if (pVar.f3783f == i3 && (pVar.f3780b != eVar.f3753a || pVar.g)) {
                pVar.e();
            }
        }
        for (p pVar2 : eVar.f3756e) {
            if (pVar2.f3783f == i3 && (z5 || pVar2.f3780b != eVar.f3753a)) {
                if (!pVar2.f3784h.f3766j || !pVar2.f3785i.f3766j || (!(pVar2 instanceof r.c) && !pVar2.f3782e.f3766j)) {
                    z6 = false;
                    break;
                }
            }
        }
        eVar.f3753a.I(iK);
        eVar.f3753a.L(iK2);
        return z6;
    }

    public void W() {
        this.n0.f3754b = true;
    }

    public boolean Y(int i3) {
        return (this.f3646x0 & i3) == i3;
    }

    public void Z(int i3) {
        this.f3646x0 = i3;
        p.d.f3533p = Y(512);
    }
}
