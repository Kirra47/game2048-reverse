package y1;

import android.util.Log;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e<Object> f4513a = new C0095a();

    /* JADX INFO: renamed from: y1.a$a, reason: collision with other inner class name */
    public class C0095a implements e<Object> {
        @Override // y1.a.e
        public void a(Object obj) {
        }
    }

    public interface b<T> {
        T a();
    }

    public static final class c<T> implements f0.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f4514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e<T> f4515b;
        public final f0.c<T> c;

        public c(f0.c<T> cVar, b<T> bVar, e<T> eVar) {
            this.c = cVar;
            this.f4514a = bVar;
            this.f4515b = eVar;
        }

        @Override // f0.c
        public boolean a(T t) {
            if (t instanceof d) {
                ((d.b) ((d) t).g()).f4516a = true;
            }
            this.f4515b.a(t);
            return this.c.a(t);
        }

        @Override // f0.c
        public T b() {
            T tB = this.c.b();
            if (tB == null) {
                tB = this.f4514a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    StringBuilder sbL = androidx.activity.result.a.l("Created new ");
                    sbL.append(tB.getClass());
                    Log.v("FactoryPools", sbL.toString());
                }
            }
            if (tB instanceof d) {
                ((d.b) ((d) tB).g()).f4516a = false;
            }
            return tB;
        }
    }

    public interface d {
        y1.d g();
    }

    public interface e<T> {
        void a(T t);
    }

    public static <T extends d> f0.c<T> a(int i3, b<T> bVar) {
        return new c(new p.e(i3, 1), bVar, f4513a);
    }
}
