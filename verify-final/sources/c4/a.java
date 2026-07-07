package c4;

import j4.s;
import java.util.List;
import java.util.Objects;
import x3.a0;
import x3.k;
import x3.l;
import x3.q;
import x3.r;
import x3.t;
import x3.u;
import x3.w;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f1749a;

    public a(l lVar) {
        s.d.z(lVar, "cookieJar");
        this.f1749a = lVar;
    }

    @Override // x3.t
    public y a(t.a aVar) {
        boolean z4;
        a0 gVar;
        y yVar;
        boolean z5;
        a0 a0Var;
        f fVar = (f) aVar;
        x xVar = fVar.f1759f;
        Objects.requireNonNull(xVar);
        x.a aVar2 = new x.a(xVar);
        androidx.activity.result.d dVar = xVar.f4454e;
        if (dVar != null) {
            u uVarK = dVar.k();
            if (uVarK != null) {
                aVar2.b("Content-Type", uVarK.f4409a);
            }
            long j3 = dVar.j();
            if (j3 != -1) {
                aVar2.b("Content-Length", String.valueOf(j3));
                aVar2.c.c("Transfer-Encoding");
            } else {
                aVar2.b("Transfer-Encoding", "chunked");
                aVar2.c.c("Content-Length");
            }
        }
        if (xVar.f4453d.a("Host") == null) {
            aVar2.b("Host", y3.c.w(xVar.f4452b, false));
        }
        if (xVar.f4453d.a("Connection") == null) {
            aVar2.b("Connection", "Keep-Alive");
        }
        if (xVar.f4453d.a("Accept-Encoding") == null && xVar.f4453d.a("Range") == null) {
            aVar2.b("Accept-Encoding", "gzip");
            z4 = true;
        } else {
            z4 = false;
        }
        List<k> listI = this.f1749a.i(xVar.f4452b);
        if (!listI.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            for (Object obj : listI) {
                int i5 = i3 + 1;
                if (i3 < 0) {
                    s.d.e0();
                    throw null;
                }
                k kVar = (k) obj;
                if (i3 > 0) {
                    sb.append("; ");
                }
                sb.append(kVar.f4374a);
                sb.append('=');
                sb.append(kVar.f4375b);
                i3 = i5;
            }
            String string = sb.toString();
            s.d.y(string, "StringBuilder().apply(builderAction).toString()");
            aVar2.b("Cookie", string);
        }
        if (xVar.f4453d.a("User-Agent") == null) {
            aVar2.b("User-Agent", "okhttp/4.9.0");
        }
        y yVarB = fVar.b(aVar2.a());
        e.b(this.f1749a, xVar.f4452b, yVarB.f4464k);
        w wVar = yVarB.g;
        int i6 = yVarB.f4462i;
        String str = yVarB.f4461h;
        q qVar = yVarB.f4463j;
        r.a aVarC = yVarB.f4464k.c();
        a0 a0Var2 = yVarB.l;
        y yVar2 = yVarB.f4465m;
        y yVar3 = yVarB.f4466n;
        y yVar4 = yVarB.o;
        long j5 = yVarB.f4467p;
        long j6 = yVarB.f4468q;
        b4.c cVar = yVarB.f4469r;
        if (z4) {
            gVar = a0Var2;
            yVar = yVar2;
            z5 = true;
            if (w3.g.o0("gzip", y.y(yVarB, "Content-Encoding", null, 2), true) && e.a(yVarB) && (a0Var = yVarB.l) != null) {
                j4.l lVar = new j4.l(a0Var.B());
                r.a aVarC2 = yVarB.f4464k.c();
                aVarC2.c("Content-Encoding");
                aVarC2.c("Content-Length");
                r.a aVarC3 = aVarC2.b().c();
                gVar = new g(y.y(yVarB, "Content-Type", null, 2), -1L, new s(lVar));
                aVarC = aVarC3;
            } else {
                aVarC = aVarC;
            }
        } else {
            gVar = a0Var2;
            yVar = yVar2;
            z5 = true;
        }
        if (i6 < 0) {
            z5 = false;
        }
        if (!z5) {
            throw new IllegalStateException(("code < 0: " + i6).toString());
        }
        if (wVar == null) {
            throw new IllegalStateException("protocol == null".toString());
        }
        if (str != null) {
            return new y(xVar, wVar, str, i6, qVar, aVarC.b(), gVar, yVar, yVar3, yVar4, j5, j6, cVar);
        }
        throw new IllegalStateException("message == null".toString());
    }
}
