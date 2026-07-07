package s1;

import a1.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a<?>> f3841a = new ArrayList();

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f3842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l<T> f3843b;

        public a(Class<T> cls, l<T> lVar) {
            this.f3842a = cls;
            this.f3843b = lVar;
        }
    }

    public synchronized <Z> l<Z> a(Class<Z> cls) {
        int size = this.f3841a.size();
        for (int i3 = 0; i3 < size; i3++) {
            a<?> aVar = this.f3841a.get(i3);
            if (aVar.f3842a.isAssignableFrom(cls)) {
                return (l<Z>) aVar.f3843b;
            }
        }
        return null;
    }
}
