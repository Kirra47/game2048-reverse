package p;

import java.util.Arrays;
import java.util.Comparator;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class f extends p.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h[] f3549f;
    public h[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f3551i;

    public class a implements Comparator<h> {
        public a(f fVar) {
        }

        @Override // java.util.Comparator
        public int compare(h hVar, h hVar2) {
            return hVar.f3556b - hVar2.f3556b;
        }
    }

    public class b implements Comparable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public h f3552f;

        public b(f fVar) {
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f3552f.f3556b - ((h) obj).f3556b;
        }

        public String toString() {
            String string = "[ ";
            if (this.f3552f != null) {
                for (int i3 = 0; i3 < 9; i3++) {
                    StringBuilder sbL = androidx.activity.result.a.l(string);
                    sbL.append(this.f3552f.f3560h[i3]);
                    sbL.append(" ");
                    string = sbL.toString();
                }
            }
            StringBuilder sbA = g.a(string, "] ");
            sbA.append(this.f3552f);
            return sbA.toString();
        }
    }

    public f(c cVar) {
        super(cVar);
        this.f3549f = new h[128];
        this.g = new h[128];
        this.f3550h = 0;
        this.f3551i = new b(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    @Override // p.b, p.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h a(d dVar, boolean[] zArr) {
        int i3 = -1;
        for (int i5 = 0; i5 < this.f3550h; i5++) {
            h[] hVarArr = this.f3549f;
            h hVar = hVarArr[i5];
            if (!zArr[hVar.f3556b]) {
                b bVar = this.f3551i;
                bVar.f3552f = hVar;
                int i6 = 8;
                boolean z4 = true;
                if (i3 == -1) {
                    while (i6 >= 0) {
                        float f5 = bVar.f3552f.f3560h[i6];
                        if (f5 > 0.0f) {
                            break;
                        }
                        if (f5 < 0.0f) {
                            break;
                        }
                        i6--;
                    }
                    z4 = false;
                    if (z4) {
                        i3 = i5;
                    }
                } else {
                    h hVar2 = hVarArr[i3];
                    while (true) {
                        if (i6 < 0) {
                            break;
                        }
                        float f6 = hVar2.f3560h[i6];
                        float f7 = bVar.f3552f.f3560h[i6];
                        if (f7 == f6) {
                            i6--;
                        } else if (f7 >= f6) {
                            break;
                        }
                    }
                    if (z4) {
                    }
                }
            }
        }
        if (i3 == -1) {
            return null;
        }
        return this.f3549f[i3];
    }

    @Override // p.b, p.d.a
    public void b(h hVar) {
        this.f3551i.f3552f = hVar;
        Arrays.fill(hVar.f3560h, 0.0f);
        hVar.f3560h[hVar.f3557d] = 1.0f;
        m(hVar);
    }

    @Override // p.b, p.d.a
    public void clear() {
        this.f3550h = 0;
        this.f3527b = 0.0f;
    }

    @Override // p.b, p.d.a
    public boolean isEmpty() {
        return this.f3550h == 0;
    }

    @Override // p.b
    public void l(d dVar, p.b bVar, boolean z4) {
        h hVar = bVar.f3526a;
        if (hVar == null) {
            return;
        }
        b.a aVar = bVar.f3528d;
        int iK = aVar.k();
        for (int i3 = 0; i3 < iK; i3++) {
            h hVarD = aVar.d(i3);
            float fA = aVar.a(i3);
            b bVar2 = this.f3551i;
            bVar2.f3552f = hVarD;
            boolean z5 = true;
            if (hVarD.f3555a) {
                for (int i5 = 0; i5 < 9; i5++) {
                    float[] fArr = bVar2.f3552f.f3560h;
                    fArr[i5] = (hVar.f3560h[i5] * fA) + fArr[i5];
                    if (Math.abs(fArr[i5]) < 1.0E-4f) {
                        bVar2.f3552f.f3560h[i5] = 0.0f;
                    } else {
                        z5 = false;
                    }
                }
                if (z5) {
                    f.this.n(bVar2.f3552f);
                }
                z5 = false;
            } else {
                for (int i6 = 0; i6 < 9; i6++) {
                    float f5 = hVar.f3560h[i6];
                    if (f5 != 0.0f) {
                        float f6 = f5 * fA;
                        if (Math.abs(f6) < 1.0E-4f) {
                            f6 = 0.0f;
                        }
                        bVar2.f3552f.f3560h[i6] = f6;
                    } else {
                        bVar2.f3552f.f3560h[i6] = 0.0f;
                    }
                }
            }
            if (z5) {
                m(hVarD);
            }
            this.f3527b = (bVar.f3527b * fA) + this.f3527b;
        }
        n(hVar);
    }

    public final void m(h hVar) {
        int i3;
        int i5 = this.f3550h + 1;
        h[] hVarArr = this.f3549f;
        if (i5 > hVarArr.length) {
            h[] hVarArr2 = (h[]) Arrays.copyOf(hVarArr, hVarArr.length * 2);
            this.f3549f = hVarArr2;
            this.g = (h[]) Arrays.copyOf(hVarArr2, hVarArr2.length * 2);
        }
        h[] hVarArr3 = this.f3549f;
        int i6 = this.f3550h;
        hVarArr3[i6] = hVar;
        int i7 = i6 + 1;
        this.f3550h = i7;
        if (i7 > 1 && hVarArr3[i7 - 1].f3556b > hVar.f3556b) {
            int i8 = 0;
            while (true) {
                i3 = this.f3550h;
                if (i8 >= i3) {
                    break;
                }
                this.g[i8] = this.f3549f[i8];
                i8++;
            }
            Arrays.sort(this.g, 0, i3, new a(this));
            for (int i9 = 0; i9 < this.f3550h; i9++) {
                this.f3549f[i9] = this.g[i9];
            }
        }
        hVar.f3555a = true;
        hVar.a(this);
    }

    public final void n(h hVar) {
        int i3 = 0;
        while (i3 < this.f3550h) {
            if (this.f3549f[i3] == hVar) {
                while (true) {
                    int i5 = this.f3550h;
                    if (i3 >= i5 - 1) {
                        this.f3550h = i5 - 1;
                        hVar.f3555a = false;
                        return;
                    } else {
                        h[] hVarArr = this.f3549f;
                        int i6 = i3 + 1;
                        hVarArr[i3] = hVarArr[i6];
                        i3 = i6;
                    }
                }
            } else {
                i3++;
            }
        }
    }

    @Override // p.b
    public String toString() {
        StringBuilder sbA = g.a("", " goal -> (");
        sbA.append(this.f3527b);
        sbA.append(") : ");
        String string = sbA.toString();
        for (int i3 = 0; i3 < this.f3550h; i3++) {
            this.f3551i.f3552f = this.f3549f[i3];
            StringBuilder sbL = androidx.activity.result.a.l(string);
            sbL.append(this.f3551i);
            sbL.append(" ");
            string = sbL.toString();
        }
        return string;
    }
}
