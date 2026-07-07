package d0;

import android.content.Context;
import d0.j;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class f implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2417b;
    public final /* synthetic */ e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2418d;

    public f(String str, Context context, e eVar, int i3) {
        this.f2416a = str;
        this.f2417b = context;
        this.c = eVar;
        this.f2418d = i3;
    }

    @Override // java.util.concurrent.Callable
    public j.a call() {
        return j.a(this.f2416a, this.f2417b, this.c, this.f2418d);
    }
}
