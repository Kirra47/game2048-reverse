package t0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r0;
import com.magicalstory.game2048.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import t0.g;
import t0.k;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class d extends r0 {

    public class a extends g.c {
        public a(d dVar, Rect rect) {
        }
    }

    public class b implements g.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f3891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3892b;

        public b(d dVar, View view, ArrayList arrayList) {
            this.f3891a = view;
            this.f3892b = arrayList;
        }

        @Override // t0.g.d
        public void a(g gVar) {
        }

        @Override // t0.g.d
        public void b(g gVar) {
            gVar.v(this);
            this.f3891a.setVisibility(8);
            int size = this.f3892b.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((View) this.f3892b.get(i3)).setVisibility(0);
            }
        }

        @Override // t0.g.d
        public void c(g gVar) {
        }

        @Override // t0.g.d
        public void d(g gVar) {
        }

        @Override // t0.g.d
        public void e(g gVar) {
        }
    }

    public class c extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f3893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3894b;
        public final /* synthetic */ Object c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f3896e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ArrayList f3897f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f3893a = obj;
            this.f3894b = arrayList;
            this.c = obj2;
            this.f3895d = arrayList2;
            this.f3896e = obj3;
            this.f3897f = arrayList3;
        }

        @Override // t0.g.d
        public void b(g gVar) {
            gVar.v(this);
        }

        @Override // t0.j, t0.g.d
        public void e(g gVar) {
            Object obj = this.f3893a;
            if (obj != null) {
                d.this.p(obj, this.f3894b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                d.this.p(obj2, this.f3895d, null);
            }
            Object obj3 = this.f3896e;
            if (obj3 != null) {
                d.this.p(obj3, this.f3897f, null);
            }
        }
    }

    /* JADX INFO: renamed from: t0.d$d, reason: collision with other inner class name */
    public class C0082d extends g.c {
        public C0082d(d dVar, Rect rect) {
        }
    }

    public static boolean z(g gVar) {
        return (r0.k(gVar.f3902j) && r0.k(null) && r0.k(null)) ? false : true;
    }

    @Override // androidx.fragment.app.r0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((g) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.r0
    public void b(Object obj, ArrayList<View> arrayList) {
        g gVar = (g) obj;
        if (gVar == null) {
            return;
        }
        int i3 = 0;
        if (gVar instanceof l) {
            l lVar = (l) gVar;
            int size = lVar.C.size();
            while (i3 < size) {
                b(lVar.I(i3), arrayList);
                i3++;
            }
            return;
        }
        if (z(gVar) || !r0.k(gVar.f3903k)) {
            return;
        }
        int size2 = arrayList.size();
        while (i3 < size2) {
            gVar.b(arrayList.get(i3));
            i3++;
        }
    }

    @Override // androidx.fragment.app.r0
    public void c(ViewGroup viewGroup, Object obj) {
        g gVar = (g) obj;
        if (k.c.contains(viewGroup)) {
            return;
        }
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        if (viewGroup.isLaidOut()) {
            k.c.add(viewGroup);
            if (gVar == null) {
                gVar = k.f3921a;
            }
            g gVarClone = gVar.clone();
            ArrayList<g> orDefault = k.a().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<g> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().u(viewGroup);
                }
            }
            if (gVarClone != null) {
                gVarClone.h(viewGroup, true);
            }
            if (((f) viewGroup.getTag(R.id.transition_current_scene)) != null) {
                throw null;
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (gVarClone != null) {
                k.a aVar = new k.a(gVarClone, viewGroup);
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }

    @Override // androidx.fragment.app.r0
    public boolean e(Object obj) {
        return obj instanceof g;
    }

    @Override // androidx.fragment.app.r0
    public Object g(Object obj) {
        if (obj != null) {
            return ((g) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.r0
    public Object l(Object obj, Object obj2, Object obj3) {
        g gVar = (g) obj;
        g gVar2 = (g) obj2;
        g gVar3 = (g) obj3;
        if (gVar != null && gVar2 != null) {
            l lVar = new l();
            lVar.H(gVar);
            lVar.H(gVar2);
            lVar.J(1);
            gVar = lVar;
        } else if (gVar == null) {
            gVar = gVar2 != null ? gVar2 : null;
        }
        if (gVar3 == null) {
            return gVar;
        }
        l lVar2 = new l();
        if (gVar != null) {
            lVar2.H(gVar);
        }
        lVar2.H(gVar3);
        return lVar2;
    }

    @Override // androidx.fragment.app.r0
    public Object m(Object obj, Object obj2, Object obj3) {
        l lVar = new l();
        if (obj != null) {
            lVar.H((g) obj);
        }
        if (obj2 != null) {
            lVar.H((g) obj2);
        }
        if (obj3 != null) {
            lVar.H((g) obj3);
        }
        return lVar;
    }

    @Override // androidx.fragment.app.r0
    public void o(Object obj, View view) {
        if (obj != null) {
            ((g) obj).w(view);
        }
    }

    @Override // androidx.fragment.app.r0
    public void p(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        g gVar = (g) obj;
        int i3 = 0;
        if (gVar instanceof l) {
            l lVar = (l) gVar;
            int size = lVar.C.size();
            while (i3 < size) {
                p(lVar.I(i3), arrayList, arrayList2);
                i3++;
            }
            return;
        }
        if (z(gVar)) {
            return;
        }
        ArrayList<View> arrayList3 = gVar.f3903k;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i3 < size2) {
            gVar.b(arrayList2.get(i3));
            i3++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                gVar.w(arrayList.get(size3));
            }
        }
    }

    @Override // androidx.fragment.app.r0
    public void q(Object obj, View view, ArrayList<View> arrayList) {
        ((g) obj).a(new b(this, view, arrayList));
    }

    @Override // androidx.fragment.app.r0
    public void r(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((g) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.r0
    public void s(Object obj, Rect rect) {
        if (obj != null) {
            ((g) obj).A(new C0082d(this, rect));
        }
    }

    @Override // androidx.fragment.app.r0
    public void t(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            j(view, rect);
            ((g) obj).A(new a(this, rect));
        }
    }

    @Override // androidx.fragment.app.r0
    public void w(Object obj, View view, ArrayList<View> arrayList) {
        l lVar = (l) obj;
        ArrayList<View> arrayList2 = lVar.f3903k;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            r0.d(arrayList2, arrayList.get(i3));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(lVar, arrayList);
    }

    @Override // androidx.fragment.app.r0
    public void x(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        l lVar = (l) obj;
        if (lVar != null) {
            lVar.f3903k.clear();
            lVar.f3903k.addAll(arrayList2);
            p(lVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.r0
    public Object y(Object obj) {
        if (obj == null) {
            return null;
        }
        l lVar = new l();
        lVar.H((g) obj);
        return lVar;
    }
}
