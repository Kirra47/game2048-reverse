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
    public Context f2381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f2382b;
    public ActionBarOverlayLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f2383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f2384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f2385f;
    public View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f2387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h.a f2388j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a.InterfaceC0049a f2389k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<a.b> f2390m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2391n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2392p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2393q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2394r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2395s;
    public h.g t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2396u;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final g0.r f2397w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final g0.r f2398x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final g0.s f2399y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Interpolator f2380z = new AccelerateInterpolator();
    public static final Interpolator A = new DecelerateInterpolator();

    public class a extends s.d {
        public a() {
        }

        @Override // g0.r
        public void h(View view) {
            View view2;
            v vVar = v.this;
            if (vVar.f2392p && (view2 = vVar.g) != null) {
                view2.setTranslationY(0.0f);
                v.this.f2383d.setTranslationY(0.0f);
            }
            v.this.f2383d.setVisibility(8);
            v.this.f2383d.setTransitioning(false);
            v vVar2 = v.this;
            vVar2.t = null;
            a.InterfaceC0049a interfaceC0049a = vVar2.f2389k;
            if (interfaceC0049a != null) {
                interfaceC0049a.d(vVar2.f2388j);
                vVar2.f2388j = null;
                vVar2.f2389k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = v.this.c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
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
            vVar.f2383d.requestLayout();
        }
    }

    public class c implements g0.s {
        public c() {
        }
    }

    public class d extends h.a implements e.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Context f2403h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final androidx.appcompat.view.menu.e f2404i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public a.InterfaceC0049a f2405j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public WeakReference<View> f2406k;

        public d(Context context, a.InterfaceC0049a interfaceC0049a) {
            this.f2403h = context;
            this.f2405j = interfaceC0049a;
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            eVar.l = 1;
            this.f2404i = eVar;
            eVar.f211e = this;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            a.InterfaceC0049a interfaceC0049a = this.f2405j;
            if (interfaceC0049a != null) {
                return interfaceC0049a.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            if (this.f2405j == null) {
                return;
            }
            i();
            androidx.appcompat.widget.c cVar = v.this.f2385f.f407i;
            if (cVar != null) {
                cVar.n();
            }
        }

        @Override // h.a
        public void c() {
            v vVar = v.this;
            if (vVar.f2387i != this) {
                return;
            }
            if (!vVar.f2393q) {
                this.f2405j.d(this);
            } else {
                vVar.f2388j = this;
                vVar.f2389k = this.f2405j;
            }
            this.f2405j = null;
            v.this.d(false);
            ActionBarContextView actionBarContextView = v.this.f2385f;
            if (actionBarContextView.f285p == null) {
                actionBarContextView.h();
            }
            v.this.f2384e.m().sendAccessibilityEvent(32);
            v vVar2 = v.this;
            vVar2.c.setHideOnContentScrollEnabled(vVar2.v);
            v.this.f2387i = null;
        }

        @Override // h.a
        public View d() {
            WeakReference<View> weakReference = this.f2406k;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // h.a
        public Menu e() {
            return this.f2404i;
        }

        @Override // h.a
        public MenuInflater f() {
            return new h.f(this.f2403h);
        }

        @Override // h.a
        public CharSequence g() {
            return v.this.f2385f.getSubtitle();
        }

        @Override // h.a
        public CharSequence h() {
            return v.this.f2385f.getTitle();
        }

        @Override // h.a
        public void i() {
            if (v.this.f2387i != this) {
                return;
            }
            this.f2404i.y();
            try {
                this.f2405j.c(this, this.f2404i);
            } finally {
                this.f2404i.x();
            }
        }

        @Override // h.a
        public boolean j() {
            return v.this.f2385f.f291x;
        }

        @Override // h.a
        public void k(View view) {
            v.this.f2385f.setCustomView(view);
            this.f2406k = new WeakReference<>(view);
        }

        @Override // h.a
        public void l(int i3) {
            v.this.f2385f.setSubtitle(v.this.f2381a.getResources().getString(i3));
        }

        @Override // h.a
        public void m(CharSequence charSequence) {
            v.this.f2385f.setSubtitle(charSequence);
        }

        @Override // h.a
        public void n(int i3) {
            v.this.f2385f.setTitle(v.this.f2381a.getResources().getString(i3));
        }

        @Override // h.a
        public void o(CharSequence charSequence) {
            v.this.f2385f.setTitle(charSequence);
        }

        @Override // h.a
        public void p(boolean z4) {
            this.g = z4;
            v.this.f2385f.setTitleOptional(z4);
        }
    }

    public v(Activity activity, boolean z4) {
        new ArrayList();
        this.f2390m = new ArrayList<>();
        this.o = 0;
        this.f2392p = true;
        this.f2395s = true;
        this.f2397w = new a();
        this.f2398x = new b();
        this.f2399y = new c();
        View decorView = activity.getWindow().getDecorView();
        e(decorView);
        if (z4) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public v(Dialog dialog) {
        new ArrayList();
        this.f2390m = new ArrayList<>();
        this.o = 0;
        this.f2392p = true;
        this.f2395s = true;
        this.f2397w = new a();
        this.f2398x = new b();
        this.f2399y = new c();
        e(dialog.getWindow().getDecorView());
    }

    @Override // d.a
    public void a(boolean z4) {
        if (z4 == this.l) {
            return;
        }
        this.l = z4;
        int size = this.f2390m.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f2390m.get(i3).a(z4);
        }
    }

    @Override // d.a
    public Context b() {
        if (this.f2382b == null) {
            TypedValue typedValue = new TypedValue();
            this.f2381a.getTheme().resolveAttribute(com.magicalstory.game2048.R.attr.actionBarWidgetTheme, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                this.f2382b = new ContextThemeWrapper(this.f2381a, i3);
            } else {
                this.f2382b = this.f2381a;
            }
        }
        return this.f2382b;
    }

    @Override // d.a
    public void c(boolean z4) {
        if (this.f2386h) {
            return;
        }
        int i3 = z4 ? 4 : 0;
        int i5 = this.f2384e.i();
        this.f2386h = true;
        this.f2384e.v((i3 & 4) | (i5 & (-5)));
    }

    public void d(boolean z4) {
        g0.q qVarQ;
        g0.q qVarE;
        if (z4) {
            if (!this.f2394r) {
                this.f2394r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                g(false);
            }
        } else if (this.f2394r) {
            this.f2394r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            g(false);
        }
        ActionBarContainer actionBarContainer = this.f2383d;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        if (!actionBarContainer.isLaidOut()) {
            if (z4) {
                this.f2384e.j(4);
                this.f2385f.setVisibility(0);
                return;
            } else {
                this.f2384e.j(0);
                this.f2385f.setVisibility(8);
                return;
            }
        }
        if (z4) {
            qVarE = this.f2384e.q(4, 100L);
            qVarQ = this.f2385f.e(0, 200L);
        } else {
            qVarQ = this.f2384e.q(0, 200L);
            qVarE = this.f2385f.e(8, 100L);
        }
        h.g gVar = new h.g();
        gVar.f3056a.add(qVarE);
        View view = qVarE.f2956a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = qVarQ.f2956a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        gVar.f3056a.add(qVarQ);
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
        this.f2384e = wrapper;
        this.f2385f = (ActionBarContextView) view.findViewById(com.magicalstory.game2048.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.magicalstory.game2048.R.id.action_bar_container);
        this.f2383d = actionBarContainer;
        f0 f0Var = this.f2384e;
        if (f0Var == null || this.f2385f == null || actionBarContainer == null) {
            throw new IllegalStateException(v.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f2381a = f0Var.o();
        boolean z4 = (this.f2384e.i() & 4) != 0;
        if (z4) {
            this.f2386h = true;
        }
        Context context = this.f2381a;
        this.f2384e.n((context.getApplicationInfo().targetSdkVersion < 14) || z4);
        f(context.getResources().getBoolean(com.magicalstory.game2048.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f2381a.obtainStyledAttributes(null, v2.e.f4098f, com.magicalstory.game2048.R.attr.actionBarStyle, 0);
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
            ActionBarContainer actionBarContainer2 = this.f2383d;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void f(boolean z4) {
        this.f2391n = z4;
        if (z4) {
            this.f2383d.setTabContainer(null);
            this.f2384e.l(null);
        } else {
            this.f2384e.l(null);
            this.f2383d.setTabContainer(null);
        }
        boolean z5 = this.f2384e.p() == 2;
        this.f2384e.u(!this.f2391n && z5);
        this.c.setHasNonEmbeddedTabs(!this.f2391n && z5);
    }

    public final void g(boolean z4) {
        View view;
        View view2;
        View view3;
        if (!(this.f2394r || !this.f2393q)) {
            if (this.f2395s) {
                this.f2395s = false;
                h.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                if (this.o != 0 || (!this.f2396u && !z4)) {
                    this.f2397w.h(null);
                    return;
                }
                this.f2383d.setAlpha(1.0f);
                this.f2383d.setTransitioning(true);
                h.g gVar2 = new h.g();
                float f5 = -this.f2383d.getHeight();
                if (z4) {
                    this.f2383d.getLocationInWindow(new int[]{0, 0});
                    f5 -= r9[1];
                }
                g0.q qVarB = g0.o.b(this.f2383d);
                qVarB.g(f5);
                qVarB.f(this.f2399y);
                if (!gVar2.f3059e) {
                    gVar2.f3056a.add(qVarB);
                }
                if (this.f2392p && (view = this.g) != null) {
                    g0.q qVarB2 = g0.o.b(view);
                    qVarB2.g(f5);
                    if (!gVar2.f3059e) {
                        gVar2.f3056a.add(qVarB2);
                    }
                }
                Interpolator interpolator = f2380z;
                boolean z5 = gVar2.f3059e;
                if (!z5) {
                    gVar2.c = interpolator;
                }
                if (!z5) {
                    gVar2.f3057b = 250L;
                }
                g0.r rVar = this.f2397w;
                if (!z5) {
                    gVar2.f3058d = rVar;
                }
                this.t = gVar2;
                gVar2.b();
                return;
            }
            return;
        }
        if (this.f2395s) {
            return;
        }
        this.f2395s = true;
        h.g gVar3 = this.t;
        if (gVar3 != null) {
            gVar3.a();
        }
        this.f2383d.setVisibility(0);
        if (this.o == 0 && (this.f2396u || z4)) {
            this.f2383d.setTranslationY(0.0f);
            float f6 = -this.f2383d.getHeight();
            if (z4) {
                this.f2383d.getLocationInWindow(new int[]{0, 0});
                f6 -= r9[1];
            }
            this.f2383d.setTranslationY(f6);
            h.g gVar4 = new h.g();
            g0.q qVarB3 = g0.o.b(this.f2383d);
            qVarB3.g(0.0f);
            qVarB3.f(this.f2399y);
            if (!gVar4.f3059e) {
                gVar4.f3056a.add(qVarB3);
            }
            if (this.f2392p && (view3 = this.g) != null) {
                view3.setTranslationY(f6);
                g0.q qVarB4 = g0.o.b(this.g);
                qVarB4.g(0.0f);
                if (!gVar4.f3059e) {
                    gVar4.f3056a.add(qVarB4);
                }
            }
            Interpolator interpolator2 = A;
            boolean z6 = gVar4.f3059e;
            if (!z6) {
                gVar4.c = interpolator2;
            }
            if (!z6) {
                gVar4.f3057b = 250L;
            }
            g0.r rVar2 = this.f2398x;
            if (!z6) {
                gVar4.f3058d = rVar2;
            }
            this.t = gVar4;
            gVar4.b();
        } else {
            this.f2383d.setAlpha(1.0f);
            this.f2383d.setTranslationY(0.0f);
            if (this.f2392p && (view2 = this.g) != null) {
                view2.setTranslationY(0.0f);
            }
            this.f2398x.h(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }
}
