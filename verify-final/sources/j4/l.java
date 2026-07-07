package j4;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class l implements y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f3270f;
    public final s g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Inflater f3271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f3272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CRC32 f3273j;

    public l(y yVar) {
        s.d.z(yVar, "source");
        s sVar = new s(yVar);
        this.g = sVar;
        Inflater inflater = new Inflater(true);
        this.f3271h = inflater;
        this.f3272i = new m(sVar, inflater);
        this.f3273j = new CRC32();
    }

    @Override // j4.y
    public z c() {
        return this.g.c();
    }

    @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3272i.close();
    }

    @Override // j4.y
    public long g(e eVar, long j3) throws IOException {
        long j5;
        s.d.z(eVar, "sink");
        if (!(j3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
        }
        if (j3 == 0) {
            return 0L;
        }
        if (this.f3270f == 0) {
            this.g.p(10L);
            byte bZ = this.g.f3284f.z(3L);
            boolean z4 = ((bZ >> 1) & 1) == 1;
            if (z4) {
                z(this.g.f3284f, 0L, 10L);
            }
            s sVar = this.g;
            sVar.p(2L);
            y("ID1ID2", 8075, sVar.f3284f.i());
            this.g.a(8L);
            if (((bZ >> 2) & 1) == 1) {
                this.g.p(2L);
                if (z4) {
                    z(this.g.f3284f, 0L, 2L);
                }
                long jC = this.g.f3284f.C();
                this.g.p(jC);
                if (z4) {
                    j5 = jC;
                    z(this.g.f3284f, 0L, jC);
                } else {
                    j5 = jC;
                }
                this.g.a(j5);
            }
            if (((bZ >> 3) & 1) == 1) {
                long jY = this.g.y((byte) 0, 0L, Long.MAX_VALUE);
                if (jY == -1) {
                    throw new EOFException();
                }
                if (z4) {
                    z(this.g.f3284f, 0L, jY + 1);
                }
                this.g.a(jY + 1);
            }
            if (((bZ >> 4) & 1) == 1) {
                long jY2 = this.g.y((byte) 0, 0L, Long.MAX_VALUE);
                if (jY2 == -1) {
                    throw new EOFException();
                }
                if (z4) {
                    z(this.g.f3284f, 0L, jY2 + 1);
                }
                this.g.a(jY2 + 1);
            }
            if (z4) {
                s sVar2 = this.g;
                sVar2.p(2L);
                y("FHCRC", sVar2.f3284f.C(), (short) this.f3273j.getValue());
                this.f3273j.reset();
            }
            this.f3270f = (byte) 1;
        }
        if (this.f3270f == 1) {
            long j6 = eVar.g;
            long jG = this.f3272i.g(eVar, j3);
            if (jG != -1) {
                z(eVar, j6, jG);
                return jG;
            }
            this.f3270f = (byte) 2;
        }
        if (this.f3270f == 2) {
            y("CRC", this.g.z(), (int) this.f3273j.getValue());
            y("ISIZE", this.g.z(), (int) this.f3271h.getBytesWritten());
            this.f3270f = (byte) 3;
            if (!this.g.r()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    public final void y(String str, int i3, int i5) throws IOException {
        if (i5 == i3) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i5), Integer.valueOf(i3)}, 3));
        s.d.y(str2, "java.lang.String.format(this, *args)");
        throw new IOException(str2);
    }

    public final void z(e eVar, long j3, long j5) {
        t tVar = eVar.f3262f;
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
            int i6 = (int) (((long) tVar.f3287b) + j3);
            int iMin = (int) Math.min(tVar.c - i6, j5);
            this.f3273j.update(tVar.f3286a, i6, iMin);
            j5 -= (long) iMin;
            tVar = tVar.f3290f;
            s.d.x(tVar);
            j3 = 0;
        }
    }
}
