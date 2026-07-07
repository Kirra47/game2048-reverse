package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import h0.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import m0.c;
import q2.l;
import q2.m;
import q2.n;
import v2.f;
import v2.i;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public boolean A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public WeakReference<V> G;
    public WeakReference<View> H;
    public final ArrayList<c> I;
    public VelocityTracker J;
    public int K;
    public int L;
    public boolean M;
    public Map<View, Integer> N;
    public int O;
    public final c.AbstractC0070c P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1809b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1812f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f1814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1816k;
    public i l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public BottomSheetBehavior<V>.e f1818n;
    public ValueAnimator o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1822s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f1823u;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1824w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1825x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1826y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public m0.c f1827z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ View f1828f;
        public final /* synthetic */ int g;

        public a(View view, int i3) {
            this.f1828f = view;
            this.g = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.C(this.f1828f, this.g);
        }
    }

    public class b extends c.AbstractC0070c {
        public b() {
        }

        @Override // m0.c.AbstractC0070c
        public int a(View view, int i3, int i5) {
            return view.getLeft();
        }

        @Override // m0.c.AbstractC0070c
        public int b(View view, int i3, int i5) {
            int iX = BottomSheetBehavior.this.x();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return s.d.C(i3, iX, bottomSheetBehavior.v ? bottomSheetBehavior.F : bottomSheetBehavior.t);
        }

        @Override // m0.c.AbstractC0070c
        public int d(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.v ? bottomSheetBehavior.F : bottomSheetBehavior.t;
        }

        @Override // m0.c.AbstractC0070c
        public void f(int i3) {
            if (i3 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f1825x) {
                    bottomSheetBehavior.B(1);
                }
            }
        }

        @Override // m0.c.AbstractC0070c
        public void g(View view, int i3, int i5, int i6, int i7) {
            BottomSheetBehavior.this.v(i5);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
        
            if (java.lang.Math.abs(r8.getTop() - r7.f1830a.f1819p) < java.lang.Math.abs(r8.getTop() - r7.f1830a.f1821r)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
        
            r9 = r7.f1830a.f1819p;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
        
            if (java.lang.Math.abs(r9 - r7.f1830a.f1821r) < java.lang.Math.abs(r9 - r7.f1830a.t)) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00f0, code lost:
        
            if (r9 < java.lang.Math.abs(r9 - r10.t)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0102, code lost:
        
            if (java.lang.Math.abs(r9 - r1) < java.lang.Math.abs(r9 - r7.f1830a.t)) goto L42;
         */
        @Override // m0.c.AbstractC0070c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void h(View view, float f5, float f6) {
            BottomSheetBehavior bottomSheetBehavior;
            BottomSheetBehavior bottomSheetBehavior2;
            int i3;
            int i5 = 4;
            if (f6 < 0.0f) {
                bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f1809b) {
                    i3 = bottomSheetBehavior.f1820q;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    int i6 = bottomSheetBehavior3.f1821r;
                    if (top > i6) {
                        i3 = i6;
                        i5 = 6;
                    } else {
                        i3 = bottomSheetBehavior3.f1819p;
                    }
                }
                i5 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
                if (bottomSheetBehavior4.v && bottomSheetBehavior4.E(view, f6)) {
                    if (Math.abs(f5) >= Math.abs(f6) || f6 <= 500.0f) {
                        int top2 = view.getTop();
                        BottomSheetBehavior bottomSheetBehavior5 = BottomSheetBehavior.this;
                        if (!(top2 > (bottomSheetBehavior5.x() + bottomSheetBehavior5.F) / 2)) {
                            bottomSheetBehavior = BottomSheetBehavior.this;
                            if (!bottomSheetBehavior.f1809b) {
                            }
                            i3 = bottomSheetBehavior.f1820q;
                            i5 = 3;
                        }
                    }
                    i3 = BottomSheetBehavior.this.F;
                    i5 = 5;
                } else if (f6 == 0.0f || Math.abs(f5) > Math.abs(f6)) {
                    int top3 = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior6 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior6.f1809b) {
                        int i7 = bottomSheetBehavior6.f1821r;
                        if (top3 < i7) {
                        }
                        i3 = BottomSheetBehavior.this.f1821r;
                        i5 = 6;
                    } else if (Math.abs(top3 - bottomSheetBehavior6.f1820q) < Math.abs(top3 - BottomSheetBehavior.this.t)) {
                        bottomSheetBehavior = BottomSheetBehavior.this;
                        i3 = bottomSheetBehavior.f1820q;
                        i5 = 3;
                    }
                    bottomSheetBehavior2 = BottomSheetBehavior.this;
                    i3 = bottomSheetBehavior2.t;
                } else {
                    bottomSheetBehavior2 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior2.f1809b) {
                        int top4 = view.getTop();
                    }
                    i3 = bottomSheetBehavior2.t;
                }
            }
            BottomSheetBehavior.this.F(view, i5, i3, true);
        }

        @Override // m0.c.AbstractC0070c
        public boolean i(View view, int i3) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i5 = bottomSheetBehavior.f1826y;
            if (i5 == 1 || bottomSheetBehavior.M) {
                return false;
            }
            if (i5 == 3 && bottomSheetBehavior.K == i3) {
                WeakReference<View> weakReference = bottomSheetBehavior.H;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.G;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public static abstract class c {
        public abstract void a(View view, float f5);

        public abstract void b(View view, int i3);
    }

    public static class d extends l0.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f1831h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1832i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1833j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1834k;
        public boolean l;

        public static class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new d(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new d[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1831h = parcel.readInt();
            this.f1832i = parcel.readInt();
            this.f1833j = parcel.readInt() == 1;
            this.f1834k = parcel.readInt() == 1;
            this.l = parcel.readInt() == 1;
        }

        public d(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f1831h = bottomSheetBehavior.f1826y;
            this.f1832i = bottomSheetBehavior.f1810d;
            this.f1833j = bottomSheetBehavior.f1809b;
            this.f1834k = bottomSheetBehavior.v;
            this.l = bottomSheetBehavior.f1824w;
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3359f, i3);
            parcel.writeInt(this.f1831h);
            parcel.writeInt(this.f1832i);
            parcel.writeInt(this.f1833j ? 1 : 0);
            parcel.writeInt(this.f1834k ? 1 : 0);
            parcel.writeInt(this.l ? 1 : 0);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final View f1835f;
        public boolean g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1836h;

        public e(View view, int i3) {
            this.f1835f = view;
            this.f1836h = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            m0.c cVar = BottomSheetBehavior.this.f1827z;
            if (cVar == null || !cVar.i(true)) {
                BottomSheetBehavior.this.B(this.f1836h);
            } else {
                View view = this.f1835f;
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                view.postOnAnimation(this);
            }
            this.g = false;
        }
    }

    public BottomSheetBehavior() {
        this.f1808a = 0;
        this.f1809b = true;
        this.f1818n = null;
        this.f1822s = 0.5f;
        this.f1823u = -1.0f;
        this.f1825x = true;
        this.f1826y = 4;
        this.I = new ArrayList<>();
        this.O = -1;
        this.P = new b();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int dimensionPixelOffset;
        int i3;
        super(context, attributeSet);
        this.f1808a = 0;
        this.f1809b = true;
        this.f1818n = null;
        this.f1822s = 0.5f;
        this.f1823u = -1.0f;
        this.f1825x = true;
        this.f1826y = 4;
        this.I = new ArrayList<>();
        this.O = -1;
        this.P = new b();
        this.g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.D);
        this.f1813h = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(1);
        if (zHasValue) {
            u(context, attributeSet, zHasValue, s2.c.a(context, typedArrayObtainStyledAttributes, 1));
        } else {
            u(context, attributeSet, zHasValue, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.o.addUpdateListener(new e2.a(this));
        this.f1823u = typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(7);
        if (typedValuePeekValue == null || (i3 = typedValuePeekValue.data) != -1) {
            z(typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1));
        } else {
            z(i3);
        }
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        if (this.v != z4) {
            this.v = z4;
            if (!z4 && this.f1826y == 5) {
                A(4);
            }
            G();
        }
        this.f1816k = typedArrayObtainStyledAttributes.getBoolean(10, false);
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(4, true);
        if (this.f1809b != z5) {
            this.f1809b = z5;
            if (this.G != null) {
                s();
            }
            B((this.f1809b && this.f1826y == 6) ? 3 : this.f1826y);
            G();
        }
        this.f1824w = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.f1825x = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f1808a = typedArrayObtainStyledAttributes.getInt(8, 0);
        float f5 = typedArrayObtainStyledAttributes.getFloat(5, 0.5f);
        if (f5 <= 0.0f || f5 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f1822s = f5;
        if (this.G != null) {
            this.f1821r = (int) ((1.0f - f5) * this.F);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(3);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
            if (dimensionPixelOffset < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        } else {
            dimensionPixelOffset = typedValuePeekValue2.data;
            if (dimensionPixelOffset < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        }
        this.f1819p = dimensionPixelOffset;
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public void A(int i3) {
        if (i3 == this.f1826y) {
            return;
        }
        if (this.G != null) {
            D(i3);
            return;
        }
        if (i3 == 4 || i3 == 3 || i3 == 6 || (this.v && i3 == 5)) {
            this.f1826y = i3;
        }
    }

    public void B(int i3) {
        V v;
        if (this.f1826y == i3) {
            return;
        }
        this.f1826y = i3;
        WeakReference<V> weakReference = this.G;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i3 == 3) {
            I(true);
        } else if (i3 == 6 || i3 == 5 || i3 == 4) {
            I(false);
        }
        H(i3);
        for (int i5 = 0; i5 < this.I.size(); i5++) {
            this.I.get(i5).b(v, i3);
        }
        G();
    }

    public void C(View view, int i3) {
        int iX;
        int i5;
        if (i3 == 4) {
            iX = this.t;
        } else if (i3 == 6) {
            iX = this.f1821r;
            if (this.f1809b && iX <= (i5 = this.f1820q)) {
                i3 = 3;
                iX = i5;
            }
        } else if (i3 == 3) {
            iX = x();
        } else {
            if (!this.v || i3 != 5) {
                throw new IllegalArgumentException(androidx.activity.result.a.f("Illegal state argument: ", i3));
            }
            iX = this.F;
        }
        F(view, i3, iX, false);
    }

    public final void D(int i3) {
        V v = this.G.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            if (v.isAttachedToWindow()) {
                v.post(new a(v, i3));
                return;
            }
        }
        C(v, i3);
    }

    public boolean E(View view, float f5) {
        if (this.f1824w) {
            return true;
        }
        if (view.getTop() < this.t) {
            return false;
        }
        return Math.abs(((f5 * 0.1f) + ((float) view.getTop())) - ((float) this.t)) / ((float) t()) > 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void F(View view, int i3, int i5, boolean z4) {
        m0.c cVar = this.f1827z;
        boolean z5 = false;
        if (cVar != null) {
            if (!z4) {
                int left = view.getLeft();
                cVar.f3407r = view;
                cVar.c = -1;
                boolean zL = cVar.l(left, i5, 0, 0);
                if (!zL && cVar.f3394a == 0 && cVar.f3407r != null) {
                    cVar.f3407r = null;
                }
                if (zL) {
                }
            } else if (cVar.t(view.getLeft(), i5)) {
                z5 = true;
            }
        }
        if (!z5) {
            B(i3);
            return;
        }
        B(2);
        H(i3);
        if (this.f1818n == null) {
            this.f1818n = new e(view, i3);
        }
        BottomSheetBehavior<V>.e eVar = this.f1818n;
        boolean z6 = eVar.g;
        eVar.f1836h = i3;
        if (z6) {
            return;
        }
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        view.postOnAnimation(eVar);
        this.f1818n.g = true;
    }

    public final void G() {
        V v;
        int i3;
        b.a aVar;
        WeakReference<V> weakReference = this.G;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        o.q(524288, v);
        o.l(v, 0);
        o.q(262144, v);
        o.l(v, 0);
        o.q(1048576, v);
        o.l(v, 0);
        int i5 = this.O;
        if (i5 != -1) {
            o.q(i5, v);
            o.l(v, 0);
        }
        if (this.f1826y != 6) {
            String string = v.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            e2.c cVar = new e2.c(this, 6);
            List<b.a> listJ = o.j(v);
            int i6 = 0;
            int i7 = -1;
            while (true) {
                int[] iArr = o.f2934e;
                if (i6 >= iArr.length || i7 != -1) {
                    break;
                }
                int i8 = iArr[i6];
                boolean z4 = true;
                for (int i9 = 0; i9 < listJ.size(); i9++) {
                    z4 &= listJ.get(i9).a() != i8;
                }
                if (z4) {
                    i7 = i8;
                }
                i6++;
            }
            if (i7 != -1) {
                o.a(v, new b.a(null, i7, string, cVar, null));
            }
            this.O = i7;
        }
        if (this.v && this.f1826y != 5) {
            y(v, b.a.f3060j, 5);
        }
        int i10 = this.f1826y;
        if (i10 == 3) {
            i3 = this.f1809b ? 4 : 6;
            aVar = b.a.f3059i;
        } else {
            if (i10 != 4) {
                if (i10 != 6) {
                    return;
                }
                y(v, b.a.f3059i, 4);
                y(v, b.a.f3058h, 3);
                return;
            }
            i3 = this.f1809b ? 3 : 6;
            aVar = b.a.f3058h;
        }
        y(v, aVar, i3);
    }

    public final void H(int i3) {
        ValueAnimator valueAnimator;
        if (i3 == 2) {
            return;
        }
        boolean z4 = i3 == 3;
        if (this.f1817m != z4) {
            this.f1817m = z4;
            if (this.f1814i == null || (valueAnimator = this.o) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.o.reverse();
                return;
            }
            float f5 = z4 ? 0.0f : 1.0f;
            this.o.setFloatValues(1.0f - f5, f5);
            this.o.start();
        }
    }

    public final void I(boolean z4) {
        WeakReference<V> weakReference = this.G;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z4) {
                if (this.N != null) {
                    return;
                } else {
                    this.N = new HashMap(childCount);
                }
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if (childAt != this.G.get() && z4) {
                    this.N.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z4) {
                return;
            }
            this.N = null;
        }
    }

    public final void J(boolean z4) {
        V v;
        if (this.G != null) {
            s();
            if (this.f1826y != 4 || (v = this.G.get()) == null) {
                return;
            }
            if (z4) {
                D(this.f1826y);
            } else {
                v.requestLayout();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void c(CoordinatorLayout.f fVar) {
        this.G = null;
        this.f1827z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void f() {
        this.G = null;
        this.f1827z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        m0.c cVar;
        if (!v.isShown() || !this.f1825x) {
            this.A = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x4 = (int) motionEvent.getX();
            this.L = (int) motionEvent.getY();
            if (this.f1826y != 2) {
                WeakReference<View> weakReference = this.H;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.p(view, x4, this.L)) {
                    this.K = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.M = true;
                }
            }
            this.A = this.K == -1 && !coordinatorLayout.p(v, x4, this.L);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.M = false;
            this.K = -1;
            if (this.A) {
                this.A = false;
                return false;
            }
        }
        if (!this.A && (cVar = this.f1827z) != null && cVar.u(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.H;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.A || this.f1826y == 1 || coordinatorLayout.p(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f1827z == null || Math.abs(((float) this.L) - motionEvent.getY()) <= ((float) this.f1827z.f3395b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v, int i3) {
        int iX;
        f fVar;
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.G == null) {
            this.f1812f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            if (Build.VERSION.SDK_INT >= 29 && !this.f1816k && !this.f1811e) {
                o.b.d(v, new l(new e2.b(this), new n.b(v.getPaddingStart(), v.getPaddingTop(), v.getPaddingEnd(), v.getPaddingBottom())));
                if (v.isAttachedToWindow()) {
                    v.requestApplyInsets();
                } else {
                    v.addOnAttachStateChangeListener(new m());
                }
            }
            this.G = new WeakReference<>(v);
            if (this.f1813h && (fVar = this.f1814i) != null) {
                v.setBackground(fVar);
            }
            f fVar2 = this.f1814i;
            if (fVar2 != null) {
                float elevation = this.f1823u;
                if (elevation == -1.0f) {
                    elevation = v.getElevation();
                }
                fVar2.o(elevation);
                boolean z4 = this.f1826y == 3;
                this.f1817m = z4;
                this.f1814i.q(z4 ? 0.0f : 1.0f);
            }
            G();
            if (v.getImportantForAccessibility() == 0) {
                v.setImportantForAccessibility(1);
            }
        }
        if (this.f1827z == null) {
            this.f1827z = new m0.c(coordinatorLayout.getContext(), coordinatorLayout, this.P);
        }
        int top = v.getTop();
        coordinatorLayout.r(v, i3);
        this.E = coordinatorLayout.getWidth();
        this.F = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.D = height;
        this.f1820q = Math.max(0, this.F - height);
        this.f1821r = (int) ((1.0f - this.f1822s) * this.F);
        s();
        int i5 = this.f1826y;
        if (i5 == 3) {
            iX = x();
        } else if (i5 == 6) {
            iX = this.f1821r;
        } else if (this.v && i5 == 5) {
            iX = this.F;
        } else {
            if (i5 != 4) {
                if (i5 == 1 || i5 == 2) {
                    o.n(v, top - v.getTop());
                }
                this.H = new WeakReference<>(w(v));
                return true;
            }
            iX = this.t;
        }
        o.n(v, iX);
        this.H = new WeakReference<>(w(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean j(CoordinatorLayout coordinatorLayout, V v, View view, float f5, float f6) {
        WeakReference<View> weakReference = this.H;
        return (weakReference == null || view != weakReference.get() || this.f1826y == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void k(CoordinatorLayout coordinatorLayout, V v, View view, int i3, int i5, int[] iArr, int i6) {
        int i7;
        if (i6 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.H;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i8 = top - i5;
        if (i5 > 0) {
            if (i8 < x()) {
                iArr[1] = top - x();
                o.n(v, -iArr[1]);
                i7 = 3;
                B(i7);
            } else {
                if (!this.f1825x) {
                    return;
                }
                iArr[1] = i5;
                o.n(v, -i5);
                B(1);
            }
        } else if (i5 < 0 && !view.canScrollVertically(-1)) {
            int i9 = this.t;
            if (i8 > i9 && !this.v) {
                iArr[1] = top - i9;
                o.n(v, -iArr[1]);
                i7 = 4;
                B(i7);
            } else {
                if (!this.f1825x) {
                    return;
                }
                iArr[1] = i5;
                o.n(v, -i5);
                B(1);
            }
        }
        v(v.getTop());
        this.B = i5;
        this.C = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void l(CoordinatorLayout coordinatorLayout, V v, View view, int i3, int i5, int i6, int i7, int i8, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void n(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        d dVar = (d) parcelable;
        int i3 = this.f1808a;
        if (i3 != 0) {
            if (i3 == -1 || (i3 & 1) == 1) {
                this.f1810d = dVar.f1832i;
            }
            if (i3 == -1 || (i3 & 2) == 2) {
                this.f1809b = dVar.f1833j;
            }
            if (i3 == -1 || (i3 & 4) == 4) {
                this.v = dVar.f1834k;
            }
            if (i3 == -1 || (i3 & 8) == 8) {
                this.f1824w = dVar.l;
            }
        }
        int i5 = dVar.f1831h;
        if (i5 == 1 || i5 == 2) {
            this.f1826y = 4;
        } else {
            this.f1826y = i5;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable o(CoordinatorLayout coordinatorLayout, V v) {
        return new d((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean p(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i3, int i5) {
        this.B = 0;
        this.C = false;
        return (i3 & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r2 < java.lang.Math.abs(r2 - r1.t)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0093, code lost:
    
        if (java.lang.Math.abs(r2 - r4) < java.lang.Math.abs(r2 - r1.t)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ae, code lost:
    
        if (java.lang.Math.abs(r2 - r1.f1821r) < java.lang.Math.abs(r2 - r1.t)) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(CoordinatorLayout coordinatorLayout, V v, View view, int i3) {
        int i5;
        int i6;
        float yVelocity;
        int i7 = 3;
        if (v.getTop() == x()) {
            B(3);
            return;
        }
        WeakReference<View> weakReference = this.H;
        if (weakReference != null && view == weakReference.get() && this.C) {
            if (this.B > 0) {
                if (!this.f1809b) {
                    int top = v.getTop();
                    i5 = this.f1821r;
                    if (top > i5) {
                        i7 = 6;
                        i6 = i5;
                    } else {
                        i6 = this.f1819p;
                    }
                }
                i6 = this.f1820q;
            } else if (this.v) {
                VelocityTracker velocityTracker = this.J;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.c);
                    yVelocity = this.J.getYVelocity(this.K);
                }
                if (E(v, yVelocity)) {
                    i6 = this.F;
                    i7 = 5;
                }
            } else if (this.B == 0) {
                int top2 = v.getTop();
                if (!this.f1809b) {
                    int i8 = this.f1821r;
                    if (top2 < i8) {
                    }
                    i5 = this.f1821r;
                    i7 = 6;
                    i6 = i5;
                } else if (Math.abs(top2 - this.f1820q) < Math.abs(top2 - this.t)) {
                    i6 = this.f1820q;
                }
                i6 = this.t;
                i7 = 4;
            } else {
                if (!this.f1809b) {
                    int top3 = v.getTop();
                }
                i6 = this.t;
                i7 = 4;
            }
            F(v, i7, i6, false);
            this.C = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1826y == 1 && actionMasked == 0) {
            return true;
        }
        m0.c cVar = this.f1827z;
        if (cVar != null) {
            cVar.n(motionEvent);
        }
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (this.f1827z != null && actionMasked == 2 && !this.A) {
            float fAbs = Math.abs(this.L - motionEvent.getY());
            m0.c cVar2 = this.f1827z;
            if (fAbs > cVar2.f3395b) {
                cVar2.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.A;
    }

    public final void s() {
        int iT = t();
        if (this.f1809b) {
            this.t = Math.max(this.F - iT, this.f1820q);
        } else {
            this.t = this.F - iT;
        }
    }

    public final int t() {
        int i3;
        return this.f1811e ? Math.min(Math.max(this.f1812f, this.F - ((this.E * 9) / 16)), this.D) : (this.f1816k || (i3 = this.f1815j) <= 0) ? this.f1810d : Math.max(this.f1810d, i3 + this.g);
    }

    public final void u(Context context, AttributeSet attributeSet, boolean z4, ColorStateList colorStateList) {
        if (this.f1813h) {
            this.l = i.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
            f fVar = new f(this.l);
            this.f1814i = fVar;
            fVar.f4100f.f4118b = new n2.a(context);
            fVar.w();
            if (z4 && colorStateList != null) {
                this.f1814i.p(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
            this.f1814i.setTint(typedValue.data);
        }
    }

    public void v(int i3) {
        float f5;
        float fX;
        V v = this.G.get();
        if (v == null || this.I.isEmpty()) {
            return;
        }
        int i5 = this.t;
        if (i3 > i5 || i5 == x()) {
            int i6 = this.t;
            f5 = i6 - i3;
            fX = this.F - i6;
        } else {
            int i7 = this.t;
            f5 = i7 - i3;
            fX = i7 - x();
        }
        float f6 = f5 / fX;
        for (int i8 = 0; i8 < this.I.size(); i8++) {
            this.I.get(i8).a(v, f6);
        }
    }

    public View w(View view) {
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewW = w(viewGroup.getChildAt(i3));
            if (viewW != null) {
                return viewW;
            }
        }
        return null;
    }

    public int x() {
        return this.f1809b ? this.f1820q : this.f1819p;
    }

    public final void y(V v, b.a aVar, int i3) {
        o.r(v, aVar, null, new e2.c(this, i3));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void z(int i3) {
        boolean z4 = true;
        if (i3 == -1) {
            if (this.f1811e) {
                z4 = false;
            } else {
                this.f1811e = true;
            }
        } else if (this.f1811e || this.f1810d != i3) {
            this.f1811e = false;
            this.f1810d = Math.max(0, i3);
        }
        if (z4) {
            J(false);
        }
    }
}
