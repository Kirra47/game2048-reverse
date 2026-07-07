package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class x<E> extends androidx.activity.result.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Activity f1100f;
    public final Context g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f1101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a0 f1102i;

    public x(p pVar) {
        Handler handler = new Handler();
        this.f1102i = new b0();
        this.f1100f = pVar;
        v2.e.m(pVar, "context == null");
        this.g = pVar;
        this.f1101h = handler;
    }

    public abstract E t();

    public abstract LayoutInflater u();

    public abstract boolean v(m mVar);

    public abstract void w();
}
