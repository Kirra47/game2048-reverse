package f4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public class f extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f2900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2901e = new a(null);

    public static final class a {
        public a(v2.e eVar) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0069 A[SYNTHETIC] */
    static {
        int i3;
        boolean z4;
        int i5;
        int iDigit;
        int i6;
        Integer numValueOf = null;
        String property = System.getProperty("java.specification.version");
        boolean z5 = true;
        if (property != null) {
            v2.e.o(10);
            int length = property.length();
            if (length != 0) {
                char cCharAt = property.charAt(0);
                int i7 = -2147483647;
                if (s.d.D(cCharAt, 48) >= 0) {
                    i3 = 0;
                } else if (length != 1) {
                    if (cCharAt == '-') {
                        i7 = Integer.MIN_VALUE;
                        i3 = 1;
                        z4 = true;
                        i5 = 0;
                        int i8 = -59652323;
                        while (true) {
                            if (i3 < length) {
                                iDigit = Character.digit((int) property.charAt(i3), 10);
                                if (iDigit < 0 || ((i5 < i8 && (i8 != -59652323 || i5 < (i8 = i7 / 10))) || (i6 = i5 * 10) < i7 + iDigit)) {
                                    break;
                                }
                                i5 = i6 - iDigit;
                                i3++;
                            } else {
                                numValueOf = z4 ? Integer.valueOf(i5) : Integer.valueOf(-i5);
                            }
                        }
                    } else if (cCharAt == '+') {
                        i3 = 1;
                    }
                }
                z4 = false;
                i5 = 0;
                int i82 = -59652323;
                while (true) {
                    if (i3 < length) {
                    }
                    i5 = i6 - iDigit;
                    i3++;
                }
            }
        }
        if (numValueOf == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z5 = false;
            }
        } else if (numValueOf.intValue() < 9) {
            z5 = false;
        }
        f2900d = z5;
    }

    @Override // f4.h
    public void d(SSLSocket sSLSocket, String str, List<w> list) {
        s.d.z(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((w) next) != w.HTTP_1_0) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(n3.d.h0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((w) it2.next()).f4436f);
        }
        s.d.y(sSLParameters, "sslParameters");
        Object[] array = arrayList2.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // f4.h
    public String f(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol != null) {
                if (applicationProtocol.hashCode() != 0) {
                    return applicationProtocol;
                }
                if (!applicationProtocol.equals("")) {
                    return applicationProtocol;
                }
            }
        } catch (UnsupportedOperationException unused) {
        }
        return null;
    }

    @Override // f4.h
    public X509TrustManager o(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
}
