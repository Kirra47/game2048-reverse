package i;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class a implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f3161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f3162b;
    public Intent c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f3163d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f3165f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f3166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f3167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f3168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f3169k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3164e = 4096;
    public int g = 4096;
    public ColorStateList l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f3170m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3171n = false;
    public boolean o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3172p = 16;

    public a(Context context, int i3, int i5, int i6, CharSequence charSequence) {
        this.f3167i = context;
        this.f3161a = charSequence;
    }

    @Override // b0.b
    public b0.b a(g0.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b
    public g0.b b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.f3166h;
        if (drawable != null) {
            if (this.f3171n || this.o) {
                Drawable drawableG = a0.a.g(drawable);
                this.f3166h = drawableG;
                Drawable drawableMutate = drawableG.mutate();
                this.f3166h = drawableMutate;
                if (this.f3171n) {
                    drawableMutate.setTintList(this.l);
                }
                if (this.o) {
                    this.f3166h.setTintMode(this.f3170m);
                }
            }
        }
    }

    @Override // b0.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // b0.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.g;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f3165f;
    }

    @Override // b0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f3168j;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f3166h;
    }

    @Override // b0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.l;
    }

    @Override // b0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f3170m;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.c;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f3164e;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f3163d;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f3161a;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f3162b;
        return charSequence != null ? charSequence : this.f3161a;
    }

    @Override // b0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f3169k;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // b0.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f3172p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f3172p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f3172p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f3172p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setActionView(int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.f3165f = Character.toLowerCase(c);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i3) {
        this.f3165f = Character.toLowerCase(c);
        this.g = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z4) {
        this.f3172p = (z4 ? 1 : 0) | (this.f3172p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z4) {
        this.f3172p = (z4 ? 2 : 0) | (this.f3172p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f3168j = charSequence;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public b0.b setContentDescription(CharSequence charSequence) {
        this.f3168j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z4) {
        this.f3172p = (z4 ? 16 : 0) | (this.f3172p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i3) {
        Context context = this.f3167i;
        Object obj = x.a.f4239a;
        this.f3166h = context.getDrawable(i3);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f3166h = drawable;
        c();
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.l = colorStateList;
        this.f3171n = true;
        c();
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f3170m = mode;
        this.o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.f3163d = c;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i3) {
        this.f3163d = c;
        this.f3164e = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c5) {
        this.f3163d = c;
        this.f3165f = Character.toLowerCase(c5);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setShortcut(char c, char c5, int i3, int i5) {
        this.f3163d = c;
        this.f3164e = KeyEvent.normalizeMetaState(i3);
        this.f3165f = Character.toLowerCase(c5);
        this.g = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public void setShowAsAction(int i3) {
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i3) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i3) {
        this.f3161a = this.f3167i.getResources().getString(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f3161a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f3162b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f3169k = charSequence;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public b0.b setTooltipText(CharSequence charSequence) {
        this.f3169k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z4) {
        this.f3172p = (this.f3172p & 8) | (z4 ? 0 : 8);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }
}
