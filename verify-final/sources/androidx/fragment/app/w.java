package androidx.fragment.app;

import androidx.fragment.app.m;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n.g<ClassLoader, n.g<String, Class<?>>> f1098a = new n.g<>();

    public static Class<?> b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        n.g<ClassLoader, n.g<String, Class<?>>> gVar = f1098a;
        n.g<String, Class<?>> orDefault = gVar.getOrDefault(classLoader, null);
        if (orDefault == null) {
            orDefault = new n.g<>();
            gVar.put(classLoader, orDefault);
        }
        Class<?> orDefault2 = orDefault.getOrDefault(str, null);
        if (orDefault2 != null) {
            return orDefault2;
        }
        Class<?> cls = Class.forName(str, false, classLoader);
        orDefault.put(str, cls);
        return cls;
    }

    public static Class<? extends m> c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e5) {
            throw new m.c(androidx.activity.result.a.j("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e5);
        } catch (ClassNotFoundException e6) {
            throw new m.c(androidx.activity.result.a.j("Unable to instantiate fragment ", str, ": make sure class name exists"), e6);
        }
    }

    public m a(ClassLoader classLoader, String str) {
        throw null;
    }
}
