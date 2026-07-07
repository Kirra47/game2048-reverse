package d4;

import b4.i;
import j4.g;
import j4.k;
import j4.w;
import j4.y;
import j4.z;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import w3.j;
import x3.l;
import x3.r;
import x3.s;
import x3.v;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c4.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d4.a f2592b;
    public r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f2593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f2594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f2595f;
    public final j4.f g;

    public abstract class a implements y {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final k f2596f;
        public boolean g;

        public a() {
            this.f2596f = new k(b.this.f2595f.c());
        }

        @Override // j4.y
        public z c() {
            return this.f2596f;
        }

        @Override // j4.y
        public long g(j4.e eVar, long j3) throws IOException {
            try {
                return b.this.f2595f.g(eVar, j3);
            } catch (IOException e5) {
                b.this.f2594e.l();
                y();
                throw e5;
            }
        }

        public final void y() {
            b bVar = b.this;
            int i3 = bVar.f2591a;
            if (i3 == 6) {
                return;
            }
            if (i3 == 5) {
                b.i(bVar, this.f2596f);
                b.this.f2591a = 6;
            } else {
                StringBuilder sbL = androidx.activity.result.a.l("state: ");
                sbL.append(b.this.f2591a);
                throw new IllegalStateException(sbL.toString());
            }
        }
    }

    /* JADX INFO: renamed from: d4.b$b, reason: collision with other inner class name */
    public final class C0032b implements w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final k f2598f;
        public boolean g;

        public C0032b() {
            this.f2598f = new k(b.this.g.c());
        }

        @Override // j4.w
        public z c() {
            return this.f2598f;
        }

        @Override // j4.w, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.g) {
                return;
            }
            this.g = true;
            b.this.g.q("0\r\n\r\n");
            b.i(b.this, this.f2598f);
            b.this.f2591a = 3;
        }

        @Override // j4.w, java.io.Flushable
        public synchronized void flush() {
            if (this.g) {
                return;
            }
            b.this.g.flush();
        }

        @Override // j4.w
        public void w(j4.e eVar, long j3) {
            s.d.z(eVar, "source");
            if (!(!this.g)) {
                throw new IllegalStateException("closed".toString());
            }
            if (j3 == 0) {
                return;
            }
            b.this.g.e(j3);
            b.this.g.q("\r\n");
            b.this.g.w(eVar, j3);
            b.this.g.q("\r\n");
        }
    }

    public final class c extends a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f2600i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2601j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final s f2602k;
        public final /* synthetic */ b l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, s sVar) {
            super();
            s.d.z(sVar, "url");
            this.l = bVar;
            this.f2602k = sVar;
            this.f2600i = -1L;
            this.f2601j = true;
        }

        @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.g) {
                return;
            }
            if (this.f2601j && !y3.c.h(this, 100, TimeUnit.MILLISECONDS)) {
                this.l.f2594e.l();
                y();
            }
            this.g = true;
        }

        @Override // d4.b.a, j4.y
        public long g(j4.e eVar, long j3) throws IOException {
            s.d.z(eVar, "sink");
            boolean z4 = true;
            if (!(j3 >= 0)) {
                throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
            }
            if (!(!this.g)) {
                throw new IllegalStateException("closed".toString());
            }
            if (!this.f2601j) {
                return -1L;
            }
            long j5 = this.f2600i;
            if (j5 == 0 || j5 == -1) {
                if (j5 != -1) {
                    this.l.f2595f.o();
                }
                try {
                    this.f2600i = this.l.f2595f.u();
                    String strO = this.l.f2595f.o();
                    if (strO == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    String string = j.K0(strO).toString();
                    if (this.f2600i >= 0) {
                        if (string.length() <= 0) {
                            z4 = false;
                        }
                        if (!z4 || w3.g.v0(string, ";", false, 2)) {
                            if (this.f2600i == 0) {
                                this.f2601j = false;
                                b bVar = this.l;
                                bVar.c = bVar.f2592b.a();
                                v vVar = this.l.f2593d;
                                s.d.x(vVar);
                                l lVar = vVar.o;
                                s sVar = this.f2602k;
                                r rVar = this.l.c;
                                s.d.x(rVar);
                                c4.e.b(lVar, sVar, rVar);
                                y();
                            }
                            if (!this.f2601j) {
                                return -1L;
                            }
                        }
                    }
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f2600i + string + '\"');
                } catch (NumberFormatException e5) {
                    throw new ProtocolException(e5.getMessage());
                }
            }
            long jG = super.g(eVar, Math.min(j3, this.f2600i));
            if (jG != -1) {
                this.f2600i -= jG;
                return jG;
            }
            this.l.f2594e.l();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            y();
            throw protocolException;
        }
    }

    public final class d extends a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f2603i;

        public d(long j3) {
            super();
            this.f2603i = j3;
            if (j3 == 0) {
                y();
            }
        }

        @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.g) {
                return;
            }
            if (this.f2603i != 0 && !y3.c.h(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.f2594e.l();
                y();
            }
            this.g = true;
        }

        @Override // d4.b.a, j4.y
        public long g(j4.e eVar, long j3) throws IOException {
            s.d.z(eVar, "sink");
            if (!(j3 >= 0)) {
                throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
            }
            if (!(!this.g)) {
                throw new IllegalStateException("closed".toString());
            }
            long j5 = this.f2603i;
            if (j5 == 0) {
                return -1L;
            }
            long jG = super.g(eVar, Math.min(j5, j3));
            if (jG == -1) {
                b.this.f2594e.l();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                y();
                throw protocolException;
            }
            long j6 = this.f2603i - jG;
            this.f2603i = j6;
            if (j6 == 0) {
                y();
            }
            return jG;
        }
    }

    public final class e implements w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final k f2605f;
        public boolean g;

        public e() {
            this.f2605f = new k(b.this.g.c());
        }

        @Override // j4.w
        public z c() {
            return this.f2605f;
        }

        @Override // j4.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.g) {
                return;
            }
            this.g = true;
            b.i(b.this, this.f2605f);
            b.this.f2591a = 3;
        }

        @Override // j4.w, java.io.Flushable
        public void flush() {
            if (this.g) {
                return;
            }
            b.this.g.flush();
        }

        @Override // j4.w
        public void w(j4.e eVar, long j3) {
            s.d.z(eVar, "source");
            if (!(!this.g)) {
                throw new IllegalStateException("closed".toString());
            }
            y3.c.c(eVar.g, 0L, j3);
            b.this.g.w(eVar, j3);
        }
    }

    public final class f extends a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2607i;

        public f(b bVar) {
            super();
        }

        @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.g) {
                return;
            }
            if (!this.f2607i) {
                y();
            }
            this.g = true;
        }

        @Override // d4.b.a, j4.y
        public long g(j4.e eVar, long j3) throws IOException {
            s.d.z(eVar, "sink");
            if (!(j3 >= 0)) {
                throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
            }
            if (!(!this.g)) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.f2607i) {
                return -1L;
            }
            long jG = super.g(eVar, j3);
            if (jG != -1) {
                return jG;
            }
            this.f2607i = true;
            y();
            return -1L;
        }
    }

    public b(v vVar, i iVar, g gVar, j4.f fVar) {
        this.f2593d = vVar;
        this.f2594e = iVar;
        this.f2595f = gVar;
        this.g = fVar;
        this.f2592b = new d4.a(gVar);
    }

    public static final void i(b bVar, k kVar) {
        Objects.requireNonNull(bVar);
        z zVar = kVar.f3269e;
        kVar.f3269e = z.f3295d;
        zVar.a();
        zVar.b();
    }

    @Override // c4.d
    public y a(x3.y yVar) {
        if (!c4.e.a(yVar)) {
            return j(0L);
        }
        if (w3.g.o0("chunked", x3.y.y(yVar, "Transfer-Encoding", null, 2), true)) {
            s sVar = yVar.f4460f.f4452b;
            if (this.f2591a == 4) {
                this.f2591a = 5;
                return new c(this, sVar);
            }
            StringBuilder sbL = androidx.activity.result.a.l("state: ");
            sbL.append(this.f2591a);
            throw new IllegalStateException(sbL.toString().toString());
        }
        long jK = y3.c.k(yVar);
        if (jK != -1) {
            return j(jK);
        }
        if (this.f2591a == 4) {
            this.f2591a = 5;
            this.f2594e.l();
            return new f(this);
        }
        StringBuilder sbL2 = androidx.activity.result.a.l("state: ");
        sbL2.append(this.f2591a);
        throw new IllegalStateException(sbL2.toString().toString());
    }

    @Override // c4.d
    public long b(x3.y yVar) {
        if (!c4.e.a(yVar)) {
            return 0L;
        }
        if (w3.g.o0("chunked", x3.y.y(yVar, "Transfer-Encoding", null, 2), true)) {
            return -1L;
        }
        return y3.c.k(yVar);
    }

    @Override // c4.d
    public void c(x xVar) {
        Proxy.Type type = this.f2594e.f1700q.f4324b.type();
        s.d.y(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append(xVar.c);
        sb.append(' ');
        s sVar = xVar.f4452b;
        if (!sVar.f4394a && type == Proxy.Type.HTTP) {
            sb.append(sVar);
        } else {
            String strB = sVar.b();
            String strD = sVar.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        s.d.y(string, "StringBuilder().apply(builderAction).toString()");
        k(xVar.f4453d, string);
    }

    @Override // c4.d
    public void cancel() {
        Socket socket = this.f2594e.f1689b;
        if (socket != null) {
            y3.c.e(socket);
        }
    }

    @Override // c4.d
    public void d() {
        this.g.flush();
    }

    @Override // c4.d
    public w e(x xVar, long j3) {
        if (w3.g.o0("chunked", xVar.f4453d.a("Transfer-Encoding"), true)) {
            if (this.f2591a == 1) {
                this.f2591a = 2;
                return new C0032b();
            }
            StringBuilder sbL = androidx.activity.result.a.l("state: ");
            sbL.append(this.f2591a);
            throw new IllegalStateException(sbL.toString().toString());
        }
        if (j3 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f2591a == 1) {
            this.f2591a = 2;
            return new e();
        }
        StringBuilder sbL2 = androidx.activity.result.a.l("state: ");
        sbL2.append(this.f2591a);
        throw new IllegalStateException(sbL2.toString().toString());
    }

    @Override // c4.d
    public void f() {
        this.g.flush();
    }

    @Override // c4.d
    public y.a g(boolean z4) throws IOException {
        int i3 = this.f2591a;
        boolean z5 = true;
        if (i3 != 1 && i3 != 3) {
            z5 = false;
        }
        if (!z5) {
            StringBuilder sbL = androidx.activity.result.a.l("state: ");
            sbL.append(this.f2591a);
            throw new IllegalStateException(sbL.toString().toString());
        }
        try {
            c4.i iVarA = c4.i.a(this.f2592b.b());
            y.a aVar = new y.a();
            aVar.f(iVarA.f1765a);
            aVar.c = iVarA.f1766b;
            aVar.e(iVarA.c);
            aVar.d(this.f2592b.a());
            if (z4 && iVarA.f1766b == 100) {
                return null;
            }
            if (iVarA.f1766b == 100) {
                this.f2591a = 3;
                return aVar;
            }
            this.f2591a = 4;
            return aVar;
        } catch (EOFException e5) {
            throw new IOException(androidx.activity.result.a.i("unexpected end of stream on ", this.f2594e.f1700q.f4323a.f4314a.f()), e5);
        }
    }

    @Override // c4.d
    public i h() {
        return this.f2594e;
    }

    public final j4.y j(long j3) {
        if (this.f2591a == 4) {
            this.f2591a = 5;
            return new d(j3);
        }
        StringBuilder sbL = androidx.activity.result.a.l("state: ");
        sbL.append(this.f2591a);
        throw new IllegalStateException(sbL.toString().toString());
    }

    public final void k(r rVar, String str) {
        s.d.z(rVar, "headers");
        s.d.z(str, "requestLine");
        if (!(this.f2591a == 0)) {
            StringBuilder sbL = androidx.activity.result.a.l("state: ");
            sbL.append(this.f2591a);
            throw new IllegalStateException(sbL.toString().toString());
        }
        this.g.q(str).q("\r\n");
        int size = rVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.g.q(rVar.b(i3)).q(": ").q(rVar.d(i3)).q("\r\n");
        }
        this.g.q("\r\n");
        this.f2591a = 1;
    }
}
