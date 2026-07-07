package b4;

import d4.b;
import e4.f;
import e4.o;
import e4.p;
import e4.s;
import f4.h;
import j4.z;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import x3.b0;
import x3.q;
import x3.r;
import x3.v;
import x3.w;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f.c implements x3.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Socket f1689b;
    public Socket c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f1690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w f1691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e4.f f1692f;
    public j4.g g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j4.f f1693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1696k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1697m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1698n;
    public final List<Reference<e>> o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1699p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b0 f1700q;

    public i(j jVar, b0 b0Var) {
        s.d.z(jVar, "connectionPool");
        s.d.z(b0Var, "route");
        this.f1700q = b0Var;
        this.f1698n = 1;
        this.o = new ArrayList();
        this.f1699p = Long.MAX_VALUE;
    }

    @Override // e4.f.c
    public synchronized void a(e4.f fVar, s sVar) {
        s.d.z(fVar, "connection");
        s.d.z(sVar, "settings");
        this.f1698n = (sVar.f2796a & 16) != 0 ? sVar.f2797b[4] : Integer.MAX_VALUE;
    }

    @Override // e4.f.c
    public void b(o oVar) {
        s.d.z(oVar, "stream");
        oVar.c(e4.b.REFUSED_STREAM, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0148 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i3, int i5, int i6, int i7, boolean z4, x3.d dVar, x3.o oVar) throws Throwable {
        Socket socket;
        Socket socket2;
        s.d.z(dVar, "call");
        s.d.z(oVar, "eventListener");
        if (!(this.f1691e == null)) {
            throw new IllegalStateException("already connected".toString());
        }
        List<x3.j> list = this.f1700q.f4323a.c;
        b bVar = new b(list);
        x3.a aVar = this.f1700q.f4323a;
        if (aVar.f4318f == null) {
            if (!list.contains(x3.j.f4363f)) {
                throw new l(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f1700q.f4323a.f4314a.f4397e;
            h.a aVar2 = f4.h.c;
            if (!f4.h.f2919a.h(str)) {
                throw new l(new UnknownServiceException(androidx.activity.result.a.j("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (aVar.f4315b.contains(w.H2_PRIOR_KNOWLEDGE)) {
            throw new l(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        l lVar = null;
        do {
            try {
                try {
                    if (this.f1700q.a()) {
                        f(i3, i5, i6, dVar, oVar);
                        if (this.f1689b == null) {
                            if (!this.f1700q.a() && this.f1689b == null) {
                                throw new l(new ProtocolException("Too many tunnel connections attempted: 21"));
                            }
                            this.f1699p = System.nanoTime();
                            return;
                        }
                    } else {
                        try {
                            e(i3, i5, dVar, oVar);
                        } catch (IOException e5) {
                            e = e5;
                            socket = this.c;
                            if (socket != null) {
                                y3.c.e(socket);
                            }
                            socket2 = this.f1689b;
                            if (socket2 != null) {
                                y3.c.e(socket2);
                            }
                            this.c = null;
                            this.f1689b = null;
                            this.g = null;
                            this.f1693h = null;
                            this.f1690d = null;
                            this.f1691e = null;
                            this.f1692f = null;
                            this.f1698n = 1;
                            b0 b0Var = this.f1700q;
                            InetSocketAddress inetSocketAddress = b0Var.c;
                            Proxy proxy = b0Var.f4324b;
                            s.d.z(inetSocketAddress, "inetSocketAddress");
                            s.d.z(proxy, "proxy");
                            if (lVar != null) {
                                lVar = new l(e);
                            } else {
                                v2.e.d(lVar.g, e);
                                lVar.f1707f = e;
                            }
                            if (z4) {
                                throw lVar;
                            }
                            bVar.c = true;
                        }
                    }
                    g(bVar, i7, dVar, oVar);
                    b0 b0Var2 = this.f1700q;
                    InetSocketAddress inetSocketAddress2 = b0Var2.c;
                    Proxy proxy2 = b0Var2.f4324b;
                    s.d.z(inetSocketAddress2, "inetSocketAddress");
                    s.d.z(proxy2, "proxy");
                    if (!this.f1700q.a()) {
                    }
                    this.f1699p = System.nanoTime();
                    return;
                } catch (IOException e6) {
                    e = e6;
                    socket = this.c;
                    if (socket != null) {
                    }
                    socket2 = this.f1689b;
                    if (socket2 != null) {
                    }
                    this.c = null;
                    this.f1689b = null;
                    this.g = null;
                    this.f1693h = null;
                    this.f1690d = null;
                    this.f1691e = null;
                    this.f1692f = null;
                    this.f1698n = 1;
                    b0 b0Var3 = this.f1700q;
                    InetSocketAddress inetSocketAddress3 = b0Var3.c;
                    Proxy proxy3 = b0Var3.f4324b;
                    s.d.z(inetSocketAddress3, "inetSocketAddress");
                    s.d.z(proxy3, "proxy");
                    if (lVar != null) {
                    }
                    if (z4) {
                    }
                }
            } catch (IOException e7) {
                e = e7;
            }
        } while ((!bVar.f1647b || (e instanceof ProtocolException) || (e instanceof InterruptedIOException) || ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException) || !(e instanceof SSLException)) ? false : true);
        throw lVar;
    }

    public final void d(v vVar, b0 b0Var, IOException iOException) {
        s.d.z(vVar, "client");
        s.d.z(b0Var, "failedRoute");
        if (b0Var.f4324b.type() != Proxy.Type.DIRECT) {
            x3.a aVar = b0Var.f4323a;
            aVar.f4322k.connectFailed(aVar.f4314a.g(), b0Var.f4324b.address(), iOException);
        }
        k kVar = vVar.D;
        synchronized (kVar) {
            kVar.f1706a.add(b0Var);
        }
    }

    public final void e(int i3, int i5, x3.d dVar, x3.o oVar) throws IOException {
        Socket socket;
        int i6;
        b0 b0Var = this.f1700q;
        Proxy proxy = b0Var.f4324b;
        x3.a aVar = b0Var.f4323a;
        Proxy.Type type = proxy.type();
        if (type != null && ((i6 = f.f1686a[type.ordinal()]) == 1 || i6 == 2)) {
            socket = aVar.f4317e.createSocket();
            s.d.x(socket);
        } else {
            socket = new Socket(proxy);
        }
        this.f1689b = socket;
        InetSocketAddress inetSocketAddress = this.f1700q.c;
        Objects.requireNonNull(oVar);
        s.d.z(dVar, "call");
        s.d.z(inetSocketAddress, "inetSocketAddress");
        socket.setSoTimeout(i5);
        try {
            h.a aVar2 = f4.h.c;
            f4.h.f2919a.e(socket, this.f1700q.c, i3);
            try {
                this.g = s.d.s(s.d.d0(socket));
                this.f1693h = s.d.r(s.d.c0(socket));
            } catch (NullPointerException e5) {
                if (s.d.q(e5.getMessage(), "throw with null exception")) {
                    throw new IOException(e5);
                }
            }
        } catch (ConnectException e6) {
            StringBuilder sbL = androidx.activity.result.a.l("Failed to connect to ");
            sbL.append(this.f1700q.c);
            ConnectException connectException = new ConnectException(sbL.toString());
            connectException.initCause(e6);
            throw connectException;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0167, code lost:
    
        if (r2 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0169, code lost:
    
        r4 = r19.f1689b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x016b, code lost:
    
        if (r4 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x016d, code lost:
    
        y3.c.e(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0170, code lost:
    
        r4 = null;
        r19.f1689b = null;
        r19.f1693h = null;
        r19.g = null;
        r5 = r19.f1700q;
        r7 = r5.c;
        r5 = r5.f4324b;
        s.d.z(r7, "inetSocketAddress");
        s.d.z(r5, "proxy");
        r6 = r6 + 1;
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i3, int i5, int i6, x3.d dVar, x3.o oVar) throws IOException {
        x.a aVar = new x.a();
        aVar.d(this.f1700q.f4323a.f4314a);
        v vVar = null;
        aVar.c("CONNECT", null);
        boolean z4 = true;
        aVar.b("Host", y3.c.w(this.f1700q.f4323a.f4314a, true));
        aVar.b("Proxy-Connection", "Keep-Alive");
        aVar.b("User-Agent", "okhttp/4.9.0");
        x xVarA = aVar.a();
        y.a aVar2 = new y.a();
        aVar2.g(xVarA);
        aVar2.f(w.HTTP_1_1);
        aVar2.c = 407;
        aVar2.e("Preemptive Authenticate");
        aVar2.g = y3.c.c;
        aVar2.f4478k = -1L;
        aVar2.l = -1L;
        r.a aVar3 = aVar2.f4474f;
        Objects.requireNonNull(aVar3);
        r.b bVar = r.g;
        bVar.a("Proxy-Authenticate");
        bVar.b("OkHttp-Preemptive", "Proxy-Authenticate");
        aVar3.c("Proxy-Authenticate");
        aVar3.a("Proxy-Authenticate", "OkHttp-Preemptive");
        y yVarA = aVar2.a();
        b0 b0Var = this.f1700q;
        x xVarA2 = b0Var.f4323a.f4320i.a(b0Var, yVarA);
        if (xVarA2 != null) {
            xVarA = xVarA2;
        }
        x3.s sVar = xVarA.f4452b;
        int i7 = 0;
        while (i7 < 21) {
            e(i3, i5, dVar, oVar);
            String str = "CONNECT " + y3.c.w(sVar, z4) + " HTTP/1.1";
            while (true) {
                j4.g gVar = this.g;
                s.d.x(gVar);
                j4.f fVar = this.f1693h;
                s.d.x(fVar);
                d4.b bVar2 = new d4.b(vVar, this, gVar, fVar);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                gVar.c().g(i5, timeUnit);
                fVar.c().g(i6, timeUnit);
                bVar2.k(xVarA.f4453d, str);
                fVar.flush();
                y.a aVarG = bVar2.g(false);
                s.d.x(aVarG);
                aVarG.g(xVarA);
                y yVarA2 = aVarG.a();
                long jK = y3.c.k(yVarA2);
                if (jK != -1) {
                    j4.y yVarJ = bVar2.j(jK);
                    y3.c.u(yVarJ, Integer.MAX_VALUE, timeUnit);
                    ((b.d) yVarJ).close();
                }
                int i8 = yVarA2.f4462i;
                if (i8 != 200) {
                    if (i8 != 407) {
                        StringBuilder sbL = androidx.activity.result.a.l("Unexpected response code for CONNECT: ");
                        sbL.append(yVarA2.f4462i);
                        throw new IOException(sbL.toString());
                    }
                    b0 b0Var2 = this.f1700q;
                    x xVarA3 = b0Var2.f4323a.f4320i.a(b0Var2, yVarA2);
                    if (xVarA3 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    }
                    if (w3.g.o0("close", y.y(yVarA2, "Connection", null, 2), true)) {
                        xVarA = xVarA3;
                        break;
                    } else {
                        vVar = null;
                        xVarA = xVarA3;
                    }
                } else {
                    if (!gVar.b().r() || !fVar.b().r()) {
                        throw new IOException("TLS tunnel buffered too many bytes!");
                    }
                    xVarA = null;
                }
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(b bVar, int i3, x3.d dVar, x3.o oVar) throws Throwable {
        w wVar = w.HTTP_2;
        w wVar2 = w.H2_PRIOR_KNOWLEDGE;
        w wVar3 = w.HTTP_1_1;
        x3.a aVar = this.f1700q.f4323a;
        SSLSocketFactory sSLSocketFactory = aVar.f4318f;
        if (sSLSocketFactory == null) {
            if (!aVar.f4315b.contains(wVar2)) {
                this.c = this.f1689b;
                this.f1691e = wVar3;
                return;
            } else {
                this.c = this.f1689b;
                this.f1691e = wVar2;
                m(i3);
                return;
            }
        }
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            s.d.x(sSLSocketFactory);
            Socket socket = this.f1689b;
            x3.s sVar = aVar.f4314a;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, sVar.f4397e, sVar.f4398f, true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                x3.j jVarA = bVar.a(sSLSocket2);
                if (jVarA.f4365b) {
                    h.a aVar2 = f4.h.c;
                    f4.h.f2919a.d(sSLSocket2, aVar.f4314a.f4397e, aVar.f4315b);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                s.d.y(session, "sslSocketSession");
                q qVarA = q.a(session);
                HostnameVerifier hostnameVerifier = aVar.g;
                s.d.x(hostnameVerifier);
                if (!hostnameVerifier.verify(aVar.f4314a.f4397e, session)) {
                    List<Certificate> listC = qVarA.c();
                    if (!(!listC.isEmpty())) {
                        throw new SSLPeerUnverifiedException("Hostname " + aVar.f4314a.f4397e + " not verified (no certificates)");
                    }
                    Certificate certificate = listC.get(0);
                    if (certificate == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    X509Certificate x509Certificate = (X509Certificate) certificate;
                    StringBuilder sb = new StringBuilder();
                    sb.append("\n              |Hostname ");
                    sb.append(aVar.f4314a.f4397e);
                    sb.append(" not verified:\n              |    certificate: ");
                    sb.append(x3.f.f4342d.a(x509Certificate));
                    sb.append("\n              |    DN: ");
                    Principal subjectDN = x509Certificate.getSubjectDN();
                    s.d.y(subjectDN, "cert.subjectDN");
                    sb.append(subjectDN.getName());
                    sb.append("\n              |    subjectAltNames: ");
                    i4.c cVar = i4.c.f3207a;
                    List<String> listA = cVar.a(x509Certificate, 7);
                    List<String> listA2 = cVar.a(x509Certificate, 2);
                    ArrayList arrayList = new ArrayList(listA2.size() + listA.size());
                    arrayList.addAll(listA);
                    arrayList.addAll(listA2);
                    sb.append(arrayList);
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(n3.d.m0(sb.toString(), null, 1));
                }
                x3.f fVar = aVar.f4319h;
                s.d.x(fVar);
                this.f1690d = new q(qVarA.f4388b, qVarA.c, qVarA.f4389d, new g(fVar, qVarA, aVar));
                fVar.a(aVar.f4314a.f4397e, new h(this));
                if (jVarA.f4365b) {
                    h.a aVar3 = f4.h.c;
                    strF = f4.h.f2919a.f(sSLSocket2);
                }
                this.c = sSLSocket2;
                this.g = new j4.s(s.d.d0(sSLSocket2));
                this.f1693h = s.d.r(s.d.c0(sSLSocket2));
                if (strF != null) {
                    w wVar4 = w.HTTP_1_0;
                    if (s.d.q(strF, "http/1.0")) {
                        wVar2 = wVar4;
                    } else if (!s.d.q(strF, "http/1.1")) {
                        if (!s.d.q(strF, "h2_prior_knowledge")) {
                            if (s.d.q(strF, "h2")) {
                                wVar2 = wVar;
                            } else {
                                wVar2 = w.SPDY_3;
                                if (!s.d.q(strF, "spdy/3.1")) {
                                    wVar2 = w.QUIC;
                                    if (!s.d.q(strF, "quic")) {
                                        throw new IOException("Unexpected protocol: " + strF);
                                    }
                                }
                            }
                        }
                    }
                    wVar3 = wVar2;
                }
                this.f1691e = wVar3;
                h.a aVar4 = f4.h.c;
                f4.h.f2919a.a(sSLSocket2);
                if (this.f1691e == wVar) {
                    m(i3);
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    h.a aVar5 = f4.h.c;
                    f4.h.f2919a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    y3.c.e(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(x3.a aVar, List<b0> list) {
        boolean z4;
        boolean z5;
        q qVar;
        byte[] bArr = y3.c.f4568a;
        if (this.o.size() >= this.f1698n || this.f1694i || !this.f1700q.f4323a.a(aVar)) {
            return false;
        }
        if (s.d.q(aVar.f4314a.f4397e, this.f1700q.f4323a.f4314a.f4397e)) {
            return true;
        }
        if (this.f1692f != null && list != null) {
            if (list.isEmpty()) {
                z4 = false;
                if (z4) {
                    HostnameVerifier hostnameVerifier = aVar.g;
                    i4.c cVar = i4.c.f3207a;
                    if (hostnameVerifier != cVar) {
                        return false;
                    }
                    x3.s sVar = aVar.f4314a;
                    byte[] bArr2 = y3.c.f4568a;
                    x3.s sVar2 = this.f1700q.f4323a.f4314a;
                    if (sVar.f4398f == sVar2.f4398f) {
                        if (!s.d.q(sVar.f4397e, sVar2.f4397e)) {
                            if (!this.f1695j && (qVar = this.f1690d) != null) {
                                List<Certificate> listC = qVar.c();
                                if (!listC.isEmpty()) {
                                    String str = sVar.f4397e;
                                    Certificate certificate = listC.get(0);
                                    Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                    boolean z6 = cVar.b(str, (X509Certificate) certificate);
                                    if (z6) {
                                    }
                                    if (z5) {
                                        return false;
                                    }
                                    try {
                                        x3.f fVar = aVar.f4319h;
                                        s.d.x(fVar);
                                        String str2 = aVar.f4314a.f4397e;
                                        q qVar2 = this.f1690d;
                                        s.d.x(qVar2);
                                        List<Certificate> listC2 = qVar2.c();
                                        s.d.z(str2, "hostname");
                                        s.d.z(listC2, "peerCertificates");
                                        fVar.a(str2, new x3.g(fVar, listC2, str2));
                                        return true;
                                    } catch (SSLPeerUnverifiedException unused) {
                                    }
                                }
                            }
                            z5 = false;
                            if (z5) {
                            }
                        }
                        z5 = true;
                        if (z5) {
                        }
                    } else {
                        z5 = false;
                        if (z5) {
                        }
                    }
                }
            } else {
                for (b0 b0Var : list) {
                    if (b0Var.f4324b.type() == Proxy.Type.DIRECT && this.f1700q.f4324b.type() == Proxy.Type.DIRECT && s.d.q(this.f1700q.c, b0Var.c)) {
                        z4 = true;
                        break;
                    }
                }
                z4 = false;
                if (z4) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r0 >= r2.f2711w) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(boolean z4) {
        long j3;
        byte[] bArr = y3.c.f4568a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f1689b;
        s.d.x(socket);
        Socket socket2 = this.c;
        s.d.x(socket2);
        j4.g gVar = this.g;
        s.d.x(gVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        e4.f fVar = this.f1692f;
        if (fVar != null) {
            synchronized (fVar) {
                if (!fVar.l) {
                    if (fVar.f2710u < fVar.t) {
                    }
                    return true;
                }
                return false;
            }
        }
        synchronized (this) {
            j3 = jNanoTime - this.f1699p;
        }
        if (j3 < 10000000000L || !z4) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                boolean z5 = !gVar.r();
                socket2.setSoTimeout(soTimeout);
                return z5;
            } catch (Throwable th) {
                socket2.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final boolean j() {
        return this.f1692f != null;
    }

    public final c4.d k(v vVar, c4.f fVar) throws SocketException {
        Socket socket = this.c;
        s.d.x(socket);
        j4.g gVar = this.g;
        s.d.x(gVar);
        j4.f fVar2 = this.f1693h;
        s.d.x(fVar2);
        e4.f fVar3 = this.f1692f;
        if (fVar3 != null) {
            return new e4.m(vVar, this, fVar, fVar3);
        }
        socket.setSoTimeout(fVar.f1760h);
        z zVarC = gVar.c();
        long j3 = fVar.f1760h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        zVarC.g(j3, timeUnit);
        fVar2.c().g(fVar.f1761i, timeUnit);
        return new d4.b(vVar, this, gVar, fVar2);
    }

    public final synchronized void l() {
        this.f1694i = true;
    }

    public final void m(int i3) throws SocketException {
        StringBuilder sbL;
        Socket socket = this.c;
        s.d.x(socket);
        j4.g gVar = this.g;
        s.d.x(gVar);
        j4.f fVar = this.f1693h;
        s.d.x(fVar);
        socket.setSoTimeout(0);
        a4.d dVar = a4.d.f63h;
        f.b bVar = new f.b(true, dVar);
        String str = this.f1700q.f4323a.f4314a.f4397e;
        s.d.z(str, "peerName");
        bVar.f2717a = socket;
        if (bVar.f2722h) {
            sbL = new StringBuilder();
            sbL.append(y3.c.g);
            sbL.append(' ');
        } else {
            sbL = androidx.activity.result.a.l("MockWebServer ");
        }
        sbL.append(str);
        bVar.f2718b = sbL.toString();
        bVar.c = gVar;
        bVar.f2719d = fVar;
        bVar.f2720e = this;
        bVar.g = i3;
        e4.f fVar2 = new e4.f(bVar);
        this.f1692f = fVar2;
        e4.f fVar3 = e4.f.I;
        s sVar = e4.f.H;
        this.f1698n = (sVar.f2796a & 16) != 0 ? sVar.f2797b[4] : Integer.MAX_VALUE;
        p pVar = fVar2.E;
        synchronized (pVar) {
            if (pVar.f2786h) {
                throw new IOException("closed");
            }
            if (pVar.f2789k) {
                Logger logger = p.l;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(y3.c.i(">> CONNECTION " + e4.e.f2695a.d(), new Object[0]));
                }
                pVar.f2788j.n(e4.e.f2695a);
                pVar.f2788j.flush();
            }
        }
        p pVar2 = fVar2.E;
        s sVar2 = fVar2.f2712x;
        synchronized (pVar2) {
            s.d.z(sVar2, "settings");
            if (pVar2.f2786h) {
                throw new IOException("closed");
            }
            pVar2.A(0, Integer.bitCount(sVar2.f2796a) * 6, 4, 0);
            int i5 = 0;
            while (i5 < 10) {
                if (((1 << i5) & sVar2.f2796a) != 0) {
                    pVar2.f2788j.j(i5 != 4 ? i5 != 7 ? i5 : 4 : 3);
                    pVar2.f2788j.l(sVar2.f2797b[i5]);
                }
                i5++;
            }
            pVar2.f2788j.flush();
        }
        if (fVar2.f2712x.a() != 65535) {
            fVar2.E.F(0, r0 - 65535);
        }
        a4.c cVarF = dVar.f();
        String str2 = fVar2.f2701i;
        cVarF.c(new a4.b(fVar2.F, str2, true, str2, true), 0L);
    }

    public String toString() {
        Object obj;
        StringBuilder sbL = androidx.activity.result.a.l("Connection{");
        sbL.append(this.f1700q.f4323a.f4314a.f4397e);
        sbL.append(':');
        sbL.append(this.f1700q.f4323a.f4314a.f4398f);
        sbL.append(',');
        sbL.append(" proxy=");
        sbL.append(this.f1700q.f4324b);
        sbL.append(" hostAddress=");
        sbL.append(this.f1700q.c);
        sbL.append(" cipherSuite=");
        q qVar = this.f1690d;
        if (qVar == null || (obj = qVar.c) == null) {
            obj = "none";
        }
        sbL.append(obj);
        sbL.append(" protocol=");
        sbL.append(this.f1691e);
        sbL.append('}');
        return sbL.toString();
    }
}
