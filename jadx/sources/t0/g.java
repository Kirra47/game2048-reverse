package t0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Cloneable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<n> f3892p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<n> f3893q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public c f3898x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f3884z = {2, 1, 3, 4};
    public static final androidx.activity.result.d A = new a();
    public static ThreadLocal<n.a<Animator, b>> B = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3885f = getClass().getName();
    public long g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3886h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TimeInterpolator f3887i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<Integer> f3888j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<View> f3889k = new ArrayList<>();
    public p.c l = new p.c(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p.c f3890m = new p.c(2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l f3891n = null;
    public int[] o = f3884z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<Animator> f3894r = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3895s = 0;
    public boolean t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3896u = false;
    public ArrayList<d> v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList<Animator> f3897w = new ArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.activity.result.d f3899y = A;

    public static class a extends androidx.activity.result.d {
        @Override // androidx.activity.result.d
        public Path l(float f5, float f6, float f7, float f8) {
            Path path = new Path();
            path.moveTo(f5, f6);
            path.lineTo(f7, f8);
            return path;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f3900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3901b;
        public n c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public y f3902d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public g f3903e;

        public b(View view, String str, g gVar, y yVar, n nVar) {
            this.f3900a = view;
            this.f3901b = str;
            this.c = nVar;
            this.f3902d = yVar;
            this.f3903e = gVar;
        }
    }

    public static abstract class c {
    }

    public interface d {
        void a(g gVar);

        void b(g gVar);

        void c(g gVar);

        void d(g gVar);

        void e(g gVar);
    }

    public static void c(p.c cVar, View view, n nVar) {
        ((n.a) cVar.f3530a).put(view, nVar);
        int id = view.getId();
        if (id >= 0) {
            if (((SparseArray) cVar.f3531b).indexOfKey(id) >= 0) {
                ((SparseArray) cVar.f3531b).put(id, null);
            } else {
                ((SparseArray) cVar.f3531b).put(id, view);
            }
        }
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (((n.a) cVar.f3532d).e(transitionName) >= 0) {
                ((n.a) cVar.f3532d).put(transitionName, null);
            } else {
                ((n.a) cVar.f3532d).put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                n.d dVar = (n.d) cVar.c;
                if (dVar.f3430f) {
                    dVar.d();
                }
                if (v2.e.j(dVar.g, dVar.f3432i, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    ((n.d) cVar.c).g(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) ((n.d) cVar.c).e(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    ((n.d) cVar.c).g(itemIdAtPosition, null);
                }
            }
        }
    }

    public static n.a<Animator, b> o() {
        n.a<Animator, b> aVar = B.get();
        if (aVar != null) {
            return aVar;
        }
        n.a<Animator, b> aVar2 = new n.a<>();
        B.set(aVar2);
        return aVar2;
    }

    public static boolean t(n nVar, n nVar2, String str) {
        Object obj = nVar.f3916a.get(str);
        Object obj2 = nVar2.f3916a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    public void A(c cVar) {
        this.f3898x = cVar;
    }

    public g B(TimeInterpolator timeInterpolator) {
        this.f3887i = timeInterpolator;
        return this;
    }

    public void C(androidx.activity.result.d dVar) {
        if (dVar == null) {
            dVar = A;
        }
        this.f3899y = dVar;
    }

    public void D(androidx.activity.result.d dVar) {
    }

    public g E(long j3) {
        this.g = j3;
        return this;
    }

    public void F() {
        if (this.f3895s == 0) {
            ArrayList<d> arrayList = this.v;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.v.clone();
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((d) arrayList2.get(i3)).e(this);
                }
            }
            this.f3896u = false;
        }
        this.f3895s++;
    }

    public String G(String str) {
        StringBuilder sbL = androidx.activity.result.a.l(str);
        sbL.append(getClass().getSimpleName());
        sbL.append("@");
        sbL.append(Integer.toHexString(hashCode()));
        sbL.append(": ");
        String string = sbL.toString();
        if (this.f3886h != -1) {
            StringBuilder sbA = p.g.a(string, "dur(");
            sbA.append(this.f3886h);
            sbA.append(") ");
            string = sbA.toString();
        }
        if (this.g != -1) {
            StringBuilder sbA2 = p.g.a(string, "dly(");
            sbA2.append(this.g);
            sbA2.append(") ");
            string = sbA2.toString();
        }
        if (this.f3887i != null) {
            StringBuilder sbA3 = p.g.a(string, "interp(");
            sbA3.append(this.f3887i);
            sbA3.append(") ");
            string = sbA3.toString();
        }
        if (this.f3888j.size() <= 0 && this.f3889k.size() <= 0) {
            return string;
        }
        String strI = androidx.activity.result.a.i(string, "tgts(");
        if (this.f3888j.size() > 0) {
            for (int i3 = 0; i3 < this.f3888j.size(); i3++) {
                if (i3 > 0) {
                    strI = androidx.activity.result.a.i(strI, ", ");
                }
                StringBuilder sbL2 = androidx.activity.result.a.l(strI);
                sbL2.append(this.f3888j.get(i3));
                strI = sbL2.toString();
            }
        }
        if (this.f3889k.size() > 0) {
            for (int i5 = 0; i5 < this.f3889k.size(); i5++) {
                if (i5 > 0) {
                    strI = androidx.activity.result.a.i(strI, ", ");
                }
                StringBuilder sbL3 = androidx.activity.result.a.l(strI);
                sbL3.append(this.f3889k.get(i5));
                strI = sbL3.toString();
            }
        }
        return androidx.activity.result.a.i(strI, ")");
    }

    public g a(d dVar) {
        if (this.v == null) {
            this.v = new ArrayList<>();
        }
        this.v.add(dVar);
        return this;
    }

    public g b(View view) {
        this.f3889k.add(view);
        return this;
    }

    public abstract void d(n nVar);

    public final void e(View view, boolean z4) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            n nVar = new n(view);
            if (z4) {
                g(nVar);
            } else {
                d(nVar);
            }
            nVar.c.add(this);
            f(nVar);
            c(z4 ? this.l : this.f3890m, view, nVar);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                e(viewGroup.getChildAt(i3), z4);
            }
        }
    }

    public void f(n nVar) {
    }

    public abstract void g(n nVar);

    public void h(ViewGroup viewGroup, boolean z4) {
        i(z4);
        if (this.f3888j.size() <= 0 && this.f3889k.size() <= 0) {
            e(viewGroup, z4);
            return;
        }
        for (int i3 = 0; i3 < this.f3888j.size(); i3++) {
            View viewFindViewById = viewGroup.findViewById(this.f3888j.get(i3).intValue());
            if (viewFindViewById != null) {
                n nVar = new n(viewFindViewById);
                if (z4) {
                    g(nVar);
                } else {
                    d(nVar);
                }
                nVar.c.add(this);
                f(nVar);
                c(z4 ? this.l : this.f3890m, viewFindViewById, nVar);
            }
        }
        for (int i5 = 0; i5 < this.f3889k.size(); i5++) {
            View view = this.f3889k.get(i5);
            n nVar2 = new n(view);
            if (z4) {
                g(nVar2);
            } else {
                d(nVar2);
            }
            nVar2.c.add(this);
            f(nVar2);
            c(z4 ? this.l : this.f3890m, view, nVar2);
        }
    }

    public void i(boolean z4) {
        p.c cVar;
        if (z4) {
            ((n.a) this.l.f3530a).clear();
            ((SparseArray) this.l.f3531b).clear();
            cVar = this.l;
        } else {
            ((n.a) this.f3890m.f3530a).clear();
            ((SparseArray) this.f3890m.f3531b).clear();
            cVar = this.f3890m;
        }
        ((n.d) cVar.c).b();
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public g clone() {
        try {
            g gVar = (g) super.clone();
            gVar.f3897w = new ArrayList<>();
            gVar.l = new p.c(2);
            gVar.f3890m = new p.c(2);
            gVar.f3892p = null;
            gVar.f3893q = null;
            return gVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, n nVar, n nVar2) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(ViewGroup viewGroup, p.c cVar, p.c cVar2, ArrayList<n> arrayList, ArrayList<n> arrayList2) {
        Animator animatorK;
        int i3;
        View view;
        Animator animator;
        n nVar;
        Animator animator2;
        n nVar2;
        n.a<Animator, b> aVarO = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            n nVar3 = arrayList.get(i5);
            n nVar4 = arrayList2.get(i5);
            if (nVar3 != null && !nVar3.c.contains(this)) {
                nVar3 = null;
            }
            if (nVar4 != null && !nVar4.c.contains(this)) {
                nVar4 = null;
            }
            if (nVar3 != null || nVar4 != null) {
                if (!(nVar3 == null || nVar4 == null || r(nVar3, nVar4)) || (animatorK = k(viewGroup, nVar3, nVar4)) == null) {
                    i3 = size;
                } else {
                    if (nVar4 != null) {
                        View view2 = nVar4.f3917b;
                        String[] strArrP = p();
                        if (strArrP != null && strArrP.length > 0) {
                            nVar2 = new n(view2);
                            n nVar5 = (n) ((n.a) cVar2.f3530a).get(view2);
                            if (nVar5 != null) {
                                int i6 = 0;
                                while (i6 < strArrP.length) {
                                    nVar2.f3916a.put(strArrP[i6], nVar5.f3916a.get(strArrP[i6]));
                                    i6++;
                                    animatorK = animatorK;
                                    size = size;
                                    nVar5 = nVar5;
                                }
                            }
                            Animator animator3 = animatorK;
                            i3 = size;
                            int i7 = aVarO.f3454h;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= i7) {
                                    animator2 = animator3;
                                    break;
                                }
                                b bVar = aVarO.get(aVarO.h(i8));
                                if (bVar.c != null && bVar.f3900a == view2 && bVar.f3901b.equals(this.f3885f) && bVar.c.equals(nVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i8++;
                            }
                        } else {
                            i3 = size;
                            animator2 = animatorK;
                            nVar2 = null;
                        }
                        view = view2;
                        animator = animator2;
                        nVar = nVar2;
                    } else {
                        i3 = size;
                        view = nVar3.f3917b;
                        animator = animatorK;
                        nVar = null;
                    }
                    if (animator != null) {
                        String str = this.f3885f;
                        v2.e eVar = p.f3919a;
                        aVarO.put(animator, new b(view, str, this, new x(viewGroup), nVar));
                        this.f3897w.add(animator);
                    }
                }
            }
            i5++;
            size = i3;
        }
        if (sparseIntArray.size() != 0) {
            for (int i9 = 0; i9 < sparseIntArray.size(); i9++) {
                Animator animator4 = this.f3897w.get(sparseIntArray.keyAt(i9));
                animator4.setStartDelay(animator4.getStartDelay() + (((long) sparseIntArray.valueAt(i9)) - Long.MAX_VALUE));
            }
        }
    }

    public void m() {
        int i3 = this.f3895s - 1;
        this.f3895s = i3;
        if (i3 == 0) {
            ArrayList<d> arrayList = this.v;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.v.clone();
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((d) arrayList2.get(i5)).b(this);
                }
            }
            for (int i6 = 0; i6 < ((n.d) this.l.c).h(); i6++) {
                View view = (View) ((n.d) this.l.c).i(i6);
                if (view != null) {
                    WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                    view.setHasTransientState(false);
                }
            }
            for (int i7 = 0; i7 < ((n.d) this.f3890m.c).h(); i7++) {
                View view2 = (View) ((n.d) this.f3890m.c).i(i7);
                if (view2 != null) {
                    WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2931a;
                    view2.setHasTransientState(false);
                }
            }
            this.f3896u = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002e, code lost:
    
        if (r3 < 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        if (r8 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0032, code lost:
    
        r7 = r6.f3893q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0035, code lost:
    
        r7 = r6.f3892p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003e, code lost:
    
        return r7.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n n(View view, boolean z4) {
        l lVar = this.f3891n;
        if (lVar != null) {
            return lVar.n(view, z4);
        }
        ArrayList<n> arrayList = z4 ? this.f3892p : this.f3893q;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i3 = -1;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                break;
            }
            n nVar = arrayList.get(i5);
            if (nVar == null) {
                return null;
            }
            if (nVar.f3917b == view) {
                i3 = i5;
                break;
            }
            i5++;
        }
    }

    public String[] p() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n q(View view, boolean z4) {
        l lVar = this.f3891n;
        if (lVar != null) {
            return lVar.q(view, z4);
        }
        return (n) ((n.a) (z4 ? this.l : this.f3890m).f3530a).getOrDefault(view, null);
    }

    public boolean r(n nVar, n nVar2) {
        if (nVar == null || nVar2 == null) {
            return false;
        }
        String[] strArrP = p();
        if (strArrP == null) {
            Iterator<String> it = nVar.f3916a.keySet().iterator();
            while (it.hasNext()) {
                if (t(nVar, nVar2, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrP) {
            if (!t(nVar, nVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public boolean s(View view) {
        return (this.f3888j.size() == 0 && this.f3889k.size() == 0) || this.f3888j.contains(Integer.valueOf(view.getId())) || this.f3889k.contains(view);
    }

    public String toString() {
        return G("");
    }

    public void u(View view) {
        int i3;
        if (this.f3896u) {
            return;
        }
        n.a<Animator, b> aVarO = o();
        int i5 = aVarO.f3454h;
        v2.e eVar = p.f3919a;
        WindowId windowId = view.getWindowId();
        int i6 = i5 - 1;
        while (true) {
            i3 = 0;
            if (i6 < 0) {
                break;
            }
            b bVarL = aVarO.l(i6);
            if (bVarL.f3900a != null) {
                y yVar = bVarL.f3902d;
                if ((yVar instanceof x) && ((x) yVar).f3934a.equals(windowId)) {
                    i3 = 1;
                }
                if (i3 != 0) {
                    aVarO.h(i6).pause();
                }
            }
            i6--;
        }
        ArrayList<d> arrayList = this.v;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.v.clone();
            int size = arrayList2.size();
            while (i3 < size) {
                ((d) arrayList2.get(i3)).a(this);
                i3++;
            }
        }
        this.t = true;
    }

    public g v(d dVar) {
        ArrayList<d> arrayList = this.v;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.v.size() == 0) {
            this.v = null;
        }
        return this;
    }

    public g w(View view) {
        this.f3889k.remove(view);
        return this;
    }

    public void x(View view) {
        if (this.t) {
            if (!this.f3896u) {
                n.a<Animator, b> aVarO = o();
                int i3 = aVarO.f3454h;
                v2.e eVar = p.f3919a;
                WindowId windowId = view.getWindowId();
                for (int i5 = i3 - 1; i5 >= 0; i5--) {
                    b bVarL = aVarO.l(i5);
                    if (bVarL.f3900a != null) {
                        y yVar = bVarL.f3902d;
                        if ((yVar instanceof x) && ((x) yVar).f3934a.equals(windowId)) {
                            aVarO.h(i5).resume();
                        }
                    }
                }
                ArrayList<d> arrayList = this.v;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.v.clone();
                    int size = arrayList2.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        ((d) arrayList2.get(i6)).c(this);
                    }
                }
            }
            this.t = false;
        }
    }

    public void y() {
        F();
        n.a<Animator, b> aVarO = o();
        for (Animator animator : this.f3897w) {
            if (aVarO.containsKey(animator)) {
                F();
                if (animator != null) {
                    animator.addListener(new h(this, aVarO));
                    long j3 = this.f3886h;
                    if (j3 >= 0) {
                        animator.setDuration(j3);
                    }
                    long j5 = this.g;
                    if (j5 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j5);
                    }
                    TimeInterpolator timeInterpolator = this.f3887i;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new i(this));
                    animator.start();
                }
            }
        }
        this.f3897w.clear();
        m();
    }

    public g z(long j3) {
        this.f3886h = j3;
        return this;
    }
}
