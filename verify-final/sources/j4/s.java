package j4;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class s implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f3284f = new e();
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f3285h;

    public s(y yVar) {
        this.f3285h = yVar;
    }

    public boolean A(long j3) {
        e eVar;
        if (!(j3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
        }
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            eVar = this.f3284f;
            if (eVar.g >= j3) {
                return true;
            }
        } while (this.f3285h.g(eVar, 8192) != -1);
        return false;
    }

    @Override // j4.g
    public void a(long j3) throws EOFException {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j3 > 0) {
            e eVar = this.f3284f;
            if (eVar.g == 0 && this.f3285h.g(eVar, 8192) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j3, this.f3284f.g);
            this.f3284f.a(jMin);
            j3 -= jMin;
        }
    }

    @Override // j4.g, j4.f
    public e b() {
        return this.f3284f;
    }

    @Override // j4.y
    public z c() {
        return this.f3285h.c();
    }

    @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.f3285h.close();
        e eVar = this.f3284f;
        eVar.a(eVar.g);
    }

    @Override // j4.g
    public h f(long j3) throws EOFException {
        if (A(j3)) {
            return this.f3284f.f(j3);
        }
        throw new EOFException();
    }

    @Override // j4.y
    public long g(e eVar, long j3) {
        s.d.z(eVar, "sink");
        if (!(j3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
        }
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar2 = this.f3284f;
        if (eVar2.g == 0 && this.f3285h.g(eVar2, 8192) == -1) {
            return -1L;
        }
        return this.f3284f.g(eVar, Math.min(j3, this.f3284f.g));
    }

    @Override // j4.g
    public String h(long j3) throws EOFException {
        if (!(j3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("limit < 0: ", j3).toString());
        }
        long j5 = j3 == Long.MAX_VALUE ? Long.MAX_VALUE : j3 + 1;
        byte b5 = (byte) 10;
        long jY = y(b5, 0L, j5);
        if (jY != -1) {
            return k4.a.a(this.f3284f, jY);
        }
        if (j5 < Long.MAX_VALUE && A(j5) && this.f3284f.z(j5 - 1) == ((byte) 13) && A(1 + j5) && this.f3284f.z(j5) == b5) {
            return k4.a.a(this.f3284f, j5);
        }
        e eVar = new e();
        e eVar2 = this.f3284f;
        eVar2.y(eVar, 0L, Math.min(32, eVar2.g));
        StringBuilder sbL = androidx.activity.result.a.l("\\n not found: limit=");
        sbL.append(Math.min(this.f3284f.g, j3));
        sbL.append(" content=");
        sbL.append(eVar.B().d());
        sbL.append("…");
        throw new EOFException(sbL.toString());
    }

    @Override // j4.g
    public short i() throws EOFException {
        p(2L);
        return this.f3284f.i();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.g;
    }

    @Override // j4.g
    public int k() throws EOFException {
        p(4L);
        return this.f3284f.k();
    }

    @Override // j4.g
    public int m(p pVar) {
        s.d.z(pVar, "options");
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            int iB = k4.a.b(this.f3284f, pVar, true);
            if (iB != -2) {
                if (iB != -1) {
                    this.f3284f.a(pVar.f3280f[iB].c());
                    return iB;
                }
            } else if (this.f3285h.g(this.f3284f, 8192) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // j4.g
    public String o() {
        return h(Long.MAX_VALUE);
    }

    @Override // j4.g
    public void p(long j3) throws EOFException {
        if (!A(j3)) {
            throw new EOFException();
        }
    }

    @Override // j4.g
    public boolean r() {
        if (!this.g) {
            return this.f3284f.r() && this.f3285h.g(this.f3284f, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        s.d.z(byteBuffer, "sink");
        e eVar = this.f3284f;
        if (eVar.g == 0 && this.f3285h.g(eVar, 8192) == -1) {
            return -1;
        }
        return this.f3284f.read(byteBuffer);
    }

    @Override // j4.g
    public byte[] t(long j3) throws EOFException {
        if (A(j3)) {
            return this.f3284f.t(j3);
        }
        throw new EOFException();
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("buffer(");
        sbL.append(this.f3285h);
        sbL.append(')');
        return sbL.toString();
    }

    @Override // j4.g
    public long u() throws EOFException {
        byte bZ;
        p(1L);
        int i3 = 0;
        while (true) {
            int i5 = i3 + 1;
            if (!A(i5)) {
                break;
            }
            bZ = this.f3284f.z(i3);
            if ((bZ < ((byte) 48) || bZ > ((byte) 57)) && ((bZ < ((byte) 97) || bZ > ((byte) 102)) && (bZ < ((byte) 65) || bZ > ((byte) 70)))) {
                break;
            }
            i3 = i5;
        }
        if (i3 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            v2.e.o(16);
            v2.e.o(16);
            String string = Integer.toString(bZ, 16);
            s.d.y(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.f3284f.u();
    }

    @Override // j4.g
    public String v(Charset charset) {
        this.f3284f.L(this.f3285h);
        e eVar = this.f3284f;
        Objects.requireNonNull(eVar);
        return eVar.D(eVar.g, charset);
    }

    @Override // j4.g
    public byte x() throws EOFException {
        p(1L);
        return this.f3284f.x();
    }

    public long y(byte b5, long j3, long j5) {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j3 && j5 >= j3)) {
            throw new IllegalArgumentException(("fromIndex=" + j3 + " toIndex=" + j5).toString());
        }
        while (j3 < j5) {
            long jA = this.f3284f.A(b5, j3, j5);
            if (jA != -1) {
                return jA;
            }
            e eVar = this.f3284f;
            long j6 = eVar.g;
            if (j6 >= j5 || this.f3285h.g(eVar, 8192) == -1) {
                return -1L;
            }
            j3 = Math.max(j3, j6);
        }
        return -1L;
    }

    public int z() throws EOFException {
        p(4L);
        int iK = this.f3284f.k();
        return ((iK & 255) << 24) | (((-16777216) & iK) >>> 24) | ((16711680 & iK) >>> 8) | ((65280 & iK) << 8);
    }
}
