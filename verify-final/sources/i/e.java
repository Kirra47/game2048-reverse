package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public class e extends b implements Menu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0.a f3185d;

    public e(Context context, b0.a aVar) {
        super(context);
        if (aVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f3185d = aVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i3) {
        return c(this.f3185d.add(i3));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i5, int i6, int i7) {
        return c(this.f3185d.add(i3, i5, i6, i7));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i5, int i6, CharSequence charSequence) {
        return c(this.f3185d.add(i3, i5, i6, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return c(this.f3185d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i3, int i5, int i6, ComponentName componentName, Intent[] intentArr, Intent intent, int i7, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f3185d.addIntentOptions(i3, i5, i6, componentName, intentArr, intent, i7, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i8 = 0; i8 < length; i8++) {
                menuItemArr[i8] = c(menuItemArr2[i8]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3) {
        return d(this.f3185d.addSubMenu(i3));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i5, int i6, int i7) {
        return d(this.f3185d.addSubMenu(i3, i5, i6, i7));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i5, int i6, CharSequence charSequence) {
        return d(this.f3185d.addSubMenu(i3, i5, i6, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return d(this.f3185d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        n.g<b0.b, MenuItem> gVar = this.f3174b;
        if (gVar != null) {
            gVar.clear();
        }
        n.g<b0.c, SubMenu> gVar2 = this.c;
        if (gVar2 != null) {
            gVar2.clear();
        }
        this.f3185d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f3185d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i3) {
        return c(this.f3185d.findItem(i3));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i3) {
        return c(this.f3185d.getItem(i3));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f3185d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return this.f3185d.isShortcutKey(i3, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i3, int i5) {
        return this.f3185d.performIdentifierAction(i3, i5);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i3, KeyEvent keyEvent, int i5) {
        return this.f3185d.performShortcut(i3, keyEvent, i5);
    }

    @Override // android.view.Menu
    public void removeGroup(int i3) {
        if (this.f3174b != null) {
            int i5 = 0;
            while (true) {
                n.g<b0.b, MenuItem> gVar = this.f3174b;
                if (i5 >= gVar.f3468h) {
                    break;
                }
                if (gVar.h(i5).getGroupId() == i3) {
                    this.f3174b.j(i5);
                    i5--;
                }
                i5++;
            }
        }
        this.f3185d.removeGroup(i3);
    }

    @Override // android.view.Menu
    public void removeItem(int i3) {
        if (this.f3174b != null) {
            int i5 = 0;
            while (true) {
                n.g<b0.b, MenuItem> gVar = this.f3174b;
                if (i5 >= gVar.f3468h) {
                    break;
                }
                if (gVar.h(i5).getItemId() == i3) {
                    this.f3174b.j(i5);
                    break;
                }
                i5++;
            }
        }
        this.f3185d.removeItem(i3);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i3, boolean z4, boolean z5) {
        this.f3185d.setGroupCheckable(i3, z4, z5);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i3, boolean z4) {
        this.f3185d.setGroupEnabled(i3, z4);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i3, boolean z4) {
        this.f3185d.setGroupVisible(i3, z4);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.f3185d.setQwertyMode(z4);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f3185d.size();
    }
}
