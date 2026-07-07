package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.appcompat.view.menu.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f166f;
    public Context g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayoutInflater f168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i.a f169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f170k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f172n;

    public a(Context context, int i3, int i5) {
        this.f166f = context;
        this.f168i = LayoutInflater.from(context);
        this.f170k = i3;
        this.l = i5;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void h(i.a aVar) {
        this.f169j = aVar;
    }
}
