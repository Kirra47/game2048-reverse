package h;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import h.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class d extends a implements e.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f3005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActionBarContextView f3006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a.InterfaceC0049a f3007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference<View> f3008k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.appcompat.view.menu.e f3009m;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0049a interfaceC0049a, boolean z4) {
        this.f3005h = context;
        this.f3006i = actionBarContextView;
        this.f3007j = interfaceC0049a;
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(actionBarContextView.getContext());
        eVar.l = 1;
        this.f3009m = eVar;
        eVar.f211e = this;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f3007j.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        i();
        androidx.appcompat.widget.c cVar = this.f3006i.f407i;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // h.a
    public void c() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.f3006i.sendAccessibilityEvent(32);
        this.f3007j.d(this);
    }

    @Override // h.a
    public View d() {
        WeakReference<View> weakReference = this.f3008k;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // h.a
    public Menu e() {
        return this.f3009m;
    }

    @Override // h.a
    public MenuInflater f() {
        return new f(this.f3006i.getContext());
    }

    @Override // h.a
    public CharSequence g() {
        return this.f3006i.getSubtitle();
    }

    @Override // h.a
    public CharSequence h() {
        return this.f3006i.getTitle();
    }

    @Override // h.a
    public void i() {
        this.f3007j.c(this, this.f3009m);
    }

    @Override // h.a
    public boolean j() {
        return this.f3006i.f291x;
    }

    @Override // h.a
    public void k(View view) {
        this.f3006i.setCustomView(view);
        this.f3008k = view != null ? new WeakReference<>(view) : null;
    }

    @Override // h.a
    public void l(int i3) {
        this.f3006i.setSubtitle(this.f3005h.getString(i3));
    }

    @Override // h.a
    public void m(CharSequence charSequence) {
        this.f3006i.setSubtitle(charSequence);
    }

    @Override // h.a
    public void n(int i3) {
        this.f3006i.setTitle(this.f3005h.getString(i3));
    }

    @Override // h.a
    public void o(CharSequence charSequence) {
        this.f3006i.setTitle(charSequence);
    }

    @Override // h.a
    public void p(boolean z4) {
        this.g = z4;
        this.f3006i.setTitleOptional(z4);
    }
}
