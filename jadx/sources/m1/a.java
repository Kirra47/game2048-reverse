package m1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f3411a = true;

    public static Drawable a(Context context, int i3, Resources.Theme theme) {
        try {
            if (f3411a) {
                return e.a.b(context, i3);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (NoClassDefFoundError unused2) {
            f3411a = false;
        }
        if (theme == null) {
            theme = context.getTheme();
        }
        return context.getResources().getDrawable(i3, theme);
    }
}
