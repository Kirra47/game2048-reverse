package x1;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4296a = 0;

    /* JADX INFO: renamed from: x1.a$a, reason: collision with other inner class name */
    public static class C0090a extends InputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ByteBuffer f4297f;
        public int g = -1;

        public C0090a(ByteBuffer byteBuffer) {
            this.f4297f = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f4297f.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i3) {
            this.g = this.f4297f.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f4297f.hasRemaining()) {
                return this.f4297f.get();
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i5) {
            if (!this.f4297f.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i5, available());
            this.f4297f.get(bArr, i3, iMin);
            return iMin;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i3 = this.g;
            if (i3 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f4297f.position(i3);
        }

        @Override // java.io.InputStream
        public long skip(long j3) {
            if (!this.f4297f.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j3, available());
            ByteBuffer byteBuffer = this.f4297f;
            byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
            return jMin;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4299b;
        public final byte[] c;

        public b(byte[] bArr, int i3, int i5) {
            this.c = bArr;
            this.f4298a = i3;
            this.f4299b = i5;
        }
    }

    static {
        new AtomicReference();
    }

    public static ByteBuffer a(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel channel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                channel = randomAccessFile.getChannel();
                MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return mappedByteBufferLoad;
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    public static void b(ByteBuffer byteBuffer, File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        byteBuffer.position(0);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                channel.write(byteBuffer);
                channel.force(false);
                channel.close();
                randomAccessFile.close();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }
}
