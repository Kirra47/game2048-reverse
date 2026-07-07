package x0;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import d1.k;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j<?, ?> f4243h = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1.b f4244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f4245b;
    public final s.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t1.d f4246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<Class<?>, j<?, ?>> f4247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f4248f;
    public final int g;

    public e(Context context, e1.b bVar, g gVar, s.d dVar, t1.d dVar2, Map<Class<?>, j<?, ?>> map, k kVar, int i3) {
        super(context.getApplicationContext());
        this.f4244a = bVar;
        this.f4245b = gVar;
        this.c = dVar;
        this.f4246d = dVar2;
        this.f4247e = map;
        this.f4248f = kVar;
        this.g = i3;
        new Handler(Looper.getMainLooper());
    }
}
