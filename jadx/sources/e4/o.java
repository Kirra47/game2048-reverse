package e4;

import j4.w;
import j4.y;
import j4.z;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2753b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque<x3.r> f2755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2756f;
    public final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f2757h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f2758i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f2759j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e4.b f2760k;
    public IOException l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2761m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f2762n;

    public final class a implements w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final j4.e f2763f = new j4.e();
        public boolean g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2764h;

        public a(boolean z4) {
            this.f2764h = z4;
        }

        @Override // j4.w
        public z c() {
            return o.this.f2759j;
        }

        @Override // j4.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws SocketTimeoutException {
            o oVar = o.this;
            byte[] bArr = y3.c.f4554a;
            synchronized (oVar) {
                if (this.g) {
                    return;
                }
                boolean z4 = o.this.f() == null;
                o oVar2 = o.this;
                if (!oVar2.f2757h.f2764h) {
                    if (this.f2763f.g > 0) {
                        while (this.f2763f.g > 0) {
                            y(true);
                        }
                    } else if (z4) {
                        oVar2.f2762n.E(oVar2.f2761m, true, null, 0L);
                    }
                }
                synchronized (o.this) {
                    this.g = true;
                }
                o.this.f2762n.E.flush();
                o.this.a();
            }
        }

        @Override // j4.w, java.io.Flushable
        public void flush() throws SocketTimeoutException {
            o oVar = o.this;
            byte[] bArr = y3.c.f4554a;
            synchronized (oVar) {
                o.this.b();
            }
            while (this.f2763f.g > 0) {
                y(false);
                o.this.f2762n.E.flush();
            }
        }

        @Override // j4.w
        public void w(j4.e eVar, long j3) throws SocketTimeoutException {
            s.d.z(eVar, "source");
            byte[] bArr = y3.c.f4554a;
            this.f2763f.w(eVar, j3);
            while (this.f2763f.g >= 16384) {
                y(false);
            }
        }

        public final void y(boolean z4) throws SocketTimeoutException {
            long jMin;
            boolean z5;
            synchronized (o.this) {
                o.this.f2759j.h();
                while (true) {
                    try {
                        o oVar = o.this;
                        if (oVar.c < oVar.f2754d || this.f2764h || this.g || oVar.f() != null) {
                            break;
                        } else {
                            o.this.l();
                        }
                    } finally {
                    }
                }
                o.this.f2759j.l();
                o.this.b();
                o oVar2 = o.this;
                jMin = Math.min(oVar2.f2754d - oVar2.c, this.f2763f.g);
                o oVar3 = o.this;
                oVar3.c += jMin;
                z5 = z4 && jMin == this.f2763f.g && oVar3.f() == null;
            }
            o.this.f2759j.h();
            try {
                o oVar4 = o.this;
                oVar4.f2762n.E(oVar4.f2761m, z5, this.f2763f, jMin);
            } finally {
            }
        }
    }

    public final class b implements y {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final j4.e f2766f = new j4.e();
        public final j4.e g = new j4.e();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2767h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f2768i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2769j;

        public b(long j3, boolean z4) {
            this.f2768i = j3;
            this.f2769j = z4;
        }

        @Override // j4.y
        public z c() {
            return o.this.f2758i;
        }

        @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long j3;
            synchronized (o.this) {
                this.f2767h = true;
                j4.e eVar = this.g;
                j3 = eVar.g;
                eVar.a(j3);
                o oVar = o.this;
                if (oVar == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                oVar.notifyAll();
            }
            if (j3 > 0) {
                y(j3);
            }
            o.this.a();
        }

        @Override // j4.y
        public long g(j4.e eVar, long j3) throws Throwable {
            long jG;
            boolean z4;
            long j5;
            s.d.z(eVar, "sink");
            long j6 = 0;
            if (!(j3 >= 0)) {
                throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
            }
            while (true) {
                Throwable tVar = null;
                synchronized (o.this) {
                    o.this.f2758i.h();
                    try {
                        if (o.this.f() != null && (tVar = o.this.l) == null) {
                            e4.b bVarF = o.this.f();
                            s.d.x(bVarF);
                            tVar = new t(bVarF);
                        }
                        if (this.f2767h) {
                            throw new IOException("stream closed");
                        }
                        j4.e eVar2 = this.g;
                        long j7 = eVar2.g;
                        if (j7 > j6) {
                            jG = eVar2.g(eVar, Math.min(j3, j7));
                            o oVar = o.this;
                            long j8 = oVar.f2752a + jG;
                            oVar.f2752a = j8;
                            long j9 = j8 - oVar.f2753b;
                            if (tVar == null && j9 >= oVar.f2762n.f2698x.a() / 2) {
                                o oVar2 = o.this;
                                oVar2.f2762n.H(oVar2.f2761m, j9);
                                o oVar3 = o.this;
                                oVar3.f2753b = oVar3.f2752a;
                            }
                        } else if (this.f2769j || tVar != null) {
                            jG = -1;
                        } else {
                            o.this.l();
                            z4 = true;
                            j5 = -1;
                        }
                        j5 = jG;
                        z4 = false;
                    } finally {
                        o.this.f2758i.l();
                    }
                }
                if (!z4) {
                    if (j5 != -1) {
                        y(j5);
                        return j5;
                    }
                    if (tVar == null) {
                        return -1L;
                    }
                    throw tVar;
                }
                j6 = 0;
            }
        }

        public final void y(long j3) {
            o oVar = o.this;
            byte[] bArr = y3.c.f4554a;
            oVar.f2762n.D(j3);
        }
    }

    public final class c extends j4.b {
        public c() {
        }

        @Override // j4.b
        public IOException j(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // j4.b
        public void k() {
            o.this.e(e4.b.CANCEL);
            f fVar = o.this.f2762n;
            synchronized (fVar) {
                long j3 = fVar.f2696u;
                long j5 = fVar.t;
                if (j3 < j5) {
                    return;
                }
                fVar.t = j5 + 1;
                fVar.f2697w = System.nanoTime() + ((long) 1000000000);
                a4.c cVar = fVar.f2691n;
                String str = fVar.f2687i + " ping";
                cVar.c(new l(str, true, str, true, fVar), 0L);
            }
        }

        public final void l() throws SocketTimeoutException {
            if (i()) {
                throw new SocketTimeoutException("timeout");
            }
        }
    }

    public o(int i3, f fVar, boolean z4, boolean z5, x3.r rVar) {
        s.d.z(fVar, "connection");
        this.f2761m = i3;
        this.f2762n = fVar;
        this.f2754d = fVar.f2699y.a();
        ArrayDeque<x3.r> arrayDeque = new ArrayDeque<>();
        this.f2755e = arrayDeque;
        this.g = new b(fVar.f2698x.a(), z5);
        this.f2757h = new a(z4);
        this.f2758i = new c();
        this.f2759j = new c();
        if (rVar == null) {
            if (!h()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!h())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(rVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z4;
        boolean zI;
        byte[] bArr = y3.c.f4554a;
        synchronized (this) {
            b bVar = this.g;
            if (bVar.f2769j || !bVar.f2767h) {
                z4 = false;
                zI = i();
            } else {
                a aVar = this.f2757h;
                if (aVar.f2764h || aVar.g) {
                    z4 = true;
                }
                zI = i();
            }
        }
        if (z4) {
            c(e4.b.CANCEL, null);
        } else {
            if (zI) {
                return;
            }
            this.f2762n.B(this.f2761m);
        }
    }

    public final void b() throws IOException {
        a aVar = this.f2757h;
        if (aVar.g) {
            throw new IOException("stream closed");
        }
        if (aVar.f2764h) {
            throw new IOException("stream finished");
        }
        if (this.f2760k != null) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            e4.b bVar = this.f2760k;
            s.d.x(bVar);
            throw new t(bVar);
        }
    }

    public final void c(e4.b bVar, IOException iOException) {
        if (d(bVar, iOException)) {
            f fVar = this.f2762n;
            int i3 = this.f2761m;
            Objects.requireNonNull(fVar);
            fVar.E.E(i3, bVar);
        }
    }

    public final boolean d(e4.b bVar, IOException iOException) {
        byte[] bArr = y3.c.f4554a;
        synchronized (this) {
            if (this.f2760k != null) {
                return false;
            }
            if (this.g.f2769j && this.f2757h.f2764h) {
                return false;
            }
            this.f2760k = bVar;
            this.l = iOException;
            notifyAll();
            this.f2762n.B(this.f2761m);
            return true;
        }
    }

    public final void e(e4.b bVar) {
        if (d(bVar, null)) {
            this.f2762n.G(this.f2761m, bVar);
        }
    }

    public final synchronized e4.b f() {
        return this.f2760k;
    }

    public final w g() {
        synchronized (this) {
            if (!(this.f2756f || h())) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.f2757h;
    }

    public final boolean h() {
        return this.f2762n.f2685f == ((this.f2761m & 1) == 1);
    }

    public final synchronized boolean i() {
        if (this.f2760k != null) {
            return false;
        }
        b bVar = this.g;
        if (bVar.f2769j || bVar.f2767h) {
            a aVar = this.f2757h;
            if (aVar.f2764h || aVar.g) {
                if (this.f2756f) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void j(x3.r rVar, boolean z4) {
        boolean zI;
        s.d.z(rVar, "headers");
        byte[] bArr = y3.c.f4554a;
        synchronized (this) {
            if (this.f2756f && z4) {
                Objects.requireNonNull(this.g);
            } else {
                this.f2756f = true;
                this.f2755e.add(rVar);
            }
            if (z4) {
                this.g.f2769j = true;
            }
            zI = i();
            notifyAll();
        }
        if (zI) {
            return;
        }
        this.f2762n.B(this.f2761m);
    }

    public final synchronized void k(e4.b bVar) {
        if (this.f2760k == null) {
            this.f2760k = bVar;
            notifyAll();
        }
    }

    public final void l() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
