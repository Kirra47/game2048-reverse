package e4;

import e4.d;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Closeable {
    public static final Logger l = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j4.e f2785f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d.b f2787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j4.f f2788j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2789k;

    public p(j4.f fVar, boolean z4) {
        this.f2788j = fVar;
        this.f2789k = z4;
        j4.e eVar = new j4.e();
        this.f2785f = eVar;
        this.g = 16384;
        this.f2787i = new d.b(0, false, eVar, 3);
    }

    public final void A(int i3, int i5, int i6, int i7) {
        Logger logger = l;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.f2698e.b(false, i3, i5, i6, i7));
        }
        if (!(i5 <= this.g)) {
            StringBuilder sbL = androidx.activity.result.a.l("FRAME_SIZE_ERROR length > ");
            sbL.append(this.g);
            sbL.append(": ");
            sbL.append(i5);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        if (!((((int) 2147483648L) & i3) == 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.f("reserved bit set: ", i3).toString());
        }
        j4.f fVar = this.f2788j;
        byte[] bArr = y3.c.f4568a;
        s.d.z(fVar, "$this$writeMedium");
        fVar.s((i5 >>> 16) & 255);
        fVar.s((i5 >>> 8) & 255);
        fVar.s(i5 & 255);
        this.f2788j.s(i6 & 255);
        this.f2788j.s(i7 & 255);
        this.f2788j.l(i3 & Integer.MAX_VALUE);
    }

    public final synchronized void B(int i3, b bVar, byte[] bArr) {
        if (this.f2786h) {
            throw new IOException("closed");
        }
        if (!(bVar.f2672f != -1)) {
            throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
        }
        A(0, bArr.length + 8, 7, 0);
        this.f2788j.l(i3);
        this.f2788j.l(bVar.f2672f);
        if (!(bArr.length == 0)) {
            this.f2788j.d(bArr);
        }
        this.f2788j.flush();
    }

    public final synchronized void C(boolean z4, int i3, List<c> list) {
        s.d.z(list, "headerBlock");
        if (this.f2786h) {
            throw new IOException("closed");
        }
        this.f2787i.e(list);
        long j3 = this.f2785f.g;
        long jMin = Math.min(this.g, j3);
        int i5 = j3 == jMin ? 4 : 0;
        if (z4) {
            i5 |= 1;
        }
        A(i3, (int) jMin, 1, i5);
        this.f2788j.w(this.f2785f, jMin);
        if (j3 > jMin) {
            G(i3, j3 - jMin);
        }
    }

    public final synchronized void D(boolean z4, int i3, int i5) {
        if (this.f2786h) {
            throw new IOException("closed");
        }
        A(0, 8, 6, z4 ? 1 : 0);
        this.f2788j.l(i3);
        this.f2788j.l(i5);
        this.f2788j.flush();
    }

    public final synchronized void E(int i3, b bVar) {
        s.d.z(bVar, "errorCode");
        if (this.f2786h) {
            throw new IOException("closed");
        }
        if (!(bVar.f2672f != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        A(i3, 4, 3, 0);
        this.f2788j.l(bVar.f2672f);
        this.f2788j.flush();
    }

    public final synchronized void F(int i3, long j3) {
        if (this.f2786h) {
            throw new IOException("closed");
        }
        if (!(j3 != 0 && j3 <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j3).toString());
        }
        A(i3, 4, 8, 0);
        this.f2788j.l((int) j3);
        this.f2788j.flush();
    }

    public final void G(int i3, long j3) {
        while (j3 > 0) {
            long jMin = Math.min(this.g, j3);
            j3 -= jMin;
            A(i3, (int) jMin, 9, j3 == 0 ? 4 : 0);
            this.f2788j.w(this.f2785f, jMin);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f2786h = true;
        this.f2788j.close();
    }

    public final synchronized void flush() {
        if (this.f2786h) {
            throw new IOException("closed");
        }
        this.f2788j.flush();
    }

    public final synchronized void y(s sVar) {
        s.d.z(sVar, "peerSettings");
        if (this.f2786h) {
            throw new IOException("closed");
        }
        int i3 = this.g;
        int i5 = sVar.f2796a;
        if ((i5 & 32) != 0) {
            i3 = sVar.f2797b[5];
        }
        this.g = i3;
        int i6 = i5 & 2;
        if ((i6 != 0 ? sVar.f2797b[1] : -1) != -1) {
            d.b bVar = this.f2787i;
            int i7 = i6 != 0 ? sVar.f2797b[1] : -1;
            Objects.requireNonNull(bVar);
            int iMin = Math.min(i7, 16384);
            int i8 = bVar.c;
            if (i8 != iMin) {
                if (iMin < i8) {
                    bVar.f2688a = Math.min(bVar.f2688a, iMin);
                }
                bVar.f2689b = true;
                bVar.c = iMin;
                int i9 = bVar.g;
                if (iMin < i9) {
                    if (iMin == 0) {
                        bVar.a();
                    } else {
                        bVar.b(i9 - iMin);
                    }
                }
            }
        }
        A(0, 0, 4, 1);
        this.f2788j.flush();
    }

    public final synchronized void z(boolean z4, int i3, j4.e eVar, int i5) {
        if (this.f2786h) {
            throw new IOException("closed");
        }
        A(i3, i5, 0, z4 ? 1 : 0);
        if (i5 > 0) {
            j4.f fVar = this.f2788j;
            s.d.x(eVar);
            fVar.w(eVar, i5);
        }
    }
}
