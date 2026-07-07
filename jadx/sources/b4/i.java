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
    public Socket f1675b;
    public Socket c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f1676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w f1677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e4.f f1678f;
    public j4.g g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j4.f f1679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1682k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1683m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1684n;
    public final List<Reference<e>> o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b0 f1686q;

    public i(j jVar, b0 b0Var) {
        s.d.z(jVar, "connectionPool");
        s.d.z(b0Var, "route");
        this.f1686q = b0Var;
        this.f1684n = 1;
        this.o = new ArrayList();
        this.f1685p = Long.MAX_VALUE;
    }

    @Override // e4.f.c
    public synchronized void a(e4.f fVar, s sVar) {
        s.d.z(fVar, "connection");
        s.d.z(sVar, "settings");
        this.f1684n = (sVar.f2782a & 16) != 0 ? sVar.f2783b[4] : Integer.MAX_VALUE;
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
        if (!(this.f1677e == null)) {
            throw new IllegalStateException("already connected".toString());
        }
        List<x3.j> list = this.f1686q.f4309a.c;
        b bVar = new b(list);
        x3.a aVar = this.f1686q.f4309a;
        if (aVar.f4304f == null) {
            if (!list.contains(x3.j.f4349f)) {
                throw new l(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f1686q.f4309a.f4300a.f4383e;
            h.a aVar2 = f4.h.c;
            if (!f4.h.f2905a.h(str)) {
                throw new l(new UnknownServiceException(androidx.activity.result.a.j("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (aVar.f4301b.contains(w.H2_PRIOR_KNOWLEDGE)) {
            throw new l(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        l lVar = null;
        do {
            try {
                try {
                    if (this.f1686q.a()) {
                        f(i3, i5, i6, dVar, oVar);
                        if (this.f1675b == null) {
                            if (!this.f1686q.a() && this.f1675b == null) {
                                throw new l(new ProtocolException("Too many tunnel connections attempted: 21"));
                            }
                            this.f1685p = System.nanoTime();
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
                            socket2 = this.f1675b;
                            if (socket2 != null) {
                                y3.c.e(socket2);
                            }
                            this.c = null;
                            this.f1675b = null;
                            this.g = null;
                            this.f1679h = null;
                            this.f1676d = null;
                            this.f1677e = null;
                            this.f1678f = null;
                            this.f1684n = 1;
                            b0 b0Var = this.f1686q;
                            InetSocketAddress inetSocketAddress = b0Var.c;
                            Proxy proxy = b0Var.f4310b;
                            s.d.z(inetSocketAddress, "inetSocketAddress");
                            s.d.z(proxy, "proxy");
                            if (lVar != null) {
                                lVar = new l(e);
                            } else {
                                v2.e.d(lVar.g, e);
                                lVar.f1693f = e;
                            }
                            if (z4) {
                                throw lVar;
                            }
                            bVar.c = true;
                        }
                    }
                    g(bVar, i7, dVar, oVar);
                    b0 b0Var2 = this.f1686q;
                    InetSocketAddress inetSocketAddress2 = b0Var2.c;
                    Proxy proxy2 = b0Var2.f4310b;
                    s.d.z(inetSocketAddress2, "inetSocketAddress");
                    s.d.z(proxy2, "proxy");
                    if (!this.f1686q.a()) {
                    }
                    this.f1685p = System.nanoTime();
                    return;
                } catch (IOException e6) {
                    e = e6;
                    socket = this.c;
                    if (socket != null) {
                    }
                    socket2 = this.f1675b;
                    if (socket2 != null) {
                    }
                    this.c = null;
                    this.f1675b = null;
                    this.g = null;
                    this.f1679h = null;
                    this.f1676d = null;
                    this.f1677e = null;
                    this.f1678f = null;
                    this.f1684n = 1;
                    b0 b0Var3 = this.f1686q;
                    InetSocketAddress inetSocketAddress3 = b0Var3.c;
                    Proxy proxy3 = b0Var3.f4310b;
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
        } while ((!bVar.f1633b || (e instanceof ProtocolException) || (e instanceof InterruptedIOException) || ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException) || !(e instanceof SSLException)) ? false : true);
        throw lVar;
    }

    public final void d(v vVar, b0 b0Var, IOException iOException) {
        s.d.z(vVar, "client");
        s.d.z(b0Var, "failedRoute");
        if (b0Var.f4310b.type() != Proxy.Type.DIRECT) {
            x3.a aVar = b0Var.f4309a;
            aVar.f4308k.connectFailed(aVar.f4300a.g(), b0Var.f4310b.address(), iOException);
        }
        k kVar = vVar.D;
        synchronized (kVar) {
            kVar.f1692a.add(b0Var);
        }
    }

    public final void e(int i3, int i5, x3.d dVar, x3.o oVar) throws IOException {
        Socket socket;
        int i6;
        b0 b0Var = this.f1686q;
        Proxy proxy = b0Var.f4310b;
        x3.a aVar = b0Var.f4309a;
        Proxy.Type type = proxy.type();
        if (type != null && ((i6 = f.f1672a[type.ordinal()]) == 1 || i6 == 2)) {
            socket = aVar.f4303e.createSocket();
            s.d.x(socket);
        } else {
            socket = new Socket(proxy);
        }
        this.f1675b = socket;
        InetSocketAddress inetSocketAddress = this.f1686q.c;
        Objects.requireNonNull(oVar);
        s.d.z(dVar, "call");
        s.d.z(inetSocketAddress, "inetSocketAddress");
        socket.setSoTimeout(i5);
        try {
            h.a aVar2 = f4.h.c;
            f4.h.f2905a.e(socket, this.f1686q.c, i3);
            try {
                this.g = s.d.s(s.d.d0(socket));
                this.f1679h = s.d.r(s.d.c0(socket));
            } catch (NullPointerException e5) {
                if (s.d.q(e5.getMessage(), "throw with null exception")) {
                    throw new IOException(e5);
                }
            }
        } catch (ConnectException e6) {
            StringBuilder sbL = androidx.activity.result.a.l("Failed to connect to ");
            sbL.append(this.f1686q.c);
            ConnectException connectException = new ConnectException(sbL.toString());
            connectException.initCause(e6);
            throw connectException;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0167, code lost:
    
        if (r2 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0169, code lost:
    
        r4 = r19.f1675b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x016b, code lost:
    
        if (r4 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x016d, code lost:
    
        y3.c.e(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0170, code lost:
    
        r4 = null;
        r19.f1675b = null;
        r19.f1679h = null;
        r19.g = null;
        r5 = r19.f1686q;
        r7 = r5.c;
        r5 = r5.f4310b;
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
        aVar.d(this.f1686q.f4309a.f4300a);
        v vVar = null;
        aVar.c("CONNECT", null);
        boolean z4 = true;
        aVar.b("Host", y3.c.w(this.f1686q.f4309a.f4300a, true));
        aVar.b("Proxy-Connection", "Keep-Alive");
        aVar.b("User-Agent", "okhttp/4.9.0");
        x xVarA = aVar.a();
        y.a aVar2 = new y.a();
        aVar2.g(xVarA);
        aVar2.f(w.HTTP_1_1);
        aVar2.c = 407;
        aVar2.e("Preemptive Authenticate");
        aVar2.g = y3.c.c;
        aVar2.f4464k = -1L;
        aVar2.l = -1L;
        r.a aVar3 = aVar2.f4460f;
        Objects.requireNonNull(aVar3);
        r.b bVar = r.g;
        bVar.a("Proxy-Authenticate");
        bVar.b("OkHttp-Preemptive", "Proxy-Authenticate");
        aVar3.c("Proxy-Authenticate");
        aVar3.a("Proxy-Authenticate", "OkHttp-Preemptive");
        y yVarA = aVar2.a();
        b0 b0Var = this.f1686q;
        x xVarA2 = b0Var.f4309a.f4306i.a(b0Var, yVarA);
        if (xVarA2 != null) {
            xVarA = xVarA2;
        }
        x3.s sVar = xVarA.f4438b;
        int i7 = 0;
        while (i7 < 21) {
            e(i3, i5, dVar, oVar);
            String str = "CONNECT " + y3.c.w(sVar, z4) + " HTTP/1.1";
            while (true) {
                j4.g gVar = this.g;
                s.d.x(gVar);
                j4.f fVar = this.f1679h;
                s.d.x(fVar);
                d4.b bVar2 = new d4.b(vVar, this, gVar, fVar);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                gVar.c().g(i5, timeUnit);
                fVar.c().g(i6, timeUnit);
                bVar2.k(xVarA.f4439d, str);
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
                int i8 = yVarA2.f4448i;
                if (i8 != 200) {
                    if (i8 != 407) {
                        StringBuilder sbL = androidx.activity.result.a.l("Unexpected response code for CONNECT: ");
                        sbL.append(yVarA2.f4448i);
                        throw new IOException(sbL.toString());
                    }
                    b0 b0Var2 = this.f1686q;
                    x xVarA3 = b0Var2.f4309a.f4306i.a(b0Var2, yVarA2);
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
        x3.a aVar = this.f1686q.f4309a;
        SSLSocketFactory sSLSocketFactory = aVar.f4304f;
        if (sSLSocketFactory == null) {
            if (!aVar.f4301b.contains(wVar2)) {
                this.c = this.f1675b;
                this.f1677e = wVar3;
                return;
            } else {
                this.c = this.f1675b;
                this.f1677e = wVar2;
                m(i3);
                return;
            }
        }
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            s.d.x(sSLSocketFactory);
            Socket socket = this.f1675b;
            x3.s sVar = aVar.f4300a;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, sVar.f4383e, sVar.f4384f, true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                x3.j jVarA = bVar.a(sSLSocket2);
                if (jVarA.f4351b) {
                    h.a aVar2 = f4.h.c;
                    f4.h.f2905a.d(sSLSocket2, aVar.f4300a.f4383e, aVar.f4301b);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                s.d.y(session, "sslSocketSession");
                q qVarA = q.a(session);
                HostnameVerifier hostnameVerifier = aVar.g;
                s.d.x(hostnameVerifier);
                if (!hostnameVerifier.verify(aVar.f4300a.f4383e, session)) {
                    List<Certificate> listC = qVarA.c();
                    if (!(!listC.isEmpty())) {
                        throw new SSLPeerUnverifiedException("Hostname " + aVar.f4300a.f4383e + " not verified (no certificates)");
                    }
                    Certificate certificate = listC.get(0);
                    if (certificate == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    X509Certificate x509Certificate = (X509Certificate) certificate;
                    StringBuilder sb = new StringBuilder();
                    sb.append("\n              |Hostname ");
                    sb.append(aVar.f4300a.f4383e);
                    sb.append(" not verified:\n              |    certificate: ");
                    sb.append(x3.f.f4328d.a(x509Certificate));
                    sb.append("\n              |    DN: ");
                    Principal subjectDN = x509Certificate.getSubjectDN();
                    s.d.y(subjectDN, "cert.subjectDN");
                    sb.append(subjectDN.getName());
                    sb.append("\n              |    subjectAltNames: ");
                    i4.c cVar = i4.c.f3193a;
                    List<String> listA = cVar.a(x509Certificate, 7);
                    List<String> listA2 = cVar.a(x509Certificate, 2);
                    ArrayList arrayList = new ArrayList(listA2.size() + listA.size());
                    arrayList.addAll(listA);
                    arrayList.addAll(listA2);
                    sb.append(arrayList);
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(n3.d.m0(sb.toString(), null, 1));
                }
                x3.f fVar = aVar.f4305h;
                s.d.x(fVar);
                this.f1676d = new q(qVarA.f4374b, qVarA.c, qVarA.f4375d, new g(fVar, qVarA, aVar));
                fVar.a(aVar.f4300a.f4383e, new h(this));
                if (jVarA.f4351b) {
                    h.a aVar3 = f4.h.c;
                    strF = f4.h.f2905a.f(sSLSocket2);
                }
                this.c = sSLSocket2;
                this.g = new j4.s(s.d.d0(sSLSocket2));
                this.f1679h = s.d.r(s.d.c0(sSLSocket2));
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
                this.f1677e = wVar3;
                h.a aVar4 = f4.h.c;
                f4.h.f2905a.a(sSLSocket2);
                if (this.f1677e == wVar) {
                    m(i3);
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    h.a aVar5 = f4.h.c;
                    f4.h.f2905a.a(sSLSocket);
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
        byte[] bArr = y3.c.f4554a;
        if (this.o.size() >= this.f1684n || this.f1680i || !this.f1686q.f4309a.a(aVar)) {
            return false;
        }
        if (s.d.q(aVar.f4300a.f4383e, this.f1686q.f4309a.f4300a.f4383e)) {
            return true;
        }
        if (this.f1678f != null && list != null) {
            if (list.isEmpty()) {
                z4 = false;
                if (z4) {
                    HostnameVerifier hostnameVerifier = aVar.g;
                    i4.c cVar = i4.c.f3193a;
                    if (hostnameVerifier != cVar) {
                        return false;
                    }
                    x3.s sVar = aVar.f4300a;
                    byte[] bArr2 = y3.c.f4554a;
                    x3.s sVar2 = this.f1686q.f4309a.f4300a;
                    if (sVar.f4384f == sVar2.f4384f) {
                        if (!s.d.q(sVar.f4383e, sVar2.f4383e)) {
                            if (!this.f1681j && (qVar = this.f1676d) != null) {
                                List<Certificate> listC = qVar.c();
                                if (!listC.isEmpty()) {
                                    String str = sVar.f4383e;
                                    Certificate certificate = listC.get(0);
                                    Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                    boolean z6 = cVar.b(str, (X509Certificate) certificate);
                                    if (z6) {
                                    }
                                    if (z5) {
                                        return false;
                                    }
                                    try {
                                        x3.f fVar = aVar.f4305h;
                                        s.d.x(fVar);
                                        String str2 = aVar.f4300a.f4383e;
                                        q qVar2 = this.f1676d;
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
                    if (b0Var.f4310b.type() == Proxy.Type.DIRECT && this.f1686q.f4310b.type() == Proxy.Type.DIRECT && s.d.q(this.f1686q.c, b0Var.c)) {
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
    
        if (r0 >= r2.f2697w) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(boolean z4) {
        long j3;
        byte[] bArr = y3.c.f4554a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f1675b;
        s.d.x(socket);
        Socket socket2 = this.c;
        s.d.x(socket2);
        j4.g gVar = this.g;
        s.d.x(gVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        e4.f fVar = this.f1678f;
        if (fVar != null) {
            synchronized (fVar) {
                if (!fVar.l) {
                    if (fVar.f2696u < fVar.t) {
                    }
                    return true;
                }
                return false;
            }
        }
        synchronized (this) {
            j3 = jNanoTime - this.f1685p;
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
        return this.f1678f != null;
    }

    public final c4.d k(v vVar, c4.f fVar) throws SocketException {
        Socket socket = this.c;
        s.d.x(socket);
        j4.g gVar = this.g;
        s.d.x(gVar);
        j4.f fVar2 = this.f1679h;
        s.d.x(fVar2);
        e4.f fVar3 = this.f1678f;
        if (fVar3 != null) {
            return new e4.m(vVar, this, fVar, fVar3);
        }
        socket.setSoTimeout(fVar.f1746h);
        z zVarC = gVar.c();
        long j3 = fVar.f1746h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        zVarC.g(j3, timeUnit);
        fVar2.c().g(fVar.f1747i, timeUnit);
        return new d4.b(vVar, this, gVar, fVar2);
    }

    public final synchronized void l() {
        this.f1680i = true;
    }

    public final void m(int i3) throws SocketException {
        StringBuilder sbL;
        Socket socket = this.c;
        s.d.x(socket);
        j4.g gVar = this.g;
        s.d.x(gVar);
        j4.f fVar = this.f1679h;
        s.d.x(fVar);
        socket.setSoTimeout(0);
        a4.d dVar = a4.d.f63h;
        f.b bVar = new f.b(true, dVar);
        String str = this.f1686q.f4309a.f4300a.f4383e;
        s.d.z(str, "peerName");
        bVar.f2703a = socket;
        if (bVar.f2708h) {
            sbL = new StringBuilder();
            sbL.append(y3.c.g);
            sbL.append(' ');
        } else {
            sbL = androidx.activity.result.a.l("MockWebServer ");
        }
        sbL.append(str);
        bVar.f2704b = sbL.toString();
        bVar.c = gVar;
        bVar.f2705d = fVar;
        bVar.f2706e = this;
        bVar.g = i3;
        e4.f fVar2 = new e4.f(bVar);
        this.f1678f = fVar2;
        e4.f fVar3 = e4.f.I;
        s sVar = e4.f.H;
        this.f1684n = (sVar.f2782a & 16) != 0 ? sVar.f2783b[4] : Integer.MAX_VALUE;
        p pVar = fVar2.E;
        synchronized (pVar) {
            if (pVar.f2772h) {
                throw new IOException("closed");
            }
            if (pVar.f2775k) {
                Logger logger = p.l;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(y3.c.i(">> CONNECTION " + e4.e.f2681a.d(), new Object[0]));
                }
                pVar.f2774j.n(e4.e.f2681a);
                pVar.f2774j.flush();
            }
        }
        p pVar2 = fVar2.E;
        s sVar2 = fVar2.f2698x;
        synchronized (pVar2) {
            s.d.z(sVar2, "settings");
            if (pVar2.f2772h) {
                throw new IOException("closed");
            }
            pVar2.A(0, Integer.bitCount(sVar2.f2782a) * 6, 4, 0);
            int i5 = 0;
            while (i5 < 10) {
                if (((1 << i5) & sVar2.f2782a) != 0) {
                    pVar2.f2774j.j(i5 != 4 ? i5 != 7 ? i5 : 4 : 3);
                    pVar2.f2774j.l(sVar2.f2783b[i5]);
                }
                i5++;
            }
            pVar2.f2774j.flush();
        }
        if (fVar2.f2698x.a() != 65535) {
            fVar2.E.F(0, r0 - 65535);
        }
        a4.c cVarF = dVar.f();
        String str2 = fVar2.f2687i;
        cVarF.c(new a4.b(fVar2.F, str2, true, str2, true), 0L);
    }

    public String toString() {
        Object obj;
        StringBuilder sbL = androidx.activity.result.a.l("Connection{");
        sbL.append(this.f1686q.f4309a.f4300a.f4383e);
        sbL.append(':');
        sbL.append(this.f1686q.f4309a.f4300a.f4384f);
        sbL.append(',');
        sbL.append(" proxy=");
        sbL.append(this.f1686q.f4310b);
        sbL.append(" hostAddress=");
        sbL.append(this.f1686q.c);
        sbL.append(" cipherSuite=");
        q qVar = this.f1676d;
        if (qVar == null || (obj = qVar.c) == null) {
            obj = "none";
        }
        sbL.append(obj);
        sbL.append(" protocol=");
        sbL.append(this.f1677e);
        sbL.append('}');
        return sbL.toString();
    }
}
