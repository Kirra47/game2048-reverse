package t0;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f3915b;
    public static final boolean c;

    static {
        int i3 = Build.VERSION.SDK_INT;
        f3914a = true;
        f3915b = true;
        c = i3 >= 28;
    }
}
