package r0;

import android.content.Context;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f3801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f3802e = new Object();
    public final Context c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Class<? extends b<?>>> f3804b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, Object> f3803a = new HashMap();

    public a(Context context) {
        this.c = context.getApplicationContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077 A[Catch: all -> 0x008c, TRY_ENTER, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:23:0x0066, B:24:0x006b, B:25:0x006c, B:29:0x0077, B:30:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:20:0x0056), top: B:40:0x0009, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017 A[Catch: all -> 0x008c, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:23:0x0066, B:24:0x006b, B:25:0x006c, B:29:0x0077, B:30:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:20:0x0056), top: B:40:0x0009, outer: #0, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> T a(Class<? extends b<?>> cls, Set<Class<?>> set) {
        T t;
        synchronized (f3802e) {
            if (s0.a.a()) {
                try {
                    Trace.beginSection(cls.getSimpleName());
                    if (!set.contains(cls)) {
                        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
                    }
                    if (this.f3803a.containsKey(cls)) {
                        t = (T) this.f3803a.get(cls);
                    } else {
                        set.add(cls);
                        try {
                            b<?> bVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            List<Class<? extends b<?>>> listA = bVarNewInstance.a();
                            if (!listA.isEmpty()) {
                                for (Class<? extends b<?>> cls2 : listA) {
                                    if (!this.f3803a.containsKey(cls2)) {
                                        a(cls2, set);
                                    }
                                }
                            }
                            t = (T) bVarNewInstance.b(this.c);
                            set.remove(cls);
                            this.f3803a.put(cls, t);
                        } catch (Throwable th) {
                            throw new c(th);
                        }
                    }
                } finally {
                    Trace.endSection();
                }
            } else if (!set.contains(cls)) {
            }
        }
        return t;
    }
}
