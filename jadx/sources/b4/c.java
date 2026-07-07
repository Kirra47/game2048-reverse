package b4;

import e4.t;
import j4.w;
import j4.y;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.Objects;
import x3.o;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f1636b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f1637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f1638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c4.d f1639f;

    public final class a extends j4.i {
        public boolean g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f1640h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1641i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f1642j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ c f1643k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, w wVar, long j3) {
            super(wVar);
            s.d.z(wVar, "delegate");
            this.f1643k = cVar;
            this.f1642j = j3;
        }

        @Override // j4.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f1641i) {
                return;
            }
            this.f1641i = true;
            long j3 = this.f1642j;
            if (j3 != -1 && this.f1640h != j3) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                this.f3253f.close();
                y(null);
            } catch (IOException e5) {
                throw y(e5);
            }
        }

        @Override // j4.w, java.io.Flushable
        public void flush() throws IOException {
            try {
                this.f3253f.flush();
            } catch (IOException e5) {
                throw y(e5);
            }
        }

        @Override // j4.w
        public void w(j4.e eVar, long j3) throws IOException {
            s.d.z(eVar, "source");
            if (!(!this.f1641i)) {
                throw new IllegalStateException("closed".toString());
            }
            long j5 = this.f1642j;
            if (j5 == -1 || this.f1640h + j3 <= j5) {
                try {
                    this.f3253f.w(eVar, j3);
                    this.f1640h += j3;
                    return;
                } catch (IOException e5) {
                    throw y(e5);
                }
            }
            StringBuilder sbL = androidx.activity.result.a.l("expected ");
            sbL.append(this.f1642j);
            sbL.append(" bytes but received ");
            sbL.append(this.f1640h + j3);
            throw new ProtocolException(sbL.toString());
        }

        public final <E extends IOException> E y(E e5) {
            if (this.g) {
                return e5;
            }
            this.g = true;
            return (E) this.f1643k.a(this.f1640h, false, true, e5);
        }
    }

    public final class b extends j4.j {
        public long g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1644h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1645i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1646j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f1647k;
        public final /* synthetic */ c l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, y yVar, long j3) {
            super(yVar);
            s.d.z(yVar, "delegate");
            this.l = cVar;
            this.f1647k = j3;
            this.f1644h = true;
            if (j3 == 0) {
                y(null);
            }
        }

        @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f1646j) {
                return;
            }
            this.f1646j = true;
            try {
                this.f3254f.close();
                y(null);
            } catch (IOException e5) {
                throw y(e5);
            }
        }

        @Override // j4.y
        public long g(j4.e eVar, long j3) throws IOException {
            s.d.z(eVar, "sink");
            if (!(!this.f1646j)) {
                throw new IllegalStateException("closed".toString());
            }
            try {
                long jG = this.f3254f.g(eVar, j3);
                if (this.f1644h) {
                    this.f1644h = false;
                    c cVar = this.l;
                    o oVar = cVar.f1637d;
                    e eVar2 = cVar.c;
                    Objects.requireNonNull(oVar);
                    s.d.z(eVar2, "call");
                }
                if (jG == -1) {
                    y(null);
                    return -1L;
                }
                long j5 = this.g + jG;
                long j6 = this.f1647k;
                if (j6 != -1 && j5 > j6) {
                    throw new ProtocolException("expected " + this.f1647k + " bytes but received " + j5);
                }
                this.g = j5;
                if (j5 == j6) {
                    y(null);
                }
                return jG;
            } catch (IOException e5) {
                throw y(e5);
            }
        }

        public final <E extends IOException> E y(E e5) {
            if (this.f1645i) {
                return e5;
            }
            this.f1645i = true;
            if (e5 == null && this.f1644h) {
                this.f1644h = false;
                c cVar = this.l;
                o oVar = cVar.f1637d;
                e eVar = cVar.c;
                Objects.requireNonNull(oVar);
                s.d.z(eVar, "call");
            }
            return (E) this.l.a(this.g, true, false, e5);
        }
    }

    public c(e eVar, o oVar, d dVar, c4.d dVar2) {
        s.d.z(oVar, "eventListener");
        this.c = eVar;
        this.f1637d = oVar;
        this.f1638e = dVar;
        this.f1639f = dVar2;
        this.f1636b = dVar2.h();
    }

    public final <E extends IOException> E a(long j3, boolean z4, boolean z5, E e5) {
        if (e5 != null) {
            e(e5);
        }
        if (z5) {
            o oVar = this.f1637d;
            e eVar = this.c;
            if (e5 != null) {
                oVar.b(eVar, e5);
            } else {
                Objects.requireNonNull(oVar);
                s.d.z(eVar, "call");
            }
        }
        if (z4) {
            if (e5 != null) {
                this.f1637d.c(this.c, e5);
            } else {
                o oVar2 = this.f1637d;
                e eVar2 = this.c;
                Objects.requireNonNull(oVar2);
                s.d.z(eVar2, "call");
            }
        }
        return (E) this.c.g(this, z5, z4, e5);
    }

    public final w b(x xVar, boolean z4) {
        this.f1635a = z4;
        androidx.activity.result.d dVar = xVar.f4440e;
        s.d.x(dVar);
        long j3 = dVar.j();
        o oVar = this.f1637d;
        e eVar = this.c;
        Objects.requireNonNull(oVar);
        s.d.z(eVar, "call");
        return new a(this, this.f1639f.e(xVar, j3), j3);
    }

    public final y.a c(boolean z4) throws IOException {
        try {
            y.a aVarG = this.f1639f.g(z4);
            if (aVarG != null) {
                aVarG.f4465m = this;
            }
            return aVarG;
        } catch (IOException e5) {
            this.f1637d.c(this.c, e5);
            e(e5);
            throw e5;
        }
    }

    public final void d() {
        o oVar = this.f1637d;
        e eVar = this.c;
        Objects.requireNonNull(oVar);
        s.d.z(eVar, "call");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r6 > 1) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(IOException iOException) {
        this.f1638e.c(iOException);
        i iVarH = this.f1639f.h();
        e eVar = this.c;
        synchronized (iVarH) {
            s.d.z(eVar, "call");
            if (iOException instanceof t) {
                if (((t) iOException).f2784f == e4.b.REFUSED_STREAM) {
                    int i3 = iVarH.f1683m + 1;
                    iVarH.f1683m = i3;
                } else {
                    if (((t) iOException).f2784f == e4.b.CANCEL && eVar.f1665r) {
                    }
                    iVarH.f1680i = true;
                }
                iVarH.f1682k++;
            } else if (!iVarH.j() || (iOException instanceof e4.a)) {
                iVarH.f1680i = true;
                if (iVarH.l == 0) {
                    iVarH.d(eVar.f1667u, iVarH.f1686q, iOException);
                    iVarH.f1682k++;
                }
            }
        }
    }
}
