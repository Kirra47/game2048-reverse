package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import g0.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b0.b {
    public g0.b A;
    public MenuItem.OnActionExpandListener B;
    public ContextMenu.ContextMenuInfo D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f229b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f232f;
    public Intent g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f233h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f235j;
    public Drawable l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e f238n;
    public l o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f239p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f240q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f241r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f246y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f247z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f234i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f236k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f237m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f242s = null;
    public PorterDuff.Mode t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f243u = false;
    public boolean v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f244w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f245x = 16;
    public boolean C = false;

    public class a implements b.a {
        public a() {
        }
    }

    public g(e eVar, int i3, int i5, int i6, int i7, CharSequence charSequence, int i8) {
        this.f246y = 0;
        this.f238n = eVar;
        this.f228a = i5;
        this.f229b = i3;
        this.c = i6;
        this.f230d = i7;
        this.f231e = charSequence;
        this.f246y = i8;
    }

    public static void c(StringBuilder sb, int i3, int i5, String str) {
        if ((i3 & i5) == i5) {
            sb.append(str);
        }
    }

    @Override // b0.b
    public b0.b a(g0.b bVar) {
        g0.b bVar2 = this.A;
        if (bVar2 != null) {
            bVar2.f2924a = null;
        }
        this.f247z = null;
        this.A = bVar;
        this.f238n.p(true);
        g0.b bVar3 = this.A;
        if (bVar3 != null) {
            bVar3.h(new a());
        }
        return this;
    }

    @Override // b0.b
    public g0.b b() {
        return this.A;
    }

    @Override // b0.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f246y & 8) == 0) {
            return false;
        }
        if (this.f247z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f238n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f244w && (this.f243u || this.v)) {
            drawable = a0.a.g(drawable).mutate();
            if (this.f243u) {
                drawable.setTintList(this.f242s);
            }
            if (this.v) {
                drawable.setTintMode(this.t);
            }
            this.f244w = false;
        }
        return drawable;
    }

    public char e() {
        return this.f238n.n() ? this.f235j : this.f233h;
    }

    @Override // b0.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!f()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f238n.f(this);
        }
        return false;
    }

    public boolean f() {
        g0.b bVar;
        if ((this.f246y & 8) == 0) {
            return false;
        }
        if (this.f247z == null && (bVar = this.A) != null) {
            this.f247z = bVar.d(this);
        }
        return this.f247z != null;
    }

    public boolean g() {
        return (this.f245x & 32) == 32;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // b0.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f247z;
        if (view != null) {
            return view;
        }
        g0.b bVar = this.A;
        if (bVar == null) {
            return null;
        }
        View viewD = bVar.d(this);
        this.f247z = viewD;
        return viewD;
    }

    @Override // b0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f236k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f235j;
    }

    @Override // b0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f240q;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f229b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.l;
        if (drawable != null) {
            return d(drawable);
        }
        int i3 = this.f237m;
        if (i3 == 0) {
            return null;
        }
        Drawable drawableB = e.a.b(this.f238n.f208a, i3);
        this.f237m = 0;
        this.l = drawableB;
        return d(drawableB);
    }

    @Override // b0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f242s;
    }

    @Override // b0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.t;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f228a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.D;
    }

    @Override // b0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f234i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f233h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f231e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f232f;
        return charSequence != null ? charSequence : this.f231e;
    }

    @Override // b0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f241r;
    }

    public boolean h() {
        return (this.f245x & 4) != 0;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.o != null;
    }

    public b0.b i(View view) {
        int i3;
        this.f247z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i3 = this.f228a) > 0) {
            view.setId(i3);
        }
        e eVar = this.f238n;
        eVar.f216k = true;
        eVar.p(true);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f245x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f245x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f245x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        g0.b bVar = this.A;
        return (bVar == null || !bVar.g()) ? (this.f245x & 8) == 0 : (this.f245x & 8) == 0 && this.A.b();
    }

    public void j(boolean z4) {
        int i3 = this.f245x;
        int i5 = (z4 ? 2 : 0) | (i3 & (-3));
        this.f245x = i5;
        if (i3 != i5) {
            this.f238n.p(false);
        }
    }

    public void k(boolean z4) {
        this.f245x = z4 ? this.f245x | 32 : this.f245x & (-33);
    }

    public boolean l(boolean z4) {
        int i3 = this.f245x;
        int i5 = (z4 ? 0 : 8) | (i3 & (-9));
        this.f245x = i5;
        return i3 != i5;
    }

    public boolean m() {
        return this.f238n.o() && e() != 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setActionView(int i3) {
        Context context = this.f238n.f208a;
        i(LayoutInflater.from(context).inflate(i3, (ViewGroup) new LinearLayout(context), false));
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        i(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if (this.f235j == c) {
            return this;
        }
        this.f235j = Character.toLowerCase(c);
        this.f238n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i3) {
        if (this.f235j == c && this.f236k == i3) {
            return this;
        }
        this.f235j = Character.toLowerCase(c);
        this.f236k = KeyEvent.normalizeMetaState(i3);
        this.f238n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z4) {
        int i3 = this.f245x;
        int i5 = (z4 ? 1 : 0) | (i3 & (-2));
        this.f245x = i5;
        if (i3 != i5) {
            this.f238n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z4) {
        if ((this.f245x & 4) != 0) {
            e eVar = this.f238n;
            Objects.requireNonNull(eVar);
            int groupId = getGroupId();
            int size = eVar.f212f.size();
            eVar.y();
            for (int i3 = 0; i3 < size; i3++) {
                g gVar = eVar.f212f.get(i3);
                if (gVar.f229b == groupId && gVar.h() && gVar.isCheckable()) {
                    gVar.j(gVar == this);
                }
            }
            eVar.x();
        } else {
            j(z4);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f240q = charSequence;
        this.f238n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public b0.b setContentDescription(CharSequence charSequence) {
        this.f240q = charSequence;
        this.f238n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z4) {
        this.f245x = z4 ? this.f245x | 16 : this.f245x & (-17);
        this.f238n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i3) {
        this.l = null;
        this.f237m = i3;
        this.f244w = true;
        this.f238n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f237m = 0;
        this.l = drawable;
        this.f244w = true;
        this.f238n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f242s = colorStateList;
        this.f243u = true;
        this.f244w = true;
        this.f238n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.t = mode;
        this.v = true;
        this.f244w = true;
        this.f238n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if (this.f233h == c) {
            return this;
        }
        this.f233h = c;
        this.f238n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i3) {
        if (this.f233h == c && this.f234i == i3) {
            return this;
        }
        this.f233h = c;
        this.f234i = KeyEvent.normalizeMetaState(i3);
        this.f238n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f239p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c5) {
        this.f233h = c;
        this.f235j = Character.toLowerCase(c5);
        this.f238n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setShortcut(char c, char c5, int i3, int i5) {
        this.f233h = c;
        this.f234i = KeyEvent.normalizeMetaState(i3);
        this.f235j = Character.toLowerCase(c5);
        this.f236k = KeyEvent.normalizeMetaState(i5);
        this.f238n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public void setShowAsAction(int i3) {
        int i5 = i3 & 3;
        if (i5 != 0 && i5 != 1 && i5 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f246y = i3;
        e eVar = this.f238n;
        eVar.f216k = true;
        eVar.p(true);
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i3) {
        setShowAsAction(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i3) {
        setTitle(this.f238n.f208a.getString(i3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f231e = charSequence;
        this.f238n.p(false);
        l lVar = this.o;
        if (lVar != null) {
            lVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f232f = charSequence;
        this.f238n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f241r = charSequence;
        this.f238n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public b0.b setTooltipText(CharSequence charSequence) {
        this.f241r = charSequence;
        this.f238n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z4) {
        if (l(z4)) {
            e eVar = this.f238n;
            eVar.f213h = true;
            eVar.p(true);
        }
        return this;
    }

    public String toString() {
        CharSequence charSequence = this.f231e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }
}
