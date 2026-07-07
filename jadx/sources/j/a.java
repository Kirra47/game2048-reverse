package j;

import androidx.activity.result.d;

/* JADX INFO: loaded from: classes.dex */
public class a extends d {
    public static volatile a g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f3194f = new b();

    public static a t() {
        if (g != null) {
            return g;
        }
        synchronized (a.class) {
            if (g == null) {
                g = new a();
            }
        }
        return g;
    }

    @Override // androidx.activity.result.d
    public boolean m() {
        return this.f3194f.m();
    }
}
