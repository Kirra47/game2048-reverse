package n2;

import android.content.Context;
import com.magicalstory.game2048.R;
import s2.b;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3460b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3461d;

    public a(Context context) {
        this.f3459a = b.b(context, R.attr.elevationOverlayEnabled, false);
        this.f3460b = e.z(context, R.attr.elevationOverlayColor, 0);
        this.c = e.z(context, R.attr.colorSurface, 0);
        this.f3461d = context.getResources().getDisplayMetrics().density;
    }
}
