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
    public Context f3019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActionBarContextView f3020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a.InterfaceC0049a f3021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference<View> f3022k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.appcompat.view.menu.e f3023m;

    public d(Context context, ActionBarContextView actionBarContextView, a.InterfaceC0049a interfaceC0049a, boolean z4) {
        this.f3019h = context;
        this.f3020i = actionBarContextView;
        this.f3021j = interfaceC0049a;
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(actionBarContextView.getContext());
        eVar.l = 1;
        this.f3023m = eVar;
        eVar.f211e = this;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f3021j.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        i();
        androidx.appcompat.widget.c cVar = this.f3020i.f407i;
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
        this.f3020i.sendAccessibilityEvent(32);
        this.f3021j.d(this);
    }

    @Override // h.a
    public View d() {
        WeakReference<View> weakReference = this.f3022k;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // h.a
    public Menu e() {
        return this.f3023m;
    }

    @Override // h.a
    public MenuInflater f() {
        return new f(this.f3020i.getContext());
    }

    @Override // h.a
    public CharSequence g() {
        return this.f3020i.getSubtitle();
    }

    @Override // h.a
    public CharSequence h() {
        return this.f3020i.getTitle();
    }

    @Override // h.a
    public void i() {
        this.f3021j.c(this, this.f3023m);
    }

    @Override // h.a
    public boolean j() {
        return this.f3020i.f291x;
    }

    @Override // h.a
    public void k(View view) {
        this.f3020i.setCustomView(view);
        this.f3022k = view != null ? new WeakReference<>(view) : null;
    }

    @Override // h.a
    public void l(int i3) {
        this.f3020i.setSubtitle(this.f3019h.getString(i3));
    }

    @Override // h.a
    public void m(CharSequence charSequence) {
        this.f3020i.setSubtitle(charSequence);
    }

    @Override // h.a
    public void n(int i3) {
        this.f3020i.setTitle(this.f3019h.getString(i3));
    }

    @Override // h.a
    public void o(CharSequence charSequence) {
        this.f3020i.setTitle(charSequence);
    }

    @Override // h.a
    public void p(boolean z4) {
        this.g = z4;
        this.f3020i.setTitleOptional(z4);
    }
}
