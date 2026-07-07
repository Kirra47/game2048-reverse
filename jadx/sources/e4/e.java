package e4;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f2683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f2684e = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j4.h f2681a = j4.h.f3250j.b("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2682b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] c = new String[64];

    static {
        String[] strArr = new String[256];
        for (int i3 = 0; i3 < 256; i3++) {
            String binaryString = Integer.toBinaryString(i3);
            s.d.y(binaryString, "Integer.toBinaryString(it)");
            String strReplace = y3.c.i("%8s", binaryString).replace(' ', '0');
            s.d.y(strReplace, "(this as java.lang.Strin…replace(oldChar, newChar)");
            strArr[i3] = strReplace;
        }
        f2683d = strArr;
        String[] strArr2 = c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i5 = 0; i5 < 1; i5++) {
            int i6 = iArr[i5];
            String[] strArr3 = c;
            strArr3[i6 | 8] = strArr3[i6] + ((Object) "|PADDED");
        }
        String[] strArr4 = c;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = iArr2[i7];
            for (int i9 = 0; i9 < 1; i9++) {
                int i10 = iArr[i9];
                String[] strArr5 = c;
                int i11 = i10 | i8;
                strArr5[i11] = strArr5[i10] + "|" + strArr5[i8];
                strArr5[i11 | 8] = strArr5[i10] + "|" + strArr5[i8] + "|PADDED";
            }
        }
        int length = c.length;
        for (int i12 = 0; i12 < length; i12++) {
            String[] strArr6 = c;
            if (strArr6[i12] == null) {
                strArr6[i12] = f2683d[i12];
            }
        }
    }

    public final String a(int i3) {
        String[] strArr = f2682b;
        return i3 < strArr.length ? strArr[i3] : y3.c.i("0x%02x", Integer.valueOf(i3));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(boolean z4, int i3, int i5, int i6, int i7) {
        String strR0;
        String str;
        String str2;
        String str3;
        String strA = a(i6);
        if (i7 == 0) {
            strR0 = "";
        } else if (i6 == 2 || i6 == 3) {
            strR0 = f2683d[i7];
        } else if (i6 == 4 || i6 == 6) {
            strR0 = i7 == 1 ? "ACK" : f2683d[i7];
        } else if (i6 != 7 && i6 != 8) {
            String[] strArr = c;
            if (i7 < strArr.length) {
                str = strArr[i7];
                s.d.x(str);
            } else {
                str = f2683d[i7];
            }
            if (i6 == 5 && (i7 & 4) != 0) {
                str2 = "HEADERS";
                str3 = "PUSH_PROMISE";
            } else if (i6 != 0 || (i7 & 32) == 0) {
                strR0 = str;
            } else {
                str2 = "PRIORITY";
                str3 = "COMPRESSED";
            }
            strR0 = w3.g.r0(str, str2, str3, false, 4);
        }
        return y3.c.i("%s 0x%08x %5d %-13s %s", z4 ? "<<" : ">>", Integer.valueOf(i3), Integer.valueOf(i5), strA, strR0);
    }
}
