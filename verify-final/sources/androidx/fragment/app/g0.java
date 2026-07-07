package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.m;
import androidx.fragment.app.y0;
import androidx.lifecycle.d;
import com.magicalstory.game2048.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f944b;
    public final m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f945d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f946e = -1;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ View f947f;

        public a(g0 g0Var, View view) {
            this.f947f = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f947f.removeOnAttachStateChangeListener(this);
            View view2 = this.f947f;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            view2.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public g0(z zVar, h0 h0Var, m mVar) {
        this.f943a = zVar;
        this.f944b = h0Var;
        this.c = mVar;
    }

    public g0(z zVar, h0 h0Var, m mVar, f0 f0Var) {
        this.f943a = zVar;
        this.f944b = h0Var;
        this.c = mVar;
        mVar.f997h = null;
        mVar.f998i = null;
        mVar.v = 0;
        mVar.f1006s = false;
        mVar.f1003p = false;
        m mVar2 = mVar.l;
        mVar.f1001m = mVar2 != null ? mVar2.f999j : null;
        mVar.l = null;
        Bundle bundle = f0Var.f940r;
        mVar.g = bundle == null ? new Bundle() : bundle;
    }

    public g0(z zVar, h0 h0Var, ClassLoader classLoader, w wVar, f0 f0Var) {
        this.f943a = zVar;
        this.f944b = h0Var;
        m mVarA = wVar.a(classLoader, f0Var.f931f);
        this.c = mVarA;
        Bundle bundle = f0Var.o;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        mVarA.b0(f0Var.o);
        mVarA.f999j = f0Var.g;
        mVarA.f1005r = f0Var.f932h;
        mVarA.t = true;
        mVarA.A = f0Var.f933i;
        mVarA.B = f0Var.f934j;
        mVarA.C = f0Var.f935k;
        mVarA.F = f0Var.l;
        mVarA.f1004q = f0Var.f936m;
        mVarA.E = f0Var.f937n;
        mVarA.D = f0Var.f938p;
        mVarA.Q = d.c.values()[f0Var.f939q];
        Bundle bundle2 = f0Var.f940r;
        mVarA.g = bundle2 == null ? new Bundle() : bundle2;
        if (a0.N(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + mVarA);
        }
    }

    public void a() {
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("moveto ACTIVITY_CREATED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        Bundle bundle = mVar.g;
        mVar.f1010y.U();
        mVar.f996f = 3;
        mVar.H = false;
        mVar.H = true;
        if (a0.N(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + mVar);
        }
        View view = mVar.J;
        if (view != null) {
            Bundle bundle2 = mVar.g;
            SparseArray<Parcelable> sparseArray = mVar.f997h;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                mVar.f997h = null;
            }
            if (mVar.J != null) {
                mVar.S.f1095h.a(mVar.f998i);
                mVar.f998i = null;
            }
            mVar.H = false;
            mVar.Q(bundle2);
            if (!mVar.H) {
                throw new b1(androidx.activity.result.a.h("Fragment ", mVar, " did not call through to super.onViewStateRestored()"));
            }
            if (mVar.J != null) {
                mVar.S.d(d.b.ON_CREATE);
            }
        }
        mVar.g = null;
        a0 a0Var = mVar.f1010y;
        a0Var.B = false;
        a0Var.C = false;
        a0Var.J.g = false;
        a0Var.w(4);
        z zVar = this.f943a;
        m mVar2 = this.c;
        zVar.a(mVar2, mVar2.g, false);
    }

    public void b() {
        View view;
        View view2;
        h0 h0Var = this.f944b;
        m mVar = this.c;
        Objects.requireNonNull(h0Var);
        ViewGroup viewGroup = mVar.I;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = ((ArrayList) h0Var.f951f).indexOf(mVar);
            int i3 = iIndexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= ((ArrayList) h0Var.f951f).size()) {
                            break;
                        }
                        m mVar2 = (m) ((ArrayList) h0Var.f951f).get(iIndexOf);
                        if (mVar2.I == viewGroup && (view = mVar2.J) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    m mVar3 = (m) ((ArrayList) h0Var.f951f).get(i3);
                    if (mVar3.I == viewGroup && (view2 = mVar3.J) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        m mVar4 = this.c;
        mVar4.I.addView(mVar4.J, iIndexOfChild);
    }

    public void c() {
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("moveto ATTACHED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        m mVar2 = mVar.l;
        g0 g0VarM = null;
        if (mVar2 != null) {
            g0 g0VarM2 = this.f944b.m(mVar2.f999j);
            if (g0VarM2 == null) {
                StringBuilder sbL2 = androidx.activity.result.a.l("Fragment ");
                sbL2.append(this.c);
                sbL2.append(" declared target fragment ");
                sbL2.append(this.c.l);
                sbL2.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sbL2.toString());
            }
            m mVar3 = this.c;
            mVar3.f1001m = mVar3.l.f999j;
            mVar3.l = null;
            g0VarM = g0VarM2;
        } else {
            String str = mVar.f1001m;
            if (str != null && (g0VarM = this.f944b.m(str)) == null) {
                StringBuilder sbL3 = androidx.activity.result.a.l("Fragment ");
                sbL3.append(this.c);
                sbL3.append(" declared target fragment ");
                sbL3.append(this.c.f1001m);
                sbL3.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sbL3.toString());
            }
        }
        if (g0VarM != null) {
            g0VarM.k();
        }
        m mVar4 = this.c;
        a0 a0Var = mVar4.f1008w;
        mVar4.f1009x = a0Var.f873q;
        mVar4.f1011z = a0Var.f875s;
        this.f943a.g(mVar4, false);
        m mVar5 = this.c;
        Iterator<m.d> it = mVar5.V.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        mVar5.V.clear();
        mVar5.f1010y.b(mVar5.f1009x, mVar5.d(), mVar5);
        mVar5.f996f = 0;
        mVar5.H = false;
        mVar5.F(mVar5.f1009x.g);
        if (!mVar5.H) {
            throw new b1(androidx.activity.result.a.h("Fragment ", mVar5, " did not call through to super.onAttach()"));
        }
        a0 a0Var2 = mVar5.f1008w;
        Iterator<e0> it2 = a0Var2.o.iterator();
        while (it2.hasNext()) {
            it2.next().g(a0Var2, mVar5);
        }
        a0 a0Var3 = mVar5.f1010y;
        a0Var3.B = false;
        a0Var3.C = false;
        a0Var3.J.g = false;
        a0Var3.w(0);
        this.f943a.b(this.c, false);
    }

    public int d() {
        int i3;
        m mVar = this.c;
        if (mVar.f1008w == null) {
            return mVar.f996f;
        }
        int iMin = this.f946e;
        int iOrdinal = mVar.Q.ordinal();
        int i5 = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        m mVar2 = this.c;
        if (mVar2.f1005r) {
            if (mVar2.f1006s) {
                iMin = Math.max(this.f946e, 2);
                View view = this.c.J;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f946e < 4 ? Math.min(iMin, mVar2.f996f) : Math.min(iMin, 1);
            }
        }
        if (!this.c.f1003p) {
            iMin = Math.min(iMin, 1);
        }
        m mVar3 = this.c;
        ViewGroup viewGroup = mVar3.I;
        y0.b bVar = null;
        if (viewGroup != null) {
            y0 y0VarG = y0.g(viewGroup, mVar3.s().L());
            Objects.requireNonNull(y0VarG);
            y0.b bVarD = y0VarG.d(this.c);
            if (bVarD != null) {
                i3 = bVarD.f1112b;
            } else {
                m mVar4 = this.c;
                Iterator<y0.b> it = y0VarG.c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    y0.b next = it.next();
                    if (next.c.equals(mVar4) && !next.f1115f) {
                        bVar = next;
                        break;
                    }
                }
                if (bVar != null) {
                    i3 = bVar.f1112b;
                }
            }
            i5 = i3;
        }
        if (i5 == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i5 == 3) {
            iMin = Math.max(iMin, 3);
        } else {
            m mVar5 = this.c;
            if (mVar5.f1004q) {
                iMin = mVar5.C() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        m mVar6 = this.c;
        if (mVar6.K && mVar6.f996f < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (a0.N(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.c);
        }
        return iMin;
    }

    public void e() {
        Parcelable parcelable;
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("moveto CREATED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        if (mVar.P) {
            Bundle bundle = mVar.g;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                mVar.f1010y.Z(parcelable);
                mVar.f1010y.m();
            }
            this.c.f996f = 1;
            return;
        }
        this.f943a.h(mVar, mVar.g, false);
        final m mVar2 = this.c;
        Bundle bundle2 = mVar2.g;
        mVar2.f1010y.U();
        mVar2.f996f = 1;
        mVar2.H = false;
        mVar2.R.a(new androidx.lifecycle.e() { // from class: androidx.fragment.app.Fragment$5
            @Override // androidx.lifecycle.e
            public void b(androidx.lifecycle.g gVar, d.b bVar) {
                View view;
                if (bVar != d.b.ON_STOP || (view = mVar2.J) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        mVar2.U.a(bundle2);
        mVar2.G(bundle2);
        mVar2.P = true;
        if (!mVar2.H) {
            throw new b1(androidx.activity.result.a.h("Fragment ", mVar2, " did not call through to super.onCreate()"));
        }
        mVar2.R.d(d.b.ON_CREATE);
        z zVar = this.f943a;
        m mVar3 = this.c;
        zVar.c(mVar3, mVar3.g, false);
    }

    public void f() {
        String resourceName;
        if (this.c.f1005r) {
            return;
        }
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("moveto CREATE_VIEW: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        LayoutInflater layoutInflaterL = mVar.L(mVar.g);
        ViewGroup viewGroup = null;
        m mVar2 = this.c;
        ViewGroup viewGroup2 = mVar2.I;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i3 = mVar2.B;
            if (i3 != 0) {
                if (i3 == -1) {
                    StringBuilder sbL2 = androidx.activity.result.a.l("Cannot create fragment ");
                    sbL2.append(this.c);
                    sbL2.append(" for a container view with no id");
                    throw new IllegalArgumentException(sbL2.toString());
                }
                viewGroup = (ViewGroup) mVar2.f1008w.f874r.n(i3);
                if (viewGroup == null) {
                    m mVar3 = this.c;
                    if (!mVar3.t) {
                        try {
                            resourceName = mVar3.x().getResourceName(this.c.B);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        StringBuilder sbL3 = androidx.activity.result.a.l("No view found for id 0x");
                        sbL3.append(Integer.toHexString(this.c.B));
                        sbL3.append(" (");
                        sbL3.append(resourceName);
                        sbL3.append(") for fragment ");
                        sbL3.append(this.c);
                        throw new IllegalArgumentException(sbL3.toString());
                    }
                }
            }
        }
        m mVar4 = this.c;
        mVar4.I = viewGroup;
        mVar4.R(layoutInflaterL, viewGroup, mVar4.g);
        View view = this.c.J;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            m mVar5 = this.c;
            mVar5.J.setTag(R.id.fragment_container_view_tag, mVar5);
            if (viewGroup != null) {
                b();
            }
            m mVar6 = this.c;
            if (mVar6.D) {
                mVar6.J.setVisibility(8);
            }
            View view2 = this.c.J;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            if (view2.isAttachedToWindow()) {
                this.c.J.requestApplyInsets();
            } else {
                View view3 = this.c.J;
                view3.addOnAttachStateChangeListener(new a(this, view3));
            }
            this.c.f1010y.w(2);
            z zVar = this.f943a;
            m mVar7 = this.c;
            zVar.m(mVar7, mVar7.J, mVar7.g, false);
            int visibility = this.c.J.getVisibility();
            this.c.f().f1023n = this.c.J.getAlpha();
            m mVar8 = this.c;
            if (mVar8.I != null && visibility == 0) {
                View viewFindFocus = mVar8.J.findFocus();
                if (viewFindFocus != null) {
                    this.c.f().o = viewFindFocus;
                    if (a0.N(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.c);
                    }
                }
                this.c.J.setAlpha(0.0f);
            }
        }
        this.c.f996f = 2;
    }

    public void g() {
        m mVarG;
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("movefrom CREATED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        boolean zIsChangingConfigurations = true;
        boolean z4 = mVar.f1004q && !mVar.C();
        if (!(z4 || ((d0) this.f944b.f952h).c(this.c))) {
            String str = this.c.f1001m;
            if (str != null && (mVarG = this.f944b.g(str)) != null && mVarG.F) {
                this.c.l = mVarG;
            }
            this.c.f996f = 0;
            return;
        }
        x<?> xVar = this.c.f1009x;
        if (xVar instanceof androidx.lifecycle.t) {
            zIsChangingConfigurations = ((d0) this.f944b.f952h).f926f;
        } else {
            Context context = xVar.g;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z4 || zIsChangingConfigurations) {
            d0 d0Var = (d0) this.f944b.f952h;
            m mVar2 = this.c;
            Objects.requireNonNull(d0Var);
            if (a0.N(3)) {
                Log.d("FragmentManager", "Clearing non-config state for " + mVar2);
            }
            d0 d0Var2 = d0Var.c.get(mVar2.f999j);
            if (d0Var2 != null) {
                d0Var2.a();
                d0Var.c.remove(mVar2.f999j);
            }
            androidx.lifecycle.s sVar = d0Var.f924d.get(mVar2.f999j);
            if (sVar != null) {
                sVar.a();
                d0Var.f924d.remove(mVar2.f999j);
            }
        }
        m mVar3 = this.c;
        mVar3.f1010y.o();
        mVar3.R.d(d.b.ON_DESTROY);
        mVar3.f996f = 0;
        mVar3.H = false;
        mVar3.P = false;
        mVar3.I();
        if (!mVar3.H) {
            throw new b1(androidx.activity.result.a.h("Fragment ", mVar3, " did not call through to super.onDestroy()"));
        }
        this.f943a.d(this.c, false);
        for (g0 g0Var : (ArrayList) this.f944b.i()) {
            if (g0Var != null) {
                m mVar4 = g0Var.c;
                if (this.c.f999j.equals(mVar4.f1001m)) {
                    mVar4.l = this.c;
                    mVar4.f1001m = null;
                }
            }
        }
        m mVar5 = this.c;
        String str2 = mVar5.f1001m;
        if (str2 != null) {
            mVar5.l = this.f944b.g(str2);
        }
        this.f944b.r(this);
    }

    public void h() {
        View view;
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("movefrom CREATE_VIEW: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        ViewGroup viewGroup = mVar.I;
        if (viewGroup != null && (view = mVar.J) != null) {
            viewGroup.removeView(view);
        }
        this.c.S();
        this.f943a.n(this.c, false);
        m mVar2 = this.c;
        mVar2.I = null;
        mVar2.J = null;
        mVar2.S = null;
        mVar2.T.h(null);
        this.c.f1006s = false;
    }

    public void i() {
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("movefrom ATTACHED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        mVar.f996f = -1;
        mVar.H = false;
        mVar.K();
        if (!mVar.H) {
            throw new b1(androidx.activity.result.a.h("Fragment ", mVar, " did not call through to super.onDetach()"));
        }
        a0 a0Var = mVar.f1010y;
        if (!a0Var.D) {
            a0Var.o();
            mVar.f1010y = new b0();
        }
        this.f943a.e(this.c, false);
        m mVar2 = this.c;
        mVar2.f996f = -1;
        mVar2.f1009x = null;
        mVar2.f1011z = null;
        mVar2.f1008w = null;
        if ((mVar2.f1004q && !mVar2.C()) || ((d0) this.f944b.f952h).c(this.c)) {
            if (a0.N(3)) {
                StringBuilder sbL2 = androidx.activity.result.a.l("initState called for fragment: ");
                sbL2.append(this.c);
                Log.d("FragmentManager", sbL2.toString());
            }
            m mVar3 = this.c;
            Objects.requireNonNull(mVar3);
            mVar3.R = new androidx.lifecycle.h(mVar3);
            mVar3.U = new androidx.savedstate.b(mVar3);
            mVar3.f999j = UUID.randomUUID().toString();
            mVar3.f1003p = false;
            mVar3.f1004q = false;
            mVar3.f1005r = false;
            mVar3.f1006s = false;
            mVar3.t = false;
            mVar3.v = 0;
            mVar3.f1008w = null;
            mVar3.f1010y = new b0();
            mVar3.f1009x = null;
            mVar3.A = 0;
            mVar3.B = 0;
            mVar3.C = null;
            mVar3.D = false;
            mVar3.E = false;
        }
    }

    public void j() {
        m mVar = this.c;
        if (mVar.f1005r && mVar.f1006s && !mVar.f1007u) {
            if (a0.N(3)) {
                StringBuilder sbL = androidx.activity.result.a.l("moveto CREATE_VIEW: ");
                sbL.append(this.c);
                Log.d("FragmentManager", sbL.toString());
            }
            m mVar2 = this.c;
            mVar2.R(mVar2.L(mVar2.g), null, this.c.g);
            View view = this.c.J;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                m mVar3 = this.c;
                mVar3.J.setTag(R.id.fragment_container_view_tag, mVar3);
                m mVar4 = this.c;
                if (mVar4.D) {
                    mVar4.J.setVisibility(8);
                }
                this.c.f1010y.w(2);
                z zVar = this.f943a;
                m mVar5 = this.c;
                zVar.m(mVar5, mVar5.J, mVar5.g, false);
                this.c.f996f = 2;
            }
        }
    }

    public void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f945d) {
            if (a0.N(2)) {
                StringBuilder sbL = androidx.activity.result.a.l("Ignoring re-entrant call to moveToExpectedState() for ");
                sbL.append(this.c);
                Log.v("FragmentManager", sbL.toString());
                return;
            }
            return;
        }
        try {
            this.f945d = true;
            while (true) {
                int iD = d();
                m mVar = this.c;
                int i3 = mVar.f996f;
                if (iD == i3) {
                    if (mVar.N) {
                        if (mVar.J != null && (viewGroup = mVar.I) != null) {
                            y0 y0VarG = y0.g(viewGroup, mVar.s().L());
                            if (this.c.D) {
                                Objects.requireNonNull(y0VarG);
                                if (a0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + this.c);
                                }
                                y0VarG.a(3, 1, this);
                            } else {
                                Objects.requireNonNull(y0VarG);
                                if (a0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + this.c);
                                }
                                y0VarG.a(2, 1, this);
                            }
                        }
                        m mVar2 = this.c;
                        a0 a0Var = mVar2.f1008w;
                        if (a0Var != null && mVar2.f1003p && a0Var.O(mVar2)) {
                            a0Var.A = true;
                        }
                        this.c.N = false;
                    }
                    return;
                }
                if (iD <= i3) {
                    switch (i3 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            this.c.f996f = 1;
                            break;
                        case 2:
                            mVar.f1006s = false;
                            mVar.f996f = 2;
                            break;
                        case 3:
                            if (a0.N(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.c);
                            }
                            m mVar3 = this.c;
                            if (mVar3.J != null && mVar3.f997h == null) {
                                o();
                            }
                            m mVar4 = this.c;
                            if (mVar4.J != null && (viewGroup3 = mVar4.I) != null) {
                                y0 y0VarG2 = y0.g(viewGroup3, mVar4.s().L());
                                Objects.requireNonNull(y0VarG2);
                                if (a0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + this.c);
                                }
                                y0VarG2.a(1, 3, this);
                            }
                            this.c.f996f = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            mVar.f996f = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i3 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (mVar.J != null && (viewGroup2 = mVar.I) != null) {
                                y0 y0VarG3 = y0.g(viewGroup2, mVar.s().L());
                                int iB = androidx.activity.result.a.b(this.c.J.getVisibility());
                                Objects.requireNonNull(y0VarG3);
                                if (a0.N(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + this.c);
                                }
                                y0VarG3.a(iB, 2, this);
                            }
                            this.c.f996f = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            mVar.f996f = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
            }
        } finally {
            this.f945d = false;
        }
    }

    public void l() {
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("movefrom RESUMED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        mVar.f1010y.w(5);
        if (mVar.J != null) {
            mVar.S.d(d.b.ON_PAUSE);
        }
        mVar.R.d(d.b.ON_PAUSE);
        mVar.f996f = 6;
        mVar.H = false;
        mVar.H = true;
        this.f943a.f(this.c, false);
    }

    public void m(ClassLoader classLoader) {
        Bundle bundle = this.c.g;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        m mVar = this.c;
        mVar.f997h = mVar.g.getSparseParcelableArray("android:view_state");
        m mVar2 = this.c;
        mVar2.f998i = mVar2.g.getBundle("android:view_registry_state");
        m mVar3 = this.c;
        mVar3.f1001m = mVar3.g.getString("android:target_state");
        m mVar4 = this.c;
        if (mVar4.f1001m != null) {
            mVar4.f1002n = mVar4.g.getInt("android:target_req_state", 0);
        }
        m mVar5 = this.c;
        Objects.requireNonNull(mVar5);
        mVar5.L = mVar5.g.getBoolean("android:user_visible_hint", true);
        m mVar6 = this.c;
        if (mVar6.L) {
            return;
        }
        mVar6.K = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n() {
        boolean z4;
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("moveto RESUMED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        m.b bVar = mVar.M;
        View view = bVar == null ? null : bVar.o;
        if (view != null) {
            if (view == mVar.J) {
                z4 = true;
                if (z4) {
                    boolean zRequestFocus = view.requestFocus();
                    if (a0.N(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("requestFocus: Restoring focused view ");
                        sb.append(view);
                        sb.append(" ");
                        sb.append(zRequestFocus ? "succeeded" : "failed");
                        sb.append(" on Fragment ");
                        sb.append(this.c);
                        sb.append(" resulting in focused view ");
                        sb.append(this.c.J.findFocus());
                        Log.v("FragmentManager", sb.toString());
                    }
                }
            } else {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent == this.c.J) {
                        z4 = true;
                        break;
                    }
                }
                z4 = false;
                if (z4) {
                }
            }
        }
        this.c.c0(null);
        m mVar2 = this.c;
        mVar2.f1010y.U();
        mVar2.f1010y.C(true);
        mVar2.f996f = 7;
        mVar2.H = false;
        mVar2.H = true;
        androidx.lifecycle.h hVar = mVar2.R;
        d.b bVar2 = d.b.ON_RESUME;
        hVar.d(bVar2);
        if (mVar2.J != null) {
            mVar2.S.d(bVar2);
        }
        a0 a0Var = mVar2.f1010y;
        a0Var.B = false;
        a0Var.C = false;
        a0Var.J.g = false;
        a0Var.w(7);
        this.f943a.i(this.c, false);
        m mVar3 = this.c;
        mVar3.g = null;
        mVar3.f997h = null;
        mVar3.f998i = null;
    }

    public void o() {
        if (this.c.J == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.c.J.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.c.f997h = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.c.S.f1095h.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.c.f998i = bundle;
    }

    public void p() {
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("moveto STARTED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        mVar.f1010y.U();
        mVar.f1010y.C(true);
        mVar.f996f = 5;
        mVar.H = false;
        mVar.O();
        if (!mVar.H) {
            throw new b1(androidx.activity.result.a.h("Fragment ", mVar, " did not call through to super.onStart()"));
        }
        androidx.lifecycle.h hVar = mVar.R;
        d.b bVar = d.b.ON_START;
        hVar.d(bVar);
        if (mVar.J != null) {
            mVar.S.d(bVar);
        }
        a0 a0Var = mVar.f1010y;
        a0Var.B = false;
        a0Var.C = false;
        a0Var.J.g = false;
        a0Var.w(5);
        this.f943a.k(this.c, false);
    }

    public void q() {
        if (a0.N(3)) {
            StringBuilder sbL = androidx.activity.result.a.l("movefrom STARTED: ");
            sbL.append(this.c);
            Log.d("FragmentManager", sbL.toString());
        }
        m mVar = this.c;
        a0 a0Var = mVar.f1010y;
        a0Var.C = true;
        a0Var.J.g = true;
        a0Var.w(4);
        if (mVar.J != null) {
            mVar.S.d(d.b.ON_STOP);
        }
        mVar.R.d(d.b.ON_STOP);
        mVar.f996f = 4;
        mVar.H = false;
        mVar.P();
        if (!mVar.H) {
            throw new b1(androidx.activity.result.a.h("Fragment ", mVar, " did not call through to super.onStop()"));
        }
        this.f943a.l(this.c, false);
    }
}
