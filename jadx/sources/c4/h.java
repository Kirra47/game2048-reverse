package c4;

import b4.l;
import b4.m;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import n3.j;
import x3.a0;
import x3.b0;
import x3.q;
import x3.r;
import x3.s;
import x3.t;
import x3.v;
import x3.w;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class h implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f1750a;

    public h(v vVar) {
        s.d.z(vVar, "client");
        this.f1750a = vVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [b4.e] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [b4.e] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v38, types: [b4.e] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [b4.e] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [b4.e] */
    /* JADX WARN: Type inference failed for: r3v1, types: [b4.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r48v0, types: [c4.h] */
    @Override // x3.t
    public y a(t.a aVar) throws Throwable {
        List list;
        int i3;
        ?? r12;
        ?? r16;
        f fVar;
        ?? r162;
        b4.c cVar;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        x3.f fVar2;
        ?? r13 = this;
        f fVar3 = (f) aVar;
        x xVar = fVar3.f1745f;
        ?? r32 = fVar3.f1742b;
        boolean z4 = true;
        List list2 = j.f3469f;
        int i5 = 0;
        y yVar = null;
        x xVarB = xVar;
        boolean z5 = true;
        while (true) {
            Objects.requireNonNull(r32);
            s.d.z(xVarB, "request");
            if (!(r32.f1662n == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            synchronized (r32) {
                try {
                    try {
                        if (!(r32.f1663p ^ z4)) {
                            throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                        }
                        if (!(r32.o ^ z4)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r13 = r32;
                }
            }
            if (z5) {
                b4.j jVar = r32.f1656f;
                s sVar = xVarB.f4438b;
                if (sVar.f4380a) {
                    v vVar = r32.f1667u;
                    SSLSocketFactory sSLSocketFactory2 = vVar.t;
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("CLEARTEXT-only client");
                    }
                    HostnameVerifier hostnameVerifier2 = vVar.f4410x;
                    fVar2 = vVar.f4411y;
                    sSLSocketFactory = sSLSocketFactory2;
                    hostnameVerifier = hostnameVerifier2;
                } else {
                    sSLSocketFactory = null;
                    hostnameVerifier = null;
                    fVar2 = null;
                }
                String str = sVar.f4383e;
                int i6 = sVar.f4384f;
                v vVar2 = r32.f1667u;
                list = list2;
                i3 = i5;
                x3.a aVar2 = aVar;
                x3.a aVar3 = new x3.a(str, i6, vVar2.f4404p, vVar2.f4407s, sSLSocketFactory, hostnameVerifier, fVar2, vVar2.f4406r, null, vVar2.f4409w, vVar2.v, vVar2.f4405q);
                r32.f1660k = new b4.d(jVar, aVar2, r32, r32.g);
                r12 = aVar2;
            } else {
                list = list2;
                i3 = i5;
                r12 = r13;
            }
            try {
                if (r32.f1665r) {
                    throw new IOException("Canceled");
                }
                try {
                    y yVarB = fVar3.b(xVarB);
                    if (yVar != null) {
                        try {
                            x xVar2 = yVarB.f4446f;
                            w wVar = yVarB.g;
                            int i7 = yVarB.f4448i;
                            String str2 = yVarB.f4447h;
                            q qVar = yVarB.f4449j;
                            r.a aVarC = yVarB.f4450k.c();
                            a0 a0Var = yVarB.l;
                            y yVar2 = yVarB.f4451m;
                            y yVar3 = yVarB.f4452n;
                            long j3 = yVarB.f4453p;
                            f fVar4 = fVar3;
                            r16 = r32;
                            try {
                                long j5 = yVarB.f4454q;
                                b4.c cVar2 = yVarB.f4455r;
                                fVar = fVar4;
                                x xVar3 = yVar.f4446f;
                                w wVar2 = yVar.g;
                                int i8 = yVar.f4448i;
                                String str3 = yVar.f4447h;
                                q qVar2 = yVar.f4449j;
                                r.a aVarC2 = yVar.f4450k.c();
                                y yVar4 = yVar.f4451m;
                                y yVar5 = yVar.f4452n;
                                y yVar6 = yVar.o;
                                long j6 = yVar.f4453p;
                                long j7 = yVar.f4454q;
                                b4.c cVar3 = yVar.f4455r;
                                if (!(i8 >= 0)) {
                                    throw new IllegalStateException(("code < 0: " + i8).toString());
                                }
                                if (xVar3 == null) {
                                    throw new IllegalStateException("request == null".toString());
                                }
                                if (wVar2 == null) {
                                    throw new IllegalStateException("protocol == null".toString());
                                }
                                if (str3 == null) {
                                    throw new IllegalStateException("message == null".toString());
                                }
                                y yVar7 = new y(xVar3, wVar2, str3, i8, qVar2, aVarC2.b(), null, yVar4, yVar5, yVar6, j6, j7, cVar3);
                                if (!(yVar7.l == null)) {
                                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                                }
                                if (!(i7 >= 0)) {
                                    throw new IllegalStateException(("code < 0: " + i7).toString());
                                }
                                if (xVar2 == null) {
                                    throw new IllegalStateException("request == null".toString());
                                }
                                if (wVar == null) {
                                    throw new IllegalStateException("protocol == null".toString());
                                }
                                if (str2 == null) {
                                    throw new IllegalStateException("message == null".toString());
                                }
                                yVarB = new y(xVar2, wVar, str2, i7, qVar, aVarC.b(), a0Var, yVar2, yVar3, yVar7, j3, j5, cVar2);
                                r162 = r16;
                            } catch (Throwable th3) {
                                th = th3;
                                r12 = r16;
                                r12.e(true);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r16 = r32;
                        }
                    } else {
                        fVar = fVar3;
                        r162 = r32;
                    }
                    yVar = yVarB;
                    r12 = r162;
                    try {
                        cVar = r12.f1662n;
                        try {
                            xVarB = b(yVar, cVar);
                        } catch (Throwable th5) {
                            th = th5;
                            r12.e(true);
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r12.e(true);
                        throw th;
                    }
                } catch (l e5) {
                    f fVar5 = fVar3;
                    ?? r14 = r32;
                    List list3 = list;
                    if (!c(e5.f1693f, r14, xVarB, false)) {
                        IOException iOException = e5.g;
                        y3.c.A(iOException, list3);
                        throw iOException;
                    }
                    IOException iOException2 = e5.g;
                    s.d.z(list3, "$this$plus");
                    ArrayList arrayList = new ArrayList(list3.size() + 1);
                    arrayList.addAll(list3);
                    arrayList.add(iOException2);
                    r14.e(true);
                    list2 = arrayList;
                    i5 = i3;
                    z5 = false;
                    z4 = true;
                    r32 = r14;
                    r13 = this;
                    fVar3 = fVar5;
                } catch (IOException e6) {
                    f fVar6 = fVar3;
                    ?? r15 = r32;
                    if (!c(e6, r15, xVarB, !(e6 instanceof e4.a))) {
                        y3.c.A(e6, list);
                        throw e6;
                    }
                    List list4 = list;
                    s.d.z(list4, "$this$plus");
                    z4 = true;
                    ArrayList arrayList2 = new ArrayList(list4.size() + 1);
                    arrayList2.addAll(list4);
                    arrayList2.add(e6);
                    r15.e(true);
                    list2 = arrayList2;
                    r32 = r15;
                    r13 = this;
                    fVar3 = fVar6;
                    i5 = i3;
                    z5 = false;
                }
                if (xVarB == null) {
                    if (cVar != null && cVar.f1635a) {
                        if (!(!r12.f1661m)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        r12.f1661m = true;
                        r12.f1657h.i();
                    }
                    r12.e(false);
                    return yVar;
                }
                a0 a0Var2 = yVar.l;
                if (a0Var2 != null) {
                    y3.c.d(a0Var2);
                }
                i5 = i3 + 1;
                if (i5 > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i5);
                }
                r12.e(true);
                r32 = r12;
                r13 = this;
                fVar3 = fVar;
                list2 = list;
                z5 = true;
                z4 = true;
            } catch (Throwable th7) {
                th = th7;
                r12 = r32;
            }
        }
    }

    public final x b(y yVar, b4.c cVar) throws ProtocolException {
        String strY;
        s.a aVar;
        b4.i iVar;
        androidx.activity.result.d dVar = null;
        b0 b0Var = (cVar == null || (iVar = cVar.f1636b) == null) ? null : iVar.f1686q;
        int i3 = yVar.f4448i;
        String str = yVar.f4446f.c;
        if (i3 != 307 && i3 != 308) {
            if (i3 == 401) {
                return this.f1750a.l.a(b0Var, yVar);
            }
            if (i3 == 421) {
                if (cVar == null || !(!s.d.q(cVar.f1638e.f1653h.f4300a.f4383e, cVar.f1636b.f1686q.f4309a.f4300a.f4383e))) {
                    return null;
                }
                b4.i iVar2 = cVar.f1636b;
                synchronized (iVar2) {
                    iVar2.f1681j = true;
                }
                return yVar.f4446f;
            }
            if (i3 == 503) {
                y yVar2 = yVar.o;
                if ((yVar2 == null || yVar2.f4448i != 503) && d(yVar, Integer.MAX_VALUE) == 0) {
                    return yVar.f4446f;
                }
                return null;
            }
            if (i3 == 407) {
                s.d.x(b0Var);
                if (b0Var.f4310b.type() == Proxy.Type.HTTP) {
                    return this.f1750a.f4406r.a(b0Var, yVar);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (i3 == 408) {
                if (!this.f1750a.f4401k) {
                    return null;
                }
                y yVar3 = yVar.o;
                if ((yVar3 == null || yVar3.f4448i != 408) && d(yVar, 0) <= 0) {
                    return yVar.f4446f;
                }
                return null;
            }
            switch (i3) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.f1750a.f4402m || (strY = y.y(yVar, "Location", null, 2)) == null) {
            return null;
        }
        s sVar = yVar.f4446f.f4438b;
        Objects.requireNonNull(sVar);
        try {
            aVar = new s.a();
            aVar.d(sVar, strY);
        } catch (IllegalArgumentException unused) {
            aVar = null;
        }
        s sVarA = aVar != null ? aVar.a() : null;
        if (sVarA == null) {
            return null;
        }
        if (!s.d.q(sVarA.f4381b, yVar.f4446f.f4438b.f4381b) && !this.f1750a.f4403n) {
            return null;
        }
        x xVar = yVar.f4446f;
        Objects.requireNonNull(xVar);
        x.a aVar2 = new x.a(xVar);
        if (s.d.X(str)) {
            int i5 = yVar.f4448i;
            boolean z4 = s.d.q(str, "PROPFIND") || i5 == 308 || i5 == 307;
            if ((true ^ s.d.q(str, "PROPFIND")) && i5 != 308 && i5 != 307) {
                str = "GET";
            } else if (z4) {
                dVar = yVar.f4446f.f4440e;
            }
            aVar2.c(str, dVar);
            if (!z4) {
                aVar2.c.c("Transfer-Encoding");
                aVar2.c.c("Content-Length");
                aVar2.c.c("Content-Type");
            }
        }
        if (!y3.c.a(yVar.f4446f.f4438b, sVarA)) {
            aVar2.c.c("Authorization");
        }
        aVar2.d(sVarA);
        return aVar2.a();
    }

    public final boolean c(IOException iOException, b4.e eVar, x xVar, boolean z4) {
        boolean zA;
        m mVar;
        b4.i iVar;
        if (!this.f1750a.f4401k) {
            return false;
        }
        if (z4 && (iOException instanceof FileNotFoundException)) {
            return false;
        }
        if (!(!(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? ((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) : !((iOException instanceof SocketTimeoutException) && !z4)))) {
            return false;
        }
        b4.d dVar = eVar.f1660k;
        s.d.x(dVar);
        int i3 = dVar.c;
        if (i3 == 0 && dVar.f1650d == 0 && dVar.f1651e == 0) {
            zA = false;
        } else if (dVar.f1652f != null) {
            zA = true;
        } else {
            b0 b0Var = null;
            if (i3 <= 1 && dVar.f1650d <= 1 && dVar.f1651e <= 0 && (iVar = dVar.f1654i.l) != null) {
                synchronized (iVar) {
                    if (iVar.f1682k == 0 && y3.c.a(iVar.f1686q.f4309a.f4300a, dVar.f1653h.f4300a)) {
                        b0Var = iVar.f1686q;
                    }
                }
            }
            if (b0Var != null) {
                dVar.f1652f = b0Var;
            } else {
                m.a aVar = dVar.f1648a;
                if ((aVar == null || !aVar.a()) && (mVar = dVar.f1649b) != null) {
                    zA = mVar.a();
                }
            }
            zA = true;
        }
        return zA;
    }

    public final int d(y yVar, int i3) {
        String strY = y.y(yVar, "Retry-After", null, 2);
        if (strY == null) {
            return i3;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        s.d.y(patternCompile, "Pattern.compile(pattern)");
        if (!patternCompile.matcher(strY).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strY);
        s.d.y(numValueOf, "Integer.valueOf(header)");
        return numValueOf.intValue();
    }
}
