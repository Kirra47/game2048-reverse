package z0;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f4613b;
    public c c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4612a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4614d = 0;

    public final boolean a() {
        return this.c.f4604b != 0;
    }

    public c b() {
        if (this.f4613b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < 6; i3++) {
            sb.append((char) c());
        }
        if (sb.toString().startsWith("GIF")) {
            this.c.f4607f = f();
            this.c.g = f();
            int iC = c();
            c cVar = this.c;
            cVar.f4608h = (iC & 128) != 0;
            cVar.f4609i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.c.f4610j = c();
            c cVar2 = this.c;
            c();
            Objects.requireNonNull(cVar2);
            if (this.c.f4608h && !a()) {
                c cVar3 = this.c;
                cVar3.f4603a = e(cVar3.f4609i);
                c cVar4 = this.c;
                cVar4.f4611k = cVar4.f4603a[cVar4.f4610j];
            }
        } else {
            this.c.f4604b = 1;
        }
        if (!a()) {
            boolean z4 = false;
            while (!z4 && !a() && this.c.c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 != 1) {
                        if (iC3 == 249) {
                            this.c.f4605d = new b();
                            c();
                            int iC4 = c();
                            b bVar = this.c.f4605d;
                            int i5 = (iC4 & 28) >> 2;
                            bVar.g = i5;
                            if (i5 == 0) {
                                bVar.g = 1;
                            }
                            bVar.f4598f = (iC4 & 1) != 0;
                            int iF = f();
                            if (iF < 2) {
                                iF = 10;
                            }
                            b bVar2 = this.c.f4605d;
                            bVar2.f4600i = iF * 10;
                            bVar2.f4599h = c();
                            c();
                        } else if (iC3 != 254 && iC3 == 255) {
                            d();
                            StringBuilder sb2 = new StringBuilder();
                            for (int i6 = 0; i6 < 11; i6++) {
                                sb2.append((char) this.f4612a[i6]);
                            }
                            if (sb2.toString().equals("NETSCAPE2.0")) {
                                do {
                                    d();
                                    byte[] bArr = this.f4612a;
                                    if (bArr[0] == 1) {
                                        byte b5 = bArr[1];
                                        byte b6 = bArr[2];
                                        Objects.requireNonNull(this.c);
                                    }
                                    if (this.f4614d > 0) {
                                    }
                                } while (!a());
                            }
                        }
                    }
                    g();
                } else if (iC2 == 44) {
                    c cVar5 = this.c;
                    if (cVar5.f4605d == null) {
                        cVar5.f4605d = new b();
                    }
                    cVar5.f4605d.f4594a = f();
                    this.c.f4605d.f4595b = f();
                    this.c.f4605d.c = f();
                    this.c.f4605d.f4596d = f();
                    int iC5 = c();
                    boolean z5 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    b bVar3 = this.c.f4605d;
                    bVar3.f4597e = (iC5 & 64) != 0;
                    if (z5) {
                        bVar3.f4602k = e(iPow);
                    } else {
                        bVar3.f4602k = null;
                    }
                    this.c.f4605d.f4601j = this.f4613b.position();
                    c();
                    g();
                    if (!a()) {
                        c cVar6 = this.c;
                        cVar6.c++;
                        cVar6.f4606e.add(cVar6.f4605d);
                    }
                } else if (iC2 != 59) {
                    this.c.f4604b = 1;
                } else {
                    z4 = true;
                }
            }
            c cVar7 = this.c;
            if (cVar7.c < 0) {
                cVar7.f4604b = 1;
            }
        }
        return this.c;
    }

    public final int c() {
        try {
            return this.f4613b.get() & 255;
        } catch (Exception unused) {
            this.c.f4604b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.f4614d = iC;
        if (iC <= 0) {
            return;
        }
        int i3 = 0;
        int i5 = 0;
        while (true) {
            try {
                i5 = this.f4614d;
                if (i3 >= i5) {
                    return;
                }
                i5 -= i3;
                this.f4613b.get(this.f4612a, i3, i5);
                i3 += i5;
            } catch (Exception e5) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i3 + " count: " + i5 + " blockSize: " + this.f4614d, e5);
                }
                this.c.f4604b = 1;
                return;
            }
        }
    }

    public final int[] e(int i3) {
        byte[] bArr = new byte[i3 * 3];
        int[] iArr = null;
        try {
            this.f4613b.get(bArr);
            iArr = new int[256];
            int i5 = 0;
            int i6 = 0;
            while (i5 < i3) {
                int i7 = i6 + 1;
                int i8 = i7 + 1;
                int i9 = i8 + 1;
                int i10 = i5 + 1;
                iArr[i5] = ((bArr[i6] & 255) << 16) | (-16777216) | ((bArr[i7] & 255) << 8) | (bArr[i8] & 255);
                i6 = i9;
                i5 = i10;
            }
        } catch (BufferUnderflowException e5) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e5);
            }
            this.c.f4604b = 1;
        }
        return iArr;
    }

    public final int f() {
        return this.f4613b.getShort();
    }

    public final void g() {
        int iC;
        do {
            iC = c();
            this.f4613b.position(Math.min(this.f4613b.position() + iC, this.f4613b.limit()));
        } while (iC > 0);
    }
}
