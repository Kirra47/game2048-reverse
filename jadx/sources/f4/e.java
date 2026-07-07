package f4;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public final class e extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f2894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f2895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f2896f;
    public final Class<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class<?> f2897h;

    public static final class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2899b;
        public final List<String> c;

        public a(List<String> list) {
            this.c = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            s.d.z(obj, "proxy");
            s.d.z(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (s.d.q(name, "supports") && s.d.q(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (s.d.q(name, "unsupported") && s.d.q(Void.TYPE, returnType)) {
                this.f2898a = true;
                return null;
            }
            if (s.d.q(name, "protocols")) {
                if (objArr.length == 0) {
                    return this.c;
                }
            }
            if ((!s.d.q(name, "selectProtocol") && !s.d.q(name, "select")) || !s.d.q(String.class, returnType) || objArr.length != 1 || !(objArr[0] instanceof List)) {
                if ((!s.d.q(name, "protocolSelected") && !s.d.q(name, "selected")) || objArr.length != 1) {
                    return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
                }
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                this.f2899b = (String) obj2;
                return null;
            }
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<*>");
            List list = (List) obj3;
            int size = list.size();
            if (size >= 0) {
                int i3 = 0;
                while (true) {
                    Object obj4 = list.get(i3);
                    Objects.requireNonNull(obj4, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) obj4;
                    if (!this.c.contains(str)) {
                        if (i3 == size) {
                            break;
                        }
                        i3++;
                    } else {
                        this.f2899b = str;
                        return str;
                    }
                }
            }
            String str2 = this.c.get(0);
            this.f2899b = str2;
            return str2;
        }
    }

    public e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f2894d = method;
        this.f2895e = method2;
        this.f2896f = method3;
        this.g = cls;
        this.f2897h = cls2;
    }

    @Override // f4.h
    public void a(SSLSocket sSLSocket) {
        try {
            this.f2896f.invoke(null, sSLSocket);
        } catch (IllegalAccessException e5) {
            throw new AssertionError("failed to remove ALPN", e5);
        } catch (InvocationTargetException e6) {
            throw new AssertionError("failed to remove ALPN", e6);
        }
    }

    @Override // f4.h
    public void d(SSLSocket sSLSocket, String str, List<? extends w> list) {
        s.d.z(list, "protocols");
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
        try {
            this.f2894d.invoke(null, sSLSocket, Proxy.newProxyInstance(h.class.getClassLoader(), new Class[]{this.g, this.f2897h}, new a(arrayList2)));
        } catch (IllegalAccessException e5) {
            throw new AssertionError("failed to set ALPN", e5);
        } catch (InvocationTargetException e6) {
            throw new AssertionError("failed to set ALPN", e6);
        }
    }

    @Override // f4.h
    public String f(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f2895e.invoke(null, sSLSocket));
            if (invocationHandler == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
            a aVar = (a) invocationHandler;
            boolean z4 = aVar.f2898a;
            if (!z4 && aVar.f2899b == null) {
                h.j(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (z4) {
                return null;
            }
            return aVar.f2899b;
        } catch (IllegalAccessException e5) {
            throw new AssertionError("failed to get ALPN selected protocol", e5);
        } catch (InvocationTargetException e6) {
            throw new AssertionError("failed to get ALPN selected protocol", e6);
        }
    }
}
