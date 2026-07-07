package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.c;
import c0.a;

/* JADX INFO: loaded from: classes.dex */
public class g implements a.InterfaceC0012a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f942b;
    public final /* synthetic */ c.b c;

    public g(c cVar, View view, ViewGroup viewGroup, c.b bVar) {
        this.f941a = view;
        this.f942b = viewGroup;
        this.c = bVar;
    }

    @Override // c0.a.InterfaceC0012a
    public void a() {
        this.f941a.clearAnimation();
        this.f942b.endViewTransition(this.f941a);
        this.c.a();
    }
}
