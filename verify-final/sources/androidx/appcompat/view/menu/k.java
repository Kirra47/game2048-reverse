package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.o0;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i.d implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f262k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f263m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final o0 f264n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PopupWindow.OnDismissListener f266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f268s;
    public i.a t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ViewTreeObserver f269u;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f270w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f271x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f273z;
    public final ViewTreeObserver.OnGlobalLayoutListener o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f265p = new b();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f272y = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (k.this.c()) {
                k kVar = k.this;
                if (kVar.f264n.C) {
                    return;
                }
                View view = kVar.f268s;
                if (view == null || !view.isShown()) {
                    k.this.dismiss();
                } else {
                    k.this.f264n.a();
                }
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = k.this.f269u;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    k.this.f269u = view.getViewTreeObserver();
                }
                k kVar = k.this;
                kVar.f269u.removeGlobalOnLayoutListener(kVar.o);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public k(Context context, e eVar, View view, int i3, int i5, boolean z4) {
        this.g = context;
        this.f259h = eVar;
        this.f261j = z4;
        this.f260i = new d(eVar, LayoutInflater.from(context), z4, R.layout.abc_popup_menu_item_layout);
        this.l = i3;
        this.f263m = i5;
        Resources resources = context.getResources();
        this.f262k = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f267r = view;
        this.f264n = new o0(context, null, i3, i5);
        eVar.b(this, context);
    }

    @Override // i.f
    public void a() {
        View view;
        boolean z4 = false;
        if (c()) {
            z4 = true;
        } else if (!this.v && (view = this.f267r) != null) {
            this.f268s = view;
            this.f264n.D.setOnDismissListener(this);
            o0 o0Var = this.f264n;
            o0Var.f554u = this;
            o0Var.s(true);
            View view2 = this.f268s;
            boolean z5 = this.f269u == null;
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.f269u = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.o);
            }
            view2.addOnAttachStateChangeListener(this.f265p);
            o0 o0Var2 = this.f264n;
            o0Var2.t = view2;
            o0Var2.f551q = this.f272y;
            if (!this.f270w) {
                this.f271x = i.d.m(this.f260i, null, this.g, this.f262k);
                this.f270w = true;
            }
            this.f264n.r(this.f271x);
            this.f264n.D.setInputMethodMode(2);
            o0 o0Var3 = this.f264n;
            Rect rect = this.f3184f;
            Objects.requireNonNull(o0Var3);
            o0Var3.B = rect != null ? new Rect(rect) : null;
            this.f264n.a();
            h0 h0Var = this.f264n.f544h;
            h0Var.setOnKeyListener(this);
            if (this.f273z && this.f259h.f217m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.g).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) h0Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(this.f259h.f217m);
                }
                frameLayout.setEnabled(false);
                h0Var.addHeaderView(frameLayout, null, false);
            }
            this.f264n.o(this.f260i);
            this.f264n.a();
            z4 = true;
        }
        if (!z4) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z4) {
        if (eVar != this.f259h) {
            return;
        }
        dismiss();
        i.a aVar = this.t;
        if (aVar != null) {
            aVar.b(eVar, z4);
        }
    }

    @Override // i.f
    public boolean c() {
        return !this.v && this.f264n.c();
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean d() {
        return false;
    }

    @Override // i.f
    public void dismiss() {
        if (c()) {
            this.f264n.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void h(i.a aVar) {
        this.t = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    @Override // androidx.appcompat.view.menu.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean i(l lVar) {
        boolean z4;
        if (lVar.hasVisibleItems()) {
            h hVar = new h(this.g, lVar, this.f268s, this.f261j, this.l, this.f263m);
            hVar.d(this.t);
            boolean zU = i.d.u(lVar);
            hVar.f254h = zU;
            i.d dVar = hVar.f256j;
            if (dVar != null) {
                dVar.o(zU);
            }
            hVar.f257k = this.f266q;
            this.f266q = null;
            this.f259h.c(false);
            o0 o0Var = this.f264n;
            int width = o0Var.f547k;
            int i3 = !o0Var.f549n ? 0 : o0Var.l;
            int i5 = this.f272y;
            View view = this.f267r;
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            if ((Gravity.getAbsoluteGravity(i5, view.getLayoutDirection()) & 7) == 5) {
                width += this.f267r.getWidth();
            }
            if (hVar.b()) {
                z4 = true;
                if (z4) {
                }
            } else if (hVar.f253f == null) {
                z4 = false;
                if (z4) {
                    i.a aVar = this.t;
                    if (aVar != null) {
                        aVar.c(lVar);
                    }
                    return true;
                }
            } else {
                hVar.e(width, i3, true, true);
                z4 = true;
                if (z4) {
                }
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void j(boolean z4) {
        this.f270w = false;
        d dVar = this.f260i;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // i.f
    public ListView k() {
        return this.f264n.f544h;
    }

    @Override // i.d
    public void l(e eVar) {
    }

    @Override // i.d
    public void n(View view) {
        this.f267r = view;
    }

    @Override // i.d
    public void o(boolean z4) {
        this.f260i.f203h = z4;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.v = true;
        this.f259h.c(true);
        ViewTreeObserver viewTreeObserver = this.f269u;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f269u = this.f268s.getViewTreeObserver();
            }
            this.f269u.removeGlobalOnLayoutListener(this.o);
            this.f269u = null;
        }
        this.f268s.removeOnAttachStateChangeListener(this.f265p);
        PopupWindow.OnDismissListener onDismissListener = this.f266q;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        this.f272y = i3;
    }

    @Override // i.d
    public void q(int i3) {
        this.f264n.f547k = i3;
    }

    @Override // i.d
    public void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f266q = onDismissListener;
    }

    @Override // i.d
    public void s(boolean z4) {
        this.f273z = z4;
    }

    @Override // i.d
    public void t(int i3) {
        o0 o0Var = this.f264n;
        o0Var.l = i3;
        o0Var.f549n = true;
    }
}
