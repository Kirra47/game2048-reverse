package d0;

import android.content.Context;
import d0.j;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class f implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2403b;
    public final /* synthetic */ e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2404d;

    public f(String str, Context context, e eVar, int i3) {
        this.f2402a = str;
        this.f2403b = context;
        this.c = eVar;
        this.f2404d = i3;
    }

    @Override // java.util.concurrent.Callable
    public j.a call() {
        return j.a(this.f2402a, this.f2403b, this.c, this.f2404d);
    }
}
