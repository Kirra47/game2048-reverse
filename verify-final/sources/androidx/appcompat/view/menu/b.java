package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.n0;
import androidx.appcompat.widget.o0;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i.d implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean B;
    public i.a C;
    public ViewTreeObserver D;
    public PopupWindow.OnDismissListener E;
    public boolean F;
    public final Context g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f176k;
    public final Handler l;
    public View t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f183u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f184w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f185x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f186y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f187z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<e> f177m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List<d> f178n = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f179p = new ViewOnAttachStateChangeListenerC0001b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final n0 f180q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f181r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f182s = 0;
    public boolean A = false;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!b.this.c() || b.this.f178n.size() <= 0 || b.this.f178n.get(0).f194a.C) {
                return;
            }
            View view = b.this.f183u;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator<d> it = b.this.f178n.iterator();
            while (it.hasNext()) {
                it.next().f194a.a();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    public class ViewOnAttachStateChangeListenerC0001b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0001b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.D;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.D = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.D.removeGlobalOnLayoutListener(bVar.o);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements n0 {

        public class a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ d f191f;
            public final /* synthetic */ MenuItem g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ e f192h;

            public a(d dVar, MenuItem menuItem, e eVar) {
                this.f191f = dVar;
                this.g = menuItem;
                this.f192h = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f191f;
                if (dVar != null) {
                    b.this.F = true;
                    dVar.f195b.c(false);
                    b.this.F = false;
                }
                if (this.g.isEnabled() && this.g.hasSubMenu()) {
                    this.f192h.q(this.g, 4);
                }
            }
        }

        public c() {
        }

        @Override // androidx.appcompat.widget.n0
        public void b(e eVar, MenuItem menuItem) {
            b.this.l.removeCallbacksAndMessages(null);
            int size = b.this.f178n.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    i3 = -1;
                    break;
                } else if (eVar == b.this.f178n.get(i3).f195b) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 == -1) {
                return;
            }
            int i5 = i3 + 1;
            b.this.l.postAtTime(new a(i5 < b.this.f178n.size() ? b.this.f178n.get(i5) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.n0
        public void h(e eVar, MenuItem menuItem) {
            b.this.l.removeCallbacksAndMessages(eVar);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o0 f194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f195b;
        public final int c;

        public d(o0 o0Var, e eVar, int i3) {
            this.f194a = o0Var;
            this.f195b = eVar;
            this.c = i3;
        }
    }

    public b(Context context, View view, int i3, int i5, boolean z4) {
        this.g = context;
        this.t = view;
        this.f174i = i3;
        this.f175j = i5;
        this.f176k = z4;
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        this.v = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f173h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.l = new Handler();
    }

    @Override // i.f
    public void a() {
        if (c()) {
            return;
        }
        Iterator<e> it = this.f177m.iterator();
        while (it.hasNext()) {
            v(it.next());
        }
        this.f177m.clear();
        View view = this.t;
        this.f183u = view;
        if (view != null) {
            boolean z4 = this.D == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.D = viewTreeObserver;
            if (z4) {
                viewTreeObserver.addOnGlobalLayoutListener(this.o);
            }
            this.f183u.addOnAttachStateChangeListener(this.f179p);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z4) {
        int i3;
        int size = this.f178n.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (eVar == this.f178n.get(i5).f195b) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 < 0) {
            return;
        }
        int i6 = i5 + 1;
        if (i6 < this.f178n.size()) {
            this.f178n.get(i6).f195b.c(false);
        }
        d dVarRemove = this.f178n.remove(i5);
        dVarRemove.f195b.t(this);
        if (this.F) {
            o0 o0Var = dVarRemove.f194a;
            Objects.requireNonNull(o0Var);
            if (Build.VERSION.SDK_INT >= 23) {
                o0Var.D.setExitTransition(null);
            }
            dVarRemove.f194a.D.setAnimationStyle(0);
        }
        dVarRemove.f194a.dismiss();
        int size2 = this.f178n.size();
        if (size2 > 0) {
            i3 = this.f178n.get(size2 - 1).c;
        } else {
            View view = this.t;
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            i3 = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        this.v = i3;
        if (size2 != 0) {
            if (z4) {
                this.f178n.get(0).f195b.c(false);
                return;
            }
            return;
        }
        dismiss();
        i.a aVar = this.C;
        if (aVar != null) {
            aVar.b(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.D;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.D.removeGlobalOnLayoutListener(this.o);
            }
            this.D = null;
        }
        this.f183u.removeOnAttachStateChangeListener(this.f179p);
        this.E.onDismiss();
    }

    @Override // i.f
    public boolean c() {
        return this.f178n.size() > 0 && this.f178n.get(0).f194a.c();
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean d() {
        return false;
    }

    @Override // i.f
    public void dismiss() {
        int size = this.f178n.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f178n.toArray(new d[size]);
            for (int i3 = size - 1; i3 >= 0; i3--) {
                d dVar = dVarArr[i3];
                if (dVar.f194a.c()) {
                    dVar.f194a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void h(i.a aVar) {
        this.C = aVar;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean i(l lVar) {
        for (d dVar : this.f178n) {
            if (lVar == dVar.f195b) {
                dVar.f194a.f544h.requestFocus();
                return true;
            }
        }
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        lVar.b(this, this.g);
        if (c()) {
            v(lVar);
        } else {
            this.f177m.add(lVar);
        }
        i.a aVar = this.C;
        if (aVar != null) {
            aVar.c(lVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void j(boolean z4) {
        Iterator<d> it = this.f178n.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = it.next().f194a.f544h.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((androidx.appcompat.view.menu.d) adapter).notifyDataSetChanged();
        }
    }

    @Override // i.f
    public ListView k() {
        if (this.f178n.isEmpty()) {
            return null;
        }
        return this.f178n.get(r0.size() - 1).f194a.f544h;
    }

    @Override // i.d
    public void l(e eVar) {
        eVar.b(this, this.g);
        if (c()) {
            v(eVar);
        } else {
            this.f177m.add(eVar);
        }
    }

    @Override // i.d
    public void n(View view) {
        if (this.t != view) {
            this.t = view;
            int i3 = this.f181r;
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            this.f182s = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        }
    }

    @Override // i.d
    public void o(boolean z4) {
        this.A = z4;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f178n.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f178n.get(i3);
            if (!dVar.f194a.c()) {
                break;
            } else {
                i3++;
            }
        }
        if (dVar != null) {
            dVar.f195b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i3 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // i.d
    public void p(int i3) {
        if (this.f181r != i3) {
            this.f181r = i3;
            View view = this.t;
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            this.f182s = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        }
    }

    @Override // i.d
    public void q(int i3) {
        this.f184w = true;
        this.f186y = i3;
    }

    @Override // i.d
    public void r(PopupWindow.OnDismissListener onDismissListener) {
        this.E = onDismissListener;
    }

    @Override // i.d
    public void s(boolean z4) {
        this.B = z4;
    }

    @Override // i.d
    public void t(int i3) {
        this.f185x = true;
        this.f187z = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(e eVar) {
        d dVar;
        int i3;
        int i5;
        int i6;
        MenuItem item;
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.g);
        androidx.appcompat.view.menu.d dVar3 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f176k, R.layout.abc_cascading_menu_item_layout);
        if (!c() && this.A) {
            dVar3.f203h = true;
        } else if (c()) {
            dVar3.f203h = i.d.u(eVar);
        }
        View childAt = null;
        int iM = i.d.m(dVar3, null, this.g, this.f173h);
        o0 o0Var = new o0(this.g, null, this.f174i, this.f175j);
        o0Var.H = this.f180q;
        o0Var.f554u = this;
        o0Var.D.setOnDismissListener(this);
        o0Var.t = this.t;
        o0Var.f551q = this.f182s;
        o0Var.s(true);
        o0Var.D.setInputMethodMode(2);
        o0Var.o(dVar3);
        o0Var.r(iM);
        o0Var.f551q = this.f182s;
        if (this.f178n.size() > 0) {
            List<d> list = this.f178n;
            dVar = list.get(list.size() - 1);
            e eVar2 = dVar.f195b;
            int size = eVar2.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    item = null;
                    break;
                }
                item = eVar2.getItem(i7);
                if (item.hasSubMenu() && eVar == item.getSubMenu()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (item != null) {
                h0 h0Var = dVar.f194a.f544h;
                ListAdapter adapter = h0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    dVar2 = (androidx.appcompat.view.menu.d) adapter;
                    headersCount = 0;
                }
                int count = dVar2.getCount();
                int i8 = 0;
                while (true) {
                    if (i8 >= count) {
                        i8 = -1;
                        break;
                    } else if (item == dVar2.getItem(i8)) {
                        break;
                    } else {
                        i8++;
                    }
                }
                if (i8 != -1 && (firstVisiblePosition = (i8 + headersCount) - h0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < h0Var.getChildCount()) {
                    childAt = h0Var.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt == null) {
                if (Build.VERSION.SDK_INT <= 28) {
                    Method method = o0.I;
                    if (method != null) {
                        try {
                            method.invoke(o0Var.D, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    o0Var.D.setTouchModal(false);
                }
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 23) {
                    o0Var.D.setEnterTransition(null);
                }
                List<d> list2 = this.f178n;
                h0 h0Var2 = list2.get(list2.size() - 1).f194a.f544h;
                int[] iArr = new int[2];
                h0Var2.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                this.f183u.getWindowVisibleDisplayFrame(rect);
                int i10 = (this.v != 1 ? iArr[0] - iM >= 0 : (h0Var2.getWidth() + iArr[0]) + iM > rect.right) ? 0 : 1;
                boolean z4 = i10 == 1;
                this.v = i10;
                if (i9 >= 26) {
                    o0Var.t = childAt;
                    i5 = 0;
                    i3 = 0;
                } else {
                    int[] iArr2 = new int[2];
                    this.t.getLocationOnScreen(iArr2);
                    int[] iArr3 = new int[2];
                    childAt.getLocationOnScreen(iArr3);
                    if ((this.f182s & 7) == 5) {
                        iArr2[0] = this.t.getWidth() + iArr2[0];
                        iArr3[0] = childAt.getWidth() + iArr3[0];
                    }
                    i3 = iArr3[0] - iArr2[0];
                    i5 = iArr3[1] - iArr2[1];
                }
                if ((this.f182s & 5) == 5) {
                    if (!z4) {
                        iM = childAt.getWidth();
                        i6 = i3 - iM;
                    }
                    i6 = i3 + iM;
                } else {
                    if (z4) {
                        iM = childAt.getWidth();
                        i6 = i3 + iM;
                    }
                    i6 = i3 - iM;
                }
                o0Var.f547k = i6;
                o0Var.f550p = true;
                o0Var.o = true;
                o0Var.n(i5);
            } else {
                if (this.f184w) {
                    o0Var.f547k = this.f186y;
                }
                if (this.f185x) {
                    o0Var.n(this.f187z);
                }
                Rect rect2 = this.f3184f;
                o0Var.B = rect2 != null ? new Rect(rect2) : null;
            }
            this.f178n.add(new d(o0Var, eVar, this.v));
            o0Var.a();
            h0 h0Var3 = o0Var.f544h;
            h0Var3.setOnKeyListener(this);
            if (dVar == null || !this.B || eVar.f217m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) h0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.f217m);
            h0Var3.addHeaderView(frameLayout, null, false);
            o0Var.a();
            return;
        }
        dVar = null;
        childAt = null;
        if (childAt == null) {
        }
        this.f178n.add(new d(o0Var, eVar, this.v));
        o0Var.a();
        h0 h0Var32 = o0Var.f544h;
        h0Var32.setOnKeyListener(this);
        if (dVar == null) {
        }
    }
}
