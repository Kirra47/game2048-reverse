package f4;

import android.annotation.SuppressLint;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import g4.f;
import g4.i;
import g4.j;
import g4.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f2893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f2894f = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<k> f2895d;

    static {
        f2893e = h.c.c() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        k[] kVarArr = new k[4];
        kVarArr[0] = s.d.q("Dalvik", System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29 ? new g4.a() : null;
        f.a aVar = g4.f.g;
        kVarArr[1] = new j(g4.f.f3000f);
        kVarArr[2] = new j(i.f3008a);
        kVarArr[3] = new j(g4.g.f3005a);
        List listT = s.d.T(kVarArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : (ArrayList) listT) {
            if (((k) obj).e()) {
                arrayList.add(obj);
            }
        }
        this.f2895d = arrayList;
    }

    @Override // f4.h
    public androidx.activity.result.d b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        g4.b bVar = x509TrustManagerExtensions != null ? new g4.b(x509TrustManager, x509TrustManagerExtensions) : null;
        return bVar != null ? bVar : new i4.a(c(x509TrustManager));
    }

    @Override // f4.h
    public void d(SSLSocket sSLSocket, String str, List<? extends w> list) {
        Object next;
        s.d.z(list, "protocols");
        Iterator<T> it = this.f2895d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((k) next).a(sSLSocket)) {
                    break;
                }
            }
        }
        k kVar = (k) next;
        if (kVar != null) {
            kVar.f(sSLSocket, str, list);
        }
    }

    @Override // f4.h
    public String f(SSLSocket sSLSocket) {
        Object next;
        Iterator<T> it = this.f2895d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((k) next).a(sSLSocket)) {
                break;
            }
        }
        k kVar = (k) next;
        if (kVar != null) {
            return kVar.c(sSLSocket);
        }
        return null;
    }

    @Override // f4.h
    @SuppressLint({"NewApi"})
    public boolean h(String str) {
        s.d.z(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // f4.h
    public X509TrustManager o(SSLSocketFactory sSLSocketFactory) {
        Object next;
        Iterator<T> it = this.f2895d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((k) next).b(sSLSocketFactory)) {
                break;
            }
        }
        k kVar = (k) next;
        if (kVar != null) {
            return kVar.d(sSLSocketFactory);
        }
        return null;
    }
}
