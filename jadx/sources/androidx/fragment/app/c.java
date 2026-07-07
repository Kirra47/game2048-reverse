package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.m;
import androidx.fragment.app.t;
import androidx.fragment.app.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import n.f;

/* JADX INFO: loaded from: classes.dex */
public class c extends y0 {

    public class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List f904f;
        public final /* synthetic */ y0.b g;

        public a(List list, y0.b bVar) {
            this.f904f = list;
            this.g = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f904f.contains(this.g)) {
                this.f904f.remove(this.g);
                c cVar = c.this;
                y0.b bVar = this.g;
                Objects.requireNonNull(cVar);
                androidx.activity.result.a.a(bVar.f1111a, bVar.c.J);
            }
        }
    }

    public static class b extends C0006c {
        public boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f906d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public t.a f907e;

        public b(y0.b bVar, c0.a aVar, boolean z4) {
            super(bVar, aVar);
            this.f906d = false;
            this.c = z4;
        }

        public t.a c(Context context) {
            if (this.f906d) {
                return this.f907e;
            }
            y0.b bVar = this.f908a;
            t.a aVarA = t.a(context, bVar.c, bVar.f1111a == 2, this.c);
            this.f907e = aVarA;
            this.f906d = true;
            return aVarA;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    public static class C0006c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y0.b f908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c0.a f909b;

        public C0006c(y0.b bVar, c0.a aVar) {
            this.f908a = bVar;
            this.f909b = aVar;
        }

        public void a() {
            y0.b bVar = this.f908a;
            if (bVar.f1114e.remove(this.f909b) && bVar.f1114e.isEmpty()) {
                bVar.b();
            }
        }

        public boolean b() {
            int iC = androidx.activity.result.a.c(this.f908a.c.J);
            int i3 = this.f908a.f1111a;
            return iC == i3 || !(iC == 2 || i3 == 2);
        }
    }

    public static class d extends C0006c {
        public final Object c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f910d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f911e;

        public d(y0.b bVar, c0.a aVar, boolean z4, boolean z5) {
            Object objY;
            Object objW;
            super(bVar, aVar);
            if (bVar.f1111a == 2) {
                if (z4) {
                    objW = bVar.c.w();
                } else {
                    bVar.c.m();
                    objW = null;
                }
                this.c = objW;
                if (z4) {
                    m.b bVar2 = bVar.c.M;
                } else {
                    m.b bVar3 = bVar.c.M;
                }
            } else {
                if (z4) {
                    objY = bVar.c.y();
                } else {
                    bVar.c.p();
                    objY = null;
                }
                this.c = objY;
            }
            this.f910d = true;
            if (z5) {
                if (z4) {
                    this.f911e = bVar.c.A();
                    return;
                }
                bVar.c.z();
            }
            this.f911e = null;
        }

        public final r0 c(Object obj) {
            if (obj == null) {
                return null;
            }
            r0 r0Var = p0.f1054b;
            if (obj instanceof Transition) {
                return r0Var;
            }
            r0 r0Var2 = p0.c;
            if (r0Var2 != null && r0Var2.e(obj)) {
                return r0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f908a.c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    public c(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.y0
    public void b(List<y0.b> list, boolean z4) {
        ArrayList arrayList;
        HashMap map;
        String str;
        ArrayList<y0.b> arrayList2;
        String str2;
        String str3;
        Object obj;
        Object obj2;
        y0.b bVar;
        View view;
        y0.b bVar2;
        ArrayList<View> arrayList3;
        View view2;
        n.a aVar;
        ArrayList<View> arrayList4;
        View view3;
        ArrayList arrayList5;
        ArrayList arrayList6;
        HashMap map2;
        r0 r0Var;
        View view4;
        String str4;
        y0.b bVar3;
        y0.b bVar4;
        Rect rect;
        ArrayList<View> arrayList7;
        ArrayList<String> arrayList8;
        ArrayList<String> arrayList9;
        ArrayList<String> arrayList10;
        ArrayList<String> arrayList11;
        View view5;
        View view6;
        StringBuilder sb;
        String str5;
        t.a aVarC;
        boolean z5 = z4;
        y0.b bVar5 = null;
        y0.b bVar6 = null;
        for (y0.b bVar7 : list) {
            int iC = androidx.activity.result.a.c(bVar7.c.J);
            int iB = p.g.b(bVar7.f1111a);
            if (iB != 0) {
                if (iB != 1) {
                    if (iB == 2 || iB == 3) {
                    }
                } else if (iC != 2) {
                    bVar6 = bVar7;
                }
            }
            if (iC == 2 && bVar5 == null) {
                bVar5 = bVar7;
            }
        }
        ArrayList arrayList12 = new ArrayList();
        ArrayList<d> arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList(list);
        Iterator<y0.b> it = list.iterator();
        while (it.hasNext()) {
            y0.b next = it.next();
            c0.a aVar2 = new c0.a();
            next.d();
            next.f1114e.add(aVar2);
            arrayList12.add(new b(next, aVar2, z5));
            c0.a aVar3 = new c0.a();
            next.d();
            next.f1114e.add(aVar3);
            arrayList13.add(new d(next, aVar3, z5, !z5 ? next != bVar6 : next != bVar5));
            next.f1113d.add(new a(arrayList14, next));
        }
        HashMap map3 = new HashMap();
        r0 r0Var2 = null;
        for (d dVar : arrayList13) {
            if (!dVar.b()) {
                r0 r0VarC = dVar.c(dVar.c);
                r0 r0VarC2 = dVar.c(dVar.f911e);
                if (r0VarC != null && r0VarC2 != null && r0VarC != r0VarC2) {
                    StringBuilder sbL = androidx.activity.result.a.l("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    sbL.append(dVar.f908a.c);
                    sbL.append(" returned Transition ");
                    sbL.append(dVar.c);
                    sbL.append(" which uses a different Transition  type than its shared element transition ");
                    sbL.append(dVar.f911e);
                    throw new IllegalArgumentException(sbL.toString());
                }
                if (r0VarC == null) {
                    r0VarC = r0VarC2;
                }
                if (r0Var2 == null) {
                    r0Var2 = r0VarC;
                } else if (r0VarC != null && r0Var2 != r0VarC) {
                    StringBuilder sbL2 = androidx.activity.result.a.l("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    sbL2.append(dVar.f908a.c);
                    sbL2.append(" returned Transition ");
                    sbL2.append(dVar.c);
                    sbL2.append(" which uses a different Transition  type than other Fragments.");
                    throw new IllegalArgumentException(sbL2.toString());
                }
            }
        }
        String str6 = "FragmentManager";
        if (r0Var2 == null) {
            for (d dVar2 : arrayList13) {
                map3.put(dVar2.f908a, Boolean.FALSE);
                dVar2.a();
            }
            arrayList = arrayList12;
            arrayList2 = arrayList14;
            map = map3;
            str = "FragmentManager";
        } else {
            View view7 = new View(this.f1106a.getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList15 = new ArrayList<>();
            ArrayList<View> arrayList16 = new ArrayList<>();
            n.a aVar4 = new n.a();
            Iterator it2 = arrayList13.iterator();
            Object obj3 = null;
            Rect rect3 = rect2;
            y0.b bVar8 = bVar5;
            arrayList = arrayList12;
            View view8 = null;
            boolean z6 = false;
            View view9 = view7;
            y0.b bVar9 = bVar6;
            while (it2.hasNext()) {
                String str7 = str6;
                Object obj4 = ((d) it2.next()).f911e;
                if (!(obj4 != null) || bVar8 == null || bVar9 == null) {
                    aVar = aVar4;
                    arrayList4 = arrayList16;
                    view3 = view8;
                    arrayList5 = arrayList13;
                    arrayList6 = arrayList14;
                    map2 = map3;
                    r0Var = r0Var2;
                    view4 = view9;
                    str4 = str7;
                    bVar3 = bVar5;
                    bVar4 = bVar6;
                    rect = rect3;
                } else {
                    Object objY = r0Var2.y(r0Var2.g(obj4));
                    m.b bVar10 = bVar9.c.M;
                    if (bVar10 == null || (arrayList8 = bVar10.f1019i) == null) {
                        arrayList8 = new ArrayList<>();
                    }
                    view3 = view8;
                    m.b bVar11 = bVar8.c.M;
                    if (bVar11 == null || (arrayList9 = bVar11.f1019i) == null) {
                        arrayList9 = new ArrayList<>();
                    }
                    arrayList6 = arrayList14;
                    m.b bVar12 = bVar8.c.M;
                    if (bVar12 == null || (arrayList10 = bVar12.f1020j) == null) {
                        arrayList10 = new ArrayList<>();
                    }
                    arrayList5 = arrayList13;
                    HashMap map4 = map3;
                    int i3 = 0;
                    while (i3 < arrayList10.size()) {
                        int iIndexOf = arrayList8.indexOf(arrayList10.get(i3));
                        ArrayList<String> arrayList17 = arrayList10;
                        if (iIndexOf != -1) {
                            arrayList8.set(iIndexOf, arrayList9.get(i3));
                        }
                        i3++;
                        arrayList10 = arrayList17;
                    }
                    m.b bVar13 = bVar9.c.M;
                    if (bVar13 == null || (arrayList11 = bVar13.f1020j) == null) {
                        arrayList11 = new ArrayList<>();
                    }
                    if (z5) {
                        bVar8.c.n();
                        bVar9.c.q();
                    } else {
                        bVar8.c.q();
                        bVar9.c.n();
                    }
                    int i5 = 0;
                    for (int size = arrayList8.size(); i5 < size; size = size) {
                        aVar4.put(arrayList8.get(i5), arrayList11.get(i5));
                        i5++;
                    }
                    n.a<String, View> aVar5 = new n.a<>();
                    k(aVar5, bVar8.c.J);
                    n.f.k(aVar5, arrayList8);
                    n.f.k(aVar4, aVar5.keySet());
                    n.a<String, View> aVar6 = new n.a<>();
                    k(aVar6, bVar9.c.J);
                    n.f.k(aVar6, arrayList11);
                    n.f.k(aVar6, aVar4.values());
                    p0.m(aVar4, aVar6);
                    l(aVar5, aVar4.keySet());
                    l(aVar6, aVar4.values());
                    if (aVar4.isEmpty()) {
                        arrayList15.clear();
                        arrayList16.clear();
                        obj3 = null;
                        aVar = aVar4;
                        arrayList4 = arrayList16;
                        bVar3 = bVar5;
                        r0Var = r0Var2;
                        view4 = view9;
                        str4 = str7;
                        map2 = map4;
                        rect = rect3;
                        bVar4 = bVar6;
                    } else {
                        p0.c(bVar9.c, bVar8.c, z5, aVar5, true);
                        ArrayList<String> arrayList18 = arrayList8;
                        aVar = aVar4;
                        arrayList4 = arrayList16;
                        y0.b bVar14 = bVar6;
                        y0.b bVar15 = bVar6;
                        arrayList7 = arrayList15;
                        y0.b bVar16 = bVar5;
                        y0.b bVar17 = bVar5;
                        Rect rect4 = rect3;
                        View view10 = view9;
                        g0.n.a(this.f1106a, new h(this, bVar14, bVar16, z4, aVar6));
                        Iterator it3 = ((f.e) aVar5.values()).iterator();
                        while (true) {
                            f.a aVar7 = (f.a) it3;
                            if (!aVar7.hasNext()) {
                                break;
                            } else {
                                j(arrayList7, (View) aVar7.next());
                            }
                        }
                        if (arrayList18.isEmpty()) {
                            view5 = view3;
                        } else {
                            view5 = (View) aVar5.get(arrayList18.get(0));
                            r0Var2.t(objY, view5);
                        }
                        Iterator it4 = ((f.e) aVar6.values()).iterator();
                        while (true) {
                            f.a aVar8 = (f.a) it4;
                            if (!aVar8.hasNext()) {
                                break;
                            } else {
                                j(arrayList4, (View) aVar8.next());
                            }
                        }
                        if (arrayList11.isEmpty() || (view6 = (View) aVar6.get(arrayList11.get(0))) == null) {
                            rect = rect4;
                        } else {
                            rect = rect4;
                            g0.n.a(this.f1106a, new i(this, r0Var2, view6, rect));
                            z6 = true;
                        }
                        view4 = view10;
                        r0Var2.w(objY, view4, arrayList7);
                        str4 = str7;
                        r0Var = r0Var2;
                        r0Var2.r(objY, null, null, null, null, objY, arrayList4);
                        Boolean bool = Boolean.TRUE;
                        map2 = map4;
                        bVar3 = bVar17;
                        map2.put(bVar3, bool);
                        bVar4 = bVar15;
                        map2.put(bVar4, bool);
                        view3 = view5;
                        obj3 = objY;
                        bVar8 = bVar3;
                        bVar9 = bVar4;
                        view9 = view4;
                        arrayList16 = arrayList4;
                        rect3 = rect;
                        arrayList15 = arrayList7;
                        str6 = str4;
                        bVar5 = bVar3;
                        bVar6 = bVar4;
                        view8 = view3;
                        aVar4 = aVar;
                        z5 = z4;
                        r0Var2 = r0Var;
                        map3 = map2;
                        arrayList14 = arrayList6;
                        arrayList13 = arrayList5;
                    }
                }
                arrayList7 = arrayList15;
                view9 = view4;
                arrayList16 = arrayList4;
                rect3 = rect;
                arrayList15 = arrayList7;
                str6 = str4;
                bVar5 = bVar3;
                bVar6 = bVar4;
                view8 = view3;
                aVar4 = aVar;
                z5 = z4;
                r0Var2 = r0Var;
                map3 = map2;
                arrayList14 = arrayList6;
                arrayList13 = arrayList5;
            }
            Rect rect5 = rect3;
            n.a aVar9 = aVar4;
            ArrayList<View> arrayList19 = arrayList16;
            View view11 = view8;
            ArrayList<d> arrayList20 = arrayList13;
            ArrayList arrayList21 = arrayList14;
            map = map3;
            String str8 = str6;
            r0 r0Var3 = r0Var2;
            View view12 = view9;
            y0.b bVar18 = bVar6;
            ArrayList<View> arrayList22 = arrayList15;
            ArrayList arrayList23 = new ArrayList();
            Iterator it5 = arrayList20.iterator();
            Object objM = null;
            Object objM2 = null;
            while (it5.hasNext()) {
                Iterator it6 = it5;
                d dVar3 = (d) it5.next();
                if (dVar3.b()) {
                    map.put(dVar3.f908a, Boolean.FALSE);
                    dVar3.a();
                    objM2 = objM2;
                    obj = obj3;
                    view = view12;
                    arrayList3 = arrayList22;
                    str3 = str8;
                    view2 = view11;
                    bVar2 = bVar18;
                } else {
                    Object obj5 = objM2;
                    y0.b bVar19 = bVar18;
                    Object objG = r0Var3.g(dVar3.c);
                    y0.b bVar20 = dVar3.f908a;
                    boolean z7 = obj3 != null && (bVar20 == bVar8 || bVar20 == bVar9);
                    if (objG == null) {
                        if (!z7) {
                            map.put(bVar20, Boolean.FALSE);
                            dVar3.a();
                        }
                        objM2 = obj5;
                        obj = obj3;
                        view = view12;
                        arrayList3 = arrayList22;
                        str3 = str8;
                        view2 = view11;
                        bVar2 = bVar19;
                    } else {
                        str3 = str8;
                        ArrayList<View> arrayList24 = new ArrayList<>();
                        obj = obj3;
                        j(arrayList24, bVar20.c.J);
                        if (z7) {
                            if (bVar20 == bVar8) {
                                arrayList24.removeAll(arrayList22);
                            } else {
                                arrayList24.removeAll(arrayList19);
                            }
                        }
                        if (arrayList24.isEmpty()) {
                            r0Var3.a(objG, view12);
                            obj2 = obj5;
                            view = view12;
                            arrayList3 = arrayList22;
                            bVar = bVar20;
                            bVar2 = bVar19;
                        } else {
                            r0Var3.b(objG, arrayList24);
                            obj2 = obj5;
                            bVar = bVar20;
                            view = view12;
                            bVar2 = bVar19;
                            r0Var3.r(objG, objG, arrayList24, null, null, null, null);
                            if (bVar.f1111a == 3) {
                                arrayList21.remove(bVar);
                                objG = objG;
                                r0Var3.q(objG, bVar.c.J, arrayList24);
                                arrayList3 = arrayList22;
                                g0.n.a(this.f1106a, new j(this, arrayList24));
                            } else {
                                objG = objG;
                                arrayList3 = arrayList22;
                            }
                        }
                        if (bVar.f1111a == 2) {
                            arrayList23.addAll(arrayList24);
                            if (z6) {
                                r0Var3.s(objG, rect5);
                            }
                            view2 = view11;
                        } else {
                            view2 = view11;
                            r0Var3.t(objG, view2);
                        }
                        map.put(bVar, Boolean.TRUE);
                        if (dVar3.f910d) {
                            objM2 = r0Var3.m(obj2, objG, null);
                        } else {
                            objM = r0Var3.m(objM, objG, null);
                            objM2 = obj2;
                        }
                    }
                    bVar9 = bVar2;
                }
                it5 = it6;
                bVar18 = bVar2;
                view11 = view2;
                arrayList22 = arrayList3;
                str8 = str3;
                obj3 = obj;
                view12 = view;
            }
            Object obj6 = obj3;
            ArrayList<View> arrayList25 = arrayList22;
            String str9 = str8;
            y0.b bVar21 = bVar18;
            Object objL = r0Var3.l(objM2, objM, obj6);
            for (d dVar4 : arrayList20) {
                if (!dVar4.b()) {
                    Object obj7 = dVar4.c;
                    y0.b bVar22 = dVar4.f908a;
                    boolean z8 = obj6 != null && (bVar22 == bVar8 || bVar22 == bVar21);
                    if (obj7 != null || z8) {
                        ViewGroup viewGroup = this.f1106a;
                        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                        if (viewGroup.isLaidOut()) {
                            str2 = str9;
                            r0Var3.u(dVar4.f908a.c, objL, dVar4.f909b, new k(this, dVar4));
                        } else {
                            if (a0.N(2)) {
                                StringBuilder sbL3 = androidx.activity.result.a.l("SpecialEffectsController: Container ");
                                sbL3.append(this.f1106a);
                                sbL3.append(" has not been laid out. Completing operation ");
                                sbL3.append(bVar22);
                                str2 = str9;
                                Log.v(str2, sbL3.toString());
                            } else {
                                str2 = str9;
                            }
                            dVar4.a();
                        }
                    } else {
                        str2 = str9;
                    }
                    str9 = str2;
                }
            }
            str = str9;
            ViewGroup viewGroup2 = this.f1106a;
            WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2931a;
            if (viewGroup2.isLaidOut()) {
                p0.o(arrayList23, 4);
                ArrayList<String> arrayListN = r0Var3.n(arrayList19);
                r0Var3.c(this.f1106a, objL);
                arrayList2 = arrayList21;
                r0Var3.v(this.f1106a, arrayList25, arrayList19, arrayListN, aVar9);
                p0.o(arrayList23, 0);
                r0Var3.x(obj6, arrayList25, arrayList19);
            } else {
                arrayList2 = arrayList21;
            }
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        ViewGroup viewGroup3 = this.f1106a;
        Context context = viewGroup3.getContext();
        ArrayList<b> arrayList26 = new ArrayList();
        Iterator it7 = arrayList.iterator();
        boolean z9 = false;
        while (it7.hasNext()) {
            b bVar23 = (b) it7.next();
            if (!bVar23.b() && (aVarC = bVar23.c(context)) != null) {
                Animator animator = aVarC.f1085b;
                if (animator == null) {
                    arrayList26.add(bVar23);
                } else {
                    y0.b bVar24 = bVar23.f908a;
                    m mVar = bVar24.c;
                    if (!Boolean.TRUE.equals(map.get(bVar24))) {
                        boolean z10 = bVar24.f1111a == 3;
                        if (z10) {
                            arrayList2.remove(bVar24);
                        }
                        View view13 = mVar.J;
                        viewGroup3.startViewTransition(view13);
                        animator.addListener(new androidx.fragment.app.d(this, viewGroup3, view13, z10, bVar24, bVar23));
                        animator.setTarget(view13);
                        animator.start();
                        bVar23.f909b.b(new e(this, animator));
                        z9 = true;
                        it7 = it7;
                        map = map;
                    } else if (a0.N(2)) {
                        Log.v(str, "Ignoring Animator set on " + mVar + " as this Fragment was involved in a Transition.");
                    }
                }
            }
            bVar23.a();
        }
        for (b bVar25 : arrayList26) {
            y0.b bVar26 = bVar25.f908a;
            m mVar2 = bVar26.c;
            if (zContainsValue) {
                if (a0.N(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(mVar2);
                    str5 = " as Animations cannot run alongside Transitions.";
                    sb.append(str5);
                    Log.v(str, sb.toString());
                }
                bVar25.a();
            } else if (z9) {
                if (a0.N(2)) {
                    sb = new StringBuilder();
                    sb.append("Ignoring Animation set on ");
                    sb.append(mVar2);
                    str5 = " as Animations cannot run alongside Animators.";
                    sb.append(str5);
                    Log.v(str, sb.toString());
                }
                bVar25.a();
            } else {
                View view14 = mVar2.J;
                t.a aVarC2 = bVar25.c(context);
                Objects.requireNonNull(aVarC2);
                Animation animation = aVarC2.f1084a;
                Objects.requireNonNull(animation);
                if (bVar26.f1111a != 1) {
                    view14.startAnimation(animation);
                    bVar25.a();
                } else {
                    viewGroup3.startViewTransition(view14);
                    t.b bVar27 = new t.b(animation, viewGroup3, view14);
                    bVar27.setAnimationListener(new f(this, viewGroup3, view14, bVar25));
                    view14.startAnimation(bVar27);
                }
                bVar25.f909b.b(new g(this, view14, viewGroup3, bVar25));
            }
        }
        for (y0.b bVar28 : arrayList2) {
            androidx.activity.result.a.a(bVar28.f1111a, bVar28.c.J);
        }
        arrayList2.clear();
    }

    public void j(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        if (!arrayList.contains(view)) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            if (view.getTransitionName() != null) {
                arrayList.add(view);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt.getVisibility() == 0) {
                j(arrayList, childAt);
            }
        }
    }

    public void k(Map<String, View> map, View view) {
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            map.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    k(map, childAt);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l(n.a<String, View> aVar, Collection<String> collection) {
        Iterator it = ((f.b) aVar.entrySet()).iterator();
        while (true) {
            f.d dVar = (f.d) it;
            if (!dVar.hasNext()) {
                return;
            }
            dVar.next();
            View view = (View) dVar.getValue();
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            if (!collection.contains(view.getTransitionName())) {
                dVar.remove();
            }
        }
    }
}
