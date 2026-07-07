package b4;

import b4.m;
import e4.t;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import x3.b0;
import x3.o;
import x3.s;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m.a f1648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f1649b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f1652f;
    public final j g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x3.a f1653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f1654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o f1655j;

    public d(j jVar, x3.a aVar, e eVar, o oVar) {
        s.d.z(jVar, "connectionPool");
        s.d.z(oVar, "eventListener");
        this.g = jVar;
        this.f1653h = aVar;
        this.f1654i = eVar;
        this.f1655j = oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0281 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i a(int i3, int i5, int i6, int i7, boolean z4, boolean z5) throws IOException {
        i iVar;
        List<b0> list;
        String hostName;
        int port;
        boolean zContains;
        String str;
        k kVar;
        boolean z6;
        Socket socketI;
        while (!this.f1654i.f1665r) {
            i iVar2 = this.f1654i.l;
            if (iVar2 != null) {
                synchronized (iVar2) {
                    socketI = (iVar2.f1680i || !b(iVar2.f1686q.f4309a.f4300a)) ? this.f1654i.i() : null;
                }
                if (this.f1654i.l != null) {
                    if (!(socketI == null)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    z6 = z5;
                } else {
                    if (socketI != null) {
                        y3.c.e(socketI);
                    }
                    o oVar = this.f1655j;
                    e eVar = this.f1654i;
                    Objects.requireNonNull(oVar);
                    s.d.z(eVar, "call");
                    this.c = 0;
                    this.f1650d = 0;
                    this.f1651e = 0;
                    if (this.g.a(this.f1653h, this.f1654i, null, false)) {
                        iVar = this.f1654i.l;
                        s.d.x(iVar);
                        iVar2 = iVar;
                        this.f1655j.a(this.f1654i, iVar2);
                        z6 = z5;
                    } else {
                        b0 b0VarB = this.f1652f;
                        try {
                            if (b0VarB != null) {
                                this.f1652f = null;
                            } else {
                                m.a aVar = this.f1648a;
                                if (aVar == null || !aVar.a()) {
                                    m mVar = this.f1649b;
                                    if (mVar == null) {
                                        x3.a aVar2 = this.f1653h;
                                        e eVar2 = this.f1654i;
                                        mVar = new m(aVar2, eVar2.f1667u.D, eVar2, this.f1655j);
                                        this.f1649b = mVar;
                                    }
                                    if (!mVar.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    while (mVar.b()) {
                                        if (!mVar.b()) {
                                            StringBuilder sbL = androidx.activity.result.a.l("No route to ");
                                            sbL.append(mVar.f1697e.f4300a.f4383e);
                                            sbL.append("; exhausted proxy configurations: ");
                                            sbL.append(mVar.f1694a);
                                            throw new SocketException(sbL.toString());
                                        }
                                        List<? extends Proxy> list2 = mVar.f1694a;
                                        int i8 = mVar.f1695b;
                                        mVar.f1695b = i8 + 1;
                                        Proxy proxy = list2.get(i8);
                                        ArrayList arrayList2 = new ArrayList();
                                        mVar.c = arrayList2;
                                        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            s sVar = mVar.f1697e.f4300a;
                                            hostName = sVar.f4383e;
                                            port = sVar.f4384f;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                StringBuilder sbL2 = androidx.activity.result.a.l("Proxy.address() is not an InetSocketAddress: ");
                                                sbL2.append(socketAddressAddress.getClass());
                                                throw new IllegalArgumentException(sbL2.toString().toString());
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            s.d.z(inetSocketAddress, "$this$socketHost");
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address != null) {
                                                hostName = address.getHostAddress();
                                                str = "address.hostAddress";
                                            } else {
                                                hostName = inetSocketAddress.getHostName();
                                                str = "hostName";
                                            }
                                            s.d.y(hostName, str);
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 > port || 65535 < port) {
                                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList2.add(InetSocketAddress.createUnresolved(hostName, port));
                                        } else {
                                            o oVar2 = mVar.f1699h;
                                            x3.d dVar = mVar.g;
                                            Objects.requireNonNull(oVar2);
                                            s.d.z(dVar, "call");
                                            s.d.z(hostName, "domainName");
                                            List<InetAddress> listB = mVar.f1697e.f4302d.b(hostName);
                                            if (listB.isEmpty()) {
                                                throw new UnknownHostException(mVar.f1697e.f4302d + " returned no addresses for " + hostName);
                                            }
                                            o oVar3 = mVar.f1699h;
                                            x3.d dVar2 = mVar.g;
                                            Objects.requireNonNull(oVar3);
                                            s.d.z(dVar2, "call");
                                            Iterator<InetAddress> it = listB.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(new InetSocketAddress(it.next(), port));
                                            }
                                        }
                                        Iterator<? extends InetSocketAddress> it2 = mVar.c.iterator();
                                        while (it2.hasNext()) {
                                            b0 b0Var = new b0(mVar.f1697e, proxy, it2.next());
                                            k kVar2 = mVar.f1698f;
                                            synchronized (kVar2) {
                                                zContains = kVar2.f1692a.contains(b0Var);
                                            }
                                            if (zContains) {
                                                mVar.f1696d.add(b0Var);
                                            } else {
                                                arrayList.add(b0Var);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        n3.f.n0(arrayList, mVar.f1696d);
                                        mVar.f1696d.clear();
                                    }
                                    m.a aVar3 = new m.a(arrayList);
                                    this.f1648a = aVar3;
                                    list = aVar3.f1701b;
                                    if (this.f1654i.f1665r) {
                                        throw new IOException("Canceled");
                                    }
                                    if (!this.g.a(this.f1653h, this.f1654i, list, false)) {
                                        b0VarB = aVar3.b();
                                        i iVar3 = new i(this.g, b0VarB);
                                        this.f1654i.t = iVar3;
                                        iVar3.c(i3, i5, i6, i7, z4, this.f1654i, this.f1655j);
                                        this.f1654i.t = null;
                                        kVar = this.f1654i.f1667u.D;
                                        b0 b0Var2 = iVar3.f1686q;
                                        synchronized (kVar) {
                                            s.d.z(b0Var2, "route");
                                            kVar.f1692a.remove(b0Var2);
                                        }
                                        if (this.g.a(this.f1653h, this.f1654i, list, true)) {
                                            iVar = this.f1654i.l;
                                            s.d.x(iVar);
                                            this.f1652f = b0VarB;
                                            Socket socket = iVar3.c;
                                            s.d.x(socket);
                                            y3.c.e(socket);
                                            iVar2 = iVar;
                                            this.f1655j.a(this.f1654i, iVar2);
                                            z6 = z5;
                                        } else {
                                            synchronized (iVar3) {
                                                j jVar = this.g;
                                                Objects.requireNonNull(jVar);
                                                byte[] bArr = y3.c.f4554a;
                                                jVar.f1689d.add(iVar3);
                                                jVar.f1688b.c(jVar.c, 0L);
                                                this.f1654i.b(iVar3);
                                            }
                                            this.f1655j.a(this.f1654i, iVar3);
                                            z6 = z5;
                                            iVar2 = iVar3;
                                        }
                                    }
                                    iVar = this.f1654i.l;
                                    s.d.x(iVar);
                                    iVar2 = iVar;
                                    this.f1655j.a(this.f1654i, iVar2);
                                    z6 = z5;
                                } else {
                                    m.a aVar4 = this.f1648a;
                                    s.d.x(aVar4);
                                    b0VarB = aVar4.b();
                                }
                            }
                            iVar3.c(i3, i5, i6, i7, z4, this.f1654i, this.f1655j);
                            this.f1654i.t = null;
                            kVar = this.f1654i.f1667u.D;
                            b0 b0Var22 = iVar3.f1686q;
                            synchronized (kVar) {
                            }
                        } catch (Throwable th) {
                            this.f1654i.t = null;
                            throw th;
                        }
                        list = null;
                        i iVar32 = new i(this.g, b0VarB);
                        this.f1654i.t = iVar32;
                    }
                }
            } else {
                this.c = 0;
                this.f1650d = 0;
                this.f1651e = 0;
                if (this.g.a(this.f1653h, this.f1654i, null, false)) {
                }
            }
            if (iVar2.i(z6)) {
                return iVar2;
            }
            iVar2.l();
            if (this.f1652f == null) {
                m.a aVar5 = this.f1648a;
                if (aVar5 != null ? aVar5.a() : true) {
                    continue;
                } else {
                    m mVar2 = this.f1649b;
                    if (!(mVar2 != null ? mVar2.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(s sVar) {
        s.d.z(sVar, "url");
        s sVar2 = this.f1653h.f4300a;
        return sVar.f4384f == sVar2.f4384f && s.d.q(sVar.f4383e, sVar2.f4383e);
    }

    public final void c(IOException iOException) {
        s.d.z(iOException, "e");
        this.f1652f = null;
        if ((iOException instanceof t) && ((t) iOException).f2784f == e4.b.REFUSED_STREAM) {
            this.c++;
        } else if (iOException instanceof e4.a) {
            this.f1650d++;
        } else {
            this.f1651e++;
        }
    }
}
