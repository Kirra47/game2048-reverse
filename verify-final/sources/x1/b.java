package x1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b extends FilterInputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4300f;
    public int g;

    public b(InputStream inputStream, long j3) {
        super(inputStream);
        this.f4300f = j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f4300f - ((long) this.g), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i3;
        i3 = super.read();
        y(i3 >= 0 ? 1 : -1);
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i3, int i5) {
        int i6;
        i6 = super.read(bArr, i3, i5);
        y(i6);
        return i6;
    }

    public final int y(int i3) throws IOException {
        if (i3 >= 0) {
            this.g += i3;
        } else if (this.f4300f - ((long) this.g) > 0) {
            StringBuilder sbL = androidx.activity.result.a.l("Failed to read all expected data, expected: ");
            sbL.append(this.f4300f);
            sbL.append(", but read: ");
            sbL.append(this.g);
            throw new IOException(sbL.toString());
        }
        return i3;
    }
}
