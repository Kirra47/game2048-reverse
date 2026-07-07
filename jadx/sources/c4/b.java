package c4;

import b4.c;
import j4.r;
import j4.s;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.Objects;
import x3.a0;
import x3.o;
import x3.q;
import x3.r;
import x3.t;
import x3.w;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class b implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1736a;

    public b(boolean z4) {
        this.f1736a = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0241  */
    @Override // x3.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y a(t.a aVar) throws Throwable {
        boolean z4;
        int i3;
        y yVar;
        Long lValueOf;
        int i5;
        a0 a0Var;
        y.a aVarC;
        f fVar = (f) aVar;
        b4.c cVar = fVar.f1744e;
        s.d.x(cVar);
        x xVar = fVar.f1745f;
        androidx.activity.result.d dVar = xVar.f4440e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            o oVar = cVar.f1637d;
            b4.e eVar = cVar.c;
            Objects.requireNonNull(oVar);
            s.d.z(eVar, "call");
            cVar.f1639f.c(xVar);
            o oVar2 = cVar.f1637d;
            b4.e eVar2 = cVar.c;
            Objects.requireNonNull(oVar2);
            s.d.z(eVar2, "call");
            y.a aVarC2 = null;
            if (!s.d.X(xVar.c) || dVar == null) {
                cVar.c.g(cVar, true, false, null);
                z4 = true;
            } else {
                if (w3.g.o0("100-continue", xVar.f4439d.a("Expect"), true)) {
                    try {
                        cVar.f1639f.f();
                        aVarC = cVar.c(true);
                        cVar.d();
                        z4 = false;
                    } catch (IOException e5) {
                        o oVar3 = cVar.f1637d;
                        b4.e eVar3 = cVar.c;
                        Objects.requireNonNull(oVar3);
                        s.d.z(eVar3, "call");
                        cVar.e(e5);
                        throw e5;
                    }
                } else {
                    z4 = true;
                    aVarC = null;
                }
                if (aVarC == null) {
                    j4.f fVarR = s.d.r(cVar.b(xVar, false));
                    dVar.s(fVarR);
                    ((r) fVarR).close();
                } else {
                    cVar.c.g(cVar, true, false, null);
                    if (!cVar.f1636b.j()) {
                        cVar.f1639f.h().l();
                    }
                }
                aVarC2 = aVarC;
            }
            try {
                cVar.f1639f.d();
                if (aVarC2 == null) {
                    aVarC2 = cVar.c(false);
                    s.d.x(aVarC2);
                    if (z4) {
                        cVar.d();
                        z4 = false;
                    }
                }
                aVarC2.g(xVar);
                aVarC2.f4459e = cVar.f1636b.f1676d;
                aVarC2.f4464k = jCurrentTimeMillis;
                aVarC2.l = System.currentTimeMillis();
                y yVarA = aVarC2.a();
                int i6 = yVarA.f4448i;
                if (i6 == 100) {
                    y.a aVarC3 = cVar.c(false);
                    s.d.x(aVarC3);
                    if (z4) {
                        cVar.d();
                    }
                    aVarC3.g(xVar);
                    aVarC3.f4459e = cVar.f1636b.f1676d;
                    aVarC3.f4464k = jCurrentTimeMillis;
                    aVarC3.l = System.currentTimeMillis();
                    yVarA = aVarC3.a();
                    i6 = yVarA.f4448i;
                }
                o oVar4 = cVar.f1637d;
                b4.e eVar4 = cVar.c;
                Objects.requireNonNull(oVar4);
                s.d.z(eVar4, "call");
                if (this.f1736a && i6 == 101) {
                    x xVar2 = yVarA.f4446f;
                    w wVar = yVarA.g;
                    int i7 = yVarA.f4448i;
                    String str = yVarA.f4447h;
                    q qVar = yVarA.f4449j;
                    r.a aVarC4 = yVarA.f4450k.c();
                    y yVar2 = yVarA.f4451m;
                    y yVar3 = yVarA.f4452n;
                    y yVar4 = yVarA.o;
                    long j3 = yVarA.f4453p;
                    i3 = i6;
                    long j5 = yVarA.f4454q;
                    b4.c cVar2 = yVarA.f4455r;
                    a0 a0Var2 = y3.c.c;
                    if (!(i7 >= 0)) {
                        throw new IllegalStateException(androidx.activity.result.a.f("code < 0: ", i7).toString());
                    }
                    if (xVar2 == null) {
                        throw new IllegalStateException("request == null".toString());
                    }
                    if (wVar == null) {
                        throw new IllegalStateException("protocol == null".toString());
                    }
                    if (str == null) {
                        throw new IllegalStateException("message == null".toString());
                    }
                    yVar = new y(xVar2, wVar, str, i7, qVar, aVarC4.b(), a0Var2, yVar2, yVar3, yVar4, j3, j5, cVar2);
                } else {
                    i3 = i6;
                    x xVar3 = yVarA.f4446f;
                    w wVar2 = yVarA.g;
                    int i8 = yVarA.f4448i;
                    String str2 = yVarA.f4447h;
                    q qVar2 = yVarA.f4449j;
                    r.a aVarC5 = yVarA.f4450k.c();
                    y yVar5 = yVarA.f4451m;
                    y yVar6 = yVarA.f4452n;
                    y yVar7 = yVarA.o;
                    long j6 = yVarA.f4453p;
                    long j7 = yVarA.f4454q;
                    b4.c cVar3 = yVarA.f4455r;
                    try {
                        String strY = y.y(yVarA, "Content-Type", null, 2);
                        long jB = cVar.f1639f.b(yVarA);
                        g gVar = new g(strY, jB, new s(new c.b(cVar, cVar.f1639f.a(yVarA), jB)));
                        if (!(i8 >= 0)) {
                            throw new IllegalStateException(androidx.activity.result.a.f("code < 0: ", i8).toString());
                        }
                        if (xVar3 == null) {
                            throw new IllegalStateException("request == null".toString());
                        }
                        if (wVar2 == null) {
                            throw new IllegalStateException("protocol == null".toString());
                        }
                        if (str2 == null) {
                            throw new IllegalStateException("message == null".toString());
                        }
                        yVar = new y(xVar3, wVar2, str2, i8, qVar2, aVarC5.b(), gVar, yVar5, yVar6, yVar7, j6, j7, cVar3);
                    } catch (IOException e6) {
                        o oVar5 = cVar.f1637d;
                        b4.e eVar5 = cVar.c;
                        Objects.requireNonNull(oVar5);
                        s.d.z(eVar5, "call");
                        cVar.e(e6);
                        throw e6;
                    }
                }
                if (!w3.g.o0("close", yVar.f4446f.f4439d.a("Connection"), true)) {
                    lValueOf = null;
                    if (w3.g.o0("close", y.y(yVar, "Connection", null, 2), true)) {
                    }
                    i5 = i3;
                    if (i5 != 204 || i5 == 205) {
                        a0Var = yVar.l;
                        if ((a0Var == null ? a0Var.z() : -1L) > 0) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("HTTP ");
                            sb.append(i5);
                            sb.append(" had non-zero Content-Length: ");
                            a0 a0Var3 = yVar.l;
                            if (a0Var3 != null) {
                                lValueOf = Long.valueOf(a0Var3.z());
                            }
                            sb.append(lValueOf);
                            throw new ProtocolException(sb.toString());
                        }
                    }
                    return yVar;
                }
                lValueOf = null;
                cVar.f1639f.h().l();
                i5 = i3;
                if (i5 != 204) {
                    a0Var = yVar.l;
                    if ((a0Var == null ? a0Var.z() : -1L) > 0) {
                    }
                }
                return yVar;
            } catch (IOException e7) {
                o oVar6 = cVar.f1637d;
                b4.e eVar6 = cVar.c;
                Objects.requireNonNull(oVar6);
                s.d.z(eVar6, "call");
                cVar.e(e7);
                throw e7;
            }
        } catch (IOException e8) {
            o oVar7 = cVar.f1637d;
            b4.e eVar7 = cVar.c;
            Objects.requireNonNull(oVar7);
            s.d.z(eVar7, "call");
            cVar.e(e8);
            throw e8;
        }
    }
}
