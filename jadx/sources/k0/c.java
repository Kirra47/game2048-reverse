package k0;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3303n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f3304p;

    @Deprecated
    public c(Context context, int i3, Cursor cursor, boolean z4) {
        super(context, null, z4);
        this.o = i3;
        this.f3303n = i3;
        this.f3304p = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
