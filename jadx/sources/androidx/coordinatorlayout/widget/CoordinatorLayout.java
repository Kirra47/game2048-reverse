package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.magicalstory.game2048.R;
import g0.j;
import g0.k;
import g0.o;
import g0.q;
import g0.t;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements g0.h, g0.i {
    public static final ThreadLocal<Map<String, Constructor<c>>> A;
    public static final Comparator<View> B;
    public static final f0.c<Rect> C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f793y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Class<?>[] f794z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<View> f795f;
    public final p.c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<View> f796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<View> f797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f799k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f801n;
    public View o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f802p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f803q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f804r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public t f805s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f806u;
    public ViewGroup.OnHierarchyChangeListener v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public k f807w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final j f808x;

    public class a implements k {
        public a() {
        }

        @Override // g0.k
        public t a(View view, t tVar) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!Objects.equals(coordinatorLayout.f805s, tVar)) {
                coordinatorLayout.f805s = tVar;
                boolean z4 = tVar.d() > 0;
                coordinatorLayout.t = z4;
                coordinatorLayout.setWillNotDraw(!z4 && coordinatorLayout.getBackground() == null);
                if (!tVar.f()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = coordinatorLayout.getChildAt(i3);
                        WeakHashMap<View, q> weakHashMap = o.f2931a;
                        if (childAt.getFitsSystemWindows() && ((f) childAt.getLayoutParams()).f811a != null && tVar.f()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return tVar;
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v, Rect rect) {
            return false;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public void c(f fVar) {
        }

        public boolean d(CoordinatorLayout coordinatorLayout, V v, View view) {
            return false;
        }

        public void e(CoordinatorLayout coordinatorLayout, V v, View view) {
        }

        public void f() {
        }

        public boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v, int i3) {
            return false;
        }

        public boolean i(CoordinatorLayout coordinatorLayout, V v, int i3, int i5, int i6, int i7) {
            return false;
        }

        public boolean j(CoordinatorLayout coordinatorLayout, V v, View view, float f5, float f6) {
            return false;
        }

        public void k(CoordinatorLayout coordinatorLayout, V v, View view, int i3, int i5, int[] iArr, int i6) {
        }

        public void l(CoordinatorLayout coordinatorLayout, V v, View view, int i3, int i5, int i6, int i7, int i8, int[] iArr) {
            iArr[0] = iArr[0] + i6;
            iArr[1] = iArr[1] + i7;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v, Rect rect, boolean z4) {
            return false;
        }

        public void n(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        }

        public Parcelable o(CoordinatorLayout coordinatorLayout, V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean p(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i3, int i5) {
            return false;
        }

        public void q(CoordinatorLayout coordinatorLayout, V v, View view, int i3) {
        }

        public boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface d {
        Class<? extends c> value();
    }

    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.v;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.q(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.v;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f812b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f813d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f814e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f815f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f816h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f817i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f818j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public View f819k;
        public View l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f820m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f821n;
        public boolean o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f822p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final Rect f823q;

        public f(int i3, int i5) {
            super(i3, i5);
            this.f812b = false;
            this.c = 0;
            this.f813d = 0;
            this.f814e = -1;
            this.f815f = -1;
            this.g = 0;
            this.f816h = 0;
            this.f823q = new Rect();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Context context, AttributeSet attributeSet) {
            c cVarNewInstance;
            super(context, attributeSet);
            this.f812b = false;
            this.c = 0;
            this.f813d = 0;
            this.f814e = -1;
            this.f815f = -1;
            this.g = 0;
            this.f816h = 0;
            this.f823q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3824w);
            this.c = typedArrayObtainStyledAttributes.getInteger(0, 0);
            this.f815f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            this.f813d = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.f814e = typedArrayObtainStyledAttributes.getInteger(6, -1);
            this.g = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.f816h = typedArrayObtainStyledAttributes.getInt(4, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
            this.f812b = zHasValue;
            if (zHasValue) {
                String string = typedArrayObtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.f793y;
                if (TextUtils.isEmpty(string)) {
                    cVarNewInstance = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.f793y;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<c>>> threadLocal = CoordinatorLayout.A;
                        Map<String, Constructor<c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f794z);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        cVarNewInstance = constructor.newInstance(context, attributeSet);
                    } catch (Exception e5) {
                        throw new RuntimeException(androidx.activity.result.a.i("Could not inflate Behavior subclass ", string), e5);
                    }
                }
                this.f811a = cVarNewInstance;
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f811a;
            if (cVar != null) {
                cVar.c(this);
            }
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f812b = false;
            this.c = 0;
            this.f813d = 0;
            this.f814e = -1;
            this.f815f = -1;
            this.g = 0;
            this.f816h = 0;
            this.f823q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f812b = false;
            this.c = 0;
            this.f813d = 0;
            this.f814e = -1;
            this.f815f = -1;
            this.g = 0;
            this.f816h = 0;
            this.f823q = new Rect();
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f812b = false;
            this.c = 0;
            this.f813d = 0;
            this.f814e = -1;
            this.f815f = -1;
            this.g = 0;
            this.f816h = 0;
            this.f823q = new Rect();
        }

        public boolean a(int i3) {
            if (i3 == 0) {
                return this.f821n;
            }
            if (i3 != 1) {
                return false;
            }
            return this.o;
        }

        public void b(c cVar) {
            c cVar2 = this.f811a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.f();
                }
                this.f811a = cVar;
                this.f812b = true;
                if (cVar != null) {
                    cVar.c(this);
                }
            }
        }

        public void c(int i3, boolean z4) {
            if (i3 == 0) {
                this.f821n = z4;
            } else {
                if (i3 != 1) {
                    return;
                }
                this.o = z4;
            }
        }
    }

    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.q(0);
            return true;
        }
    }

    public static class h extends l0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public SparseArray<Parcelable> f825h;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new h[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i3 = parcel.readInt();
            int[] iArr = new int[i3];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f825h = new SparseArray<>(i3);
            for (int i5 = 0; i5 < i3; i5++) {
                this.f825h.append(iArr[i5], parcelableArray[i5]);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3359f, i3);
            SparseArray<Parcelable> sparseArray = this.f825h;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i5 = 0; i5 < size; i5++) {
                iArr[i5] = this.f825h.keyAt(i5);
                parcelableArr[i5] = this.f825h.valueAt(i5);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i3);
        }
    }

    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public int compare(View view, View view2) {
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            float z4 = view.getZ();
            float z5 = view2.getZ();
            if (z4 > z5) {
                return -1;
            }
            return z4 < z5 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f793y = r02 != null ? r02.getName() : null;
        B = new i();
        f794z = new Class[]{Context.class, AttributeSet.class};
        A = new ThreadLocal<>();
        C = new f0.d(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f795f = new ArrayList();
        this.g = new p.c(1);
        this.f796h = new ArrayList();
        this.f797i = new ArrayList();
        this.f798j = new int[2];
        this.f799k = new int[2];
        this.f808x = new j();
        int[] iArr = s.d.v;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f801n = resources.getIntArray(resourceId);
            float f5 = resources.getDisplayMetrics().density;
            int length = this.f801n.length;
            for (int i3 = 0; i3 < length; i3++) {
                this.f801n[i3] = (int) (r3[i3] * f5);
            }
        }
        this.f806u = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        y();
        super.setOnHierarchyChangeListener(new e());
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) ((f0.d) C).b();
        return rect == null ? new Rect() : rect;
    }

    public final void b(f fVar, Rect rect, int i3, int i5) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i3) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i5) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i3 + iMax, i5 + iMax2);
    }

    public void c(View view, boolean z4, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z4) {
            f(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public List<View> d(View view) {
        p.c cVar = this.g;
        int i3 = ((n.g) cVar.f3531b).f3454h;
        ArrayList arrayList = null;
        for (int i5 = 0; i5 < i3; i5++) {
            ArrayList arrayList2 = (ArrayList) ((n.g) cVar.f3531b).l(i5);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(((n.g) cVar.f3531b).h(i5));
            }
        }
        this.f797i.clear();
        if (arrayList != null) {
            this.f797i.addAll(arrayList);
        }
        return this.f797i;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j3) {
        c cVar = ((f) view.getLayoutParams()).f811a;
        if (cVar != null) {
            Objects.requireNonNull(cVar);
        }
        return super.drawChild(canvas, view, j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f806u;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public List<View> e(View view) {
        List list = (List) ((n.g) this.g.f3531b).getOrDefault(view, null);
        this.f797i.clear();
        if (list != null) {
            this.f797i.addAll(list);
        }
        return this.f797i;
    }

    public void f(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = u.a.f3971a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = u.a.f3971a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        u.a.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = u.a.f3972b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final void g(int i3, Rect rect, Rect rect2, f fVar, int i5, int i6) {
        int i7 = fVar.c;
        if (i7 == 0) {
            i7 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, i3);
        int i8 = fVar.f813d;
        if ((i8 & 7) == 0) {
            i8 |= 8388611;
        }
        if ((i8 & 112) == 0) {
            i8 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i8, i3);
        int i9 = absoluteGravity & 7;
        int i10 = absoluteGravity & 112;
        int i11 = absoluteGravity2 & 7;
        int i12 = absoluteGravity2 & 112;
        int iWidth = i11 != 1 ? i11 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i12 != 16 ? i12 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i9 == 1) {
            iWidth -= i5 / 2;
        } else if (i9 != 5) {
            iWidth -= i5;
        }
        if (i10 == 16) {
            iHeight -= i6 / 2;
        } else if (i10 != 80) {
            iHeight -= i6;
        }
        rect2.set(iWidth, iHeight, i5 + iWidth, i6 + iHeight);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.f795f);
    }

    public final t getLastWindowInsets() {
        return this.f805s;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f808x.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f806u;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // g0.h
    public void h(View view, View view2, int i3, int i5) {
        j jVar = this.f808x;
        if (i5 == 1) {
            jVar.f2928b = i3;
        } else {
            jVar.f2927a = i3;
        }
        this.f802p = view2;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            ((f) getChildAt(i6).getLayoutParams()).a(i5);
        }
    }

    @Override // g0.h
    public void i(View view, int i3) {
        j jVar = this.f808x;
        if (i3 == 1) {
            jVar.f2928b = 0;
        } else {
            jVar.f2927a = 0;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i3)) {
                c cVar = fVar.f811a;
                if (cVar != null) {
                    cVar.q(this, childAt, view, i3);
                }
                fVar.c(i3, false);
                fVar.f822p = false;
            }
        }
        this.f802p = null;
    }

    @Override // g0.h
    public void j(View view, int i3, int i5, int[] iArr, int i6) {
        c cVar;
        int childCount = getChildCount();
        boolean z4 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i6) && (cVar = fVar.f811a) != null) {
                    int[] iArr2 = this.f798j;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.k(this, childAt, view, i3, i5, iArr2, i6);
                    int[] iArr3 = this.f798j;
                    iMax = i3 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f798j;
                    iMax2 = i5 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z4 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z4) {
            q(1);
        }
    }

    public final int k(int i3) {
        StringBuilder sb;
        int[] iArr = this.f801n;
        if (iArr == null) {
            sb = new StringBuilder();
            sb.append("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i3);
        } else {
            if (i3 >= 0 && i3 < iArr.length) {
                return iArr[i3];
            }
            sb = new StringBuilder();
            sb.append("Keyline index ");
            sb.append(i3);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f l(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f812b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.b(behavior);
            } else {
                d dVar = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    dVar = (d) superclass.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        fVar.b(dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e5) {
                        StringBuilder sbL = androidx.activity.result.a.l("Default behavior class ");
                        sbL.append(dVar.value().getName());
                        sbL.append(" could not be instantiated. Did you forget a default constructor?");
                        Log.e("CoordinatorLayout", sbL.toString(), e5);
                    }
                }
            }
            fVar.f812b = true;
        }
        return fVar;
    }

    @Override // g0.i
    public void m(View view, int i3, int i5, int i6, int i7, int i8, int[] iArr) {
        c cVar;
        int childCount = getChildCount();
        boolean z4 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i8) && (cVar = fVar.f811a) != null) {
                    int[] iArr2 = this.f798j;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.l(this, childAt, view, i3, i5, i6, i7, i8, iArr2);
                    int[] iArr3 = this.f798j;
                    iMax = i6 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i7 > 0 ? Math.max(iMax2, this.f798j[1]) : Math.min(iMax2, this.f798j[1]);
                    z4 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z4) {
            q(1);
        }
    }

    @Override // g0.h
    public void n(View view, int i3, int i5, int i6, int i7, int i8) {
        m(view, i3, i5, i6, i7, 0, this.f799k);
    }

    @Override // g0.h
    public boolean o(View view, View view2, int i3, int i5) {
        int childCount = getChildCount();
        boolean z4 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.f811a;
                if (cVar != null) {
                    boolean zP = cVar.p(this, childAt, view, view2, i3, i5);
                    z4 |= zP;
                    fVar.c(i5, zP);
                } else {
                    fVar.c(i5, false);
                }
            }
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        v(false);
        if (this.f804r) {
            if (this.f803q == null) {
                this.f803q = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f803q);
        }
        if (this.f805s == null) {
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            if (getFitsSystemWindows()) {
                requestApplyInsets();
            }
        }
        this.f800m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v(false);
        if (this.f804r && this.f803q != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f803q);
        }
        View view = this.f802p;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f800m = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.t || this.f806u == null) {
            return;
        }
        t tVar = this.f805s;
        int iD = tVar != null ? tVar.d() : 0;
        if (iD > 0) {
            this.f806u.setBounds(0, 0, getWidth(), iD);
            this.f806u.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v(true);
        }
        boolean zT = t(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            v(true);
        }
        return zT;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        c cVar;
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        int layoutDirection = getLayoutDirection();
        int size = this.f795f.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view = this.f795f.get(i8);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f811a) == null || !cVar.h(this, view, layoutDirection))) {
                r(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0187  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i3, int i5) {
        boolean z4;
        int i6;
        int iMax;
        int i7;
        int i8;
        c cVar;
        f fVar;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z5;
        u();
        int childCount = getChildCount();
        int i15 = 0;
        while (true) {
            if (i15 >= childCount) {
                z4 = false;
                break;
            }
            View childAt = getChildAt(i15);
            p.c cVar2 = this.g;
            int i16 = ((n.g) cVar2.f3531b).f3454h;
            int i17 = 0;
            while (true) {
                if (i17 < i16) {
                    ArrayList arrayList = (ArrayList) ((n.g) cVar2.f3531b).l(i17);
                    if (arrayList != null && arrayList.contains(childAt)) {
                        z5 = true;
                        break;
                    }
                    i17++;
                } else {
                    z5 = false;
                    break;
                }
            }
            if (z5) {
                z4 = true;
                break;
            }
            i15++;
        }
        if (z4 != this.f804r) {
            if (z4) {
                if (this.f800m) {
                    if (this.f803q == null) {
                        this.f803q = new g();
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.f803q);
                }
                this.f804r = true;
            } else {
                if (this.f800m && this.f803q != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.f803q);
                }
                this.f804r = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        int layoutDirection = getLayoutDirection();
        boolean z6 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        int i18 = paddingLeft + paddingRight;
        int i19 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z7 = this.f805s != null && getFitsSystemWindows();
        int size3 = this.f795f.size();
        int i20 = suggestedMinimumWidth;
        int i21 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i22 = 0;
        while (i22 < size3) {
            View view = this.f795f.get(i22);
            if (view.getVisibility() == 8) {
                i13 = i22;
                i10 = size3;
                i11 = paddingLeft;
            } else {
                f fVar2 = (f) view.getLayoutParams();
                int i23 = fVar2.f814e;
                if (i23 < 0 || mode == 0) {
                    i6 = iCombineMeasuredStates;
                } else {
                    int iK = k(i23);
                    int i24 = fVar2.c;
                    if (i24 == 0) {
                        i24 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i24, layoutDirection) & 7;
                    i6 = iCombineMeasuredStates;
                    if ((absoluteGravity == 3 && !z6) || (absoluteGravity == 5 && z6)) {
                        iMax = Math.max(0, (size - paddingRight) - iK);
                    } else if ((absoluteGravity == 5 && !z6) || (absoluteGravity == 3 && z6)) {
                        iMax = Math.max(0, iK - paddingLeft);
                    }
                    if (z7 || view.getFitsSystemWindows()) {
                        i7 = i3;
                        i8 = i5;
                    } else {
                        int iC = this.f805s.c() + this.f805s.b();
                        int iA = this.f805s.a() + this.f805s.d();
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        i7 = iMakeMeasureSpec;
                        i8 = iMakeMeasureSpec2;
                    }
                    cVar = fVar2.f811a;
                    if (cVar == null) {
                        fVar = fVar2;
                        i12 = i6;
                        i13 = i22;
                        i9 = i21;
                        i11 = paddingLeft;
                        i14 = i20;
                        i10 = size3;
                        if (!cVar.i(this, view, i7, iMax, i8, 0)) {
                        }
                        f fVar3 = fVar;
                        int iMax2 = Math.max(i14, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin + ((ViewGroup.MarginLayoutParams) fVar3).rightMargin);
                        int iMax3 = Math.max(i9, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) fVar3).topMargin + ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i12, view.getMeasuredState());
                        i20 = iMax2;
                        i21 = iMax3;
                    } else {
                        fVar = fVar2;
                        i9 = i21;
                        i10 = size3;
                        i11 = paddingLeft;
                        i12 = i6;
                        i13 = i22;
                        i14 = i20;
                    }
                    measureChildWithMargins(view, i7, iMax, i8, 0);
                    f fVar32 = fVar;
                    int iMax22 = Math.max(i14, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) fVar32).leftMargin + ((ViewGroup.MarginLayoutParams) fVar32).rightMargin);
                    int iMax32 = Math.max(i9, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) fVar32).topMargin + ((ViewGroup.MarginLayoutParams) fVar32).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i12, view.getMeasuredState());
                    i20 = iMax22;
                    i21 = iMax32;
                }
                iMax = 0;
                if (z7) {
                    i7 = i3;
                    i8 = i5;
                    cVar = fVar2.f811a;
                    if (cVar == null) {
                    }
                    measureChildWithMargins(view, i7, iMax, i8, 0);
                    f fVar322 = fVar;
                    int iMax222 = Math.max(i14, view.getMeasuredWidth() + i18 + ((ViewGroup.MarginLayoutParams) fVar322).leftMargin + ((ViewGroup.MarginLayoutParams) fVar322).rightMargin);
                    int iMax322 = Math.max(i9, view.getMeasuredHeight() + i19 + ((ViewGroup.MarginLayoutParams) fVar322).topMargin + ((ViewGroup.MarginLayoutParams) fVar322).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i12, view.getMeasuredState());
                    i20 = iMax222;
                    i21 = iMax322;
                }
            }
            i22 = i13 + 1;
            paddingLeft = i11;
            size3 = i10;
        }
        int i25 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i20, i3, (-16777216) & i25), View.resolveSizeAndState(i21, i5, i25 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f5, float f6, boolean z4) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.f811a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f5, float f6) {
        c cVar;
        int childCount = getChildCount();
        boolean zJ = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f811a) != null) {
                    zJ |= cVar.j(this, childAt, view, f5, f6);
                }
            }
        }
        return zJ;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i5, int[] iArr) {
        j(view, i3, i5, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i5, int i6, int i7) {
        m(view, i3, i5, i6, i7, 0, this.f799k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        h(view, view2, i3, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f3359f);
        SparseArray<Parcelable> sparseArray = hVar.f825h;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            c cVar = l(childAt).f811a;
            if (id != -1 && cVar != null && (parcelable2 = sparseArray.get(id)) != null) {
                cVar.n(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableO;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).f811a;
            if (id != -1 && cVar != null && (parcelableO = cVar.o(this, childAt)) != null) {
                sparseArray.append(id, parcelableO);
            }
        }
        hVar.f825h = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        return o(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        i(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[PHI: r3
      0x0029: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:9:0x0020, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zT;
        boolean zR;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.o == null) {
            zT = t(motionEvent, 1);
            if (!zT) {
                zR = false;
            }
            motionEventObtain = null;
            if (this.o != null) {
                zR |= super.onTouchEvent(motionEvent);
            } else if (zT) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                v(false);
            }
            return zR;
        }
        zT = false;
        c cVar = ((f) this.o.getLayoutParams()).f811a;
        if (cVar != null) {
            zR = cVar.r(this, this.o, motionEvent);
        }
        motionEventObtain = null;
        if (this.o != null) {
        }
        if (motionEventObtain != null) {
        }
        if (actionMasked != 1) {
            v(false);
        }
        return zR;
    }

    public boolean p(View view, int i3, int i5) {
        Rect rectA = a();
        f(view, rectA);
        try {
            return rectA.contains(i3, i5);
        } finally {
            rectA.setEmpty();
            ((f0.d) C).a(rectA);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(int i3) {
        int i5;
        Rect rect;
        int i6;
        boolean zD;
        boolean z4;
        boolean z5;
        int width;
        int i7;
        int i8;
        int i9;
        int height;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Rect rect2;
        int i15;
        f fVar;
        c cVar;
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        int layoutDirection = getLayoutDirection();
        int size = this.f795f.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i16 = 0;
        while (i16 < size) {
            View view = this.f795f.get(i16);
            f fVar2 = (f) view.getLayoutParams();
            if (i3 == 0 && view.getVisibility() == 8) {
                i6 = size;
                rect = rectA3;
                i5 = i16;
            } else {
                int i17 = 0;
                while (i17 < i16) {
                    if (fVar2.l == this.f795f.get(i17)) {
                        f fVar3 = (f) view.getLayoutParams();
                        if (fVar3.f819k != null) {
                            Rect rectA4 = a();
                            Rect rectA5 = a();
                            Rect rectA6 = a();
                            f(fVar3.f819k, rectA4);
                            c(view, false, rectA5);
                            int measuredWidth = view.getMeasuredWidth();
                            i14 = size;
                            int measuredHeight = view.getMeasuredHeight();
                            i15 = i16;
                            i13 = i17;
                            rect2 = rectA3;
                            fVar = fVar2;
                            g(layoutDirection, rectA4, rectA6, fVar3, measuredWidth, measuredHeight);
                            boolean z6 = (rectA6.left == rectA5.left && rectA6.top == rectA5.top) ? false : true;
                            b(fVar3, rectA6, measuredWidth, measuredHeight);
                            int i18 = rectA6.left - rectA5.left;
                            int i19 = rectA6.top - rectA5.top;
                            if (i18 != 0) {
                                o.m(view, i18);
                            }
                            if (i19 != 0) {
                                o.n(view, i19);
                            }
                            if (z6 && (cVar = fVar3.f811a) != null) {
                                cVar.d(this, view, fVar3.f819k);
                            }
                            rectA4.setEmpty();
                            f0.d dVar = (f0.d) C;
                            dVar.a(rectA4);
                            rectA5.setEmpty();
                            dVar.a(rectA5);
                            rectA6.setEmpty();
                            dVar.a(rectA6);
                        } else {
                            i13 = i17;
                            i14 = size;
                            rect2 = rectA3;
                            i15 = i16;
                            fVar = fVar2;
                        }
                    }
                    i17 = i13 + 1;
                    fVar2 = fVar;
                    size = i14;
                    i16 = i15;
                    rectA3 = rect2;
                }
                int i20 = size;
                Rect rect3 = rectA3;
                i5 = i16;
                f fVar4 = fVar2;
                c(view, true, rectA2);
                if (fVar4.g != 0 && !rectA2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(fVar4.g, layoutDirection);
                    int i21 = absoluteGravity & 112;
                    if (i21 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i21 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i22 = absoluteGravity & 7;
                    if (i22 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i22 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (fVar4.f816h != 0 && view.getVisibility() == 0) {
                    WeakHashMap<View, q> weakHashMap2 = o.f2931a;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        f fVar5 = (f) view.getLayoutParams();
                        c cVar2 = fVar5.f811a;
                        Rect rectA7 = a();
                        Rect rectA8 = a();
                        rectA8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (cVar2 == null || !cVar2.a(this, view, rectA7)) {
                            rectA7.set(rectA8);
                        } else if (!rectA8.contains(rectA7)) {
                            StringBuilder sbL = androidx.activity.result.a.l("Rect should be within the child's bounds. Rect:");
                            sbL.append(rectA7.toShortString());
                            sbL.append(" | Bounds:");
                            sbL.append(rectA8.toShortString());
                            throw new IllegalArgumentException(sbL.toString());
                        }
                        rectA8.setEmpty();
                        f0.d dVar2 = (f0.d) C;
                        dVar2.a(rectA8);
                        if (!rectA7.isEmpty()) {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(fVar5.f816h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i11 = (rectA7.top - ((ViewGroup.MarginLayoutParams) fVar5).topMargin) - fVar5.f818j) >= (i12 = rectA.top)) {
                                z4 = false;
                            } else {
                                x(view, i12 - i11);
                                z4 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA7.bottom) - ((ViewGroup.MarginLayoutParams) fVar5).bottomMargin) + fVar5.f818j) < (i10 = rectA.bottom)) {
                                x(view, height - i10);
                                z4 = true;
                            }
                            if (!z4) {
                                x(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i8 = (rectA7.left - ((ViewGroup.MarginLayoutParams) fVar5).leftMargin) - fVar5.f817i) >= (i9 = rectA.left)) {
                                z5 = false;
                            } else {
                                w(view, i9 - i8);
                                z5 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectA7.right) - ((ViewGroup.MarginLayoutParams) fVar5).rightMargin) + fVar5.f817i) < (i7 = rectA.right)) {
                                w(view, width - i7);
                                z5 = true;
                            }
                            if (!z5) {
                                w(view, 0);
                            }
                        }
                        rectA7.setEmpty();
                        dVar2.a(rectA7);
                    }
                }
                if (i3 != 2) {
                    rect = rect3;
                    rect.set(((f) view.getLayoutParams()).f823q);
                    if (rect.equals(rectA2)) {
                        i6 = i20;
                    } else {
                        ((f) view.getLayoutParams()).f823q.set(rectA2);
                    }
                } else {
                    rect = rect3;
                }
                i6 = i20;
                for (int i23 = i5 + 1; i23 < i6; i23++) {
                    View view2 = this.f795f.get(i23);
                    f fVar6 = (f) view2.getLayoutParams();
                    c cVar3 = fVar6.f811a;
                    if (cVar3 != null && cVar3.b(this, view2, view)) {
                        if (i3 == 0 && fVar6.f822p) {
                            fVar6.f822p = false;
                        } else {
                            if (i3 != 2) {
                                zD = cVar3.d(this, view2, view);
                            } else {
                                cVar3.e(this, view2, view);
                                zD = true;
                            }
                            if (i3 == 1) {
                                fVar6.f822p = zD;
                            }
                        }
                    }
                }
            }
            i16 = i5 + 1;
            size = i6;
            rectA3 = rect;
        }
        Rect rect4 = rectA3;
        rectA.setEmpty();
        f0.d dVar3 = (f0.d) C;
        dVar3.a(rectA);
        rectA2.setEmpty();
        dVar3.a(rectA2);
        rect4.setEmpty();
        dVar3.a(rect4);
    }

    public void r(View view, int i3) {
        Rect rectA;
        Rect rectA2;
        f0.d dVar;
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.f819k;
        int i5 = 0;
        if (view2 == null && fVar.f815f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        if (view2 != null) {
            rectA = a();
            rectA2 = a();
            try {
                f(view2, rectA);
                f fVar2 = (f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                g(i3, rectA, rectA2, fVar2, measuredWidth, measuredHeight);
                b(fVar2, rectA2, measuredWidth, measuredHeight);
                view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                return;
            } finally {
                rectA.setEmpty();
                dVar = (f0.d) C;
                dVar.a(rectA);
                rectA2.setEmpty();
                dVar.a(rectA2);
            }
        }
        int i6 = fVar.f814e;
        if (i6 < 0) {
            f fVar3 = (f) view.getLayoutParams();
            rectA = a();
            rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
            if (this.f805s != null) {
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectA.left = this.f805s.b() + rectA.left;
                    rectA.top = this.f805s.d() + rectA.top;
                    rectA.right -= this.f805s.c();
                    rectA.bottom -= this.f805s.a();
                }
            }
            rectA2 = a();
            int i7 = fVar3.c;
            if ((i7 & 7) == 0) {
                i7 |= 8388611;
            }
            if ((i7 & 112) == 0) {
                i7 |= 48;
            }
            Gravity.apply(i7, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i3);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
            return;
        }
        f fVar4 = (f) view.getLayoutParams();
        int i8 = fVar4.c;
        if (i8 == 0) {
            i8 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i8, i3);
        int i9 = absoluteGravity & 7;
        int i10 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i3 == 1) {
            i6 = width - i6;
        }
        int iK = k(i6) - measuredWidth2;
        if (i9 == 1) {
            iK += measuredWidth2 / 2;
        } else if (i9 == 5) {
            iK += measuredWidth2;
        }
        if (i10 == 16) {
            i5 = 0 + (measuredHeight2 / 2);
        } else if (i10 == 80) {
            i5 = measuredHeight2 + 0;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, Math.min(iK, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        c cVar = ((f) view.getLayoutParams()).f811a;
        if (cVar == null || !cVar.m(this, view, rect, z4)) {
            return super.requestChildRectangleOnScreen(view, rect, z4);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z4) {
        super.requestDisallowInterceptTouchEvent(z4);
        if (!z4 || this.l) {
            return;
        }
        v(false);
        this.l = true;
    }

    public void s(View view, int i3, int i5, int i6, int i7) {
        measureChildWithMargins(view, i3, i5, i6, i7);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z4) {
        super.setFitsSystemWindows(z4);
        y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.v = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f806u;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f806u = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f806u.setState(getDrawableState());
                }
                Drawable drawable3 = this.f806u;
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                a0.a.c(drawable3, getLayoutDirection());
                this.f806u.setVisible(getVisibility() == 0, false);
                this.f806u.setCallback(this);
            }
            WeakHashMap<View, q> weakHashMap2 = o.f2931a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i3) {
        setStatusBarBackground(new ColorDrawable(i3));
    }

    public void setStatusBarBackgroundResource(int i3) {
        Drawable drawable;
        if (i3 != 0) {
            Context context = getContext();
            Object obj = x.a.f4225a;
            drawable = context.getDrawable(i3);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z4 = i3 == 0;
        Drawable drawable = this.f806u;
        if (drawable == null || drawable.isVisible() == z4) {
            return;
        }
        this.f806u.setVisible(z4, false);
    }

    public final boolean t(MotionEvent motionEvent, int i3) {
        boolean z4;
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f796h;
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i5) : i5));
        }
        Comparator<View> comparator = B;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zG = false;
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view = list.get(i6);
            f fVar = (f) view.getLayoutParams();
            c cVar = fVar.f811a;
            if (!(zG || z5) || actionMasked == 0) {
                if (!zG && cVar != null) {
                    if (i3 == 0) {
                        zG = cVar.g(this, view, motionEvent);
                    } else if (i3 == 1) {
                        zG = cVar.r(this, view, motionEvent);
                    }
                    if (zG) {
                        this.o = view;
                    }
                }
                if (fVar.f811a == null) {
                    fVar.f820m = false;
                }
                boolean z6 = fVar.f820m;
                if (z6) {
                    z4 = true;
                } else {
                    z4 = z6 | false;
                    fVar.f820m = z4;
                }
                z5 = z4 && !z6;
                if (z4 && !z5) {
                    break;
                }
            } else if (cVar != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i3 == 0) {
                    cVar.g(this, view, motionEventObtain);
                } else if (i3 == 1) {
                    cVar.r(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zG;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        boolean z4;
        c cVar;
        this.f795f.clear();
        p.c cVar2 = this.g;
        int i3 = ((n.g) cVar2.f3531b).f3454h;
        for (int i5 = 0; i5 < i3; i5++) {
            ArrayList arrayList = (ArrayList) ((n.g) cVar2.f3531b).l(i5);
            if (arrayList != null) {
                cVar2.d(arrayList);
            }
        }
        ((n.g) cVar2.f3531b).clear();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            f fVarL = l(childAt);
            if (fVarL.f815f == -1) {
                fVarL.l = null;
                fVarL.f819k = null;
            } else {
                View view = fVarL.f819k;
                if (view == null) {
                    View viewFindViewById = findViewById(fVarL.f815f);
                    fVarL.f819k = viewFindViewById;
                    if (viewFindViewById != null) {
                        if (viewFindViewById != this) {
                            for (ViewParent parent = viewFindViewById.getParent(); parent != this && parent != null; parent = parent.getParent()) {
                                if (parent != childAt) {
                                    if (parent instanceof View) {
                                        viewFindViewById = parent;
                                    }
                                } else if (!isInEditMode()) {
                                    throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                                }
                            }
                            fVarL.l = viewFindViewById;
                        } else if (!isInEditMode()) {
                            throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                        }
                    } else if (!isInEditMode()) {
                        StringBuilder sbL = androidx.activity.result.a.l("Could not find CoordinatorLayout descendant view with id ");
                        sbL.append(getResources().getResourceName(fVarL.f815f));
                        sbL.append(" to anchor view ");
                        sbL.append(childAt);
                        throw new IllegalStateException(sbL.toString());
                    }
                    fVarL.l = null;
                    fVarL.f819k = null;
                } else if (view.getId() != fVarL.f815f) {
                    z4 = false;
                    if (!z4) {
                    }
                } else {
                    View view2 = fVarL.f819k;
                    for (ViewParent parent2 = view2.getParent(); parent2 != this; parent2 = parent2.getParent()) {
                        if (parent2 == null || parent2 == childAt) {
                            fVarL.l = null;
                            fVarL.f819k = null;
                            z4 = false;
                            break;
                        }
                        if (parent2 instanceof View) {
                            view2 = parent2;
                        }
                    }
                    fVarL.l = view2;
                    z4 = true;
                    if (!z4) {
                    }
                }
            }
            this.g.a(childAt);
            for (int i7 = 0; i7 < childCount; i7++) {
                if (i7 != i6) {
                    View childAt2 = getChildAt(i7);
                    if (childAt2 != fVarL.l) {
                        WeakHashMap<View, q> weakHashMap = o.f2931a;
                        int layoutDirection = getLayoutDirection();
                        int absoluteGravity = Gravity.getAbsoluteGravity(((f) childAt2.getLayoutParams()).g, layoutDirection);
                        boolean z5 = (absoluteGravity != 0 && (Gravity.getAbsoluteGravity(fVarL.f816h, layoutDirection) & absoluteGravity) == absoluteGravity) || ((cVar = fVarL.f811a) != null && cVar.b(this, childAt, childAt2));
                        if (z5) {
                            if (!(((n.g) this.g.f3531b).e(childAt2) >= 0)) {
                                this.g.a(childAt2);
                            }
                            p.c cVar3 = this.g;
                            if (((n.g) cVar3.f3531b).e(childAt2) >= 0) {
                                if (((n.g) cVar3.f3531b).e(childAt) >= 0) {
                                    ArrayList arrayListC = (ArrayList) ((n.g) cVar3.f3531b).getOrDefault(childAt2, null);
                                    if (arrayListC == null) {
                                        arrayListC = cVar3.c();
                                        ((n.g) cVar3.f3531b).put(childAt2, arrayListC);
                                    }
                                    arrayListC.add(childAt);
                                }
                            }
                            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
                        }
                        continue;
                    }
                }
            }
        }
        List<View> list = this.f795f;
        p.c cVar4 = this.g;
        ((ArrayList) cVar4.c).clear();
        ((HashSet) cVar4.f3532d).clear();
        int i8 = ((n.g) cVar4.f3531b).f3454h;
        for (int i9 = 0; i9 < i8; i9++) {
            cVar4.b(((n.g) cVar4.f3531b).h(i9), (ArrayList) cVar4.c, (HashSet) cVar4.f3532d);
        }
        list.addAll((ArrayList) cVar4.c);
        Collections.reverse(this.f795f);
    }

    public final void v(boolean z4) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            c cVar = ((f) childAt.getLayoutParams()).f811a;
            if (cVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z4) {
                    cVar.g(this, childAt, motionEventObtain);
                } else {
                    cVar.r(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            ((f) getChildAt(i5).getLayoutParams()).f820m = false;
        }
        this.o = null;
        this.l = false;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f806u;
    }

    public final void w(View view, int i3) {
        f fVar = (f) view.getLayoutParams();
        int i5 = fVar.f817i;
        if (i5 != i3) {
            o.m(view, i3 - i5);
            fVar.f817i = i3;
        }
    }

    public final void x(View view, int i3) {
        f fVar = (f) view.getLayoutParams();
        int i5 = fVar.f818j;
        if (i5 != i3) {
            o.n(view, i3 - i5);
            fVar.f818j = i3;
        }
    }

    public final void y() {
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        if (!getFitsSystemWindows()) {
            o.b.d(this, null);
            return;
        }
        if (this.f807w == null) {
            this.f807w = new a();
        }
        o.b.d(this, this.f807w);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }
}
