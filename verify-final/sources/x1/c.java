package x1;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class c extends InputStream {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Queue<c> f4301h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InputStream f4302f;
    public IOException g;

    static {
        char[] cArr = h.f4310a;
        f4301h = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f4302f.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4302f.close();
    }

    @Override // java.io.InputStream
    public void mark(int i3) {
        this.f4302f.mark(i3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f4302f.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f4302f.read();
        } catch (IOException e5) {
            this.g = e5;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f4302f.read(bArr);
        } catch (IOException e5) {
            this.g = e5;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i5) {
        try {
            return this.f4302f.read(bArr, i3, i5);
        } catch (IOException e5) {
            this.g = e5;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f4302f.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j3) {
        try {
            return this.f4302f.skip(j3);
        } catch (IOException e5) {
            this.g = e5;
            return 0L;
        }
    }

    public void y() {
        this.g = null;
        this.f4302f = null;
        Queue<c> queue = f4301h;
        synchronized (queue) {
            ((ArrayDeque) queue).offer(this);
        }
    }
}
