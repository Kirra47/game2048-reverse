package z;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public char f4577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f4578b;

        public a(char c, float[] fArr) {
            this.f4577a = c;
            this.f4578b = fArr;
        }

        public a(a aVar) {
            this.f4577a = aVar.f4577a;
            float[] fArr = aVar.f4578b;
            this.f4578b = c.b(fArr, 0, fArr.length);
        }

        public static void a(Path path, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z4, boolean z5) {
            double d5;
            double d6;
            double radians = Math.toRadians(f11);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d7 = f5;
            double d8 = f6;
            double d9 = (d8 * dSin) + (d7 * dCos);
            double d10 = d7;
            double d11 = f9;
            double d12 = d9 / d11;
            double d13 = f10;
            double d14 = ((d8 * dCos) + (((double) (-f5)) * dSin)) / d13;
            double d15 = d8;
            double d16 = f8;
            double d17 = ((d16 * dSin) + (((double) f7) * dCos)) / d11;
            double d18 = ((d16 * dCos) + (((double) (-f7)) * dSin)) / d13;
            double d19 = d12 - d17;
            double d20 = d14 - d18;
            double d21 = (d12 + d17) / 2.0d;
            double d22 = (d14 + d18) / 2.0d;
            double d23 = (d20 * d20) + (d19 * d19);
            if (d23 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d24 = (1.0d / d23) - 0.25d;
            if (d24 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d23);
                float fSqrt = (float) (Math.sqrt(d23) / 1.99999d);
                a(path, f5, f6, f7, f8, f9 * fSqrt, f10 * fSqrt, f11, z4, z5);
                return;
            }
            double dSqrt = Math.sqrt(d24);
            double d25 = d19 * dSqrt;
            double d26 = dSqrt * d20;
            if (z4 == z5) {
                d5 = d21 - d26;
                d6 = d22 + d25;
            } else {
                d5 = d21 + d26;
                d6 = d22 - d25;
            }
            double dAtan2 = Math.atan2(d14 - d6, d12 - d5);
            double dAtan22 = Math.atan2(d18 - d6, d17 - d5) - dAtan2;
            int i3 = 0;
            if (z5 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d27 = d5 * d11;
            double d28 = d6 * d13;
            double d29 = (d27 * dCos) - (d28 * dSin);
            double d30 = (d28 * dCos) + (d27 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(radians);
            double dSin2 = Math.sin(radians);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d31 = -d11;
            double d32 = d31 * dCos2;
            double d33 = d13 * dSin2;
            double d34 = (d32 * dSin3) - (d33 * dCos3);
            double d35 = d31 * dSin2;
            double d36 = d13 * dCos2;
            double d37 = (dCos3 * d36) + (dSin3 * d35);
            double d38 = dAtan22 / ((double) iCeil);
            double d39 = dAtan2;
            while (i3 < iCeil) {
                double d40 = d39 + d38;
                double dSin4 = Math.sin(d40);
                double dCos4 = Math.cos(d40);
                double d41 = d38;
                double d42 = (((d11 * dCos2) * dCos4) + d29) - (d33 * dSin4);
                double d43 = d29;
                double d44 = (d36 * dSin4) + (d11 * dSin2 * dCos4) + d30;
                double d45 = (d32 * dSin4) - (d33 * dCos4);
                double d46 = (dCos4 * d36) + (dSin4 * d35);
                double d47 = d40 - d39;
                double dTan = Math.tan(d47 / 2.0d);
                double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d47)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d34 * dSqrt2) + d10), (float) ((d37 * dSqrt2) + d15), (float) (d42 - (dSqrt2 * d45)), (float) (d44 - (dSqrt2 * d46)), (float) d42, (float) d44);
                i3++;
                d36 = d36;
                d35 = d35;
                iCeil = iCeil;
                dCos2 = dCos2;
                d39 = d40;
                d11 = d11;
                d37 = d46;
                d34 = d45;
                d10 = d42;
                d15 = d44;
                d38 = d41;
                d29 = d43;
            }
        }

        public static void b(a[] aVarArr, Path path) {
            int i3;
            int i5;
            float[] fArr;
            char c;
            int i6;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            a[] aVarArr2 = aVarArr;
            float[] fArr2 = new float[6];
            char c5 = 'm';
            char c6 = 0;
            char c7 = 'm';
            int i7 = 0;
            while (i7 < aVarArr2.length) {
                char c8 = aVarArr2[i7].f4577a;
                float[] fArr3 = aVarArr2[i7].f4578b;
                float f24 = fArr2[c6];
                float f25 = fArr2[1];
                float f26 = fArr2[2];
                float f27 = fArr2[3];
                float f28 = fArr2[4];
                float f29 = fArr2[5];
                switch (c8) {
                    case 'A':
                    case 'a':
                        i3 = 7;
                        break;
                    case 'C':
                    case 'c':
                        i3 = 6;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case 'v':
                        i3 = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case 'q':
                    case 's':
                        i3 = 4;
                        break;
                    case 'Z':
                    case 'z':
                        path.close();
                        path.moveTo(f28, f29);
                        f24 = f28;
                        f26 = f24;
                        f25 = f29;
                        f27 = f25;
                    default:
                        i3 = 2;
                        break;
                }
                float f30 = f28;
                float f31 = f29;
                float f32 = f24;
                float f33 = f25;
                int i8 = 0;
                while (i8 < fArr3.length) {
                    if (c8 != 'A') {
                        if (c8 != 'C') {
                            if (c8 == 'H') {
                                i5 = i8;
                                fArr = fArr3;
                                c = c8;
                                i6 = i7;
                                int i9 = i5 + 0;
                                path.lineTo(fArr[i9], f33);
                                f32 = fArr[i9];
                            } else if (c8 == 'Q') {
                                i5 = i8;
                                fArr = fArr3;
                                c = c8;
                                i6 = i7;
                                int i10 = i5 + 0;
                                int i11 = i5 + 1;
                                int i12 = i5 + 2;
                                int i13 = i5 + 3;
                                path.quadTo(fArr[i10], fArr[i11], fArr[i12], fArr[i13]);
                                f5 = fArr[i10];
                                f6 = fArr[i11];
                                f32 = fArr[i12];
                                f33 = fArr[i13];
                            } else if (c8 == 'V') {
                                i5 = i8;
                                fArr = fArr3;
                                c = c8;
                                i6 = i7;
                                int i14 = i5 + 0;
                                path.lineTo(f32, fArr[i14]);
                                f33 = fArr[i14];
                            } else if (c8 != 'a') {
                                if (c8 != 'c') {
                                    if (c8 == 'h') {
                                        i5 = i8;
                                        int i15 = i5 + 0;
                                        path.rLineTo(fArr3[i15], 0.0f);
                                        f32 += fArr3[i15];
                                    } else if (c8 != 'q') {
                                        if (c8 == 'v') {
                                            i5 = i8;
                                            f14 = f33;
                                            int i16 = i5 + 0;
                                            path.rLineTo(0.0f, fArr3[i16]);
                                            f15 = fArr3[i16];
                                        } else if (c8 == 'L') {
                                            i5 = i8;
                                            int i17 = i5 + 0;
                                            int i18 = i5 + 1;
                                            path.lineTo(fArr3[i17], fArr3[i18]);
                                            f32 = fArr3[i17];
                                            f33 = fArr3[i18];
                                        } else if (c8 == 'M') {
                                            i5 = i8;
                                            int i19 = i5 + 0;
                                            float f34 = fArr3[i19];
                                            int i20 = i5 + 1;
                                            float f35 = fArr3[i20];
                                            if (i5 > 0) {
                                                path.lineTo(fArr3[i19], fArr3[i20]);
                                                f32 = f34;
                                                f33 = f35;
                                            } else {
                                                path.moveTo(fArr3[i19], fArr3[i20]);
                                                f30 = f34;
                                                f31 = f35;
                                                f32 = f30;
                                                f33 = f31;
                                            }
                                        } else if (c8 == 'S') {
                                            i5 = i8;
                                            float f36 = f33;
                                            float f37 = f32;
                                            if (c7 == 'c' || c7 == 's' || c7 == 'C' || c7 == 'S') {
                                                f16 = (f36 * 2.0f) - f27;
                                                f17 = (f37 * 2.0f) - f26;
                                            } else {
                                                f17 = f37;
                                                f16 = f36;
                                            }
                                            int i21 = i5 + 0;
                                            int i22 = i5 + 1;
                                            int i23 = i5 + 2;
                                            int i24 = i5 + 3;
                                            path.cubicTo(f17, f16, fArr3[i21], fArr3[i22], fArr3[i23], fArr3[i24]);
                                            float f38 = fArr3[i21];
                                            float f39 = fArr3[i22];
                                            f13 = fArr3[i23];
                                            f12 = fArr3[i24];
                                            f26 = f38;
                                            f27 = f39;
                                            f32 = f13;
                                            f33 = f12;
                                        } else if (c8 == 'T') {
                                            i5 = i8;
                                            float f40 = f33;
                                            float f41 = f32;
                                            if (c7 == 'q' || c7 == 't' || c7 == 'Q' || c7 == 'T') {
                                                f18 = (f41 * 2.0f) - f26;
                                                f19 = (f40 * 2.0f) - f27;
                                            } else {
                                                f18 = f41;
                                                f19 = f40;
                                            }
                                            int i25 = i5 + 0;
                                            int i26 = i5 + 1;
                                            path.quadTo(f18, f19, fArr3[i25], fArr3[i26]);
                                            f27 = f19;
                                            f26 = f18;
                                            fArr = fArr3;
                                            c = c8;
                                            i6 = i7;
                                            f32 = fArr3[i25];
                                            f33 = fArr3[i26];
                                        } else if (c8 == 'l') {
                                            i5 = i8;
                                            f14 = f33;
                                            int i27 = i5 + 0;
                                            int i28 = i5 + 1;
                                            path.rLineTo(fArr3[i27], fArr3[i28]);
                                            f32 += fArr3[i27];
                                            f15 = fArr3[i28];
                                        } else if (c8 == c5) {
                                            i5 = i8;
                                            int i29 = i5 + 0;
                                            f32 += fArr3[i29];
                                            int i30 = i5 + 1;
                                            f33 += fArr3[i30];
                                            if (i5 > 0) {
                                                path.rLineTo(fArr3[i29], fArr3[i30]);
                                            } else {
                                                path.rMoveTo(fArr3[i29], fArr3[i30]);
                                                f31 = f33;
                                                f30 = f32;
                                                f32 = f30;
                                                f33 = f31;
                                            }
                                        } else if (c8 != 's') {
                                            if (c8 == 't') {
                                                if (c7 == 'q' || c7 == 't' || c7 == 'Q' || c7 == 'T') {
                                                    f22 = f32 - f26;
                                                    f23 = f33 - f27;
                                                } else {
                                                    f23 = 0.0f;
                                                    f22 = 0.0f;
                                                }
                                                int i31 = i8 + 0;
                                                int i32 = i8 + 1;
                                                path.rQuadTo(f22, f23, fArr3[i31], fArr3[i32]);
                                                float f42 = f22 + f32;
                                                float f43 = f23 + f33;
                                                f32 += fArr3[i31];
                                                f33 += fArr3[i32];
                                                f27 = f43;
                                                f26 = f42;
                                            }
                                            i5 = i8;
                                        } else {
                                            if (c7 == 'c' || c7 == 's' || c7 == 'C' || c7 == 'S') {
                                                f20 = f33 - f27;
                                                f21 = f32 - f26;
                                            } else {
                                                f21 = 0.0f;
                                                f20 = 0.0f;
                                            }
                                            int i33 = i8 + 0;
                                            int i34 = i8 + 1;
                                            int i35 = i8 + 2;
                                            int i36 = i8 + 3;
                                            i5 = i8;
                                            f7 = f33;
                                            float f44 = f32;
                                            path.rCubicTo(f21, f20, fArr3[i33], fArr3[i34], fArr3[i35], fArr3[i36]);
                                            f8 = fArr3[i33] + f44;
                                            f9 = fArr3[i34] + f7;
                                            f10 = f44 + fArr3[i35];
                                            f11 = fArr3[i36];
                                        }
                                        f33 = f14 + f15;
                                    } else {
                                        i5 = i8;
                                        f7 = f33;
                                        float f45 = f32;
                                        int i37 = i5 + 0;
                                        int i38 = i5 + 1;
                                        int i39 = i5 + 2;
                                        int i40 = i5 + 3;
                                        path.rQuadTo(fArr3[i37], fArr3[i38], fArr3[i39], fArr3[i40]);
                                        f8 = fArr3[i37] + f45;
                                        f9 = fArr3[i38] + f7;
                                        float f46 = f45 + fArr3[i39];
                                        float f47 = fArr3[i40];
                                        f10 = f46;
                                        f11 = f47;
                                    }
                                    fArr = fArr3;
                                    c = c8;
                                    i6 = i7;
                                } else {
                                    i5 = i8;
                                    f7 = f33;
                                    float f48 = f32;
                                    int i41 = i5 + 2;
                                    int i42 = i5 + 3;
                                    int i43 = i5 + 4;
                                    int i44 = i5 + 5;
                                    path.rCubicTo(fArr3[i5 + 0], fArr3[i5 + 1], fArr3[i41], fArr3[i42], fArr3[i43], fArr3[i44]);
                                    f8 = fArr3[i41] + f48;
                                    f9 = fArr3[i42] + f7;
                                    f10 = f48 + fArr3[i43];
                                    f11 = fArr3[i44];
                                }
                                f12 = f7 + f11;
                                f26 = f8;
                                f27 = f9;
                                f13 = f10;
                                f32 = f13;
                                f33 = f12;
                                fArr = fArr3;
                                c = c8;
                                i6 = i7;
                            } else {
                                i5 = i8;
                                float f49 = f33;
                                float f50 = f32;
                                int i45 = i5 + 5;
                                int i46 = i5 + 6;
                                fArr = fArr3;
                                c = c8;
                                i6 = i7;
                                a(path, f50, f49, fArr3[i45] + f50, fArr3[i46] + f49, fArr3[i5 + 0], fArr3[i5 + 1], fArr3[i5 + 2], fArr3[i5 + 3] != 0.0f, fArr3[i5 + 4] != 0.0f);
                                f32 = f50 + fArr[i45];
                                f33 = f49 + fArr[i46];
                            }
                            i8 = i5 + i3;
                            c7 = c;
                            c8 = c7;
                            fArr3 = fArr;
                            i7 = i6;
                            c5 = 'm';
                        } else {
                            i5 = i8;
                            fArr = fArr3;
                            c = c8;
                            i6 = i7;
                            int i47 = i5 + 2;
                            int i48 = i5 + 3;
                            int i49 = i5 + 4;
                            int i50 = i5 + 5;
                            path.cubicTo(fArr[i5 + 0], fArr[i5 + 1], fArr[i47], fArr[i48], fArr[i49], fArr[i50]);
                            float f51 = fArr[i49];
                            float f52 = fArr[i50];
                            f5 = fArr[i47];
                            f32 = f51;
                            f33 = f52;
                            f6 = fArr[i48];
                        }
                        f26 = f5;
                        f27 = f6;
                        i8 = i5 + i3;
                        c7 = c;
                        c8 = c7;
                        fArr3 = fArr;
                        i7 = i6;
                        c5 = 'm';
                    } else {
                        i5 = i8;
                        fArr = fArr3;
                        c = c8;
                        i6 = i7;
                        int i51 = i5 + 5;
                        int i52 = i5 + 6;
                        a(path, f32, f33, fArr[i51], fArr[i52], fArr[i5 + 0], fArr[i5 + 1], fArr[i5 + 2], fArr[i5 + 3] != 0.0f, fArr[i5 + 4] != 0.0f);
                        f32 = fArr[i51];
                        f33 = fArr[i52];
                    }
                    f27 = f33;
                    f26 = f32;
                    i8 = i5 + i3;
                    c7 = c;
                    c8 = c7;
                    fArr3 = fArr;
                    i7 = i6;
                    c5 = 'm';
                }
                int i53 = i7;
                fArr2[0] = f32;
                fArr2[1] = f33;
                fArr2[2] = f26;
                fArr2[3] = f27;
                fArr2[4] = f30;
                fArr2[5] = f31;
                i7 = i53 + 1;
                c7 = aVarArr[i53].f4577a;
                c5 = 'm';
                c6 = 0;
                aVarArr2 = aVarArr;
            }
        }
    }

    public static boolean a(a[] aVarArr, a[] aVarArr2) {
        if (aVarArr == null || aVarArr2 == null || aVarArr.length != aVarArr2.length) {
            return false;
        }
        for (int i3 = 0; i3 < aVarArr.length; i3++) {
            if (aVarArr[i3].f4577a != aVarArr2[i3].f4577a || aVarArr[i3].f4578b.length != aVarArr2[i3].f4578b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i3, int i5) {
        if (i3 > i5) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i3 < 0 || i3 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i6 = i5 - i3;
        int iMin = Math.min(i6, length - i3);
        float[] fArr2 = new float[i6];
        System.arraycopy(fArr, i3, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        if (r13 == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098 A[Catch: NumberFormatException -> 0x00ba, LOOP:3: B:29:0x006d->B:49:0x0098, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00ba, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b2), top: B:71:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009d A[Catch: NumberFormatException -> 0x00ba, TryCatch #0 {NumberFormatException -> 0x00ba, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b2), top: B:71:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad A[Catch: NumberFormatException -> 0x00ba, TryCatch #0 {NumberFormatException -> 0x00ba, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b2), top: B:71:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0097 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a[] c(String str) {
        String strTrim;
        float[] fArrB;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i5 = 1;
        int i6 = 0;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char cCharAt = str.charAt(i5);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    }
                    i5++;
                }
                if (cCharAt == 'e' || cCharAt == 'E') {
                    i5++;
                } else {
                    strTrim = str.substring(i6, i5).trim();
                    if (strTrim.length() > 0) {
                        if (strTrim.charAt(i3) == 'z' || strTrim.charAt(i3) == 'Z') {
                            fArrB = new float[i3];
                        } else {
                            try {
                                float[] fArr = new float[strTrim.length()];
                                int length = strTrim.length();
                                int i7 = 1;
                                int i8 = 0;
                                while (i7 < length) {
                                    boolean z4 = false;
                                    boolean z5 = false;
                                    boolean z6 = false;
                                    boolean z7 = false;
                                    int i9 = i7;
                                    while (i9 < strTrim.length()) {
                                        char cCharAt2 = strTrim.charAt(i9);
                                        if (cCharAt2 != ' ') {
                                            if (cCharAt2 == 'E' || cCharAt2 == 'e') {
                                                z7 = true;
                                                if (z4) {
                                                    if (i7 < i9) {
                                                        fArr[i8] = Float.parseFloat(strTrim.substring(i7, i9));
                                                        i8++;
                                                    }
                                                    if (z5) {
                                                        i9++;
                                                    }
                                                    i7 = i9;
                                                    i3 = 0;
                                                } else {
                                                    i9++;
                                                }
                                            } else {
                                                switch (cCharAt2) {
                                                    case '-':
                                                        if (i9 != i7) {
                                                        }
                                                        break;
                                                    case '.':
                                                        if (!z6) {
                                                            z6 = true;
                                                        }
                                                        z5 = true;
                                                        break;
                                                }
                                                z7 = false;
                                                if (z4) {
                                                }
                                            }
                                        }
                                        z4 = true;
                                        z7 = false;
                                        if (z4) {
                                        }
                                    }
                                    if (i7 < i9) {
                                    }
                                    if (z5) {
                                    }
                                    i7 = i9;
                                    i3 = 0;
                                }
                                fArrB = b(fArr, i3, i8);
                                i3 = 0;
                            } catch (NumberFormatException e5) {
                                throw new RuntimeException(androidx.activity.result.a.j("error in parsing \"", strTrim, "\""), e5);
                            }
                        }
                        arrayList.add(new a(strTrim.charAt(i3), fArrB));
                    }
                    i6 = i5;
                    i5++;
                    i3 = 0;
                }
            }
            strTrim = str.substring(i6, i5).trim();
            if (strTrim.length() > 0) {
            }
            i6 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i6 == 1 && i6 < str.length()) {
            arrayList.add(new a(str.charAt(i6), new float[0]));
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    public static Path d(String str) {
        Path path = new Path();
        a[] aVarArrC = c(str);
        if (aVarArrC == null) {
            return null;
        }
        try {
            a.b(aVarArrC, path);
            return path;
        } catch (RuntimeException e5) {
            throw new RuntimeException(androidx.activity.result.a.i("Error in parsing ", str), e5);
        }
    }

    public static a[] e(a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        a[] aVarArr2 = new a[aVarArr.length];
        for (int i3 = 0; i3 < aVarArr.length; i3++) {
            aVarArr2[i3] = new a(aVarArr[i3]);
        }
        return aVarArr2;
    }
}
