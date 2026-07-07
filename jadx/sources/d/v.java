package d;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.f0;
import d.a;
import h.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class v extends d.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f2367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f2368b;
    public ActionBarOverlayLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f2369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f2370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f2371f;
    public View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f2373i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h.a f2374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a.InterfaceC0049a f2375k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<a.b> f2376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2377n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2379q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2380r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2381s;
    public h.g t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2382u;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final g0.r f2383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final g0.r f2384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final g0.s f2385y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Interpolator f2366z = new AccelerateInterpolator();
    public static final Interpolator A = new DecelerateInterpolator();

    public class a extends s.d {
        public a() {
        }

        @Override // g0.r
        public void h(View view) {
            View view2;
            v vVar = v.this;
            if (vVar.f2378p && (view2 = vVar.g) != null) {
                view2.setTranslationY(0.0f);
                v.this.f2369d.setTranslationY(0.0f);
            }
            v.this.f2369d.setVisibility(8);
            v.this.f2369d.setTransitioning(false);
            v vVar2 = v.this;
            vVar2.t = null;
            a.InterfaceC0049a interfaceC0049a = vVar2.f2375k;
            if (interfaceC0049a != null) {
                interfaceC0049a.d(vVar2.f2374j);
                vVar2.f2374j = null;
                vVar2.f2375k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = v.this.c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                actionBarOverlayLayout.requestApplyInsets();
            }
        }
    }

    public class b extends s.d {
        public b() {
        }

        @Override // g0.r
        public void h(View view) {
            v vVar = v.this;
            vVar.t = null;
            vVar.f2369d.requestLayout();
        }
    }

    public class c implements g0.s {
        public c() {
        }
    }

    public class d extends h.a implements e.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Context f2389h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final androidx.appcompat.view.menu.e f2390i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public a.InterfaceC0049a f2391j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public WeakReference<View> f2392k;

        public d(Context context, a.InterfaceC0049a interfaceC0049a) {
            this.f2389h = context;
            this.f2391j = interfaceC0049a;
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            eVar.l = 1;
            this.f2390i = eVar;
            eVar.f211e = this;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            a.InterfaceC0049a interfaceC0049a = this.f2391j;
            if (interfaceC0049a != null) {
                return interfaceC0049a.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f2391j == null) {
                return;
            }
            i();
            androidx.appcompat.widget.c cVar = v.this.f2371f.f407i;
            if (cVar != null) {
                cVar.n();
            }
        }

        @Override // h.a
        public void c() {
            v vVar = v.this;
            if (vVar.f2373i != this) {
                return;
            }
            if (!vVar.f2379q) {
                this.f2391j.d(this);
            } else {
                vVar.f2374j = this;
                vVar.f2375k = this.f2391j;
            }
            this.f2391j = null;
            v.this.d(false);
            ActionBarContextView actionBarContextView = v.this.f2371f;
            if (actionBarContextView.f285p == null) {
                actionBarContextView.h();
            }
            v.this.f2370e.m().sendAccessibilityEvent(32);
            v vVar2 = v.this;
            vVar2.c.setHideOnContentScrollEnabled(vVar2.v);
            v.this.f2373i = null;
        }

        @Override // h.a
        public View d() {
            WeakReference<View> weakReference = this.f2392k;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // h.a
        public Menu e() {
            return this.f2390i;
        }

        @Override // h.a
        public MenuInflater f() {
            return new h.f(this.f2389h);
        }

        @Override // h.a
        public CharSequence g() {
            return v.this.f2371f.getSubtitle();
        }

        @Override // h.a
        public CharSequence h() {
            return v.this.f2371f.getTitle();
        }

        @Override // h.a
        public void i() {
            if (v.this.f2373i != this) {
                return;
            }
            this.f2390i.y();
            try {
                this.f2391j.c(this, this.f2390i);
            } finally {
                this.f2390i.x();
            }
        }

        @Override // h.a
        public boolean j() {
            return v.this.f2371f.f291x;
        }

        @Override // h.a
        public void k(View view) {
            v.this.f2371f.setCustomView(view);
            this.f2392k = new WeakReference<>(view);
        }

        @Override // h.a
        public void l(int i3) {
            v.this.f2371f.setSubtitle(v.this.f2367a.getResources().getString(i3));
        }

        @Override // h.a
        public void m(CharSequence charSequence) {
            v.this.f2371f.setSubtitle(charSequence);
        }

        @Override // h.a
        public void n(int i3) {
            v.this.f2371f.setTitle(v.this.f2367a.getResources().getString(i3));
        }

        @Override // h.a
        public void o(CharSequence charSequence) {
            v.this.f2371f.setTitle(charSequence);
        }

        @Override // h.a
        public void p(boolean z4) {
            this.g = z4;
            v.this.f2371f.setTitleOptional(z4);
        }
    }

    public v(Activity activity, boolean z4) {
        new ArrayList();
        this.f2376m = new ArrayList<>();
        this.o = 0;
        this.f2378p = true;
        this.f2381s = true;
        this.f2383w = new a();
        this.f2384x = new b();
        this.f2385y = new c();
        View decorView = activity.getWindow().getDecorView();
        e(decorView);
        if (z4) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public v(Dialog dialog) {
        new ArrayList();
        this.f2376m = new ArrayList<>();
        this.o = 0;
        this.f2378p = true;
        this.f2381s = true;
        this.f2383w = new a();
        this.f2384x = new b();
        this.f2385y = new c();
        e(dialog.getWindow().getDecorView());
    }

    @Override // d.a
    public void a(boolean z4) {
        if (z4 == this.l) {
            return;
        }
        this.l = z4;
        int size = this.f2376m.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f2376m.get(i3).a(z4);
        }
    }

    @Override // d.a
    public Context b() {
        if (this.f2368b == null) {
            TypedValue typedValue = new TypedValue();
            this.f2367a.getTheme().resolveAttribute(com.magicalstory.game2048.R.attr.actionBarWidgetTheme, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                this.f2368b = new ContextThemeWrapper(this.f2367a, i3);
            } else {
                this.f2368b = this.f2367a;
            }
        }
        return this.f2368b;
    }

    @Override // d.a
    public void c(boolean z4) {
        if (this.f2372h) {
            return;
        }
        int i3 = z4 ? 4 : 0;
        int i5 = this.f2370e.i();
        this.f2372h = true;
        this.f2370e.v((i3 & 4) | (i5 & (-5)));
    }

    public void d(boolean z4) {
        g0.q qVarQ;
        g0.q qVarE;
        if (z4) {
            if (!this.f2380r) {
                this.f2380r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                g(false);
            }
        } else if (this.f2380r) {
            this.f2380r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            g(false);
        }
        ActionBarContainer actionBarContainer = this.f2369d;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        if (!actionBarContainer.isLaidOut()) {
            if (z4) {
                this.f2370e.j(4);
                this.f2371f.setVisibility(0);
                return;
            } else {
                this.f2370e.j(0);
                this.f2371f.setVisibility(8);
                return;
            }
        }
        if (z4) {
            qVarE = this.f2370e.q(4, 100L);
            qVarQ = this.f2371f.e(0, 200L);
        } else {
            qVarQ = this.f2370e.q(0, 200L);
            qVarE = this.f2371f.e(8, 100L);
        }
        h.g gVar = new h.g();
        gVar.f3042a.add(qVarE);
        View view = qVarE.f2942a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = qVarQ.f2942a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        gVar.f3042a.add(qVarQ);
        gVar.b();
    }

    public final void e(View view) {
        f0 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.magicalstory.game2048.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.magicalstory.game2048.R.id.action_bar);
        if (callbackFindViewById instanceof f0) {
            wrapper = (f0) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                StringBuilder sbL = androidx.activity.result.a.l("Can't make a decor toolbar out of ");
                sbL.append(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null");
                throw new IllegalStateException(sbL.toString());
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f2370e = wrapper;
        this.f2371f = (ActionBarContextView) view.findViewById(com.magicalstory.game2048.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.magicalstory.game2048.R.id.action_bar_container);
        this.f2369d = actionBarContainer;
        f0 f0Var = this.f2370e;
        if (f0Var == null || this.f2371f == null || actionBarContainer == null) {
            throw new IllegalStateException(v.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f2367a = f0Var.o();
        boolean z4 = (this.f2370e.i() & 4) != 0;
        if (z4) {
            this.f2372h = true;
        }
        Context context = this.f2367a;
        this.f2370e.n((context.getApplicationInfo().targetSdkVersion < 14) || z4);
        f(context.getResources().getBoolean(com.magicalstory.game2048.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f2367a.obtainStyledAttributes(null, v2.e.f4084f, com.magicalstory.game2048.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.f299m) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.v = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f2369d;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void f(boolean z4) {
        this.f2377n = z4;
        if (z4) {
            this.f2369d.setTabContainer(null);
            this.f2370e.l(null);
        } else {
            this.f2370e.l(null);
            this.f2369d.setTabContainer(null);
        }
        boolean z5 = this.f2370e.p() == 2;
        this.f2370e.u(!this.f2377n && z5);
        this.c.setHasNonEmbeddedTabs(!this.f2377n && z5);
    }

    public final void g(boolean z4) {
        View view;
        View view2;
        View view3;
        if (!(this.f2380r || !this.f2379q)) {
            if (this.f2381s) {
                this.f2381s = false;
                h.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                if (this.o != 0 || (!this.f2382u && !z4)) {
                    this.f2383w.h(null);
                    return;
                }
                this.f2369d.setAlpha(1.0f);
                this.f2369d.setTransitioning(true);
                h.g gVar2 = new h.g();
                float f5 = -this.f2369d.getHeight();
                if (z4) {
                    this.f2369d.getLocationInWindow(new int[]{0, 0});
                    f5 -= r9[1];
                }
                g0.q qVarB = g0.o.b(this.f2369d);
                qVarB.g(f5);
                qVarB.f(this.f2385y);
                if (!gVar2.f3045e) {
                    gVar2.f3042a.add(qVarB);
                }
                if (this.f2378p && (view = this.g) != null) {
                    g0.q qVarB2 = g0.o.b(view);
                    qVarB2.g(f5);
                    if (!gVar2.f3045e) {
                        gVar2.f3042a.add(qVarB2);
                    }
                }
                Interpolator interpolator = f2366z;
                boolean z5 = gVar2.f3045e;
                if (!z5) {
                    gVar2.c = interpolator;
                }
                if (!z5) {
                    gVar2.f3043b = 250L;
                }
                g0.r rVar = this.f2383w;
                if (!z5) {
                    gVar2.f3044d = rVar;
                }
                this.t = gVar2;
                gVar2.b();
                return;
            }
            return;
        }
        if (this.f2381s) {
            return;
        }
        this.f2381s = true;
        h.g gVar3 = this.t;
        if (gVar3 != null) {
            gVar3.a();
        }
        this.f2369d.setVisibility(0);
        if (this.o == 0 && (this.f2382u || z4)) {
            this.f2369d.setTranslationY(0.0f);
            float f6 = -this.f2369d.getHeight();
            if (z4) {
                this.f2369d.getLocationInWindow(new int[]{0, 0});
                f6 -= r9[1];
            }
            this.f2369d.setTranslationY(f6);
            h.g gVar4 = new h.g();
            g0.q qVarB3 = g0.o.b(this.f2369d);
            qVarB3.g(0.0f);
            qVarB3.f(this.f2385y);
            if (!gVar4.f3045e) {
                gVar4.f3042a.add(qVarB3);
            }
            if (this.f2378p && (view3 = this.g) != null) {
                view3.setTranslationY(f6);
                g0.q qVarB4 = g0.o.b(this.g);
                qVarB4.g(0.0f);
                if (!gVar4.f3045e) {
                    gVar4.f3042a.add(qVarB4);
                }
            }
            Interpolator interpolator2 = A;
            boolean z6 = gVar4.f3045e;
            if (!z6) {
                gVar4.c = interpolator2;
            }
            if (!z6) {
                gVar4.f3043b = 250L;
            }
            g0.r rVar2 = this.f2384x;
            if (!z6) {
                gVar4.f3044d = rVar2;
            }
            this.t = gVar4;
            gVar4.b();
        } else {
            this.f2369d.setAlpha(1.0f);
            this.f2369d.setTranslationY(0.0f);
            if (this.f2378p && (view2 = this.g) != null) {
                view2.setTranslationY(0.0f);
            }
            this.f2384x.h(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }
}
