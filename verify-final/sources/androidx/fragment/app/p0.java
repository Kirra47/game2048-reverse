package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.fragment.app.i0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f1053a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r0 f1054b = new q0();
    public static final r0 c;

    public interface a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public m f1055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1056b;
        public androidx.fragment.app.a c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public m f1057d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1058e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f1059f;
    }

    static {
        r0 r0Var;
        try {
            r0Var = (r0) t0.d.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            r0Var = null;
        }
        c = r0Var;
    }

    public static void a(ArrayList<View> arrayList, n.a<String, View> aVar, Collection<String> collection) {
        for (int i3 = aVar.f3468h - 1; i3 >= 0; i3--) {
            View viewL = aVar.l(i3);
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            if (collection.contains(viewL.getTransitionName())) {
                arrayList.add(viewL);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(androidx.fragment.app.a aVar, i0.a aVar2, SparseArray<b> sparseArray, boolean z4, boolean z5) {
        int i3;
        boolean z6;
        boolean z7;
        boolean z8;
        View view;
        m mVar = aVar2.f967b;
        if (mVar == null || (i3 = mVar.B) == 0) {
            return;
        }
        int i5 = z4 ? f1053a[aVar2.f966a] : aVar2.f966a;
        boolean z9 = true;
        boolean z10 = false;
        if (i5 == 1) {
            z6 = (z5 || mVar.f1003p || mVar.D) ? false : true;
            z10 = z6;
            z7 = z9;
            z9 = false;
            z8 = false;
        } else if (i5 == 3) {
            boolean z11 = mVar.f1003p;
            boolean z12 = z5 ? !(!z11 || mVar.D) : !(z11 || (view = mVar.J) == null || view.getVisibility() != 0 || mVar.O < 0.0f);
            z8 = z12;
            z7 = false;
        } else if (i5 != 4) {
            if (i5 != 5) {
                if (i5 != 6) {
                    if (i5 != 7) {
                        z6 = false;
                        z9 = false;
                    }
                    if (z5) {
                    }
                }
                boolean z112 = mVar.f1003p;
                if (z5) {
                }
                z8 = z12;
                z7 = false;
            } else if (!z5) {
                z6 = mVar.D;
            } else if (!mVar.N || mVar.D || !mVar.f1003p) {
            }
            z10 = z6;
            z7 = z9;
            z9 = false;
            z8 = false;
        } else {
            if (!z5 ? !mVar.f1003p || mVar.D : !mVar.N || !mVar.f1003p || !mVar.D) {
            }
            z8 = z12;
            z7 = false;
        }
        b bVar = sparseArray.get(i3);
        if (z10) {
            if (bVar == null) {
                b bVar2 = new b();
                sparseArray.put(i3, bVar2);
                bVar = bVar2;
            }
            bVar.f1055a = mVar;
            bVar.f1056b = z4;
            bVar.c = aVar;
        }
        if (!z5 && z7) {
            if (bVar != null && bVar.f1057d == mVar) {
                bVar.f1057d = null;
            }
            if (!aVar.o) {
                a0 a0Var = aVar.f858p;
                a0Var.c.q(a0Var.h(mVar));
                a0Var.T(mVar, a0Var.f872p);
            }
        }
        if (z8 && (bVar == null || bVar.f1057d == null)) {
            if (bVar == null) {
                b bVar3 = new b();
                sparseArray.put(i3, bVar3);
                bVar = bVar3;
            }
            bVar.f1057d = mVar;
            bVar.f1058e = z4;
            bVar.f1059f = aVar;
        }
        if (z5 || !z9 || bVar == null || bVar.f1055a != mVar) {
            return;
        }
        bVar.f1055a = null;
    }

    public static void c(m mVar, m mVar2, boolean z4, n.a<String, View> aVar, boolean z5) {
        if (z4) {
            mVar2.n();
        } else {
            mVar.n();
        }
    }

    public static boolean d(r0 r0Var, List<Object> list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!r0Var.e(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public static n.a<String, View> e(r0 r0Var, n.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        m mVar = bVar.f1055a;
        View view = mVar.J;
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        n.a<String, View> aVar2 = new n.a<>();
        r0Var.i(aVar2, view);
        androidx.fragment.app.a aVar3 = bVar.c;
        if (bVar.f1056b) {
            mVar.q();
            arrayList = aVar3.f964m;
        } else {
            mVar.n();
            arrayList = aVar3.f965n;
        }
        if (arrayList != null) {
            n.f.k(aVar2, arrayList);
            n.f.k(aVar2, aVar.values());
        }
        m(aVar, aVar2);
        return aVar2;
    }

    public static n.a<String, View> f(r0 r0Var, n.a<String, String> aVar, Object obj, b bVar) {
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        m mVar = bVar.f1057d;
        n.a<String, View> aVar2 = new n.a<>();
        r0Var.i(aVar2, mVar.X());
        androidx.fragment.app.a aVar3 = bVar.f1059f;
        if (bVar.f1058e) {
            mVar.n();
            arrayList = aVar3.f965n;
        } else {
            mVar.q();
            arrayList = aVar3.f964m;
        }
        if (arrayList != null) {
            n.f.k(aVar2, arrayList);
        }
        n.f.k(aVar, aVar2.keySet());
        return aVar2;
    }

    public static r0 g(m mVar, m mVar2) {
        ArrayList arrayList = new ArrayList();
        if (mVar != null) {
            mVar.p();
            Object objY = mVar.y();
            if (objY != null) {
                arrayList.add(objY);
            }
            Object objA = mVar.A();
            if (objA != null) {
                arrayList.add(objA);
            }
        }
        if (mVar2 != null) {
            mVar2.m();
            Object objW = mVar2.w();
            if (objW != null) {
                arrayList.add(objW);
            }
            mVar2.z();
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        r0 r0Var = f1054b;
        if (d(r0Var, arrayList)) {
            return r0Var;
        }
        r0 r0Var2 = c;
        if (r0Var2 == null || !d(r0Var2, arrayList)) {
            throw new IllegalArgumentException("Invalid Transition types");
        }
        return r0Var2;
    }

    public static ArrayList<View> h(r0 r0Var, Object obj, m mVar, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = mVar.J;
        if (view2 != null) {
            r0Var.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        r0Var.b(obj, arrayList2);
        return arrayList2;
    }

    public static Object i(r0 r0Var, m mVar, boolean z4) {
        Object objW = null;
        if (mVar == null) {
            return null;
        }
        if (z4) {
            objW = mVar.w();
        } else {
            mVar.m();
        }
        return r0Var.g(objW);
    }

    public static Object j(r0 r0Var, m mVar, boolean z4) {
        Object objY = null;
        if (mVar == null) {
            return null;
        }
        if (z4) {
            objY = mVar.y();
        } else {
            mVar.p();
        }
        return r0Var.g(objY);
    }

    public static View k(n.a<String, View> aVar, b bVar, Object obj, boolean z4) {
        ArrayList<String> arrayList;
        androidx.fragment.app.a aVar2 = bVar.c;
        if (obj == null || aVar == null || (arrayList = aVar2.f964m) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get((z4 ? aVar2.f964m : aVar2.f965n).get(0));
    }

    public static Object l(r0 r0Var, m mVar, m mVar2, boolean z4) {
        Object objA;
        if (z4) {
            objA = mVar2.A();
        } else {
            mVar.z();
            objA = null;
        }
        return r0Var.y(r0Var.g(objA));
    }

    public static void m(n.a<String, String> aVar, n.a<String, View> aVar2) {
        int i3 = aVar.f3468h;
        while (true) {
            i3--;
            if (i3 < 0) {
                return;
            }
            if (!aVar2.containsKey(aVar.l(i3))) {
                aVar.j(i3);
            }
        }
    }

    public static void n(r0 r0Var, Object obj, Object obj2, n.a<String, View> aVar, boolean z4, androidx.fragment.app.a aVar2) {
        ArrayList<String> arrayList = aVar2.f964m;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = aVar.get((z4 ? aVar2.f965n : aVar2.f964m).get(0));
        r0Var.t(obj, view);
        if (obj2 != null) {
            r0Var.t(obj2, view);
        }
    }

    public static void o(ArrayList<View> arrayList, int i3) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void p(Context context, androidx.activity.result.d dVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i3, int i5, boolean z4, a aVar) {
        int i6;
        SparseArray sparseArray;
        int i7;
        int i8;
        ViewGroup viewGroup;
        int i9;
        int i10;
        m mVar;
        m mVar2;
        ArrayList<View> arrayList3;
        ArrayList<View> arrayList4;
        Object obj;
        Object obj2;
        m mVar3;
        ArrayList<View> arrayListH;
        Object objM;
        Object objL;
        n.a aVar2;
        Object obj3;
        Object obj4;
        n.a aVar3;
        boolean z5;
        m mVar4;
        m mVar5;
        Rect rect;
        ArrayList<View> arrayList5;
        m mVar6;
        n.a aVar4;
        Object obj5;
        Object objM2;
        Object objL2;
        Object obj6;
        View view;
        Rect rect2;
        ArrayList<String> arrayList6;
        ArrayList<String> arrayList7;
        ArrayList<androidx.fragment.app.a> arrayList8 = arrayList;
        ArrayList<Boolean> arrayList9 = arrayList2;
        int i11 = i5;
        boolean z6 = z4;
        SparseArray sparseArray2 = new SparseArray();
        int i12 = i3;
        while (true) {
            i6 = 0;
            if (i12 >= i11) {
                break;
            }
            androidx.fragment.app.a aVar5 = arrayList8.get(i12);
            if (!arrayList9.get(i12).booleanValue()) {
                int size = aVar5.f955a.size();
                for (int i13 = 0; i13 < size; i13++) {
                    b(aVar5, aVar5.f955a.get(i13), sparseArray2, false, z6);
                }
            } else if (aVar5.f858p.f874r.q()) {
                for (int size2 = aVar5.f955a.size() - 1; size2 >= 0; size2--) {
                    b(aVar5, aVar5.f955a.get(size2), sparseArray2, true, z6);
                }
            }
            i12++;
        }
        if (sparseArray2.size() != 0) {
            View view2 = new View(context);
            int size3 = sparseArray2.size();
            int i14 = 0;
            while (i14 < size3) {
                int iKeyAt = sparseArray2.keyAt(i14);
                n.a aVar6 = new n.a();
                int i15 = i11 - 1;
                while (i15 >= i3) {
                    androidx.fragment.app.a aVar7 = arrayList8.get(i15);
                    if (aVar7.i(iKeyAt)) {
                        boolean zBooleanValue = arrayList9.get(i15).booleanValue();
                        ArrayList<String> arrayList10 = aVar7.f964m;
                        if (arrayList10 != null) {
                            int size4 = arrayList10.size();
                            if (zBooleanValue) {
                                arrayList6 = aVar7.f964m;
                                arrayList7 = aVar7.f965n;
                            } else {
                                ArrayList<String> arrayList11 = aVar7.f964m;
                                arrayList6 = aVar7.f965n;
                                arrayList7 = arrayList11;
                            }
                            while (i6 < size4) {
                                String str = arrayList7.get(i6);
                                String str2 = arrayList6.get(i6);
                                String str3 = (String) aVar6.remove(str2);
                                if (str3 != null) {
                                    aVar6.put(str, str3);
                                } else {
                                    aVar6.put(str, str2);
                                }
                                i6++;
                            }
                        }
                    }
                    i15--;
                    arrayList8 = arrayList;
                    arrayList9 = arrayList2;
                    i6 = 0;
                }
                b bVar = (b) sparseArray2.valueAt(i14);
                if (!dVar.q() || (viewGroup = (ViewGroup) dVar.n(iKeyAt)) == null) {
                    sparseArray = sparseArray2;
                    i7 = i14;
                    i8 = size3;
                } else {
                    if (z6) {
                        m mVar7 = bVar.f1055a;
                        m mVar8 = bVar.f1057d;
                        r0 r0VarG = g(mVar8, mVar7);
                        if (r0VarG == null) {
                            sparseArray = sparseArray2;
                            i9 = i14;
                            i10 = size3;
                        } else {
                            boolean z7 = bVar.f1056b;
                            boolean z8 = bVar.f1058e;
                            ArrayList<View> arrayList12 = new ArrayList<>();
                            ArrayList<View> arrayList13 = new ArrayList<>();
                            Object objI = i(r0VarG, mVar7, z7);
                            Object objJ = j(r0VarG, mVar8, z8);
                            m mVar9 = bVar.f1055a;
                            sparseArray = sparseArray2;
                            m mVar10 = bVar.f1057d;
                            if (mVar9 != null) {
                                i9 = i14;
                                mVar9.X().setVisibility(0);
                            } else {
                                i9 = i14;
                            }
                            if (mVar9 == null || mVar10 == null) {
                                arrayList5 = arrayList12;
                                mVar6 = mVar7;
                                aVar4 = aVar6;
                                i10 = size3;
                            } else {
                                boolean z9 = bVar.f1056b;
                                if (aVar6.isEmpty()) {
                                    i10 = size3;
                                    objL2 = null;
                                } else {
                                    objL2 = l(r0VarG, mVar9, mVar10, z9);
                                    i10 = size3;
                                }
                                n.a<String, View> aVarF = f(r0VarG, aVar6, objL2, bVar);
                                mVar6 = mVar7;
                                n.a<String, View> aVarE = e(r0VarG, aVar6, objL2, bVar);
                                if (aVar6.isEmpty()) {
                                    if (aVarF != null) {
                                        aVarF.clear();
                                    }
                                    if (aVarE != null) {
                                        aVarE.clear();
                                    }
                                    obj6 = null;
                                } else {
                                    a(arrayList13, aVarF, aVar6.keySet());
                                    a(arrayList12, aVarE, aVar6.values());
                                    obj6 = objL2;
                                }
                                if (objI == null && objJ == null && obj6 == null) {
                                    arrayList5 = arrayList12;
                                    aVar4 = aVar6;
                                } else {
                                    aVar4 = aVar6;
                                    c(mVar9, mVar10, z9, aVarF, true);
                                    if (obj6 != null) {
                                        arrayList12.add(view2);
                                        r0VarG.w(obj6, view2, arrayList13);
                                        arrayList5 = arrayList12;
                                        n(r0VarG, obj6, objJ, aVarF, bVar.f1058e, bVar.f1059f);
                                        Rect rect3 = new Rect();
                                        View viewK = k(aVarE, bVar, objI, z9);
                                        if (viewK != null) {
                                            r0VarG.s(objI, rect3);
                                        }
                                        view = viewK;
                                        rect2 = rect3;
                                    } else {
                                        arrayList5 = arrayList12;
                                        view = null;
                                        rect2 = null;
                                    }
                                    g0.n.a(viewGroup, new n0(mVar9, mVar10, z9, aVarE, view, r0VarG, rect2));
                                    obj5 = obj6;
                                    if (objI == null || obj5 != null || objJ != null) {
                                        ArrayList<View> arrayListH2 = h(r0VarG, objJ, mVar8, arrayList13, view2);
                                        ArrayList<View> arrayList14 = arrayList5;
                                        ArrayList<View> arrayListH3 = h(r0VarG, objI, mVar6, arrayList14, view2);
                                        o(arrayListH3, 4);
                                        objM2 = r0VarG.m(objJ, objI, obj5);
                                        if (mVar8 != null && arrayListH2 != null && (arrayListH2.size() > 0 || arrayList13.size() > 0)) {
                                            c0.a aVar8 = new c0.a();
                                            a0.d dVar2 = (a0.d) aVar;
                                            dVar2.b(mVar8, aVar8);
                                            r0VarG.u(mVar8, objM2, aVar8, new j0(dVar2, mVar8, aVar8));
                                        }
                                        if (objM2 == null) {
                                            if (mVar8 != null && objJ != null && mVar8.f1003p && mVar8.D && mVar8.N) {
                                                mVar8.d0(true);
                                                r0VarG.q(objJ, mVar8.J, arrayListH2);
                                                g0.n.a(mVar8.I, new k0(arrayListH2));
                                            }
                                            ArrayList<String> arrayListN = r0VarG.n(arrayList14);
                                            r0VarG.r(objM2, objI, arrayListH3, objJ, arrayListH2, obj5, arrayList14);
                                            r0VarG.c(viewGroup, objM2);
                                            r0VarG.v(viewGroup, arrayList13, arrayList14, arrayListN, aVar4);
                                            o(arrayListH3, 0);
                                            r0VarG.x(obj5, arrayList13, arrayList14);
                                        }
                                    }
                                }
                            }
                            obj5 = null;
                            if (objI == null) {
                                ArrayList<View> arrayListH22 = h(r0VarG, objJ, mVar8, arrayList13, view2);
                                ArrayList<View> arrayList142 = arrayList5;
                                ArrayList<View> arrayListH32 = h(r0VarG, objI, mVar6, arrayList142, view2);
                                o(arrayListH32, 4);
                                objM2 = r0VarG.m(objJ, objI, obj5);
                                if (mVar8 != null) {
                                    c0.a aVar82 = new c0.a();
                                    a0.d dVar22 = (a0.d) aVar;
                                    dVar22.b(mVar8, aVar82);
                                    r0VarG.u(mVar8, objM2, aVar82, new j0(dVar22, mVar8, aVar82));
                                }
                                if (objM2 == null) {
                                }
                            }
                        }
                    } else {
                        sparseArray = sparseArray2;
                        n.a aVar9 = aVar6;
                        i9 = i14;
                        i10 = size3;
                        m mVar11 = bVar.f1055a;
                        m mVar12 = bVar.f1057d;
                        r0 r0VarG2 = g(mVar12, mVar11);
                        if (r0VarG2 != null) {
                            boolean z10 = bVar.f1056b;
                            boolean z11 = bVar.f1058e;
                            Object objI2 = i(r0VarG2, mVar11, z10);
                            Object objJ2 = j(r0VarG2, mVar12, z11);
                            ArrayList<View> arrayList15 = new ArrayList<>();
                            ArrayList<View> arrayList16 = new ArrayList<>();
                            m mVar13 = bVar.f1055a;
                            m mVar14 = bVar.f1057d;
                            if (mVar13 == null || mVar14 == null) {
                                mVar = mVar11;
                                mVar2 = mVar12;
                            } else {
                                boolean z12 = bVar.f1056b;
                                if (aVar9.isEmpty()) {
                                    aVar2 = aVar9;
                                    objL = null;
                                } else {
                                    objL = l(r0VarG2, mVar13, mVar14, z12);
                                    aVar2 = aVar9;
                                }
                                n.a<String, View> aVarF2 = f(r0VarG2, aVar2, objL, bVar);
                                if (aVar2.isEmpty()) {
                                    obj3 = null;
                                } else {
                                    arrayList15.addAll(aVarF2.values());
                                    obj3 = objL;
                                }
                                if (objI2 == null && objJ2 == null && obj3 == null) {
                                    mVar = mVar11;
                                    mVar2 = mVar12;
                                    aVar9 = aVar2;
                                } else {
                                    mVar = mVar11;
                                    c(mVar13, mVar14, z12, aVarF2, true);
                                    if (obj3 != null) {
                                        rect = new Rect();
                                        r0VarG2.w(obj3, view2, arrayList15);
                                        obj4 = obj3;
                                        aVar3 = aVar2;
                                        z5 = z12;
                                        mVar4 = mVar14;
                                        mVar5 = mVar13;
                                        arrayList4 = arrayList16;
                                        n(r0VarG2, obj4, objJ2, aVarF2, bVar.f1058e, bVar.f1059f);
                                        if (objI2 != null) {
                                            r0VarG2.s(objI2, rect);
                                        }
                                    } else {
                                        obj4 = obj3;
                                        aVar3 = aVar2;
                                        z5 = z12;
                                        mVar4 = mVar14;
                                        mVar5 = mVar13;
                                        arrayList4 = arrayList16;
                                        rect = null;
                                    }
                                    aVar9 = aVar3;
                                    arrayList3 = arrayList15;
                                    i7 = i9;
                                    mVar2 = mVar12;
                                    obj2 = objJ2;
                                    i8 = i10;
                                    g0.n.a(viewGroup, new o0(r0VarG2, aVar3, obj4, bVar, arrayList4, view2, mVar5, mVar4, z5, arrayList3, objI2, rect));
                                    obj = obj4;
                                    if (objI2 == null || obj != null || obj2 != null) {
                                        ArrayList<View> arrayList17 = arrayList3;
                                        mVar3 = mVar2;
                                        arrayListH = h(r0VarG2, obj2, mVar3, arrayList17, view2);
                                        if (arrayListH != null || arrayListH.isEmpty()) {
                                            obj2 = null;
                                        }
                                        r0VarG2.a(objI2, view2);
                                        objM = r0VarG2.m(obj2, objI2, obj);
                                        if (mVar3 != null && arrayListH != null && (arrayListH.size() > 0 || arrayList17.size() > 0)) {
                                            c0.a aVar10 = new c0.a();
                                            a0.d dVar3 = (a0.d) aVar;
                                            dVar3.b(mVar3, aVar10);
                                            r0VarG2.u(mVar3, objM, aVar10, new l0(dVar3, mVar3, aVar10));
                                        }
                                        if (objM == null) {
                                            ArrayList<View> arrayList18 = new ArrayList<>();
                                            r0VarG2.r(objM, objI2, arrayList18, obj2, arrayListH, obj, arrayList4);
                                            g0.n.a(viewGroup, new m0(objI2, r0VarG2, view2, mVar, arrayList4, arrayList18, arrayListH, obj2));
                                            ArrayList<View> arrayList19 = arrayList4;
                                            n.a aVar11 = aVar9;
                                            g0.n.a(viewGroup, new s0(r0VarG2, arrayList19, aVar11));
                                            r0VarG2.c(viewGroup, objM);
                                            g0.n.a(viewGroup, new t0(r0VarG2, arrayList19, aVar11));
                                        }
                                    }
                                }
                            }
                            arrayList4 = arrayList16;
                            arrayList3 = arrayList15;
                            obj2 = objJ2;
                            i7 = i9;
                            i8 = i10;
                            obj = null;
                            if (objI2 == null) {
                                ArrayList<View> arrayList172 = arrayList3;
                                mVar3 = mVar2;
                                arrayListH = h(r0VarG2, obj2, mVar3, arrayList172, view2);
                                if (arrayListH != null) {
                                    obj2 = null;
                                    r0VarG2.a(objI2, view2);
                                    objM = r0VarG2.m(obj2, objI2, obj);
                                    if (mVar3 != null) {
                                        c0.a aVar102 = new c0.a();
                                        a0.d dVar32 = (a0.d) aVar;
                                        dVar32.b(mVar3, aVar102);
                                        r0VarG2.u(mVar3, objM, aVar102, new l0(dVar32, mVar3, aVar102));
                                    }
                                    if (objM == null) {
                                    }
                                }
                            }
                        }
                    }
                    i7 = i9;
                    i8 = i10;
                }
                i14 = i7 + 1;
                arrayList8 = arrayList;
                arrayList9 = arrayList2;
                i11 = i5;
                z6 = z4;
                size3 = i8;
                sparseArray2 = sparseArray;
                i6 = 0;
            }
        }
    }
}
