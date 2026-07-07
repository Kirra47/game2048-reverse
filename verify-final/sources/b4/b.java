package b4;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import x3.h;
import x3.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1647b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<x3.j> f1648d;

    public b(List<x3.j> list) {
        s.d.z(list, "connectionSpecs");
        this.f1648d = list;
    }

    public final x3.j a(SSLSocket sSLSocket) throws UnknownServiceException {
        x3.j jVar;
        boolean z4;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i3 = this.f1646a;
        int size = this.f1648d.size();
        while (true) {
            if (i3 >= size) {
                jVar = null;
                break;
            }
            jVar = this.f1648d.get(i3);
            if (jVar.b(sSLSocket)) {
                this.f1646a = i3 + 1;
                break;
            }
            i3++;
        }
        if (jVar == null) {
            StringBuilder sbL = androidx.activity.result.a.l("Unable to find acceptable protocols. isFallback=");
            sbL.append(this.c);
            sbL.append(',');
            sbL.append(" modes=");
            sbL.append(this.f1648d);
            sbL.append(',');
            sbL.append(" supported protocols=");
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            s.d.x(enabledProtocols2);
            String string = Arrays.toString(enabledProtocols2);
            s.d.y(string, "java.util.Arrays.toString(this)");
            sbL.append(string);
            throw new UnknownServiceException(sbL.toString());
        }
        int i5 = this.f1646a;
        int size2 = this.f1648d.size();
        while (true) {
            if (i5 >= size2) {
                z4 = false;
                break;
            }
            if (this.f1648d.get(i5).b(sSLSocket)) {
                z4 = true;
                break;
            }
            i5++;
        }
        this.f1647b = z4;
        boolean z5 = this.c;
        if (jVar.c != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            s.d.y(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            String[] strArr = jVar.c;
            h.b bVar = x3.h.t;
            Comparator<String> comparator = x3.h.f4347b;
            enabledCipherSuites = y3.c.p(enabledCipherSuites2, strArr, x3.h.f4347b);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (jVar.f4366d != null) {
            String[] enabledProtocols3 = sSLSocket.getEnabledProtocols();
            s.d.y(enabledProtocols3, "sslSocket.enabledProtocols");
            enabledProtocols = y3.c.p(enabledProtocols3, jVar.f4366d, o3.a.f3524a);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        s.d.y(supportedCipherSuites, "supportedCipherSuites");
        h.b bVar2 = x3.h.t;
        Comparator<String> comparator2 = x3.h.f4347b;
        Comparator<String> comparator3 = x3.h.f4347b;
        byte[] bArr = y3.c.f4568a;
        int length = supportedCipherSuites.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                i6 = -1;
                break;
            }
            if (((h.a) comparator3).compare(supportedCipherSuites[i6], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i6++;
        }
        if (z5 && i6 != -1) {
            s.d.y(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i6];
            s.d.y(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            s.d.y(objArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
            enabledCipherSuites = (String[]) objArrCopyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        j.a aVar = new j.a(jVar);
        s.d.y(enabledCipherSuites, "cipherSuitesIntersection");
        aVar.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        s.d.y(enabledProtocols, "tlsVersionsIntersection");
        aVar.e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        x3.j jVarA = aVar.a();
        if (jVarA.c() != null) {
            sSLSocket.setEnabledProtocols(jVarA.f4366d);
        }
        if (jVarA.a() != null) {
            sSLSocket.setEnabledCipherSuites(jVarA.c);
        }
        return jVar;
    }
}
