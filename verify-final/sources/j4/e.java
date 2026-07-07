package j4;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class e implements g, f, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t f3262f;
    public long g;

    public long A(byte b5, long j3, long j5) {
        t tVar;
        long j6 = 0;
        if (!(0 <= j3 && j5 >= j3)) {
            StringBuilder sbL = androidx.activity.result.a.l("size=");
            sbL.append(this.g);
            sbL.append(" fromIndex=");
            sbL.append(j3);
            sbL.append(" toIndex=");
            sbL.append(j5);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        long j7 = this.g;
        if (j5 > j7) {
            j5 = j7;
        }
        if (j3 != j5 && (tVar = this.f3262f) != null) {
            if (j7 - j3 < j3) {
                while (j7 > j3) {
                    tVar = tVar.g;
                    s.d.x(tVar);
                    j7 -= (long) (tVar.c - tVar.f3287b);
                }
                while (j7 < j5) {
                    byte[] bArr = tVar.f3286a;
                    int iMin = (int) Math.min(tVar.c, (((long) tVar.f3287b) + j5) - j7);
                    for (int i3 = (int) ((((long) tVar.f3287b) + j3) - j7); i3 < iMin; i3++) {
                        if (bArr[i3] == b5) {
                            return ((long) (i3 - tVar.f3287b)) + j7;
                        }
                    }
                    j7 += (long) (tVar.c - tVar.f3287b);
                    tVar = tVar.f3290f;
                    s.d.x(tVar);
                    j3 = j7;
                }
            } else {
                while (true) {
                    long j8 = ((long) (tVar.c - tVar.f3287b)) + j6;
                    if (j8 > j3) {
                        break;
                    }
                    tVar = tVar.f3290f;
                    s.d.x(tVar);
                    j6 = j8;
                }
                while (j6 < j5) {
                    byte[] bArr2 = tVar.f3286a;
                    int iMin2 = (int) Math.min(tVar.c, (((long) tVar.f3287b) + j5) - j6);
                    for (int i5 = (int) ((((long) tVar.f3287b) + j3) - j6); i5 < iMin2; i5++) {
                        if (bArr2[i5] == b5) {
                            return ((long) (i5 - tVar.f3287b)) + j6;
                        }
                    }
                    j6 += (long) (tVar.c - tVar.f3287b);
                    tVar = tVar.f3290f;
                    s.d.x(tVar);
                    j3 = j6;
                }
            }
        }
        return -1L;
    }

    public h B() {
        return f(this.g);
    }

    public short C() {
        int i3 = i() & 65535;
        return (short) (((i3 & 255) << 8) | ((65280 & i3) >>> 8));
    }

    public String D(long j3, Charset charset) throws EOFException {
        s.d.z(charset, "charset");
        if (!(j3 >= 0 && j3 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount: ", j3).toString());
        }
        if (this.g < j3) {
            throw new EOFException();
        }
        if (j3 == 0) {
            return "";
        }
        t tVar = this.f3262f;
        s.d.x(tVar);
        int i3 = tVar.f3287b;
        if (((long) i3) + j3 > tVar.c) {
            return new String(t(j3), charset);
        }
        int i5 = (int) j3;
        String str = new String(tVar.f3286a, i3, i5, charset);
        int i6 = tVar.f3287b + i5;
        tVar.f3287b = i6;
        this.g -= j3;
        if (i6 == tVar.c) {
            this.f3262f = tVar.a();
            u.b(tVar);
        }
        return str;
    }

    public String E() {
        return D(this.g, w3.a.f4225a);
    }

    public String F(long j3) {
        return D(j3, w3.a.f4225a);
    }

    public final h G(int i3) {
        if (i3 == 0) {
            return h.f3263i;
        }
        v2.e.n(this.g, 0L, i3);
        t tVar = this.f3262f;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i6 < i3) {
            s.d.x(tVar);
            int i8 = tVar.c;
            int i9 = tVar.f3287b;
            if (i8 == i9) {
                throw new AssertionError("s.limit == s.pos");
            }
            i6 += i8 - i9;
            i7++;
            tVar = tVar.f3290f;
        }
        byte[][] bArr = new byte[i7][];
        int[] iArr = new int[i7 * 2];
        t tVar2 = this.f3262f;
        int i10 = 0;
        while (i5 < i3) {
            s.d.x(tVar2);
            bArr[i10] = tVar2.f3286a;
            i5 += tVar2.c - tVar2.f3287b;
            iArr[i10] = Math.min(i5, i3);
            iArr[i10 + i7] = tVar2.f3287b;
            tVar2.f3288d = true;
            i10++;
            tVar2 = tVar2.f3290f;
        }
        return new v(bArr, iArr);
    }

    public final t H(int i3) {
        if (!(i3 >= 1 && i3 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        t tVar = this.f3262f;
        if (tVar == null) {
            t tVarC = u.c();
            this.f3262f = tVarC;
            tVarC.g = tVarC;
            tVarC.f3290f = tVarC;
            return tVarC;
        }
        s.d.x(tVar);
        t tVar2 = tVar.g;
        s.d.x(tVar2);
        if (tVar2.c + i3 <= 8192 && tVar2.f3289e) {
            return tVar2;
        }
        t tVarC2 = u.c();
        tVar2.b(tVarC2);
        return tVarC2;
    }

    public e I(h hVar) {
        s.d.z(hVar, "byteString");
        hVar.k(this, 0, hVar.c());
        return this;
    }

    public e J(byte[] bArr) {
        s.d.z(bArr, "source");
        K(bArr, 0, bArr.length);
        return this;
    }

    public e K(byte[] bArr, int i3, int i5) {
        s.d.z(bArr, "source");
        long j3 = i5;
        v2.e.n(bArr.length, i3, j3);
        int i6 = i5 + i3;
        while (i3 < i6) {
            t tVarH = H(1);
            int iMin = Math.min(i6 - i3, 8192 - tVarH.c);
            int i7 = i3 + iMin;
            n3.d.i0(bArr, tVarH.f3286a, tVarH.c, i3, i7);
            tVarH.c += iMin;
            i3 = i7;
        }
        this.g += j3;
        return this;
    }

    public long L(y yVar) {
        s.d.z(yVar, "source");
        long j3 = 0;
        while (true) {
            long jG = yVar.g(this, 8192);
            if (jG == -1) {
                return j3;
            }
            j3 += jG;
        }
    }

    public e M(int i3) {
        t tVarH = H(1);
        byte[] bArr = tVarH.f3286a;
        int i5 = tVarH.c;
        tVarH.c = i5 + 1;
        bArr[i5] = (byte) i3;
        this.g++;
        return this;
    }

    @Override // j4.f
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public e e(long j3) {
        if (j3 == 0) {
            M(48);
        } else {
            long j5 = (j3 >>> 1) | j3;
            long j6 = j5 | (j5 >>> 2);
            long j7 = j6 | (j6 >>> 4);
            long j8 = j7 | (j7 >>> 8);
            long j9 = j8 | (j8 >>> 16);
            long j10 = j9 | (j9 >>> 32);
            long j11 = j10 - ((j10 >>> 1) & 6148914691236517205L);
            long j12 = ((j11 >>> 2) & 3689348814741910323L) + (j11 & 3689348814741910323L);
            long j13 = ((j12 >>> 4) + j12) & 1085102592571150095L;
            long j14 = j13 + (j13 >>> 8);
            long j15 = j14 + (j14 >>> 16);
            int i3 = (int) ((((j15 & 63) + ((j15 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
            t tVarH = H(i3);
            byte[] bArr = tVarH.f3286a;
            int i5 = tVarH.c;
            for (int i6 = (i5 + i3) - 1; i6 >= i5; i6--) {
                bArr[i6] = k4.a.f3372a[(int) (15 & j3)];
                j3 >>>= 4;
            }
            tVarH.c += i3;
            this.g += (long) i3;
        }
        return this;
    }

    public e O(int i3) {
        t tVarH = H(4);
        byte[] bArr = tVarH.f3286a;
        int i5 = tVarH.c;
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((i3 >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((i3 >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((i3 >>> 8) & 255);
        bArr[i8] = (byte) (i3 & 255);
        tVarH.c = i8 + 1;
        this.g += 4;
        return this;
    }

    public e P(int i3) {
        t tVarH = H(2);
        byte[] bArr = tVarH.f3286a;
        int i5 = tVarH.c;
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((i3 >>> 8) & 255);
        bArr[i6] = (byte) (i3 & 255);
        tVarH.c = i6 + 1;
        this.g += 2;
        return this;
    }

    public e Q(String str) {
        s.d.z(str, "string");
        R(str, 0, str.length());
        return this;
    }

    public e R(String str, int i3, int i5) {
        char cCharAt;
        long j3;
        long j5;
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.f("beginIndex < 0: ", i3).toString());
        }
        if (!(i5 >= i3)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i5 + " < " + i3).toString());
        }
        if (!(i5 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i5 + " > " + str.length()).toString());
        }
        while (i3 < i5) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 128) {
                t tVarH = H(1);
                byte[] bArr = tVarH.f3286a;
                int i6 = tVarH.c - i3;
                int iMin = Math.min(i5, 8192 - i6);
                int i7 = i3 + 1;
                bArr[i3 + i6] = (byte) cCharAt2;
                while (true) {
                    i3 = i7;
                    if (i3 >= iMin || (cCharAt = str.charAt(i3)) >= 128) {
                        break;
                    }
                    i7 = i3 + 1;
                    bArr[i3 + i6] = (byte) cCharAt;
                }
                int i8 = tVarH.c;
                int i9 = (i6 + i3) - i8;
                tVarH.c = i8 + i9;
                this.g += (long) i9;
            } else {
                if (cCharAt2 < 2048) {
                    t tVarH2 = H(2);
                    byte[] bArr2 = tVarH2.f3286a;
                    int i10 = tVarH2.c;
                    bArr2[i10] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i10 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    tVarH2.c = i10 + 2;
                    j3 = this.g;
                    j5 = 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    t tVarH3 = H(3);
                    byte[] bArr3 = tVarH3.f3286a;
                    int i11 = tVarH3.c;
                    bArr3[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i11 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    tVarH3.c = i11 + 3;
                    j3 = this.g;
                    j5 = 3;
                } else {
                    int i12 = i3 + 1;
                    char cCharAt3 = i12 < i5 ? str.charAt(i12) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        M(63);
                        i3 = i12;
                    } else {
                        int i13 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        t tVarH4 = H(4);
                        byte[] bArr4 = tVarH4.f3286a;
                        int i14 = tVarH4.c;
                        bArr4[i14] = (byte) ((i13 >> 18) | 240);
                        bArr4[i14 + 1] = (byte) (((i13 >> 12) & 63) | 128);
                        bArr4[i14 + 2] = (byte) (((i13 >> 6) & 63) | 128);
                        bArr4[i14 + 3] = (byte) ((i13 & 63) | 128);
                        tVarH4.c = i14 + 4;
                        this.g += 4;
                        i3 += 2;
                    }
                }
                this.g = j3 + j5;
                i3++;
            }
        }
        return this;
    }

    public e S(int i3) {
        String str;
        long j3;
        long j5;
        if (i3 < 128) {
            M(i3);
        } else {
            if (i3 < 2048) {
                t tVarH = H(2);
                byte[] bArr = tVarH.f3286a;
                int i5 = tVarH.c;
                bArr[i5] = (byte) ((i3 >> 6) | 192);
                bArr[i5 + 1] = (byte) ((i3 & 63) | 128);
                tVarH.c = i5 + 2;
                j3 = this.g;
                j5 = 2;
            } else if (55296 <= i3 && 57343 >= i3) {
                M(63);
            } else if (i3 < 65536) {
                t tVarH2 = H(3);
                byte[] bArr2 = tVarH2.f3286a;
                int i6 = tVarH2.c;
                bArr2[i6] = (byte) ((i3 >> 12) | 224);
                bArr2[i6 + 1] = (byte) (((i3 >> 6) & 63) | 128);
                bArr2[i6 + 2] = (byte) ((i3 & 63) | 128);
                tVarH2.c = i6 + 3;
                j3 = this.g;
                j5 = 3;
            } else {
                if (i3 > 1114111) {
                    StringBuilder sbL = androidx.activity.result.a.l("Unexpected code point: 0x");
                    if (i3 != 0) {
                        char[] cArr = v2.e.I;
                        int i7 = 0;
                        char[] cArr2 = {cArr[(i3 >> 28) & 15], cArr[(i3 >> 24) & 15], cArr[(i3 >> 20) & 15], cArr[(i3 >> 16) & 15], cArr[(i3 >> 12) & 15], cArr[(i3 >> 8) & 15], cArr[(i3 >> 4) & 15], cArr[i3 & 15]};
                        while (i7 < 8 && cArr2[i7] == '0') {
                            i7++;
                        }
                        str = new String(cArr2, i7, 8 - i7);
                    } else {
                        str = "0";
                    }
                    sbL.append(str);
                    throw new IllegalArgumentException(sbL.toString());
                }
                t tVarH3 = H(4);
                byte[] bArr3 = tVarH3.f3286a;
                int i8 = tVarH3.c;
                bArr3[i8] = (byte) ((i3 >> 18) | 240);
                bArr3[i8 + 1] = (byte) (((i3 >> 12) & 63) | 128);
                bArr3[i8 + 2] = (byte) (((i3 >> 6) & 63) | 128);
                bArr3[i8 + 3] = (byte) ((i3 & 63) | 128);
                tVarH3.c = i8 + 4;
                j3 = this.g;
                j5 = 4;
            }
            this.g = j3 + j5;
        }
        return this;
    }

    @Override // j4.g
    public void a(long j3) {
        while (j3 > 0) {
            t tVar = this.f3262f;
            if (tVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j3, tVar.c - tVar.f3287b);
            long j5 = iMin;
            this.g -= j5;
            j3 -= j5;
            int i3 = tVar.f3287b + iMin;
            tVar.f3287b = i3;
            if (i3 == tVar.c) {
                this.f3262f = tVar.a();
                u.b(tVar);
            }
        }
    }

    @Override // j4.g, j4.f
    public e b() {
        return this;
    }

    @Override // j4.y
    public z c() {
        return z.f3295d;
    }

    public Object clone() {
        e eVar = new e();
        if (this.g != 0) {
            t tVar = this.f3262f;
            s.d.x(tVar);
            t tVarC = tVar.c();
            eVar.f3262f = tVarC;
            tVarC.g = tVarC;
            tVarC.f3290f = tVarC;
            for (t tVar2 = tVar.f3290f; tVar2 != tVar; tVar2 = tVar2.f3290f) {
                t tVar3 = tVarC.g;
                s.d.x(tVar3);
                s.d.x(tVar2);
                tVar3.b(tVar2.c());
            }
            eVar.g = this.g;
        }
        return eVar;
    }

    @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // j4.f
    public /* bridge */ /* synthetic */ f d(byte[] bArr) {
        J(bArr);
        return this;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            long j3 = this.g;
            e eVar = (e) obj;
            if (j3 != eVar.g) {
                return false;
            }
            if (j3 != 0) {
                t tVar = this.f3262f;
                s.d.x(tVar);
                t tVar2 = eVar.f3262f;
                s.d.x(tVar2);
                int i3 = tVar.f3287b;
                int i5 = tVar2.f3287b;
                long j5 = 0;
                while (j5 < this.g) {
                    long jMin = Math.min(tVar.c - i3, tVar2.c - i5);
                    long j6 = 0;
                    while (j6 < jMin) {
                        int i6 = i3 + 1;
                        int i7 = i5 + 1;
                        if (tVar.f3286a[i3] != tVar2.f3286a[i5]) {
                            return false;
                        }
                        j6++;
                        i3 = i6;
                        i5 = i7;
                    }
                    if (i3 == tVar.c) {
                        tVar = tVar.f3290f;
                        s.d.x(tVar);
                        i3 = tVar.f3287b;
                    }
                    if (i5 == tVar2.c) {
                        tVar2 = tVar2.f3290f;
                        s.d.x(tVar2);
                        i5 = tVar2.f3287b;
                    }
                    j5 += jMin;
                }
            }
        }
        return true;
    }

    @Override // j4.g
    public h f(long j3) throws EOFException {
        if (!(j3 >= 0 && j3 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount: ", j3).toString());
        }
        if (this.g < j3) {
            throw new EOFException();
        }
        if (j3 < 4096) {
            return new h(t(j3));
        }
        h hVarG = G((int) j3);
        a(j3);
        return hVarG;
    }

    @Override // j4.f, j4.w, java.io.Flushable
    public void flush() {
    }

    @Override // j4.y
    public long g(e eVar, long j3) {
        s.d.z(eVar, "sink");
        if (!(j3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
        }
        long j5 = this.g;
        if (j5 == 0) {
            return -1L;
        }
        if (j3 > j5) {
            j3 = j5;
        }
        eVar.w(this, j3);
        return j3;
    }

    @Override // j4.g
    public String h(long j3) throws EOFException {
        if (!(j3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("limit < 0: ", j3).toString());
        }
        long j5 = j3 != Long.MAX_VALUE ? j3 + 1 : Long.MAX_VALUE;
        byte b5 = (byte) 10;
        long jA = A(b5, 0L, j5);
        if (jA != -1) {
            return k4.a.a(this, jA);
        }
        if (j5 < this.g && z(j5 - 1) == ((byte) 13) && z(j5) == b5) {
            return k4.a.a(this, j5);
        }
        e eVar = new e();
        y(eVar, 0L, Math.min(32, this.g));
        StringBuilder sbL = androidx.activity.result.a.l("\\n not found: limit=");
        sbL.append(Math.min(this.g, j3));
        sbL.append(" content=");
        sbL.append(eVar.B().d());
        sbL.append((char) 8230);
        throw new EOFException(sbL.toString());
    }

    public int hashCode() {
        t tVar = this.f3262f;
        if (tVar == null) {
            return 0;
        }
        int i3 = 1;
        do {
            int i5 = tVar.c;
            for (int i6 = tVar.f3287b; i6 < i5; i6++) {
                i3 = (i3 * 31) + tVar.f3286a[i6];
            }
            tVar = tVar.f3290f;
            s.d.x(tVar);
        } while (tVar != this.f3262f);
        return i3;
    }

    @Override // j4.g
    public short i() throws EOFException {
        if (this.g < 2) {
            throw new EOFException();
        }
        t tVar = this.f3262f;
        s.d.x(tVar);
        int i3 = tVar.f3287b;
        int i5 = tVar.c;
        if (i5 - i3 < 2) {
            return (short) (((x() & 255) << 8) | (x() & 255));
        }
        byte[] bArr = tVar.f3286a;
        int i6 = i3 + 1;
        int i7 = i6 + 1;
        int i8 = ((bArr[i3] & 255) << 8) | (bArr[i6] & 255);
        this.g -= 2;
        if (i7 == i5) {
            this.f3262f = tVar.a();
            u.b(tVar);
        } else {
            tVar.f3287b = i7;
        }
        return (short) i8;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // j4.f
    public /* bridge */ /* synthetic */ f j(int i3) {
        P(i3);
        return this;
    }

    @Override // j4.g
    public int k() throws EOFException {
        if (this.g < 4) {
            throw new EOFException();
        }
        t tVar = this.f3262f;
        s.d.x(tVar);
        int i3 = tVar.f3287b;
        int i5 = tVar.c;
        if (i5 - i3 < 4) {
            return ((x() & 255) << 24) | ((x() & 255) << 16) | ((x() & 255) << 8) | (x() & 255);
        }
        byte[] bArr = tVar.f3286a;
        int i6 = i3 + 1;
        int i7 = i6 + 1;
        int i8 = ((bArr[i3] & 255) << 24) | ((bArr[i6] & 255) << 16);
        int i9 = i7 + 1;
        int i10 = i8 | ((bArr[i7] & 255) << 8);
        int i11 = i9 + 1;
        int i12 = i10 | (bArr[i9] & 255);
        this.g -= 4;
        if (i11 == i5) {
            this.f3262f = tVar.a();
            u.b(tVar);
        } else {
            tVar.f3287b = i11;
        }
        return i12;
    }

    @Override // j4.f
    public /* bridge */ /* synthetic */ f l(int i3) {
        O(i3);
        return this;
    }

    @Override // j4.g
    public int m(p pVar) {
        s.d.z(pVar, "options");
        int iB = k4.a.b(this, pVar, false);
        if (iB == -1) {
            return -1;
        }
        a(pVar.f3280f[iB].c());
        return iB;
    }

    @Override // j4.f
    public /* bridge */ /* synthetic */ f n(h hVar) {
        I(hVar);
        return this;
    }

    @Override // j4.g
    public String o() {
        return h(Long.MAX_VALUE);
    }

    @Override // j4.g
    public void p(long j3) throws EOFException {
        if (this.g < j3) {
            throw new EOFException();
        }
    }

    @Override // j4.f
    public /* bridge */ /* synthetic */ f q(String str) {
        Q(str);
        return this;
    }

    @Override // j4.g
    public boolean r() {
        return this.g == 0;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        s.d.z(byteBuffer, "sink");
        t tVar = this.f3262f;
        if (tVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), tVar.c - tVar.f3287b);
        byteBuffer.put(tVar.f3286a, tVar.f3287b, iMin);
        int i3 = tVar.f3287b + iMin;
        tVar.f3287b = i3;
        this.g -= (long) iMin;
        if (i3 == tVar.c) {
            this.f3262f = tVar.a();
            u.b(tVar);
        }
        return iMin;
    }

    @Override // j4.f
    public /* bridge */ /* synthetic */ f s(int i3) {
        M(i3);
        return this;
    }

    @Override // j4.g
    public byte[] t(long j3) throws EOFException {
        int iMin;
        int i3 = 0;
        if (!(j3 >= 0 && j3 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount: ", j3).toString());
        }
        if (this.g < j3) {
            throw new EOFException();
        }
        int i5 = (int) j3;
        byte[] bArr = new byte[i5];
        while (i3 < i5) {
            int i6 = i5 - i3;
            v2.e.n(i5, i3, i6);
            t tVar = this.f3262f;
            if (tVar != null) {
                iMin = Math.min(i6, tVar.c - tVar.f3287b);
                byte[] bArr2 = tVar.f3286a;
                int i7 = tVar.f3287b;
                n3.d.i0(bArr2, bArr, i3, i7, i7 + iMin);
                int i8 = tVar.f3287b + iMin;
                tVar.f3287b = i8;
                this.g -= (long) iMin;
                if (i8 == tVar.c) {
                    this.f3262f = tVar.a();
                    u.b(tVar);
                }
            } else {
                iMin = -1;
            }
            if (iMin == -1) {
                throw new EOFException();
            }
            i3 += iMin;
        }
        return bArr;
    }

    public String toString() {
        long j3 = this.g;
        if (j3 <= ((long) Integer.MAX_VALUE)) {
            return G((int) j3).toString();
        }
        StringBuilder sbL = androidx.activity.result.a.l("size > Int.MAX_VALUE: ");
        sbL.append(this.g);
        throw new IllegalStateException(sbL.toString().toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba A[EDGE_INSN: B:44:0x00ba->B:38:0x00ba BREAK  A[LOOP:0: B:5:0x000e->B:46:?], SYNTHETIC] */
    @Override // j4.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long u() throws EOFException {
        int i3;
        if (this.g == 0) {
            throw new EOFException();
        }
        int i5 = 0;
        boolean z4 = false;
        long j3 = 0;
        do {
            t tVar = this.f3262f;
            s.d.x(tVar);
            byte[] bArr = tVar.f3286a;
            int i6 = tVar.f3287b;
            int i7 = tVar.c;
            while (i6 < i7) {
                byte b5 = bArr[i6];
                byte b6 = (byte) 48;
                if (b5 < b6 || b5 > ((byte) 57)) {
                    byte b7 = (byte) 97;
                    if ((b5 >= b7 && b5 <= ((byte) 102)) || (b5 >= (b7 = (byte) 65) && b5 <= ((byte) 70))) {
                        i3 = (b5 - b7) + 10;
                    } else {
                        if (i5 == 0) {
                            StringBuilder sbL = androidx.activity.result.a.l("Expected leading [0-9a-fA-F] character but was 0x");
                            char[] cArr = v2.e.I;
                            sbL.append(new String(new char[]{cArr[(b5 >> 4) & 15], cArr[b5 & 15]}));
                            throw new NumberFormatException(sbL.toString());
                        }
                        z4 = true;
                        if (i6 != i7) {
                            this.f3262f = tVar.a();
                            u.b(tVar);
                        } else {
                            tVar.f3287b = i6;
                        }
                        if (!z4) {
                            break;
                        }
                    }
                } else {
                    i3 = b5 - b6;
                }
                if (((-1152921504606846976L) & j3) != 0) {
                    e eVarE = new e().e(j3);
                    eVarE.M(b5);
                    StringBuilder sbL2 = androidx.activity.result.a.l("Number too large: ");
                    sbL2.append(eVarE.E());
                    throw new NumberFormatException(sbL2.toString());
                }
                j3 = (j3 << 4) | ((long) i3);
                i6++;
                i5++;
            }
            if (i6 != i7) {
            }
            if (!z4) {
            }
        } while (this.f3262f != null);
        this.g -= (long) i5;
        return j3;
    }

    @Override // j4.g
    public String v(Charset charset) {
        return D(this.g, charset);
    }

    @Override // j4.w
    public void w(e eVar, long j3) {
        int i3;
        t tVar;
        t tVarC;
        s.d.z(eVar, "source");
        if (!(eVar != this)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        v2.e.n(eVar.g, 0L, j3);
        while (j3 > 0) {
            t tVar2 = eVar.f3262f;
            s.d.x(tVar2);
            int i5 = tVar2.c;
            s.d.x(eVar.f3262f);
            if (j3 < i5 - r3.f3287b) {
                t tVar3 = this.f3262f;
                if (tVar3 != null) {
                    s.d.x(tVar3);
                    tVar = tVar3.g;
                } else {
                    tVar = null;
                }
                if (tVar != null && tVar.f3289e) {
                    if ((((long) tVar.c) + j3) - ((long) (tVar.f3288d ? 0 : tVar.f3287b)) <= 8192) {
                        t tVar4 = eVar.f3262f;
                        s.d.x(tVar4);
                        tVar4.d(tVar, (int) j3);
                        eVar.g -= j3;
                        this.g += j3;
                        return;
                    }
                }
                t tVar5 = eVar.f3262f;
                s.d.x(tVar5);
                int i6 = (int) j3;
                if (!(i6 > 0 && i6 <= tVar5.c - tVar5.f3287b)) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i6 >= 1024) {
                    tVarC = tVar5.c();
                } else {
                    tVarC = u.c();
                    byte[] bArr = tVar5.f3286a;
                    byte[] bArr2 = tVarC.f3286a;
                    int i7 = tVar5.f3287b;
                    n3.d.j0(bArr, bArr2, 0, i7, i7 + i6, 2);
                }
                tVarC.c = tVarC.f3287b + i6;
                tVar5.f3287b += i6;
                t tVar6 = tVar5.g;
                s.d.x(tVar6);
                tVar6.b(tVarC);
                eVar.f3262f = tVarC;
            }
            t tVar7 = eVar.f3262f;
            s.d.x(tVar7);
            long j5 = tVar7.c - tVar7.f3287b;
            eVar.f3262f = tVar7.a();
            t tVar8 = this.f3262f;
            if (tVar8 == null) {
                this.f3262f = tVar7;
                tVar7.g = tVar7;
                tVar7.f3290f = tVar7;
            } else {
                s.d.x(tVar8);
                t tVar9 = tVar8.g;
                s.d.x(tVar9);
                tVar9.b(tVar7);
                t tVar10 = tVar7.g;
                if (!(tVar10 != tVar7)) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                s.d.x(tVar10);
                if (tVar10.f3289e) {
                    int i8 = tVar7.c - tVar7.f3287b;
                    t tVar11 = tVar7.g;
                    s.d.x(tVar11);
                    int i9 = 8192 - tVar11.c;
                    t tVar12 = tVar7.g;
                    s.d.x(tVar12);
                    if (tVar12.f3288d) {
                        i3 = 0;
                    } else {
                        t tVar13 = tVar7.g;
                        s.d.x(tVar13);
                        i3 = tVar13.f3287b;
                    }
                    if (i8 <= i9 + i3) {
                        t tVar14 = tVar7.g;
                        s.d.x(tVar14);
                        tVar7.d(tVar14, i8);
                        tVar7.a();
                        u.b(tVar7);
                    }
                }
            }
            eVar.g -= j5;
            this.g += j5;
            j3 -= j5;
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        s.d.z(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i3 = iRemaining;
        while (i3 > 0) {
            t tVarH = H(1);
            int iMin = Math.min(i3, 8192 - tVarH.c);
            byteBuffer.get(tVarH.f3286a, tVarH.c, iMin);
            i3 -= iMin;
            tVarH.c += iMin;
        }
        this.g += (long) iRemaining;
        return iRemaining;
    }

    @Override // j4.g
    public byte x() throws EOFException {
        if (this.g == 0) {
            throw new EOFException();
        }
        t tVar = this.f3262f;
        s.d.x(tVar);
        int i3 = tVar.f3287b;
        int i5 = tVar.c;
        int i6 = i3 + 1;
        byte b5 = tVar.f3286a[i3];
        this.g--;
        if (i6 == i5) {
            this.f3262f = tVar.a();
            u.b(tVar);
        } else {
            tVar.f3287b = i6;
        }
        return b5;
    }

    public final e y(e eVar, long j3, long j5) {
        s.d.z(eVar, "out");
        v2.e.n(this.g, j3, j5);
        if (j5 != 0) {
            eVar.g += j5;
            t tVar = this.f3262f;
            while (true) {
                s.d.x(tVar);
                int i3 = tVar.c;
                int i5 = tVar.f3287b;
                if (j3 < i3 - i5) {
                    break;
                }
                j3 -= (long) (i3 - i5);
                tVar = tVar.f3290f;
            }
            while (j5 > 0) {
                s.d.x(tVar);
                t tVarC = tVar.c();
                int i6 = tVarC.f3287b + ((int) j3);
                tVarC.f3287b = i6;
                tVarC.c = Math.min(i6 + ((int) j5), tVarC.c);
                t tVar2 = eVar.f3262f;
                if (tVar2 == null) {
                    tVarC.g = tVarC;
                    tVarC.f3290f = tVarC;
                    eVar.f3262f = tVarC;
                } else {
                    s.d.x(tVar2);
                    t tVar3 = tVar2.g;
                    s.d.x(tVar3);
                    tVar3.b(tVarC);
                }
                j5 -= (long) (tVarC.c - tVarC.f3287b);
                tVar = tVar.f3290f;
                j3 = 0;
            }
        }
        return this;
    }

    public final byte z(long j3) {
        v2.e.n(this.g, j3, 1L);
        t tVar = this.f3262f;
        if (tVar == null) {
            s.d.x(null);
            throw null;
        }
        long j5 = this.g;
        if (j5 - j3 < j3) {
            while (j5 > j3) {
                tVar = tVar.g;
                s.d.x(tVar);
                j5 -= (long) (tVar.c - tVar.f3287b);
            }
            return tVar.f3286a[(int) ((((long) tVar.f3287b) + j3) - j5)];
        }
        long j6 = 0;
        while (true) {
            int i3 = tVar.c;
            int i5 = tVar.f3287b;
            long j7 = ((long) (i3 - i5)) + j6;
            if (j7 > j3) {
                return tVar.f3286a[(int) ((((long) i5) + j3) - j6)];
            }
            tVar = tVar.f3290f;
            s.d.x(tVar);
            j6 = j7;
        }
    }
}
