package x1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class f extends FilterInputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4293f;

    public f(InputStream inputStream) {
        super(inputStream);
        this.f4293f = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i3 = this.f4293f;
        return i3 == Integer.MIN_VALUE ? super.available() : Math.min(i3, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
        super.mark(i3);
        this.f4293f = i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (y(1L) == -1) {
            return -1;
        }
        int i3 = super.read();
        z(1L);
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i5) throws IOException {
        int iY = (int) y(i5);
        if (iY == -1) {
            return -1;
        }
        int i6 = super.read(bArr, i3, iY);
        z(i6);
        return i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f4293f = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) throws IOException {
        long jY = y(j3);
        if (jY == -1) {
            return 0L;
        }
        long jSkip = super.skip(jY);
        z(jSkip);
        return jSkip;
    }

    public final long y(long j3) {
        int i3 = this.f4293f;
        if (i3 == 0) {
            return -1L;
        }
        return (i3 == Integer.MIN_VALUE || j3 <= ((long) i3)) ? j3 : i3;
    }

    public final void z(long j3) {
        int i3 = this.f4293f;
        if (i3 == Integer.MIN_VALUE || j3 == -1) {
            return;
        }
        this.f4293f = (int) (((long) i3) - j3);
    }
}
