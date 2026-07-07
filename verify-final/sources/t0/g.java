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
    public ArrayList<n> f3906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<n> f3907q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public c f3912x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f3898z = {2, 1, 3, 4};
    public static final androidx.activity.result.d A = new a();
    public static ThreadLocal<n.a<Animator, b>> B = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3899f = getClass().getName();
    public long g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3900h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TimeInterpolator f3901i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<Integer> f3902j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<View> f3903k = new ArrayList<>();
    public p.c l = new p.c(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p.c f3904m = new p.c(2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l f3905n = null;
    public int[] o = f3898z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<Animator> f3908r = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3909s = 0;
    public boolean t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3910u = false;
    public ArrayList<d> v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList<Animator> f3911w = new ArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.activity.result.d f3913y = A;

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
        public View f3914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3915b;
        public n c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public y f3916d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public g f3917e;

        public b(View view, String str, g gVar, y yVar, n nVar) {
            this.f3914a = view;
            this.f3915b = str;
            this.c = nVar;
            this.f3916d = yVar;
            this.f3917e = gVar;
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
        ((n.a) cVar.f3544a).put(view, nVar);
        int id = view.getId();
        if (id >= 0) {
            if (((SparseArray) cVar.f3545b).indexOfKey(id) >= 0) {
                ((SparseArray) cVar.f3545b).put(id, null);
            } else {
                ((SparseArray) cVar.f3545b).put(id, view);
            }
        }
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (((n.a) cVar.f3546d).e(transitionName) >= 0) {
                ((n.a) cVar.f3546d).put(transitionName, null);
            } else {
                ((n.a) cVar.f3546d).put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                n.d dVar = (n.d) cVar.c;
                if (dVar.f3444f) {
                    dVar.d();
                }
                if (v2.e.j(dVar.g, dVar.f3446i, itemIdAtPosition) < 0) {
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
        Object obj = nVar.f3930a.get(str);
        Object obj2 = nVar2.f3930a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    public void A(c cVar) {
        this.f3912x = cVar;
    }

    public g B(TimeInterpolator timeInterpolator) {
        this.f3901i = timeInterpolator;
        return this;
    }

    public void C(androidx.activity.result.d dVar) {
        if (dVar == null) {
            dVar = A;
        }
        this.f3913y = dVar;
    }

    public void D(androidx.activity.result.d dVar) {
    }

    public g E(long j3) {
        this.g = j3;
        return this;
    }

    public void F() {
        if (this.f3909s == 0) {
            ArrayList<d> arrayList = this.v;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.v.clone();
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((d) arrayList2.get(i3)).e(this);
                }
            }
            this.f3910u = false;
        }
        this.f3909s++;
    }

    public String G(String str) {
        StringBuilder sbL = androidx.activity.result.a.l(str);
        sbL.append(getClass().getSimpleName());
        sbL.append("@");
        sbL.append(Integer.toHexString(hashCode()));
        sbL.append(": ");
        String string = sbL.toString();
        if (this.f3900h != -1) {
            StringBuilder sbA = p.g.a(string, "dur(");
            sbA.append(this.f3900h);
            sbA.append(") ");
            string = sbA.toString();
        }
        if (this.g != -1) {
            StringBuilder sbA2 = p.g.a(string, "dly(");
            sbA2.append(this.g);
            sbA2.append(") ");
            string = sbA2.toString();
        }
        if (this.f3901i != null) {
            StringBuilder sbA3 = p.g.a(string, "interp(");
            sbA3.append(this.f3901i);
            sbA3.append(") ");
            string = sbA3.toString();
        }
        if (this.f3902j.size() <= 0 && this.f3903k.size() <= 0) {
            return string;
        }
        String strI = androidx.activity.result.a.i(string, "tgts(");
        if (this.f3902j.size() > 0) {
            for (int i3 = 0; i3 < this.f3902j.size(); i3++) {
                if (i3 > 0) {
                    strI = androidx.activity.result.a.i(strI, ", ");
                }
                StringBuilder sbL2 = androidx.activity.result.a.l(strI);
                sbL2.append(this.f3902j.get(i3));
                strI = sbL2.toString();
            }
        }
        if (this.f3903k.size() > 0) {
            for (int i5 = 0; i5 < this.f3903k.size(); i5++) {
                if (i5 > 0) {
                    strI = androidx.activity.result.a.i(strI, ", ");
                }
                StringBuilder sbL3 = androidx.activity.result.a.l(strI);
                sbL3.append(this.f3903k.get(i5));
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
        this.f3903k.add(view);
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
            c(z4 ? this.l : this.f3904m, view, nVar);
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
        if (this.f3902j.size() <= 0 && this.f3903k.size() <= 0) {
            e(viewGroup, z4);
            return;
        }
        for (int i3 = 0; i3 < this.f3902j.size(); i3++) {
            View viewFindViewById = viewGroup.findViewById(this.f3902j.get(i3).intValue());
            if (viewFindViewById != null) {
                n nVar = new n(viewFindViewById);
                if (z4) {
                    g(nVar);
                } else {
                    d(nVar);
                }
                nVar.c.add(this);
                f(nVar);
                c(z4 ? this.l : this.f3904m, viewFindViewById, nVar);
            }
        }
        for (int i5 = 0; i5 < this.f3903k.size(); i5++) {
            View view = this.f3903k.get(i5);
            n nVar2 = new n(view);
            if (z4) {
                g(nVar2);
            } else {
                d(nVar2);
            }
            nVar2.c.add(this);
            f(nVar2);
            c(z4 ? this.l : this.f3904m, view, nVar2);
        }
    }

    public void i(boolean z4) {
        p.c cVar;
        if (z4) {
            ((n.a) this.l.f3544a).clear();
            ((SparseArray) this.l.f3545b).clear();
            cVar = this.l;
        } else {
            ((n.a) this.f3904m.f3544a).clear();
            ((SparseArray) this.f3904m.f3545b).clear();
            cVar = this.f3904m;
        }
        ((n.d) cVar.c).b();
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public g clone() {
        try {
            g gVar = (g) super.clone();
            gVar.f3911w = new ArrayList<>();
            gVar.l = new p.c(2);
            gVar.f3904m = new p.c(2);
            gVar.f3906p = null;
            gVar.f3907q = null;
            return gVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, n nVar, n nVar2) {
        return null;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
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
                        View view2 = nVar4.f3931b;
                        String[] strArrP = p();
                        if (strArrP != null && strArrP.length > 0) {
                            nVar2 = new n(view2);
                            n nVar5 = (n) ((n.a) cVar2.f3544a).get(view2);
                            if (nVar5 != null) {
                                int i6 = 0;
                                while (i6 < strArrP.length) {
                                    nVar2.f3930a.put(strArrP[i6], nVar5.f3930a.get(strArrP[i6]));
                                    i6++;
                                    animatorK = animatorK;
                                    size = size;
                                    nVar5 = nVar5;
                                }
                            }
                            Animator animator3 = animatorK;
                            i3 = size;
                            int i7 = aVarO.f3468h;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= i7) {
                                    animator2 = animator3;
                                    break;
                                }
                                b bVar = aVarO.get(aVarO.h(i8));
                                if (bVar.c != null && bVar.f3914a == view2 && bVar.f3915b.equals(this.f3899f) && bVar.c.equals(nVar2)) {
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
                        view = nVar3.f3931b;
                        animator = animatorK;
                        nVar = null;
                    }
                    if (animator != null) {
                        String str = this.f3899f;
                        v2.e eVar = p.f3933a;
                        aVarO.put(animator, new b(view, str, this, new x(viewGroup), nVar));
                        this.f3911w.add(animator);
                    }
                }
            }
            i5++;
            size = i3;
        }
        if (sparseIntArray.size() != 0) {
            for (int i9 = 0; i9 < sparseIntArray.size(); i9++) {
                Animator animator4 = this.f3911w.get(sparseIntArray.keyAt(i9));
                animator4.setStartDelay(animator4.getStartDelay() + (((long) sparseIntArray.valueAt(i9)) - Long.MAX_VALUE));
            }
        }
    }

    public void m() {
        int i3 = this.f3909s - 1;
        this.f3909s = i3;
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
                    WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                    view.setHasTransientState(false);
                }
            }
            for (int i7 = 0; i7 < ((n.d) this.f3904m.c).h(); i7++) {
                View view2 = (View) ((n.d) this.f3904m.c).i(i7);
                if (view2 != null) {
                    WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2945a;
                    view2.setHasTransientState(false);
                }
            }
            this.f3910u = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002e, code lost:
    
        if (r3 < 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        if (r8 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0032, code lost:
    
        r7 = r6.f3907q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0035, code lost:
    
        r7 = r6.f3906p;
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
        l lVar = this.f3905n;
        if (lVar != null) {
            return lVar.n(view, z4);
        }
        ArrayList<n> arrayList = z4 ? this.f3906p : this.f3907q;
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
            if (nVar.f3931b == view) {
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
        l lVar = this.f3905n;
        if (lVar != null) {
            return lVar.q(view, z4);
        }
        return (n) ((n.a) (z4 ? this.l : this.f3904m).f3544a).getOrDefault(view, null);
    }

    public boolean r(n nVar, n nVar2) {
        if (nVar == null || nVar2 == null) {
            return false;
        }
        String[] strArrP = p();
        if (strArrP == null) {
            Iterator<String> it = nVar.f3930a.keySet().iterator();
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
        return (this.f3902j.size() == 0 && this.f3903k.size() == 0) || this.f3902j.contains(Integer.valueOf(view.getId())) || this.f3903k.contains(view);
    }

    public String toString() {
        return G("");
    }

    public void u(View view) {
        int i3;
        if (this.f3910u) {
            return;
        }
        n.a<Animator, b> aVarO = o();
        int i5 = aVarO.f3468h;
        v2.e eVar = p.f3933a;
        WindowId windowId = view.getWindowId();
        int i6 = i5 - 1;
        while (true) {
            i3 = 0;
            if (i6 < 0) {
                break;
            }
            b bVarL = aVarO.l(i6);
            if (bVarL.f3914a != null) {
                y yVar = bVarL.f3916d;
                if ((yVar instanceof x) && ((x) yVar).f3948a.equals(windowId)) {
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
        this.f3903k.remove(view);
        return this;
    }

    public void x(View view) {
        if (this.t) {
            if (!this.f3910u) {
                n.a<Animator, b> aVarO = o();
                int i3 = aVarO.f3468h;
                v2.e eVar = p.f3933a;
                WindowId windowId = view.getWindowId();
                for (int i5 = i3 - 1; i5 >= 0; i5--) {
                    b bVarL = aVarO.l(i5);
                    if (bVarL.f3914a != null) {
                        y yVar = bVarL.f3916d;
                        if ((yVar instanceof x) && ((x) yVar).f3948a.equals(windowId)) {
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
        for (Animator animator : this.f3911w) {
            if (aVarO.containsKey(animator)) {
                F();
                if (animator != null) {
                    animator.addListener(new h(this, aVarO));
                    long j3 = this.f3900h;
                    if (j3 >= 0) {
                        animator.setDuration(j3);
                    }
                    long j5 = this.g;
                    if (j5 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j5);
                    }
                    TimeInterpolator timeInterpolator = this.f3901i;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new i(this));
                    animator.start();
                }
            }
        }
        this.f3911w.clear();
        m();
    }

    public g z(long j3) {
        this.f3900h = j3;
        return this;
    }
}
