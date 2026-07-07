package a4;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f54a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f55b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f56d;

    public a(String str, boolean z4) {
        s.d.z(str, "name");
        this.c = str;
        this.f56d = z4;
        this.f55b = -1L;
    }

    public abstract long a();

    public String toString() {
        return this.c;
    }
}
