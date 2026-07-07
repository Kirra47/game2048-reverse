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
    public CharSequence f3147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f3148b;
    public Intent c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f3149d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f3151f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f3152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f3153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f3154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f3155k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3150e = 4096;
    public int g = 4096;
    public ColorStateList l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f3156m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3157n = false;
    public boolean o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3158p = 16;

    public a(Context context, int i3, int i5, int i6, CharSequence charSequence) {
        this.f3153i = context;
        this.f3147a = charSequence;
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
        Drawable drawable = this.f3152h;
        if (drawable != null) {
            if (this.f3157n || this.o) {
                Drawable drawableG = a0.a.g(drawable);
                this.f3152h = drawableG;
                Drawable drawableMutate = drawableG.mutate();
                this.f3152h = drawableMutate;
                if (this.f3157n) {
                    drawableMutate.setTintList(this.l);
                }
                if (this.o) {
                    this.f3152h.setTintMode(this.f3156m);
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
        return this.f3151f;
    }

    @Override // b0.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f3154j;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f3152h;
    }

    @Override // b0.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.l;
    }

    @Override // b0.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f3156m;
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
        return this.f3150e;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f3149d;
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
        return this.f3147a;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f3148b;
        return charSequence != null ? charSequence : this.f3147a;
    }

    @Override // b0.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f3155k;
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
        return (this.f3158p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f3158p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f3158p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f3158p & 8) == 0;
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
        this.f3151f = Character.toLowerCase(c);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int i3) {
        this.f3151f = Character.toLowerCase(c);
        this.g = KeyEvent.normalizeMetaState(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z4) {
        this.f3158p = (z4 ? 1 : 0) | (this.f3158p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z4) {
        this.f3158p = (z4 ? 2 : 0) | (this.f3158p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f3154j = charSequence;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public b0.b setContentDescription(CharSequence charSequence) {
        this.f3154j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z4) {
        this.f3158p = (z4 ? 16 : 0) | (this.f3158p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i3) {
        Context context = this.f3153i;
        Object obj = x.a.f4225a;
        this.f3152h = context.getDrawable(i3);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f3152h = drawable;
        c();
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.l = colorStateList;
        this.f3157n = true;
        c();
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f3156m = mode;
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
        this.f3149d = c;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int i3) {
        this.f3149d = c;
        this.f3150e = KeyEvent.normalizeMetaState(i3);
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
        this.f3149d = c;
        this.f3151f = Character.toLowerCase(c5);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setShortcut(char c, char c5, int i3, int i5) {
        this.f3149d = c;
        this.f3150e = KeyEvent.normalizeMetaState(i3);
        this.f3151f = Character.toLowerCase(c5);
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
        this.f3147a = this.f3153i.getResources().getString(i3);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f3147a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f3148b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f3155k = charSequence;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public b0.b setTooltipText(CharSequence charSequence) {
        this.f3155k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z4) {
        this.f3158p = (this.f3158p & 8) | (z4 ? 0 : 8);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }
}
