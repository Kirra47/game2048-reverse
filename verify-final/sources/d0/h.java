package d0;

import android.content.Context;
import d0.j;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class h implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2421b;
    public final /* synthetic */ e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2422d;

    public h(String str, Context context, e eVar, int i3) {
        this.f2420a = str;
        this.f2421b = context;
        this.c = eVar;
        this.f2422d = i3;
    }

    @Override // java.util.concurrent.Callable
    public j.a call() {
        return j.a(this.f2420a, this.f2421b, this.c, this.f2422d);
    }
}
