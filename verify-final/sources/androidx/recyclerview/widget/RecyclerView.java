package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import androidx.recyclerview.widget.b0;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.k;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.x;
import h0.b;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements g0.f {
    public static final boolean A0;
    public static final boolean B0;
    public static final Class<?>[] C0;
    public static final Interpolator D0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int[] f1198z0 = {R.attr.nestedScrollingEnabled};
    public boolean A;
    public boolean B;
    public int C;
    public final AccessibilityManager D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public h I;
    public EdgeEffect J;
    public EdgeEffect K;
    public EdgeEffect L;
    public EdgeEffect M;
    public i N;
    public int O;
    public int P;
    public VelocityTracker Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public n W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f1199a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f1200b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f1201c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f1202d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f1203e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f1204f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final y f1205f0;
    public final r g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public androidx.recyclerview.widget.m f1206g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u f1207h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public m.b f1208h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.recyclerview.widget.a f1209i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final w f1210i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.recyclerview.widget.b f1211j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public p f1212j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c0 f1213k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public List<p> f1214k0;
    public boolean l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f1215l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f1216m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f1217m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f1218n;
    public i.b n0;
    public final RectF o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f1219o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f1220p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public androidx.recyclerview.widget.x f1221p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public l f1222q;
    public g q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s f1223r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final int[] f1224r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList<k> f1225s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public g0.g f1226s0;
    public final ArrayList<o> t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final int[] f1227t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public o f1228u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final int[] f1229u0;
    public boolean v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final int[] f1230v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1231w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final List<z> f1232w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1233x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Runnable f1234x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1235y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final c0.b f1236y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1237z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = RecyclerView.this.N;
            if (iVar != null) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) iVar;
                boolean z4 = !kVar.f1404h.isEmpty();
                boolean z5 = !kVar.f1406j.isEmpty();
                boolean z6 = !kVar.f1407k.isEmpty();
                boolean z7 = !kVar.f1405i.isEmpty();
                if (z4 || z5 || z7 || z6) {
                    for (z zVar : kVar.f1404h) {
                        View view = zVar.f1310a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        kVar.f1411q.add(zVar);
                        viewPropertyAnimatorAnimate.setDuration(kVar.f1244d).alpha(0.0f).setListener(new androidx.recyclerview.widget.f(kVar, zVar, viewPropertyAnimatorAnimate, view)).start();
                    }
                    kVar.f1404h.clear();
                    if (z5) {
                        ArrayList<k.b> arrayList = new ArrayList<>();
                        arrayList.addAll(kVar.f1406j);
                        kVar.f1408m.add(arrayList);
                        kVar.f1406j.clear();
                        androidx.recyclerview.widget.c cVar = new androidx.recyclerview.widget.c(kVar, arrayList);
                        if (z4) {
                            View view2 = arrayList.get(0).f1418a.f1310a;
                            long j3 = kVar.f1244d;
                            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                            view2.postOnAnimationDelayed(cVar, j3);
                        } else {
                            cVar.run();
                        }
                    }
                    if (z6) {
                        ArrayList<k.a> arrayList2 = new ArrayList<>();
                        arrayList2.addAll(kVar.f1407k);
                        kVar.f1409n.add(arrayList2);
                        kVar.f1407k.clear();
                        androidx.recyclerview.widget.d dVar = new androidx.recyclerview.widget.d(kVar, arrayList2);
                        if (z4) {
                            View view3 = arrayList2.get(0).f1413a.f1310a;
                            long j5 = kVar.f1244d;
                            WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2945a;
                            view3.postOnAnimationDelayed(dVar, j5);
                        } else {
                            dVar.run();
                        }
                    }
                    if (z7) {
                        ArrayList<z> arrayList3 = new ArrayList<>();
                        arrayList3.addAll(kVar.f1405i);
                        kVar.l.add(arrayList3);
                        kVar.f1405i.clear();
                        androidx.recyclerview.widget.e eVar = new androidx.recyclerview.widget.e(kVar, arrayList3);
                        if (z4 || z5 || z6) {
                            long jMax = Math.max(z5 ? kVar.f1245e : 0L, z6 ? kVar.f1246f : 0L) + (z4 ? kVar.f1244d : 0L);
                            View view4 = arrayList3.get(0).f1310a;
                            WeakHashMap<View, g0.q> weakHashMap3 = g0.o.f2945a;
                            view4.postOnAnimationDelayed(eVar, jMax);
                        } else {
                            eVar.run();
                        }
                    }
                }
            }
            RecyclerView.this.f1219o0 = false;
        }
    }

    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
        }
    }

    public class c implements c0.b {
        public c() {
        }

        public void a(z zVar, i.c cVar, i.c cVar2) {
            boolean zI;
            int i3;
            int i5;
            RecyclerView recyclerView = RecyclerView.this;
            Objects.requireNonNull(recyclerView);
            zVar.s(false);
            androidx.recyclerview.widget.z zVar2 = (androidx.recyclerview.widget.z) recyclerView.N;
            Objects.requireNonNull(zVar2);
            if (cVar == null || ((i3 = cVar.f1247a) == (i5 = cVar2.f1247a) && cVar.f1248b == cVar2.f1248b)) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) zVar2;
                kVar.n(zVar);
                zVar.f1310a.setAlpha(0.0f);
                kVar.f1405i.add(zVar);
                zI = true;
            } else {
                zI = zVar2.i(zVar, i3, cVar.f1248b, i5, cVar2.f1248b);
            }
            if (zI) {
                recyclerView.V();
            }
        }

        public void b(z zVar, i.c cVar, i.c cVar2) {
            boolean zI;
            RecyclerView.this.g.k(zVar);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f(zVar);
            zVar.s(false);
            androidx.recyclerview.widget.z zVar2 = (androidx.recyclerview.widget.z) recyclerView.N;
            Objects.requireNonNull(zVar2);
            int i3 = cVar.f1247a;
            int i5 = cVar.f1248b;
            View view = zVar.f1310a;
            int left = cVar2 == null ? view.getLeft() : cVar2.f1247a;
            int top = cVar2 == null ? view.getTop() : cVar2.f1248b;
            if (zVar.l() || (i3 == left && i5 == top)) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) zVar2;
                kVar.n(zVar);
                kVar.f1404h.add(zVar);
                zI = true;
            } else {
                view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                zI = zVar2.i(zVar, i3, i5, left, top);
            }
            if (zI) {
                recyclerView.V();
            }
        }
    }

    public static abstract class d<VH extends z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f1240a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1241b = false;

        public abstract int a();

        public long b(int i3) {
            return -1L;
        }

        public abstract void c(VH vh, int i3);

        public abstract VH d(ViewGroup viewGroup, int i3);
    }

    public static class e extends Observable<f> {
        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((f) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    public static abstract class f {
        public void a() {
        }
    }

    public interface g {
        int a(int i3, int i5);
    }

    public static class h {
        public EdgeEffect a(RecyclerView recyclerView) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f1242a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f1243b = new ArrayList<>();
        public long c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f1244d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1245e = 250;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1246f = 250;

        public interface a {
            void a();
        }

        public interface b {
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1247a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1248b;
        }

        public static int b(z zVar) {
            int i3 = zVar.f1317j & 14;
            if (zVar.j()) {
                return 4;
            }
            if ((i3 & 4) != 0) {
                return i3;
            }
            int i5 = zVar.f1312d;
            RecyclerView recyclerView = zVar.f1323r;
            int iH = recyclerView == null ? -1 : recyclerView.H(zVar);
            return (i5 == -1 || iH == -1 || i5 == iH) ? i3 : i3 | 2048;
        }

        public abstract boolean a(z zVar, z zVar2, c cVar, c cVar2);

        public final void c(z zVar) {
            b bVar = this.f1242a;
            if (bVar != null) {
                j jVar = (j) bVar;
                Objects.requireNonNull(jVar);
                boolean z4 = true;
                zVar.s(true);
                if (zVar.f1315h != null && zVar.f1316i == null) {
                    zVar.f1315h = null;
                }
                zVar.f1316i = null;
                if ((zVar.f1317j & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                View view = zVar.f1310a;
                recyclerView.h0();
                androidx.recyclerview.widget.b bVar2 = recyclerView.f1211j;
                int iIndexOfChild = ((androidx.recyclerview.widget.v) bVar2.f1368a).f1477a.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    bVar2.l(view);
                } else if (bVar2.f1369b.d(iIndexOfChild)) {
                    bVar2.f1369b.f(iIndexOfChild);
                    bVar2.l(view);
                    ((androidx.recyclerview.widget.v) bVar2.f1368a).c(iIndexOfChild);
                } else {
                    z4 = false;
                }
                if (z4) {
                    z zVarK = RecyclerView.K(view);
                    recyclerView.g.k(zVarK);
                    recyclerView.g.h(zVarK);
                }
                recyclerView.j0(!z4);
                if (z4 || !zVar.n()) {
                    return;
                }
                RecyclerView.this.removeDetachedView(zVar.f1310a, false);
            }
        }

        public final void d() {
            int size = this.f1243b.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.f1243b.get(i3).a();
            }
            this.f1243b.clear();
        }

        public abstract void e(z zVar);

        public abstract void f();

        public abstract boolean g();

        public c h(z zVar) {
            c cVar = new c();
            View view = zVar.f1310a;
            cVar.f1247a = view.getLeft();
            cVar.f1248b = view.getTop();
            view.getRight();
            view.getBottom();
            return cVar;
        }
    }

    public class j implements i.b {
        public j() {
        }
    }

    public static abstract class k {
        public void d(Canvas canvas, RecyclerView recyclerView, w wVar) {
        }

        public void e(Canvas canvas, RecyclerView recyclerView, w wVar) {
        }
    }

    public static abstract class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.b f1250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f1251b;
        public b0 c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b0 f1252d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public v f1253e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1254f;
        public boolean g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1255h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1256i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1257j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1258k;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1259m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1260n;
        public int o;

        public class a implements b0.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.b0.b
            public View a(int i3) {
                return l.this.w(i3);
            }

            @Override // androidx.recyclerview.widget.b0.b
            public int b() {
                l lVar = l.this;
                return lVar.f1260n - lVar.O();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public int c() {
                return l.this.N();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public int d(View view) {
                return l.this.F(view) + ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.b0.b
            public int e(View view) {
                return l.this.C(view) - ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).leftMargin;
            }
        }

        public class b implements b0.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.b0.b
            public View a(int i3) {
                return l.this.w(i3);
            }

            @Override // androidx.recyclerview.widget.b0.b
            public int b() {
                l lVar = l.this;
                return lVar.o - lVar.M();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public int c() {
                return l.this.P();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public int d(View view) {
                return l.this.A(view) + ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.b0.b
            public int e(View view) {
                return l.this.G(view) - ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).topMargin;
            }
        }

        public interface c {
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1263a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1264b;
            public boolean c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f1265d;
        }

        public l() {
            a aVar = new a();
            b bVar = new b();
            this.c = new b0(aVar);
            this.f1252d = new b0(bVar);
            this.f1254f = false;
            this.g = false;
            this.f1255h = true;
            this.f1256i = true;
        }

        public static d R(Context context, AttributeSet attributeSet, int i3, int i5) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.N, i3, i5);
            dVar.f1263a = typedArrayObtainStyledAttributes.getInt(0, 1);
            dVar.f1264b = typedArrayObtainStyledAttributes.getInt(10, 1);
            dVar.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            dVar.f1265d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static boolean V(int i3, int i5, int i6) {
            int mode = View.MeasureSpec.getMode(i5);
            int size = View.MeasureSpec.getSize(i5);
            if (i6 > 0 && i3 != i6) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i3;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i3;
            }
            return true;
        }

        public static int h(int i3, int i5, int i6) {
            int mode = View.MeasureSpec.getMode(i3);
            int size = View.MeasureSpec.getSize(i3);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i5, i6) : size : Math.min(size, Math.max(i5, i6));
        }

        public static int y(int i3, int i5, int i6, int i7, boolean z4) {
            int iMax = Math.max(0, i3 - i6);
            if (z4) {
                if (i7 < 0) {
                    if (i7 != -1 || (i5 != Integer.MIN_VALUE && (i5 == 0 || i5 != 1073741824))) {
                        i5 = 0;
                        i7 = 0;
                    } else {
                        i7 = iMax;
                    }
                }
                i5 = 1073741824;
            } else {
                if (i7 < 0) {
                    if (i7 != -1) {
                        if (i7 == -2) {
                            i5 = (i5 == Integer.MIN_VALUE || i5 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i5 = 0;
                        i7 = 0;
                    }
                    i7 = iMax;
                }
                i5 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i7, i5);
        }

        public int A(View view) {
            return view.getBottom() + ((m) view.getLayoutParams()).f1267b.bottom;
        }

        public void A0(Rect rect, int i3, int i5) {
            int iO = O() + N() + rect.width();
            int iM = M() + P() + rect.height();
            this.f1251b.setMeasuredDimension(h(i3, iO, L()), h(i5, iM, K()));
        }

        public void B(View view, Rect rect) {
            int[] iArr = RecyclerView.f1198z0;
            m mVar = (m) view.getLayoutParams();
            Rect rect2 = mVar.f1267b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) mVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public void B0(int i3, int i5) {
            int iX = x();
            if (iX == 0) {
                this.f1251b.o(i3, i5);
                return;
            }
            int i6 = Integer.MIN_VALUE;
            int i7 = Integer.MIN_VALUE;
            int i8 = Integer.MAX_VALUE;
            int i9 = Integer.MAX_VALUE;
            for (int i10 = 0; i10 < iX; i10++) {
                View viewW = w(i10);
                Rect rect = this.f1251b.f1216m;
                B(viewW, rect);
                int i11 = rect.left;
                if (i11 < i8) {
                    i8 = i11;
                }
                int i12 = rect.right;
                if (i12 > i6) {
                    i6 = i12;
                }
                int i13 = rect.top;
                if (i13 < i9) {
                    i9 = i13;
                }
                int i14 = rect.bottom;
                if (i14 > i7) {
                    i7 = i14;
                }
            }
            this.f1251b.f1216m.set(i8, i9, i6, i7);
            A0(this.f1251b.f1216m, i3, i5);
        }

        public int C(View view) {
            return view.getLeft() - ((m) view.getLayoutParams()).f1267b.left;
        }

        public void C0(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f1251b = null;
                this.f1250a = null;
                height = 0;
                this.f1260n = 0;
            } else {
                this.f1251b = recyclerView;
                this.f1250a = recyclerView.f1211j;
                this.f1260n = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.o = height;
            this.l = 1073741824;
            this.f1259m = 1073741824;
        }

        public int D(View view) {
            Rect rect = ((m) view.getLayoutParams()).f1267b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public boolean D0(View view, int i3, int i5, m mVar) {
            return (!view.isLayoutRequested() && this.f1255h && V(view.getWidth(), i3, ((ViewGroup.MarginLayoutParams) mVar).width) && V(view.getHeight(), i5, ((ViewGroup.MarginLayoutParams) mVar).height)) ? false : true;
        }

        public int E(View view) {
            Rect rect = ((m) view.getLayoutParams()).f1267b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public boolean E0() {
            return false;
        }

        public int F(View view) {
            return view.getRight() + ((m) view.getLayoutParams()).f1267b.right;
        }

        public boolean F0(View view, int i3, int i5, m mVar) {
            return (this.f1255h && V(view.getMeasuredWidth(), i3, ((ViewGroup.MarginLayoutParams) mVar).width) && V(view.getMeasuredHeight(), i5, ((ViewGroup.MarginLayoutParams) mVar).height)) ? false : true;
        }

        public int G(View view) {
            return view.getTop() - ((m) view.getLayoutParams()).f1267b.top;
        }

        public void G0(RecyclerView recyclerView, w wVar, int i3) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public View H() {
            View focusedChild;
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f1250a.c.contains(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void H0(v vVar) {
            v vVar2 = this.f1253e;
            if (vVar2 != null && vVar != vVar2 && vVar2.f1285e) {
                vVar2.d();
            }
            this.f1253e = vVar;
            RecyclerView recyclerView = this.f1251b;
            recyclerView.f1205f0.c();
            if (vVar.f1287h) {
                StringBuilder sbL = androidx.activity.result.a.l("An instance of ");
                sbL.append(vVar.getClass().getSimpleName());
                sbL.append(" was started more than once. Each instance of");
                sbL.append(vVar.getClass().getSimpleName());
                sbL.append(" is intended to only be used once. You should create a new instance for each use.");
                Log.w("RecyclerView", sbL.toString());
            }
            vVar.f1283b = recyclerView;
            vVar.c = this;
            int i3 = vVar.f1282a;
            if (i3 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f1210i0.f1293a = i3;
            vVar.f1285e = true;
            vVar.f1284d = true;
            vVar.f1286f = recyclerView.f1222q.s(i3);
            vVar.f1283b.f1205f0.a();
            vVar.f1287h = true;
        }

        public int I() {
            RecyclerView recyclerView = this.f1251b;
            d adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.a();
            }
            return 0;
        }

        public boolean I0() {
            return false;
        }

        public int J() {
            RecyclerView recyclerView = this.f1251b;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            return recyclerView.getLayoutDirection();
        }

        public int K() {
            RecyclerView recyclerView = this.f1251b;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            return recyclerView.getMinimumHeight();
        }

        public int L() {
            RecyclerView recyclerView = this.f1251b;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            return recyclerView.getMinimumWidth();
        }

        public int M() {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int N() {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int O() {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int P() {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int Q(View view) {
            return ((m) view.getLayoutParams()).a();
        }

        public int S(r rVar, w wVar) {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView == null || recyclerView.f1220p == null || !f()) {
                return 1;
            }
            return this.f1251b.f1220p.a();
        }

        public void T(View view, boolean z4, Rect rect) {
            Matrix matrix;
            if (z4) {
                Rect rect2 = ((m) view.getLayoutParams()).f1267b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f1251b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f1251b.o;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean U() {
            return false;
        }

        public void W(View view, int i3, int i5, int i6, int i7) {
            m mVar = (m) view.getLayoutParams();
            Rect rect = mVar.f1267b;
            view.layout(i3 + rect.left + ((ViewGroup.MarginLayoutParams) mVar).leftMargin, i5 + rect.top + ((ViewGroup.MarginLayoutParams) mVar).topMargin, (i6 - rect.right) - ((ViewGroup.MarginLayoutParams) mVar).rightMargin, (i7 - rect.bottom) - ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public void X(int i3) {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                int iE = recyclerView.f1211j.e();
                for (int i5 = 0; i5 < iE; i5++) {
                    recyclerView.f1211j.d(i5).offsetLeftAndRight(i3);
                }
            }
        }

        public void Y(int i3) {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                int iE = recyclerView.f1211j.e();
                for (int i5 = 0; i5 < iE; i5++) {
                    recyclerView.f1211j.d(i5).offsetTopAndBottom(i3);
                }
            }
        }

        public void Z(RecyclerView recyclerView, r rVar) {
        }

        public View a0(View view, int i3, r rVar, w wVar) {
            return null;
        }

        public void b(View view) {
            c(view, -1, false);
        }

        public void b0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f1251b;
            r rVar = recyclerView.g;
            w wVar = recyclerView.f1210i0;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z4 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f1251b.canScrollVertically(-1) && !this.f1251b.canScrollHorizontally(-1) && !this.f1251b.canScrollHorizontally(1)) {
                z4 = false;
            }
            accessibilityEvent.setScrollable(z4);
            d dVar = this.f1251b.f1220p;
            if (dVar != null) {
                accessibilityEvent.setItemCount(dVar.a());
            }
        }

        public final void c(View view, int i3, boolean z4) {
            z zVarK = RecyclerView.K(view);
            if (z4 || zVarK.l()) {
                this.f1251b.f1213k.a(zVarK);
            } else {
                this.f1251b.f1213k.f(zVarK);
            }
            m mVar = (m) view.getLayoutParams();
            if (zVarK.u() || zVarK.m()) {
                if (zVarK.m()) {
                    zVarK.f1320n.k(zVarK);
                } else {
                    zVarK.d();
                }
                this.f1250a.b(view, i3, view.getLayoutParams(), false);
            } else {
                if (view.getParent() == this.f1251b) {
                    int iJ = this.f1250a.j(view);
                    if (i3 == -1) {
                        i3 = this.f1250a.e();
                    }
                    if (iJ == -1) {
                        StringBuilder sbL = androidx.activity.result.a.l("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                        sbL.append(this.f1251b.indexOfChild(view));
                        throw new IllegalStateException(androidx.activity.result.a.e(this.f1251b, sbL));
                    }
                    if (iJ != i3) {
                        l lVar = this.f1251b.f1222q;
                        View viewW = lVar.w(iJ);
                        if (viewW == null) {
                            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iJ + lVar.f1251b.toString());
                        }
                        lVar.w(iJ);
                        lVar.f1250a.c(iJ);
                        m mVar2 = (m) viewW.getLayoutParams();
                        z zVarK2 = RecyclerView.K(viewW);
                        if (zVarK2.l()) {
                            lVar.f1251b.f1213k.a(zVarK2);
                        } else {
                            lVar.f1251b.f1213k.f(zVarK2);
                        }
                        lVar.f1250a.b(viewW, i3, mVar2, zVarK2.l());
                    }
                } else {
                    this.f1250a.a(view, i3, false);
                    mVar.c = true;
                    v vVar = this.f1253e;
                    if (vVar != null && vVar.f1285e) {
                        Objects.requireNonNull(vVar.f1283b);
                        z zVarK3 = RecyclerView.K(view);
                        if ((zVarK3 != null ? zVarK3.e() : -1) == vVar.f1282a) {
                            vVar.f1286f = view;
                        }
                    }
                }
            }
            if (mVar.f1268d) {
                zVarK.f1310a.invalidate();
                mVar.f1268d = false;
            }
        }

        public void c0(View view, h0.b bVar) {
            z zVarK = RecyclerView.K(view);
            if (zVarK == null || zVarK.l() || this.f1250a.k(zVarK.f1310a)) {
                return;
            }
            RecyclerView recyclerView = this.f1251b;
            d0(recyclerView.g, recyclerView.f1210i0, view, bVar);
        }

        public void d(String str) {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public void d0(r rVar, w wVar, View view, h0.b bVar) {
            bVar.j(b.c.a(f() ? Q(view) : 0, 1, e() ? Q(view) : 0, 1, false, false));
        }

        public boolean e() {
            return false;
        }

        public void e0(RecyclerView recyclerView, int i3, int i5) {
        }

        public boolean f() {
            return false;
        }

        public void f0(RecyclerView recyclerView) {
        }

        public boolean g(m mVar) {
            return mVar != null;
        }

        public void g0(RecyclerView recyclerView, int i3, int i5, int i6) {
        }

        public void h0(RecyclerView recyclerView, int i3, int i5) {
        }

        public void i(int i3, int i5, w wVar, c cVar) {
        }

        public void i0(RecyclerView recyclerView, int i3, int i5, Object obj) {
        }

        public void j(int i3, c cVar) {
        }

        public void j0(r rVar, w wVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int k(w wVar) {
            return 0;
        }

        public void k0(w wVar) {
        }

        public int l(w wVar) {
            return 0;
        }

        public void l0(Parcelable parcelable) {
        }

        public int m(w wVar) {
            return 0;
        }

        public Parcelable m0() {
            return null;
        }

        public int n(w wVar) {
            return 0;
        }

        public void n0(int i3) {
        }

        public int o(w wVar) {
            return 0;
        }

        public void o0(r rVar) {
            for (int iX = x() - 1; iX >= 0; iX--) {
                if (!RecyclerView.K(w(iX)).t()) {
                    r0(iX, rVar);
                }
            }
        }

        public int p(w wVar) {
            return 0;
        }

        public void p0(r rVar) {
            int size = rVar.f1274a.size();
            for (int i3 = size - 1; i3 >= 0; i3--) {
                View view = rVar.f1274a.get(i3).f1310a;
                z zVarK = RecyclerView.K(view);
                if (!zVarK.t()) {
                    zVarK.s(false);
                    if (zVarK.n()) {
                        this.f1251b.removeDetachedView(view, false);
                    }
                    i iVar = this.f1251b.N;
                    if (iVar != null) {
                        iVar.e(zVarK);
                    }
                    zVarK.s(true);
                    z zVarK2 = RecyclerView.K(view);
                    zVarK2.f1320n = null;
                    zVarK2.o = false;
                    zVarK2.d();
                    rVar.h(zVarK2);
                }
            }
            rVar.f1274a.clear();
            ArrayList<z> arrayList = rVar.f1275b;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (size > 0) {
                this.f1251b.invalidate();
            }
        }

        public void q(r rVar) {
            int iX = x();
            while (true) {
                iX--;
                if (iX < 0) {
                    return;
                }
                View viewW = w(iX);
                z zVarK = RecyclerView.K(viewW);
                if (!zVarK.t()) {
                    if (!zVarK.j() || zVarK.l() || this.f1251b.f1220p.f1241b) {
                        w(iX);
                        this.f1250a.c(iX);
                        rVar.i(viewW);
                        this.f1251b.f1213k.f(zVarK);
                    } else {
                        s0(iX);
                        rVar.h(zVarK);
                    }
                }
            }
        }

        public void q0(View view, r rVar) {
            androidx.recyclerview.widget.b bVar = this.f1250a;
            int iIndexOfChild = ((androidx.recyclerview.widget.v) bVar.f1368a).f1477a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (bVar.f1369b.f(iIndexOfChild)) {
                    bVar.l(view);
                }
                ((androidx.recyclerview.widget.v) bVar.f1368a).c(iIndexOfChild);
            }
            rVar.g(view);
        }

        public View r(View view) {
            View viewC;
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView == null || (viewC = recyclerView.C(view)) == null || this.f1250a.c.contains(viewC)) {
                return null;
            }
            return viewC;
        }

        public void r0(int i3, r rVar) {
            View viewW = w(i3);
            s0(i3);
            rVar.g(viewW);
        }

        public View s(int i3) {
            int iX = x();
            for (int i5 = 0; i5 < iX; i5++) {
                View viewW = w(i5);
                z zVarK = RecyclerView.K(viewW);
                if (zVarK != null && zVarK.e() == i3 && !zVarK.t() && (this.f1251b.f1210i0.g || !zVarK.l())) {
                    return viewW;
                }
            }
            return null;
        }

        public void s0(int i3) {
            androidx.recyclerview.widget.b bVar;
            int iF;
            View viewA;
            if (w(i3) == null || (viewA = ((androidx.recyclerview.widget.v) bVar.f1368a).a((iF = (bVar = this.f1250a).f(i3)))) == null) {
                return;
            }
            if (bVar.f1369b.f(iF)) {
                bVar.l(viewA);
            }
            ((androidx.recyclerview.widget.v) bVar.f1368a).c(iF);
        }

        public abstract m t();

        /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean t0(RecyclerView recyclerView, View view, Rect rect, boolean z4, boolean z5) {
            boolean z6;
            int[] iArr = new int[2];
            int iN = N();
            int iP = P();
            int iO = this.f1260n - O();
            int iM = this.o - M();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i3 = left - iN;
            int iMin = Math.min(0, i3);
            int i5 = top - iP;
            int iMin2 = Math.min(0, i5);
            int i6 = iWidth - iO;
            int iMax = Math.max(0, i6);
            int iMax2 = Math.max(0, iHeight - iM);
            if (J() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i3, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i6);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i5, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            int i7 = iArr[0];
            int i8 = iArr[1];
            if (z5) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild == null) {
                    z6 = false;
                    if (z6) {
                    }
                } else {
                    int iN2 = N();
                    int iP2 = P();
                    int iO2 = this.f1260n - O();
                    int iM2 = this.o - M();
                    Rect rect2 = this.f1251b.f1216m;
                    B(focusedChild, rect2);
                    if (rect2.left - i7 < iO2 && rect2.right - i7 > iN2 && rect2.top - i8 < iM2 && rect2.bottom - i8 > iP2) {
                        z6 = true;
                    }
                    if (z6) {
                    }
                }
            } else if (i7 != 0 || i8 != 0) {
                if (z4) {
                    recyclerView.scrollBy(i7, i8);
                } else {
                    recyclerView.g0(i7, i8, null, Integer.MIN_VALUE, false);
                }
                return true;
            }
            return false;
        }

        public m u(Context context, AttributeSet attributeSet) {
            return new m(context, attributeSet);
        }

        public void u0() {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public m v(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof m ? new m((m) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new m((ViewGroup.MarginLayoutParams) layoutParams) : new m(layoutParams);
        }

        public int v0(int i3, r rVar, w wVar) {
            return 0;
        }

        public View w(int i3) {
            androidx.recyclerview.widget.b bVar = this.f1250a;
            if (bVar == null) {
                return null;
            }
            return ((androidx.recyclerview.widget.v) bVar.f1368a).a(bVar.f(i3));
        }

        public void w0(int i3) {
        }

        public int x() {
            androidx.recyclerview.widget.b bVar = this.f1250a;
            if (bVar != null) {
                return bVar.e();
            }
            return 0;
        }

        public int x0(int i3, r rVar, w wVar) {
            return 0;
        }

        public void y0(RecyclerView recyclerView) {
            z0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public int z(r rVar, w wVar) {
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView == null || recyclerView.f1220p == null || !e()) {
                return 1;
            }
            return this.f1251b.f1220p.a();
        }

        public void z0(int i3, int i5) {
            this.f1260n = View.MeasureSpec.getSize(i3);
            int mode = View.MeasureSpec.getMode(i3);
            this.l = mode;
            if (mode == 0 && !RecyclerView.A0) {
                this.f1260n = 0;
            }
            this.o = View.MeasureSpec.getSize(i5);
            int mode2 = View.MeasureSpec.getMode(i5);
            this.f1259m = mode2;
            if (mode2 != 0 || RecyclerView.A0) {
                return;
            }
            this.o = 0;
        }
    }

    public static class m extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public z f1266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f1267b;
        public boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1268d;

        public m(int i3, int i5) {
            super(i3, i5);
            this.f1267b = new Rect();
            this.c = true;
            this.f1268d = false;
        }

        public m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1267b = new Rect();
            this.c = true;
            this.f1268d = false;
        }

        public m(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1267b = new Rect();
            this.c = true;
            this.f1268d = false;
        }

        public m(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1267b = new Rect();
            this.c = true;
            this.f1268d = false;
        }

        public m(m mVar) {
            super((ViewGroup.LayoutParams) mVar);
            this.f1267b = new Rect();
            this.c = true;
            this.f1268d = false;
        }

        public int a() {
            return this.f1266a.e();
        }

        public boolean b() {
            return this.f1266a.o();
        }

        public boolean c() {
            return this.f1266a.l();
        }
    }

    public static abstract class n {
    }

    public interface o {
        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z4);
    }

    public static abstract class p {
        public void a(RecyclerView recyclerView, int i3) {
        }

        public void b(RecyclerView recyclerView, int i3, int i5) {
        }
    }

    public static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SparseArray<a> f1269a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1270b = 0;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<z> f1271a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1272b = 5;
            public long c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f1273d = 0;
        }

        public final a a(int i3) {
            a aVar = this.f1269a.get(i3);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f1269a.put(i3, aVar2);
            return aVar2;
        }

        public long b(long j3, long j5) {
            if (j3 == 0) {
                return j5;
            }
            return (j5 / 4) + ((j3 / 4) * 3);
        }
    }

    public final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<z> f1274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<z> f1275b;
        public final ArrayList<z> c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<z> f1276d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1277e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1278f;
        public q g;

        public r() {
            ArrayList<z> arrayList = new ArrayList<>();
            this.f1274a = arrayList;
            this.f1275b = null;
            this.c = new ArrayList<>();
            this.f1276d = Collections.unmodifiableList(arrayList);
            this.f1277e = 2;
            this.f1278f = 2;
        }

        public void a(z zVar, boolean z4) {
            RecyclerView.k(zVar);
            View view = zVar.f1310a;
            androidx.recyclerview.widget.x xVar = RecyclerView.this.f1221p0;
            if (xVar != null) {
                x.a aVar = xVar.f1480e;
                g0.o.t(view, aVar instanceof x.a ? aVar.f1482e.remove(view) : null);
            }
            if (z4) {
                s sVar = RecyclerView.this.f1223r;
                if (sVar != null) {
                    sVar.a(zVar);
                }
                RecyclerView recyclerView = RecyclerView.this;
                d dVar = recyclerView.f1220p;
                if (recyclerView.f1210i0 != null) {
                    recyclerView.f1213k.g(zVar);
                }
            }
            zVar.f1323r = null;
            q qVarD = d();
            Objects.requireNonNull(qVarD);
            int i3 = zVar.f1314f;
            ArrayList<z> arrayList = qVarD.a(i3).f1271a;
            if (qVarD.f1269a.get(i3).f1272b <= arrayList.size()) {
                return;
            }
            zVar.q();
            arrayList.add(zVar);
        }

        public void b() {
            this.f1274a.clear();
            e();
        }

        public int c(int i3) {
            if (i3 >= 0 && i3 < RecyclerView.this.f1210i0.b()) {
                RecyclerView recyclerView = RecyclerView.this;
                return !recyclerView.f1210i0.g ? i3 : recyclerView.f1209i.f(i3, 0);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("invalid position ");
            sb.append(i3);
            sb.append(". State item count is ");
            sb.append(RecyclerView.this.f1210i0.b());
            throw new IndexOutOfBoundsException(androidx.activity.result.a.e(RecyclerView.this, sb));
        }

        public q d() {
            if (this.g == null) {
                this.g = new q();
            }
            return this.g;
        }

        public void e() {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                f(size);
            }
            this.c.clear();
            if (RecyclerView.B0) {
                m.b bVar = RecyclerView.this.f1208h0;
                int[] iArr = bVar.c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                bVar.f1454d = 0;
            }
        }

        public void f(int i3) {
            a(this.c.get(i3), true);
            this.c.remove(i3);
        }

        public void g(View view) {
            z zVarK = RecyclerView.K(view);
            if (zVarK.n()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (zVarK.m()) {
                zVarK.f1320n.k(zVarK);
            } else if (zVarK.u()) {
                zVarK.d();
            }
            h(zVarK);
            if (RecyclerView.this.N == null || zVarK.k()) {
                return;
            }
            RecyclerView.this.N.e(zVarK);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void h(z zVar) {
            boolean z4;
            boolean z5;
            if (zVar.m() || zVar.f1310a.getParent() != null) {
                StringBuilder sbL = androidx.activity.result.a.l("Scrapped or attached views may not be recycled. isScrap:");
                sbL.append(zVar.m());
                sbL.append(" isAttached:");
                sbL.append(zVar.f1310a.getParent() != null);
                throw new IllegalArgumentException(androidx.activity.result.a.e(RecyclerView.this, sbL));
            }
            if (zVar.n()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb.append(zVar);
                throw new IllegalArgumentException(androidx.activity.result.a.e(RecyclerView.this, sb));
            }
            if (zVar.t()) {
                throw new IllegalArgumentException(androidx.activity.result.a.e(RecyclerView.this, androidx.activity.result.a.l("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
            }
            if ((zVar.f1317j & 16) == 0) {
                View view = zVar.f1310a;
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                z4 = view.hasTransientState();
            }
            d dVar = RecyclerView.this.f1220p;
            if (zVar.k()) {
                if (this.f1278f <= 0 || zVar.g(526)) {
                    z5 = false;
                } else {
                    int size = this.c.size();
                    if (size >= this.f1278f && size > 0) {
                        f(0);
                        size--;
                    }
                    if (RecyclerView.B0 && size > 0 && !RecyclerView.this.f1208h0.c(zVar.c)) {
                        do {
                            size--;
                            if (size < 0) {
                                break;
                            }
                        } while (RecyclerView.this.f1208h0.c(this.c.get(size).c));
                        size++;
                    }
                    this.c.add(size, zVar);
                    z5 = true;
                }
                if (!z5) {
                    a(zVar, true);
                }
                RecyclerView.this.f1213k.g(zVar);
                if (z5 && !z && z4) {
                    zVar.f1323r = null;
                    return;
                }
                return;
            }
            z5 = false;
            z = false;
            RecyclerView.this.f1213k.g(zVar);
            if (z5) {
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void i(View view) {
            ArrayList<z> arrayList;
            boolean z4;
            boolean z5;
            z zVarK = RecyclerView.K(view);
            if (!zVarK.g(12) && zVarK.o()) {
                i iVar = RecyclerView.this.N;
                if (iVar != null) {
                    androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) iVar;
                    if (zVarK.f().isEmpty()) {
                        if (!(!kVar.g || zVarK.j())) {
                            z5 = false;
                        }
                        if (!z5) {
                        }
                        if (z4) {
                        }
                    } else {
                        z5 = true;
                        z4 = !z5;
                        if (z4) {
                            if (this.f1275b == null) {
                                this.f1275b = new ArrayList<>();
                            }
                            zVarK.f1320n = this;
                            zVarK.o = true;
                            arrayList = this.f1275b;
                        }
                    }
                }
            } else {
                if (zVarK.j() && !zVarK.l() && !RecyclerView.this.f1220p.f1241b) {
                    throw new IllegalArgumentException(androidx.activity.result.a.e(RecyclerView.this, androidx.activity.result.a.l("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
                }
                zVarK.f1320n = this;
                zVarK.o = false;
                arrayList = this.f1274a;
            }
            arrayList.add(zVarK);
        }

        /* JADX WARN: Removed duplicated region for block: B:108:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x01fe  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x0248  */
        /* JADX WARN: Removed duplicated region for block: B:182:0x033b  */
        /* JADX WARN: Removed duplicated region for block: B:220:0x0412  */
        /* JADX WARN: Removed duplicated region for block: B:226:0x0436  */
        /* JADX WARN: Removed duplicated region for block: B:228:0x043c  */
        /* JADX WARN: Removed duplicated region for block: B:235:0x044c  */
        /* JADX WARN: Removed duplicated region for block: B:281:0x0531  */
        /* JADX WARN: Removed duplicated region for block: B:282:0x0538  */
        /* JADX WARN: Removed duplicated region for block: B:289:0x0554 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x018a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public z j(int i3, boolean z4, long j3) {
            z zVarK;
            boolean z5;
            boolean z6;
            ViewGroup.LayoutParams layoutParams;
            m mVar;
            ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
            RecyclerView recyclerViewF;
            z zVarRemove;
            z zVar;
            View view;
            boolean z7;
            int size;
            int iF;
            if (i3 < 0 || i3 >= RecyclerView.this.f1210i0.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Invalid item position ");
                sb.append(i3);
                sb.append("(");
                sb.append(i3);
                sb.append("). Item count:");
                sb.append(RecyclerView.this.f1210i0.b());
                throw new IndexOutOfBoundsException(androidx.activity.result.a.e(RecyclerView.this, sb));
            }
            boolean z8 = false;
            if (RecyclerView.this.f1210i0.g) {
                ArrayList<z> arrayList = this.f1275b;
                if (arrayList == null || (size = arrayList.size()) == 0) {
                    zVarK = null;
                    z5 = zVarK == null;
                } else {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            RecyclerView recyclerView = RecyclerView.this;
                            if (recyclerView.f1220p.f1241b && (iF = recyclerView.f1209i.f(i3, 0)) > 0 && iF < RecyclerView.this.f1220p.a()) {
                                long jB = RecyclerView.this.f1220p.b(iF);
                                for (int i6 = 0; i6 < size; i6++) {
                                    z zVar2 = this.f1275b.get(i6);
                                    if (!zVar2.u() && zVar2.f1313e == jB) {
                                        zVar2.b(32);
                                        zVarK = zVar2;
                                        break;
                                    }
                                }
                            }
                        } else {
                            zVarK = this.f1275b.get(i5);
                            if (!zVarK.u() && zVarK.e() == i3) {
                                zVarK.b(32);
                                break;
                            }
                            i5++;
                        }
                    }
                    zVarK = null;
                    if (zVarK == null) {
                    }
                }
                if (zVarK == null) {
                    int size2 = this.f1274a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        zVar = this.f1274a.get(i7);
                        if (!zVar.u() && zVar.e() == i3 && !zVar.j() && (RecyclerView.this.f1210i0.g || !zVar.l())) {
                            zVar.b(32);
                            break;
                        }
                    }
                    if (!z4) {
                        androidx.recyclerview.widget.b bVar = RecyclerView.this.f1211j;
                        int size3 = bVar.c.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size3) {
                                view = null;
                                break;
                            }
                            view = bVar.c.get(i8);
                            Objects.requireNonNull((androidx.recyclerview.widget.v) bVar.f1368a);
                            z zVarK2 = RecyclerView.K(view);
                            if (zVarK2.e() == i3 && !zVarK2.j() && !zVarK2.l()) {
                                break;
                            }
                            i8++;
                        }
                        if (view != null) {
                            zVarK = RecyclerView.K(view);
                            androidx.recyclerview.widget.b bVar2 = RecyclerView.this.f1211j;
                            int iIndexOfChild = ((androidx.recyclerview.widget.v) bVar2.f1368a).f1477a.indexOfChild(view);
                            if (iIndexOfChild < 0) {
                                throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                            }
                            if (!bVar2.f1369b.d(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                            }
                            bVar2.f1369b.a(iIndexOfChild);
                            bVar2.l(view);
                            int iJ = RecyclerView.this.f1211j.j(view);
                            if (iJ == -1) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("layout index should not be -1 after unhiding a view:");
                                sb2.append(zVarK);
                                throw new IllegalStateException(androidx.activity.result.a.e(RecyclerView.this, sb2));
                            }
                            RecyclerView.this.f1211j.c(iJ);
                            i(view);
                            zVarK.b(8224);
                        } else {
                            int size4 = this.c.size();
                            for (int i9 = 0; i9 < size4; i9++) {
                                zVar = this.c.get(i9);
                                if (!zVar.j() && zVar.e() == i3 && !zVar.h()) {
                                    if (!z4) {
                                        this.c.remove(i9);
                                    }
                                    zVarK = zVar;
                                }
                            }
                            zVarK = null;
                        }
                        if (zVarK != null) {
                            if (zVarK.l()) {
                                z7 = RecyclerView.this.f1210i0.g;
                            } else {
                                int i10 = zVarK.c;
                                if (i10 < 0 || i10 >= RecyclerView.this.f1220p.a()) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("Inconsistency detected. Invalid view holder adapter position");
                                    sb3.append(zVarK);
                                    throw new IndexOutOfBoundsException(androidx.activity.result.a.e(RecyclerView.this, sb3));
                                }
                                RecyclerView recyclerView2 = RecyclerView.this;
                                if (!recyclerView2.f1210i0.g) {
                                    Objects.requireNonNull(recyclerView2.f1220p);
                                    if (zVarK.f1314f != 0) {
                                        z7 = false;
                                    } else {
                                        d dVar = RecyclerView.this.f1220p;
                                        if (!dVar.f1241b || zVarK.f1313e == dVar.b(zVarK.c)) {
                                            z7 = true;
                                        }
                                    }
                                }
                            }
                            if (z7) {
                                z5 = true;
                            } else {
                                if (!z4) {
                                    zVarK.b(4);
                                    if (zVarK.m()) {
                                        RecyclerView.this.removeDetachedView(zVarK.f1310a, false);
                                        zVarK.f1320n.k(zVarK);
                                    } else if (zVarK.u()) {
                                        zVarK.d();
                                    }
                                    h(zVarK);
                                }
                                zVarK = null;
                            }
                        }
                    }
                }
                if (zVarK == null) {
                    int iF2 = RecyclerView.this.f1209i.f(i3, 0);
                    if (iF2 < 0 || iF2 >= RecyclerView.this.f1220p.a()) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Inconsistency detected. Invalid item position ");
                        sb4.append(i3);
                        sb4.append("(offset:");
                        sb4.append(iF2);
                        sb4.append(").state:");
                        sb4.append(RecyclerView.this.f1210i0.b());
                        throw new IndexOutOfBoundsException(androidx.activity.result.a.e(RecyclerView.this, sb4));
                    }
                    Objects.requireNonNull(RecyclerView.this.f1220p);
                    d dVar2 = RecyclerView.this.f1220p;
                    if (dVar2.f1241b) {
                        long jB2 = dVar2.b(iF2);
                        int size5 = this.f1274a.size() - 1;
                        while (true) {
                            if (size5 >= 0) {
                                z zVar3 = this.f1274a.get(size5);
                                if (zVar3.f1313e == jB2 && !zVar3.u()) {
                                    if (zVar3.f1314f == 0) {
                                        zVar3.b(32);
                                        if (zVar3.l() && !RecyclerView.this.f1210i0.g) {
                                            zVar3.r(2, 14);
                                        }
                                        zVarK = zVar3;
                                    } else if (!z4) {
                                        this.f1274a.remove(size5);
                                        RecyclerView.this.removeDetachedView(zVar3.f1310a, false);
                                        z zVarK3 = RecyclerView.K(zVar3.f1310a);
                                        zVarK3.f1320n = null;
                                        zVarK3.o = false;
                                        zVarK3.d();
                                        h(zVarK3);
                                    }
                                }
                                size5--;
                            } else {
                                int size6 = this.c.size() - 1;
                                while (true) {
                                    if (size6 < 0) {
                                        break;
                                    }
                                    zVarK = this.c.get(size6);
                                    if (zVarK.f1313e == jB2 && !zVarK.h()) {
                                        if (zVarK.f1314f != 0) {
                                            if (!z4) {
                                                f(size6);
                                                break;
                                            }
                                        } else if (!z4) {
                                            this.c.remove(size6);
                                        }
                                    }
                                    size6--;
                                }
                                zVarK = null;
                            }
                        }
                        if (zVarK != null) {
                            zVarK.c = iF2;
                            z5 = true;
                        }
                    }
                    if (zVarK == null) {
                        q.a aVar = d().f1269a.get(0);
                        if (aVar == null || aVar.f1271a.isEmpty()) {
                            zVarRemove = null;
                            if (zVarRemove != null) {
                                zVarRemove.q();
                                int[] iArr = RecyclerView.f1198z0;
                            }
                            zVarK = zVarRemove;
                        } else {
                            ArrayList<z> arrayList2 = aVar.f1271a;
                            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                                if (!arrayList2.get(size7).h()) {
                                    zVarRemove = arrayList2.remove(size7);
                                    break;
                                }
                            }
                            zVarRemove = null;
                            if (zVarRemove != null) {
                            }
                            zVarK = zVarRemove;
                        }
                    }
                    if (zVarK == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j3 != Long.MAX_VALUE) {
                            long j5 = this.g.a(0).c;
                            if (!(j5 == 0 || j5 + nanoTime < j3)) {
                                return null;
                            }
                        }
                        RecyclerView recyclerView3 = RecyclerView.this;
                        d dVar3 = recyclerView3.f1220p;
                        Objects.requireNonNull(dVar3);
                        try {
                            int i11 = c0.b.f1718a;
                            Trace.beginSection("RV CreateView");
                            z zVarD = dVar3.d(recyclerView3, 0);
                            if (zVarD.f1310a.getParent() != null) {
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            }
                            zVarD.f1314f = 0;
                            Trace.endSection();
                            if (RecyclerView.B0 && (recyclerViewF = RecyclerView.F(zVarD.f1310a)) != null) {
                                zVarD.f1311b = new WeakReference<>(recyclerViewF);
                            }
                            long nanoTime2 = RecyclerView.this.getNanoTime();
                            q qVar = this.g;
                            long j6 = nanoTime2 - nanoTime;
                            q.a aVarA = qVar.a(0);
                            aVarA.c = qVar.b(aVarA.c, j6);
                            zVarK = zVarD;
                        } catch (Throwable th) {
                            int i12 = c0.b.f1718a;
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
                if (z5 && !RecyclerView.this.f1210i0.g && zVarK.g(8192)) {
                    zVarK.r(0, 8192);
                    if (RecyclerView.this.f1210i0.f1300j) {
                        i.b(zVarK);
                        i iVar = RecyclerView.this.N;
                        zVarK.f();
                        RecyclerView.this.Y(zVarK, iVar.h(zVarK));
                    }
                }
                if (RecyclerView.this.f1210i0.g || !zVarK.i()) {
                    if (!zVarK.i()) {
                        int iF3 = RecyclerView.this.f1209i.f(i3, 0);
                        RecyclerView recyclerView4 = RecyclerView.this;
                        zVarK.f1323r = recyclerView4;
                        int i13 = zVarK.f1314f;
                        long nanoTime3 = recyclerView4.getNanoTime();
                        if (j3 != Long.MAX_VALUE) {
                            long j7 = this.g.a(i13).f1273d;
                            if (!(j7 == 0 || j7 + nanoTime3 < j3)) {
                            }
                        }
                        d dVar4 = RecyclerView.this.f1220p;
                        Objects.requireNonNull(dVar4);
                        zVarK.c = iF3;
                        if (dVar4.f1241b) {
                            zVarK.f1313e = dVar4.b(iF3);
                        }
                        zVarK.r(1, 519);
                        int i14 = c0.b.f1718a;
                        Trace.beginSection("RV OnBindView");
                        zVarK.f();
                        dVar4.c(zVarK, iF3);
                        List<Object> list = zVarK.f1318k;
                        if (list != null) {
                            list.clear();
                        }
                        zVarK.f1317j &= -1025;
                        ViewGroup.LayoutParams layoutParams2 = zVarK.f1310a.getLayoutParams();
                        if (layoutParams2 instanceof m) {
                            ((m) layoutParams2).c = true;
                        }
                        Trace.endSection();
                        long nanoTime4 = RecyclerView.this.getNanoTime();
                        q qVar2 = this.g;
                        long j8 = nanoTime4 - nanoTime3;
                        q.a aVarA2 = qVar2.a(zVarK.f1314f);
                        aVarA2.f1273d = qVar2.b(aVarA2.f1273d, j8);
                        AccessibilityManager accessibilityManager = RecyclerView.this.D;
                        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                            View view2 = zVarK.f1310a;
                            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                            if (view2.getImportantForAccessibility() == 0) {
                                view2.setImportantForAccessibility(1);
                            }
                            androidx.recyclerview.widget.x xVar = RecyclerView.this.f1221p0;
                            if (xVar != null) {
                                x.a aVar2 = xVar.f1480e;
                                if (aVar2 instanceof x.a) {
                                    Objects.requireNonNull(aVar2);
                                    g0.a aVarG = g0.o.g(view2);
                                    if (aVarG != null && aVarG != aVar2) {
                                        aVar2.f1482e.put(view2, aVarG);
                                    }
                                }
                                g0.o.t(view2, aVar2);
                            }
                        }
                        if (RecyclerView.this.f1210i0.g) {
                            zVarK.g = i3;
                        }
                        z6 = true;
                    } else if (((zVarK.f1317j & 2) != 0) || zVarK.j()) {
                    }
                    layoutParams = zVarK.f1310a.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParamsGenerateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                    } else {
                        if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                            mVar = (m) layoutParams;
                            mVar.f1266a = zVarK;
                            if (z5 && z6) {
                                z8 = true;
                            }
                            mVar.f1268d = z8;
                            return zVarK;
                        }
                        layoutParamsGenerateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                    }
                    mVar = (m) layoutParamsGenerateLayoutParams;
                    zVarK.f1310a.setLayoutParams(mVar);
                    mVar.f1266a = zVarK;
                    if (z5) {
                        z8 = true;
                    }
                    mVar.f1268d = z8;
                    return zVarK;
                }
                zVarK.g = i3;
                z6 = false;
                layoutParams = zVarK.f1310a.getLayoutParams();
                if (layoutParams == null) {
                }
                mVar = (m) layoutParamsGenerateLayoutParams;
                zVarK.f1310a.setLayoutParams(mVar);
                mVar.f1266a = zVarK;
                if (z5) {
                }
                mVar.f1268d = z8;
                return zVarK;
            }
            zVarK = null;
            if (zVarK == null) {
            }
            if (zVarK == null) {
            }
            if (z5) {
                zVarK.r(0, 8192);
                if (RecyclerView.this.f1210i0.f1300j) {
                }
            }
            if (RecyclerView.this.f1210i0.g) {
                if (!zVarK.i()) {
                }
            }
            layoutParams = zVarK.f1310a.getLayoutParams();
            if (layoutParams == null) {
            }
            mVar = (m) layoutParamsGenerateLayoutParams;
            zVarK.f1310a.setLayoutParams(mVar);
            mVar.f1266a = zVarK;
            if (z5) {
            }
            mVar.f1268d = z8;
            return zVarK;
        }

        public void k(z zVar) {
            (zVar.o ? this.f1275b : this.f1274a).remove(zVar);
            zVar.f1320n = null;
            zVar.o = false;
            zVar.d();
        }

        public void l() {
            l lVar = RecyclerView.this.f1222q;
            this.f1278f = this.f1277e + (lVar != null ? lVar.f1257j : 0);
            for (int size = this.c.size() - 1; size >= 0 && this.c.size() > this.f1278f; size--) {
                f(size);
            }
        }
    }

    public interface s {
        void a(z zVar);
    }

    public class t extends f {
        public t() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public void a() {
            RecyclerView.this.i(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f1210i0.f1297f = true;
            recyclerView.X(true);
            if (RecyclerView.this.f1209i.g()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }
    }

    public static class u extends l0.a {
        public static final Parcelable.Creator<u> CREATOR = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Parcelable f1281h;

        public static class a implements Parcelable.ClassLoaderCreator<u> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new u(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new u[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public u createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new u(parcel, classLoader);
            }
        }

        public u(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1281h = parcel.readParcelable(classLoader == null ? l.class.getClassLoader() : classLoader);
        }

        public u(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3373f, i3);
            parcel.writeParcelable(this.f1281h, 0);
        }
    }

    public static abstract class v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f1283b;
        public l c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1284d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1285e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f1286f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1287h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1282a = -1;
        public final a g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1288a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1289b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f1290d = -1;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public boolean f1292f = false;
            public int g = 0;
            public int c = Integer.MIN_VALUE;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Interpolator f1291e = null;

            public a(int i3, int i5) {
                this.f1288a = i3;
                this.f1289b = i5;
            }

            public void a(RecyclerView recyclerView) {
                int i3 = this.f1290d;
                if (i3 >= 0) {
                    this.f1290d = -1;
                    recyclerView.P(i3);
                    this.f1292f = false;
                    return;
                }
                if (!this.f1292f) {
                    this.g = 0;
                    return;
                }
                Interpolator interpolator = this.f1291e;
                if (interpolator != null && this.c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                int i5 = this.c;
                if (i5 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                recyclerView.f1205f0.b(this.f1288a, this.f1289b, i5, interpolator);
                int i6 = this.g + 1;
                this.g = i6;
                if (i6 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f1292f = false;
            }

            public void b(int i3, int i5, int i6, Interpolator interpolator) {
                this.f1288a = i3;
                this.f1289b = i5;
                this.c = i6;
                this.f1291e = interpolator;
                this.f1292f = true;
            }
        }

        public interface b {
            PointF a(int i3);
        }

        public PointF a(int i3) {
            Object obj = this.c;
            if (obj instanceof b) {
                return ((b) obj).a(i3);
            }
            StringBuilder sbL = androidx.activity.result.a.l("You should override computeScrollVectorForPosition when the LayoutManager does not implement ");
            sbL.append(b.class.getCanonicalName());
            Log.w("RecyclerView", sbL.toString());
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void b(int i3, int i5) {
            PointF pointFA;
            RecyclerView recyclerView = this.f1283b;
            if (this.f1282a == -1 || recyclerView == null) {
                d();
            }
            if (this.f1284d && this.f1286f == null && this.c != null && (pointFA = a(this.f1282a)) != null) {
                float f5 = pointFA.x;
                if (f5 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.d0((int) Math.signum(f5), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f1284d = false;
            View view = this.f1286f;
            if (view != null) {
                Objects.requireNonNull(this.f1283b);
                z zVarK = RecyclerView.K(view);
                if ((zVarK != null ? zVarK.e() : -1) == this.f1282a) {
                    c(this.f1286f, recyclerView.f1210i0, this.g);
                    this.g.a(recyclerView);
                    d();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f1286f = null;
                }
            }
            if (this.f1285e) {
                w wVar = recyclerView.f1210i0;
                a aVar = this.g;
                androidx.recyclerview.widget.o oVar = (androidx.recyclerview.widget.o) this;
                if (oVar.f1283b.f1222q.x() == 0) {
                    oVar.d();
                } else {
                    int i6 = oVar.o;
                    int i7 = i6 - i3;
                    if (i6 * i7 <= 0) {
                        i7 = 0;
                    }
                    oVar.o = i7;
                    int i8 = oVar.f1471p;
                    int i9 = i8 - i5;
                    if (i8 * i9 <= 0) {
                        i9 = 0;
                    }
                    oVar.f1471p = i9;
                    if (i7 == 0 && i9 == 0) {
                        PointF pointFA2 = oVar.a(oVar.f1282a);
                        if (pointFA2 != null) {
                            if (pointFA2.x == 0.0f && pointFA2.y == 0.0f) {
                                aVar.f1290d = oVar.f1282a;
                                oVar.d();
                            } else {
                                float f6 = pointFA2.y;
                                float fSqrt = (float) Math.sqrt((f6 * f6) + (r9 * r9));
                                float f7 = pointFA2.x / fSqrt;
                                pointFA2.x = f7;
                                float f8 = pointFA2.y / fSqrt;
                                pointFA2.y = f8;
                                oVar.f1468k = pointFA2;
                                oVar.o = (int) (f7 * 10000.0f);
                                oVar.f1471p = (int) (f8 * 10000.0f);
                                aVar.b((int) (oVar.o * 1.2f), (int) (oVar.f1471p * 1.2f), (int) (oVar.g(10000) * 1.2f), oVar.f1466i);
                            }
                        }
                    }
                }
                a aVar2 = this.g;
                boolean z4 = aVar2.f1290d >= 0;
                aVar2.a(recyclerView);
                if (z4 && this.f1285e) {
                    this.f1284d = true;
                    recyclerView.f1205f0.a();
                }
            }
        }

        public abstract void c(View view, w wVar, a aVar);

        public final void d() {
            if (this.f1285e) {
                this.f1285e = false;
                androidx.recyclerview.widget.o oVar = (androidx.recyclerview.widget.o) this;
                oVar.f1471p = 0;
                oVar.o = 0;
                oVar.f1468k = null;
                this.f1283b.f1210i0.f1293a = -1;
                this.f1286f = null;
                this.f1282a = -1;
                this.f1284d = false;
                l lVar = this.c;
                if (lVar.f1253e == this) {
                    lVar.f1253e = null;
                }
                this.c = null;
                this.f1283b = null;
            }
        }
    }

    public static class w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1293a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1294b = 0;
        public int c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1295d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1296e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1297f = false;
        public boolean g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1298h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1299i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1300j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1301k = false;
        public int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f1302m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1303n;

        public void a(int i3) {
            if ((this.f1295d & i3) != 0) {
                return;
            }
            StringBuilder sbL = androidx.activity.result.a.l("Layout state should be one of ");
            sbL.append(Integer.toBinaryString(i3));
            sbL.append(" but it is ");
            sbL.append(Integer.toBinaryString(this.f1295d));
            throw new IllegalStateException(sbL.toString());
        }

        public int b() {
            return this.g ? this.f1294b - this.c : this.f1296e;
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("State{mTargetPosition=");
            sbL.append(this.f1293a);
            sbL.append(", mData=");
            sbL.append((Object) null);
            sbL.append(", mItemCount=");
            sbL.append(this.f1296e);
            sbL.append(", mIsMeasuring=");
            sbL.append(this.f1299i);
            sbL.append(", mPreviousLayoutItemCount=");
            sbL.append(this.f1294b);
            sbL.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sbL.append(this.c);
            sbL.append(", mStructureChanged=");
            sbL.append(this.f1297f);
            sbL.append(", mInPreLayout=");
            sbL.append(this.g);
            sbL.append(", mRunSimpleAnimations=");
            sbL.append(this.f1300j);
            sbL.append(", mRunPredictiveAnimations=");
            sbL.append(this.f1301k);
            sbL.append('}');
            return sbL.toString();
        }
    }

    public static abstract class x {
    }

    public class y implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1304f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public OverScroller f1305h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Interpolator f1306i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1307j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1308k;

        public y() {
            Interpolator interpolator = RecyclerView.D0;
            this.f1306i = interpolator;
            this.f1307j = false;
            this.f1308k = false;
            this.f1305h = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public void a() {
            if (this.f1307j) {
                this.f1308k = true;
                return;
            }
            RecyclerView.this.removeCallbacks(this);
            RecyclerView recyclerView = RecyclerView.this;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            recyclerView.postOnAnimation(this);
        }

        public void b(int i3, int i5, int i6, Interpolator interpolator) {
            int iRound;
            if (i6 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i3);
                int iAbs2 = Math.abs(i5);
                boolean z4 = iAbs > iAbs2;
                int iSqrt = (int) Math.sqrt(0);
                int iSqrt2 = (int) Math.sqrt((i5 * i5) + (i3 * i3));
                RecyclerView recyclerView = RecyclerView.this;
                int width = z4 ? recyclerView.getWidth() : recyclerView.getHeight();
                int i7 = width / 2;
                float f5 = width;
                float f6 = i7;
                float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f5) - 0.5f) * 0.47123894f)) * f6) + f6;
                if (iSqrt > 0) {
                    iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
                } else {
                    if (!z4) {
                        iAbs = iAbs2;
                    }
                    iRound = (int) (((iAbs / f5) + 1.0f) * 300.0f);
                }
                i6 = Math.min(iRound, 2000);
            }
            int i8 = i6;
            if (interpolator == null) {
                interpolator = RecyclerView.D0;
            }
            if (this.f1306i != interpolator) {
                this.f1306i = interpolator;
                this.f1305h = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.g = 0;
            this.f1304f = 0;
            RecyclerView.this.setScrollState(2);
            this.f1305h.startScroll(0, 0, i3, i5, i8);
            if (Build.VERSION.SDK_INT < 23) {
                this.f1305h.computeScrollOffset();
            }
            a();
        }

        public void c() {
            RecyclerView.this.removeCallbacks(this);
            this.f1305h.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i3;
            int i5;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f1222q == null) {
                c();
                return;
            }
            this.f1308k = false;
            this.f1307j = true;
            recyclerView.n();
            OverScroller overScroller = this.f1305h;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i6 = currX - this.f1304f;
                int i7 = currY - this.g;
                this.f1304f = currX;
                this.g = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f1230v0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.t(i6, i7, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f1230v0;
                    i6 -= iArr2[0];
                    i7 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m(i6, i7);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f1220p != null) {
                    int[] iArr3 = recyclerView3.f1230v0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.d0(i6, i7, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f1230v0;
                    i5 = iArr4[0];
                    i3 = iArr4[1];
                    i6 -= i5;
                    i7 -= i3;
                    v vVar = recyclerView4.f1222q.f1253e;
                    if (vVar != null && !vVar.f1284d && vVar.f1285e) {
                        int iB = recyclerView4.f1210i0.b();
                        if (iB == 0) {
                            vVar.d();
                        } else {
                            if (vVar.f1282a >= iB) {
                                vVar.f1282a = iB - 1;
                            }
                            vVar.b(i5, i3);
                        }
                    }
                } else {
                    i3 = 0;
                    i5 = 0;
                }
                if (!RecyclerView.this.f1225s.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f1230v0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.u(i5, i3, i6, i7, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f1230v0;
                int i8 = i6 - iArr6[0];
                int i9 = i7 - iArr6[1];
                if (i5 != 0 || i3 != 0) {
                    recyclerView6.v(i5, i3);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z4 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i8 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i9 != 0));
                RecyclerView recyclerView7 = RecyclerView.this;
                v vVar2 = recyclerView7.f1222q.f1253e;
                if ((vVar2 != null && vVar2.f1284d) || !z4) {
                    a();
                    RecyclerView recyclerView8 = RecyclerView.this;
                    androidx.recyclerview.widget.m mVar = recyclerView8.f1206g0;
                    if (mVar != null) {
                        mVar.a(recyclerView8, i5, i3);
                    }
                } else {
                    if (recyclerView7.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i10 = i8 < 0 ? -currVelocity : i8 > 0 ? currVelocity : 0;
                        if (i9 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i9 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView recyclerView9 = RecyclerView.this;
                        Objects.requireNonNull(recyclerView9);
                        if (i10 < 0) {
                            recyclerView9.x();
                            if (recyclerView9.J.isFinished()) {
                                recyclerView9.J.onAbsorb(-i10);
                            }
                        } else if (i10 > 0) {
                            recyclerView9.y();
                            if (recyclerView9.L.isFinished()) {
                                recyclerView9.L.onAbsorb(i10);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView9.z();
                            if (recyclerView9.K.isFinished()) {
                                recyclerView9.K.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView9.w();
                            if (recyclerView9.M.isFinished()) {
                                recyclerView9.M.onAbsorb(currVelocity);
                            }
                        }
                        if (i10 != 0 || currVelocity != 0) {
                            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                            recyclerView9.postInvalidateOnAnimation();
                        }
                    }
                    if (RecyclerView.B0) {
                        m.b bVar = RecyclerView.this.f1208h0;
                        int[] iArr7 = bVar.c;
                        if (iArr7 != null) {
                            Arrays.fill(iArr7, -1);
                        }
                        bVar.f1454d = 0;
                    }
                }
            }
            v vVar3 = RecyclerView.this.f1222q.f1253e;
            if (vVar3 != null && vVar3.f1284d) {
                vVar3.b(0, 0);
            }
            this.f1307j = false;
            if (!this.f1308k) {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.k0(1);
            } else {
                RecyclerView.this.removeCallbacks(this);
                RecyclerView recyclerView10 = RecyclerView.this;
                WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2945a;
                recyclerView10.postOnAnimation(this);
            }
        }
    }

    public static abstract class z {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final List<Object> f1309s = Collections.emptyList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f1310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<RecyclerView> f1311b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1317j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public RecyclerView f1323r;
        public int c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1312d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1313e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1314f = -1;
        public int g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public z f1315h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public z f1316i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<Object> f1318k = null;
        public List<Object> l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1319m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public r f1320n = null;
        public boolean o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1321p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1322q = -1;

        public z(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f1310a = view;
        }

        public void a(Object obj) {
            if (obj == null) {
                b(1024);
                return;
            }
            if ((1024 & this.f1317j) == 0) {
                if (this.f1318k == null) {
                    ArrayList arrayList = new ArrayList();
                    this.f1318k = arrayList;
                    this.l = Collections.unmodifiableList(arrayList);
                }
                this.f1318k.add(obj);
            }
        }

        public void b(int i3) {
            this.f1317j = i3 | this.f1317j;
        }

        public void c() {
            this.f1312d = -1;
            this.g = -1;
        }

        public void d() {
            this.f1317j &= -33;
        }

        public final int e() {
            int i3 = this.g;
            return i3 == -1 ? this.c : i3;
        }

        public List<Object> f() {
            if ((this.f1317j & 1024) != 0) {
                return f1309s;
            }
            List<Object> list = this.f1318k;
            return (list == null || list.size() == 0) ? f1309s : this.l;
        }

        public boolean g(int i3) {
            return (i3 & this.f1317j) != 0;
        }

        public boolean h() {
            return (this.f1310a.getParent() == null || this.f1310a.getParent() == this.f1323r) ? false : true;
        }

        public boolean i() {
            return (this.f1317j & 1) != 0;
        }

        public boolean j() {
            return (this.f1317j & 4) != 0;
        }

        public final boolean k() {
            if ((this.f1317j & 16) == 0) {
                View view = this.f1310a;
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                if (!view.hasTransientState()) {
                    return true;
                }
            }
            return false;
        }

        public boolean l() {
            return (this.f1317j & 8) != 0;
        }

        public boolean m() {
            return this.f1320n != null;
        }

        public boolean n() {
            return (this.f1317j & 256) != 0;
        }

        public boolean o() {
            return (this.f1317j & 2) != 0;
        }

        public void p(int i3, boolean z4) {
            if (this.f1312d == -1) {
                this.f1312d = this.c;
            }
            if (this.g == -1) {
                this.g = this.c;
            }
            if (z4) {
                this.g += i3;
            }
            this.c += i3;
            if (this.f1310a.getLayoutParams() != null) {
                ((m) this.f1310a.getLayoutParams()).c = true;
            }
        }

        public void q() {
            this.f1317j = 0;
            this.c = -1;
            this.f1312d = -1;
            this.f1313e = -1L;
            this.g = -1;
            this.f1319m = 0;
            this.f1315h = null;
            this.f1316i = null;
            List<Object> list = this.f1318k;
            if (list != null) {
                list.clear();
            }
            this.f1317j &= -1025;
            this.f1321p = 0;
            this.f1322q = -1;
            RecyclerView.k(this);
        }

        public void r(int i3, int i5) {
            this.f1317j = (i3 & i5) | (this.f1317j & (~i5));
        }

        public final void s(boolean z4) {
            int i3;
            int i5 = this.f1319m;
            int i6 = z4 ? i5 - 1 : i5 + 1;
            this.f1319m = i6;
            if (i6 < 0) {
                this.f1319m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z4 && i6 == 1) {
                i3 = this.f1317j | 16;
            } else if (!z4 || i6 != 0) {
                return;
            } else {
                i3 = this.f1317j & (-17);
            }
            this.f1317j = i3;
        }

        public boolean t() {
            return (this.f1317j & 128) != 0;
        }

        public String toString() {
            StringBuilder sbA = p.g.a(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbA.append(Integer.toHexString(hashCode()));
            sbA.append(" position=");
            sbA.append(this.c);
            sbA.append(" id=");
            sbA.append(this.f1313e);
            sbA.append(", oldPos=");
            sbA.append(this.f1312d);
            sbA.append(", pLpos:");
            sbA.append(this.g);
            StringBuilder sb = new StringBuilder(sbA.toString());
            if (m()) {
                sb.append(" scrap ");
                sb.append(this.o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (j()) {
                sb.append(" invalid");
            }
            if (!i()) {
                sb.append(" unbound");
            }
            if ((this.f1317j & 2) != 0) {
                sb.append(" update");
            }
            if (l()) {
                sb.append(" removed");
            }
            if (t()) {
                sb.append(" ignored");
            }
            if (n()) {
                sb.append(" tmpDetached");
            }
            if (!k()) {
                StringBuilder sbL = androidx.activity.result.a.l(" not recyclable(");
                sbL.append(this.f1319m);
                sbL.append(")");
                sb.append(sbL.toString());
            }
            if ((this.f1317j & 512) != 0 || j()) {
                sb.append(" undefined adapter position");
            }
            if (this.f1310a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public boolean u() {
            return (this.f1317j & 32) != 0;
        }
    }

    static {
        A0 = Build.VERSION.SDK_INT >= 23;
        B0 = true;
        Class<?> cls = Integer.TYPE;
        C0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        D0 = new b();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.magicalstory.game2048.R.attr.recyclerViewStyle);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(1:53)(11:54|(1:57)|56|98|59|(1:61)(1:62)|63|96|64|65|70)|98|59|(0)(0)|63|96|64|65|70) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0274, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0277, code lost:
    
        r0 = r4.getConstructor(new java.lang.Class[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x027d, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x028c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x028d, code lost:
    
        r0.initCause(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02ad, code lost:
    
        throw new java.lang.IllegalStateException(r20.getPositionDescription() + ": Error creating LayoutManager " + r3, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0240 A[Catch: ClassCastException -> 0x02ae, IllegalAccessException -> 0x02cd, InstantiationException -> 0x02ec, InvocationTargetException -> 0x0309, ClassNotFoundException -> 0x0326, TryCatch #4 {ClassCastException -> 0x02ae, ClassNotFoundException -> 0x0326, IllegalAccessException -> 0x02cd, InstantiationException -> 0x02ec, InvocationTargetException -> 0x0309, blocks: (B:59:0x023a, B:61:0x0240, B:63:0x024d, B:64:0x0258, B:70:0x027e, B:68:0x0277, B:72:0x028d, B:73:0x02ad, B:62:0x0249), top: B:98:0x023a }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0249 A[Catch: ClassCastException -> 0x02ae, IllegalAccessException -> 0x02cd, InstantiationException -> 0x02ec, InvocationTargetException -> 0x0309, ClassNotFoundException -> 0x0326, TryCatch #4 {ClassCastException -> 0x02ae, ClassNotFoundException -> 0x0326, IllegalAccessException -> 0x02cd, InstantiationException -> 0x02ec, InvocationTargetException -> 0x0309, blocks: (B:59:0x023a, B:61:0x0240, B:63:0x024d, B:64:0x0258, B:70:0x027e, B:68:0x0277, B:72:0x028d, B:73:0x02ad, B:62:0x0249), top: B:98:0x023a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RecyclerView(Context context, AttributeSet attributeSet, int i3) {
        int i5;
        char c5;
        StringBuilder sb;
        String str;
        super(context, attributeSet, i3);
        this.f1204f = new t();
        this.g = new r();
        this.f1213k = new c0();
        this.f1216m = new Rect();
        this.f1218n = new Rect();
        this.o = new RectF();
        this.f1225s = new ArrayList<>();
        this.t = new ArrayList<>();
        this.f1235y = 0;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        this.I = new h();
        this.N = new androidx.recyclerview.widget.k();
        this.O = 0;
        this.P = -1;
        this.f1201c0 = Float.MIN_VALUE;
        this.f1202d0 = Float.MIN_VALUE;
        this.f1203e0 = true;
        this.f1205f0 = new y();
        this.f1208h0 = B0 ? new m.b() : null;
        this.f1210i0 = new w();
        this.f1215l0 = false;
        this.f1217m0 = false;
        this.n0 = new j();
        this.f1219o0 = false;
        this.f1224r0 = new int[2];
        this.f1227t0 = new int[2];
        this.f1229u0 = new int[2];
        this.f1230v0 = new int[2];
        this.f1232w0 = new ArrayList();
        this.f1234x0 = new a();
        this.f1236y0 = new c();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.V = viewConfiguration.getScaledTouchSlop();
        Method method = g0.p.f2955a;
        int i6 = Build.VERSION.SDK_INT;
        this.f1201c0 = i6 >= 26 ? viewConfiguration.getScaledHorizontalScrollFactor() : g0.p.a(viewConfiguration, context);
        this.f1202d0 = i6 >= 26 ? viewConfiguration.getScaledVerticalScrollFactor() : g0.p.a(viewConfiguration, context);
        this.f1199a0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1200b0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.N.f1242a = this.n0;
        this.f1209i = new androidx.recyclerview.widget.a(new androidx.recyclerview.widget.w(this));
        this.f1211j = new androidx.recyclerview.widget.b(new androidx.recyclerview.widget.v(this));
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        if ((i6 >= 26 ? getImportantForAutofill() : 0) == 0 && i6 >= 26) {
            setImportantForAutofill(8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.D = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.x(this));
        int[] iArr = v2.e.N;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        if (i6 >= 29) {
            i5 = 8;
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
        } else {
            i5 = 8;
        }
        String string = typedArrayObtainStyledAttributes.getString(i5);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.l = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(androidx.activity.result.a.e(this, androidx.activity.result.a.l("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            c5 = 2;
            new androidx.recyclerview.widget.l(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.magicalstory.game2048.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.magicalstory.game2048.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.magicalstory.game2048.R.dimen.fastscroll_margin));
        } else {
            c5 = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                try {
                    if (strTrim.charAt(0) == '.') {
                        sb = new StringBuilder();
                        sb.append(context.getPackageName());
                    } else {
                        if (!strTrim.contains(".")) {
                            sb = new StringBuilder();
                            sb.append(RecyclerView.class.getPackage().getName());
                            sb.append('.');
                        }
                        str = strTrim;
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, !isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(l.class);
                        Constructor constructor = clsAsSubclass.getConstructor(C0);
                        Object[] objArr = new Object[4];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[c5] = Integer.valueOf(i3);
                        objArr[3] = 0;
                        Object[] objArr2 = objArr;
                        constructor.setAccessible(true);
                        setLayoutManager((l) constructor.newInstance(objArr2));
                    }
                    Class<? extends U> clsAsSubclass2 = Class.forName(str, false, !isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(l.class);
                    Constructor constructor2 = clsAsSubclass2.getConstructor(C0);
                    Object[] objArr3 = new Object[4];
                    objArr3[0] = context;
                    objArr3[1] = attributeSet;
                    objArr3[c5] = Integer.valueOf(i3);
                    objArr3[3] = 0;
                    Object[] objArr22 = objArr3;
                    constructor2.setAccessible(true);
                    setLayoutManager((l) constructor2.newInstance(objArr22));
                } catch (ClassCastException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e5);
                } catch (ClassNotFoundException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e6);
                } catch (IllegalAccessException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e7);
                } catch (InstantiationException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e8);
                } catch (InvocationTargetException e9) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e9);
                }
                sb.append(strTrim);
                strTrim = sb.toString();
                str = strTrim;
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        int[] iArr2 = f1198z0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        if (i7 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i3, 0);
        }
        boolean z4 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z4);
    }

    public static RecyclerView F(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            RecyclerView recyclerViewF = F(viewGroup.getChildAt(i3));
            if (recyclerViewF != null) {
                return recyclerViewF;
            }
        }
        return null;
    }

    public static z K(View view) {
        if (view == null) {
            return null;
        }
        return ((m) view.getLayoutParams()).f1266a;
    }

    private g0.g getScrollingChildHelper() {
        if (this.f1226s0 == null) {
            this.f1226s0 = new g0.g(this);
        }
        return this.f1226s0;
    }

    public static void k(z zVar) {
        WeakReference<RecyclerView> weakReference = zVar.f1311b;
        if (weakReference != null) {
            Object parent = weakReference.get();
            while (true) {
                for (View view = (View) parent; view != null; view = null) {
                    if (view == zVar.f1310a) {
                        return;
                    }
                    parent = view.getParent();
                    if (parent instanceof View) {
                        break;
                    }
                }
                zVar.f1311b = null;
                return;
            }
        }
    }

    public String A() {
        StringBuilder sbL = androidx.activity.result.a.l(" ");
        sbL.append(super.toString());
        sbL.append(", adapter:");
        sbL.append(this.f1220p);
        sbL.append(", layout:");
        sbL.append(this.f1222q);
        sbL.append(", context:");
        sbL.append(getContext());
        return sbL.toString();
    }

    public final void B(w wVar) {
        if (getScrollState() != 2) {
            Objects.requireNonNull(wVar);
            return;
        }
        OverScroller overScroller = this.f1205f0.f1305h;
        overScroller.getFinalX();
        overScroller.getCurrX();
        Objects.requireNonNull(wVar);
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View C(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean D(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.t.size();
        for (int i3 = 0; i3 < size; i3++) {
            o oVar = this.t.get(i3);
            if (oVar.a(this, motionEvent) && action != 3) {
                this.f1228u = oVar;
                return true;
            }
        }
        return false;
    }

    public final void E(int[] iArr) {
        int iE = this.f1211j.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i3 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        for (int i6 = 0; i6 < iE; i6++) {
            z zVarK = K(this.f1211j.d(i6));
            if (!zVarK.t()) {
                int iE2 = zVarK.e();
                if (iE2 < i3) {
                    i3 = iE2;
                }
                if (iE2 > i5) {
                    i5 = iE2;
                }
            }
        }
        iArr[0] = i3;
        iArr[1] = i5;
    }

    public z G(int i3) {
        z zVar = null;
        if (this.E) {
            return null;
        }
        int iH = this.f1211j.h();
        for (int i5 = 0; i5 < iH; i5++) {
            z zVarK = K(this.f1211j.g(i5));
            if (zVarK != null && !zVarK.l() && H(zVarK) == i3) {
                if (!this.f1211j.k(zVarK.f1310a)) {
                    return zVarK;
                }
                zVar = zVarK;
            }
        }
        return zVar;
    }

    public int H(z zVar) {
        if (!zVar.g(524) && zVar.i()) {
            androidx.recyclerview.widget.a aVar = this.f1209i;
            int i3 = zVar.c;
            int size = aVar.f1358b.size();
            for (int i5 = 0; i5 < size; i5++) {
                a.b bVar = aVar.f1358b.get(i5);
                int i6 = bVar.f1361a;
                if (i6 != 1) {
                    if (i6 == 2) {
                        int i7 = bVar.f1362b;
                        if (i7 <= i3) {
                            int i8 = bVar.f1363d;
                            if (i7 + i8 <= i3) {
                                i3 -= i8;
                            }
                        } else {
                            continue;
                        }
                    } else if (i6 == 8) {
                        int i9 = bVar.f1362b;
                        if (i9 == i3) {
                            i3 = bVar.f1363d;
                        } else {
                            if (i9 < i3) {
                                i3--;
                            }
                            if (bVar.f1363d <= i3) {
                                i3++;
                            }
                        }
                    }
                } else if (bVar.f1362b <= i3) {
                    i3 += bVar.f1363d;
                }
            }
            return i3;
        }
        return -1;
    }

    public long I(z zVar) {
        return this.f1220p.f1241b ? zVar.f1313e : zVar.c;
    }

    public z J(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return K(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public Rect L(View view) {
        m mVar = (m) view.getLayoutParams();
        if (!mVar.c) {
            return mVar.f1267b;
        }
        if (this.f1210i0.g && (mVar.b() || mVar.f1266a.j())) {
            return mVar.f1267b;
        }
        Rect rect = mVar.f1267b;
        rect.set(0, 0, 0, 0);
        int size = this.f1225s.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f1216m.set(0, 0, 0, 0);
            k kVar = this.f1225s.get(i3);
            Rect rect2 = this.f1216m;
            Objects.requireNonNull(kVar);
            ((m) view.getLayoutParams()).a();
            rect2.set(0, 0, 0, 0);
            int i5 = rect.left;
            Rect rect3 = this.f1216m;
            rect.left = i5 + rect3.left;
            rect.top += rect3.top;
            rect.right += rect3.right;
            rect.bottom += rect3.bottom;
        }
        mVar.c = false;
        return rect;
    }

    public boolean M() {
        return !this.f1233x || this.E || this.f1209i.g();
    }

    public void N() {
        this.M = null;
        this.K = null;
        this.L = null;
        this.J = null;
    }

    public boolean O() {
        return this.G > 0;
    }

    public void P(int i3) {
        if (this.f1222q == null) {
            return;
        }
        setScrollState(2);
        this.f1222q.w0(i3);
        awakenScrollBars();
    }

    public void Q() {
        int iH = this.f1211j.h();
        for (int i3 = 0; i3 < iH; i3++) {
            ((m) this.f1211j.g(i3).getLayoutParams()).c = true;
        }
        r rVar = this.g;
        int size = rVar.c.size();
        for (int i5 = 0; i5 < size; i5++) {
            m mVar = (m) rVar.c.get(i5).f1310a.getLayoutParams();
            if (mVar != null) {
                mVar.c = true;
            }
        }
    }

    public void R(int i3, int i5, boolean z4) {
        int i6 = i3 + i5;
        int iH = this.f1211j.h();
        for (int i7 = 0; i7 < iH; i7++) {
            z zVarK = K(this.f1211j.g(i7));
            if (zVarK != null && !zVarK.t()) {
                int i8 = zVarK.c;
                if (i8 >= i6) {
                    zVarK.p(-i5, z4);
                } else if (i8 >= i3) {
                    zVarK.b(8);
                    zVarK.p(-i5, z4);
                    zVarK.c = i3 - 1;
                }
                this.f1210i0.f1297f = true;
            }
        }
        r rVar = this.g;
        int size = rVar.c.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            z zVar = rVar.c.get(size);
            if (zVar != null) {
                int i9 = zVar.c;
                if (i9 >= i6) {
                    zVar.p(-i5, z4);
                } else if (i9 >= i3) {
                    zVar.b(8);
                    rVar.f(size);
                }
            }
        }
    }

    public void S() {
        this.G++;
    }

    public void T(boolean z4) {
        int i3;
        int i5 = this.G - 1;
        this.G = i5;
        if (i5 < 1) {
            this.G = 0;
            if (z4) {
                int i6 = this.C;
                this.C = 0;
                if (i6 != 0) {
                    AccessibilityManager accessibilityManager = this.D;
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(2048);
                        accessibilityEventObtain.setContentChangeTypes(i6);
                        sendAccessibilityEventUnchecked(accessibilityEventObtain);
                    }
                }
                for (int size = this.f1232w0.size() - 1; size >= 0; size--) {
                    z zVar = this.f1232w0.get(size);
                    if (zVar.f1310a.getParent() == this && !zVar.t() && (i3 = zVar.f1322q) != -1) {
                        View view = zVar.f1310a;
                        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                        view.setImportantForAccessibility(i3);
                        zVar.f1322q = -1;
                    }
                }
                this.f1232w0.clear();
            }
        }
    }

    public final void U(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.P) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.P = motionEvent.getPointerId(i3);
            int x4 = (int) (motionEvent.getX(i3) + 0.5f);
            this.T = x4;
            this.R = x4;
            int y4 = (int) (motionEvent.getY(i3) + 0.5f);
            this.U = y4;
            this.S = y4;
        }
    }

    public void V() {
        if (this.f1219o0 || !this.v) {
            return;
        }
        Runnable runnable = this.f1234x0;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        postOnAnimation(runnable);
        this.f1219o0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W() {
        boolean z4;
        if (this.E) {
            androidx.recyclerview.widget.a aVar = this.f1209i;
            aVar.l(aVar.f1358b);
            aVar.l(aVar.c);
            if (this.F) {
                this.f1222q.f0(this);
            }
        }
        boolean z5 = true;
        if (this.N != null && this.f1222q.I0()) {
            this.f1209i.j();
        } else {
            this.f1209i.c();
        }
        boolean z6 = this.f1215l0 || this.f1217m0;
        w wVar = this.f1210i0;
        boolean z7 = this.f1233x && this.N != null && ((z4 = this.E) || z6 || this.f1222q.f1254f) && (!z4 || this.f1220p.f1241b);
        wVar.f1300j = z7;
        if (z7 && z6 && !this.E) {
            if (!(this.N != null && this.f1222q.I0())) {
            }
        } else {
            z5 = false;
        }
        wVar.f1301k = z5;
    }

    public void X(boolean z4) {
        this.F = z4 | this.F;
        this.E = true;
        int iH = this.f1211j.h();
        for (int i3 = 0; i3 < iH; i3++) {
            z zVarK = K(this.f1211j.g(i3));
            if (zVarK != null && !zVarK.t()) {
                zVarK.b(6);
            }
        }
        Q();
        r rVar = this.g;
        int size = rVar.c.size();
        for (int i5 = 0; i5 < size; i5++) {
            z zVar = rVar.c.get(i5);
            if (zVar != null) {
                zVar.b(6);
                zVar.a(null);
            }
        }
        d dVar = RecyclerView.this.f1220p;
        if (dVar == null || !dVar.f1241b) {
            rVar.e();
        }
    }

    public void Y(z zVar, i.c cVar) {
        zVar.r(0, 8192);
        if (this.f1210i0.f1298h && zVar.o() && !zVar.l() && !zVar.t()) {
            this.f1213k.f1380b.g(I(zVar), zVar);
        }
        this.f1213k.c(zVar, cVar);
    }

    public void Z() {
        i iVar = this.N;
        if (iVar != null) {
            iVar.f();
        }
        l lVar = this.f1222q;
        if (lVar != null) {
            lVar.o0(this.g);
            this.f1222q.p0(this.g);
        }
        this.g.b();
    }

    public final void a0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f1216m.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof m) {
            m mVar = (m) layoutParams;
            if (!mVar.c) {
                Rect rect = mVar.f1267b;
                Rect rect2 = this.f1216m;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f1216m);
            offsetRectIntoDescendantCoords(view, this.f1216m);
        }
        this.f1222q.t0(this, view, this.f1216m, !this.f1233x, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i3, int i5) {
        l lVar = this.f1222q;
        if (lVar != null) {
            Objects.requireNonNull(lVar);
        }
        super.addFocusables(arrayList, i3, i5);
    }

    public final void b0() {
        VelocityTracker velocityTracker = this.Q;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        k0(0);
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean c0(int i3, int i5, MotionEvent motionEvent) {
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z4;
        EdgeEffect edgeEffect;
        float width;
        float height;
        n();
        if (this.f1220p != null) {
            int[] iArr = this.f1230v0;
            iArr[0] = 0;
            iArr[1] = 0;
            d0(i3, i5, iArr);
            int[] iArr2 = this.f1230v0;
            int i10 = iArr2[0];
            int i11 = iArr2[1];
            i6 = i11;
            i7 = i10;
            i8 = i3 - i10;
            i9 = i5 - i11;
        } else {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        if (!this.f1225s.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f1230v0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        u(i7, i6, i8, i9, this.f1227t0, 0, iArr3);
        int[] iArr4 = this.f1230v0;
        int i12 = i8 - iArr4[0];
        int i13 = i9 - iArr4[1];
        boolean z5 = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i14 = this.T;
        int[] iArr5 = this.f1227t0;
        this.T = i14 - iArr5[0];
        this.U -= iArr5[1];
        int[] iArr6 = this.f1229u0;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null) {
                if (!((motionEvent.getSource() & 8194) == 8194)) {
                    float x4 = motionEvent.getX();
                    float f5 = i12;
                    float y4 = motionEvent.getY();
                    float f6 = i13;
                    if (f5 < 0.0f) {
                        x();
                        edgeEffect = this.J;
                        width = (-f5) / getWidth();
                        height = 1.0f - (y4 / getHeight());
                    } else if (f5 > 0.0f) {
                        y();
                        edgeEffect = this.L;
                        width = f5 / getWidth();
                        height = y4 / getHeight();
                    } else {
                        z4 = false;
                        if (f6 >= 0.0f) {
                            z();
                            this.K.onPull((-f6) / getHeight(), x4 / getWidth());
                        } else {
                            if (f6 > 0.0f) {
                                w();
                                this.M.onPull(f6 / getHeight(), 1.0f - (x4 / getWidth()));
                            }
                            if (z4 || f5 != 0.0f || f6 != 0.0f) {
                                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z4 = true;
                        if (z4) {
                            WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2945a;
                            postInvalidateOnAnimation();
                        }
                    }
                    edgeEffect.onPull(width, height);
                    z4 = true;
                    if (f6 >= 0.0f) {
                    }
                    z4 = true;
                    if (z4) {
                    }
                }
            }
            m(i3, i5);
        }
        if (i7 != 0 || i6 != 0) {
            v(i7, i6);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z5 && i7 == 0 && i6 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof m) && this.f1222q.g((m) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        l lVar = this.f1222q;
        if (lVar != null && lVar.e()) {
            return this.f1222q.k(this.f1210i0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        l lVar = this.f1222q;
        if (lVar != null && lVar.e()) {
            return this.f1222q.l(this.f1210i0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        l lVar = this.f1222q;
        if (lVar != null && lVar.e()) {
            return this.f1222q.m(this.f1210i0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        l lVar = this.f1222q;
        if (lVar != null && lVar.f()) {
            return this.f1222q.n(this.f1210i0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        l lVar = this.f1222q;
        if (lVar != null && lVar.f()) {
            return this.f1222q.o(this.f1210i0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        l lVar = this.f1222q;
        if (lVar != null && lVar.f()) {
            return this.f1222q.p(this.f1210i0);
        }
        return 0;
    }

    public void d0(int i3, int i5, int[] iArr) {
        z zVar;
        h0();
        S();
        int i6 = c0.b.f1718a;
        Trace.beginSection("RV Scroll");
        B(this.f1210i0);
        int iV0 = i3 != 0 ? this.f1222q.v0(i3, this.g, this.f1210i0) : 0;
        int iX0 = i5 != 0 ? this.f1222q.x0(i5, this.g, this.f1210i0) : 0;
        Trace.endSection();
        int iE = this.f1211j.e();
        for (int i7 = 0; i7 < iE; i7++) {
            View viewD = this.f1211j.d(i7);
            z zVarJ = J(viewD);
            if (zVarJ != null && (zVar = zVarJ.f1316i) != null) {
                View view = zVar.f1310a;
                int left = viewD.getLeft();
                int top = viewD.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        T(true);
        j0(false);
        if (iArr != null) {
            iArr[0] = iV0;
            iArr[1] = iX0;
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f5, float f6, boolean z4) {
        return getScrollingChildHelper().a(f5, f6, z4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f5, float f6) {
        return getScrollingChildHelper().b(f5, f6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i3, int i5, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i3, i5, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i3, int i5, int i6, int i7, int[] iArr) {
        return getScrollingChildHelper().e(i3, i5, i6, i7, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z4;
        float paddingRight;
        float paddingBottom;
        super.draw(canvas);
        int size = this.f1225s.size();
        boolean z5 = false;
        for (int i3 = 0; i3 < size; i3++) {
            this.f1225s.get(i3).e(canvas, this, this.f1210i0);
        }
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z4 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom2 = this.l ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.J;
            z4 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.l) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.K;
            z4 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.L;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.l ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.L;
            z4 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.M;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.l) {
                paddingRight = getPaddingRight() + (-getWidth());
                paddingBottom = getPaddingBottom() + (-getHeight());
            } else {
                paddingRight = -getWidth();
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.M;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z5 = true;
            }
            z4 |= z5;
            canvas.restoreToCount(iSave4);
        }
        if ((z4 || this.N == null || this.f1225s.size() <= 0 || !this.N.g()) ? z4 : true) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j3) {
        return super.drawChild(canvas, view, j3);
    }

    public void e0(int i3) {
        if (this.A) {
            return;
        }
        l0();
        l lVar = this.f1222q;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            lVar.w0(i3);
            awakenScrollBars();
        }
    }

    public final void f(z zVar) {
        View view = zVar.f1310a;
        boolean z4 = view.getParent() == this;
        this.g.k(J(view));
        if (zVar.n()) {
            this.f1211j.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        androidx.recyclerview.widget.b bVar = this.f1211j;
        if (!z4) {
            bVar.a(view, -1, true);
            return;
        }
        int iIndexOfChild = ((androidx.recyclerview.widget.v) bVar.f1368a).f1477a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            bVar.f1369b.h(iIndexOfChild);
            bVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public boolean f0(z zVar, int i3) {
        if (O()) {
            zVar.f1322q = i3;
            this.f1232w0.add(zVar);
            return false;
        }
        View view = zVar.f1310a;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        view.setImportantForAccessibility(i3);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View focusSearch(View view, int i3) {
        View viewA0;
        int i5;
        byte b5;
        boolean z4;
        Objects.requireNonNull(this.f1222q);
        boolean z5 = false;
        boolean z6 = (this.f1220p == null || this.f1222q == null || O() || this.A) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (!z6 || (i3 != 2 && i3 != 1)) {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i3);
            if (viewFindNextFocus == null && z6) {
                n();
                if (C(view) == null) {
                    return null;
                }
                h0();
                viewA0 = this.f1222q.a0(view, i3, this.g, this.f1210i0);
                j0(false);
            } else {
                viewA0 = viewFindNextFocus;
            }
        } else if (this.f1222q.f()) {
            if (focusFinder.findNextFocus(this, view, i3 == 2 ? 130 : 33) == null) {
                z4 = true;
            }
            if (!z4) {
                if (focusFinder.findNextFocus(this, view, !((this.f1222q.J() != 1) ^ (i3 != 2)) ? 66 : 17) != null) {
                }
            }
            if (z4) {
            }
            viewA0 = focusFinder.findNextFocus(this, view, i3);
        } else {
            z4 = false;
            if (!z4 && this.f1222q.e()) {
                z4 = focusFinder.findNextFocus(this, view, !((this.f1222q.J() != 1) ^ (i3 != 2)) ? 66 : 17) != null;
            }
            if (z4) {
                n();
                if (C(view) == null) {
                    return null;
                }
                h0();
                this.f1222q.a0(view, i3, this.g, this.f1210i0);
                j0(false);
            }
            viewA0 = focusFinder.findNextFocus(this, view, i3);
        }
        if (viewA0 != null && !viewA0.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i3);
            }
            a0(viewA0, null);
            return view;
        }
        if (viewA0 == null || viewA0 == this) {
            z5 = false;
        } else if (C(viewA0) != null) {
            if (view != null && C(view) != null) {
                this.f1216m.set(0, 0, view.getWidth(), view.getHeight());
                this.f1218n.set(0, 0, viewA0.getWidth(), viewA0.getHeight());
                offsetDescendantRectToMyCoords(view, this.f1216m);
                offsetDescendantRectToMyCoords(viewA0, this.f1218n);
                int i6 = this.f1222q.J() == 1 ? -1 : 1;
                Rect rect = this.f1216m;
                int i7 = rect.left;
                Rect rect2 = this.f1218n;
                int i8 = rect2.left;
                if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                    i5 = 1;
                } else {
                    int i9 = rect.right;
                    int i10 = rect2.right;
                    i5 = ((i9 > i10 || i7 >= i10) && i7 > i8) ? -1 : 0;
                }
                int i11 = rect.top;
                int i12 = rect2.top;
                if ((i11 < i12 || rect.bottom <= i12) && rect.bottom < rect2.bottom) {
                    b5 = 1;
                } else {
                    int i13 = rect.bottom;
                    int i14 = rect2.bottom;
                    b5 = ((i13 > i14 || i11 >= i14) && i11 > i12) ? (byte) -1 : (byte) 0;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 17) {
                            if (i3 != 33) {
                                if (i3 != 66) {
                                    if (i3 != 130) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("Invalid direction: ");
                                        sb.append(i3);
                                        throw new IllegalArgumentException(androidx.activity.result.a.e(this, sb));
                                    }
                                    if (b5 > 0) {
                                    }
                                } else if (i5 > 0) {
                                }
                            } else if (b5 < 0) {
                            }
                        } else if (i5 < 0) {
                        }
                    } else if (b5 > 0 || (b5 == 0 && i5 * i6 >= 0)) {
                    }
                } else if (b5 < 0 || (b5 == 0 && i5 * i6 <= 0)) {
                }
            }
            z5 = true;
        }
        return z5 ? viewA0 : super.focusSearch(view, i3);
    }

    public void g(k kVar) {
        l lVar = this.f1222q;
        if (lVar != null) {
            lVar.d("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f1225s.isEmpty()) {
            setWillNotDraw(false);
        }
        this.f1225s.add(kVar);
        Q();
        requestLayout();
    }

    public void g0(int i3, int i5, Interpolator interpolator, int i6, boolean z4) {
        l lVar = this.f1222q;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.A) {
            return;
        }
        if (!lVar.e()) {
            i3 = 0;
        }
        if (!this.f1222q.f()) {
            i5 = 0;
        }
        if (i3 == 0 && i5 == 0) {
            return;
        }
        if (!(i6 == Integer.MIN_VALUE || i6 > 0)) {
            scrollBy(i3, i5);
            return;
        }
        if (z4) {
            int i7 = i3 != 0 ? 1 : 0;
            if (i5 != 0) {
                i7 |= 2;
            }
            i0(i7, 1);
        }
        this.f1205f0.b(i3, i5, i6, interpolator);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        l lVar = this.f1222q;
        if (lVar != null) {
            return lVar.t();
        }
        throw new IllegalStateException(androidx.activity.result.a.e(this, androidx.activity.result.a.l("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        l lVar = this.f1222q;
        if (lVar != null) {
            return lVar.u(getContext(), attributeSet);
        }
        throw new IllegalStateException(androidx.activity.result.a.e(this, androidx.activity.result.a.l("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        l lVar = this.f1222q;
        if (lVar != null) {
            return lVar.v(layoutParams);
        }
        throw new IllegalStateException(androidx.activity.result.a.e(this, androidx.activity.result.a.l("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public d getAdapter() {
        return this.f1220p;
    }

    @Override // android.view.View
    public int getBaseline() {
        l lVar = this.f1222q;
        if (lVar == null) {
            return super.getBaseline();
        }
        Objects.requireNonNull(lVar);
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i3, int i5) {
        g gVar = this.q0;
        return gVar == null ? super.getChildDrawingOrder(i3, i5) : gVar.a(i3, i5);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.l;
    }

    public androidx.recyclerview.widget.x getCompatAccessibilityDelegate() {
        return this.f1221p0;
    }

    public h getEdgeEffectFactory() {
        return this.I;
    }

    public i getItemAnimator() {
        return this.N;
    }

    public int getItemDecorationCount() {
        return this.f1225s.size();
    }

    public l getLayoutManager() {
        return this.f1222q;
    }

    public int getMaxFlingVelocity() {
        return this.f1200b0;
    }

    public int getMinFlingVelocity() {
        return this.f1199a0;
    }

    public long getNanoTime() {
        if (B0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public n getOnFlingListener() {
        return this.W;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f1203e0;
    }

    public q getRecycledViewPool() {
        return this.g.d();
    }

    public int getScrollState() {
        return this.O;
    }

    public void h(p pVar) {
        if (this.f1214k0 == null) {
            this.f1214k0 = new ArrayList();
        }
        this.f1214k0.add(pVar);
    }

    public void h0() {
        int i3 = this.f1235y + 1;
        this.f1235y = i3;
        if (i3 != 1 || this.A) {
            return;
        }
        this.f1237z = false;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().h(0);
    }

    public void i(String str) {
        if (O()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(androidx.activity.result.a.e(this, androidx.activity.result.a.l("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.H > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(androidx.activity.result.a.e(this, androidx.activity.result.a.l(""))));
        }
    }

    public boolean i0(int i3, int i5) {
        return getScrollingChildHelper().i(i3, i5);
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.v;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.A;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f2939d;
    }

    public final void j() {
        b0();
        setScrollState(0);
    }

    public void j0(boolean z4) {
        if (this.f1235y < 1) {
            this.f1235y = 1;
        }
        if (!z4 && !this.A) {
            this.f1237z = false;
        }
        if (this.f1235y == 1) {
            if (z4 && this.f1237z && !this.A && this.f1222q != null && this.f1220p != null) {
                q();
            }
            if (!this.A) {
                this.f1237z = false;
            }
        }
        this.f1235y--;
    }

    public void k0(int i3) {
        getScrollingChildHelper().j(i3);
    }

    public void l() {
        int iH = this.f1211j.h();
        for (int i3 = 0; i3 < iH; i3++) {
            z zVarK = K(this.f1211j.g(i3));
            if (!zVarK.t()) {
                zVarK.c();
            }
        }
        r rVar = this.g;
        int size = rVar.c.size();
        for (int i5 = 0; i5 < size; i5++) {
            rVar.c.get(i5).c();
        }
        int size2 = rVar.f1274a.size();
        for (int i6 = 0; i6 < size2; i6++) {
            rVar.f1274a.get(i6).c();
        }
        ArrayList<z> arrayList = rVar.f1275b;
        if (arrayList != null) {
            int size3 = arrayList.size();
            for (int i7 = 0; i7 < size3; i7++) {
                rVar.f1275b.get(i7).c();
            }
        }
    }

    public void l0() {
        v vVar;
        setScrollState(0);
        this.f1205f0.c();
        l lVar = this.f1222q;
        if (lVar == null || (vVar = lVar.f1253e) == null) {
            return;
        }
        vVar.d();
    }

    public void m(int i3, int i5) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.J;
        if (edgeEffect == null || edgeEffect.isFinished() || i3 <= 0) {
            zIsFinished = false;
        } else {
            this.J.onRelease();
            zIsFinished = this.J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i3 < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i5 > 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.M;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i5 < 0) {
            this.M.onRelease();
            zIsFinished |= this.M.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            postInvalidateOnAnimation();
        }
    }

    public void n() {
        if (!this.f1233x || this.E) {
            int i3 = c0.b.f1718a;
            Trace.beginSection("RV FullInvalidate");
            q();
            Trace.endSection();
            return;
        }
        if (this.f1209i.g()) {
            Objects.requireNonNull(this.f1209i);
            if (this.f1209i.g()) {
                int i5 = c0.b.f1718a;
                Trace.beginSection("RV FullInvalidate");
                q();
                Trace.endSection();
            }
        }
    }

    public void o(int i3, int i5) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        setMeasuredDimension(l.h(i3, paddingRight, getMinimumWidth()), l.h(i5, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = 0;
        this.v = true;
        this.f1233x = this.f1233x && !isLayoutRequested();
        l lVar = this.f1222q;
        if (lVar != null) {
            lVar.g = true;
        }
        this.f1219o0 = false;
        if (B0) {
            ThreadLocal<androidx.recyclerview.widget.m> threadLocal = androidx.recyclerview.widget.m.f1447j;
            androidx.recyclerview.widget.m mVar = threadLocal.get();
            this.f1206g0 = mVar;
            if (mVar == null) {
                this.f1206g0 = new androidx.recyclerview.widget.m();
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                Display display = getDisplay();
                float f5 = 60.0f;
                if (!isInEditMode() && display != null) {
                    float refreshRate = display.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f5 = refreshRate;
                    }
                }
                androidx.recyclerview.widget.m mVar2 = this.f1206g0;
                mVar2.f1450h = (long) (1.0E9f / f5);
                threadLocal.set(mVar2);
            }
            this.f1206g0.f1449f.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        androidx.recyclerview.widget.m mVar;
        super.onDetachedFromWindow();
        i iVar = this.N;
        if (iVar != null) {
            iVar.f();
        }
        l0();
        this.v = false;
        l lVar = this.f1222q;
        if (lVar != null) {
            r rVar = this.g;
            lVar.g = false;
            lVar.Z(this, rVar);
        }
        this.f1232w0.clear();
        removeCallbacks(this.f1234x0);
        Objects.requireNonNull(this.f1213k);
        while (((p.e) c0.a.f1381d).b() != null) {
        }
        if (!B0 || (mVar = this.f1206g0) == null) {
            return;
        }
        mVar.f1449f.remove(this);
        this.f1206g0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f1225s.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f1225s.get(i3).d(canvas, this, this.f1210i0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f5;
        float axisValue;
        if (this.f1222q != null && !this.A && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f5 = this.f1222q.f() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f1222q.e() ? motionEvent.getAxisValue(10) : 0.0f;
                if (f5 != 0.0f || axisValue != 0.0f) {
                    c0((int) (axisValue * this.f1201c0), (int) (f5 * this.f1202d0), motionEvent);
                }
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f1222q.f()) {
                    f5 = -axisValue2;
                    if (f5 != 0.0f) {
                        c0((int) (axisValue * this.f1201c0), (int) (f5 * this.f1202d0), motionEvent);
                    }
                } else {
                    if (this.f1222q.e()) {
                        axisValue = axisValue2;
                        f5 = 0.0f;
                        if (f5 != 0.0f) {
                        }
                    }
                    f5 = 0.0f;
                    if (f5 != 0.0f) {
                    }
                }
            } else {
                f5 = 0.0f;
                if (f5 != 0.0f) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        if (this.A) {
            return false;
        }
        this.f1228u = null;
        if (D(motionEvent)) {
            j();
            return true;
        }
        l lVar = this.f1222q;
        if (lVar == null) {
            return false;
        }
        boolean zE = lVar.e();
        boolean zF = this.f1222q.f();
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        this.Q.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.B) {
                this.B = false;
            }
            this.P = motionEvent.getPointerId(0);
            int x4 = (int) (motionEvent.getX() + 0.5f);
            this.T = x4;
            this.R = x4;
            int y4 = (int) (motionEvent.getY() + 0.5f);
            this.U = y4;
            this.S = y4;
            if (this.O == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                k0(1);
            }
            int[] iArr = this.f1229u0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i3 = zE;
            if (zF) {
                i3 = (zE ? 1 : 0) | 2;
            }
            i0(i3, 0);
        } else if (actionMasked == 1) {
            this.Q.clear();
            k0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.P);
            if (iFindPointerIndex < 0) {
                StringBuilder sbL = androidx.activity.result.a.l("Error processing scroll; pointer index for id ");
                sbL.append(this.P);
                sbL.append(" not found. Did any MotionEvents get skipped?");
                Log.e("RecyclerView", sbL.toString());
                return false;
            }
            int x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y5 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.O != 1) {
                int i5 = x5 - this.R;
                int i6 = y5 - this.S;
                if (!zE || Math.abs(i5) <= this.V) {
                    z4 = false;
                } else {
                    this.T = x5;
                    z4 = true;
                }
                if (zF && Math.abs(i6) > this.V) {
                    this.U = y5;
                    z4 = true;
                }
                if (z4) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            j();
        } else if (actionMasked == 5) {
            this.P = motionEvent.getPointerId(actionIndex);
            int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.T = x6;
            this.R = x6;
            int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.U = y6;
            this.S = y6;
        } else if (actionMasked == 6) {
            U(motionEvent);
        }
        return this.O == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        int i8 = c0.b.f1718a;
        Trace.beginSection("RV OnLayout");
        q();
        Trace.endSection();
        this.f1233x = true;
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i5) {
        l lVar = this.f1222q;
        if (lVar == null) {
            o(i3, i5);
            return;
        }
        boolean z4 = false;
        if (!lVar.U()) {
            if (this.f1231w) {
                this.f1222q.f1251b.o(i3, i5);
                return;
            }
            w wVar = this.f1210i0;
            if (wVar.f1301k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            d dVar = this.f1220p;
            if (dVar != null) {
                wVar.f1296e = dVar.a();
            } else {
                wVar.f1296e = 0;
            }
            h0();
            this.f1222q.f1251b.o(i3, i5);
            j0(false);
            this.f1210i0.g = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i5);
        this.f1222q.f1251b.o(i3, i5);
        if (mode == 1073741824 && mode2 == 1073741824) {
            z4 = true;
        }
        if (z4 || this.f1220p == null) {
            return;
        }
        if (this.f1210i0.f1295d == 1) {
            r();
        }
        this.f1222q.z0(i3, i5);
        this.f1210i0.f1299i = true;
        s();
        this.f1222q.B0(i3, i5);
        if (this.f1222q.E0()) {
            this.f1222q.z0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            this.f1210i0.f1299i = true;
            s();
            this.f1222q.B0(i3, i5);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (O()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i3, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof u)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        u uVar = (u) parcelable;
        this.f1207h = uVar;
        super.onRestoreInstanceState(uVar.f3373f);
        l lVar = this.f1222q;
        if (lVar == null || (parcelable2 = this.f1207h.f1281h) == null) {
            return;
        }
        lVar.l0(parcelable2);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        u uVar = new u(super.onSaveInstanceState());
        u uVar2 = this.f1207h;
        if (uVar2 != null) {
            uVar.f1281h = uVar2.f1281h;
        } else {
            l lVar = this.f1222q;
            uVar.f1281h = lVar != null ? lVar.m0() : null;
        }
        return uVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i5, int i6, int i7) {
        super.onSizeChanged(i3, i5, i6, i7);
        if (i3 == i6 && i5 == i7) {
            return;
        }
        N();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5 A[PHI: r8
      0x00f5: PHI (r8v13 int) = (r8v9 int), (r8v17 int) binds: [B:50:0x00e0, B:55:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.recyclerview.widget.a0, androidx.recyclerview.widget.u] */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.recyclerview.widget.RecyclerView$l] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zD;
        MotionEvent motionEvent2;
        ?? r5;
        boolean z4;
        MotionEvent motionEvent3;
        ?? r52;
        RecyclerView recyclerView;
        ?? r21;
        boolean z5;
        boolean z6;
        boolean z7;
        ?? r53;
        int minFlingVelocity;
        boolean z8;
        int iQ;
        boolean z9;
        PointF pointFA;
        int i3 = 0;
        if (this.A || this.B) {
            return false;
        }
        o oVar = this.f1228u;
        if (oVar == null) {
            zD = motionEvent.getAction() == 0 ? false : D(motionEvent);
        } else {
            oVar.b(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.f1228u = null;
            }
            zD = true;
        }
        if (zD) {
            j();
            return true;
        }
        l lVar = this.f1222q;
        if (lVar == null) {
            return false;
        }
        boolean zE = lVar.e();
        boolean zF = this.f1222q.f();
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f1229u0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f1229u0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            ?? r54 = this;
            motionEvent2 = motionEventObtain;
            r54.P = motionEvent.getPointerId(0);
            int x4 = (int) (motionEvent.getX() + 0.5f);
            r54.T = x4;
            r54.R = x4;
            int y4 = (int) (motionEvent.getY() + 0.5f);
            r54.U = y4;
            r54.S = y4;
            ?? r22 = zE;
            if (zF) {
                r22 = (zE ? 1 : 0) | 2;
            }
            r54.i0(r22, 0);
            r52 = r54;
        } else {
            if (actionMasked == 1) {
                this.Q.addMovement(motionEventObtain);
                this.Q.computeCurrentVelocity(1000, this.f1200b0);
                float f5 = zE ? -this.Q.getXVelocity(this.P) : 0.0f;
                float f6 = zF ? -this.Q.getYVelocity(this.P) : 0.0f;
                if (f5 != 0.0f || f6 != 0.0f) {
                    int i5 = (int) f5;
                    int i6 = (int) f6;
                    l lVar2 = this.f1222q;
                    if (lVar2 != null) {
                        if (!this.A) {
                            boolean zE2 = lVar2.e();
                            boolean zF2 = this.f1222q.f();
                            if (!zE2 || Math.abs(i5) < this.f1199a0) {
                                i5 = 0;
                            }
                            if (!zF2 || Math.abs(i6) < this.f1199a0) {
                                i6 = 0;
                            }
                            if (i5 != 0 || i6 != 0) {
                                float f7 = i5;
                                float f8 = i6;
                                if (dispatchNestedPreFling(f7, f8)) {
                                    recyclerView = this;
                                    motionEvent2 = motionEventObtain;
                                } else {
                                    boolean z10 = zE2 || zF2;
                                    dispatchNestedFling(f7, f8, z10);
                                    n nVar = this.W;
                                    if (nVar != null) {
                                        a0 a0Var = (a0) nVar;
                                        ?? layoutManager = a0Var.f1364a.getLayoutManager();
                                        if (layoutManager == 0 || a0Var.f1364a.getAdapter() == null || (Math.abs(i6) <= (minFlingVelocity = a0Var.f1364a.getMinFlingVelocity()) && Math.abs(i5) <= minFlingVelocity)) {
                                            z6 = zE2;
                                            z5 = zF2;
                                            motionEvent2 = motionEventObtain;
                                        } else {
                                            boolean z11 = layoutManager instanceof v.b;
                                            if (z11) {
                                                ?? r7 = (androidx.recyclerview.widget.u) a0Var;
                                                androidx.recyclerview.widget.t tVar = z11 ? new androidx.recyclerview.widget.t(r7, r7.f1364a.getContext()) : null;
                                                if (tVar != null) {
                                                    int I = layoutManager.I();
                                                    if (I != 0) {
                                                        androidx.recyclerview.widget.s sVarF = layoutManager.f() ? r7.f(layoutManager) : layoutManager.e() ? r7.e(layoutManager) : null;
                                                        if (sVarF == null) {
                                                            z8 = zE2;
                                                            z5 = zF2;
                                                            motionEvent2 = motionEventObtain;
                                                        } else {
                                                            int iX = layoutManager.x();
                                                            int i7 = Integer.MAX_VALUE;
                                                            View view = null;
                                                            z8 = zE2;
                                                            int i8 = Integer.MIN_VALUE;
                                                            int i9 = 0;
                                                            motionEvent2 = motionEventObtain;
                                                            View view2 = null;
                                                            while (i9 < iX) {
                                                                int i10 = iX;
                                                                View viewW = layoutManager.w(i9);
                                                                boolean z12 = zF2;
                                                                if (viewW != null) {
                                                                    int iC = r7.c(viewW, sVarF);
                                                                    if (iC <= 0 && iC > i8) {
                                                                        i8 = iC;
                                                                        view2 = viewW;
                                                                    }
                                                                    if (iC >= 0 && iC < i7) {
                                                                        i7 = iC;
                                                                        view = viewW;
                                                                    }
                                                                }
                                                                i9++;
                                                                iX = i10;
                                                                zF2 = z12;
                                                            }
                                                            z5 = zF2;
                                                            boolean z13 = !layoutManager.e() ? i6 <= 0 : i5 <= 0;
                                                            if (z13 && view != null) {
                                                                iQ = layoutManager.Q(view);
                                                                z9 = z8;
                                                            } else if (z13 || view2 == null) {
                                                                if (z13) {
                                                                    view = view2;
                                                                }
                                                                if (view != null) {
                                                                    iQ = ((z11 && (pointFA = ((v.b) layoutManager).a(layoutManager.I() + (-1))) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z13 ? -1 : 1) + layoutManager.Q(view);
                                                                    z9 = z8;
                                                                    if (iQ < 0 || iQ >= I) {
                                                                    }
                                                                }
                                                            } else {
                                                                iQ = layoutManager.Q(view2);
                                                                z9 = z8;
                                                            }
                                                            if (iQ != -1) {
                                                                i3 = 0;
                                                                z6 = z9;
                                                            } else {
                                                                tVar.f1282a = iQ;
                                                                layoutManager.H0(tVar);
                                                                i3 = 1;
                                                                z6 = z9;
                                                            }
                                                        }
                                                        iQ = -1;
                                                        z9 = z8;
                                                        if (iQ != -1) {
                                                        }
                                                    }
                                                }
                                                if (i3 == 0) {
                                                }
                                                if (z7) {
                                                }
                                            } else {
                                                z6 = zE2;
                                                z5 = zF2;
                                                motionEvent2 = motionEventObtain;
                                                if (i3 == 0) {
                                                    z7 = true;
                                                    r21 = z6;
                                                }
                                                if (z7) {
                                                    i3 = 1;
                                                    r53 = this;
                                                }
                                            }
                                        }
                                        z7 = false;
                                        r21 = z6;
                                        if (z7) {
                                        }
                                    } else {
                                        r21 = zE2;
                                        z5 = zF2;
                                        motionEvent2 = motionEventObtain;
                                    }
                                    if (z10) {
                                        ?? r55 = this;
                                        r55.i0(z5 ? r21 | 2 : r21, 1);
                                        int i11 = r55.f1200b0;
                                        int iMax = Math.max(-i11, Math.min(i5, i11));
                                        int i12 = r55.f1200b0;
                                        int iMax2 = Math.max(-i12, Math.min(i6, i12));
                                        y yVar = r55.f1205f0;
                                        RecyclerView.this.setScrollState(2);
                                        yVar.g = 0;
                                        yVar.f1304f = 0;
                                        Interpolator interpolator = yVar.f1306i;
                                        Interpolator interpolator2 = D0;
                                        if (interpolator != interpolator2) {
                                            yVar.f1306i = interpolator2;
                                            yVar.f1305h = new OverScroller(RecyclerView.this.getContext(), interpolator2);
                                        }
                                        yVar.f1305h.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                        yVar.a();
                                        i3 = 1;
                                        r53 = r55;
                                    } else {
                                        recyclerView = this;
                                    }
                                }
                                i3 = 0;
                                r53 = recyclerView;
                            }
                            if (i3 == 0) {
                                i3 = 0;
                                r53 = r53;
                            }
                            b0();
                            z4 = true;
                            r5 = r53;
                        }
                        if (z4) {
                        }
                        motionEvent3.recycle();
                        return true;
                    }
                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    r53 = this;
                    motionEvent2 = motionEventObtain;
                    if (i3 == 0) {
                    }
                    b0();
                    z4 = true;
                    r5 = r53;
                    if (z4) {
                    }
                    motionEvent3.recycle();
                    return true;
                }
                r53 = this;
                motionEvent2 = motionEventObtain;
                r53.setScrollState(i3);
                b0();
                z4 = true;
                r5 = r53;
                if (z4) {
                }
                motionEvent3.recycle();
                return true;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.P);
                if (iFindPointerIndex < 0) {
                    StringBuilder sbL = androidx.activity.result.a.l("Error processing scroll; pointer index for id ");
                    sbL.append(this.P);
                    sbL.append(" not found. Did any MotionEvents get skipped?");
                    Log.e("RecyclerView", sbL.toString());
                    return false;
                }
                int x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y5 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax3 = this.T - x5;
                int iMax4 = this.U - y5;
                if (this.O != 1) {
                    if (zE) {
                        int i13 = this.V;
                        iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - i13) : Math.min(0, iMax3 + i13);
                        boolean z14 = iMax3 != 0;
                        if (zF) {
                            int i14 = this.V;
                            iMax4 = iMax4 > 0 ? Math.max(0, iMax4 - i14) : Math.min(0, iMax4 + i14);
                            if (iMax4 != 0) {
                                z14 = true;
                            }
                        }
                        if (z14) {
                            setScrollState(1);
                        }
                    }
                    if (z4) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        r5.Q.addMovement(motionEvent3);
                    }
                    motionEvent3.recycle();
                    return true;
                }
                if (this.O == 1) {
                    int[] iArr3 = this.f1230v0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    if (getScrollingChildHelper().c(zE ? iMax3 : 0, zF ? iMax4 : 0, iArr3, this.f1227t0, 0)) {
                        int[] iArr4 = this.f1230v0;
                        iMax3 -= iArr4[0];
                        iMax4 -= iArr4[1];
                        int[] iArr5 = this.f1229u0;
                        int i15 = iArr5[0];
                        int[] iArr6 = this.f1227t0;
                        iArr5[0] = i15 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f1227t0;
                    this.T = x5 - iArr7[0];
                    this.U = y5 - iArr7[1];
                    if (c0(zE ? iMax3 : 0, zF ? iMax4 : 0, motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.m mVar = this.f1206g0;
                    if (mVar != null && (iMax3 != 0 || iMax4 != 0)) {
                        mVar.a(this, iMax3, iMax4);
                    }
                }
            } else if (actionMasked == 3) {
                j();
            } else if (actionMasked == 5) {
                this.P = motionEvent.getPointerId(actionIndex);
                int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.T = x6;
                this.R = x6;
                int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.U = y6;
                this.S = y6;
            } else if (actionMasked == 6) {
                U(motionEvent);
            }
            r52 = this;
            motionEvent2 = motionEventObtain;
        }
        z4 = false;
        r5 = r52;
        if (z4) {
        }
        motionEvent3.recycle();
        return true;
    }

    public void p(View view) {
        z zVarK = K(view);
        d dVar = this.f1220p;
        if (dVar == null || zVarK == null) {
            return;
        }
        Objects.requireNonNull(dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q() {
        w wVar;
        ArrayList<z> arrayList;
        l lVar;
        int i3;
        int[] iArr;
        z zVarK;
        View view;
        z zVarG;
        View viewFindViewById;
        boolean z4;
        z zVar;
        i.c cVar;
        boolean zI;
        i.c cVar2;
        String str;
        if (this.f1220p == null) {
            str = "No adapter attached; skipping layout";
        } else {
            if (this.f1222q != null) {
                w wVar2 = this.f1210i0;
                wVar2.f1299i = false;
                boolean z5 = true;
                if (wVar2.f1295d != 1) {
                    androidx.recyclerview.widget.a aVar = this.f1209i;
                    if (!((aVar.c.isEmpty() || aVar.f1358b.isEmpty()) ? false : true) && this.f1222q.f1260n == getWidth() && this.f1222q.o == getHeight()) {
                        this.f1222q.y0(this);
                    }
                    int i5 = 4;
                    this.f1210i0.a(4);
                    h0();
                    S();
                    wVar = this.f1210i0;
                    wVar.f1295d = 1;
                    if (wVar.f1300j) {
                        int iE = this.f1211j.e() - 1;
                        while (iE >= 0) {
                            z zVarK2 = K(this.f1211j.d(iE));
                            if (!zVarK2.t()) {
                                long jI = I(zVarK2);
                                Objects.requireNonNull(this.N);
                                i.c cVar3 = new i.c();
                                View view2 = zVarK2.f1310a;
                                cVar3.f1247a = view2.getLeft();
                                cVar3.f1248b = view2.getTop();
                                view2.getRight();
                                view2.getBottom();
                                z zVarF = this.f1213k.f1380b.f(jI, null);
                                if (zVarF == null || zVarF.t()) {
                                    this.f1213k.b(zVarK2, cVar3);
                                } else {
                                    boolean zD = this.f1213k.d(zVarF);
                                    boolean zD2 = this.f1213k.d(zVarK2);
                                    if (!zD || zVarF != zVarK2) {
                                        i.c cVarE = this.f1213k.e(zVarF, i5);
                                        this.f1213k.b(zVarK2, cVar3);
                                        i.c cVarE2 = this.f1213k.e(zVarK2, 8);
                                        if (cVarE == null) {
                                            int iE2 = this.f1211j.e();
                                            for (int i6 = 0; i6 < iE2; i6++) {
                                                z zVarK3 = K(this.f1211j.d(i6));
                                                if (zVarK3 != zVarK2 && I(zVarK3) == jI) {
                                                    d dVar = this.f1220p;
                                                    if (dVar == null || !dVar.f1241b) {
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                                        sb.append(zVarK3);
                                                        sb.append(" \n View Holder 2:");
                                                        sb.append(zVarK2);
                                                        throw new IllegalStateException(androidx.activity.result.a.e(this, sb));
                                                    }
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                                    sb2.append(zVarK3);
                                                    sb2.append(" \n View Holder 2:");
                                                    sb2.append(zVarK2);
                                                    throw new IllegalStateException(androidx.activity.result.a.e(this, sb2));
                                                }
                                            }
                                            Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + zVarF + " cannot be found but it is necessary for " + zVarK2 + A());
                                        } else {
                                            zVarF.s(false);
                                            if (zD) {
                                                f(zVarF);
                                            }
                                            if (zVarF != zVarK2) {
                                                if (zD2) {
                                                    f(zVarK2);
                                                }
                                                zVarF.f1315h = zVarK2;
                                                f(zVarF);
                                                this.g.k(zVarF);
                                                zVarK2.s(false);
                                                zVarK2.f1316i = zVarF;
                                            }
                                            if (this.N.a(zVarF, zVarK2, cVarE, cVarE2)) {
                                                V();
                                            }
                                        }
                                    }
                                }
                            }
                            iE--;
                            i5 = 4;
                        }
                        c0 c0Var = this.f1213k;
                        c0.b bVar = this.f1236y0;
                        int i7 = c0Var.f1379a.f3468h;
                        while (true) {
                            i7--;
                            if (i7 < 0) {
                                break;
                            }
                            z zVarH = c0Var.f1379a.h(i7);
                            c0.a aVarJ = c0Var.f1379a.j(i7);
                            int i8 = aVarJ.f1382a;
                            if ((i8 & 3) != 3) {
                                if ((i8 & 1) != 0) {
                                    cVar = aVarJ.f1383b;
                                    cVar2 = cVar != null ? aVarJ.c : null;
                                    RecyclerView recyclerView = RecyclerView.this;
                                    recyclerView.f1222q.q0(zVarH.f1310a, recyclerView.g);
                                } else if ((i8 & 14) != 14) {
                                    if ((i8 & 12) == 12) {
                                        i.c cVar4 = aVarJ.f1383b;
                                        i.c cVar5 = aVarJ.c;
                                        c cVar6 = (c) bVar;
                                        Objects.requireNonNull(cVar6);
                                        zVarH.s(false);
                                        RecyclerView recyclerView2 = RecyclerView.this;
                                        boolean z6 = recyclerView2.E;
                                        i iVar = recyclerView2.N;
                                        if (!z6) {
                                            androidx.recyclerview.widget.z zVar2 = (androidx.recyclerview.widget.z) iVar;
                                            Objects.requireNonNull(zVar2);
                                            int i9 = cVar4.f1247a;
                                            int i10 = cVar5.f1247a;
                                            if (i9 == i10 && cVar4.f1248b == cVar5.f1248b) {
                                                zVar2.c(zVarH);
                                                zI = false;
                                            } else {
                                                zI = zVar2.i(zVarH, i9, cVar4.f1248b, i10, cVar5.f1248b);
                                            }
                                            if (zI) {
                                            }
                                        } else if (iVar.a(zVarH, zVarH, cVar4, cVar5)) {
                                            RecyclerView.this.V();
                                        }
                                    } else if ((i8 & 4) != 0) {
                                        cVar = aVarJ.f1383b;
                                    } else if ((i8 & 8) != 0) {
                                        ((c) bVar).a(zVarH, aVarJ.f1383b, aVarJ.c);
                                    }
                                }
                                ((c) bVar).b(zVarH, cVar, cVar2);
                            } else {
                                RecyclerView recyclerView3 = RecyclerView.this;
                                recyclerView3.f1222q.q0(zVarH.f1310a, recyclerView3.g);
                            }
                            c0.a.b(aVarJ);
                        }
                    }
                    this.f1222q.p0(this.g);
                    w wVar3 = this.f1210i0;
                    wVar3.f1294b = wVar3.f1296e;
                    this.E = false;
                    this.F = false;
                    wVar3.f1300j = false;
                    wVar3.f1301k = false;
                    this.f1222q.f1254f = false;
                    arrayList = this.g.f1275b;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    lVar = this.f1222q;
                    if (lVar.f1258k) {
                        lVar.f1257j = 0;
                        lVar.f1258k = false;
                        this.g.l();
                    }
                    this.f1222q.k0(this.f1210i0);
                    T(true);
                    j0(false);
                    c0 c0Var2 = this.f1213k;
                    c0Var2.f1379a.clear();
                    c0Var2.f1380b.b();
                    int[] iArr2 = this.f1224r0;
                    i3 = iArr2[0];
                    int i11 = iArr2[1];
                    E(iArr2);
                    iArr = this.f1224r0;
                    if (iArr[0] == i3 && iArr[1] == i11) {
                        z5 = false;
                    }
                    if (z5) {
                        v(0, 0);
                    }
                    if (this.f1203e0 && this.f1220p != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
                        if (isFocused()) {
                            if (this.f1211j.k(getFocusedChild())) {
                                long j3 = this.f1210i0.f1302m;
                                if (j3 == -1 || !(z4 = this.f1220p.f1241b)) {
                                    zVarK = null;
                                } else {
                                    if (z4) {
                                        int iH = this.f1211j.h();
                                        z zVar3 = null;
                                        for (int i12 = 0; i12 < iH; i12++) {
                                            zVarK = K(this.f1211j.g(i12));
                                            if (zVarK != null && !zVarK.l() && zVarK.f1313e == j3) {
                                                if (!this.f1211j.k(zVarK.f1310a)) {
                                                    break;
                                                } else {
                                                    zVar3 = zVarK;
                                                }
                                            }
                                        }
                                        zVar = zVar3;
                                    } else {
                                        zVar = null;
                                    }
                                    zVarK = zVar;
                                }
                                if (zVarK == null || this.f1211j.k(zVarK.f1310a) || !zVarK.f1310a.hasFocusable()) {
                                    if (this.f1211j.e() <= 0) {
                                        view = null;
                                        break;
                                    }
                                    w wVar4 = this.f1210i0;
                                    int i13 = wVar4.l;
                                    int i14 = i13 != -1 ? i13 : 0;
                                    int iB = wVar4.b();
                                    for (int i15 = i14; i15 < iB; i15++) {
                                        z zVarG2 = G(i15);
                                        if (zVarG2 == null) {
                                            break;
                                        }
                                        if (zVarG2.f1310a.hasFocusable()) {
                                            view = zVarG2.f1310a;
                                            break;
                                        }
                                    }
                                    int iMin = Math.min(iB, i14);
                                    do {
                                        iMin--;
                                        if (iMin < 0 || (zVarG = G(iMin)) == null) {
                                            view = null;
                                            break;
                                        }
                                    } while (!zVarG.f1310a.hasFocusable());
                                    view = zVarG.f1310a;
                                } else {
                                    view = zVarK.f1310a;
                                }
                                if (view != null) {
                                    int i16 = this.f1210i0.f1303n;
                                    if (i16 != -1 && (viewFindViewById = view.findViewById(i16)) != null && viewFindViewById.isFocusable()) {
                                        view = viewFindViewById;
                                    }
                                    view.requestFocus();
                                }
                            }
                        }
                    }
                    w wVar5 = this.f1210i0;
                    wVar5.f1302m = -1L;
                    wVar5.l = -1;
                    wVar5.f1303n = -1;
                    return;
                }
                r();
                this.f1222q.y0(this);
                s();
                int i52 = 4;
                this.f1210i0.a(4);
                h0();
                S();
                wVar = this.f1210i0;
                wVar.f1295d = 1;
                if (wVar.f1300j) {
                }
                this.f1222q.p0(this.g);
                w wVar32 = this.f1210i0;
                wVar32.f1294b = wVar32.f1296e;
                this.E = false;
                this.F = false;
                wVar32.f1300j = false;
                wVar32.f1301k = false;
                this.f1222q.f1254f = false;
                arrayList = this.g.f1275b;
                if (arrayList != null) {
                }
                lVar = this.f1222q;
                if (lVar.f1258k) {
                }
                this.f1222q.k0(this.f1210i0);
                T(true);
                j0(false);
                c0 c0Var22 = this.f1213k;
                c0Var22.f1379a.clear();
                c0Var22.f1380b.b();
                int[] iArr22 = this.f1224r0;
                i3 = iArr22[0];
                int i112 = iArr22[1];
                E(iArr22);
                iArr = this.f1224r0;
                if (iArr[0] == i3) {
                    z5 = false;
                }
                if (z5) {
                }
                if (this.f1203e0) {
                    if (isFocused()) {
                    }
                }
                w wVar52 = this.f1210i0;
                wVar52.f1302m = -1L;
                wVar52.l = -1;
                wVar52.f1303n = -1;
                return;
            }
            str = "No layout manager attached; skipping layout";
        }
        Log.e("RecyclerView", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        int iH;
        int id;
        View viewC;
        this.f1210i0.a(1);
        B(this.f1210i0);
        this.f1210i0.f1299i = false;
        h0();
        c0 c0Var = this.f1213k;
        c0Var.f1379a.clear();
        c0Var.f1380b.b();
        S();
        W();
        View focusedChild = (this.f1203e0 && hasFocus() && this.f1220p != null) ? getFocusedChild() : null;
        z zVarJ = (focusedChild == null || (viewC = C(focusedChild)) == null) ? null : J(viewC);
        if (zVarJ == null) {
            w wVar = this.f1210i0;
            wVar.f1302m = -1L;
            wVar.l = -1;
            wVar.f1303n = -1;
        } else {
            w wVar2 = this.f1210i0;
            wVar2.f1302m = this.f1220p.f1241b ? zVarJ.f1313e : -1L;
            if (!this.E) {
                if (zVarJ.l()) {
                    iH = zVarJ.f1312d;
                } else {
                    RecyclerView recyclerView = zVarJ.f1323r;
                    iH = recyclerView == null ? -1 : recyclerView.H(zVarJ);
                }
                wVar2.l = iH;
                w wVar3 = this.f1210i0;
                View focusedChild2 = zVarJ.f1310a;
                loop3: while (true) {
                    id = focusedChild2.getId();
                    while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                        focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                        if (focusedChild2.getId() != -1) {
                            break;
                        }
                    }
                }
                wVar3.f1303n = id;
            }
        }
        w wVar4 = this.f1210i0;
        wVar4.f1298h = wVar4.f1300j && this.f1217m0;
        this.f1217m0 = false;
        this.f1215l0 = false;
        wVar4.g = wVar4.f1301k;
        wVar4.f1296e = this.f1220p.a();
        E(this.f1224r0);
        if (this.f1210i0.f1300j) {
            int iE = this.f1211j.e();
            for (int i3 = 0; i3 < iE; i3++) {
                z zVarK = K(this.f1211j.d(i3));
                if (!zVarK.t() && (!zVarK.j() || this.f1220p.f1241b)) {
                    i iVar = this.N;
                    i.b(zVarK);
                    zVarK.f();
                    this.f1213k.c(zVarK, iVar.h(zVarK));
                    if (this.f1210i0.f1298h && zVarK.o() && !zVarK.l() && !zVarK.t() && !zVarK.j()) {
                        this.f1213k.f1380b.g(I(zVarK), zVarK);
                    }
                }
            }
        }
        if (this.f1210i0.f1301k) {
            int iH2 = this.f1211j.h();
            for (int i5 = 0; i5 < iH2; i5++) {
                z zVarK2 = K(this.f1211j.g(i5));
                if (!zVarK2.t() && zVarK2.f1312d == -1) {
                    zVarK2.f1312d = zVarK2.c;
                }
            }
            w wVar5 = this.f1210i0;
            boolean z4 = wVar5.f1297f;
            wVar5.f1297f = false;
            this.f1222q.j0(this.g, wVar5);
            this.f1210i0.f1297f = z4;
            for (int i6 = 0; i6 < this.f1211j.e(); i6++) {
                z zVarK3 = K(this.f1211j.d(i6));
                if (!zVarK3.t()) {
                    c0.a orDefault = this.f1213k.f1379a.getOrDefault(zVarK3, null);
                    if (!((orDefault == null || (orDefault.f1382a & 4) == 0) ? false : true)) {
                        i.b(zVarK3);
                        boolean zG = zVarK3.g(8192);
                        i iVar2 = this.N;
                        zVarK3.f();
                        i.c cVarH = iVar2.h(zVarK3);
                        if (zG) {
                            Y(zVarK3, cVarH);
                        } else {
                            c0 c0Var2 = this.f1213k;
                            c0.a orDefault2 = c0Var2.f1379a.getOrDefault(zVarK3, null);
                            if (orDefault2 == null) {
                                orDefault2 = c0.a.a();
                                c0Var2.f1379a.put(zVarK3, orDefault2);
                            }
                            orDefault2.f1382a |= 2;
                            orDefault2.f1383b = cVarH;
                        }
                    }
                }
            }
        }
        l();
        T(true);
        j0(false);
        this.f1210i0.f1295d = 2;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z4) {
        z zVarK = K(view);
        if (zVarK != null) {
            if (zVarK.n()) {
                zVarK.f1317j &= -257;
            } else if (!zVarK.t()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(zVarK);
                throw new IllegalArgumentException(androidx.activity.result.a.e(this, sb));
            }
        }
        view.clearAnimation();
        p(view);
        super.removeDetachedView(view, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        v vVar = this.f1222q.f1253e;
        boolean z4 = true;
        if (!(vVar != null && vVar.f1285e) && !O()) {
            z4 = false;
        }
        if (!z4 && view2 != null) {
            a0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        return this.f1222q.t0(this, view, rect, z4, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        int size = this.t.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.t.get(i3).c(z4);
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f1235y != 0 || this.A) {
            this.f1237z = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        h0();
        S();
        this.f1210i0.a(6);
        this.f1209i.c();
        this.f1210i0.f1296e = this.f1220p.a();
        w wVar = this.f1210i0;
        wVar.c = 0;
        wVar.g = false;
        this.f1222q.j0(this.g, wVar);
        w wVar2 = this.f1210i0;
        wVar2.f1297f = false;
        this.f1207h = null;
        wVar2.f1300j = wVar2.f1300j && this.N != null;
        wVar2.f1295d = 4;
        T(true);
        j0(false);
    }

    @Override // android.view.View
    public void scrollBy(int i3, int i5) {
        l lVar = this.f1222q;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.A) {
            return;
        }
        boolean zE = lVar.e();
        boolean zF = this.f1222q.f();
        if (zE || zF) {
            if (!zE) {
                i3 = 0;
            }
            if (!zF) {
                i5 = 0;
            }
            c0(i3, i5, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i3, int i5) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (O()) {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.C |= contentChangeTypes != 0 ? contentChangeTypes : 0;
            i = 1;
        }
        if (i != 0) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.x xVar) {
        this.f1221p0 = xVar;
        g0.o.t(this, xVar);
    }

    public void setAdapter(d dVar) {
        setLayoutFrozen(false);
        d dVar2 = this.f1220p;
        if (dVar2 != null) {
            dVar2.f1240a.unregisterObserver(this.f1204f);
            Objects.requireNonNull(this.f1220p);
        }
        Z();
        androidx.recyclerview.widget.a aVar = this.f1209i;
        aVar.l(aVar.f1358b);
        aVar.l(aVar.c);
        d dVar3 = this.f1220p;
        this.f1220p = dVar;
        if (dVar != null) {
            dVar.f1240a.registerObserver(this.f1204f);
        }
        r rVar = this.g;
        d dVar4 = this.f1220p;
        rVar.b();
        q qVarD = rVar.d();
        Objects.requireNonNull(qVarD);
        if (dVar3 != null) {
            qVarD.f1270b--;
        }
        if (qVarD.f1270b == 0) {
            for (int i3 = 0; i3 < qVarD.f1269a.size(); i3++) {
                qVarD.f1269a.valueAt(i3).f1271a.clear();
            }
        }
        if (dVar4 != null) {
            qVarD.f1270b++;
        }
        this.f1210i0.f1297f = true;
        X(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(g gVar) {
        if (gVar == this.q0) {
            return;
        }
        this.q0 = gVar;
        setChildrenDrawingOrderEnabled(gVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z4) {
        if (z4 != this.l) {
            N();
        }
        this.l = z4;
        super.setClipToPadding(z4);
        if (this.f1233x) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(h hVar) {
        Objects.requireNonNull(hVar);
        this.I = hVar;
        N();
    }

    public void setHasFixedSize(boolean z4) {
        this.f1231w = z4;
    }

    public void setItemAnimator(i iVar) {
        i iVar2 = this.N;
        if (iVar2 != null) {
            iVar2.f();
            this.N.f1242a = null;
        }
        this.N = iVar;
        if (iVar != null) {
            iVar.f1242a = this.n0;
        }
    }

    public void setItemViewCacheSize(int i3) {
        r rVar = this.g;
        rVar.f1277e = i3;
        rVar.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z4) {
        suppressLayout(z4);
    }

    public void setLayoutManager(l lVar) {
        if (lVar == this.f1222q) {
            return;
        }
        l0();
        if (this.f1222q != null) {
            i iVar = this.N;
            if (iVar != null) {
                iVar.f();
            }
            this.f1222q.o0(this.g);
            this.f1222q.p0(this.g);
            this.g.b();
            if (this.v) {
                l lVar2 = this.f1222q;
                r rVar = this.g;
                lVar2.g = false;
                lVar2.Z(this, rVar);
            }
            this.f1222q.C0(null);
            this.f1222q = null;
        } else {
            this.g.b();
        }
        androidx.recyclerview.widget.b bVar = this.f1211j;
        b.a aVar = bVar.f1369b;
        aVar.f1370a = 0L;
        b.a aVar2 = aVar.f1371b;
        if (aVar2 != null) {
            aVar2.g();
        }
        int size = bVar.c.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b.InterfaceC0010b interfaceC0010b = bVar.f1368a;
            View view = bVar.c.get(size);
            androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) interfaceC0010b;
            Objects.requireNonNull(vVar);
            z zVarK = K(view);
            if (zVarK != null) {
                vVar.f1477a.f0(zVarK, zVarK.f1321p);
                zVarK.f1321p = 0;
            }
            bVar.c.remove(size);
        }
        androidx.recyclerview.widget.v vVar2 = (androidx.recyclerview.widget.v) bVar.f1368a;
        int iB = vVar2.b();
        for (int i3 = 0; i3 < iB; i3++) {
            View viewA = vVar2.a(i3);
            vVar2.f1477a.p(viewA);
            viewA.clearAnimation();
        }
        vVar2.f1477a.removeAllViews();
        this.f1222q = lVar;
        if (lVar != null) {
            if (lVar.f1251b != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("LayoutManager ");
                sb.append(lVar);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(androidx.activity.result.a.e(lVar.f1251b, sb));
            }
            lVar.C0(this);
            if (this.v) {
                this.f1222q.g = true;
            }
        }
        this.g.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        g0.g scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f2939d) {
            View view = scrollingChildHelper.c;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            view.stopNestedScroll();
        }
        scrollingChildHelper.f2939d = z4;
    }

    public void setOnFlingListener(n nVar) {
        this.W = nVar;
    }

    @Deprecated
    public void setOnScrollListener(p pVar) {
        this.f1212j0 = pVar;
    }

    public void setPreserveFocusAfterLayout(boolean z4) {
        this.f1203e0 = z4;
    }

    public void setRecycledViewPool(q qVar) {
        r rVar = this.g;
        if (rVar.g != null) {
            r1.f1270b--;
        }
        rVar.g = qVar;
        if (qVar == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        rVar.g.f1270b++;
    }

    public void setRecyclerListener(s sVar) {
        this.f1223r = sVar;
    }

    void setScrollState(int i3) {
        v vVar;
        if (i3 == this.O) {
            return;
        }
        this.O = i3;
        if (i3 != 2) {
            this.f1205f0.c();
            l lVar = this.f1222q;
            if (lVar != null && (vVar = lVar.f1253e) != null) {
                vVar.d();
            }
        }
        l lVar2 = this.f1222q;
        if (lVar2 != null) {
            lVar2.n0(i3);
        }
        p pVar = this.f1212j0;
        if (pVar != null) {
            pVar.a(this, i3);
        }
        List<p> list = this.f1214k0;
        if (list == null) {
            return;
        }
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                this.f1214k0.get(size).a(this, i3);
            }
        }
    }

    public void setScrollingTouchSlop(int i3) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i3 == 0) {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else if (i3 != 1) {
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i3 + "; using default value");
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else {
            scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
        this.V = scaledTouchSlop;
    }

    public void setViewCacheExtension(x xVar) {
        Objects.requireNonNull(this.g);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i3) {
        return getScrollingChildHelper().i(i3, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().j(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z4) {
        if (z4 != this.A) {
            i("Do not suppressLayout in layout or scroll");
            if (z4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.A = true;
                this.B = true;
                l0();
                return;
            }
            this.A = false;
            if (this.f1237z && this.f1222q != null && this.f1220p != null) {
                requestLayout();
            }
            this.f1237z = false;
        }
    }

    public boolean t(int i3, int i5, int[] iArr, int[] iArr2, int i6) {
        return getScrollingChildHelper().c(i3, i5, iArr, null, i6);
    }

    public final void u(int i3, int i5, int i6, int i7, int[] iArr, int i8, int[] iArr2) {
        getScrollingChildHelper().f(i3, i5, i6, i7, iArr, i8, iArr2);
    }

    public void v(int i3, int i5) {
        this.H++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i3, scrollY - i5);
        p pVar = this.f1212j0;
        if (pVar != null) {
            pVar.b(this, i3, i5);
        }
        List<p> list = this.f1214k0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f1214k0.get(size).b(this, i3, i5);
            }
        }
        this.H--;
    }

    public void w() {
        int measuredWidth;
        int measuredHeight;
        if (this.M != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.I.a(this);
        this.M = edgeEffectA;
        if (this.l) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectA.setSize(measuredWidth, measuredHeight);
    }

    public void x() {
        int measuredHeight;
        int measuredWidth;
        if (this.J != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.I.a(this);
        this.J = edgeEffectA;
        if (this.l) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectA.setSize(measuredHeight, measuredWidth);
    }

    public void y() {
        int measuredHeight;
        int measuredWidth;
        if (this.L != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.I.a(this);
        this.L = edgeEffectA;
        if (this.l) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffectA.setSize(measuredHeight, measuredWidth);
    }

    public void z() {
        int measuredWidth;
        int measuredHeight;
        if (this.K != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.I.a(this);
        this.K = edgeEffectA;
        if (this.l) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffectA.setSize(measuredWidth, measuredHeight);
    }
}
