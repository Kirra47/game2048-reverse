package p;

import java.util.Arrays;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3533b;
    public final c c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3532a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3534d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3535e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3536f = new int[8];
    public float[] g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3537h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3538i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3539j = false;

    public a(b bVar, c cVar) {
        this.f3533b = bVar;
        this.c = cVar;
    }

    @Override // p.b.a
    public float a(int i3) {
        int i5 = this.f3537h;
        for (int i6 = 0; i5 != -1 && i6 < this.f3532a; i6++) {
            if (i6 == i3) {
                return this.g[i5];
            }
            i5 = this.f3536f[i5];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public float b(b bVar, boolean z4) {
        float fE = e(bVar.f3540a);
        c(bVar.f3540a, z4);
        b.a aVar = bVar.f3542d;
        int iK = aVar.k();
        for (int i3 = 0; i3 < iK; i3++) {
            h hVarD = aVar.d(i3);
            i(hVarD, aVar.e(hVarD) * fE, z4);
        }
        return fE;
    }

    @Override // p.b.a
    public final float c(h hVar, boolean z4) {
        int i3 = this.f3537h;
        if (i3 == -1) {
            return 0.0f;
        }
        int i5 = 0;
        int i6 = -1;
        while (i3 != -1 && i5 < this.f3532a) {
            if (this.f3535e[i3] == hVar.f3570b) {
                if (i3 == this.f3537h) {
                    this.f3537h = this.f3536f[i3];
                } else {
                    int[] iArr = this.f3536f;
                    iArr[i6] = iArr[i3];
                }
                if (z4) {
                    hVar.b(this.f3533b);
                }
                hVar.l--;
                this.f3532a--;
                this.f3535e[i3] = -1;
                if (this.f3539j) {
                    this.f3538i = i3;
                }
                return this.g[i3];
            }
            i5++;
            i6 = i3;
            i3 = this.f3536f[i3];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void clear() {
        int i3 = this.f3537h;
        for (int i5 = 0; i3 != -1 && i5 < this.f3532a; i5++) {
            h hVar = ((h[]) this.c.f3546d)[this.f3535e[i3]];
            if (hVar != null) {
                hVar.b(this.f3533b);
            }
            i3 = this.f3536f[i3];
        }
        this.f3537h = -1;
        this.f3538i = -1;
        this.f3539j = false;
        this.f3532a = 0;
    }

    @Override // p.b.a
    public h d(int i3) {
        int i5 = this.f3537h;
        for (int i6 = 0; i5 != -1 && i6 < this.f3532a; i6++) {
            if (i6 == i3) {
                return ((h[]) this.c.f3546d)[this.f3535e[i5]];
            }
            i5 = this.f3536f[i5];
        }
        return null;
    }

    @Override // p.b.a
    public final float e(h hVar) {
        int i3 = this.f3537h;
        for (int i5 = 0; i3 != -1 && i5 < this.f3532a; i5++) {
            if (this.f3535e[i3] == hVar.f3570b) {
                return this.g[i3];
            }
            i3 = this.f3536f[i3];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void f(h hVar, float f5) {
        if (f5 == 0.0f) {
            c(hVar, true);
            return;
        }
        int i3 = this.f3537h;
        if (i3 == -1) {
            this.f3537h = 0;
            this.g[0] = f5;
            this.f3535e[0] = hVar.f3570b;
            this.f3536f[0] = -1;
            hVar.l++;
            hVar.a(this.f3533b);
            this.f3532a++;
            if (this.f3539j) {
                return;
            }
            int i5 = this.f3538i + 1;
            this.f3538i = i5;
            int[] iArr = this.f3535e;
            if (i5 >= iArr.length) {
                this.f3539j = true;
                this.f3538i = iArr.length - 1;
                return;
            }
            return;
        }
        int i6 = -1;
        for (int i7 = 0; i3 != -1 && i7 < this.f3532a; i7++) {
            int[] iArr2 = this.f3535e;
            int i8 = iArr2[i3];
            int i9 = hVar.f3570b;
            if (i8 == i9) {
                this.g[i3] = f5;
                return;
            }
            if (iArr2[i3] < i9) {
                i6 = i3;
            }
            i3 = this.f3536f[i3];
        }
        int length = this.f3538i;
        int i10 = length + 1;
        if (this.f3539j) {
            int[] iArr3 = this.f3535e;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i10;
        }
        int[] iArr4 = this.f3535e;
        if (length >= iArr4.length && this.f3532a < iArr4.length) {
            int i11 = 0;
            while (true) {
                int[] iArr5 = this.f3535e;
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
        int[] iArr6 = this.f3535e;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i12 = this.f3534d * 2;
            this.f3534d = i12;
            this.f3539j = false;
            this.f3538i = length - 1;
            this.g = Arrays.copyOf(this.g, i12);
            this.f3535e = Arrays.copyOf(this.f3535e, this.f3534d);
            this.f3536f = Arrays.copyOf(this.f3536f, this.f3534d);
        }
        this.f3535e[length] = hVar.f3570b;
        this.g[length] = f5;
        int[] iArr7 = this.f3536f;
        if (i6 != -1) {
            iArr7[length] = iArr7[i6];
            iArr7[i6] = length;
        } else {
            iArr7[length] = this.f3537h;
            this.f3537h = length;
        }
        hVar.l++;
        hVar.a(this.f3533b);
        int i13 = this.f3532a + 1;
        this.f3532a = i13;
        if (!this.f3539j) {
            this.f3538i++;
        }
        int[] iArr8 = this.f3535e;
        if (i13 >= iArr8.length) {
            this.f3539j = true;
        }
        if (this.f3538i >= iArr8.length) {
            this.f3539j = true;
            this.f3538i = iArr8.length - 1;
        }
    }

    @Override // p.b.a
    public boolean g(h hVar) {
        int i3 = this.f3537h;
        if (i3 == -1) {
            return false;
        }
        for (int i5 = 0; i3 != -1 && i5 < this.f3532a; i5++) {
            if (this.f3535e[i3] == hVar.f3570b) {
                return true;
            }
            i3 = this.f3536f[i3];
        }
        return false;
    }

    @Override // p.b.a
    public void h(float f5) {
        int i3 = this.f3537h;
        for (int i5 = 0; i3 != -1 && i5 < this.f3532a; i5++) {
            float[] fArr = this.g;
            fArr[i3] = fArr[i3] / f5;
            i3 = this.f3536f[i3];
        }
    }

    @Override // p.b.a
    public void i(h hVar, float f5, boolean z4) {
        if (f5 <= -0.001f || f5 >= 0.001f) {
            int i3 = this.f3537h;
            if (i3 == -1) {
                this.f3537h = 0;
                this.g[0] = f5;
                this.f3535e[0] = hVar.f3570b;
                this.f3536f[0] = -1;
                hVar.l++;
                hVar.a(this.f3533b);
                this.f3532a++;
                if (this.f3539j) {
                    return;
                }
                int i5 = this.f3538i + 1;
                this.f3538i = i5;
                int[] iArr = this.f3535e;
                if (i5 >= iArr.length) {
                    this.f3539j = true;
                    this.f3538i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i6 = -1;
            for (int i7 = 0; i3 != -1 && i7 < this.f3532a; i7++) {
                int[] iArr2 = this.f3535e;
                int i8 = iArr2[i3];
                int i9 = hVar.f3570b;
                if (i8 == i9) {
                    float[] fArr = this.g;
                    float f6 = fArr[i3] + f5;
                    if (f6 > -0.001f && f6 < 0.001f) {
                        f6 = 0.0f;
                    }
                    fArr[i3] = f6;
                    if (f6 == 0.0f) {
                        if (i3 == this.f3537h) {
                            this.f3537h = this.f3536f[i3];
                        } else {
                            int[] iArr3 = this.f3536f;
                            iArr3[i6] = iArr3[i3];
                        }
                        if (z4) {
                            hVar.b(this.f3533b);
                        }
                        if (this.f3539j) {
                            this.f3538i = i3;
                        }
                        hVar.l--;
                        this.f3532a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i3] < i9) {
                    i6 = i3;
                }
                i3 = this.f3536f[i3];
            }
            int length = this.f3538i;
            int i10 = length + 1;
            if (this.f3539j) {
                int[] iArr4 = this.f3535e;
                if (iArr4[length] != -1) {
                    length = iArr4.length;
                }
            } else {
                length = i10;
            }
            int[] iArr5 = this.f3535e;
            if (length >= iArr5.length && this.f3532a < iArr5.length) {
                int i11 = 0;
                while (true) {
                    int[] iArr6 = this.f3535e;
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
            int[] iArr7 = this.f3535e;
            if (length >= iArr7.length) {
                length = iArr7.length;
                int i12 = this.f3534d * 2;
                this.f3534d = i12;
                this.f3539j = false;
                this.f3538i = length - 1;
                this.g = Arrays.copyOf(this.g, i12);
                this.f3535e = Arrays.copyOf(this.f3535e, this.f3534d);
                this.f3536f = Arrays.copyOf(this.f3536f, this.f3534d);
            }
            this.f3535e[length] = hVar.f3570b;
            this.g[length] = f5;
            int[] iArr8 = this.f3536f;
            if (i6 != -1) {
                iArr8[length] = iArr8[i6];
                iArr8[i6] = length;
            } else {
                iArr8[length] = this.f3537h;
                this.f3537h = length;
            }
            hVar.l++;
            hVar.a(this.f3533b);
            this.f3532a++;
            if (!this.f3539j) {
                this.f3538i++;
            }
            int i13 = this.f3538i;
            int[] iArr9 = this.f3535e;
            if (i13 >= iArr9.length) {
                this.f3539j = true;
                this.f3538i = iArr9.length - 1;
            }
        }
    }

    @Override // p.b.a
    public void j() {
        int i3 = this.f3537h;
        for (int i5 = 0; i3 != -1 && i5 < this.f3532a; i5++) {
            float[] fArr = this.g;
            fArr[i3] = fArr[i3] * (-1.0f);
            i3 = this.f3536f[i3];
        }
    }

    @Override // p.b.a
    public int k() {
        return this.f3532a;
    }

    public String toString() {
        int i3 = this.f3537h;
        String string = "";
        for (int i5 = 0; i3 != -1 && i5 < this.f3532a; i5++) {
            StringBuilder sbL = androidx.activity.result.a.l(androidx.activity.result.a.i(string, " -> "));
            sbL.append(this.g[i3]);
            sbL.append(" : ");
            StringBuilder sbL2 = androidx.activity.result.a.l(sbL.toString());
            sbL2.append(((h[]) this.c.f3546d)[this.f3535e[i3]]);
            string = sbL2.toString();
            i3 = this.f3536f[i3];
        }
        return string;
    }
}
