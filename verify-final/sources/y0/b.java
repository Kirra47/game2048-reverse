package y0;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class b implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InputStream f4521f;
    public final Charset g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f4522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4524j;

    public class a extends ByteArrayOutputStream {
        public a(int i3) {
            super(i3);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i3 = ((ByteArrayOutputStream) this).count;
            if (i3 > 0 && ((ByteArrayOutputStream) this).buf[i3 - 1] == 13) {
                i3--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i3, b.this.g.name());
            } catch (UnsupportedEncodingException e5) {
                throw new AssertionError(e5);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(c.f4526a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f4521f = inputStream;
        this.g = charset;
        this.f4522h = new byte[8192];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f4521f) {
            if (this.f4522h != null) {
                this.f4522h = null;
                this.f4521f.close();
            }
        }
    }

    public final void y() throws IOException {
        InputStream inputStream = this.f4521f;
        byte[] bArr = this.f4522h;
        int i3 = inputStream.read(bArr, 0, bArr.length);
        if (i3 == -1) {
            throw new EOFException();
        }
        this.f4523i = 0;
        this.f4524j = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String z() {
        int i3;
        byte[] bArr;
        int i5;
        synchronized (this.f4521f) {
            if (this.f4522h == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.f4523i >= this.f4524j) {
                y();
            }
            for (int i6 = this.f4523i; i6 != this.f4524j; i6++) {
                byte[] bArr2 = this.f4522h;
                if (bArr2[i6] == 10) {
                    int i7 = this.f4523i;
                    if (i6 != i7) {
                        i5 = i6 - 1;
                        if (bArr2[i5] != 13) {
                            i5 = i6;
                        }
                    }
                    String str = new String(bArr2, i7, i5 - i7, this.g.name());
                    this.f4523i = i6 + 1;
                    return str;
                }
            }
            a aVar = new a((this.f4524j - this.f4523i) + 80);
            loop1: while (true) {
                byte[] bArr3 = this.f4522h;
                int i8 = this.f4523i;
                aVar.write(bArr3, i8, this.f4524j - i8);
                this.f4524j = -1;
                y();
                i3 = this.f4523i;
                while (i3 != this.f4524j) {
                    bArr = this.f4522h;
                    if (bArr[i3] == 10) {
                        break loop1;
                    }
                    i3++;
                }
            }
            int i9 = this.f4523i;
            if (i3 != i9) {
                aVar.write(bArr, i9, i3 - i9);
            }
            this.f4523i = i3 + 1;
            return aVar.toString();
        }
    }
}
