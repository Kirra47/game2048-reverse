package k1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class o extends FilterInputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile byte[] f3351f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e1.b f3355k;

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public o(InputStream inputStream, e1.b bVar) {
        super(inputStream);
        this.f3353i = -1;
        this.f3355k = bVar;
        this.f3351f = (byte[]) bVar.e(65536, byte[].class);
    }

    public static IOException A() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f3351f == null || inputStream == null) {
            A();
            throw null;
        }
        return (this.g - this.f3354j) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f3351f != null) {
            this.f3355k.d(this.f3351f);
            this.f3351f = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
        this.f3352h = Math.max(this.f3352h, i3);
        this.f3353i = this.f3354j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f3351f;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            A();
            throw null;
        }
        if (this.f3354j >= this.g && y(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f3351f && (bArr = this.f3351f) == null) {
            A();
            throw null;
        }
        int i3 = this.g;
        int i5 = this.f3354j;
        if (i3 - i5 <= 0) {
            return -1;
        }
        this.f3354j = i5 + 1;
        return bArr[i5] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i3, int i5) {
        int i6;
        int i7;
        byte[] bArr2 = this.f3351f;
        if (bArr2 == null) {
            A();
            throw null;
        }
        if (i5 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            A();
            throw null;
        }
        int i8 = this.f3354j;
        int i9 = this.g;
        if (i8 < i9) {
            int i10 = i9 - i8 >= i5 ? i5 : i9 - i8;
            System.arraycopy(bArr2, i8, bArr, i3, i10);
            this.f3354j += i10;
            if (i10 == i5 || inputStream.available() == 0) {
                return i10;
            }
            i3 += i10;
            i6 = i5 - i10;
        } else {
            i6 = i5;
        }
        while (true) {
            if (this.f3353i == -1 && i6 >= bArr2.length) {
                i7 = inputStream.read(bArr, i3, i6);
                if (i7 == -1) {
                    return i6 != i5 ? i5 - i6 : -1;
                }
            } else {
                if (y(inputStream, bArr2) == -1) {
                    return i6 != i5 ? i5 - i6 : -1;
                }
                if (bArr2 != this.f3351f && (bArr2 = this.f3351f) == null) {
                    A();
                    throw null;
                }
                int i11 = this.g;
                int i12 = this.f3354j;
                i7 = i11 - i12 >= i6 ? i6 : i11 - i12;
                System.arraycopy(bArr2, i12, bArr, i3, i7);
                this.f3354j += i7;
            }
            i6 -= i7;
            if (i6 == 0) {
                return i5;
            }
            if (inputStream.available() == 0) {
                return i5 - i6;
            }
            i3 += i7;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f3351f == null) {
            throw new IOException("Stream is closed");
        }
        int i3 = this.f3353i;
        if (-1 == i3) {
            throw new a("Mark has been invalidated, pos: " + this.f3354j + " markLimit: " + this.f3352h);
        }
        this.f3354j = i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j3) {
        if (j3 < 1) {
            return 0L;
        }
        byte[] bArr = this.f3351f;
        if (bArr == null) {
            A();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            A();
            throw null;
        }
        int i3 = this.g;
        int i5 = this.f3354j;
        if (i3 - i5 >= j3) {
            this.f3354j = (int) (((long) i5) + j3);
            return j3;
        }
        long j5 = ((long) i3) - ((long) i5);
        this.f3354j = i3;
        if (this.f3353i == -1 || j3 > this.f3352h) {
            return j5 + inputStream.skip(j3 - j5);
        }
        if (y(inputStream, bArr) == -1) {
            return j5;
        }
        int i6 = this.g;
        int i7 = this.f3354j;
        if (i6 - i7 >= j3 - j5) {
            this.f3354j = (int) ((((long) i7) + j3) - j5);
            return j3;
        }
        long j6 = (j5 + ((long) i6)) - ((long) i7);
        this.f3354j = i6;
        return j6;
    }

    public final int y(InputStream inputStream, byte[] bArr) throws IOException {
        int i3 = this.f3353i;
        if (i3 != -1) {
            int i5 = this.f3354j - i3;
            int i6 = this.f3352h;
            if (i5 < i6) {
                if (i3 == 0 && i6 > bArr.length && this.g == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i6) {
                        i6 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f3355k.e(i6, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f3351f = bArr2;
                    this.f3355k.d(bArr);
                    bArr = bArr2;
                } else if (i3 > 0) {
                    System.arraycopy(bArr, i3, bArr, 0, bArr.length - i3);
                }
                int i7 = this.f3354j - this.f3353i;
                this.f3354j = i7;
                this.f3353i = 0;
                this.g = 0;
                int i8 = inputStream.read(bArr, i7, bArr.length - i7);
                int i9 = this.f3354j;
                if (i8 > 0) {
                    i9 += i8;
                }
                this.g = i9;
                return i8;
            }
        }
        int i10 = inputStream.read(bArr);
        if (i10 > 0) {
            this.f3353i = -1;
            this.f3354j = 0;
            this.g = i10;
        }
        return i10;
    }

    public synchronized void z() {
        if (this.f3351f != null) {
            this.f3355k.d(this.f3351f);
            this.f3351f = null;
        }
    }
}
