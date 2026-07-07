package x3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m3.b f4373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f4374b;
    public final h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Certificate> f4375d;

    public static final class a extends s3.c implements r3.a<List<? extends Certificate>> {
        public final /* synthetic */ r3.a g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r3.a aVar) {
            super(0);
            this.g = aVar;
        }

        @Override // r3.a
        public List<? extends Certificate> b() {
            try {
                return (List) this.g.b();
            } catch (SSLPeerUnverifiedException unused) {
                return n3.j.f3469f;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q(c0 c0Var, h hVar, List<? extends Certificate> list, r3.a<? extends List<? extends Certificate>> aVar) {
        s.d.z(c0Var, "tlsVersion");
        s.d.z(hVar, "cipherSuite");
        s.d.z(list, "localCertificates");
        this.f4374b = c0Var;
        this.c = hVar;
        this.f4375d = list;
        this.f4373a = s.d.Q(new a(aVar));
    }

    public static final q a(SSLSession sSLSession) throws IOException {
        List listL;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null".toString());
        }
        int iHashCode = cipherSuite.hashCode();
        if (iHashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : iHashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException(androidx.activity.result.a.i("cipherSuite == ", cipherSuite));
        }
        h hVarB = h.t.b(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null".toString());
        }
        if (s.d.q("NONE", protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        c0 c0VarA = c0.f4326m.a(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listL = peerCertificates != null ? y3.c.l((Certificate[]) Arrays.copyOf(peerCertificates, peerCertificates.length)) : n3.j.f3469f;
        } catch (SSLPeerUnverifiedException unused) {
            listL = n3.j.f3469f;
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new q(c0VarA, hVarB, localCertificates != null ? y3.c.l((Certificate[]) Arrays.copyOf(localCertificates, localCertificates.length)) : n3.j.f3469f, new p(listL));
    }

    public final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        s.d.y(type, "type");
        return type;
    }

    public final List<Certificate> c() {
        return (List) this.f4373a.getValue();
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (qVar.f4374b == this.f4374b && s.d.q(qVar.c, this.c) && s.d.q(qVar.c(), c()) && s.d.q(qVar.f4375d, this.f4375d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f4375d.hashCode() + ((c().hashCode() + ((this.c.hashCode() + ((this.f4374b.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public String toString() {
        List<Certificate> listC = c();
        ArrayList arrayList = new ArrayList(n3.d.h0(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sbA = p.g.a("Handshake{", "tlsVersion=");
        sbA.append(this.f4374b);
        sbA.append(' ');
        sbA.append("cipherSuite=");
        sbA.append(this.c);
        sbA.append(' ');
        sbA.append("peerCertificates=");
        sbA.append(string);
        sbA.append(' ');
        sbA.append("localCertificates=");
        List<Certificate> list = this.f4375d;
        ArrayList arrayList2 = new ArrayList(n3.d.h0(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sbA.append(arrayList2);
        sbA.append('}');
        return sbA.toString();
    }
}
