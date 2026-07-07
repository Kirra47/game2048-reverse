package k1;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f3333a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f3334b;
    public static final i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f3335d;

    public static class a extends i {
        @Override // k1.i
        public int a(int i3, int i5, int i6, int i7) {
            return 2;
        }

        @Override // k1.i
        public float b(int i3, int i5, int i6, int i7) {
            return Math.min(1.0f, i.f3333a.b(i3, i5, i6, i7));
        }
    }

    public static class b extends i {
        @Override // k1.i
        public int a(int i3, int i5, int i6, int i7) {
            return 2;
        }

        @Override // k1.i
        public float b(int i3, int i5, int i6, int i7) {
            return Math.max(i6 / i3, i7 / i5);
        }
    }

    public static class c extends i {
        @Override // k1.i
        public int a(int i3, int i5, int i6, int i7) {
            return 2;
        }

        @Override // k1.i
        public float b(int i3, int i5, int i6, int i7) {
            return Math.min(i6 / i3, i7 / i5);
        }
    }

    static {
        b bVar = new b();
        f3334b = bVar;
        c = new a();
        f3335d = bVar;
    }

    public abstract int a(int i3, int i5, int i6, int i7);

    public abstract float b(int i3, int i5, int i6, int i7);
}
