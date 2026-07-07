package e4;

import e4.d;
import j4.y;
import j4.z;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Logger f2742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final n f2743k = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f2744f;
    public final d.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j4.g f2745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2746i;

    public static final class a implements y {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2747f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2748h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2749i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2750j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final j4.g f2751k;

        public a(j4.g gVar) {
            this.f2751k = gVar;
        }

        @Override // j4.y
        public z c() {
            return this.f2751k.c();
        }

        @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // j4.y
        public long g(j4.e eVar, long j3) throws IOException {
            int i3;
            int iK;
            s.d.z(eVar, "sink");
            do {
                int i5 = this.f2749i;
                if (i5 != 0) {
                    long jG = this.f2751k.g(eVar, Math.min(j3, i5));
                    if (jG == -1) {
                        return -1L;
                    }
                    this.f2749i -= (int) jG;
                    return jG;
                }
                this.f2751k.a(this.f2750j);
                this.f2750j = 0;
                if ((this.g & 4) != 0) {
                    return -1L;
                }
                i3 = this.f2748h;
                int iT = y3.c.t(this.f2751k);
                this.f2749i = iT;
                this.f2747f = iT;
                int iX = this.f2751k.x() & 255;
                this.g = this.f2751k.x() & 255;
                n nVar = n.f2743k;
                Logger logger = n.f2742j;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(e.f2684e.b(true, this.f2748h, this.f2747f, iX, this.g));
                }
                iK = this.f2751k.k() & Integer.MAX_VALUE;
                this.f2748h = iK;
                if (iX != 9) {
                    throw new IOException(iX + " != TYPE_CONTINUATION");
                }
            } while (iK == i3);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }
    }

    public interface b {
        void a(boolean z4, int i3, int i5, List<c> list);

        void d();

        void e(int i3, long j3);

        void f(int i3, e4.b bVar, j4.h hVar);

        void g(int i3, int i5, List<c> list);

        void h(boolean z4, int i3, int i5);

        void j(int i3, int i5, int i6, boolean z4);

        void k(boolean z4, int i3, j4.g gVar, int i5);

        void l(int i3, e4.b bVar);

        void n(boolean z4, s sVar);
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        s.d.y(logger, "Logger.getLogger(Http2::class.java.name)");
        f2742j = logger;
    }

    public n(j4.g gVar, boolean z4) {
        this.f2745h = gVar;
        this.f2746i = z4;
        a aVar = new a(gVar);
        this.f2744f = aVar;
        this.g = new d.a(aVar, 4096, 0, 4);
    }

    public static final int y(int i3, int i5, int i6) throws IOException {
        if ((i5 & 8) != 0) {
            i3--;
        }
        if (i6 <= i3) {
            return i3 - i6;
        }
        throw new IOException("PROTOCOL_ERROR padding " + i6 + " > remaining length " + i3);
    }

    public final void A(b bVar) throws IOException {
        if (this.f2746i) {
            if (!z(true, bVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        j4.g gVar = this.f2745h;
        j4.h hVar = e.f2681a;
        j4.h hVarF = gVar.f(hVar.f3252h.length);
        Logger logger = f2742j;
        if (logger.isLoggable(Level.FINE)) {
            StringBuilder sbL = androidx.activity.result.a.l("<< CONNECTION ");
            sbL.append(hVarF.d());
            logger.fine(y3.c.i(sbL.toString(), new Object[0]));
        }
        if (!s.d.q(hVar, hVarF)) {
            StringBuilder sbL2 = androidx.activity.result.a.l("Expected a connection header but was ");
            sbL2.append(hVarF.j());
            throw new IOException(sbL2.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<c> B(int i3, int i5, int i6, int i7) throws IOException {
        a aVar = this.f2744f;
        aVar.f2749i = i3;
        aVar.f2747f = i3;
        aVar.f2750j = i5;
        aVar.g = i6;
        aVar.f2748h = i7;
        d.a aVar2 = this.g;
        while (!aVar2.f2669b.r()) {
            byte bX = aVar2.f2669b.x();
            byte[] bArr = y3.c.f4554a;
            int i8 = bX & 255;
            if (i8 == 128) {
                throw new IOException("index == 0");
            }
            if ((i8 & 128) == 128) {
                int iG = aVar2.g(i8, 127) - 1;
                if (iG >= 0) {
                    d dVar = d.c;
                    boolean z4 = iG <= d.f2666a.length + (-1);
                    if (!z4) {
                        d dVar2 = d.c;
                        int iB = aVar2.b(iG - d.f2666a.length);
                        if (iB >= 0) {
                            c[] cVarArr = aVar2.c;
                            if (iB < cVarArr.length) {
                                List<c> list = aVar2.f2668a;
                                c cVar = cVarArr[iB];
                                s.d.x(cVar);
                                list.add(cVar);
                            }
                        }
                        StringBuilder sbL = androidx.activity.result.a.l("Header index too large ");
                        sbL.append(iG + 1);
                        throw new IOException(sbL.toString());
                    }
                    d dVar3 = d.c;
                    aVar2.f2668a.add(d.f2666a[iG]);
                }
            } else if (i8 == 64) {
                d dVar4 = d.c;
                j4.h hVarF = aVar2.f();
                dVar4.a(hVarF);
                aVar2.e(-1, new c(hVarF, aVar2.f()));
            } else if ((i8 & 64) == 64) {
                aVar2.e(-1, new c(aVar2.d(aVar2.g(i8, 63) - 1), aVar2.f()));
            } else if ((i8 & 32) == 32) {
                int iG2 = aVar2.g(i8, 31);
                aVar2.f2673h = iG2;
                if (iG2 < 0 || iG2 > aVar2.g) {
                    StringBuilder sbL2 = androidx.activity.result.a.l("Invalid dynamic table size update ");
                    sbL2.append(aVar2.f2673h);
                    throw new IOException(sbL2.toString());
                }
                int i9 = aVar2.f2672f;
                if (iG2 < i9) {
                    if (iG2 == 0) {
                        aVar2.a();
                    } else {
                        aVar2.c(i9 - iG2);
                    }
                }
            } else if (i8 == 16 || i8 == 0) {
                d dVar5 = d.c;
                j4.h hVarF2 = aVar2.f();
                dVar5.a(hVarF2);
                aVar2.f2668a.add(new c(hVarF2, aVar2.f()));
            } else {
                aVar2.f2668a.add(new c(aVar2.d(aVar2.g(i8, 15) - 1), aVar2.f()));
            }
        }
        d.a aVar3 = this.g;
        List<c> listR0 = n3.h.r0(aVar3.f2668a);
        aVar3.f2668a.clear();
        return listR0;
    }

    public final void C(b bVar, int i3) {
        int iK = this.f2745h.k();
        boolean z4 = (iK & ((int) 2147483648L)) != 0;
        byte bX = this.f2745h.x();
        byte[] bArr = y3.c.f4554a;
        bVar.j(i3, iK & Integer.MAX_VALUE, (bX & 255) + 1, z4);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2745h.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c2, code lost:
    
        throw new java.io.IOException(androidx.activity.result.a.f("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", r12));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z(boolean z4, b bVar) throws IOException {
        int i3 = 0;
        int i5 = 0;
        int i6 = 0;
        try {
            this.f2745h.p(9L);
            int iT = y3.c.t(this.f2745h);
            if (iT > 16384) {
                throw new IOException(androidx.activity.result.a.f("FRAME_SIZE_ERROR: ", iT));
            }
            int iX = this.f2745h.x() & 255;
            int iX2 = this.f2745h.x() & 255;
            int iK = this.f2745h.k() & Integer.MAX_VALUE;
            Logger logger = f2742j;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.f2684e.b(true, iK, iT, iX, iX2));
            }
            if (z4 && iX != 4) {
                StringBuilder sbL = androidx.activity.result.a.l("Expected a SETTINGS frame but was ");
                sbL.append(e.f2684e.a(iX));
                throw new IOException(sbL.toString());
            }
            e4.b bVar2 = null;
            switch (iX) {
                case 0:
                    if (iK == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                    }
                    boolean z5 = (iX2 & 1) != 0;
                    if ((iX2 & 32) != 0) {
                        throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                    }
                    if ((iX2 & 8) != 0) {
                        byte bX = this.f2745h.x();
                        byte[] bArr = y3.c.f4554a;
                        i3 = bX & 255;
                    }
                    bVar.k(z5, iK, this.f2745h, y(iT, iX2, i3));
                    this.f2745h.a(i3);
                    return true;
                case 1:
                    if (iK == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                    }
                    boolean z6 = (iX2 & 1) != 0;
                    if ((iX2 & 8) != 0) {
                        byte bX2 = this.f2745h.x();
                        byte[] bArr2 = y3.c.f4554a;
                        i6 = bX2 & 255;
                    }
                    if ((iX2 & 32) != 0) {
                        C(bVar, iK);
                        iT -= 5;
                    }
                    bVar.a(z6, iK, -1, B(y(iT, iX2, i6), i6, iX2, iK));
                    return true;
                case 2:
                    if (iT == 5) {
                        if (iK == 0) {
                            throw new IOException("TYPE_PRIORITY streamId == 0");
                        }
                        C(bVar, iK);
                        return true;
                    }
                    throw new IOException("TYPE_PRIORITY length: " + iT + " != 5");
                case 3:
                    if (iT != 4) {
                        throw new IOException("TYPE_RST_STREAM length: " + iT + " != 4");
                    }
                    if (iK == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int iK2 = this.f2745h.k();
                    e4.b[] bVarArrValues = e4.b.values();
                    int length = bVarArrValues.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 < length) {
                            e4.b bVar3 = bVarArrValues[i7];
                            if (bVar3.f2658f == iK2) {
                                bVar2 = bVar3;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (bVar2 == null) {
                        throw new IOException(androidx.activity.result.a.f("TYPE_RST_STREAM unexpected error code: ", iK2));
                    }
                    bVar.l(iK, bVar2);
                    return true;
                case 4:
                    if (iK != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((iX2 & 1) == 0) {
                        if (iT % 6 != 0) {
                            throw new IOException(androidx.activity.result.a.f("TYPE_SETTINGS length % 6 != 0: ", iT));
                        }
                        s sVar = new s();
                        u3.a aVarV = v2.e.V(v2.e.b0(0, iT), 6);
                        int i8 = aVarV.f4063f;
                        int i9 = aVarV.g;
                        int i10 = aVarV.f4064h;
                        if (i10 < 0 ? i8 >= i9 : i8 <= i9) {
                            while (true) {
                                short sI = this.f2745h.i();
                                byte[] bArr3 = y3.c.f4554a;
                                int i11 = sI & 65535;
                                int iK3 = this.f2745h.k();
                                if (i11 != 2) {
                                    if (i11 == 3) {
                                        i11 = 4;
                                    } else if (i11 == 4) {
                                        i11 = 7;
                                        if (iK3 < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                    } else if (i11 == 5 && (iK3 < 16384 || iK3 > 16777215)) {
                                    }
                                } else if (iK3 != 0 && iK3 != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                sVar.c(i11, iK3);
                                if (i8 != i9) {
                                    i8 += i10;
                                }
                            }
                        }
                        bVar.n(false, sVar);
                        break;
                    } else {
                        if (iT != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                        bVar.d();
                    }
                    return true;
                case 5:
                    if (iK == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                    }
                    if ((iX2 & 8) != 0) {
                        byte bX3 = this.f2745h.x();
                        byte[] bArr4 = y3.c.f4554a;
                        i5 = bX3 & 255;
                    }
                    bVar.g(iK, this.f2745h.k() & Integer.MAX_VALUE, B(y(iT - 4, iX2, i5), i5, iX2, iK));
                    return true;
                case 6:
                    if (iT != 8) {
                        throw new IOException(androidx.activity.result.a.f("TYPE_PING length != 8: ", iT));
                    }
                    if (iK != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    bVar.h((iX2 & 1) != 0, this.f2745h.k(), this.f2745h.k());
                    return true;
                case 7:
                    if (iT < 8) {
                        throw new IOException(androidx.activity.result.a.f("TYPE_GOAWAY length < 8: ", iT));
                    }
                    if (iK != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int iK4 = this.f2745h.k();
                    int iK5 = this.f2745h.k();
                    int i12 = iT - 8;
                    e4.b[] bVarArrValues2 = e4.b.values();
                    int length2 = bVarArrValues2.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 < length2) {
                            e4.b bVar4 = bVarArrValues2[i13];
                            if (bVar4.f2658f == iK5) {
                                bVar2 = bVar4;
                            } else {
                                i13++;
                            }
                        }
                    }
                    if (bVar2 == null) {
                        throw new IOException(androidx.activity.result.a.f("TYPE_GOAWAY unexpected error code: ", iK5));
                    }
                    j4.h hVarF = j4.h.f3249i;
                    if (i12 > 0) {
                        hVarF = this.f2745h.f(i12);
                    }
                    bVar.f(iK4, bVar2, hVarF);
                    return true;
                case 8:
                    if (iT != 4) {
                        throw new IOException(androidx.activity.result.a.f("TYPE_WINDOW_UPDATE length !=4: ", iT));
                    }
                    int iK6 = this.f2745h.k();
                    byte[] bArr5 = y3.c.f4554a;
                    long j3 = ((long) iK6) & 2147483647L;
                    if (j3 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    bVar.e(iK, j3);
                    return true;
                default:
                    this.f2745h.a(iT);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }
}
