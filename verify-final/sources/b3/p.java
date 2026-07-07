package b3;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public static void a(Activity activity, int i3) {
        activity.getWindow().clearFlags(67108864);
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().setStatusBarColor(i3);
    }
}
