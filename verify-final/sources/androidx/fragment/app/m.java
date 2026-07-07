package androidx.fragment.app;

import android.animation.Animator;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.lifecycle.d;
import com.magicalstory.game2048.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p0.b;

/* JADX INFO: loaded from: classes.dex */
public class m implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.g, androidx.lifecycle.t, androidx.savedstate.c {
    public static final Object W = new Object();
    public int A;
    public int B;
    public String C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean H;
    public ViewGroup I;
    public View J;
    public boolean K;
    public b M;
    public boolean N;
    public float O;
    public boolean P;
    public androidx.lifecycle.h R;
    public u0 S;
    public androidx.savedstate.b U;
    public final ArrayList<d> V;
    public Bundle g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SparseArray<Parcelable> f997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bundle f998i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bundle f1000k;
    public m l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1002n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1003p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1004q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1005r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1006s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1007u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a0 f1008w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public x<?> f1009x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public m f1011z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f996f = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f999j = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f1001m = null;
    public Boolean o = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public a0 f1010y = new b0();
    public boolean G = true;
    public boolean L = true;
    public d.c Q = d.c.RESUMED;
    public androidx.lifecycle.k<androidx.lifecycle.g> T = new androidx.lifecycle.k<>();

    public class a extends androidx.activity.result.d {
        public a() {
        }

        @Override // androidx.activity.result.d
        public View n(int i3) {
            View view = m.this.J;
            if (view != null) {
                return view.findViewById(i3);
            }
            StringBuilder sbL = androidx.activity.result.a.l("Fragment ");
            sbL.append(m.this);
            sbL.append(" does not have a view");
            throw new IllegalStateException(sbL.toString());
        }

        @Override // androidx.activity.result.d
        public boolean q() {
            return m.this.J != null;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f1013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Animator f1014b;
        public boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1017f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1018h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public ArrayList<String> f1019i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ArrayList<String> f1020j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Object f1021k;
        public Object l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Object f1022m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f1023n;
        public View o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public e f1024p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f1025q;

        public b() {
            Object obj = m.W;
            this.f1021k = obj;
            this.l = obj;
            this.f1022m = obj;
            this.f1023n = 1.0f;
            this.o = null;
        }
    }

    public static class c extends RuntimeException {
        public c(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static abstract class d {
        public abstract void a();
    }

    public interface e {
    }

    public m() {
        new AtomicInteger();
        this.V = new ArrayList<>();
        this.R = new androidx.lifecycle.h(this);
        this.U = new androidx.savedstate.b(this);
    }

    public Object A() {
        b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.f1022m;
        if (obj != W) {
            return obj;
        }
        z();
        return null;
    }

    public final String B(int i3) {
        return x().getString(i3);
    }

    public final boolean C() {
        return this.v > 0;
    }

    public final boolean D() {
        m mVar = this.f1011z;
        return mVar != null && (mVar.f1004q || mVar.D());
    }

    @Deprecated
    public void E(int i3, int i5, Intent intent) {
        if (a0.N(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i3 + " resultCode: " + i5 + " data: " + intent);
        }
    }

    public void F(Context context) {
        this.H = true;
        x<?> xVar = this.f1009x;
        if ((xVar == null ? null : xVar.f1100f) != null) {
            this.H = false;
            this.H = true;
        }
    }

    public void G(Bundle bundle) {
        Parcelable parcelable;
        this.H = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.f1010y.Z(parcelable);
            this.f1010y.m();
        }
        a0 a0Var = this.f1010y;
        if (a0Var.f872p >= 1) {
            return;
        }
        a0Var.m();
    }

    public View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    public void I() {
        this.H = true;
    }

    public void J() {
        this.H = true;
    }

    public void K() {
        this.H = true;
    }

    public LayoutInflater L(Bundle bundle) {
        x<?> xVar = this.f1009x;
        if (xVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterU = xVar.u();
        layoutInflaterU.setFactory2(this.f1010y.f865f);
        return layoutInflaterU;
    }

    public void M(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.H = true;
        x<?> xVar = this.f1009x;
        if ((xVar == null ? null : xVar.f1100f) != null) {
            this.H = false;
            this.H = true;
        }
    }

    public void N(Bundle bundle) {
    }

    public void O() {
        this.H = true;
    }

    public void P() {
        this.H = true;
    }

    public void Q(Bundle bundle) {
        this.H = true;
    }

    public void R(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f1010y.U();
        this.f1007u = true;
        this.S = new u0(this, h());
        View viewH = H(layoutInflater, viewGroup, bundle);
        this.J = viewH;
        if (viewH == null) {
            if (this.S.g != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.S = null;
        } else {
            this.S.e();
            this.J.setTag(R.id.view_tree_lifecycle_owner, this.S);
            this.J.setTag(R.id.view_tree_view_model_store_owner, this.S);
            this.J.setTag(R.id.view_tree_saved_state_registry_owner, this.S);
            this.T.h(this.S);
        }
    }

    public void S() {
        this.f1010y.w(1);
        if (this.J != null) {
            u0 u0Var = this.S;
            u0Var.e();
            if (u0Var.g.f1156b.compareTo(d.c.CREATED) >= 0) {
                this.S.d(d.b.ON_DESTROY);
            }
        }
        this.f996f = 1;
        this.H = false;
        J();
        if (!this.H) {
            throw new b1(androidx.activity.result.a.h("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        b.C0075b c0075b = ((p0.b) p0.a.b(this)).f3579b;
        int iG = c0075b.f3580b.g();
        for (int i3 = 0; i3 < iG; i3++) {
            Objects.requireNonNull(c0075b.f3580b.h(i3));
        }
        this.f1007u = false;
    }

    public void T() {
        onLowMemory();
        this.f1010y.p();
    }

    public boolean U(Menu menu) {
        if (this.D) {
            return false;
        }
        return false | this.f1010y.v(menu);
    }

    public final p V() {
        p pVarG = g();
        if (pVarG != null) {
            return pVarG;
        }
        throw new IllegalStateException(androidx.activity.result.a.h("Fragment ", this, " not attached to an activity."));
    }

    public final Context W() {
        Context contextK = k();
        if (contextK != null) {
            return contextK;
        }
        throw new IllegalStateException(androidx.activity.result.a.h("Fragment ", this, " not attached to a context."));
    }

    public final View X() {
        View view = this.J;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(androidx.activity.result.a.h("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void Y(View view) {
        f().f1013a = view;
    }

    public void Z(int i3, int i5, int i6, int i7) {
        if (this.M == null && i3 == 0 && i5 == 0 && i6 == 0 && i7 == 0) {
            return;
        }
        f().f1015d = i3;
        f().f1016e = i5;
        f().f1017f = i6;
        f().g = i7;
    }

    @Override // androidx.lifecycle.g
    public androidx.lifecycle.d a() {
        return this.R;
    }

    public void a0(Animator animator) {
        f().f1014b = animator;
    }

    public void b0(Bundle bundle) {
        a0 a0Var = this.f1008w;
        if (a0Var != null) {
            if (a0Var == null ? false : a0Var.R()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.f1000k = bundle;
    }

    @Override // androidx.savedstate.c
    public final androidx.savedstate.a c() {
        return this.U.f1491b;
    }

    public void c0(View view) {
        f().o = null;
    }

    public androidx.activity.result.d d() {
        return new a();
    }

    public void d0(boolean z4) {
        f().f1025q = z4;
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.A));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.B));
        printWriter.print(" mTag=");
        printWriter.println(this.C);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f996f);
        printWriter.print(" mWho=");
        printWriter.print(this.f999j);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.v);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f1003p);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f1004q);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f1005r);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f1006s);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.D);
        printWriter.print(" mDetached=");
        printWriter.print(this.E);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.G);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.F);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.L);
        if (this.f1008w != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f1008w);
        }
        if (this.f1009x != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f1009x);
        }
        if (this.f1011z != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f1011z);
        }
        if (this.f1000k != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f1000k);
        }
        if (this.g != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.g);
        }
        if (this.f997h != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f997h);
        }
        if (this.f998i != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f998i);
        }
        m mVarG = this.l;
        if (mVarG == null) {
            a0 a0Var = this.f1008w;
            mVarG = (a0Var == null || (str2 = this.f1001m) == null) ? null : a0Var.c.g(str2);
        }
        if (mVarG != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(mVarG);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f1002n);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(t());
        if (l() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(l());
        }
        if (o() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(o());
        }
        if (u() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(u());
        }
        if (v() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(v());
        }
        if (this.I != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.I);
        }
        if (this.J != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.J);
        }
        if (i() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(i());
        }
        if (k() != null) {
            p0.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f1010y + ":");
        this.f1010y.y(androidx.activity.result.a.i(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public void e0(e eVar) {
        f();
        e eVar2 = this.M.f1024p;
        if (eVar == eVar2) {
            return;
        }
        if (eVar != null && eVar2 != null) {
            throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
        }
        if (eVar != null) {
            ((a0.n) eVar).c++;
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final b f() {
        if (this.M == null) {
            this.M = new b();
        }
        return this.M;
    }

    public void f0(boolean z4) {
        if (this.M == null) {
            return;
        }
        f().c = z4;
    }

    public final p g() {
        x<?> xVar = this.f1009x;
        if (xVar == null) {
            return null;
        }
        return (p) xVar.f1100f;
    }

    @Override // androidx.lifecycle.t
    public androidx.lifecycle.s h() {
        if (this.f1008w == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (r() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        d0 d0Var = this.f1008w.J;
        androidx.lifecycle.s sVar = d0Var.f924d.get(this.f999j);
        if (sVar != null) {
            return sVar;
        }
        androidx.lifecycle.s sVar2 = new androidx.lifecycle.s();
        d0Var.f924d.put(this.f999j, sVar2);
        return sVar2;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public View i() {
        b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        return bVar.f1013a;
    }

    public final a0 j() {
        if (this.f1009x != null) {
            return this.f1010y;
        }
        throw new IllegalStateException(androidx.activity.result.a.h("Fragment ", this, " has not been attached yet."));
    }

    public Context k() {
        x<?> xVar = this.f1009x;
        if (xVar == null) {
            return null;
        }
        return xVar.g;
    }

    public int l() {
        b bVar = this.M;
        if (bVar == null) {
            return 0;
        }
        return bVar.f1015d;
    }

    public Object m() {
        b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }

    public void n() {
        b bVar = this.M;
        if (bVar == null) {
            return;
        }
        Objects.requireNonNull(bVar);
    }

    public int o() {
        b bVar = this.M;
        if (bVar == null) {
            return 0;
        }
        return bVar.f1016e;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.H = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        V().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.H = true;
    }

    public Object p() {
        b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }

    public void q() {
        b bVar = this.M;
        if (bVar == null) {
            return;
        }
        Objects.requireNonNull(bVar);
    }

    public final int r() {
        d.c cVar = this.Q;
        return (cVar == d.c.INITIALIZED || this.f1011z == null) ? cVar.ordinal() : Math.min(cVar.ordinal(), this.f1011z.r());
    }

    public final a0 s() {
        a0 a0Var = this.f1008w;
        if (a0Var != null) {
            return a0Var;
        }
        throw new IllegalStateException(androidx.activity.result.a.h("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean t() {
        b bVar = this.M;
        if (bVar == null) {
            return false;
        }
        return bVar.c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.f999j);
        if (this.A != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.A));
        }
        if (this.C != null) {
            sb.append(" tag=");
            sb.append(this.C);
        }
        sb.append(")");
        return sb.toString();
    }

    public int u() {
        b bVar = this.M;
        if (bVar == null) {
            return 0;
        }
        return bVar.f1017f;
    }

    public int v() {
        b bVar = this.M;
        if (bVar == null) {
            return 0;
        }
        return bVar.g;
    }

    public Object w() {
        b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.l;
        if (obj != W) {
            return obj;
        }
        p();
        return null;
    }

    public final Resources x() {
        return W().getResources();
    }

    public Object y() {
        b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        Object obj = bVar.f1021k;
        if (obj != W) {
            return obj;
        }
        m();
        return null;
    }

    public Object z() {
        b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        Objects.requireNonNull(bVar);
        return null;
    }
}
