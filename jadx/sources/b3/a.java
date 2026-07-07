package b3;

/* JADX INFO: loaded from: classes.dex */
public class a extends e {
    public final int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1568f;
    public long g;

    public a(int i3, int i5, int i6, long j3, long j5, int[] iArr) {
        super(i3, i5);
        this.f1566d = i6;
        this.f1567e = j3;
        this.f1568f = j5;
        this.c = iArr;
    }

    public double a() {
        return Math.max(0.0d, ((this.g - this.f1568f) * 1.0d) / this.f1567e);
    }
}
