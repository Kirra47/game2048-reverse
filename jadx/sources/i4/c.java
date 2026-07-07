package i4;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import n3.j;
import v2.e;
import w3.g;

/* JADX INFO: loaded from: classes.dex */
public final class c implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f3193a = new c();

    public final List<String> a(X509Certificate x509Certificate, int i3) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return j.f3469f;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && !(!s.d.q(list.get(0), Integer.valueOf(i3))) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return j.f3469f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(String str, X509Certificate x509Certificate) {
        boolean zQ;
        int length;
        s.d.z(str, "host");
        byte[] bArr = y3.c.f4554a;
        if (y3.c.f4558f.f4222f.matcher(str).matches()) {
            String strY = e.Y(str);
            List<String> listA = a(x509Certificate, 7);
            if (!listA.isEmpty()) {
                Iterator<T> it = listA.iterator();
                while (it.hasNext()) {
                    if (s.d.q(strY, e.Y((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            Locale locale = Locale.US;
            s.d.y(locale, "Locale.US");
            String lowerCase = str.toLowerCase(locale);
            s.d.y(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            List<String> listA2 = a(x509Certificate, 2);
            if (!listA2.isEmpty()) {
                for (String strI : listA2) {
                    if ((lowerCase.length() == 0) || g.v0(lowerCase, ".", false, 2) || g.n0(lowerCase, "..", false, 2)) {
                        zQ = false;
                    } else if (!(strI == null || strI.length() == 0) && !g.v0(strI, ".", false, 2) && !g.n0(strI, "..", false, 2)) {
                        String strI2 = !g.n0(lowerCase, ".", false, 2) ? androidx.activity.result.a.i(lowerCase, ".") : lowerCase;
                        if (!g.n0(strI, ".", false, 2)) {
                            strI = androidx.activity.result.a.i(strI, ".");
                        }
                        Locale locale2 = Locale.US;
                        s.d.y(locale2, "Locale.US");
                        Objects.requireNonNull(strI, "null cannot be cast to non-null type java.lang.String");
                        String lowerCase2 = strI.toLowerCase(locale2);
                        s.d.y(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                        if (!w3.j.x0(lowerCase2, "*", false, 2)) {
                            zQ = s.d.q(strI2, lowerCase2);
                        } else if (g.v0(lowerCase2, "*.", false, 2) && w3.j.C0(lowerCase2, '*', 1, false, 4) == -1 && strI2.length() >= lowerCase2.length() && !s.d.q("*.", lowerCase2)) {
                            String strSubstring = lowerCase2.substring(1);
                            s.d.y(strSubstring, "(this as java.lang.String).substring(startIndex)");
                            if (g.n0(strI2, strSubstring, false, 2) && ((length = strI2.length() - strSubstring.length()) <= 0 || w3.j.F0(strI2, '.', length - 1, false, 4) == -1)) {
                                zQ = true;
                            }
                        }
                    }
                    if (zQ) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        s.d.z(str, "host");
        s.d.z(sSLSession, "session");
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate != null) {
                return b(str, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }
}
