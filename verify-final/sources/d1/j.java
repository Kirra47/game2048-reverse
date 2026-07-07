package d1;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f2499a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f2500b = new b();
    public static final j c = new c();

    public class a extends j {
        @Override // d1.j
        public boolean a() {
            return false;
        }

        @Override // d1.j
        public boolean b() {
            return false;
        }

        @Override // d1.j
        public boolean c(a1.a aVar) {
            return false;
        }

        @Override // d1.j
        public boolean d(boolean z4, a1.a aVar, a1.c cVar) {
            return false;
        }
    }

    public class b extends j {
        @Override // d1.j
        public boolean a() {
            return true;
        }

        @Override // d1.j
        public boolean b() {
            return false;
        }

        @Override // d1.j
        public boolean c(a1.a aVar) {
            return (aVar == a1.a.DATA_DISK_CACHE || aVar == a1.a.MEMORY_CACHE) ? false : true;
        }

        @Override // d1.j
        public boolean d(boolean z4, a1.a aVar, a1.c cVar) {
            return false;
        }
    }

    public class c extends j {
        @Override // d1.j
        public boolean a() {
            return true;
        }

        @Override // d1.j
        public boolean b() {
            return true;
        }

        @Override // d1.j
        public boolean c(a1.a aVar) {
            return aVar == a1.a.REMOTE;
        }

        @Override // d1.j
        public boolean d(boolean z4, a1.a aVar, a1.c cVar) {
            return ((z4 && aVar == a1.a.DATA_DISK_CACHE) || aVar == a1.a.LOCAL) && cVar == a1.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(a1.a aVar);

    public abstract boolean d(boolean z4, a1.a aVar, a1.c cVar);
}
