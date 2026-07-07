package q;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import q.c;
import r.l;
import r.n;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public c D;
    public c E;
    public c F;
    public c G;
    public c H;
    public c I;
    public c J;
    public c K;
    public c[] L;
    public ArrayList<c> M;
    public boolean[] N;
    public int[] O;
    public d P;
    public int Q;
    public int R;
    public float S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f3621a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r.c f3622b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Object f3623b0;
    public r.c c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f3624c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public String f3626d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f3628e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3630f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float[] f3631g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public d[] f3633h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public d[] f3635i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3637j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f3639k0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f3650z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3620a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f3625d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f3627e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean[] f3629f = {true, true};
    public boolean g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3632h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3634i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3636j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3638k = -1;
    public int l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3640m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f3641n = new int[2];
    public int o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3642p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3643q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3644r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3645s = 0;
    public float t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3646u = -1;
    public float v = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int[] f3647w = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f3648x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3649y = false;
    public boolean A = false;
    public int B = 0;
    public int C = 0;

    public d() {
        c cVar = new c(this, c.a.LEFT);
        this.D = cVar;
        c cVar2 = new c(this, c.a.TOP);
        this.E = cVar2;
        c cVar3 = new c(this, c.a.RIGHT);
        this.F = cVar3;
        c cVar4 = new c(this, c.a.BOTTOM);
        this.G = cVar4;
        c cVar5 = new c(this, c.a.BASELINE);
        this.H = cVar5;
        this.I = new c(this, c.a.CENTER_X);
        this.J = new c(this, c.a.CENTER_Y);
        c cVar6 = new c(this, c.a.CENTER);
        this.K = cVar6;
        this.L = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar6};
        ArrayList<c> arrayList = new ArrayList<>();
        this.M = arrayList;
        this.N = new boolean[2];
        this.O = new int[]{1, 1};
        this.P = null;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.Z = 0.5f;
        this.f3621a0 = 0.5f;
        this.f3624c0 = 0;
        this.f3626d0 = null;
        this.f3628e0 = 0;
        this.f3630f0 = 0;
        this.f3631g0 = new float[]{-1.0f, -1.0f};
        this.f3633h0 = new d[]{null, null};
        this.f3635i0 = new d[]{null, null};
        this.f3637j0 = -1;
        this.f3639k0 = -1;
        arrayList.add(this.D);
        this.M.add(this.E);
        this.M.add(this.F);
        this.M.add(this.G);
        this.M.add(this.I);
        this.M.add(this.J);
        this.M.add(this.K);
        this.M.add(this.H);
    }

    public boolean A() {
        return this.f3634i || (this.E.c && this.G.c);
    }

    public void B() {
        this.D.h();
        this.E.h();
        this.F.h();
        this.G.h();
        this.H.h();
        this.I.h();
        this.J.h();
        this.K.h();
        this.P = null;
        this.f3648x = 0.0f;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0.5f;
        this.f3621a0 = 0.5f;
        int[] iArr = this.O;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f3623b0 = null;
        this.f3624c0 = 0;
        this.f3628e0 = 0;
        this.f3630f0 = 0;
        float[] fArr = this.f3631g0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f3636j = -1;
        this.f3638k = -1;
        int[] iArr2 = this.f3647w;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.l = 0;
        this.f3640m = 0;
        this.f3643q = 1.0f;
        this.t = 1.0f;
        this.f3642p = Integer.MAX_VALUE;
        this.f3645s = Integer.MAX_VALUE;
        this.o = 0;
        this.f3644r = 0;
        this.f3646u = -1;
        this.v = 1.0f;
        boolean[] zArr = this.f3629f;
        zArr[0] = true;
        zArr[1] = true;
        this.A = false;
        boolean[] zArr2 = this.N;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
    }

    public void C() {
        this.f3632h = false;
        this.f3634i = false;
        int size = this.M.size();
        for (int i3 = 0; i3 < size; i3++) {
            c cVar = this.M.get(i3);
            cVar.c = false;
            cVar.f3607b = 0;
        }
    }

    public void D(p.c cVar) {
        this.D.i();
        this.E.i();
        this.F.i();
        this.G.i();
        this.H.i();
        this.K.i();
        this.I.i();
        this.J.i();
    }

    public void E(int i3) {
        this.W = i3;
        this.f3649y = i3 > 0;
    }

    public void F(int i3, int i5) {
        c cVar = this.D;
        cVar.f3607b = i3;
        cVar.c = true;
        c cVar2 = this.F;
        cVar2.f3607b = i5;
        cVar2.c = true;
        this.U = i3;
        this.Q = i5 - i3;
        this.f3632h = true;
    }

    public void G(int i3, int i5) {
        c cVar = this.E;
        cVar.f3607b = i3;
        cVar.c = true;
        c cVar2 = this.G;
        cVar2.f3607b = i5;
        cVar2.c = true;
        this.V = i3;
        this.R = i5 - i3;
        if (this.f3649y) {
            this.H.j(i3 + this.W);
        }
        this.f3634i = true;
    }

    public void H(int i3) {
        this.R = i3;
        int i5 = this.Y;
        if (i3 < i5) {
            this.R = i5;
        }
    }

    public void I(int i3) {
        this.O[0] = i3;
    }

    public void J(int i3) {
        if (i3 < 0) {
            i3 = 0;
        }
        this.Y = i3;
    }

    public void K(int i3) {
        if (i3 < 0) {
            i3 = 0;
        }
        this.X = i3;
    }

    public void L(int i3) {
        this.O[1] = i3;
    }

    public void M(int i3) {
        this.Q = i3;
        int i5 = this.X;
        if (i3 < i5) {
            this.Q = i5;
        }
    }

    public void N(boolean z4, boolean z5) {
        int i3;
        int i5;
        l lVar = this.f3625d;
        boolean z6 = z4 & lVar.g;
        n nVar = this.f3627e;
        boolean z7 = z5 & nVar.g;
        int i6 = lVar.f3798h.g;
        int i7 = nVar.f3798h.g;
        int i8 = lVar.f3799i.g;
        int i9 = nVar.f3799i.g;
        int i10 = i9 - i7;
        if (i8 - i6 < 0 || i10 < 0 || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE) {
            i8 = 0;
            i9 = 0;
            i6 = 0;
            i7 = 0;
        }
        int i11 = i8 - i6;
        int i12 = i9 - i7;
        if (z6) {
            this.U = i6;
        }
        if (z7) {
            this.V = i7;
        }
        if (this.f3624c0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        if (z6) {
            if (this.O[0] == 1 && i11 < (i5 = this.Q)) {
                i11 = i5;
            }
            this.Q = i11;
            int i13 = this.X;
            if (i11 < i13) {
                this.Q = i13;
            }
        }
        if (z7) {
            if (this.O[1] == 1 && i12 < (i3 = this.R)) {
                i12 = i3;
            }
            this.R = i12;
            int i14 = this.Y;
            if (i12 < i14) {
                this.R = i14;
            }
        }
    }

    public void O(p.d dVar, boolean z4) {
        int i3;
        int i5;
        n nVar;
        l lVar;
        int iO = dVar.o(this.D);
        int iO2 = dVar.o(this.E);
        int iO3 = dVar.o(this.F);
        int iO4 = dVar.o(this.G);
        if (z4 && (lVar = this.f3625d) != null) {
            r.f fVar = lVar.f3798h;
            if (fVar.f3780j) {
                r.f fVar2 = lVar.f3799i;
                if (fVar2.f3780j) {
                    iO = fVar.g;
                    iO3 = fVar2.g;
                }
            }
        }
        if (z4 && (nVar = this.f3627e) != null) {
            r.f fVar3 = nVar.f3798h;
            if (fVar3.f3780j) {
                r.f fVar4 = nVar.f3799i;
                if (fVar4.f3780j) {
                    iO2 = fVar3.g;
                    iO4 = fVar4.g;
                }
            }
        }
        int i6 = iO4 - iO2;
        if (iO3 - iO < 0 || i6 < 0 || iO == Integer.MIN_VALUE || iO == Integer.MAX_VALUE || iO2 == Integer.MIN_VALUE || iO2 == Integer.MAX_VALUE || iO3 == Integer.MIN_VALUE || iO3 == Integer.MAX_VALUE || iO4 == Integer.MIN_VALUE || iO4 == Integer.MAX_VALUE) {
            iO4 = 0;
            iO = 0;
            iO2 = 0;
            iO3 = 0;
        }
        int i7 = iO3 - iO;
        int i8 = iO4 - iO2;
        this.U = iO;
        this.V = iO2;
        if (this.f3624c0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        int[] iArr = this.O;
        if (iArr[0] == 1 && i7 < (i5 = this.Q)) {
            i7 = i5;
        }
        if (iArr[1] == 1 && i8 < (i3 = this.R)) {
            i8 = i3;
        }
        this.Q = i7;
        this.R = i8;
        int i9 = this.Y;
        if (i8 < i9) {
            this.R = i9;
        }
        int i10 = this.X;
        if (i7 < i10) {
            this.Q = i10;
        }
    }

    public void b(e eVar, p.d dVar, HashSet<d> hashSet, int i3, boolean z4) {
        if (z4) {
            if (!hashSet.contains(this)) {
                return;
            }
            s.d.w(eVar, dVar, this);
            hashSet.remove(this);
            d(dVar, eVar.Y(64));
        }
        if (i3 == 0) {
            HashSet<c> hashSet2 = this.D.f3606a;
            if (hashSet2 != null) {
                Iterator<c> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().f3608d.b(eVar, dVar, hashSet, i3, true);
                }
            }
            HashSet<c> hashSet3 = this.F.f3606a;
            if (hashSet3 != null) {
                Iterator<c> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().f3608d.b(eVar, dVar, hashSet, i3, true);
                }
                return;
            }
            return;
        }
        HashSet<c> hashSet4 = this.E.f3606a;
        if (hashSet4 != null) {
            Iterator<c> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().f3608d.b(eVar, dVar, hashSet, i3, true);
            }
        }
        HashSet<c> hashSet5 = this.G.f3606a;
        if (hashSet5 != null) {
            Iterator<c> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().f3608d.b(eVar, dVar, hashSet, i3, true);
            }
        }
        HashSet<c> hashSet6 = this.H.f3606a;
        if (hashSet6 != null) {
            Iterator<c> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().f3608d.b(eVar, dVar, hashSet, i3, true);
            }
        }
    }

    public boolean c() {
        return (this instanceof i) || (this instanceof f);
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x060c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(p.d dVar, boolean z4) {
        boolean z5;
        boolean z6;
        d dVar2;
        d dVar3;
        boolean z7;
        boolean z8;
        p.h hVar;
        p.h hVar2;
        int i3;
        int i5;
        int i6;
        int i7;
        boolean z9;
        int i8;
        p.h hVar3;
        p.h hVar4;
        p.h hVar5;
        p.h hVar6;
        p.h hVar7;
        int i9;
        int i10;
        char c;
        d dVar4;
        p.d dVar5;
        p.h hVar8;
        p.h hVar9;
        p.h hVar10;
        boolean z10;
        p.h hVar11;
        p.h hVar12;
        p.h hVar13;
        p.h hVar14;
        p.h hVar15;
        p.h hVar16;
        boolean z11;
        l lVar;
        int i11;
        int i12;
        int i13;
        boolean zW;
        boolean zX;
        l lVar2;
        n nVar;
        boolean z12;
        p.h hVarL = dVar.l(this.D);
        p.h hVarL2 = dVar.l(this.F);
        p.h hVarL3 = dVar.l(this.E);
        p.h hVarL4 = dVar.l(this.G);
        p.h hVarL5 = dVar.l(this.H);
        d dVar6 = this.P;
        if (dVar6 != null) {
            int[] iArr = dVar6.O;
            boolean z13 = iArr[0] == 2;
            z5 = iArr[1] == 2;
            z6 = z13;
        } else {
            z5 = false;
            z6 = false;
        }
        if (this.f3624c0 == 8) {
            int size = this.M.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    z12 = false;
                    break;
                } else {
                    if (this.M.get(i14).f()) {
                        z12 = true;
                        break;
                    }
                    i14++;
                }
            }
            if (!z12) {
                boolean[] zArr = this.N;
                if (!zArr[0] && !zArr[1]) {
                    return;
                }
            }
        }
        boolean z14 = this.f3632h;
        if (z14 || this.f3634i) {
            if (z14) {
                dVar.e(hVarL, this.U);
                dVar.e(hVarL2, this.U + this.Q);
                if (z6 && (dVar3 = this.P) != null) {
                    e eVar = (e) dVar3;
                    eVar.U(this.D);
                    eVar.S(this.F);
                }
            }
            if (this.f3634i) {
                dVar.e(hVarL3, this.V);
                dVar.e(hVarL4, this.V + this.R);
                if (this.H.f()) {
                    dVar.e(hVarL5, this.V + this.W);
                }
                if (z5 && (dVar2 = this.P) != null) {
                    e eVar2 = (e) dVar2;
                    eVar2.U(this.E);
                    eVar2.T(this.G);
                }
            }
            if (this.f3632h && this.f3634i) {
                this.f3632h = false;
                this.f3634i = false;
                return;
            }
        }
        if (z4 && (lVar2 = this.f3625d) != null && (nVar = this.f3627e) != null) {
            r.f fVar = lVar2.f3798h;
            if (fVar.f3780j && lVar2.f3799i.f3780j && nVar.f3798h.f3780j && nVar.f3799i.f3780j) {
                dVar.e(hVarL, fVar.g);
                dVar.e(hVarL2, this.f3625d.f3799i.g);
                dVar.e(hVarL3, this.f3627e.f3798h.g);
                dVar.e(hVarL4, this.f3627e.f3799i.g);
                dVar.e(hVarL5, this.f3627e.f3787k.g);
                if (this.P != null) {
                    if (z6 && this.f3629f[0] && !w()) {
                        dVar.f(dVar.l(this.P.F), hVarL2, 0, 8);
                    }
                    if (z5 && this.f3629f[1] && !x()) {
                        dVar.f(dVar.l(this.P.G), hVarL4, 0, 8);
                    }
                }
                this.f3632h = false;
                this.f3634i = false;
                return;
            }
        }
        if (this.P != null) {
            if (v(0)) {
                ((e) this.P).Q(this, 0);
                zW = true;
            } else {
                zW = w();
            }
            if (v(1)) {
                ((e) this.P).Q(this, 1);
                zX = true;
            } else {
                zX = x();
            }
            if (!zW && z6 && this.f3624c0 != 8 && this.D.f3610f == null && this.F.f3610f == null) {
                dVar.f(dVar.l(this.P.F), hVarL2, 0, 1);
            }
            if (!zX && z5 && this.f3624c0 != 8 && this.E.f3610f == null && this.G.f3610f == null && this.H == null) {
                dVar.f(dVar.l(this.P.G), hVarL4, 0, 1);
            }
            z8 = zW;
            z7 = zX;
        } else {
            z7 = false;
            z8 = false;
        }
        int i15 = this.Q;
        int i16 = this.X;
        if (i15 >= i16) {
            i16 = i15;
        }
        int i17 = this.R;
        int i18 = this.Y;
        if (i17 >= i18) {
            i18 = i17;
        }
        int[] iArr2 = this.O;
        boolean z15 = iArr2[0] != 3;
        boolean z16 = iArr2[1] != 3;
        int i19 = this.T;
        this.f3646u = i19;
        float f5 = this.S;
        this.v = f5;
        int i20 = i16;
        int i21 = this.l;
        int i22 = i18;
        int i23 = this.f3640m;
        if (f5 > 0.0f) {
            hVar = hVarL4;
            if (this.f3624c0 != 8) {
                if (iArr2[0] == 3 && i21 == 0) {
                    hVar2 = hVarL3;
                    i21 = 3;
                } else {
                    hVar2 = hVarL3;
                }
                if (iArr2[1] == 3 && i23 == 0) {
                    i23 = 3;
                }
                if (iArr2[0] == 3 && iArr2[1] == 3 && i21 == 3 && i23 == 3) {
                    if (i19 == -1) {
                        if (z15 && !z16) {
                            this.f3646u = 0;
                        } else if (!z15 && z16) {
                            this.f3646u = 1;
                            if (i19 == -1) {
                                this.v = 1.0f / f5;
                            }
                        }
                    }
                    if (this.f3646u != 0 || (this.E.g() && this.G.g())) {
                        i13 = (this.f3646u == 1 && !(this.D.g() && this.F.g())) ? 0 : 1;
                        if (this.f3646u == -1 && (!this.E.g() || !this.G.g() || !this.D.g() || !this.F.g())) {
                            if (!this.E.g() && this.G.g()) {
                                i12 = 0;
                            } else if (this.D.g() && this.F.g()) {
                                this.v = 1.0f / this.v;
                                i12 = 1;
                            }
                            this.f3646u = i12;
                        }
                        if (this.f3646u == -1) {
                            int i24 = this.o;
                            if (i24 > 0 && this.f3644r == 0) {
                                this.f3646u = 0;
                            } else if (i24 == 0 && this.f3644r > 0) {
                                this.v = 1.0f / this.v;
                                this.f3646u = 1;
                            }
                        }
                    }
                    this.f3646u = i13;
                    if (this.f3646u == -1) {
                        if (!this.E.g()) {
                            if (this.D.g()) {
                                this.v = 1.0f / this.v;
                                i12 = 1;
                                this.f3646u = i12;
                            }
                        }
                    }
                    if (this.f3646u == -1) {
                    }
                } else if (iArr2[0] == 3 && i21 == 3) {
                    this.f3646u = 0;
                    int i25 = (int) (f5 * i17);
                    if (iArr2[1] != 3) {
                        i6 = i25;
                        i5 = i23;
                        i7 = i22;
                        z9 = false;
                        i3 = 4;
                    } else {
                        i20 = i25;
                    }
                } else if (iArr2[1] == 3 && i23 == 3) {
                    this.f3646u = 1;
                    if (i19 == -1) {
                        this.v = 1.0f / f5;
                    }
                    int i26 = (int) (this.v * i15);
                    if (iArr2[0] != 3) {
                        i7 = i26;
                        i3 = i21;
                        i6 = i20;
                        z9 = false;
                        i5 = 4;
                    } else {
                        i22 = i26;
                    }
                }
                i3 = i21;
                i5 = i23;
                i6 = i20;
                i7 = i22;
                z9 = true;
            }
            int[] iArr3 = this.f3641n;
            iArr3[0] = i3;
            iArr3[1] = i5;
            if (!z9) {
                int i27 = this.f3646u;
                i8 = -1;
                boolean z17 = i27 == 0 || i27 == -1;
                boolean z18 = z9 && ((i11 = this.f3646u) == 1 || i11 == i8);
                boolean z19 = this.O[0] == 2 && (this instanceof e);
                int i28 = z19 ? 0 : i6;
                boolean z20 = !this.K.g();
                boolean[] zArr2 = this.N;
                boolean z21 = zArr2[0];
                boolean z22 = zArr2[1];
                if (this.f3636j == 2 || this.f3632h) {
                    hVar3 = hVarL5;
                    hVar4 = hVar;
                    hVar5 = hVar2;
                    hVar6 = hVarL2;
                    hVar7 = hVarL;
                } else {
                    if (z4 && (lVar = this.f3625d) != null) {
                        r.f fVar2 = lVar.f3798h;
                        if (fVar2.f3780j && lVar.f3799i.f3780j) {
                            if (z4) {
                                dVar.e(hVarL, fVar2.g);
                                dVar.e(hVarL2, this.f3625d.f3799i.g);
                                if (this.P != null && z6 && this.f3629f[0] && !w()) {
                                    dVar.f(dVar.l(this.P.F), hVarL2, 0, 8);
                                }
                            }
                            hVar3 = hVarL5;
                            hVar4 = hVar;
                            hVar5 = hVar2;
                            hVar6 = hVarL2;
                            hVar7 = hVarL;
                        }
                    }
                    d dVar7 = this.P;
                    p.h hVarL6 = dVar7 != null ? dVar.l(dVar7.F) : null;
                    d dVar8 = this.P;
                    p.h hVarL7 = dVar8 != null ? dVar.l(dVar8.D) : null;
                    boolean z23 = this.f3629f[0];
                    int[] iArr4 = this.O;
                    hVar3 = hVarL5;
                    hVar4 = hVar;
                    hVar5 = hVar2;
                    hVar6 = hVarL2;
                    hVar7 = hVarL;
                    f(dVar, true, z6, z5, z23, hVarL7, hVarL6, iArr4[0], z19, this.D, this.F, this.U, i28, this.X, this.f3647w[0], this.Z, z17, iArr4[1] == 3, z8, z7, z21, i3, i5, this.o, this.f3642p, this.f3643q, z20);
                }
                if (z4) {
                    dVar4 = this;
                    n nVar2 = dVar4.f3627e;
                    if (nVar2 != null) {
                        r.f fVar3 = nVar2.f3798h;
                        if (fVar3.f3780j && nVar2.f3799i.f3780j) {
                            dVar5 = dVar;
                            hVar10 = hVar5;
                            dVar5.e(hVar10, fVar3.g);
                            hVar9 = hVar4;
                            dVar5.e(hVar9, dVar4.f3627e.f3799i.g);
                            hVar8 = hVar3;
                            dVar5.e(hVar8, dVar4.f3627e.f3787k.g);
                            d dVar9 = dVar4.P;
                            if (dVar9 == null || z7 || !z5) {
                                i9 = 8;
                                i10 = 0;
                                c = 1;
                            } else {
                                c = 1;
                                if (dVar4.f3629f[1]) {
                                    i9 = 8;
                                    i10 = 0;
                                    dVar5.f(dVar5.l(dVar9.G), hVar9, 0, 8);
                                } else {
                                    i9 = 8;
                                    i10 = 0;
                                }
                            }
                            z10 = false;
                            if ((dVar4.f3638k != 2 ? false : z10) || dVar4.f3634i) {
                                hVar11 = hVar9;
                                hVar12 = hVar10;
                            } else {
                                boolean z24 = dVar4.O[c] == 2 && (dVar4 instanceof e);
                                if (z24) {
                                    i7 = 0;
                                }
                                d dVar10 = dVar4.P;
                                p.h hVarL8 = dVar10 != null ? dVar5.l(dVar10.G) : null;
                                d dVar11 = dVar4.P;
                                p.h hVarL9 = dVar11 != null ? dVar5.l(dVar11.E) : null;
                                int i29 = dVar4.W;
                                if (i29 <= 0 && dVar4.f3624c0 != i9) {
                                    z11 = z20;
                                    boolean z25 = dVar4.f3629f[c];
                                    int[] iArr5 = dVar4.O;
                                    boolean z26 = z5;
                                    boolean z27 = z6;
                                    hVar11 = hVar9;
                                    hVar12 = hVar10;
                                    f(dVar, false, z26, z27, z25, hVarL9, hVarL8, iArr5[c], z24, dVar4.E, dVar4.G, dVar4.V, i7, dVar4.Y, dVar4.f3647w[c], dVar4.f3621a0, z18, iArr5[0] == 3, z7, z8, z22, i5, i3, dVar4.f3644r, dVar4.f3645s, dVar4.t, z11);
                                } else if (dVar4.H.f3610f != null) {
                                    dVar5.d(hVar8, hVar10, i29, i9);
                                    dVar5.d(hVar8, dVar5.l(dVar4.H.f3610f), i10, i9);
                                    if (z5) {
                                        dVar5.f(hVarL8, dVar5.l(dVar4.G), i10, 5);
                                    }
                                    z11 = false;
                                    boolean z252 = dVar4.f3629f[c];
                                    int[] iArr52 = dVar4.O;
                                    boolean z262 = z5;
                                    boolean z272 = z6;
                                    hVar11 = hVar9;
                                    hVar12 = hVar10;
                                    f(dVar, false, z262, z272, z252, hVarL9, hVarL8, iArr52[c], z24, dVar4.E, dVar4.G, dVar4.V, i7, dVar4.Y, dVar4.f3647w[c], dVar4.f3621a0, z18, iArr52[0] == 3, z7, z8, z22, i5, i3, dVar4.f3644r, dVar4.f3645s, dVar4.t, z11);
                                } else {
                                    if (dVar4.f3624c0 == i9) {
                                        dVar5.d(hVar8, hVar10, i10, i9);
                                    } else {
                                        dVar5.d(hVar8, hVar10, i29, i9);
                                    }
                                    z11 = z20;
                                    boolean z2522 = dVar4.f3629f[c];
                                    int[] iArr522 = dVar4.O;
                                    boolean z2622 = z5;
                                    boolean z2722 = z6;
                                    hVar11 = hVar9;
                                    hVar12 = hVar10;
                                    f(dVar, false, z2622, z2722, z2522, hVarL9, hVarL8, iArr522[c], z24, dVar4.E, dVar4.G, dVar4.V, i7, dVar4.Y, dVar4.f3647w[c], dVar4.f3621a0, z18, iArr522[0] == 3, z7, z8, z22, i5, i3, dVar4.f3644r, dVar4.f3645s, dVar4.t, z11);
                                }
                            }
                            if (z9) {
                                int i30 = this.f3646u;
                                float f6 = this.v;
                                if (i30 == 1) {
                                    hVar15 = hVar11;
                                    hVar16 = hVar12;
                                    hVar13 = hVar6;
                                    hVar14 = hVar7;
                                } else {
                                    hVar13 = hVar11;
                                    hVar14 = hVar12;
                                    hVar15 = hVar6;
                                    hVar16 = hVar7;
                                }
                                dVar.h(hVar15, hVar16, hVar13, hVar14, f6, 8);
                            }
                            if (this.K.g()) {
                                d dVar12 = this.K.f3610f.f3608d;
                                float radians = (float) Math.toRadians(this.f3648x + 90.0f);
                                int iD = this.K.d();
                                c.a aVar = c.a.LEFT;
                                p.h hVarL10 = dVar.l(i(aVar));
                                c.a aVar2 = c.a.TOP;
                                p.h hVarL11 = dVar.l(i(aVar2));
                                c.a aVar3 = c.a.RIGHT;
                                p.h hVarL12 = dVar.l(i(aVar3));
                                c.a aVar4 = c.a.BOTTOM;
                                p.h hVarL13 = dVar.l(i(aVar4));
                                p.h hVarL14 = dVar.l(dVar12.i(aVar));
                                p.h hVarL15 = dVar.l(dVar12.i(aVar2));
                                p.h hVarL16 = dVar.l(dVar12.i(aVar3));
                                p.h hVarL17 = dVar.l(dVar12.i(aVar4));
                                p.b bVarM = dVar.m();
                                double d5 = radians;
                                double d6 = iD;
                                bVarM.g(hVarL11, hVarL13, hVarL15, hVarL17, (float) (Math.sin(d5) * d6));
                                dVar.c(bVarM);
                                p.b bVarM2 = dVar.m();
                                bVarM2.g(hVarL10, hVarL12, hVarL14, hVarL16, (float) (Math.cos(d5) * d6));
                                dVar.c(bVarM2);
                            }
                            this.f3632h = false;
                            this.f3634i = false;
                        }
                    }
                    dVar5 = dVar;
                    hVar8 = hVar3;
                    hVar9 = hVar4;
                    hVar10 = hVar5;
                    i9 = 8;
                    i10 = 0;
                    c = 1;
                } else {
                    i9 = 8;
                    i10 = 0;
                    c = 1;
                    dVar4 = this;
                    dVar5 = dVar;
                    hVar8 = hVar3;
                    hVar9 = hVar4;
                    hVar10 = hVar5;
                }
                z10 = true;
                if (dVar4.f3638k != 2 ? false : z10) {
                    hVar11 = hVar9;
                    hVar12 = hVar10;
                }
                if (z9) {
                }
                if (this.K.g()) {
                }
                this.f3632h = false;
                this.f3634i = false;
            }
            i8 = -1;
            if (z9) {
            }
            if (this.O[0] == 2) {
            }
            if (z19) {
            }
            boolean z202 = !this.K.g();
            boolean[] zArr22 = this.N;
            boolean z212 = zArr22[0];
            boolean z222 = zArr22[1];
            if (this.f3636j == 2) {
                hVar3 = hVarL5;
                hVar4 = hVar;
                hVar5 = hVar2;
                hVar6 = hVarL2;
                hVar7 = hVarL;
            }
            if (z4) {
            }
            z10 = true;
            if (dVar4.f3638k != 2 ? false : z10) {
            }
            if (z9) {
            }
            if (this.K.g()) {
            }
            this.f3632h = false;
            this.f3634i = false;
        }
        hVar = hVarL4;
        hVar2 = hVarL3;
        i3 = i21;
        i5 = i23;
        i6 = i20;
        i7 = i22;
        z9 = false;
        int[] iArr32 = this.f3641n;
        iArr32[0] = i3;
        iArr32[1] = i5;
        if (!z9) {
        }
        if (z9) {
        }
        if (this.O[0] == 2) {
        }
        if (z19) {
        }
        boolean z2022 = !this.K.g();
        boolean[] zArr222 = this.N;
        boolean z2122 = zArr222[0];
        boolean z2222 = zArr222[1];
        if (this.f3636j == 2) {
        }
        if (z4) {
        }
        z10 = true;
        if (dVar4.f3638k != 2 ? false : z10) {
        }
        if (z9) {
        }
        if (this.K.g()) {
        }
        this.f3632h = false;
        this.f3634i = false;
    }

    public boolean e() {
        return this.f3624c0 != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x0318 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0453 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(p.d dVar, boolean z4, boolean z5, boolean z6, boolean z7, p.h hVar, p.h hVar2, int i3, boolean z8, c cVar, c cVar2, int i5, int i6, int i7, int i8, float f5, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, int i9, int i10, int i11, int i12, float f6, boolean z14) {
        int iMin;
        boolean z15;
        int i13;
        int i14;
        int i15;
        boolean z16;
        p.h hVarL;
        c cVarI;
        p.h hVar3;
        p.h hVar4;
        p.h hVar5;
        boolean z17;
        int i16;
        int i17;
        p.h hVar6;
        char c;
        boolean z18;
        c cVar3;
        p.h hVar7;
        int i18;
        p.h hVar8;
        int i19;
        int i20;
        int i21;
        boolean z19;
        boolean z20;
        p.h hVar9;
        int iD;
        boolean z21;
        boolean z22;
        boolean z23;
        d dVar2;
        d dVar3;
        p.h hVar10;
        p.h hVar11;
        p.h hVar12;
        p.h hVar13;
        boolean z24;
        int i22;
        int i23;
        p.h hVar14;
        int i24;
        boolean z25;
        p.h hVar15;
        p.h hVar16;
        p.h hVar17;
        int iMin2;
        int i25;
        boolean z26;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        boolean z27;
        boolean z28;
        boolean z29;
        p.h hVar18;
        int iD2;
        int i31 = i11;
        int i32 = i12;
        c.a aVar = c.a.BOTTOM;
        p.h hVarL2 = dVar.l(cVar);
        p.h hVarL3 = dVar.l(cVar2);
        p.h hVarL4 = dVar.l(cVar.f3610f);
        p.h hVarL5 = dVar.l(cVar2.f3610f);
        boolean zG = cVar.g();
        boolean zG2 = cVar2.g();
        boolean zG3 = this.K.g();
        int i33 = zG2 ? (zG ? 1 : 0) + 1 : zG ? 1 : 0;
        if (zG3) {
            i33++;
        }
        int i34 = i33;
        int i35 = z9 ? 3 : i9;
        if (i3 == 0) {
            throw null;
        }
        int i36 = i3 - 1;
        boolean z30 = (i36 == 0 || i36 == 1 || i36 != 2 || i35 == 4) ? false : true;
        if (this.f3624c0 == 8) {
            iMin = 0;
            z30 = false;
        } else {
            iMin = i6;
        }
        if (z14) {
            if (!zG && !zG2 && !zG3) {
                dVar.e(hVarL2, i5);
            } else if (zG && !zG2) {
                z15 = zG3;
                i13 = 8;
                dVar.d(hVarL2, hVarL4, cVar.d(), 8);
            }
            z15 = zG3;
            i13 = 8;
        } else {
            z15 = zG3;
            i13 = 8;
        }
        if (z30) {
            if (i34 == 2 || z9 || !(i35 == 1 || i35 == 0)) {
                if (i31 == -2) {
                    i31 = iMin;
                }
                if (i32 == -2) {
                    i32 = iMin;
                }
                if (iMin > 0 && i35 != 1) {
                    iMin = 0;
                }
                if (i31 > 0) {
                    dVar.f(hVarL3, hVarL2, i31, 8);
                    iMin = Math.max(iMin, i31);
                }
                if (i32 > 0) {
                    if ((z5 && i35 == 1) ? false : true) {
                        i14 = 8;
                        dVar.g(hVarL3, hVarL2, i32, 8);
                    } else {
                        i14 = 8;
                    }
                    iMin = Math.min(iMin, i32);
                } else {
                    i14 = 8;
                }
                if (i35 == 1) {
                    if (z5) {
                        dVar.d(hVarL3, hVarL2, iMin, i14);
                    } else {
                        dVar.d(hVarL3, hVarL2, iMin, 5);
                        dVar.g(hVarL3, hVarL2, iMin, i14);
                    }
                    z16 = z7;
                    i15 = i31;
                } else if (i35 == 2) {
                    c.a aVar2 = cVar.f3609e;
                    c.a aVar3 = c.a.TOP;
                    if (aVar2 == aVar3 || aVar2 == aVar) {
                        hVarL = dVar.l(this.P.i(aVar3));
                        cVarI = this.P.i(aVar);
                    } else {
                        hVarL = dVar.l(this.P.i(c.a.LEFT));
                        cVarI = this.P.i(c.a.RIGHT);
                    }
                    p.h hVarL6 = dVar.l(cVarI);
                    p.h hVar19 = hVarL;
                    p.b bVarM = dVar.m();
                    bVarM.d(hVarL3, hVarL2, hVarL6, hVar19, f6);
                    dVar.c(bVarM);
                } else {
                    i15 = i31;
                    z16 = true;
                }
            } else {
                int iMax = Math.max(i31, iMin);
                if (i32 > 0) {
                    iMax = Math.min(i32, iMax);
                }
                dVar.d(hVarL3, hVarL2, iMax, 8);
            }
            z16 = z7;
            i15 = i31;
            z30 = false;
        } else {
            if (z8) {
                dVar.d(hVarL3, hVarL2, 0, 3);
                if (i7 > 0) {
                    dVar.f(hVarL3, hVarL2, i7, i13);
                }
                if (i8 < Integer.MAX_VALUE) {
                    dVar.g(hVarL3, hVarL2, i8, i13);
                }
            } else {
                dVar.d(hVarL3, hVarL2, iMin, i13);
            }
            z16 = z7;
            i15 = i31;
        }
        if (!z14) {
            hVar3 = hVar2;
            hVar4 = hVarL3;
            hVar5 = hVarL2;
            z17 = z16;
            i16 = 3;
            i17 = 8;
            hVar6 = hVar;
            c = 2;
        } else if (z11) {
            hVar3 = hVar2;
            hVar4 = hVarL3;
            hVar5 = hVarL2;
            z17 = z16;
            i16 = 3;
            c = 2;
            i17 = 8;
            hVar6 = hVar;
        } else {
            if ((zG || zG2 || z15) && (!zG || zG2)) {
                if (zG || !zG2) {
                    hVar7 = hVarL5;
                    if (zG && zG2) {
                        d dVar4 = cVar.f3610f.f3608d;
                        d dVar5 = cVar2.f3610f.f3608d;
                        d dVar6 = this.P;
                        int i37 = 6;
                        if (z30) {
                            if (i35 == 0) {
                                if (i32 != 0 || i15 != 0) {
                                    i29 = 5;
                                    i30 = 5;
                                    z27 = true;
                                    z28 = false;
                                    z29 = true;
                                } else if (hVarL4.f3573f && hVar7.f3573f) {
                                    dVar.d(hVarL2, hVarL4, cVar.d(), 8);
                                    dVar.d(hVarL3, hVar7, -cVar2.d(), 8);
                                    return;
                                } else {
                                    i29 = 8;
                                    i30 = 8;
                                    z27 = false;
                                    z28 = true;
                                    z29 = false;
                                }
                                if ((dVar4 instanceof a) || (dVar5 instanceof a)) {
                                    i18 = i35;
                                    z21 = z28;
                                    z20 = z29;
                                    i19 = 6;
                                    hVar8 = hVar2;
                                    i21 = i29;
                                    z19 = z27;
                                    i20 = 4;
                                    if (z19 && hVarL4 == hVar7 && dVar4 != dVar6) {
                                        z23 = false;
                                        z22 = false;
                                    } else {
                                        z22 = z19;
                                        z23 = true;
                                    }
                                    if (z20) {
                                        dVar2 = dVar5;
                                        dVar3 = dVar4;
                                        hVar10 = hVar7;
                                        hVar11 = hVarL4;
                                        hVar12 = hVarL3;
                                        hVar13 = hVarL2;
                                        z24 = z16;
                                        i22 = i15;
                                        i23 = 8;
                                        hVar14 = hVar;
                                        i24 = i21;
                                        z25 = z5;
                                    } else {
                                        if (z30 || z10 || z12 || hVarL4 != hVar || hVar7 != hVar8) {
                                            i24 = i21;
                                            z26 = z23;
                                            z25 = z5;
                                            i26 = i19;
                                        } else {
                                            z25 = false;
                                            i26 = 8;
                                            i24 = 8;
                                            z26 = false;
                                        }
                                        dVar2 = dVar5;
                                        dVar3 = dVar4;
                                        z24 = z16;
                                        hVar14 = hVar;
                                        hVar10 = hVar7;
                                        i22 = i15;
                                        i23 = 8;
                                        hVar11 = hVarL4;
                                        hVar12 = hVarL3;
                                        hVar13 = hVarL2;
                                        dVar.b(hVarL2, hVarL4, cVar.d(), f5, hVar10, hVarL3, cVar2.d(), i26);
                                        z23 = z26;
                                    }
                                    if (this.f3624c0 != i23 && !cVar2.f()) {
                                        return;
                                    }
                                    hVar15 = hVar10;
                                    p.h hVar20 = hVar11;
                                    if (z22) {
                                        hVar16 = hVar12;
                                        hVar17 = hVar13;
                                    } else {
                                        int i38 = (!z25 || hVar20 == hVar15 || z30 || !((dVar3 instanceof a) || (dVar2 instanceof a))) ? i24 : 6;
                                        hVar17 = hVar13;
                                        dVar.f(hVar17, hVar20, cVar.d(), i38);
                                        hVar16 = hVar12;
                                        dVar.g(hVar16, hVar15, -cVar2.d(), i38);
                                        i24 = i38;
                                    }
                                    if (z25 || !z13 || (dVar3 instanceof a) || (dVar2 instanceof a)) {
                                        iMin2 = i20;
                                        i25 = i24;
                                    } else {
                                        iMin2 = 6;
                                        i25 = 6;
                                        z23 = true;
                                    }
                                    if (z23) {
                                        if (z21 && (!z12 || z6)) {
                                            if (dVar3 != dVar6 && dVar2 != dVar6) {
                                                i37 = iMin2;
                                            }
                                            if ((dVar3 instanceof f) || (dVar2 instanceof f)) {
                                                i37 = 5;
                                            }
                                            if ((dVar3 instanceof a) || (dVar2 instanceof a)) {
                                                i37 = 5;
                                            }
                                            iMin2 = Math.max(z12 ? 5 : i37, iMin2);
                                        }
                                        if (z25) {
                                            iMin2 = Math.min(i25, iMin2);
                                            if (z9 && !z12 && (dVar3 == dVar6 || dVar2 == dVar6)) {
                                                iMin2 = 4;
                                            }
                                        }
                                        dVar.d(hVar17, hVar20, cVar.d(), iMin2);
                                        dVar.d(hVar16, hVar15, -cVar2.d(), iMin2);
                                    }
                                    if (z25) {
                                        int iD3 = hVar14 == hVar20 ? cVar.d() : 0;
                                        if (hVar20 != hVar14) {
                                            dVar.f(hVar17, hVar14, iD3, 5);
                                        }
                                    }
                                    if (z25 && z30 && i7 == 0 && i22 == 0) {
                                        if (z30 || i18 != 3) {
                                            dVar.f(hVar16, hVar17, 0, 5);
                                        } else {
                                            dVar.f(hVar16, hVar17, 0, i23);
                                        }
                                    }
                                } else {
                                    z21 = z28;
                                    z20 = z29;
                                    i19 = 6;
                                    i21 = i29;
                                    z19 = z27;
                                    i20 = i30;
                                    i18 = i35;
                                    hVar8 = hVar2;
                                    if (z19) {
                                        z22 = z19;
                                        z23 = true;
                                        if (z20) {
                                        }
                                        if (this.f3624c0 != i23) {
                                        }
                                        hVar15 = hVar10;
                                        p.h hVar202 = hVar11;
                                        if (z22) {
                                        }
                                        if (z25) {
                                            iMin2 = i20;
                                            i25 = i24;
                                            if (z23) {
                                            }
                                            if (z25) {
                                            }
                                            if (z25) {
                                                if (z30) {
                                                    dVar.f(hVar16, hVar17, 0, 5);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (i35 == 1) {
                                    i18 = i35;
                                    i19 = 6;
                                    i20 = 4;
                                    i21 = 8;
                                    z19 = true;
                                    z20 = true;
                                    z21 = false;
                                } else if (i35 == 3) {
                                    i18 = i35;
                                    if (this.f3646u == -1) {
                                        hVar8 = hVar2;
                                        i19 = z12 ? z5 ? 5 : 4 : 8;
                                        i20 = 5;
                                        i21 = 8;
                                    } else if (z9) {
                                        if (i10 == 2 || i10 == 1) {
                                            i27 = 5;
                                            i28 = 4;
                                        } else {
                                            i27 = 8;
                                            i28 = 5;
                                        }
                                        i21 = i27;
                                        i20 = i28;
                                        i19 = 6;
                                        z19 = true;
                                        z20 = true;
                                        z21 = true;
                                    } else {
                                        if (i32 > 0) {
                                            hVar8 = hVar2;
                                            i19 = 6;
                                            i20 = 5;
                                        } else if (i32 != 0 || i15 != 0) {
                                            hVar8 = hVar2;
                                            i19 = 6;
                                            i20 = 4;
                                        } else if (z12) {
                                            hVar8 = hVar2;
                                            i21 = (dVar4 == dVar6 || dVar5 == dVar6) ? 5 : 4;
                                            i19 = 6;
                                            i20 = 4;
                                        } else {
                                            hVar8 = hVar2;
                                            i19 = 6;
                                            i20 = 8;
                                        }
                                        i21 = 5;
                                    }
                                    z19 = true;
                                    z20 = true;
                                    z21 = true;
                                    if (z19) {
                                    }
                                } else {
                                    i18 = i35;
                                    hVar8 = hVar2;
                                    i19 = 6;
                                    i20 = 4;
                                    i21 = 5;
                                    z19 = false;
                                    z20 = false;
                                }
                                hVar8 = hVar2;
                                if (z19) {
                                }
                            }
                            if (z25 && z24) {
                                if (cVar2.f3610f != null) {
                                    iD2 = cVar2.d();
                                    hVar18 = hVar2;
                                } else {
                                    hVar18 = hVar2;
                                    iD2 = 0;
                                }
                                if (hVar15 != hVar18) {
                                    dVar.f(hVar18, hVar16, iD2, 5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        i18 = i35;
                        if (hVarL4.f3573f && hVar7.f3573f) {
                            dVar.b(hVarL2, hVarL4, cVar.d(), f5, hVar7, hVarL3, cVar2.d(), 8);
                            if (z5 && z16) {
                                if (cVar2.f3610f != null) {
                                    iD = cVar2.d();
                                    hVar9 = hVar2;
                                } else {
                                    hVar9 = hVar2;
                                    iD = 0;
                                }
                                if (hVar7 != hVar9) {
                                    dVar.f(hVar9, hVarL3, iD, 5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        hVar8 = hVar2;
                        i19 = 6;
                        i20 = 4;
                        i21 = 5;
                        z19 = true;
                        z20 = true;
                        z21 = false;
                        if (z19) {
                        }
                        if (z25) {
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    hVar7 = hVarL5;
                    dVar.d(hVarL3, hVar7, -cVar2.d(), 8);
                    if (z5) {
                        dVar.f(hVarL2, hVar, 0, 5);
                    }
                }
                hVar15 = hVar7;
                hVar16 = hVarL3;
                z24 = z16;
            } else {
                hVar16 = hVarL3;
                z24 = z16;
                hVar15 = hVarL5;
            }
            z25 = z5;
            if (z25) {
            }
        }
        if (i34 < c && z5 && z17) {
            dVar.f(hVar5, hVar6, 0, i17);
            boolean z31 = z4 || this.H.f3610f == null;
            if (z4 || (cVar3 = this.H.f3610f) == null) {
                z18 = z31;
            } else {
                d dVar7 = cVar3.f3608d;
                if (dVar7.S != 0.0f) {
                    int[] iArr = dVar7.O;
                    z18 = iArr[0] == i16 && iArr[1] == i16;
                }
            }
            if (z18) {
                dVar.f(hVar3, hVar4, 0, i17);
            }
        }
    }

    public void g(p.d dVar) {
        dVar.l(this.D);
        dVar.l(this.E);
        dVar.l(this.F);
        dVar.l(this.G);
        if (this.W > 0) {
            dVar.l(this.H);
        }
    }

    public void h() {
        if (this.f3625d == null) {
            this.f3625d = new l(this);
        }
        if (this.f3627e == null) {
            this.f3627e = new n(this);
        }
    }

    public c i(c.a aVar) {
        switch (aVar) {
            case NONE:
                return null;
            case LEFT:
                return this.D;
            case TOP:
                return this.E;
            case RIGHT:
                return this.F;
            case BOTTOM:
                return this.G;
            case BASELINE:
                return this.H;
            case CENTER:
                return this.K;
            case CENTER_X:
                return this.I;
            case CENTER_Y:
                return this.J;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public int j() {
        return t() + this.R;
    }

    public int k(int i3) {
        if (i3 == 0) {
            return m();
        }
        if (i3 == 1) {
            return q();
        }
        return 0;
    }

    public int l() {
        if (this.f3624c0 == 8) {
            return 0;
        }
        return this.R;
    }

    public int m() {
        return this.O[0];
    }

    public d n(int i3) {
        c cVar;
        c cVar2;
        if (i3 != 0) {
            if (i3 == 1 && (cVar2 = (cVar = this.G).f3610f) != null && cVar2.f3610f == cVar) {
                return cVar2.f3608d;
            }
            return null;
        }
        c cVar3 = this.F;
        c cVar4 = cVar3.f3610f;
        if (cVar4 == null || cVar4.f3610f != cVar3) {
            return null;
        }
        return cVar4.f3608d;
    }

    public d o(int i3) {
        c cVar;
        c cVar2;
        if (i3 != 0) {
            if (i3 == 1 && (cVar2 = (cVar = this.E).f3610f) != null && cVar2.f3610f == cVar) {
                return cVar2.f3608d;
            }
            return null;
        }
        c cVar3 = this.D;
        c cVar4 = cVar3.f3610f;
        if (cVar4 == null || cVar4.f3610f != cVar3) {
            return null;
        }
        return cVar4.f3608d;
    }

    public int p() {
        return s() + this.Q;
    }

    public int q() {
        return this.O[1];
    }

    public int r() {
        if (this.f3624c0 == 8) {
            return 0;
        }
        return this.Q;
    }

    public int s() {
        d dVar = this.P;
        return (dVar == null || !(dVar instanceof e)) ? this.U : ((e) dVar).f3654r0 + this.U;
    }

    public int t() {
        d dVar = this.P;
        return (dVar == null || !(dVar instanceof e)) ? this.V : ((e) dVar).f3655s0 + this.V;
    }

    public String toString() {
        String string = "";
        StringBuilder sbL = androidx.activity.result.a.l("");
        if (this.f3626d0 != null) {
            StringBuilder sbL2 = androidx.activity.result.a.l("id: ");
            sbL2.append(this.f3626d0);
            sbL2.append(" ");
            string = sbL2.toString();
        }
        sbL.append(string);
        sbL.append("(");
        sbL.append(this.U);
        sbL.append(", ");
        sbL.append(this.V);
        sbL.append(") - (");
        sbL.append(this.Q);
        sbL.append(" x ");
        sbL.append(this.R);
        sbL.append(")");
        return sbL.toString();
    }

    public boolean u(int i3) {
        if (i3 == 0) {
            return (this.D.f3610f != null ? 1 : 0) + (this.F.f3610f != null ? 1 : 0) < 2;
        }
        return ((this.E.f3610f != null ? 1 : 0) + (this.G.f3610f != null ? 1 : 0)) + (this.H.f3610f != null ? 1 : 0) < 2;
    }

    public final boolean v(int i3) {
        int i5 = i3 * 2;
        c[] cVarArr = this.L;
        if (cVarArr[i5].f3610f != null && cVarArr[i5].f3610f.f3610f != cVarArr[i5]) {
            int i6 = i5 + 1;
            if (cVarArr[i6].f3610f != null && cVarArr[i6].f3610f.f3610f == cVarArr[i6]) {
                return true;
            }
        }
        return false;
    }

    public boolean w() {
        c cVar = this.D;
        c cVar2 = cVar.f3610f;
        if (cVar2 != null && cVar2.f3610f == cVar) {
            return true;
        }
        c cVar3 = this.F;
        c cVar4 = cVar3.f3610f;
        return cVar4 != null && cVar4.f3610f == cVar3;
    }

    public boolean x() {
        c cVar = this.E;
        c cVar2 = cVar.f3610f;
        if (cVar2 != null && cVar2.f3610f == cVar) {
            return true;
        }
        c cVar3 = this.G;
        c cVar4 = cVar3.f3610f;
        return cVar4 != null && cVar4.f3610f == cVar3;
    }

    public boolean y() {
        return this.g && this.f3624c0 != 8;
    }

    public boolean z() {
        return this.f3632h || (this.D.c && this.F.c);
    }
}
