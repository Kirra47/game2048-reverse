package h3;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.m;
import androidx.fragment.app.p;
import androidx.lifecycle.g;
import com.magicalstory.game2048.R;
import com.zackratos.ultimatebarx.ultimatebarx.UltimateBarXObserver;
import f3.b;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import l3.a;
import l3.f;
import s.d;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m3.b f3144a = d.Q(b.g);

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ View f3145f;
        public final /* synthetic */ int g;

        public a(View view, int i3) {
            this.f3145f = view;
            this.g = i3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f3145f;
            view.setPadding(((d2.a) view).getPaddingLeft(), ((d2.a) this.f3145f).getPaddingTop(), ((d2.a) this.f3145f).getPaddingRight(), this.g);
        }
    }

    public static final class b extends s3.c implements r3.a<f3.b> {
        public static final b g = new b();

        public b() {
            super(0);
        }

        @Override // r3.a
        public f3.b b() {
            b.a aVar = b.a.f2878b;
            return b.a.f2877a;
        }
    }

    public static final ViewGroup a(m mVar) throws IllegalAccessException {
        View viewX = mVar.X();
        if (viewX instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) viewX;
            if (d.q(frameLayout.getTag(), "com.zackratos.ultimatebarx.ultimatebarx_fragment_wrapper")) {
                frameLayout.setClipToPadding(false);
                return (ViewGroup) viewX;
            }
        }
        FrameLayout frameLayout2 = new FrameLayout(mVar.W());
        frameLayout2.setClipToPadding(false);
        frameLayout2.setTag("com.zackratos.ultimatebarx.ultimatebarx_fragment_wrapper");
        frameLayout2.setTag(R.id.fragment_container_view_tag, mVar);
        ViewParent parent = viewX.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(viewX);
            viewGroup.removeViewAt(iIndexOfChild);
            viewGroup.addView(frameLayout2, iIndexOfChild);
        }
        frameLayout2.addView(viewX);
        ((Field) f().c.getValue()).set(mVar, frameLayout2);
        return frameLayout2;
    }

    public static final void b(g gVar) {
        f3.b bVarF = f();
        Objects.requireNonNull(bVarF);
        Boolean bool = bVarF.a().get(String.valueOf(gVar.hashCode()));
        if (bool != null ? bool.booleanValue() : false) {
            return;
        }
        gVar.a().a(new UltimateBarXObserver());
        f3.b bVarF2 = f();
        Objects.requireNonNull(bVarF2);
        bVarF2.a().put(String.valueOf(gVar.hashCode()), Boolean.TRUE);
    }

    public static final void c(p pVar) {
        if (f().m(pVar)) {
            return;
        }
        n(pVar, f().l(pVar));
    }

    public static final void d(View view) {
        for (View view2 : (ArrayList) e.y(view)) {
            if (view2 instanceof d2.a) {
                view2.post(new a(view2, ((d2.a) view2).getPaddingBottom()));
            }
        }
    }

    public static final l3.c e(ViewGroup viewGroup, f fVar, boolean z4) {
        if (viewGroup instanceof FrameLayout) {
            return new l3.e((FrameLayout) viewGroup, fVar, z4);
        }
        if (viewGroup instanceof RelativeLayout) {
            return new l3.e((RelativeLayout) viewGroup, fVar, z4);
        }
        return null;
    }

    public static final f3.b f() {
        return (f3.b) ((m3.d) f3144a).getValue();
    }

    public static final void g(ViewGroup viewGroup, boolean z4, boolean z5) {
        if (z4) {
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), z5 ? f3.a.a() : 0, viewGroup.getPaddingBottom());
        } else {
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), z5 ? f3.a.a() : 0);
        }
    }

    public static final void h(ViewGroup viewGroup, boolean z4) {
        viewGroup.setPadding(viewGroup.getPaddingLeft(), z4 ? f3.a.b() : 0, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
    }

    public static final void i(m mVar) throws IllegalAccessException {
        if (f().c(mVar)) {
            return;
        }
        a(mVar);
        g3.b bVarL = f().l(mVar.V());
        g3.b bVarL2 = f().l(mVar);
        bVarL2.c = bVarL.c;
        f().q(mVar, bVarL2);
        g3.b bVarG = f().g(mVar.V());
        g3.b bVarG2 = f().g(mVar);
        bVarG2.c = bVarG.c;
        f().o(mVar, bVarG2);
        View view = mVar.J;
        if (view != null) {
            d(view);
        }
        f().n(mVar);
    }

    public static final void j(p pVar) {
        if (f().c(pVar)) {
            return;
        }
        f3.b bVarF = f();
        Objects.requireNonNull(bVarF);
        Window window = pVar.getWindow();
        int statusBarColor = window != null ? window.getStatusBarColor() : 0;
        Window window2 = pVar.getWindow();
        int navigationBarColor = window2 != null ? window2.getNavigationBarColor() : 0;
        g3.b bVarL = bVarF.l(pVar);
        g3.a aVar = bVarL.f2979b;
        aVar.f2977b = -1;
        aVar.c = -1;
        aVar.f2976a = statusBarColor;
        bVarF.q(pVar, bVarL);
        g3.b bVarG = bVarF.g(pVar);
        g3.a aVar2 = bVarG.f2979b;
        aVar2.f2977b = -1;
        aVar2.c = -1;
        aVar2.f2976a = navigationBarColor;
        bVarG.c = navigationBarColor > -16777216;
        bVarF.o(pVar, bVarG);
        ViewGroup viewGroupK = d.K(pVar);
        if (viewGroupK != null) {
            viewGroupK.setClipToPadding(false);
        }
        View viewM = d.M(pVar);
        if (viewM != null) {
            viewM.setFitsSystemWindows(false);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Window window3 = pVar.getWindow();
            d.v(window3, "window");
            window3.setStatusBarContrastEnforced(false);
            Window window4 = pVar.getWindow();
            d.v(window4, "window");
            window4.setNavigationBarContrastEnforced(false);
        }
        Window window5 = pVar.getWindow();
        d.v(window5, "window");
        window5.setStatusBarColor(0);
        Window window6 = pVar.getWindow();
        d.v(window6, "window");
        window6.setNavigationBarColor(0);
        View viewM2 = d.M(pVar);
        if (viewM2 != null) {
            d(viewM2);
        }
        View viewM3 = d.M(pVar);
        if (viewM3 != null) {
            h3.a aVar3 = new h3.a(viewM3, pVar);
            e3.a.d(viewM3);
            viewM3.setTag(R.id.kbl_open_keyboard, aVar3);
            h3.b bVar = new h3.b(viewM3, pVar);
            e3.a.d(viewM3);
            viewM3.setTag(R.id.kbl_close_keyboard, bVar);
        }
        f().n(pVar);
    }

    public static final void k(View view, g3.b bVar, int i3) {
        if (Build.VERSION.SDK_INT < i3 && bVar.c && l(view, bVar.f2980d)) {
            return;
        }
        l(view, bVar.f2979b);
    }

    public static final boolean l(View view, g3.a aVar) {
        int i3 = aVar.c;
        if (i3 > 0) {
            view.setBackgroundResource(i3);
            return true;
        }
        if (aVar.f2977b > 0) {
            Context context = view.getContext();
            d.v(context, "context");
            view.setBackgroundColor(x.a.b(context, aVar.f2977b));
            return true;
        }
        int i5 = aVar.f2976a;
        if (i5 > -16777217) {
            view.setBackgroundColor(i5);
            return true;
        }
        view.setBackgroundColor(0);
        return false;
    }

    public static final void m(p pVar, g3.b bVar) {
        l3.c cVarE;
        if (f().i().a(pVar)) {
            boolean zE = e.E(f().b());
            ViewGroup viewGroupK = d.K(pVar);
            if (viewGroupK != null) {
                g(viewGroupK, zE, bVar.f2978a);
            }
            ViewGroup viewGroupK2 = d.K(pVar);
            View viewA = (viewGroupK2 == null || (cVarE = e(viewGroupK2, a.C0067a.f3365a, zE)) == null) ? null : ((l3.e) cVarE).a(pVar, bVar.f2978a);
            if (viewA != null) {
                k(viewA, bVar, 26);
            }
        }
        f().p(pVar);
        f().o(pVar, bVar);
    }

    public static final void n(p pVar, g3.b bVar) {
        l3.c cVarE;
        ViewGroup viewGroupK = d.K(pVar);
        if (viewGroupK != null) {
            h(viewGroupK, bVar.f2978a);
        }
        boolean zE = e.E(f().b());
        ViewGroup viewGroupK2 = d.K(pVar);
        View viewB = (viewGroupK2 == null || (cVarE = e(viewGroupK2, a.C0067a.f3365a, zE)) == null) ? null : ((l3.e) cVarE).b(pVar, bVar.f2978a);
        if (viewB != null) {
            k(viewB, bVar, 23);
        }
        f().r(pVar);
        f().q(pVar, bVar);
    }
}
