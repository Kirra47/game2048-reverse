package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.fragment.app.m;
import com.magicalstory.game2048.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1107b = new ArrayList<>();
    public final ArrayList<b> c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1108d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1109e = false;

    public static class a extends b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final g0 f1110h;

        public a(int i3, int i5, g0 g0Var, c0.a aVar) {
            super(i3, i5, g0Var.c, aVar);
            this.f1110h = g0Var;
        }

        @Override // androidx.fragment.app.y0.b
        public void b() {
            super.b();
            this.f1110h.k();
        }

        @Override // androidx.fragment.app.y0.b
        public void d() {
            if (this.f1112b == 2) {
                m mVar = this.f1110h.c;
                View viewFindFocus = mVar.J.findFocus();
                if (viewFindFocus != null) {
                    mVar.f().o = viewFindFocus;
                    if (a0.N(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + mVar);
                    }
                }
                View viewX = this.c.X();
                if (viewX.getParent() == null) {
                    this.f1110h.b();
                    viewX.setAlpha(0.0f);
                }
                if (viewX.getAlpha() == 0.0f && viewX.getVisibility() == 0) {
                    viewX.setVisibility(4);
                }
                m.b bVar = mVar.M;
                viewX.setAlpha(bVar == null ? 1.0f : bVar.f1023n);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1112b;
        public final m c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<Runnable> f1113d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final HashSet<c0.a> f1114e = new HashSet<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1115f = false;
        public boolean g = false;

        public b(int i3, int i5, m mVar, c0.a aVar) {
            this.f1111a = i3;
            this.f1112b = i5;
            this.c = mVar;
            aVar.b(new z0(this));
        }

        public final void a() {
            if (this.f1115f) {
                return;
            }
            this.f1115f = true;
            if (this.f1114e.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(this.f1114e).iterator();
            while (it.hasNext()) {
                ((c0.a) it.next()).a();
            }
        }

        public void b() {
            if (this.g) {
                return;
            }
            if (a0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            Iterator<Runnable> it = this.f1113d.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        public final void c(int i3, int i5) {
            if (i5 == 0) {
                throw null;
            }
            int i6 = i5 - 1;
            if (i6 == 0) {
                if (this.f1111a != 1) {
                    if (a0.N(2)) {
                        StringBuilder sbL = androidx.activity.result.a.l("SpecialEffectsController: For fragment ");
                        sbL.append(this.c);
                        sbL.append(" mFinalState = ");
                        sbL.append(androidx.activity.result.a.n(this.f1111a));
                        sbL.append(" -> ");
                        sbL.append(androidx.activity.result.a.n(i3));
                        sbL.append(". ");
                        Log.v("FragmentManager", sbL.toString());
                    }
                    this.f1111a = i3;
                    return;
                }
                return;
            }
            if (i6 == 1) {
                if (this.f1111a == 1) {
                    if (a0.N(2)) {
                        StringBuilder sbL2 = androidx.activity.result.a.l("SpecialEffectsController: For fragment ");
                        sbL2.append(this.c);
                        sbL2.append(" mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = ");
                        sbL2.append(androidx.activity.result.a.m(this.f1112b));
                        sbL2.append(" to ADDING.");
                        Log.v("FragmentManager", sbL2.toString());
                    }
                    this.f1111a = 2;
                    this.f1112b = 2;
                    return;
                }
                return;
            }
            if (i6 != 2) {
                return;
            }
            if (a0.N(2)) {
                StringBuilder sbL3 = androidx.activity.result.a.l("SpecialEffectsController: For fragment ");
                sbL3.append(this.c);
                sbL3.append(" mFinalState = ");
                sbL3.append(androidx.activity.result.a.n(this.f1111a));
                sbL3.append(" -> REMOVED. mLifecycleImpact  = ");
                sbL3.append(androidx.activity.result.a.m(this.f1112b));
                sbL3.append(" to REMOVING.");
                Log.v("FragmentManager", sbL3.toString());
            }
            this.f1111a = 1;
            this.f1112b = 3;
        }

        public void d() {
        }

        public String toString() {
            StringBuilder sbA = p.g.a("Operation ", "{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append("} ");
            sbA.append("{");
            sbA.append("mFinalState = ");
            sbA.append(androidx.activity.result.a.n(this.f1111a));
            sbA.append("} ");
            sbA.append("{");
            sbA.append("mLifecycleImpact = ");
            sbA.append(androidx.activity.result.a.m(this.f1112b));
            sbA.append("} ");
            sbA.append("{");
            sbA.append("mFragment = ");
            sbA.append(this.c);
            sbA.append("}");
            return sbA.toString();
        }
    }

    public y0(ViewGroup viewGroup) {
        this.f1106a = viewGroup;
    }

    public static y0 f(ViewGroup viewGroup, a0 a0Var) {
        return g(viewGroup, a0Var.L());
    }

    public static y0 g(ViewGroup viewGroup, a1 a1Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof y0) {
            return (y0) tag;
        }
        Objects.requireNonNull((a0.f) a1Var);
        c cVar = new c(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, cVar);
        return cVar;
    }

    public final void a(int i3, int i5, g0 g0Var) {
        synchronized (this.f1107b) {
            c0.a aVar = new c0.a();
            b bVarD = d(g0Var.c);
            if (bVarD != null) {
                bVarD.c(i3, i5);
                return;
            }
            a aVar2 = new a(i3, i5, g0Var, aVar);
            this.f1107b.add(aVar2);
            aVar2.f1113d.add(new w0(this, aVar2));
            aVar2.f1113d.add(new x0(this, aVar2));
        }
    }

    public abstract void b(List<b> list, boolean z4);

    public void c() {
        if (this.f1109e) {
            return;
        }
        ViewGroup viewGroup = this.f1106a;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.f1108d = false;
            return;
        }
        synchronized (this.f1107b) {
            if (!this.f1107b.isEmpty()) {
                ArrayList<b> arrayList = new ArrayList(this.c);
                this.c.clear();
                for (b bVar : arrayList) {
                    if (a0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + bVar);
                    }
                    bVar.a();
                    if (!bVar.g) {
                        this.c.add(bVar);
                    }
                }
                i();
                ArrayList arrayList2 = new ArrayList(this.f1107b);
                this.f1107b.clear();
                this.c.addAll(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).d();
                }
                b(arrayList2, this.f1108d);
                this.f1108d = false;
            }
        }
    }

    public final b d(m mVar) {
        for (b bVar : this.f1107b) {
            if (bVar.c.equals(mVar) && !bVar.f1115f) {
                return bVar;
            }
        }
        return null;
    }

    public void e() {
        ViewGroup viewGroup = this.f1106a;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f1107b) {
            i();
            Iterator<b> it = this.f1107b.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            for (b bVar : new ArrayList(this.c)) {
                if (a0.N(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    sb.append(zIsAttachedToWindow ? "" : "Container " + this.f1106a + " is not attached to window. ");
                    sb.append("Cancelling running operation ");
                    sb.append(bVar);
                    Log.v("FragmentManager", sb.toString());
                }
                bVar.a();
            }
            for (b bVar2 : new ArrayList(this.f1107b)) {
                if (a0.N(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    sb2.append(zIsAttachedToWindow ? "" : "Container " + this.f1106a + " is not attached to window. ");
                    sb2.append("Cancelling pending operation ");
                    sb2.append(bVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                bVar2.a();
            }
        }
    }

    public void h() {
        synchronized (this.f1107b) {
            i();
            this.f1109e = false;
            int size = this.f1107b.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                b bVar = this.f1107b.get(size);
                int iC = androidx.activity.result.a.c(bVar.c.J);
                if (bVar.f1111a == 2 && iC != 2) {
                    Objects.requireNonNull(bVar.c);
                    this.f1109e = false;
                    break;
                }
            }
        }
    }

    public final void i() {
        for (b bVar : this.f1107b) {
            if (bVar.f1112b == 2) {
                bVar.c(androidx.activity.result.a.b(bVar.c.X().getVisibility()), 1);
            }
        }
    }
}
