package i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n.g<b0.b, MenuItem> f3160b;
    public n.g<b0.c, SubMenu> c;

    public b(Context context) {
        this.f3159a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof b0.b)) {
            return menuItem;
        }
        b0.b bVar = (b0.b) menuItem;
        if (this.f3160b == null) {
            this.f3160b = new n.g<>();
        }
        MenuItem orDefault = this.f3160b.getOrDefault(menuItem, null);
        if (orDefault != null) {
            return orDefault;
        }
        c cVar = new c(this.f3159a, bVar);
        this.f3160b.put(bVar, cVar);
        return cVar;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof b0.c)) {
            return subMenu;
        }
        b0.c cVar = (b0.c) subMenu;
        if (this.c == null) {
            this.c = new n.g<>();
        }
        SubMenu subMenu2 = this.c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        g gVar = new g(this.f3159a, cVar);
        this.c.put(cVar, gVar);
        return gVar;
    }
}
