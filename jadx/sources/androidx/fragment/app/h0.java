package androidx.fragment.app;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h0 implements p1.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f951f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f952h;

    public /* synthetic */ h0() {
        this.f951f = new ArrayList();
        this.g = new HashMap();
    }

    public /* synthetic */ h0(int i3, int i5) {
        this.f951f = (b3.q[][]) Array.newInstance((Class<?>) b3.q.class, i3, i5);
        this.g = (b3.q[][]) Array.newInstance((Class<?>) b3.q.class, i3, i5);
        this.f952h = (b3.q[][]) Array.newInstance((Class<?>) b3.q.class, i3, i5);
        c();
        d();
    }

    public /* synthetic */ h0(e1.d dVar, p1.b bVar, p1.b bVar2) {
        this.f951f = dVar;
        this.g = bVar;
        this.f952h = bVar2;
    }

    public void a(m mVar) {
        if (((ArrayList) this.f951f).contains(mVar)) {
            throw new IllegalStateException("Fragment already added: " + mVar);
        }
        synchronized (((ArrayList) this.f951f)) {
            ((ArrayList) this.f951f).add(mVar);
        }
        mVar.f1003p = true;
    }

    public void b() {
        ((HashMap) this.g).values().removeAll(Collections.singleton(null));
    }

    public void c() {
        for (int i3 = 0; i3 < ((b3.q[][]) this.f951f).length; i3++) {
            int i5 = 0;
            while (true) {
                Object obj = this.f951f;
                if (i5 < ((b3.q[][]) obj)[0].length) {
                    ((b3.q[][]) obj)[i3][i5] = null;
                    i5++;
                }
            }
        }
    }

    public void d() {
        for (int i3 = 0; i3 < ((b3.q[][]) this.f951f).length; i3++) {
            for (int i5 = 0; i5 < ((b3.q[][]) this.f951f)[0].length; i5++) {
                ((b3.q[][]) this.g)[i3][i5] = null;
            }
        }
    }

    public boolean e(String str) {
        return ((HashMap) this.g).get(str) != null;
    }

    @Override // p1.b
    public d1.t f(d1.t tVar, a1.j jVar) {
        Drawable drawable = (Drawable) tVar.c();
        if (drawable instanceof BitmapDrawable) {
            return ((p1.b) this.g).f(k1.c.g(((BitmapDrawable) drawable).getBitmap(), (e1.d) this.f951f), jVar);
        }
        if (drawable instanceof o1.c) {
            return ((p1.b) this.f952h).f(tVar, jVar);
        }
        return null;
    }

    public m g(String str) {
        g0 g0Var = (g0) ((HashMap) this.g).get(str);
        if (g0Var != null) {
            return g0Var.c;
        }
        return null;
    }

    public m h(String str) {
        for (g0 g0Var : ((HashMap) this.g).values()) {
            if (g0Var != null) {
                m mVarH = g0Var.c;
                if (!str.equals(mVarH.f999j)) {
                    mVarH = mVarH.f1010y.c.h(str);
                }
                if (mVarH != null) {
                    return mVarH;
                }
            }
        }
        return null;
    }

    public List i() {
        ArrayList arrayList = new ArrayList();
        for (g0 g0Var : ((HashMap) this.g).values()) {
            if (g0Var != null) {
                arrayList.add(g0Var);
            }
        }
        return arrayList;
    }

    public List j() {
        ArrayList arrayList = new ArrayList();
        for (g0 g0Var : ((HashMap) this.g).values()) {
            arrayList.add(g0Var != null ? g0Var.c : null);
        }
        return arrayList;
    }

    public ArrayList k() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < ((b3.q[][]) this.f951f).length; i3++) {
            int i5 = 0;
            while (true) {
                Object obj = this.f951f;
                if (i5 < ((b3.q[][]) obj)[0].length) {
                    if (((b3.q[][]) obj)[i3][i5] == null) {
                        arrayList.add(new b3.e(i3, i5));
                    }
                    i5++;
                }
            }
        }
        return arrayList;
    }

    public b3.q l(b3.e eVar) {
        if (eVar == null || !p(eVar)) {
            return null;
        }
        return ((b3.q[][]) this.f951f)[eVar.f1574a][eVar.f1575b];
    }

    public g0 m(String str) {
        return (g0) ((HashMap) this.g).get(str);
    }

    public List n() {
        ArrayList arrayList;
        if (((ArrayList) this.f951f).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f951f)) {
            arrayList = new ArrayList((ArrayList) this.f951f);
        }
        return arrayList;
    }

    public boolean o(int i3, int i5) {
        if (i3 < 0) {
            return false;
        }
        Object obj = this.f951f;
        return i3 < ((b3.q[][]) obj).length && i5 >= 0 && i5 < ((b3.q[][]) obj)[0].length;
    }

    public boolean p(b3.e eVar) {
        int i3;
        int i5 = eVar.f1574a;
        if (i5 < 0) {
            return false;
        }
        b3.q[][] qVarArr = (b3.q[][]) this.f951f;
        return i5 < qVarArr.length && (i3 = eVar.f1575b) >= 0 && i3 < qVarArr[0].length;
    }

    public void q(g0 g0Var) {
        m mVar = g0Var.c;
        if (e(mVar.f999j)) {
            return;
        }
        ((HashMap) this.g).put(mVar.f999j, g0Var);
        if (a0.N(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + mVar);
        }
    }

    public void r(g0 g0Var) {
        m mVar = g0Var.c;
        if (mVar.F) {
            ((d0) this.f952h).b(mVar);
        }
        if (((g0) ((HashMap) this.g).put(mVar.f999j, null)) != null && a0.N(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + mVar);
        }
    }

    public void s(m mVar) {
        synchronized (((ArrayList) this.f951f)) {
            ((ArrayList) this.f951f).remove(mVar);
        }
        mVar.f1003p = false;
    }
}
