package f3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.m;
import f3.b;
import h3.c;
import l3.d;
import s.d;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int a() {
        b.a aVar = b.a.f2878b;
        b bVar = b.a.f2877a;
        if (!bVar.i().a(bVar.b())) {
            return 0;
        }
        Context contextB = bVar.b();
        d.A(contextB, "$this$navigationBarHeight");
        return e.w(contextB, "navigation_bar_height");
    }

    public static final int b() {
        b.a aVar = b.a.f2878b;
        Context contextB = b.a.f2877a.b();
        d.A(contextB, "$this$statusBarHeight");
        return e.w(contextB, "status_bar_height");
    }

    @SuppressLint({"NewApi"})
    public static final void c(m mVar, g3.b bVar, r3.b bVar2) throws IllegalAccessException {
        View viewA;
        d.A(mVar, "$this$navigationBar");
        d.A(bVar, "config");
        if (bVar2 != null) {
            bVar2.m(bVar);
        }
        c.j(mVar.V());
        c.i(mVar);
        b.a aVar = b.a.f2878b;
        d.b0(mVar.V(), b.a.f2877a.l(mVar).c, bVar.c);
        g3.b bVar3 = new g3.b();
        bVar3.f2979b.a();
        bVar3.f2980d.a();
        bVar3.f2978a = true;
        bVar3.c = false;
        bVar3.a();
        bVar3.c = bVar.c;
        c.m(mVar.V(), bVar3);
        if (c.f().i().a(mVar.V())) {
            ViewGroup viewGroupA = c.a(mVar);
            boolean zE = e.E(c.f().b());
            c.g(viewGroupA, zE, bVar.f2978a);
            l3.c cVarE = c.e(viewGroupA, d.a.f3368a, zE);
            if (cVarE != null) {
                viewA = ((l3.e) cVarE).a(mVar.W(), bVar.f2978a);
            } else {
                viewA = null;
            }
            if (viewA != null) {
                c.k(viewA, bVar, 26);
            }
        }
        c.f().p(mVar);
        c.f().o(mVar, bVar);
        c.c(mVar.V());
        c.b(mVar);
        c.b(mVar.V());
    }
}
