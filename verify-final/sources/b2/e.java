package b2;

import android.view.View;
import g0.o;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1563b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1565e;

    public e(View view) {
        this.f1562a = view;
    }

    public void a() {
        View view = this.f1562a;
        o.n(view, this.f1564d - (view.getTop() - this.f1563b));
        View view2 = this.f1562a;
        o.m(view2, this.f1565e - (view2.getLeft() - this.c));
    }
}
