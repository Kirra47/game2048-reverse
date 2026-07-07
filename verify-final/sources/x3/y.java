package x3;

import java.io.Closeable;
import java.util.Objects;
import x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f4460f;
    public final w g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f4463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f4464k;
    public final a0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y f4465m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final y f4466n;
    public final y o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f4467p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f4468q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b4.c f4469r;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public x f4470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w f4471b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f4472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public q f4473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public r.a f4474f;
        public a0 g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public y f4475h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public y f4476i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public y f4477j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f4478k;
        public long l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public b4.c f4479m;

        public a() {
            this.c = -1;
            this.f4474f = new r.a();
        }

        public a(y yVar) {
            this.c = -1;
            this.f4470a = yVar.f4460f;
            this.f4471b = yVar.g;
            this.c = yVar.f4462i;
            this.f4472d = yVar.f4461h;
            this.f4473e = yVar.f4463j;
            this.f4474f = yVar.f4464k.c();
            this.g = yVar.l;
            this.f4475h = yVar.f4465m;
            this.f4476i = yVar.f4466n;
            this.f4477j = yVar.o;
            this.f4478k = yVar.f4467p;
            this.l = yVar.f4468q;
            this.f4479m = yVar.f4469r;
        }

        public y a() {
            int i3 = this.c;
            if (!(i3 >= 0)) {
                StringBuilder sbL = androidx.activity.result.a.l("code < 0: ");
                sbL.append(this.c);
                throw new IllegalStateException(sbL.toString().toString());
            }
            x xVar = this.f4470a;
            if (xVar == null) {
                throw new IllegalStateException("request == null".toString());
            }
            w wVar = this.f4471b;
            if (wVar == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            String str = this.f4472d;
            if (str != null) {
                return new y(xVar, wVar, str, i3, this.f4473e, this.f4474f.b(), this.g, this.f4475h, this.f4476i, this.f4477j, this.f4478k, this.l, this.f4479m);
            }
            throw new IllegalStateException("message == null".toString());
        }

        public a b(y yVar) {
            c("cacheResponse", yVar);
            this.f4476i = yVar;
            return this;
        }

        public final void c(String str, y yVar) {
            if (yVar != null) {
                if (!(yVar.l == null)) {
                    throw new IllegalArgumentException(androidx.activity.result.a.i(str, ".body != null").toString());
                }
                if (!(yVar.f4465m == null)) {
                    throw new IllegalArgumentException(androidx.activity.result.a.i(str, ".networkResponse != null").toString());
                }
                if (!(yVar.f4466n == null)) {
                    throw new IllegalArgumentException(androidx.activity.result.a.i(str, ".cacheResponse != null").toString());
                }
                if (!(yVar.o == null)) {
                    throw new IllegalArgumentException(androidx.activity.result.a.i(str, ".priorResponse != null").toString());
                }
            }
        }

        public a d(r rVar) {
            this.f4474f = rVar.c();
            return this;
        }

        public a e(String str) {
            s.d.z(str, "message");
            this.f4472d = str;
            return this;
        }

        public a f(w wVar) {
            s.d.z(wVar, "protocol");
            this.f4471b = wVar;
            return this;
        }

        public a g(x xVar) {
            s.d.z(xVar, "request");
            this.f4470a = xVar;
            return this;
        }
    }

    public y(x xVar, w wVar, String str, int i3, q qVar, r rVar, a0 a0Var, y yVar, y yVar2, y yVar3, long j3, long j5, b4.c cVar) {
        s.d.z(xVar, "request");
        s.d.z(wVar, "protocol");
        s.d.z(str, "message");
        s.d.z(rVar, "headers");
        this.f4460f = xVar;
        this.g = wVar;
        this.f4461h = str;
        this.f4462i = i3;
        this.f4463j = qVar;
        this.f4464k = rVar;
        this.l = a0Var;
        this.f4465m = yVar;
        this.f4466n = yVar2;
        this.o = yVar3;
        this.f4467p = j3;
        this.f4468q = j5;
        this.f4469r = cVar;
    }

    public static String y(y yVar, String str, String str2, int i3) {
        Objects.requireNonNull(yVar);
        String strA = yVar.f4464k.a(str);
        if (strA != null) {
            return strA;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a0 a0Var = this.l;
        if (a0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        a0Var.close();
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Response{protocol=");
        sbL.append(this.g);
        sbL.append(", code=");
        sbL.append(this.f4462i);
        sbL.append(", message=");
        sbL.append(this.f4461h);
        sbL.append(", url=");
        sbL.append(this.f4460f.f4452b);
        sbL.append('}');
        return sbL.toString();
    }
}
