package p;

import java.util.Arrays;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3519b;
    public final c c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3518a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3520d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3521e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3522f = new int[8];
    public float[] g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3523h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3524i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3525j = false;

    public a(b bVar, c cVar) {
        this.f3519b = bVar;
        this.c = cVar;
    }

    @Override // p.b.a
    public float a(int i3) {
        int i5 = this.f3523h;
        for (int i6 = 0; i5 != -1 && i6 < this.f3518a; i6++) {
            if (i6 == i3) {
                return this.g[i5];
            }
            i5 = this.f3522f[i5];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public float b(b bVar, boolean z4) {
        float fE = e(bVar.f3526a);
        c(bVar.f3526a, z4);
        b.a aVar = bVar.f3528d;
        int iK = aVar.k();
        for (int i3 = 0; i3 < iK; i3++) {
            h hVarD = aVar.d(i3);
            i(hVarD, aVar.e(hVarD) * fE, z4);
        }
        return fE;
    }

    @Override // p.b.a
    public final float c(h hVar, boolean z4) {
        int i3 = this.f3523h;
        if (i3 == -1) {
            return 0.0f;
        }
        int i5 = 0;
        int i6 = -1;
        while (i3 != -1 && i5 < this.f3518a) {
            if (this.f3521e[i3] == hVar.f3556b) {
                if (i3 == this.f3523h) {
                    this.f3523h = this.f3522f[i3];
                } else {
                    int[] iArr = this.f3522f;
                    iArr[i6] = iArr[i3];
                }
                if (z4) {
                    hVar.b(this.f3519b);
                }
                hVar.l--;
                this.f3518a--;
                this.f3521e[i3] = -1;
                if (this.f3525j) {
                    this.f3524i = i3;
                }
                return this.g[i3];
            }
            i5++;
            i6 = i3;
            i3 = this.f3522f[i3];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void clear() {
        int i3 = this.f3523h;
        for (int i5 = 0; i3 != -1 && i5 < this.f3518a; i5++) {
            h hVar = ((h[]) this.c.f3532d)[this.f3521e[i3]];
            if (hVar != null) {
                hVar.b(this.f3519b);
            }
            i3 = this.f3522f[i3];
        }
        this.f3523h = -1;
        this.f3524i = -1;
        this.f3525j = false;
        this.f3518a = 0;
    }

    @Override // p.b.a
    public h d(int i3) {
        int i5 = this.f3523h;
        for (int i6 = 0; i5 != -1 && i6 < this.f3518a; i6++) {
            if (i6 == i3) {
                return ((h[]) this.c.f3532d)[this.f3521e[i5]];
            }
            i5 = this.f3522f[i5];
        }
        return null;
    }

    @Override // p.b.a
    public final float e(h hVar) {
        int i3 = this.f3523h;
        for (int i5 = 0; i3 != -1 && i5 < this.f3518a; i5++) {
            if (this.f3521e[i3] == hVar.f3556b) {
                return this.g[i3];
            }
            i3 = this.f3522f[i3];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void f(h hVar, float f5) {
        if (f5 == 0.0f) {
            c(hVar, true);
            return;
        }
        int i3 = this.f3523h;
        if (i3 == -1) {
            this.f3523h = 0;
            this.g[0] = f5;
            this.f3521e[0] = hVar.f3556b;
            this.f3522f[0] = -1;
            hVar.l++;
            hVar.a(this.f3519b);
            this.f3518a++;
            if (this.f3525j) {
                return;
            }
            int i5 = this.f3524i + 1;
            this.f3524i = i5;
            int[] iArr = this.f3521e;
            if (i5 >= iArr.length) {
                this.f3525j = true;
                this.f3524i = iArr.length - 1;
                return;
            }
            return;
        }
        int i6 = -1;
        for (int i7 = 0; i3 != -1 && i7 < this.f3518a; i7++) {
            int[] iArr2 = this.f3521e;
            int i8 = iArr2[i3];
            int i9 = hVar.f3556b;
            if (i8 == i9) {
                this.g[i3] = f5;
                return;
            }
            if (iArr2[i3] < i9) {
                i6 = i3;
            }
            i3 = this.f3522f[i3];
        }
        int length = this.f3524i;
        int i10 = length + 1;
        if (this.f3525j) {
            int[] iArr3 = this.f3521e;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i10;
        }
        int[] iArr4 = this.f3521e;
        if (length >= iArr4.length && this.f3518a < iArr4.length) {
            int i11 = 0;
            while (true) {
                int[] iArr5 = this.f3521e;
                if (i11 >= iArr5.length) {
                    break;
                }
                if (iArr5[i11] == -1) {
                    length = i11;
                    break;
                }
                i11++;
            }
        }
        int[] iArr6 = this.f3521e;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i12 = this.f3520d * 2;
            this.f3520d = i12;
            this.f3525j = false;
            this.f3524i = length - 1;
            this.g = Arrays.copyOf(this.g, i12);
            this.f3521e = Arrays.copyOf(this.f3521e, this.f3520d);
            this.f3522f = Arrays.copyOf(this.f3522f, this.f3520d);
        }
        this.f3521e[length] = hVar.f3556b;
        this.g[length] = f5;
        int[] iArr7 = this.f3522f;
        if (i6 != -1) {
            iArr7[length] = iArr7[i6];
            iArr7[i6] = length;
        } else {
            iArr7[length] = this.f3523h;
            this.f3523h = length;
        }
        hVar.l++;
        hVar.a(this.f3519b);
        int i13 = this.f3518a + 1;
        this.f3518a = i13;
        if (!this.f3525j) {
            this.f3524i++;
        }
        int[] iArr8 = this.f3521e;
        if (i13 >= iArr8.length) {
            this.f3525j = true;
        }
        if (this.f3524i >= iArr8.length) {
            this.f3525j = true;
            this.f3524i = iArr8.length - 1;
        }
    }

    @Override // p.b.a
    public boolean g(h hVar) {
        int i3 = this.f3523h;
        if (i3 == -1) {
            return false;
        }
        for (int i5 = 0; i3 != -1 && i5 < this.f3518a; i5++) {
            if (this.f3521e[i3] == hVar.f3556b) {
                return true;
            }
            i3 = this.f3522f[i3];
        }
        return false;
    }

    @Override // p.b.a
    public void h(float f5) {
        int i3 = this.f3523h;
        for (int i5 = 0; i3 != -1 && i5 < this.f3518a; i5++) {
            float[] fArr = this.g;
            fArr[i3] = fArr[i3] / f5;
            i3 = this.f3522f[i3];
        }
    }

    @Override // p.b.a
    public void i(h hVar, float f5, boolean z4) {
        if (f5 <= -0.001f || f5 >= 0.001f) {
            int i3 = this.f3523h;
            if (i3 == -1) {
                this.f3523h = 0;
                this.g[0] = f5;
                this.f3521e[0] = hVar.f3556b;
                this.f3522f[0] = -1;
                hVar.l++;
                hVar.a(this.f3519b);
                this.f3518a++;
                if (this.f3525j) {
                    return;
                }
                int i5 = this.f3524i + 1;
                this.f3524i = i5;
                int[] iArr = this.f3521e;
                if (i5 >= iArr.length) {
                    this.f3525j = true;
                    this.f3524i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i6 = -1;
            for (int i7 = 0; i3 != -1 && i7 < this.f3518a; i7++) {
                int[] iArr2 = this.f3521e;
                int i8 = iArr2[i3];
                int i9 = hVar.f3556b;
                if (i8 == i9) {
                    float[] fArr = this.g;
                    float f6 = fArr[i3] + f5;
                    if (f6 > -0.001f && f6 < 0.001f) {
                        f6 = 0.0f;
                    }
                    fArr[i3] = f6;
                    if (f6 == 0.0f) {
                        if (i3 == this.f3523h) {
                            this.f3523h = this.f3522f[i3];
                        } else {
                            int[] iArr3 = this.f3522f;
                            iArr3[i6] = iArr3[i3];
                        }
                        if (z4) {
                            hVar.b(this.f3519b);
                        }
                        if (this.f3525j) {
                            this.f3524i = i3;
                        }
                        hVar.l--;
                        this.f3518a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i3] < i9) {
                    i6 = i3;
                }
                i3 = this.f3522f[i3];
            }
            int length = this.f3524i;
            int i10 = length + 1;
            if (this.f3525j) {
                int[] iArr4 = this.f3521e;
                if (iArr4[length] != -1) {
                    length = iArr4.length;
                }
            } else {
                length = i10;
            }
            int[] iArr5 = this.f3521e;
            if (length >= iArr5.length && this.f3518a < iArr5.length) {
                int i11 = 0;
                while (true) {
                    int[] iArr6 = this.f3521e;
                    if (i11 >= iArr6.length) {
                        break;
                    }
                    if (iArr6[i11] == -1) {
                        length = i11;
                        break;
                    }
                    i11++;
                }
            }
            int[] iArr7 = this.f3521e;
            if (length >= iArr7.length) {
                length = iArr7.length;
                int i12 = this.f3520d * 2;
                this.f3520d = i12;
                this.f3525j = false;
                this.f3524i = length - 1;
                this.g = Arrays.copyOf(this.g, i12);
                this.f3521e = Arrays.copyOf(this.f3521e, this.f3520d);
                this.f3522f = Arrays.copyOf(this.f3522f, this.f3520d);
            }
            this.f3521e[length] = hVar.f3556b;
            this.g[length] = f5;
            int[] iArr8 = this.f3522f;
            if (i6 != -1) {
                iArr8[length] = iArr8[i6];
                iArr8[i6] = length;
            } else {
                iArr8[length] = this.f3523h;
                this.f3523h = length;
            }
            hVar.l++;
            hVar.a(this.f3519b);
            this.f3518a++;
            if (!this.f3525j) {
                this.f3524i++;
            }
            int i13 = this.f3524i;
            int[] iArr9 = this.f3521e;
            if (i13 >= iArr9.length) {
                this.f3525j = true;
                this.f3524i = iArr9.length - 1;
            }
        }
    }

    @Override // p.b.a
    public void j() {
        int i3 = this.f3523h;
        for (int i5 = 0; i3 != -1 && i5 < this.f3518a; i5++) {
            float[] fArr = this.g;
            fArr[i3] = fArr[i3] * (-1.0f);
            i3 = this.f3522f[i3];
        }
    }

    @Override // p.b.a
    public int k() {
        return this.f3518a;
    }

    public String toString() {
        int i3 = this.f3523h;
        String string = "";
        for (int i5 = 0; i3 != -1 && i5 < this.f3518a; i5++) {
            StringBuilder sbL = androidx.activity.result.a.l(androidx.activity.result.a.i(string, " -> "));
            sbL.append(this.g[i3]);
            sbL.append(" : ");
            StringBuilder sbL2 = androidx.activity.result.a.l(sbL.toString());
            sbL2.append(((h[]) this.c.f3532d)[this.f3521e[i3]]);
            string = sbL2.toString();
            i3 = this.f3522f[i3];
        }
        return string;
    }
}
