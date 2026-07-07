package com.zackratos.ultimatebarx.ultimatebarx;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.p;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.g;
import androidx.lifecycle.m;
import f3.a;
import f3.b;
import h3.c;
import java.util.Objects;
import l3.d;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public final class UltimateBarXObserver implements f {
    @m(d.b.ON_DESTROY)
    public final void onDestroy(g gVar) {
        s.d.A(gVar, "owner");
        b.a aVar = b.a.f2892b;
        b bVar = b.a.f2891a;
        Objects.requireNonNull(bVar);
        String strValueOf = String.valueOf(gVar.hashCode());
        bVar.k().remove(strValueOf);
        bVar.f().remove(strValueOf);
        bVar.a().remove(strValueOf);
        bVar.d().remove(strValueOf);
        bVar.j().remove(strValueOf);
        bVar.e().remove(strValueOf);
    }

    @m(d.b.ON_RESUME)
    public final void onResume(g gVar) throws IllegalAccessException {
        View viewB;
        s.d.A(gVar, "owner");
        if (gVar instanceof androidx.fragment.app.m) {
            b.a aVar = b.a.f2892b;
            b bVar = b.a.f2891a;
            boolean zM = bVar.m(gVar);
            boolean zH = bVar.h(gVar);
            if (zM) {
                androidx.fragment.app.m mVar = (androidx.fragment.app.m) gVar;
                g3.b bVarL = bVar.l(mVar);
                c.j(mVar.V());
                c.i(mVar);
                s.d.b0(mVar.V(), bVarL.c, bVar.g(mVar).c);
                g3.b bVar2 = new g3.b();
                bVar2.f2993b.a();
                bVar2.f2994d.a();
                bVar2.f2992a = true;
                bVar2.c = false;
                bVar2.a();
                bVar2.c = bVarL.c;
                c.n(mVar.V(), bVar2);
                ViewGroup viewGroupA = c.a(mVar);
                c.h(viewGroupA, bVarL.f2992a);
                l3.c cVarE = c.e(viewGroupA, d.a.f3382a, e.E(c.f().b()));
                if (cVarE != null) {
                    viewB = ((l3.e) cVarE).b(mVar.W(), bVarL.f2992a);
                } else {
                    viewB = null;
                }
                if (viewB != null) {
                    c.k(viewB, bVarL, 23);
                }
                c.f().r(mVar);
                c.f().q(mVar, bVarL);
                p pVarV = mVar.V();
                if (!c.f().h(pVarV)) {
                    c.m(pVarV, c.f().g(pVarV));
                }
                c.b(mVar);
                c.b(mVar.V());
            }
            if (zH) {
                androidx.fragment.app.m mVar2 = (androidx.fragment.app.m) gVar;
                a.c(mVar2, bVar.g(mVar2), null);
            }
        }
    }
}
