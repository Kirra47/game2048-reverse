package g4;

import f4.b;
import g4.j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public class f implements k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j.a f3000f;
    public static final a g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f3001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f3002b;
    public final Method c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f3003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<? super SSLSocket> f3004e;

    public static final class a {
        public a(v2.e eVar) {
        }
    }

    static {
        a aVar = new a(null);
        g = aVar;
        Objects.requireNonNull(aVar);
        f3000f = new e("com.google.android.gms.org.conscrypt");
    }

    public f(Class<? super SSLSocket> cls) throws NoSuchMethodException {
        this.f3004e = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        s.d.y(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f3001a = declaredMethod;
        this.f3002b = cls.getMethod("setHostname", String.class);
        this.c = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f3003d = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // g4.k
    public boolean a(SSLSocket sSLSocket) {
        return this.f3004e.isInstance(sSLSocket);
    }

    @Override // g4.k
    public boolean b(SSLSocketFactory sSLSocketFactory) {
        return false;
    }

    @Override // g4.k
    public String c(SSLSocket sSLSocket) {
        if (!this.f3004e.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.c.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            s.d.y(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e5) {
            throw new AssertionError(e5);
        } catch (NullPointerException e6) {
            if (s.d.q(e6.getMessage(), "ssl == null")) {
                return null;
            }
            throw e6;
        } catch (InvocationTargetException e7) {
            throw new AssertionError(e7);
        }
    }

    @Override // g4.k
    public X509TrustManager d(SSLSocketFactory sSLSocketFactory) {
        return null;
    }

    @Override // g4.k
    public boolean e() {
        b.a aVar = f4.b.g;
        return f4.b.f2896f;
    }

    @Override // g4.k
    public void f(SSLSocket sSLSocket, String str, List<? extends w> list) {
        if (this.f3004e.isInstance(sSLSocket)) {
            try {
                this.f3001a.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f3002b.invoke(sSLSocket, str);
                }
                this.f3003d.invoke(sSLSocket, f4.h.c.b(list));
            } catch (IllegalAccessException e5) {
                throw new AssertionError(e5);
            } catch (InvocationTargetException e6) {
                throw new AssertionError(e6);
            }
        }
    }
}
