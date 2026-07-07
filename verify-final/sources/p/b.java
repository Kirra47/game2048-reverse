package p;

import java.util.ArrayList;
import p.d;

/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f3542d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f3540a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3541b = 0.0f;
    public ArrayList<h> c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3543e = false;

    public interface a {
        float a(int i3);

        float b(b bVar, boolean z4);

        float c(h hVar, boolean z4);

        void clear();

        h d(int i3);

        float e(h hVar);

        void f(h hVar, float f5);

        boolean g(h hVar);

        void h(float f5);

        void i(h hVar, float f5, boolean z4);

        void j();

        int k();
    }

    public b() {
    }

    public b(c cVar) {
        this.f3542d = new p.a(this, cVar);
    }

    @Override // p.d.a
    public h a(d dVar, boolean[] zArr) {
        return i(zArr, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0021  */
    @Override // p.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(h hVar) {
        float f5;
        int i3 = hVar.f3571d;
        if (i3 != 1) {
            f5 = i3 == 2 ? 1000.0f : i3 == 3 ? 1000000.0f : i3 == 4 ? 1.0E9f : i3 == 5 ? 1.0E12f : 1.0f;
        }
        this.f3542d.f(hVar, f5);
    }

    public b c(d dVar, int i3) {
        this.f3542d.f(dVar.k(i3, "ep"), 1.0f);
        this.f3542d.f(dVar.k(i3, "em"), -1.0f);
        return this;
    }

    @Override // p.d.a
    public void clear() {
        this.f3542d.clear();
        this.f3540a = null;
        this.f3541b = 0.0f;
    }

    public b d(h hVar, h hVar2, h hVar3, h hVar4, float f5) {
        this.f3542d.f(hVar, -1.0f);
        this.f3542d.f(hVar2, 1.0f);
        this.f3542d.f(hVar3, f5);
        this.f3542d.f(hVar4, -f5);
        return this;
    }

    public b e(h hVar, h hVar2, h hVar3, int i3) {
        boolean z4 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z4 = true;
            }
            this.f3541b = i3;
        }
        if (z4) {
            this.f3542d.f(hVar, 1.0f);
            this.f3542d.f(hVar2, -1.0f);
            this.f3542d.f(hVar3, -1.0f);
        } else {
            this.f3542d.f(hVar, -1.0f);
            this.f3542d.f(hVar2, 1.0f);
            this.f3542d.f(hVar3, 1.0f);
        }
        return this;
    }

    public b f(h hVar, h hVar2, h hVar3, int i3) {
        boolean z4 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z4 = true;
            }
            this.f3541b = i3;
        }
        if (z4) {
            this.f3542d.f(hVar, 1.0f);
            this.f3542d.f(hVar2, -1.0f);
            this.f3542d.f(hVar3, 1.0f);
        } else {
            this.f3542d.f(hVar, -1.0f);
            this.f3542d.f(hVar2, 1.0f);
            this.f3542d.f(hVar3, -1.0f);
        }
        return this;
    }

    public b g(h hVar, h hVar2, h hVar3, h hVar4, float f5) {
        this.f3542d.f(hVar3, 0.5f);
        this.f3542d.f(hVar4, 0.5f);
        this.f3542d.f(hVar, -0.5f);
        this.f3542d.f(hVar2, -0.5f);
        this.f3541b = -f5;
        return this;
    }

    public final boolean h(h hVar) {
        return hVar.l <= 1;
    }

    public final h i(boolean[] zArr, h hVar) {
        int i3;
        int iK = this.f3542d.k();
        h hVar2 = null;
        float f5 = 0.0f;
        for (int i5 = 0; i5 < iK; i5++) {
            float fA = this.f3542d.a(i5);
            if (fA < 0.0f) {
                h hVarD = this.f3542d.d(i5);
                if ((zArr == null || !zArr[hVarD.f3570b]) && hVarD != hVar && (((i3 = hVarD.f3575i) == 3 || i3 == 4) && fA < f5)) {
                    f5 = fA;
                    hVar2 = hVarD;
                }
            }
        }
        return hVar2;
    }

    @Override // p.d.a
    public boolean isEmpty() {
        return this.f3540a == null && this.f3541b == 0.0f && this.f3542d.k() == 0;
    }

    public void j(h hVar) {
        h hVar2 = this.f3540a;
        if (hVar2 != null) {
            this.f3542d.f(hVar2, -1.0f);
            this.f3540a.c = -1;
            this.f3540a = null;
        }
        float fC = this.f3542d.c(hVar, true) * (-1.0f);
        this.f3540a = hVar;
        if (fC == 1.0f) {
            return;
        }
        this.f3541b /= fC;
        this.f3542d.h(fC);
    }

    public void k(d dVar, h hVar, boolean z4) {
        if (hVar.f3573f) {
            float fE = this.f3542d.e(hVar);
            this.f3541b = (hVar.f3572e * fE) + this.f3541b;
            this.f3542d.c(hVar, z4);
            if (z4) {
                hVar.b(this);
            }
            if (this.f3542d.k() == 0) {
                this.f3543e = true;
                dVar.f3550a = true;
            }
        }
    }

    public void l(d dVar, b bVar, boolean z4) {
        float fB = this.f3542d.b(bVar, z4);
        this.f3541b = (bVar.f3541b * fB) + this.f3541b;
        if (z4) {
            bVar.f3540a.b(this);
        }
        if (this.f3540a == null || this.f3542d.k() != 0) {
            return;
        }
        this.f3543e = true;
        dVar.f3550a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String string;
        boolean z4;
        StringBuilder sbL;
        String str;
        StringBuilder sb;
        if (this.f3540a == null) {
            string = "0";
        } else {
            StringBuilder sbL2 = androidx.activity.result.a.l("");
            sbL2.append(this.f3540a);
            string = sbL2.toString();
        }
        String strI = androidx.activity.result.a.i(string, " = ");
        if (this.f3541b != 0.0f) {
            StringBuilder sbL3 = androidx.activity.result.a.l(strI);
            sbL3.append(this.f3541b);
            strI = sbL3.toString();
            z4 = true;
        } else {
            z4 = false;
        }
        int iK = this.f3542d.k();
        for (int i3 = 0; i3 < iK; i3++) {
            h hVarD = this.f3542d.d(i3);
            if (hVarD != null) {
                float fA = this.f3542d.a(i3);
                if (fA != 0.0f) {
                    String string2 = hVarD.toString();
                    if (z4) {
                        sbL = androidx.activity.result.a.l(strI);
                        if (fA > 0.0f) {
                            sbL.append(" + ");
                            strI = sbL.toString();
                            if (fA == 1.0f) {
                            }
                            sb.append(strI);
                            sb.append(string2);
                            strI = sb.toString();
                            z4 = true;
                        } else {
                            str = " - ";
                            sbL.append(str);
                            strI = sbL.toString();
                            fA *= -1.0f;
                            if (fA == 1.0f) {
                            }
                            sb.append(strI);
                            sb.append(string2);
                            strI = sb.toString();
                            z4 = true;
                        }
                    } else {
                        if (fA < 0.0f) {
                            sbL = androidx.activity.result.a.l(strI);
                            str = "- ";
                            sbL.append(str);
                            strI = sbL.toString();
                            fA *= -1.0f;
                        }
                        if (fA == 1.0f) {
                            sb = new StringBuilder();
                        } else {
                            sb = new StringBuilder();
                            sb.append(strI);
                            sb.append(fA);
                            strI = " ";
                        }
                        sb.append(strI);
                        sb.append(string2);
                        strI = sb.toString();
                        z4 = true;
                    }
                }
            }
        }
        return !z4 ? androidx.activity.result.a.i(strI, "0.0") : strI;
    }
}
