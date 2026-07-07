package e1;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2633a;

    @Override // e1.a
    public String a() {
        switch (this.f2633a) {
            case 0:
                return "ByteArrayPool";
            default:
                return "IntegerArrayPool";
        }
    }

    @Override // e1.a
    public int b(Object obj) {
        switch (this.f2633a) {
            case 0:
                return ((byte[]) obj).length;
            default:
                return ((int[]) obj).length;
        }
    }

    @Override // e1.a
    public int c() {
        switch (this.f2633a) {
            case 0:
                return 1;
            default:
                return 4;
        }
    }

    @Override // e1.a
    public Object newArray(int i3) {
        switch (this.f2633a) {
            case 0:
                return new byte[i3];
            default:
                return new int[i3];
        }
    }
}
