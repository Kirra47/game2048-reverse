package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f581a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f582b = 0;
    public int c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f583d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f584e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f585f = 0;
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f586h = false;

    public void a(int i3, int i5) {
        this.c = i3;
        this.f583d = i5;
        this.f586h = true;
        if (this.g) {
            if (i5 != Integer.MIN_VALUE) {
                this.f581a = i5;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.f582b = i3;
                return;
            }
            return;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f581a = i3;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f582b = i5;
        }
    }
}
