package t0;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import t0.g;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static g f3907a = new t0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ThreadLocal<WeakReference<n.a<ViewGroup, ArrayList<g>>>> f3908b = new ThreadLocal<>();
    public static ArrayList<ViewGroup> c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public g f3909f;
        public ViewGroup g;

        /* JADX INFO: renamed from: t0.k$a$a, reason: collision with other inner class name */
        public class C0083a extends j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n.a f3910a;

            public C0083a(n.a aVar) {
                this.f3910a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // t0.g.d
            public void b(g gVar) {
                ((ArrayList) this.f3910a.get(a.this.g)).remove(gVar);
                gVar.v(this);
            }
        }

        public a(g gVar, ViewGroup viewGroup) {
            this.f3909f = gVar;
            this.g = viewGroup;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:103:0x022a  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x0256  */
        /* JADX WARN: Removed duplicated region for block: B:144:0x0204 A[EDGE_INSN: B:144:0x0204->B:93:0x0204 BREAK  A[LOOP:1: B:19:0x009e->B:92:0x01fa], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0209  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onPreDraw() {
            ArrayList arrayList;
            g gVar;
            p.c cVar;
            n.a aVar;
            n.a aVar2;
            int i3;
            int[] iArr;
            int i5;
            int i6;
            int i7;
            g.b orDefault;
            p.c cVar2;
            n nVar;
            View view;
            View view2;
            p.c cVar3;
            this.g.getViewTreeObserver().removeOnPreDrawListener(this);
            this.g.removeOnAttachStateChangeListener(this);
            int i8 = 1;
            if (!k.c.remove(this.g)) {
                return true;
            }
            n.a<ViewGroup, ArrayList<g>> aVarA = k.a();
            ArrayList<g> arrayList2 = aVarA.get(this.g);
            boolean z4 = false;
            if (arrayList2 != null) {
                arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
                arrayList2.add(this.f3909f);
                this.f3909f.a(new C0083a(aVarA));
                this.f3909f.h(this.g, false);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((g) it.next()).x(this.g);
                    }
                }
                gVar = this.f3909f;
                ViewGroup viewGroup = this.g;
                Objects.requireNonNull(gVar);
                gVar.f3892p = new ArrayList<>();
                gVar.f3893q = new ArrayList<>();
                cVar = gVar.l;
                p.c cVar4 = gVar.f3890m;
                aVar = new n.a((n.a) cVar.f3530a);
                aVar2 = new n.a((n.a) cVar4.f3530a);
                i3 = 0;
                while (true) {
                    iArr = gVar.o;
                    if (i3 < iArr.length) {
                        break;
                    }
                    int i9 = iArr[i3];
                    if (i9 == i8) {
                        cVar2 = cVar;
                        int i10 = aVar.f3454h;
                        while (true) {
                            i10--;
                            if (i10 >= 0) {
                                View view3 = (View) aVar.h(i10);
                                if (view3 != null && gVar.s(view3) && (nVar = (n) aVar2.remove(view3)) != null && gVar.s(nVar.f3917b)) {
                                    gVar.f3892p.add((n) aVar.j(i10));
                                    gVar.f3893q.add(nVar);
                                }
                            }
                        }
                    } else if (i9 == 2) {
                        cVar2 = cVar;
                        n.a aVar3 = (n.a) cVar2.f3532d;
                        n.a aVar4 = (n.a) cVar4.f3532d;
                        int i11 = aVar3.f3454h;
                        for (int i12 = 0; i12 < i11; i12++) {
                            View view4 = (View) aVar3.l(i12);
                            if (view4 != null && gVar.s(view4) && (view = (View) aVar4.get(aVar3.h(i12))) != null && gVar.s(view)) {
                                n nVar2 = (n) aVar.getOrDefault(view4, null);
                                n nVar3 = (n) aVar2.getOrDefault(view, null);
                                if (nVar2 != null && nVar3 != null) {
                                    gVar.f3892p.add(nVar2);
                                    gVar.f3893q.add(nVar3);
                                    aVar.remove(view4);
                                    aVar2.remove(view);
                                }
                            }
                        }
                    } else if (i9 != 3) {
                        if (i9 == 4) {
                            n.d dVar = (n.d) cVar.c;
                            n.d dVar2 = (n.d) cVar4.c;
                            int iH = dVar.h();
                            int i13 = 0;
                            while (i13 < iH) {
                                View view5 = (View) dVar.i(i13);
                                if (view5 == null || !gVar.s(view5)) {
                                    cVar3 = cVar;
                                } else {
                                    if (dVar.f3430f) {
                                        dVar.d();
                                    }
                                    cVar3 = cVar;
                                    View view6 = (View) dVar2.e(dVar.g[i13]);
                                    if (view6 != null && gVar.s(view6)) {
                                        n nVar4 = (n) aVar.getOrDefault(view5, z4);
                                        n nVar5 = (n) aVar2.getOrDefault(view6, z4);
                                        if (nVar4 != null && nVar5 != null) {
                                            gVar.f3892p.add(nVar4);
                                            gVar.f3893q.add(nVar5);
                                            aVar.remove(view5);
                                            aVar2.remove(view6);
                                        }
                                    }
                                }
                                i13++;
                                cVar = cVar3;
                                z4 = false;
                            }
                        }
                        cVar2 = cVar;
                    } else {
                        cVar2 = cVar;
                        SparseArray sparseArray = (SparseArray) cVar2.f3531b;
                        SparseArray sparseArray2 = (SparseArray) cVar4.f3531b;
                        int size = sparseArray.size();
                        for (int i14 = 0; i14 < size; i14++) {
                            View view7 = (View) sparseArray.valueAt(i14);
                            if (view7 != null && gVar.s(view7) && (view2 = (View) sparseArray2.get(sparseArray.keyAt(i14))) != null && gVar.s(view2)) {
                                n nVar6 = (n) aVar.getOrDefault(view7, null);
                                n nVar7 = (n) aVar2.getOrDefault(view2, null);
                                if (nVar6 != null && nVar7 != null) {
                                    gVar.f3892p.add(nVar6);
                                    gVar.f3893q.add(nVar7);
                                    aVar.remove(view7);
                                    aVar2.remove(view2);
                                }
                            }
                        }
                    }
                    i3++;
                    cVar = cVar2;
                    i8 = 1;
                    z4 = false;
                }
                for (i5 = 0; i5 < aVar.f3454h; i5++) {
                    n nVar8 = (n) aVar.l(i5);
                    if (gVar.s(nVar8.f3917b)) {
                        gVar.f3892p.add(nVar8);
                        gVar.f3893q.add(null);
                    }
                }
                for (i6 = 0; i6 < aVar2.f3454h; i6++) {
                    n nVar9 = (n) aVar2.l(i6);
                    if (gVar.s(nVar9.f3917b)) {
                        gVar.f3893q.add(nVar9);
                        gVar.f3892p.add(null);
                    }
                }
                n.a<Animator, g.b> aVarO = g.o();
                int i15 = aVarO.f3454h;
                v2.e eVar = p.f3919a;
                WindowId windowId = viewGroup.getWindowId();
                for (i7 = i15 - 1; i7 >= 0; i7--) {
                    Animator animatorH = aVarO.h(i7);
                    if (animatorH != null && (orDefault = aVarO.getOrDefault(animatorH, null)) != null && orDefault.f3900a != null) {
                        y yVar = orDefault.f3902d;
                        if ((yVar instanceof x) && ((x) yVar).f3934a.equals(windowId)) {
                            n nVar10 = orDefault.c;
                            View view8 = orDefault.f3900a;
                            n nVarQ = gVar.q(view8, true);
                            n nVarN = gVar.n(view8, true);
                            if (nVarQ == null && nVarN == null) {
                                nVarN = (n) ((n.a) gVar.f3890m.f3530a).get(view8);
                            }
                            if (!(nVarQ == null && nVarN == null) && orDefault.f3903e.r(nVar10, nVarN)) {
                                if (animatorH.isRunning() || animatorH.isStarted()) {
                                    animatorH.cancel();
                                } else {
                                    aVarO.remove(animatorH);
                                }
                            }
                        }
                    }
                }
                gVar.l(viewGroup, gVar.l, gVar.f3890m, gVar.f3892p, gVar.f3893q);
                gVar.y();
                return true;
            }
            arrayList2 = new ArrayList<>();
            aVarA.put(this.g, arrayList2);
            arrayList2.add(this.f3909f);
            this.f3909f.a(new C0083a(aVarA));
            this.f3909f.h(this.g, false);
            if (arrayList != null) {
            }
            gVar = this.f3909f;
            ViewGroup viewGroup2 = this.g;
            Objects.requireNonNull(gVar);
            gVar.f3892p = new ArrayList<>();
            gVar.f3893q = new ArrayList<>();
            cVar = gVar.l;
            p.c cVar42 = gVar.f3890m;
            aVar = new n.a((n.a) cVar.f3530a);
            aVar2 = new n.a((n.a) cVar42.f3530a);
            i3 = 0;
            while (true) {
                iArr = gVar.o;
                if (i3 < iArr.length) {
                }
                i3++;
                cVar = cVar2;
                i8 = 1;
                z4 = false;
            }
            while (i5 < aVar.f3454h) {
            }
            while (i6 < aVar2.f3454h) {
            }
            n.a<Animator, g.b> aVarO2 = g.o();
            int i152 = aVarO2.f3454h;
            v2.e eVar2 = p.f3919a;
            WindowId windowId2 = viewGroup2.getWindowId();
            while (i7 >= 0) {
            }
            gVar.l(viewGroup2, gVar.l, gVar.f3890m, gVar.f3892p, gVar.f3893q);
            gVar.y();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.g.getViewTreeObserver().removeOnPreDrawListener(this);
            this.g.removeOnAttachStateChangeListener(this);
            k.c.remove(this.g);
            ArrayList<g> arrayList = k.a().get(this.g);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<g> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().x(this.g);
                }
            }
            this.f3909f.i(true);
        }
    }

    public static n.a<ViewGroup, ArrayList<g>> a() {
        n.a<ViewGroup, ArrayList<g>> aVar;
        WeakReference<n.a<ViewGroup, ArrayList<g>>> weakReference = f3908b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        n.a<ViewGroup, ArrayList<g>> aVar2 = new n.a<>();
        f3908b.set(new WeakReference<>(aVar2));
        return aVar2;
    }
}
