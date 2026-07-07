package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import g0.p;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e implements b0.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f207y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f209b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<g> f212f;
    public ArrayList<g> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<g> f214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<g> f215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f216k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f218n;
    public View o;
    public g v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f225x;
    public int l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f219p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f220q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f221r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f222s = false;
    public ArrayList<g> t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CopyOnWriteArrayList<WeakReference<i>> f223u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f224w = false;

    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    public interface b {
        boolean a(g gVar);
    }

    public e(Context context) {
        boolean zShouldShowMenuShortcutsWhenKeyboardPresent;
        boolean z4 = false;
        this.f208a = context;
        Resources resources = context.getResources();
        this.f209b = resources;
        this.f212f = new ArrayList<>();
        this.g = new ArrayList<>();
        this.f213h = true;
        this.f214i = new ArrayList<>();
        this.f215j = new ArrayList<>();
        this.f216k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = p.f2941a;
            if (Build.VERSION.SDK_INT >= 28) {
                zShouldShowMenuShortcutsWhenKeyboardPresent = viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zShouldShowMenuShortcutsWhenKeyboardPresent = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zShouldShowMenuShortcutsWhenKeyboardPresent) {
                z4 = true;
            }
        }
        this.f210d = z4;
    }

    public MenuItem a(int i3, int i5, int i6, CharSequence charSequence) {
        int i7;
        int i8 = ((-65536) & i6) >> 16;
        if (i8 >= 0) {
            int[] iArr = f207y;
            if (i8 < iArr.length) {
                int i9 = (iArr[i8] << 16) | (65535 & i6);
                g gVar = new g(this, i3, i5, i6, i9, charSequence, this.l);
                ArrayList<g> arrayList = this.f212f;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        i7 = 0;
                        break;
                    }
                    if (arrayList.get(size).f230d <= i9) {
                        i7 = size + 1;
                        break;
                    }
                }
                arrayList.add(i7, gVar);
                p(true);
                return gVar;
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public MenuItem add(int i3) {
        return a(0, 0, 0, this.f209b.getString(i3));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i5, int i6, int i7) {
        return a(i3, i5, i6, this.f209b.getString(i7));
    }

    @Override // android.view.Menu
    public MenuItem add(int i3, int i5, int i6, CharSequence charSequence) {
        return a(i3, i5, i6, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i3, int i5, int i6, ComponentName componentName, Intent[] intentArr, Intent intent, int i7, MenuItem[] menuItemArr) {
        int i8;
        PackageManager packageManager = this.f208a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i7 & 1) == 0) {
            removeGroup(i3);
        }
        for (int i9 = 0; i9 < size; i9++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i9);
            int i10 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i10 < 0 ? intent : intentArr[i10]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            g gVar = (g) a(i3, i5, i6, resolveInfo.loadLabel(packageManager));
            gVar.setIcon(resolveInfo.loadIcon(packageManager));
            gVar.setIntent(intent2);
            if (menuItemArr != null && (i8 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i8] = gVar;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3) {
        return addSubMenu(0, 0, 0, this.f209b.getString(i3));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i5, int i6, int i7) {
        return addSubMenu(i3, i5, i6, this.f209b.getString(i7));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i3, int i5, int i6, CharSequence charSequence) {
        g gVar = (g) a(i3, i5, i6, charSequence);
        l lVar = new l(this.f208a, this, gVar);
        gVar.o = lVar;
        lVar.setHeaderTitle(gVar.f231e);
        return lVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(i iVar, Context context) {
        this.f223u.add(new WeakReference<>(iVar));
        iVar.e(context, this);
        this.f216k = true;
    }

    public final void c(boolean z4) {
        if (this.f222s) {
            return;
        }
        this.f222s = true;
        for (WeakReference<i> weakReference : this.f223u) {
            i iVar = weakReference.get();
            if (iVar == null) {
                this.f223u.remove(weakReference);
            } else {
                iVar.b(this, z4);
            }
        }
        this.f222s = false;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.v;
        if (gVar != null) {
            d(gVar);
        }
        this.f212f.clear();
        p(true);
    }

    public void clearHeader() {
        this.f218n = null;
        this.f217m = null;
        this.o = null;
        p(false);
    }

    @Override // android.view.Menu
    public void close() {
        c(true);
    }

    public boolean d(g gVar) {
        boolean zF = false;
        if (!this.f223u.isEmpty() && this.v == gVar) {
            y();
            for (WeakReference<i> weakReference : this.f223u) {
                i iVar = weakReference.get();
                if (iVar != null) {
                    zF = iVar.f(this, gVar);
                    if (zF) {
                        break;
                    }
                } else {
                    this.f223u.remove(weakReference);
                }
            }
            x();
            if (zF) {
                this.v = null;
            }
        }
        return zF;
    }

    public boolean e(e eVar, MenuItem menuItem) {
        a aVar = this.f211e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    public boolean f(g gVar) {
        boolean zG = false;
        if (this.f223u.isEmpty()) {
            return false;
        }
        y();
        for (WeakReference<i> weakReference : this.f223u) {
            i iVar = weakReference.get();
            if (iVar != null) {
                zG = iVar.g(this, gVar);
                if (zG) {
                    break;
                }
            } else {
                this.f223u.remove(weakReference);
            }
        }
        x();
        if (zG) {
            this.v = gVar;
        }
        return zG;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i3) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = this.f212f.get(i5);
            if (gVar.f228a == i3) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (menuItemFindItem = gVar.o.findItem(i3)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public g g(int i3, KeyEvent keyEvent) {
        ArrayList<g> arrayList = this.t;
        arrayList.clear();
        h(arrayList, i3, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zN = n();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = arrayList.get(i5);
            char c = zN ? gVar.f235j : gVar.f233h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zN && c == '\b' && i3 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i3) {
        return this.f212f.get(i3);
    }

    public void h(List<g> list, int i3, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i3 == 67) {
            int size = this.f212f.size();
            for (int i5 = 0; i5 < size; i5++) {
                g gVar = this.f212f.get(i5);
                if (gVar.hasSubMenu()) {
                    gVar.o.h(list, i3, keyEvent);
                }
                char c = zN ? gVar.f235j : gVar.f233h;
                if (((modifiers & 69647) == ((zN ? gVar.f236k : gVar.f234i) & 69647)) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zN && c == '\b' && i3 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f225x) {
            return true;
        }
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.f212f.get(i3).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public void i() {
        ArrayList<g> arrayListL = l();
        if (this.f216k) {
            boolean zD = false;
            for (WeakReference<i> weakReference : this.f223u) {
                i iVar = weakReference.get();
                if (iVar == null) {
                    this.f223u.remove(weakReference);
                } else {
                    zD |= iVar.d();
                }
            }
            if (zD) {
                this.f214i.clear();
                this.f215j.clear();
                int size = arrayListL.size();
                for (int i3 = 0; i3 < size; i3++) {
                    g gVar = arrayListL.get(i3);
                    (gVar.g() ? this.f214i : this.f215j).add(gVar);
                }
            } else {
                this.f214i.clear();
                this.f215j.clear();
                this.f215j.addAll(l());
            }
            this.f216k = false;
        }
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i3, KeyEvent keyEvent) {
        return g(i3, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public e k() {
        return this;
    }

    public ArrayList<g> l() {
        if (!this.f213h) {
            return this.g;
        }
        this.g.clear();
        int size = this.f212f.size();
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = this.f212f.get(i3);
            if (gVar.isVisible()) {
                this.g.add(gVar);
            }
        }
        this.f213h = false;
        this.f216k = true;
        return this.g;
    }

    public boolean m() {
        return this.f224w;
    }

    public boolean n() {
        return this.c;
    }

    public boolean o() {
        return this.f210d;
    }

    public void p(boolean z4) {
        if (this.f219p) {
            this.f220q = true;
            if (z4) {
                this.f221r = true;
                return;
            }
            return;
        }
        if (z4) {
            this.f213h = true;
            this.f216k = true;
        }
        if (this.f223u.isEmpty()) {
            return;
        }
        y();
        for (WeakReference<i> weakReference : this.f223u) {
            i iVar = weakReference.get();
            if (iVar == null) {
                this.f223u.remove(weakReference);
            } else {
                iVar.j(z4);
            }
        }
        x();
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i3, int i5) {
        return q(findItem(i3), i5);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i3, KeyEvent keyEvent, int i5) {
        g gVarG = g(i3, keyEvent);
        boolean zR = gVarG != null ? r(gVarG, null, i5) : false;
        if ((i5 & 2) != 0) {
            c(true);
        }
        return zR;
    }

    public boolean q(MenuItem menuItem, int i3) {
        return r(menuItem, null, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8 A[PHI: r1
      0x00c8: PHI (r1v11 boolean) = (r1v10 boolean), (r1v9 boolean), (r1v13 boolean) binds: [B:68:0x00c6, B:43:0x006a, B:36:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean r(MenuItem menuItem, i iVar, int i3) {
        boolean zExpandActionView;
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = gVar.f239p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(gVar)) {
            e eVar = gVar.f238n;
            if (!eVar.e(eVar, gVar)) {
                Intent intent = gVar.g;
                if (intent != null) {
                    try {
                        gVar.f238n.f208a.startActivity(intent);
                    } catch (ActivityNotFoundException e5) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e5);
                        g0.b bVar = gVar.A;
                        if (bVar == null) {
                        }
                        g0.b bVar2 = gVar.A;
                        if (bVar2 == null) {
                        }
                        if (!gVar.f()) {
                        }
                        return zExpandActionView;
                    }
                } else {
                    g0.b bVar3 = gVar.A;
                    zExpandActionView = bVar3 == null && bVar3.e();
                }
            }
        }
        g0.b bVar22 = gVar.A;
        boolean z4 = bVar22 == null && bVar22.a();
        if (!gVar.f()) {
            zExpandActionView |= gVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (gVar.hasSubMenu() || z4) {
            if ((i3 & 4) == 0) {
                c(false);
            }
            if (!gVar.hasSubMenu()) {
                l lVar = new l(this.f208a, this, gVar);
                gVar.o = lVar;
                lVar.setHeaderTitle(gVar.f231e);
            }
            l lVar2 = gVar.o;
            if (z4) {
                bVar22.f(lVar2);
            }
            if (!this.f223u.isEmpty()) {
                zI = iVar != null ? iVar.i(lVar2) : false;
                for (WeakReference<i> weakReference : this.f223u) {
                    i iVar2 = weakReference.get();
                    if (iVar2 == null) {
                        this.f223u.remove(weakReference);
                    } else if (!zI) {
                        zI = iVar2.i(lVar2);
                    }
                }
            }
            zExpandActionView |= zI;
            if (!zExpandActionView) {
            }
        } else if ((i3 & 1) == 0) {
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public void removeGroup(int i3) {
        int size = size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (this.f212f.get(i5).f229b == i3) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 >= 0) {
            int size2 = this.f212f.size() - i5;
            int i6 = 0;
            while (true) {
                int i7 = i6 + 1;
                if (i6 >= size2 || this.f212f.get(i5).f229b != i3) {
                    break;
                }
                s(i5, false);
                i6 = i7;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i3) {
        int size = size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (this.f212f.get(i5).f228a == i3) {
                break;
            } else {
                i5++;
            }
        }
        s(i5, true);
    }

    public final void s(int i3, boolean z4) {
        if (i3 < 0 || i3 >= this.f212f.size()) {
            return;
        }
        this.f212f.remove(i3);
        if (z4) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i3, boolean z4, boolean z5) {
        int size = this.f212f.size();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = this.f212f.get(i5);
            if (gVar.f229b == i3) {
                gVar.f245x = (gVar.f245x & (-5)) | (z5 ? 4 : 0);
                gVar.setCheckable(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z4) {
        this.f224w = z4;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i3, boolean z4) {
        int size = this.f212f.size();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = this.f212f.get(i5);
            if (gVar.f229b == i3) {
                gVar.setEnabled(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i3, boolean z4) {
        int size = this.f212f.size();
        boolean z5 = false;
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = this.f212f.get(i5);
            if (gVar.f229b == i3 && gVar.l(z4)) {
                z5 = true;
            }
        }
        if (z5) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.c = z4;
        p(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f212f.size();
    }

    public void t(i iVar) {
        for (WeakReference<i> weakReference : this.f223u) {
            i iVar2 = weakReference.get();
            if (iVar2 == null || iVar2 == iVar) {
                this.f223u.remove(weakReference);
            }
        }
    }

    public void u(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((l) item.getSubMenu()).u(bundle);
            }
        }
        int i5 = bundle.getInt("android:menu:expandedactionview");
        if (i5 <= 0 || (menuItemFindItem = findItem(i5)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void v(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = getItem(i3);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((l) item.getSubMenu()).v(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void w(int i3, CharSequence charSequence, int i5, Drawable drawable, View view) {
        Resources resources = this.f209b;
        if (view != null) {
            this.o = view;
            this.f217m = null;
            this.f218n = null;
        } else {
            if (i3 > 0) {
                this.f217m = resources.getText(i3);
            } else if (charSequence != null) {
                this.f217m = charSequence;
            }
            if (i5 > 0) {
                Context context = this.f208a;
                Object obj = x.a.f4225a;
                this.f218n = context.getDrawable(i5);
            } else if (drawable != null) {
                this.f218n = drawable;
            }
            this.o = null;
        }
        p(false);
    }

    public void x() {
        this.f219p = false;
        if (this.f220q) {
            this.f220q = false;
            p(this.f221r);
        }
    }

    public void y() {
        if (this.f219p) {
            return;
        }
        this.f219p = true;
        this.f220q = false;
        this.f221r = false;
    }
}
