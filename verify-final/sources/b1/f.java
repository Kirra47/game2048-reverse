package b1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class f extends FilterInputStream {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f1535h = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1536i = 31;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte f1537f;
    public int g;

    public f(InputStream inputStream, int i3) {
        super(inputStream);
        if (i3 < -1 || i3 > 8) {
            throw new IllegalArgumentException(androidx.activity.result.a.f("Cannot add invalid orientation: ", i3));
        }
        this.f1537f = (byte) i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i3;
        int i5 = this.g;
        int i6 = (i5 < 2 || i5 > (i3 = f1536i)) ? super.read() : i5 == i3 ? this.f1537f : f1535h[i5 - 2] & 255;
        if (i6 != -1) {
            this.g++;
        }
        return i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i5) throws IOException {
        int i6;
        int i7 = this.g;
        int i8 = f1536i;
        if (i7 > i8) {
            i6 = super.read(bArr, i3, i5);
        } else if (i7 == i8) {
            bArr[i3] = this.f1537f;
            i6 = 1;
        } else if (i7 < 2) {
            i6 = super.read(bArr, i3, 2 - i7);
        } else {
            int iMin = Math.min(i8 - i7, i5);
            System.arraycopy(f1535h, this.g - 2, bArr, i3, iMin);
            i6 = iMin;
        }
        if (i6 > 0) {
            this.g += i6;
        }
        return i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) throws IOException {
        long jSkip = super.skip(j3);
        if (jSkip > 0) {
            this.g = (int) (((long) this.g) + jSkip);
        }
        return jSkip;
    }
}
