package k4;

import j4.e;
import j4.p;
import j4.t;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3372a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(w3.a.f4225a);
        d.y(bytes, "(this as java.lang.String).getBytes(charset)");
        f3372a = bytes;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String a(e eVar, long j3) {
        String strF;
        d.z(eVar, "$this$readUtf8Line");
        long j5 = 1;
        if (j3 > 0) {
            long j6 = j3 - 1;
            if (eVar.z(j6) == ((byte) 13)) {
                strF = eVar.F(j6);
                j5 = 2;
            } else {
                strF = eVar.F(j3);
            }
        }
        eVar.a(j5);
        return strF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r19 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(e eVar, p pVar, boolean z4) {
        int i3;
        int i5;
        int i6;
        int i7;
        t tVar;
        d.z(eVar, "$this$selectPrefix");
        d.z(pVar, "options");
        t tVar2 = eVar.f3262f;
        if (tVar2 == null) {
            return z4 ? -2 : -1;
        }
        byte[] bArr = tVar2.f3286a;
        int i8 = tVar2.f3287b;
        int i9 = tVar2.c;
        int[] iArr = pVar.g;
        t tVar3 = tVar2;
        int i10 = 0;
        int i11 = -1;
        loop0: while (true) {
            int i12 = i10 + 1;
            int i13 = iArr[i10];
            int i14 = i12 + 1;
            int i15 = iArr[i12];
            if (i15 != -1) {
                i11 = i15;
            }
            if (tVar3 == null) {
                break;
            }
            if (i13 >= 0) {
                i3 = i8 + 1;
                int i16 = bArr[i8] & 255;
                int i17 = i14 + i13;
                while (i14 != i17) {
                    if (i16 == iArr[i14]) {
                        i5 = iArr[i14 + i13];
                        if (i3 == i9) {
                            tVar3 = tVar3.f3290f;
                            d.x(tVar3);
                            i3 = tVar3.f3287b;
                            bArr = tVar3.f3286a;
                            i9 = tVar3.c;
                            if (tVar3 == tVar2) {
                                tVar3 = null;
                            }
                        }
                    } else {
                        i14++;
                    }
                }
                return i11;
            }
            int i18 = (i13 * (-1)) + i14;
            while (true) {
                int i19 = i8 + 1;
                int i20 = i14 + 1;
                if ((bArr[i8] & 255) != iArr[i14]) {
                    return i11;
                }
                boolean z5 = i20 == i18;
                if (i19 == i9) {
                    d.x(tVar3);
                    t tVar4 = tVar3.f3290f;
                    d.x(tVar4);
                    i7 = tVar4.f3287b;
                    byte[] bArr2 = tVar4.f3286a;
                    i6 = tVar4.c;
                    if (tVar4 != tVar2) {
                        tVar = tVar4;
                        bArr = bArr2;
                    } else {
                        if (!z5) {
                            break loop0;
                        }
                        bArr = bArr2;
                        tVar = null;
                    }
                } else {
                    t tVar5 = tVar3;
                    i6 = i9;
                    i7 = i19;
                    tVar = tVar5;
                }
                if (z5) {
                    i5 = iArr[i20];
                    i3 = i7;
                    i9 = i6;
                    tVar3 = tVar;
                    break;
                }
                i8 = i7;
                i9 = i6;
                i14 = i20;
                tVar3 = tVar;
            }
            if (i5 >= 0) {
                return i5;
            }
            i10 = -i5;
            i8 = i3;
        }
    }
}
