package x3;

import java.io.Closeable;
import java.util.Objects;
import x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f4446f;
    public final w g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q f4449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f4450k;
    public final a0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y f4451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final y f4452n;
    public final y o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f4453p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f4454q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b4.c f4455r;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public x f4456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w f4457b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f4458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public q f4459e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public r.a f4460f;
        public a0 g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public y f4461h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public y f4462i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public y f4463j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f4464k;
        public long l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public b4.c f4465m;

        public a() {
            this.c = -1;
            this.f4460f = new r.a();
        }

        public a(y yVar) {
            this.c = -1;
            this.f4456a = yVar.f4446f;
            this.f4457b = yVar.g;
            this.c = yVar.f4448i;
            this.f4458d = yVar.f4447h;
            this.f4459e = yVar.f4449j;
            this.f4460f = yVar.f4450k.c();
            this.g = yVar.l;
            this.f4461h = yVar.f4451m;
            this.f4462i = yVar.f4452n;
            this.f4463j = yVar.o;
            this.f4464k = yVar.f4453p;
            this.l = yVar.f4454q;
            this.f4465m = yVar.f4455r;
        }

        public y a() {
            int i3 = this.c;
            if (!(i3 >= 0)) {
                StringBuilder sbL = androidx.activity.result.a.l("code < 0: ");
                sbL.append(this.c);
                throw new IllegalStateException(sbL.toString().toString());
            }
            x xVar = this.f4456a;
            if (xVar == null) {
                throw new IllegalStateException("request == null".toString());
            }
            w wVar = this.f4457b;
            if (wVar == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            String str = this.f4458d;
            if (str != null) {
                return new y(xVar, wVar, str, i3, this.f4459e, this.f4460f.b(), this.g, this.f4461h, this.f4462i, this.f4463j, this.f4464k, this.l, this.f4465m);
            }
            throw new IllegalStateException("message == null".toString());
        }

        public a b(y yVar) {
            c("cacheResponse", yVar);
            this.f4462i = yVar;
            return this;
        }

        public final void c(String str, y yVar) {
            if (yVar != null) {
                if (!(yVar.l == null)) {
                    throw new IllegalArgumentException(androidx.activity.result.a.i(str, ".body != null").toString());
                }
                if (!(yVar.f4451m == null)) {
                    throw new IllegalArgumentException(androidx.activity.result.a.i(str, ".networkResponse != null").toString());
                }
                if (!(yVar.f4452n == null)) {
                    throw new IllegalArgumentException(androidx.activity.result.a.i(str, ".cacheResponse != null").toString());
                }
                if (!(yVar.o == null)) {
                    throw new IllegalArgumentException(androidx.activity.result.a.i(str, ".priorResponse != null").toString());
                }
            }
        }

        public a d(r rVar) {
            this.f4460f = rVar.c();
            return this;
        }

        public a e(String str) {
            s.d.z(str, "message");
            this.f4458d = str;
            return this;
        }

        public a f(w wVar) {
            s.d.z(wVar, "protocol");
            this.f4457b = wVar;
            return this;
        }

        public a g(x xVar) {
            s.d.z(xVar, "request");
            this.f4456a = xVar;
            return this;
        }
    }

    public y(x xVar, w wVar, String str, int i3, q qVar, r rVar, a0 a0Var, y yVar, y yVar2, y yVar3, long j3, long j5, b4.c cVar) {
        s.d.z(xVar, "request");
        s.d.z(wVar, "protocol");
        s.d.z(str, "message");
        s.d.z(rVar, "headers");
        this.f4446f = xVar;
        this.g = wVar;
        this.f4447h = str;
        this.f4448i = i3;
        this.f4449j = qVar;
        this.f4450k = rVar;
        this.l = a0Var;
        this.f4451m = yVar;
        this.f4452n = yVar2;
        this.o = yVar3;
        this.f4453p = j3;
        this.f4454q = j5;
        this.f4455r = cVar;
    }

    public static String y(y yVar, String str, String str2, int i3) {
        Objects.requireNonNull(yVar);
        String strA = yVar.f4450k.a(str);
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
        sbL.append(this.f4448i);
        sbL.append(", message=");
        sbL.append(this.f4447h);
        sbL.append(", url=");
        sbL.append(this.f4446f.f4438b);
        sbL.append('}');
        return sbL.toString();
    }
}
