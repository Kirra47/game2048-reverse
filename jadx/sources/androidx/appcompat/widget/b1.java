package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Toolbar.d;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public class b1 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f422b;
    public View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f425f;
    public Drawable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f429k;
    public Window.Callback l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f430m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f431n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f432p;

    public class a extends s.d {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public boolean f433f0 = false;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final /* synthetic */ int f434g0;

        public a(int i3) {
            this.f434g0 = i3;
        }

        @Override // g0.r
        public void h(View view) {
            if (this.f433f0) {
                return;
            }
            b1.this.f421a.setVisibility(this.f434g0);
        }

        @Override // s.d, g0.r
        public void k(View view) {
            b1.this.f421a.setVisibility(0);
        }

        @Override // s.d, g0.r
        public void m(View view) {
            this.f433f0 = true;
        }
    }

    public b1(Toolbar toolbar, boolean z4) {
        Drawable drawable;
        this.o = 0;
        this.f421a = toolbar;
        this.f427i = toolbar.getTitle();
        this.f428j = toolbar.getSubtitle();
        this.f426h = this.f427i != null;
        this.g = toolbar.getNavigationIcon();
        z0 z0VarQ = z0.q(toolbar.getContext(), null, v2.e.f4084f, R.attr.actionBarStyle, 0);
        int i3 = 15;
        this.f432p = z0VarQ.g(15);
        if (z4) {
            CharSequence charSequenceN = z0VarQ.n(27);
            if (!TextUtils.isEmpty(charSequenceN)) {
                this.f426h = true;
                this.f427i = charSequenceN;
                if ((this.f422b & 8) != 0) {
                    this.f421a.setTitle(charSequenceN);
                }
            }
            CharSequence charSequenceN2 = z0VarQ.n(25);
            if (!TextUtils.isEmpty(charSequenceN2)) {
                this.f428j = charSequenceN2;
                if ((this.f422b & 8) != 0) {
                    this.f421a.setSubtitle(charSequenceN2);
                }
            }
            Drawable drawableG = z0VarQ.g(20);
            if (drawableG != null) {
                this.f425f = drawableG;
                y();
            }
            Drawable drawableG2 = z0VarQ.g(17);
            if (drawableG2 != null) {
                this.f424e = drawableG2;
                y();
            }
            if (this.g == null && (drawable = this.f432p) != null) {
                this.g = drawable;
                x();
            }
            v(z0VarQ.j(10, 0));
            int iL = z0VarQ.l(9, 0);
            if (iL != 0) {
                View viewInflate = LayoutInflater.from(this.f421a.getContext()).inflate(iL, (ViewGroup) this.f421a, false);
                View view = this.f423d;
                if (view != null && (this.f422b & 16) != 0) {
                    this.f421a.removeView(view);
                }
                this.f423d = viewInflate;
                if (viewInflate != null && (this.f422b & 16) != 0) {
                    this.f421a.addView(viewInflate);
                }
                v(this.f422b | 16);
            }
            int iK = z0VarQ.k(13, 0);
            if (iK > 0) {
                ViewGroup.LayoutParams layoutParams = this.f421a.getLayoutParams();
                layoutParams.height = iK;
                this.f421a.setLayoutParams(layoutParams);
            }
            int iE = z0VarQ.e(7, -1);
            int iE2 = z0VarQ.e(3, -1);
            if (iE >= 0 || iE2 >= 0) {
                Toolbar toolbar2 = this.f421a;
                int iMax = Math.max(iE, 0);
                int iMax2 = Math.max(iE2, 0);
                toolbar2.d();
                toolbar2.f391y.a(iMax, iMax2);
            }
            int iL2 = z0VarQ.l(28, 0);
            if (iL2 != 0) {
                Toolbar toolbar3 = this.f421a;
                Context context = toolbar3.getContext();
                toolbar3.f385q = iL2;
                TextView textView = toolbar3.g;
                if (textView != null) {
                    textView.setTextAppearance(context, iL2);
                }
            }
            int iL3 = z0VarQ.l(26, 0);
            if (iL3 != 0) {
                Toolbar toolbar4 = this.f421a;
                Context context2 = toolbar4.getContext();
                toolbar4.f386r = iL3;
                TextView textView2 = toolbar4.f378h;
                if (textView2 != null) {
                    textView2.setTextAppearance(context2, iL3);
                }
            }
            int iL4 = z0VarQ.l(22, 0);
            if (iL4 != 0) {
                this.f421a.setPopupTheme(iL4);
            }
        } else {
            if (this.f421a.getNavigationIcon() != null) {
                this.f432p = this.f421a.getNavigationIcon();
            } else {
                i3 = 11;
            }
            this.f422b = i3;
        }
        z0VarQ.f650b.recycle();
        if (R.string.abc_action_bar_up_description != this.o) {
            this.o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(this.f421a.getNavigationContentDescription())) {
                int i5 = this.o;
                this.f429k = i5 != 0 ? o().getString(i5) : null;
                w();
            }
        }
        this.f429k = this.f421a.getNavigationContentDescription();
        this.f421a.setNavigationOnClickListener(new a1(this));
    }

    @Override // androidx.appcompat.widget.f0
    public void a(Menu menu, i.a aVar) {
        androidx.appcompat.view.menu.g gVar;
        if (this.f431n == null) {
            c cVar = new c(this.f421a.getContext());
            this.f431n = cVar;
            cVar.f172n = R.id.action_menu_presenter;
        }
        c cVar2 = this.f431n;
        cVar2.f169j = aVar;
        Toolbar toolbar = this.f421a;
        androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
        if (eVar == null && toolbar.f377f == null) {
            return;
        }
        toolbar.f();
        androidx.appcompat.view.menu.e eVar2 = toolbar.f377f.f313u;
        if (eVar2 == eVar) {
            return;
        }
        if (eVar2 != null) {
            eVar2.t(toolbar.O);
            eVar2.t(toolbar.P);
        }
        if (toolbar.P == null) {
            toolbar.P = toolbar.new d();
        }
        cVar2.f441w = true;
        if (eVar != null) {
            eVar.b(cVar2, toolbar.o);
            eVar.b(toolbar.P, toolbar.o);
        } else {
            cVar2.e(toolbar.o, null);
            Toolbar.d dVar = toolbar.P;
            androidx.appcompat.view.menu.e eVar3 = dVar.f396f;
            if (eVar3 != null && (gVar = dVar.g) != null) {
                eVar3.d(gVar);
            }
            dVar.f396f = null;
            cVar2.j(true);
            toolbar.P.j(true);
        }
        toolbar.f377f.setPopupTheme(toolbar.f384p);
        toolbar.f377f.setPresenter(cVar2);
        toolbar.O = cVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e  */
    @Override // androidx.appcompat.widget.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b() {
        boolean z4;
        ActionMenuView actionMenuView = this.f421a.f377f;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.f316y;
        if (cVar == null) {
            z4 = false;
        } else {
            if (cVar.A != null || cVar.m()) {
                z4 = true;
            }
        }
        return z4;
    }

    @Override // androidx.appcompat.widget.f0
    public boolean c() {
        return this.f421a.p();
    }

    @Override // androidx.appcompat.widget.f0
    public void collapseActionView() {
        Toolbar.d dVar = this.f421a.P;
        androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.g;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    @Override // androidx.appcompat.widget.f0
    public boolean d() {
        ActionMenuView actionMenuView = this.f421a.f377f;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.f316y;
        return cVar != null && cVar.k();
    }

    @Override // androidx.appcompat.widget.f0
    public boolean e() {
        return this.f421a.v();
    }

    @Override // androidx.appcompat.widget.f0
    public void f() {
        this.f430m = true;
    }

    @Override // androidx.appcompat.widget.f0
    public boolean g() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f421a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f377f) != null && actionMenuView.f315x;
    }

    @Override // androidx.appcompat.widget.f0
    public CharSequence getTitle() {
        return this.f421a.getTitle();
    }

    @Override // androidx.appcompat.widget.f0
    public void h() {
        c cVar;
        ActionMenuView actionMenuView = this.f421a.f377f;
        if (actionMenuView == null || (cVar = actionMenuView.f316y) == null) {
            return;
        }
        cVar.a();
    }

    @Override // androidx.appcompat.widget.f0
    public int i() {
        return this.f422b;
    }

    @Override // androidx.appcompat.widget.f0
    public void j(int i3) {
        this.f421a.setVisibility(i3);
    }

    @Override // androidx.appcompat.widget.f0
    public void k(int i3) {
        this.f425f = i3 != 0 ? e.a.b(o(), i3) : null;
        y();
    }

    @Override // androidx.appcompat.widget.f0
    public void l(s0 s0Var) {
        View view = this.c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f421a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = null;
    }

    @Override // androidx.appcompat.widget.f0
    public ViewGroup m() {
        return this.f421a;
    }

    @Override // androidx.appcompat.widget.f0
    public void n(boolean z4) {
    }

    @Override // androidx.appcompat.widget.f0
    public Context o() {
        return this.f421a.getContext();
    }

    @Override // androidx.appcompat.widget.f0
    public int p() {
        return 0;
    }

    @Override // androidx.appcompat.widget.f0
    public g0.q q(int i3, long j3) {
        g0.q qVarB = g0.o.b(this.f421a);
        qVarB.a(i3 == 0 ? 1.0f : 0.0f);
        qVarB.c(j3);
        a aVar = new a(i3);
        View view = qVarB.f2942a.get();
        if (view != null) {
            qVarB.e(view, aVar);
        }
        return qVarB;
    }

    @Override // androidx.appcompat.widget.f0
    public void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.f0
    public boolean s() {
        Toolbar.d dVar = this.f421a.P;
        return (dVar == null || dVar.g == null) ? false : true;
    }

    @Override // androidx.appcompat.widget.f0
    public void setIcon(int i3) {
        this.f424e = i3 != 0 ? e.a.b(o(), i3) : null;
        y();
    }

    @Override // androidx.appcompat.widget.f0
    public void setIcon(Drawable drawable) {
        this.f424e = drawable;
        y();
    }

    @Override // androidx.appcompat.widget.f0
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // androidx.appcompat.widget.f0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f426h) {
            return;
        }
        this.f427i = charSequence;
        if ((this.f422b & 8) != 0) {
            this.f421a.setTitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.f0
    public void t() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.f0
    public void u(boolean z4) {
        this.f421a.setCollapsible(z4);
    }

    @Override // androidx.appcompat.widget.f0
    public void v(int i3) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i5 = this.f422b ^ i3;
        this.f422b = i3;
        if (i5 != 0) {
            if ((i5 & 4) != 0) {
                if ((i3 & 4) != 0) {
                    w();
                }
                x();
            }
            if ((i5 & 3) != 0) {
                y();
            }
            if ((i5 & 8) != 0) {
                if ((i3 & 8) != 0) {
                    this.f421a.setTitle(this.f427i);
                    toolbar = this.f421a;
                    charSequence = this.f428j;
                } else {
                    charSequence = null;
                    this.f421a.setTitle((CharSequence) null);
                    toolbar = this.f421a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i5 & 16) == 0 || (view = this.f423d) == null) {
                return;
            }
            if ((i3 & 16) != 0) {
                this.f421a.addView(view);
            } else {
                this.f421a.removeView(view);
            }
        }
    }

    public final void w() {
        if ((this.f422b & 4) != 0) {
            if (TextUtils.isEmpty(this.f429k)) {
                this.f421a.setNavigationContentDescription(this.o);
            } else {
                this.f421a.setNavigationContentDescription(this.f429k);
            }
        }
    }

    public final void x() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f422b & 4) != 0) {
            toolbar = this.f421a;
            drawable = this.g;
            if (drawable == null) {
                drawable = this.f432p;
            }
        } else {
            toolbar = this.f421a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void y() {
        Drawable drawable;
        int i3 = this.f422b;
        if ((i3 & 2) == 0) {
            drawable = null;
        } else if ((i3 & 1) == 0 || (drawable = this.f425f) == null) {
            drawable = this.f424e;
        }
        this.f421a.setLogo(drawable);
    }
}
