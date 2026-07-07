package p3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: p3.a$a, reason: collision with other inner class name */
    public static final class C0076a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Method f3573a;

        /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
        static {
            Method method;
            Method[] methods = Throwable.class.getMethods();
            d.y(methods, "throwableMethods");
            int length = methods.length;
            int i3 = 0;
            while (true) {
                method = null;
                if (i3 >= length) {
                    break;
                }
                Method method2 = methods[i3];
                d.y(method2, "it");
                if (d.q(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    d.y(parameterTypes, "it.parameterTypes");
                    boolean z4 = d.q(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class);
                    if (z4) {
                        method = method2;
                        break;
                    }
                    i3++;
                }
            }
            f3573a = method;
            for (Method method3 : methods) {
                d.y(method3, "it");
                if (d.q(method3.getName(), "getSuppressed")) {
                    return;
                }
            }
        }
    }

    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        Method method = C0076a.f3573a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
