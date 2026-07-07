package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class o0 extends m0 implements n0 {
    public static Method I;
    public n0 H;

    public static class a extends h0 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f567s;
        public final int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public n0 f568u;
        public MenuItem v;

        public a(Context context, boolean z4) {
            super(context, z4);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f567s = 21;
                this.t = 22;
            } else {
                this.f567s = 22;
                this.t = 21;
            }
        }

        @Override // androidx.appcompat.widget.h0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            int headersCount;
            int iPointToPosition;
            int i3;
            if (this.f568u != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    adapter = headerViewListAdapter.getWrappedAdapter();
                } else {
                    headersCount = 0;
                }
                androidx.appcompat.view.menu.d dVar = (androidx.appcompat.view.menu.d) adapter;
                androidx.appcompat.view.menu.g item = null;
                if (motionEvent.getAction() != 10 && (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i3 = iPointToPosition - headersCount) >= 0 && i3 < dVar.getCount()) {
                    item = dVar.getItem(i3);
                }
                MenuItem menuItem = this.v;
                if (menuItem != item) {
                    androidx.appcompat.view.menu.e eVar = dVar.f202f;
                    if (menuItem != null) {
                        this.f568u.h(eVar, menuItem);
                    }
                    this.v = item;
                    if (item != null) {
                        this.f568u.b(eVar, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i3, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i3 == this.f567s) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i3 != this.t) {
                return super.onKeyDown(i3, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((androidx.appcompat.view.menu.d) adapter).f202f.c(false);
            return true;
        }

        public void setHoverListener(n0 n0Var) {
            this.f568u = n0Var;
        }

        @Override // androidx.appcompat.widget.h0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                I = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public o0(Context context, AttributeSet attributeSet, int i3, int i5) {
        super(context, null, i3, i5);
    }

    @Override // androidx.appcompat.widget.n0
    public void b(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        n0 n0Var = this.H;
        if (n0Var != null) {
            n0Var.b(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.n0
    public void h(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        n0 n0Var = this.H;
        if (n0Var != null) {
            n0Var.h(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.m0
    public h0 q(Context context, boolean z4) {
        a aVar = new a(context, z4);
        aVar.setHoverListener(this);
        return aVar;
    }
}
