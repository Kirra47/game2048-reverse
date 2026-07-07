package x3;

import j4.h;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f4342d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<b> f4343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.activity.result.d f4344b;

    public static final class a {
        public a(v2.e eVar) {
        }

        public final String a(Certificate certificate) {
            s.d.z(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
            }
            StringBuilder sbL = androidx.activity.result.a.l("sha256/");
            sbL.append(b((X509Certificate) certificate).a());
            return sbL.toString();
        }

        public final j4.h b(X509Certificate x509Certificate) {
            h.a aVar = j4.h.f3264j;
            PublicKey publicKey = x509Certificate.getPublicKey();
            s.d.y(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            s.d.y(encoded, "publicKey.encoded");
            return h.a.c(aVar, encoded, 0, 0, 3).b("SHA-256");
        }
    }

    public static final class b {
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            Objects.requireNonNull(bVar);
            if (!s.d.q(null, null)) {
                return false;
            }
            Objects.requireNonNull(bVar);
            if (!s.d.q(null, null)) {
                return false;
            }
            Objects.requireNonNull(bVar);
            return !(s.d.q(null, null) ^ true);
        }

        public int hashCode() {
            throw null;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append((String) null);
            sb.append('/');
            throw null;
        }
    }

    static {
        Set setSingleton;
        ArrayList arrayList = new ArrayList();
        int size = arrayList.size();
        if (size == 0) {
            setSingleton = n3.l.f3485f;
        } else if (size != 1) {
            int size2 = arrayList.size();
            if (size2 >= 0) {
                size2 = size2 < 3 ? size2 + 1 : size2 < 1073741824 ? (int) ((size2 / 0.75f) + 1.0f) : Integer.MAX_VALUE;
            }
            setSingleton = new LinkedHashSet(size2);
            n3.h.q0(arrayList, setSingleton);
        } else {
            setSingleton = Collections.singleton(arrayList.get(0));
            s.d.y(setSingleton, "java.util.Collections.singleton(element)");
        }
        c = new f(setSingleton, null, 2);
    }

    public f(Set<b> set, androidx.activity.result.d dVar) {
        s.d.z(set, "pins");
        this.f4343a = set;
        this.f4344b = dVar;
    }

    public f(Set set, androidx.activity.result.d dVar, int i3) {
        this.f4343a = set;
        this.f4344b = null;
    }

    public final void a(String str, r3.a<? extends List<? extends X509Certificate>> aVar) throws SSLPeerUnverifiedException {
        s.d.z(str, "hostname");
        Set<b> set = this.f4343a;
        List<b> arrayList = n3.j.f3483f;
        for (Object obj : set) {
            Objects.requireNonNull((b) obj);
            if (w3.g.v0(null, "**.", false, 2)) {
                throw null;
            }
            if (w3.g.v0(null, "*.", false, 2)) {
                throw null;
            }
            if (s.d.q(str, null)) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                if (arrayList instanceof t3.a) {
                    s3.h.b(arrayList, "kotlin.collections.MutableList");
                    throw null;
                }
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> listB = aVar.b();
        for (X509Certificate x509Certificate : listB) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                Objects.requireNonNull((b) it.next());
                throw null;
            }
        }
        StringBuilder sbA = p.g.a("Certificate pinning failure!", "\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : listB) {
            sbA.append("\n    ");
            sbA.append(f4342d.a(x509Certificate2));
            sbA.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            s.d.y(subjectDN, "element.subjectDN");
            sbA.append(subjectDN.getName());
        }
        sbA.append("\n  Pinned certificates for ");
        sbA.append(str);
        sbA.append(":");
        for (b bVar : arrayList) {
            sbA.append("\n    ");
            sbA.append(bVar);
        }
        String string = sbA.toString();
        s.d.y(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final f b(androidx.activity.result.d dVar) {
        return s.d.q(this.f4344b, dVar) ? this : new f(this.f4343a, dVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (s.d.q(fVar.f4343a, this.f4343a) && s.d.q(fVar.f4344b, this.f4344b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f4343a.hashCode() + 1517) * 41;
        androidx.activity.result.d dVar = this.f4344b;
        return iHashCode + (dVar != null ? dVar.hashCode() : 0);
    }
}
