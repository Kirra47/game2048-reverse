package androidx.lifecycle;

import androidx.lifecycle.d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static a c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, C0007a> f1142a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Boolean> f1143b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.a$a, reason: collision with other inner class name */
    public static class C0007a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<d.b, List<b>> f1144a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<b, d.b> f1145b;

        public C0007a(Map<b, d.b> map) {
            this.f1145b = map;
            for (Map.Entry<b, d.b> entry : map.entrySet()) {
                d.b value = entry.getValue();
                List<b> arrayList = this.f1144a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f1144a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        public static void a(List<b> list, g gVar, d.b bVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    b bVar2 = list.get(size);
                    Objects.requireNonNull(bVar2);
                    try {
                        int i3 = bVar2.f1146a;
                        if (i3 == 0) {
                            bVar2.f1147b.invoke(obj, new Object[0]);
                        } else if (i3 == 1) {
                            bVar2.f1147b.invoke(obj, gVar);
                        } else if (i3 == 2) {
                            bVar2.f1147b.invoke(obj, gVar, bVar);
                        }
                    } catch (IllegalAccessException e5) {
                        throw new RuntimeException(e5);
                    } catch (InvocationTargetException e6) {
                        throw new RuntimeException("Failed to call observer method", e6.getCause());
                    }
                }
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f1147b;

        public b(int i3, Method method) {
            this.f1146a = i3;
            this.f1147b = method;
            method.setAccessible(true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1146a == bVar.f1146a && this.f1147b.getName().equals(bVar.f1147b.getName());
        }

        public int hashCode() {
            return this.f1147b.getName().hashCode() + (this.f1146a * 31);
        }
    }

    public final C0007a a(Class<?> cls, Method[] methodArr) {
        int i3;
        C0007a c0007aB;
        Class<?> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0007aB = b(superclass)) != null) {
            map.putAll(c0007aB.f1145b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, d.b> entry : b(cls2).f1145b.entrySet()) {
                c(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e5) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e5);
            }
        }
        boolean z4 = false;
        for (Method method : methodArr) {
            m mVar = (m) method.getAnnotation(m.class);
            if (mVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i3 = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(g.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i3 = 1;
                }
                d.b bVarValue = mVar.value();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(d.b.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (bVarValue != d.b.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i3 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                c(map, new b(i3, method), bVarValue, cls);
                z4 = true;
            }
        }
        C0007a c0007a = new C0007a(map);
        this.f1142a.put(cls, c0007a);
        this.f1143b.put(cls, Boolean.valueOf(z4));
        return c0007a;
    }

    public C0007a b(Class<?> cls) {
        C0007a c0007a = this.f1142a.get(cls);
        return c0007a != null ? c0007a : a(cls, null);
    }

    public final void c(Map<b, d.b> map, b bVar, d.b bVar2, Class<?> cls) {
        d.b bVar3 = map.get(bVar);
        if (bVar3 == null || bVar2 == bVar3) {
            if (bVar3 == null) {
                map.put(bVar, bVar2);
                return;
            }
            return;
        }
        Method method = bVar.f1147b;
        StringBuilder sbL = androidx.activity.result.a.l("Method ");
        sbL.append(method.getName());
        sbL.append(" in ");
        sbL.append(cls.getName());
        sbL.append(" already declared with different @OnLifecycleEvent value: previous value ");
        sbL.append(bVar3);
        sbL.append(", new value ");
        sbL.append(bVar2);
        throw new IllegalArgumentException(sbL.toString());
    }
}
