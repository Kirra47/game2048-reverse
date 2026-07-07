package b1;

import b1.d;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d.a<?> f1532b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, d.a<?>> f1533a = new HashMap();

    public class a implements d.a<Object> {
        @Override // b1.d.a
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // b1.d.a
        public d<Object> b(Object obj) {
            return new b(obj);
        }
    }

    public static final class b implements d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f1534a;

        public b(Object obj) {
            this.f1534a = obj;
        }

        @Override // b1.d
        public Object a() {
            return this.f1534a;
        }

        @Override // b1.d
        public void b() {
        }
    }
}
