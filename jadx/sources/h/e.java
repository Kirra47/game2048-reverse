package h;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import h.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h.a f3011b;

    public static class a implements a.InterfaceC0049a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f3012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f3013b;
        public final ArrayList<e> c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final n.g<Menu, Menu> f3014d = new n.g<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f3013b = context;
            this.f3012a = callback;
        }

        @Override // h.a.InterfaceC0049a
        public boolean a(h.a aVar, MenuItem menuItem) {
            return this.f3012a.onActionItemClicked(e(aVar), new i.c(this.f3013b, (b0.b) menuItem));
        }

        @Override // h.a.InterfaceC0049a
        public boolean b(h.a aVar, Menu menu) {
            return this.f3012a.onCreateActionMode(e(aVar), f(menu));
        }

        @Override // h.a.InterfaceC0049a
        public boolean c(h.a aVar, Menu menu) {
            return this.f3012a.onPrepareActionMode(e(aVar), f(menu));
        }

        @Override // h.a.InterfaceC0049a
        public void d(h.a aVar) {
            this.f3012a.onDestroyActionMode(e(aVar));
        }

        public ActionMode e(h.a aVar) {
            int size = this.c.size();
            for (int i3 = 0; i3 < size; i3++) {
                e eVar = this.c.get(i3);
                if (eVar != null && eVar.f3011b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f3013b, aVar);
            this.c.add(eVar2);
            return eVar2;
        }

        public final Menu f(Menu menu) {
            Menu orDefault = this.f3014d.getOrDefault(menu, null);
            if (orDefault != null) {
                return orDefault;
            }
            i.e eVar = new i.e(this.f3013b, (b0.a) menu);
            this.f3014d.put(menu, eVar);
            return eVar;
        }
    }

    public e(Context context, h.a aVar) {
        this.f3010a = context;
        this.f3011b = aVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f3011b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f3011b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new i.e(this.f3010a, (b0.a) this.f3011b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f3011b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f3011b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f3011b.f3000f;
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f3011b.h();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f3011b.g;
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f3011b.i();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f3011b.j();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f3011b.k(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i3) {
        this.f3011b.l(i3);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f3011b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f3011b.f3000f = obj;
    }

    @Override // android.view.ActionMode
    public void setTitle(int i3) {
        this.f3011b.n(i3);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f3011b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z4) {
        this.f3011b.p(z4);
    }
}
