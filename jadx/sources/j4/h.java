package j4;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class h implements Serializable, Comparable<h> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f3251f;
    public transient String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f3252h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f3250j = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f3249i = new h(new byte[0]);

    public static final class a {
        public a(v2.e eVar) {
        }

        public static h c(a aVar, byte[] bArr, int i3, int i5, int i6) {
            if ((i6 & 1) != 0) {
                i3 = 0;
            }
            if ((i6 & 2) != 0) {
                i5 = bArr.length;
            }
            v2.e.n(bArr.length, i3, i5);
            return new h(n3.d.k0(bArr, i3, i5 + i3));
        }

        public final h a(String str) {
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException(androidx.activity.result.a.i("Unexpected hex string: ", str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i3 = 0; i3 < length; i3++) {
                int i5 = i3 * 2;
                bArr[i3] = (byte) (v2.e.c(str.charAt(i5 + 1)) + (v2.e.c(str.charAt(i5)) << 4));
            }
            return new h(bArr);
        }

        public final h b(String str) {
            byte[] bytes = str.getBytes(w3.a.f4211a);
            s.d.y(bytes, "(this as java.lang.String).getBytes(charset)");
            h hVar = new h(bytes);
            hVar.g = str;
            return hVar;
        }
    }

    public h(byte[] bArr) {
        s.d.z(bArr, "data");
        this.f3252h = bArr;
    }

    public String a() {
        byte[] bArr = this.f3252h;
        byte[] bArr2 = j4.a.f3239a;
        byte[] bArr3 = j4.a.f3239a;
        s.d.z(bArr, "$this$encodeBase64");
        s.d.z(bArr3, "map");
        byte[] bArr4 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i3 = 0;
        int i5 = 0;
        while (i3 < length) {
            int i6 = i3 + 1;
            byte b5 = bArr[i3];
            int i7 = i6 + 1;
            byte b6 = bArr[i6];
            int i8 = i7 + 1;
            byte b7 = bArr[i7];
            int i9 = i5 + 1;
            bArr4[i5] = bArr3[(b5 & 255) >> 2];
            int i10 = i9 + 1;
            bArr4[i9] = bArr3[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            int i11 = i10 + 1;
            bArr4[i10] = bArr3[((b6 & 15) << 2) | ((b7 & 255) >> 6)];
            i5 = i11 + 1;
            bArr4[i11] = bArr3[b7 & 63];
            i3 = i8;
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b8 = bArr[i3];
            int i12 = i5 + 1;
            bArr4[i5] = bArr3[(b8 & 255) >> 2];
            int i13 = i12 + 1;
            bArr4[i12] = bArr3[(b8 & 3) << 4];
            byte b9 = (byte) 61;
            bArr4[i13] = b9;
            bArr4[i13 + 1] = b9;
        } else if (length2 == 2) {
            int i14 = i3 + 1;
            byte b10 = bArr[i3];
            byte b11 = bArr[i14];
            int i15 = i5 + 1;
            bArr4[i5] = bArr3[(b10 & 255) >> 2];
            int i16 = i15 + 1;
            bArr4[i15] = bArr3[((b10 & 3) << 4) | ((b11 & 255) >> 4)];
            bArr4[i16] = bArr3[(b11 & 15) << 2];
            bArr4[i16 + 1] = (byte) 61;
        }
        return new String(bArr4, w3.a.f4211a);
    }

    public h b(String str) {
        byte[] bArrDigest = MessageDigest.getInstance(str).digest(this.f3252h);
        s.d.y(bArrDigest, "MessageDigest.getInstance(algorithm).digest(data)");
        return new h(bArrDigest);
    }

    public int c() {
        return this.f3252h.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compareTo(h hVar) {
        h hVar2 = hVar;
        s.d.z(hVar2, "other");
        int iC = c();
        int iC2 = hVar2.c();
        int iMin = Math.min(iC, iC2);
        for (int i3 = 0; i3 < iMin; i3++) {
            int iF = f(i3) & 255;
            int iF2 = hVar2.f(i3) & 255;
            if (iF != iF2) {
                return iF < iF2 ? -1 : 1;
            }
        }
        if (iC == iC2) {
            return 0;
        }
        if (iC < iC2) {
        }
    }

    public String d() {
        byte[] bArr = this.f3252h;
        char[] cArr = new char[bArr.length * 2];
        int i3 = 0;
        for (byte b5 : bArr) {
            int i5 = i3 + 1;
            char[] cArr2 = v2.e.I;
            cArr[i3] = cArr2[(b5 >> 4) & 15];
            i3 = i5 + 1;
            cArr[i5] = cArr2[b5 & 15];
        }
        return new String(cArr);
    }

    public byte[] e() {
        return this.f3252h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            int iC = hVar.c();
            byte[] bArr = this.f3252h;
            if (iC == bArr.length && hVar.h(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte f(int i3) {
        return this.f3252h[i3];
    }

    public boolean g(int i3, h hVar, int i5, int i6) {
        return hVar.h(i5, this.f3252h, i3, i6);
    }

    public boolean h(int i3, byte[] bArr, int i5, int i6) {
        s.d.z(bArr, "other");
        if (i3 >= 0) {
            byte[] bArr2 = this.f3252h;
            if (i3 <= bArr2.length - i6 && i5 >= 0 && i5 <= bArr.length - i6 && v2.e.h(bArr2, i3, bArr, i5, i6)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i3 = this.f3251f;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = Arrays.hashCode(this.f3252h);
        this.f3251f = iHashCode;
        return iHashCode;
    }

    public h i() {
        byte b5;
        int i3 = 0;
        while (true) {
            byte[] bArr = this.f3252h;
            if (i3 >= bArr.length) {
                return this;
            }
            byte b6 = bArr[i3];
            byte b7 = (byte) 65;
            if (b6 >= b7 && b6 <= (b5 = (byte) 90)) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                s.d.y(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                bArrCopyOf[i3] = (byte) (b6 + 32);
                for (int i5 = i3 + 1; i5 < bArrCopyOf.length; i5++) {
                    byte b8 = bArrCopyOf[i5];
                    if (b8 >= b7 && b8 <= b5) {
                        bArrCopyOf[i5] = (byte) (b8 + 32);
                    }
                }
                return new h(bArrCopyOf);
            }
            i3++;
        }
    }

    public String j() {
        String str = this.g;
        if (str != null) {
            return str;
        }
        byte[] bArrE = e();
        s.d.z(bArrE, "$this$toUtf8String");
        String str2 = new String(bArrE, w3.a.f4211a);
        this.g = str2;
        return str2;
    }

    public void k(e eVar, int i3, int i5) {
        eVar.K(this.f3252h, i3, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        StringBuilder sbA;
        StringBuilder sbL;
        byte[] bArr = this.f3252h;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i3 = 0;
        int i5 = 0;
        int i6 = 0;
        loop0: while (true) {
            if (i3 >= length) {
                break;
            }
            byte b5 = bArr[i3];
            if (b5 >= 0) {
                int i7 = i5 + 1;
                if (i5 == 64) {
                    break;
                }
                if (b5 != 10 && b5 != 13) {
                    if ((b5 >= 0 && 31 >= b5) || (127 <= b5 && 159 >= b5)) {
                        break;
                    }
                } else {
                    if (b5 == 65533) {
                        break;
                    }
                    i6 += b5 < 65536 ? 1 : 2;
                    i3++;
                    while (true) {
                        i5 = i7;
                        if (i3 < length && bArr[i3] >= 0) {
                            int i8 = i3 + 1;
                            byte b6 = bArr[i3];
                            i7 = i5 + 1;
                            if (i5 == 64) {
                                break loop0;
                            }
                            if (b6 != 10 && b6 != 13) {
                                if ((b6 >= 0 && 31 >= b6) || (127 <= b6 && 159 >= b6)) {
                                    break loop0;
                                }
                            } else {
                                if (b6 == 65533) {
                                    break loop0;
                                }
                                i6 += b6 < 65536 ? 1 : 2;
                                i3 = i8;
                            }
                        } else {
                            break;
                        }
                    }
                }
            } else if ((b5 >> 5) == -2) {
                int i9 = i3 + 1;
                if (length > i9) {
                    byte b7 = bArr[i3];
                    byte b8 = bArr[i9];
                    if ((b8 & 192) == 128) {
                        int i10 = (b8 ^ 3968) ^ (b7 << 6);
                        if (i10 >= 128) {
                            int i11 = i5 + 1;
                            if (i5 == 64) {
                                break;
                            }
                            if (i10 != 10 && i10 != 13) {
                                if ((i10 >= 0 && 31 >= i10) || (127 <= i10 && 159 >= i10)) {
                                    break;
                                }
                            } else {
                                if (i10 == 65533) {
                                    break;
                                }
                                i6 += i10 < 65536 ? 1 : 2;
                                i3 += 2;
                                i5 = i11;
                            }
                        } else if (i5 != 64) {
                            break;
                        }
                    } else if (i5 != 64) {
                        break;
                    }
                } else if (i5 != 64) {
                    break;
                }
            } else if ((b5 >> 4) == -2) {
                int i12 = i3 + 2;
                if (length > i12) {
                    byte b9 = bArr[i3];
                    byte b10 = bArr[i3 + 1];
                    if ((b10 & 192) == 128) {
                        byte b11 = bArr[i12];
                        if ((b11 & 192) == 128) {
                            int i13 = ((b11 ^ (-123008)) ^ (b10 << 6)) ^ (b9 << 12);
                            if (i13 >= 2048) {
                                if (55296 > i13 || 57343 < i13) {
                                    int i14 = i5 + 1;
                                    if (i5 == 64) {
                                        break;
                                    }
                                    if (i13 != 10 && i13 != 13) {
                                        if ((i13 >= 0 && 31 >= i13) || (127 <= i13 && 159 >= i13)) {
                                            break;
                                        }
                                    } else {
                                        if (i13 == 65533) {
                                            break;
                                        }
                                        i6 += i13 < 65536 ? 1 : 2;
                                        i3 += 3;
                                        i5 = i14;
                                    }
                                } else if (i5 != 64) {
                                    break;
                                }
                            } else if (i5 != 64) {
                                break;
                            }
                        } else if (i5 != 64) {
                            break;
                        }
                    } else if (i5 != 64) {
                        break;
                    }
                } else if (i5 != 64) {
                    break;
                }
            } else if ((b5 >> 3) == -2) {
                int i15 = i3 + 3;
                if (length > i15) {
                    byte b12 = bArr[i3];
                    byte b13 = bArr[i3 + 1];
                    if ((b13 & 192) == 128) {
                        byte b14 = bArr[i3 + 2];
                        if ((b14 & 192) == 128) {
                            byte b15 = bArr[i15];
                            if ((b15 & 192) == 128) {
                                int i16 = (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12)) ^ (b12 << 18);
                                if (i16 <= 1114111) {
                                    if (55296 > i16 || 57343 < i16) {
                                        if (i16 >= 65536) {
                                            int i17 = i5 + 1;
                                            if (i5 == 64) {
                                                break;
                                            }
                                            if (i16 != 10 && i16 != 13) {
                                                if ((i16 >= 0 && 31 >= i16) || (127 <= i16 && 159 >= i16)) {
                                                    break;
                                                }
                                            } else {
                                                if (i16 == 65533) {
                                                    break;
                                                }
                                                i6 += i16 < 65536 ? 1 : 2;
                                                i3 += 4;
                                                i5 = i17;
                                            }
                                        } else if (i5 != 64) {
                                            break;
                                        }
                                    } else if (i5 != 64) {
                                        break;
                                    }
                                } else if (i5 != 64) {
                                    break;
                                }
                            } else if (i5 != 64) {
                                break;
                            }
                        } else if (i5 != 64) {
                            break;
                        }
                    } else if (i5 != 64) {
                        break;
                    }
                } else if (i5 != 64) {
                    break;
                }
            } else if (i5 != 64) {
                break;
            }
        }
        i6 = -1;
        if (i6 != -1) {
            String strJ = j();
            String strSubstring = strJ.substring(0, i6);
            s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String strR0 = w3.g.r0(w3.g.r0(w3.g.r0(strSubstring, "\\", "\\\\", false, 4), "\n", "\\n", false, 4), "\r", "\\r", false, 4);
            if (i6 >= strJ.length()) {
                sbA = p.g.a("[text=", strR0);
                sbA.append(']');
                return sbA.toString();
            }
            sbL = androidx.activity.result.a.l("[size=");
            sbL.append(this.f3252h.length);
            sbL.append(" text=");
            sbL.append(strR0);
            sbL.append("…]");
            return sbL.toString();
        }
        if (this.f3252h.length <= 64) {
            sbA = androidx.activity.result.a.l("[hex=");
            sbA.append(d());
            sbA.append(']');
            return sbA.toString();
        }
        sbL = androidx.activity.result.a.l("[size=");
        sbL.append(this.f3252h.length);
        sbL.append(" hex=");
        byte[] bArr2 = this.f3252h;
        if (64 <= bArr2.length) {
            sbL.append((64 == bArr2.length ? this : new h(n3.d.k0(bArr2, 0, 64))).d());
            sbL.append("…]");
            return sbL.toString();
        }
        StringBuilder sbL2 = androidx.activity.result.a.l("endIndex > length(");
        sbL2.append(this.f3252h.length);
        sbL2.append(')');
        throw new IllegalArgumentException(sbL2.toString().toString());
    }
}
