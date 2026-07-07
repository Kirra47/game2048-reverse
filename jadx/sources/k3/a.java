package k3;

import android.content.Context;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import m3.e;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    @Override // k3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(Context context) {
        boolean z4;
        d.A(context, "context");
        switch (((b) this).f3357a) {
            case 0:
                z4 = Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", -1) > 0;
                break;
            case 1:
                if (Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", -1) > 0) {
                }
                break;
            case 2:
                if (Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", -1) > 0) {
                }
                break;
        }
        if (z4) {
            return b(context);
        }
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            throw new e("null cannot be cast to non-null type android.view.WindowManager");
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i3 = displayMetrics.heightPixels;
        int i5 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i5 - displayMetrics2.widthPixels > 0 || i3 - displayMetrics2.heightPixels > 0;
    }

    public boolean b(Context context) {
        d.A(context, "context");
        return false;
    }
}
