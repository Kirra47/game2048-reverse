package com.magicalstory.game2048;

import android.os.Build;
import b4.e;
import b4.e.a;
import f4.h;
import java.io.IOException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import w3.g;
import x3.e;
import x3.m;
import x3.s;
import x3.v;
import x3.w;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f2268b = new byte[0];
    public static b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f2269a;

    public class a implements HostnameVerifier {
        public a(b bVar) {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.magicalstory.game2048.b$b, reason: collision with other inner class name */
    public class C0026b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f2270a;

        public C0026b(b bVar, c cVar) {
            this.f2270a = cVar;
        }
    }

    public interface c {
        void a(x3.d dVar, IOException iOException);

        void b(x3.d dVar, y yVar);
    }

    public class d implements X509TrustManager {
        public d(b bVar) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public b() throws IllegalAccessException {
        v.a aVar = new v.a();
        w wVar = w.HTTP_1_1;
        List listSingletonList = Collections.singletonList(wVar);
        s.d.z(listSingletonList, "protocols");
        ArrayList arrayList = new ArrayList(listSingletonList);
        w wVar2 = w.H2_PRIOR_KNOWLEDGE;
        if (!(arrayList.contains(wVar2) || arrayList.contains(wVar))) {
            throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList).toString());
        }
        if (!(!arrayList.contains(wVar2) || arrayList.size() <= 1)) {
            throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList).toString());
        }
        if (!(!arrayList.contains(w.HTTP_1_0))) {
            throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayList).toString());
        }
        SSLSocketFactory socketFactory = null;
        if (!(!arrayList.contains(null))) {
            throw new IllegalArgumentException("protocols must not contain null".toString());
        }
        arrayList.remove(w.SPDY_3);
        s.d.q(arrayList, aVar.f4439q);
        List<? extends w> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        s.d.y(listUnmodifiableList, "Collections.unmodifiableList(protocolsCopy)");
        aVar.f4439q = listUnmodifiableList;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        s.d.z(timeUnit, "unit");
        aVar.v = y3.c.b("timeout", 20L, timeUnit);
        aVar.f4442u = y3.c.b("timeout", 6L, timeUnit);
        aVar.f4443w = y3.c.b("timeout", 60L, timeUnit);
        if (Build.VERSION.SDK_INT < 29) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new TrustManager[]{new d(this)}, new SecureRandom());
                socketFactory = sSLContext.getSocketFactory();
            } catch (Exception unused) {
            }
            s.d.z(socketFactory, "sslSocketFactory");
            s.d.q(socketFactory, aVar.f4437n);
            aVar.f4437n = socketFactory;
            h.a aVar2 = h.c;
            X509TrustManager x509TrustManagerO = h.f2919a.o(socketFactory);
            if (x509TrustManagerO == null) {
                StringBuilder sbL = androidx.activity.result.a.l("Unable to extract the trust manager on ");
                sbL.append(h.f2919a);
                sbL.append(", ");
                sbL.append("sslSocketFactory is ");
                sbL.append(socketFactory.getClass());
                throw new IllegalStateException(sbL.toString());
            }
            aVar.o = x509TrustManagerO;
            h hVar = h.f2919a;
            X509TrustManager x509TrustManager = aVar.o;
            s.d.x(x509TrustManager);
            aVar.t = hVar.b(x509TrustManager);
        }
        a aVar3 = new a(this);
        s.d.q(aVar3, aVar.f4440r);
        aVar.f4440r = aVar3;
        this.f2269a = new v(aVar);
    }

    public static b b() {
        if (c == null) {
            synchronized (f2268b) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(String str, c cVar) {
        StringBuilder sbL;
        int i3;
        b4.e eVar;
        e.a next;
        x.a aVar = new x.a();
        e.a aVar2 = null;
        aVar.c("GET", null);
        if (!g.t0(str, "ws:", true)) {
            if (g.t0(str, "wss:", true)) {
                sbL = androidx.activity.result.a.l("https:");
                i3 = 4;
            }
            s.d.z(str, "$this$toHttpUrl");
            s.a aVar3 = new s.a();
            aVar3.d(null, str);
            aVar.d(aVar3.a());
            x xVarA = aVar.a();
            v vVar = this.f2269a;
            Objects.requireNonNull(vVar);
            eVar = new b4.e(vVar, xVarA, false);
            C0026b c0026b = new C0026b(this, cVar);
            if (eVar.f1672i.compareAndSet(false, true)) {
                throw new IllegalStateException("Already Executed".toString());
            }
            h.a aVar4 = h.c;
            eVar.f1673j = h.f2919a.g("response.body().close()");
            Objects.requireNonNull(eVar.g);
            m mVar = eVar.f1681u.f4411f;
            e.a aVar5 = eVar.new a(c0026b);
            Objects.requireNonNull(mVar);
            synchronized (mVar) {
                mVar.f4383b.add(aVar5);
                if (!eVar.f1682w) {
                    String strA = aVar5.a();
                    Iterator<e.a> it = mVar.c.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (s.d.q(next.a(), strA)) {
                                break;
                            }
                        } else {
                            Iterator<e.a> it2 = mVar.f4383b.iterator();
                            while (it2.hasNext()) {
                                next = it2.next();
                                if (s.d.q(next.a(), strA)) {
                                }
                            }
                        }
                    }
                    aVar2 = next;
                    if (aVar2 != null) {
                        aVar5.f1683f = aVar2.f1683f;
                    }
                }
            }
            mVar.b();
            return;
        }
        sbL = androidx.activity.result.a.l("http:");
        i3 = 3;
        String strSubstring = str.substring(i3);
        s.d.y(strSubstring, "(this as java.lang.String).substring(startIndex)");
        sbL.append(strSubstring);
        str = sbL.toString();
        s.d.z(str, "$this$toHttpUrl");
        s.a aVar32 = new s.a();
        aVar32.d(null, str);
        aVar.d(aVar32.a());
        x xVarA2 = aVar.a();
        v vVar2 = this.f2269a;
        Objects.requireNonNull(vVar2);
        eVar = new b4.e(vVar2, xVarA2, false);
        C0026b c0026b2 = new C0026b(this, cVar);
        if (eVar.f1672i.compareAndSet(false, true)) {
        }
    }
}
