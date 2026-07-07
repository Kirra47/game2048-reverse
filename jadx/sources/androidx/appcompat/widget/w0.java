package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public class w0 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f615a = new Object();

    public static Context a(Context context) {
        if (!(context instanceof w0) && !(context.getResources() instanceof y0)) {
            context.getResources();
            int i3 = f1.f486a;
        }
        return context;
    }
}
