package t0;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f3929b;
    public static final boolean c;

    static {
        int i3 = Build.VERSION.SDK_INT;
        f3928a = true;
        f3929b = true;
        c = i3 >= 28;
    }
}
