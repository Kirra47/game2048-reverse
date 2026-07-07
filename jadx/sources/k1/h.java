package k1;

import a1.f;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3314a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f3315b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f3316a;

        public a(ByteBuffer byteBuffer) {
            this.f3316a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // k1.h.c
        public long a(long j3) {
            int iMin = (int) Math.min(this.f3316a.remaining(), j3);
            ByteBuffer byteBuffer = this.f3316a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }

        @Override // k1.h.c
        public int b() {
            return ((d() << 8) & 65280) | (d() & 255);
        }

        @Override // k1.h.c
        public int c(byte[] bArr, int i3) {
            int iMin = Math.min(i3, this.f3316a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f3316a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // k1.h.c
        public int d() {
            if (this.f3316a.remaining() < 1) {
                return -1;
            }
            return this.f3316a.get();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f3317a;

        public b(byte[] bArr, int i3) {
            this.f3317a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i3);
        }

        public short a(int i3) {
            if (this.f3317a.remaining() - i3 >= 2) {
                return this.f3317a.getShort(i3);
            }
            return (short) -1;
        }

        public int b(int i3) {
            if (this.f3317a.remaining() - i3 >= 4) {
                return this.f3317a.getInt(i3);
            }
            return -1;
        }
    }

    public interface c {
        long a(long j3);

        int b();

        int c(byte[] bArr, int i3);

        int d();
    }

    public static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputStream f3318a;

        public d(InputStream inputStream) {
            this.f3318a = inputStream;
        }

        @Override // k1.h.c
        public long a(long j3) throws IOException {
            if (j3 < 0) {
                return 0L;
            }
            long j5 = j3;
            while (j5 > 0) {
                long jSkip = this.f3318a.skip(j5);
                if (jSkip <= 0) {
                    if (this.f3318a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j5 -= jSkip;
            }
            return j3 - j5;
        }

        @Override // k1.h.c
        public int b() {
            return ((this.f3318a.read() << 8) & 65280) | (this.f3318a.read() & 255);
        }

        @Override // k1.h.c
        public int c(byte[] bArr, int i3) throws IOException {
            int i5 = i3;
            while (i5 > 0) {
                int i6 = this.f3318a.read(bArr, i3 - i5, i5);
                if (i6 == -1) {
                    break;
                }
                i5 -= i6;
            }
            return i3 - i5;
        }

        @Override // k1.h.c
        public int d() {
            return this.f3318a.read();
        }

        public short e() {
            return (short) (this.f3318a.read() & 255);
        }
    }

    @Override // a1.f
    public f.a a(ByteBuffer byteBuffer) {
        return d(new a(byteBuffer));
    }

    @Override // a1.f
    public f.a b(InputStream inputStream) {
        return d(new d(inputStream));
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
    
        android.util.Log.d("DfltImageHeaderParser", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009d, code lost:
    
        r1 = -1;
     */
    @Override // a1.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int c(InputStream inputStream, e1.b bVar) throws IOException {
        String strF;
        int iB;
        String strF2;
        d dVar = new d(inputStream);
        Objects.requireNonNull(bVar, "Argument must not be null");
        int iB2 = dVar.b();
        int iE = -1;
        if ((iB2 & 65496) == 65496 || iB2 == 19789 || iB2 == 18761) {
            while (true) {
                short sE = dVar.e();
                if (sE == 255) {
                    short sE2 = dVar.e();
                    if (sE2 == 218) {
                        break;
                    }
                    if (sE2 != 217) {
                        iB = dVar.b() - 2;
                        if (sE2 == 225) {
                            break;
                        }
                        long j3 = iB;
                        long jA = dVar.a(j3);
                        if (jA != j3) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                strF = "Unable to skip enough data, type: " + ((int) sE2) + ", wanted to skip: " + iB + ", but actually skipped: " + jA;
                            }
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        strF = "Found MARKER_EOI in exif segment";
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    strF = androidx.activity.result.a.f("Unknown segmentId=", sE);
                }
            }
            if (iB != -1) {
                byte[] bArr = (byte[]) bVar.e(iB, byte[].class);
                try {
                    iE = e(dVar, bArr, iB);
                } finally {
                    bVar.d(bArr);
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                strF2 = "Failed to parse exif segment length, or exif segment not found";
                Log.d("DfltImageHeaderParser", strF2);
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            strF2 = androidx.activity.result.a.f("Parser doesn't handle magic number: ", iB2);
            Log.d("DfltImageHeaderParser", strF2);
        }
        return iE;
    }

    public final f.a d(c cVar) {
        f.a aVar = f.a.WEBP_A;
        f.a aVar2 = f.a.WEBP;
        f.a aVar3 = f.a.UNKNOWN;
        int iB = cVar.b();
        if (iB == 65496) {
            return f.a.JPEG;
        }
        int iB2 = ((iB << 16) & (-65536)) | (cVar.b() & 65535);
        if (iB2 == -1991225785) {
            cVar.a(21L);
            return cVar.d() >= 3 ? f.a.PNG_A : f.a.PNG;
        }
        if ((iB2 >> 8) == 4671814) {
            return f.a.GIF;
        }
        if (iB2 != 1380533830) {
            return aVar3;
        }
        cVar.a(4L);
        if ((((cVar.b() << 16) & (-65536)) | (cVar.b() & 65535)) != 1464156752) {
            return aVar3;
        }
        int iB3 = ((cVar.b() << 16) & (-65536)) | (cVar.b() & 65535);
        if ((iB3 & (-256)) != 1448097792) {
            return aVar3;
        }
        int i3 = iB3 & 255;
        if (i3 == 88) {
            cVar.a(4L);
            return (cVar.d() & 16) != 0 ? aVar : aVar2;
        }
        if (i3 != 76) {
            return aVar2;
        }
        cVar.a(4L);
        return (cVar.d() & 8) != 0 ? aVar : aVar2;
    }

    public final int e(c cVar, byte[] bArr, int i3) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        String string;
        int iC = cVar.c(bArr, i3);
        if (iC != i3) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i3 + ", actually read: " + iC);
            }
            return -1;
        }
        boolean z4 = bArr != null && i3 > f3314a.length;
        if (z4) {
            int i5 = 0;
            while (true) {
                byte[] bArr2 = f3314a;
                if (i5 >= bArr2.length) {
                    break;
                }
                if (bArr[i5] != bArr2[i5]) {
                    z4 = false;
                    break;
                }
                i5++;
            }
        }
        if (!z4) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        b bVar = new b(bArr, i3);
        short sA = bVar.a(6);
        if (sA != 18761) {
            if (sA != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sA));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        bVar.f3317a.order(byteOrder);
        int iB = bVar.b(10) + 6;
        short sA2 = bVar.a(iB);
        for (int i6 = 0; i6 < sA2; i6++) {
            int i7 = (i6 * 12) + iB + 2;
            short sA3 = bVar.a(i7);
            if (sA3 == 274) {
                short sA4 = bVar.a(i7 + 2);
                if (sA4 >= 1 && sA4 <= 12) {
                    int iB2 = bVar.b(i7 + 4);
                    if (iB2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i6 + " tagType=" + ((int) sA3) + " formatCode=" + ((int) sA4) + " componentCount=" + iB2);
                        }
                        int i8 = iB2 + f3315b[sA4];
                        if (i8 <= 4) {
                            int i9 = i7 + 8;
                            if (i9 >= 0 && i9 <= bVar.f3317a.remaining()) {
                                if (i8 >= 0 && i8 + i9 <= bVar.f3317a.remaining()) {
                                    return bVar.a(i9);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    string = androidx.activity.result.a.f("Illegal number of bytes for TI tag data tagType=", sA3);
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                string = "Illegal tagValueOffset=" + i9 + " tagType=" + ((int) sA3);
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) sA4);
                            string = sb.toString();
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        string = "Negative tiff component count";
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) sA4);
                    string = sb.toString();
                }
                Log.d("DfltImageHeaderParser", string);
            }
        }
        return -1;
    }
}
