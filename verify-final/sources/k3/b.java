package k3;

import android.content.Context;
import android.graphics.Point;
import android.view.WindowManager;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3371a;

    @Override // k3.a
    public boolean b(Context context) {
        switch (this.f3371a) {
            case 2:
                int iW = e.w(context, "navigation_bar_height");
                Object systemService = context.getSystemService("window");
                if (systemService == null) {
                    throw new m3.e("null cannot be cast to non-null type android.view.WindowManager");
                }
                Point point = new Point();
                ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
                return iW > 0 && point.y / iW > 30;
            default:
                super.b(context);
                return false;
        }
    }
}
