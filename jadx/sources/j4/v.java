package j4;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class v extends h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final transient byte[][] f3280k;
    public final transient int[] l;

    public v(byte[][] bArr, int[] iArr) {
        super(h.f3249i.f3252h);
        this.f3280k = bArr;
        this.l = iArr;
    }

    @Override // j4.h
    public String a() {
        return m().a();
    }

    @Override // j4.h
    public h b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = this.f3280k.length;
        int i3 = 0;
        int i5 = 0;
        while (i3 < length) {
            int[] iArr = this.l;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            messageDigest.update(this.f3280k[i3], i6, i7 - i5);
            i3++;
            i5 = i7;
        }
        byte[] bArrDigest = messageDigest.digest();
        s.d.y(bArrDigest, "digest.digest()");
        return new h(bArrDigest);
    }

    @Override // j4.h
    public int c() {
        return this.l[this.f3280k.length - 1];
    }

    @Override // j4.h
    public String d() {
        return m().d();
    }

    @Override // j4.h
    public byte[] e() {
        return l();
    }

    @Override // j4.h
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.c() == c() && g(0, hVar, 0, c())) {
                return true;
            }
        }
        return false;
    }

    @Override // j4.h
    public byte f(int i3) {
        v2.e.n(this.l[this.f3280k.length - 1], i3, 1L);
        int iA0 = s.d.a0(this, i3);
        int i5 = iA0 == 0 ? 0 : this.l[iA0 - 1];
        int[] iArr = this.l;
        byte[][] bArr = this.f3280k;
        return bArr[iA0][(i3 - i5) + iArr[bArr.length + iA0]];
    }

    @Override // j4.h
    public boolean g(int i3, h hVar, int i5, int i6) {
        s.d.z(hVar, "other");
        if (i3 < 0 || i3 > c() - i6) {
            return false;
        }
        int i7 = i6 + i3;
        int iA0 = s.d.a0(this, i3);
        while (i3 < i7) {
            int i8 = iA0 == 0 ? 0 : this.l[iA0 - 1];
            int[] iArr = this.l;
            int i9 = iArr[iA0] - i8;
            int i10 = iArr[this.f3280k.length + iA0];
            int iMin = Math.min(i7, i9 + i8) - i3;
            if (!hVar.h(i5, this.f3280k[iA0], (i3 - i8) + i10, iMin)) {
                return false;
            }
            i5 += iMin;
            i3 += iMin;
            iA0++;
        }
        return true;
    }

    @Override // j4.h
    public boolean h(int i3, byte[] bArr, int i5, int i6) {
        s.d.z(bArr, "other");
        if (i3 < 0 || i3 > c() - i6 || i5 < 0 || i5 > bArr.length - i6) {
            return false;
        }
        int i7 = i6 + i3;
        int iA0 = s.d.a0(this, i3);
        while (i3 < i7) {
            int i8 = iA0 == 0 ? 0 : this.l[iA0 - 1];
            int[] iArr = this.l;
            int i9 = iArr[iA0] - i8;
            int i10 = iArr[this.f3280k.length + iA0];
            int iMin = Math.min(i7, i9 + i8) - i3;
            if (!v2.e.h(this.f3280k[iA0], (i3 - i8) + i10, bArr, i5, iMin)) {
                return false;
            }
            i5 += iMin;
            i3 += iMin;
            iA0++;
        }
        return true;
    }

    @Override // j4.h
    public int hashCode() {
        int i3 = this.f3251f;
        if (i3 != 0) {
            return i3;
        }
        int length = this.f3280k.length;
        int i5 = 0;
        int i6 = 1;
        int i7 = 0;
        while (i5 < length) {
            int[] iArr = this.l;
            int i8 = iArr[length + i5];
            int i9 = iArr[i5];
            byte[] bArr = this.f3280k[i5];
            int i10 = (i9 - i7) + i8;
            while (i8 < i10) {
                i6 = (i6 * 31) + bArr[i8];
                i8++;
            }
            i5++;
            i7 = i9;
        }
        this.f3251f = i6;
        return i6;
    }

    @Override // j4.h
    public h i() {
        return m().i();
    }

    @Override // j4.h
    public void k(e eVar, int i3, int i5) {
        int i6 = i5 + i3;
        int iA0 = s.d.a0(this, i3);
        while (i3 < i6) {
            int i7 = iA0 == 0 ? 0 : this.l[iA0 - 1];
            int[] iArr = this.l;
            int i8 = iArr[iA0] - i7;
            int i9 = iArr[this.f3280k.length + iA0];
            int iMin = Math.min(i6, i8 + i7) - i3;
            int i10 = (i3 - i7) + i9;
            t tVar = new t(this.f3280k[iA0], i10, i10 + iMin, true, false);
            t tVar2 = eVar.f3248f;
            if (tVar2 == null) {
                tVar.g = tVar;
                tVar.f3276f = tVar;
                eVar.f3248f = tVar;
            } else {
                t tVar3 = tVar2.g;
                s.d.x(tVar3);
                tVar3.b(tVar);
            }
            i3 += iMin;
            iA0++;
        }
        eVar.g += (long) c();
    }

    public byte[] l() {
        byte[] bArr = new byte[c()];
        int length = this.f3280k.length;
        int i3 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 < length) {
            int[] iArr = this.l;
            int i7 = iArr[length + i3];
            int i8 = iArr[i3];
            int i9 = i8 - i5;
            n3.d.i0(this.f3280k[i3], bArr, i6, i7, i7 + i9);
            i6 += i9;
            i3++;
            i5 = i8;
        }
        return bArr;
    }

    public final h m() {
        return new h(l());
    }

    @Override // j4.h
    public String toString() {
        return m().toString();
    }
}
