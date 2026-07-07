package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.EdgeEffect;
import android.widget.ImageView;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import com.magicalstory.game2048.ourAppsActivity;
import g0.o;
import g0.q;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import k1.m;
import k1.p;
import x0.h;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int[] f1493c0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final Comparator<e> f1494d0 = new a();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final Interpolator f1495e0 = new b();
    public int A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public float G;
    public float H;
    public float I;
    public float J;
    public int K;
    public VelocityTracker L;
    public int M;
    public int N;
    public int O;
    public int P;
    public EdgeEffect Q;
    public EdgeEffect R;
    public boolean S;
    public boolean T;
    public int U;
    public List<h> V;
    public h W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Runnable f1496a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1497b0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1498f;
    public final ArrayList<e> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f1499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f1500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w0.a f1501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1502k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Parcelable f1503m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Scroller f1504n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i f1505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f1507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1508s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f1509u;
    public float v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1510w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1511x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1512y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1513z;

    public static class a implements Comparator<e> {
        @Override // java.util.Comparator
        public int compare(e eVar, e eVar2) {
            return eVar.f1516b - eVar2.f1516b;
        }
    }

    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager viewPager = ViewPager.this;
            viewPager.q(viewPager.f1502k);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface d {
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f1515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1516b;
        public boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1517d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1518e;
    }

    public static class f extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1520b;
        public float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1521d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1522e;

        public f() {
            super(-1, -1);
            this.c = 0.0f;
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f1493c0);
            this.f1520b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class g extends g0.a {
        public g() {
        }

        @Override // g0.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            w0.a aVar;
            this.f2907a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            w0.a aVar2 = ViewPager.this.f1501j;
            accessibilityEvent.setScrollable(aVar2 != null && aVar2.a() > 1);
            if (accessibilityEvent.getEventType() != 4096 || (aVar = ViewPager.this.f1501j) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.a());
            accessibilityEvent.setFromIndex(ViewPager.this.f1502k);
            accessibilityEvent.setToIndex(ViewPager.this.f1502k);
        }

        @Override // g0.a
        public void d(View view, h0.b bVar) {
            this.f2907a.onInitializeAccessibilityNodeInfo(view, bVar.f3054a);
            bVar.f3054a.setClassName(ViewPager.class.getName());
            w0.a aVar = ViewPager.this.f1501j;
            bVar.f3054a.setScrollable(aVar != null && aVar.a() > 1);
            if (ViewPager.this.canScrollHorizontally(1)) {
                bVar.f3054a.addAction(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                bVar.f3054a.addAction(8192);
            }
        }

        @Override // g0.a
        public boolean g(View view, int i3, Bundle bundle) {
            ViewPager viewPager;
            int i5;
            if (super.g(view, i3, bundle)) {
                return true;
            }
            if (i3 != 4096) {
                if (i3 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i5 = viewPager.f1502k - 1;
            } else {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                viewPager = ViewPager.this;
                i5 = viewPager.f1502k + 1;
            }
            viewPager.setCurrentItem(i5);
            return true;
        }
    }

    public interface h {
        void a(int i3, float f5, int i5);

        void b(int i3);

        void c(int i3);
    }

    public class i extends DataSetObserver {
        public i() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.e();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.e();
        }
    }

    public static class j extends l0.a {
        public static final Parcelable.Creator<j> CREATOR = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1525h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Parcelable f1526i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public ClassLoader f1527j;

        public static class a implements Parcelable.ClassLoaderCreator<j> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new j(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new j[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new j(parcel, classLoader);
            }
        }

        public j(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? j.class.getClassLoader() : classLoader;
            this.f1525h = parcel.readInt();
            this.f1526i = parcel.readParcelable(classLoader);
            this.f1527j = classLoader;
        }

        public j(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("FragmentPager.SavedState{");
            sbL.append(Integer.toHexString(System.identityHashCode(this)));
            sbL.append(" position=");
            sbL.append(this.f1525h);
            sbL.append("}");
            return sbL.toString();
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3359f, i3);
            parcel.writeInt(this.f1525h);
            parcel.writeParcelable(this.f1526i, i3);
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = new ArrayList<>();
        this.f1499h = new e();
        this.f1500i = new Rect();
        this.l = -1;
        this.f1503m = null;
        this.f1509u = -3.4028235E38f;
        this.v = Float.MAX_VALUE;
        this.A = 1;
        this.K = -1;
        this.S = true;
        this.f1496a0 = new c();
        this.f1497b0 = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.f1504n = new Scroller(context2, f1495e0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f5 = context2.getResources().getDisplayMetrics().density;
        this.F = viewConfiguration.getScaledPagingTouchSlop();
        this.M = (int) (400.0f * f5);
        this.N = viewConfiguration.getScaledMaximumFlingVelocity();
        this.Q = new EdgeEffect(context2);
        this.R = new EdgeEffect(context2);
        this.O = (int) (25.0f * f5);
        this.P = (int) (2.0f * f5);
        this.D = (int) (f5 * 16.0f);
        o.t(this, new g());
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        o.b.d(this, new w0.b(this));
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z4) {
        if (this.f1512y != z4) {
            this.f1512y = z4;
        }
    }

    public e a(int i3, int i5) {
        u1.b bVar;
        t1.d dVarClone;
        k1.i iVar;
        k1.g gVar;
        e eVar = new e();
        eVar.f1516b = i3;
        final ourAppsActivity.c cVar = (ourAppsActivity.c) this.f1501j;
        final ourAppsActivity.d dVar = ourAppsActivity.this.f2258u.get(i3);
        View viewInflate = LayoutInflater.from(ourAppsActivity.this).inflate(com.magicalstory.game2048.R.layout.viewpager_app, (ViewGroup) this, false);
        addView(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(com.magicalstory.game2048.R.id.title);
        TextView textView2 = (TextView) viewInflate.findViewById(com.magicalstory.game2048.R.id.info);
        TextView textView3 = (TextView) viewInflate.findViewById(com.magicalstory.game2048.R.id.textView_build);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.magicalstory.game2048.R.id.icon);
        Button button = (Button) viewInflate.findViewById(com.magicalstory.game2048.R.id.button);
        textView.setText(dVar.f2266a);
        textView2.setText(dVar.f2267b);
        button.setText(dVar.g ? "打开" : "下载");
        if (dVar.f2268d.isEmpty()) {
            textView3.setVisibility(0);
            button.setVisibility(4);
        } else {
            button.setVisibility(0);
            textView3.setVisibility(4);
        }
        if (dVar.f2266a.equals(ourAppsActivity.this.v)) {
            button.setText("好评");
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: b3.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ourAppsActivity.c cVar2 = cVar;
                ourAppsActivity.d dVar2 = dVar;
                Objects.requireNonNull(cVar2);
                if (dVar2.f2266a.equals(ourAppsActivity.this.v)) {
                    ourAppsActivity ourappsactivity = ourAppsActivity.this;
                    c.a(ourappsactivity, ourappsactivity.f2259w, "");
                    return;
                }
                if (!dVar2.g) {
                    ourAppsActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(dVar2.f2268d)));
                    return;
                }
                String str = dVar2.f2270f;
                ourAppsActivity ourappsactivity2 = ourAppsActivity.this;
                PackageManager packageManager = ourappsactivity2.getPackageManager();
                new Intent();
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                if (launchIntentForPackage == null) {
                    Toast.makeText(ourappsactivity2, "该应用未安装！", 0).show();
                } else {
                    ourappsactivity2.startActivity(launchIntentForPackage);
                }
            }
        });
        button.setBackgroundColor(dVar.c);
        ourAppsActivity ourappsactivity = ourAppsActivity.this;
        Objects.requireNonNull(ourappsactivity, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        x0.i iVarB = x0.c.b(ourappsactivity).f4231k.b(ourappsactivity);
        String str = dVar.f2269e;
        Objects.requireNonNull(iVarB);
        x0.h hVar = new x0.h(iVarB.f4271a, iVarB, Drawable.class, iVarB.f4272b);
        hVar.f4266m = str;
        hVar.f4267n = true;
        hVar.a(new t1.d().n(new p(20), true));
        x1.h.a();
        Objects.requireNonNull(imageView, "Argument must not be null");
        t1.d dVarG = hVar.f4265k;
        if (!t1.d.f(dVarG.f3935f, 2048) && dVarG.f3945s && imageView.getScaleType() != null) {
            switch (h.a.f4268a[imageView.getScaleType().ordinal()]) {
                case 1:
                    dVarG = dVarG.clone().g(k1.i.f3320b, new k1.f());
                    break;
                case 2:
                    dVarClone = dVarG.clone();
                    iVar = k1.i.c;
                    gVar = new k1.g();
                    dVarG = dVarClone.g(iVar, gVar);
                    dVarG.D = true;
                    break;
                case 3:
                case 4:
                case 5:
                    dVarG = dVarG.clone().g(k1.i.f3319a, new m());
                    dVarG.D = true;
                    break;
                case 6:
                    dVarClone = dVarG.clone();
                    iVar = k1.i.c;
                    gVar = new k1.g();
                    dVarG = dVarClone.g(iVar, gVar);
                    dVarG.D = true;
                    break;
            }
        }
        Objects.requireNonNull(hVar.f4264j.c);
        if (Bitmap.class.equals(Drawable.class)) {
            bVar = new u1.b(imageView, 0);
        } else {
            if (!Drawable.class.isAssignableFrom(Drawable.class)) {
                throw new IllegalArgumentException("Unhandled class: " + Drawable.class + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            bVar = new u1.b(imageView, 1);
        }
        hVar.c(bVar, null, dVarG);
        cVar.f2264a.add(viewInflate);
        eVar.f1515a = viewInflate;
        Objects.requireNonNull(this.f1501j);
        eVar.f1517d = 1.0f;
        if (i5 < 0 || i5 >= this.g.size()) {
            this.g.add(eVar);
        } else {
            this.g.add(i5, eVar);
        }
        return eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i3, int i5) {
        e eVarH;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i6 = 0; i6 < getChildCount(); i6++) {
                View childAt = getChildAt(i6);
                if (childAt.getVisibility() == 0 && (eVarH = h(childAt)) != null && eVarH.f1516b == this.f1502k) {
                    childAt.addFocusables(arrayList, i3, i5);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i5 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        e eVarH;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (eVarH = h(childAt)) != null && eVarH.f1516b == this.f1502k) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        f fVar = (f) layoutParams;
        boolean z4 = fVar.f1519a | (view.getClass().getAnnotation(d.class) != null);
        fVar.f1519a = z4;
        if (!this.f1511x) {
            super.addView(view, i3, layoutParams);
        } else {
            if (z4) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            fVar.f1521d = true;
            addViewInLayout(view, i3, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b(int i3) {
        boolean zN;
        boolean z4;
        View viewFindFocus = findFocus();
        boolean zM = false;
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    z4 = false;
                    break;
                }
                if (parent == this) {
                    z4 = true;
                    break;
                }
                parent = parent.getParent();
            }
            if (!z4) {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                StringBuilder sbL = androidx.activity.result.a.l("arrowScroll tried to find focus based on non-child current focused view ");
                sbL.append(sb.toString());
                Log.e("ViewPager", sbL.toString());
                viewFindFocus = null;
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i3 == 17 || i3 == 1) {
                zM = m();
            } else if (i3 == 66 || i3 == 2) {
                zM = n();
            }
        } else if (i3 == 17) {
            zN = (viewFindFocus == null || g(this.f1500i, viewFindNextFocus).left < g(this.f1500i, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m();
            zM = zN;
        } else if (i3 == 66) {
            int i5 = g(this.f1500i, viewFindNextFocus).left;
            int i6 = g(this.f1500i, viewFindFocus).left;
            if (viewFindFocus != null && i5 <= i6) {
                zN = n();
            }
            zM = zN;
        }
        if (zM) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i3));
        }
        return zM;
    }

    public boolean c(View view, boolean z4, int i3, int i5, int i6) {
        int i7;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i8 = i5 + scrollX;
                if (i8 >= childAt.getLeft() && i8 < childAt.getRight() && (i7 = i6 + scrollY) >= childAt.getTop() && i7 < childAt.getBottom() && c(childAt, true, i3, i8 - childAt.getLeft(), i7 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z4 && view.canScrollHorizontally(-i3);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i3) {
        if (this.f1501j == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i3 < 0 ? scrollX > ((int) (((float) clientWidth) * this.f1509u)) : i3 > 0 && scrollX < ((int) (((float) clientWidth) * this.v));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.o = true;
        if (this.f1504n.isFinished() || !this.f1504n.computeScrollOffset()) {
            d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f1504n.getCurrX();
        int currY = this.f1504n.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!o(currX)) {
                this.f1504n.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        postInvalidateOnAnimation();
    }

    public final void d(boolean z4) {
        boolean z5 = this.f1497b0 == 2;
        if (z5) {
            setScrollingCacheEnabled(false);
            if (!this.f1504n.isFinished()) {
                this.f1504n.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f1504n.getCurrX();
                int currY = this.f1504n.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        o(currX);
                    }
                }
            }
        }
        this.f1513z = false;
        for (int i3 = 0; i3 < this.g.size(); i3++) {
            e eVar = this.g.get(i3);
            if (eVar.c) {
                eVar.c = false;
                z5 = true;
            }
        }
        if (z5) {
            if (!z4) {
                this.f1496a0.run();
                return;
            }
            Runnable runnable = this.f1496a0;
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            postOnAnimation(runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM;
        int i3;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zM = false;
                if (zM) {
                    return false;
                }
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode != 22) {
                        if (keyCode == 61) {
                            if (keyEvent.hasNoModifiers()) {
                                zM = b(2);
                            } else if (keyEvent.hasModifiers(1)) {
                                zM = b(1);
                            }
                        }
                    } else if (keyEvent.hasModifiers(2)) {
                        zM = n();
                    } else {
                        i3 = 66;
                        zM = b(i3);
                    }
                    if (zM) {
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    zM = m();
                    if (zM) {
                    }
                } else {
                    i3 = 17;
                    zM = b(i3);
                    if (zM) {
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e eVarH;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (eVarH = h(childAt)) != null && eVarH.f1516b == this.f1502k && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        w0.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f1501j) != null && aVar.a() > 1)) {
            if (!this.Q.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f1509u * width);
                this.Q.setSize(height, width);
                zDraw = false | this.Q.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.R.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.v + 1.0f)) * width2);
                this.R.setSize(height2, width2);
                zDraw |= this.R.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.Q.finish();
            this.R.finish();
        }
        if (zDraw) {
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1507r;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void e() {
        int iA = this.f1501j.a();
        this.f1498f = iA;
        boolean z4 = this.g.size() < (this.A * 2) + 1 && this.g.size() < iA;
        int i3 = this.f1502k;
        for (int i5 = 0; i5 < this.g.size(); i5++) {
            e eVar = this.g.get(i5);
            w0.a aVar = this.f1501j;
            Object obj = eVar.f1515a;
            Objects.requireNonNull(aVar);
        }
        Collections.sort(this.g, f1494d0);
        if (z4) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                f fVar = (f) getChildAt(i6).getLayoutParams();
                if (!fVar.f1519a) {
                    fVar.c = 0.0f;
                }
            }
            v(i3, false, true, 0);
            requestLayout();
        }
    }

    public final void f(int i3) {
        h hVar = this.W;
        if (hVar != null) {
            hVar.c(i3);
        }
        List<h> list = this.V;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                h hVar2 = this.V.get(i5);
                if (hVar2 != null) {
                    hVar2.c(i3);
                }
            }
        }
    }

    public final Rect g(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public w0.a getAdapter() {
        return this.f1501j;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i3, int i5) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f1502k;
    }

    public int getOffscreenPageLimit() {
        return this.A;
    }

    public int getPageMargin() {
        return this.f1506q;
    }

    public e h(View view) {
        for (int i3 = 0; i3 < this.g.size(); i3++) {
            e eVar = this.g.get(i3);
            w0.a aVar = this.f1501j;
            Object obj = eVar.f1515a;
            Objects.requireNonNull((ourAppsActivity.c) aVar);
            if (view == obj) {
                return eVar;
            }
        }
        return null;
    }

    public final e i() {
        int i3;
        int clientWidth = getClientWidth();
        float f5 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f6 = clientWidth > 0 ? this.f1506q / clientWidth : 0.0f;
        e eVar = null;
        float f7 = 0.0f;
        int i5 = -1;
        int i6 = 0;
        boolean z4 = true;
        while (i6 < this.g.size()) {
            e eVar2 = this.g.get(i6);
            if (!z4 && eVar2.f1516b != (i3 = i5 + 1)) {
                eVar2 = this.f1499h;
                eVar2.f1518e = f5 + f7 + f6;
                eVar2.f1516b = i3;
                Objects.requireNonNull(this.f1501j);
                eVar2.f1517d = 1.0f;
                i6--;
            }
            f5 = eVar2.f1518e;
            float f8 = eVar2.f1517d + f5 + f6;
            if (!z4 && scrollX < f5) {
                return eVar;
            }
            if (scrollX < f8 || i6 == this.g.size() - 1) {
                return eVar2;
            }
            i5 = eVar2.f1516b;
            f7 = eVar2.f1517d;
            i6++;
            eVar = eVar2;
            z4 = false;
        }
        return eVar;
    }

    public e j(int i3) {
        for (int i5 = 0; i5 < this.g.size(); i5++) {
            e eVar = this.g.get(i5);
            if (eVar.f1516b == i3) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k(int i3, float f5, int i5) {
        int iMax;
        int width;
        int left;
        if (this.U > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.f1519a) {
                    int i7 = fVar.f1520b & 7;
                    if (i7 != 1) {
                        if (i7 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i7 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i8 = iMax;
                    width = paddingLeft;
                    paddingLeft = i8;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = width;
                }
            }
        }
        h hVar = this.W;
        if (hVar != null) {
            hVar.a(i3, f5, i5);
        }
        List<h> list = this.V;
        if (list != null) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                h hVar2 = this.V.get(i9);
                if (hVar2 != null) {
                    hVar2.a(i3, f5, i5);
                }
            }
        }
        this.T = true;
    }

    public final void l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.K) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.G = motionEvent.getX(i3);
            this.K = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.L;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean m() {
        int i3 = this.f1502k;
        if (i3 <= 0) {
            return false;
        }
        this.f1513z = false;
        v(i3 - 1, true, false, 0);
        return true;
    }

    public boolean n() {
        w0.a aVar = this.f1501j;
        if (aVar == null || this.f1502k >= aVar.a() - 1) {
            return false;
        }
        int i3 = this.f1502k + 1;
        this.f1513z = false;
        v(i3, true, false, 0);
        return true;
    }

    public final boolean o(int i3) {
        if (this.g.size() == 0) {
            if (this.S) {
                return false;
            }
            this.T = false;
            k(0, 0.0f, 0);
            if (this.T) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e eVarI = i();
        int clientWidth = getClientWidth();
        int i5 = this.f1506q;
        int i6 = clientWidth + i5;
        float f5 = clientWidth;
        int i7 = eVarI.f1516b;
        float f6 = ((i3 / f5) - eVarI.f1518e) / (eVarI.f1517d + (i5 / f5));
        this.T = false;
        k(i7, f6, (int) (i6 * f6));
        if (this.T) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f1496a0);
        Scroller scroller = this.f1504n;
        if (scroller != null && !scroller.isFinished()) {
            this.f1504n.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i3;
        float f5;
        float f6;
        super.onDraw(canvas);
        if (this.f1506q <= 0 || this.f1507r == null || this.g.size() <= 0 || this.f1501j == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f7 = this.f1506q / width;
        int i5 = 0;
        e eVar = this.g.get(0);
        float f8 = eVar.f1518e;
        int size = this.g.size();
        int i6 = eVar.f1516b;
        int i7 = this.g.get(size - 1).f1516b;
        while (i6 < i7) {
            while (true) {
                i3 = eVar.f1516b;
                if (i6 <= i3 || i5 >= size) {
                    break;
                }
                i5++;
                eVar = this.g.get(i5);
            }
            if (i6 == i3) {
                float f9 = eVar.f1518e;
                float f10 = eVar.f1517d;
                f5 = (f9 + f10) * width;
                f8 = f9 + f10 + f7;
            } else {
                Objects.requireNonNull(this.f1501j);
                f5 = (f8 + 1.0f) * width;
                f8 = 1.0f + f7 + f8;
            }
            if (this.f1506q + f5 > scrollX) {
                f6 = f7;
                this.f1507r.setBounds(Math.round(f5), this.f1508s, Math.round(this.f1506q + f5), this.t);
                this.f1507r.draw(canvas);
            } else {
                f6 = f7;
            }
            if (f5 > scrollX + r2) {
                return;
            }
            i6++;
            f7 = f6;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            t();
            return false;
        }
        if (action != 0) {
            if (this.B) {
                return true;
            }
            if (this.C) {
                return false;
            }
        }
        if (action == 0) {
            float x4 = motionEvent.getX();
            this.I = x4;
            this.G = x4;
            float y4 = motionEvent.getY();
            this.J = y4;
            this.H = y4;
            this.K = motionEvent.getPointerId(0);
            this.C = false;
            this.o = true;
            this.f1504n.computeScrollOffset();
            if (this.f1497b0 != 2 || Math.abs(this.f1504n.getFinalX() - this.f1504n.getCurrX()) <= this.P) {
                d(false);
                this.B = false;
            } else {
                this.f1504n.abortAnimation();
                this.f1513z = false;
                q(this.f1502k);
                this.B = true;
                s(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i3 = this.K;
            if (i3 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                float x5 = motionEvent.getX(iFindPointerIndex);
                float f5 = x5 - this.G;
                float fAbs = Math.abs(f5);
                float y5 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y5 - this.J);
                if (f5 != 0.0f) {
                    float f6 = this.G;
                    if (!((f6 < ((float) this.E) && f5 > 0.0f) || (f6 > ((float) (getWidth() - this.E)) && f5 < 0.0f)) && c(this, false, (int) f5, (int) x5, (int) y5)) {
                        this.G = x5;
                        this.H = y5;
                        this.C = true;
                        return false;
                    }
                }
                int i5 = this.F;
                if (fAbs > i5 && fAbs * 0.5f > fAbs2) {
                    this.B = true;
                    s(true);
                    setScrollState(1);
                    float f7 = this.I;
                    float f8 = this.F;
                    this.G = f5 > 0.0f ? f7 + f8 : f7 - f8;
                    this.H = y5;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i5) {
                    this.C = true;
                }
                if (this.B && p(x5)) {
                    WeakHashMap<View, q> weakHashMap = o.f2931a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            l(motionEvent);
        }
        if (this.L == null) {
            this.L = VelocityTracker.obtain();
        }
        this.L.addMovement(motionEvent);
        return this.B;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        boolean z5;
        e eVarH;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i8 = i6 - i3;
        int i9 = i7 - i5;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.f1519a) {
                    int i12 = fVar.f1520b;
                    int i13 = i12 & 7;
                    int i14 = i12 & 112;
                    if (i13 != 1) {
                        if (i13 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i13 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i8 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i14 == 16) {
                            if (i14 == 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i14 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i9 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i15 = paddingLeft + scrollX;
                            childAt.layout(i15, paddingTop, childAt.getMeasuredWidth() + i15, childAt.getMeasuredHeight() + paddingTop);
                            i10++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i9 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i16 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i16;
                        int i152 = paddingLeft + scrollX;
                        childAt.layout(i152, paddingTop, childAt.getMeasuredWidth() + i152, childAt.getMeasuredHeight() + paddingTop);
                        i10++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i8 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i17 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i17;
                    if (i14 == 16) {
                    }
                    int i162 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i162;
                    int i1522 = paddingLeft + scrollX;
                    childAt.layout(i1522, paddingTop, childAt.getMeasuredWidth() + i1522, childAt.getMeasuredHeight() + paddingTop);
                    i10++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i18 = (i8 - paddingLeft) - paddingRight;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt2 = getChildAt(i19);
            if (childAt2.getVisibility() != 8) {
                f fVar2 = (f) childAt2.getLayoutParams();
                if (!fVar2.f1519a && (eVarH = h(childAt2)) != null) {
                    float f5 = i18;
                    int i20 = ((int) (eVarH.f1518e * f5)) + paddingLeft;
                    if (fVar2.f1521d) {
                        fVar2.f1521d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f5 * fVar2.c), 1073741824), View.MeasureSpec.makeMeasureSpec((i9 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i20, paddingTop, childAt2.getMeasuredWidth() + i20, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f1508s = paddingTop;
        this.t = i9 - paddingBottom;
        this.U = i10;
        if (this.S) {
            z5 = false;
            u(this.f1502k, false, 0, false);
        } else {
            z5 = false;
        }
        this.S = z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i3, int i5) {
        f fVar;
        f fVar2;
        int i6;
        int i7;
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i3), ViewGroup.getDefaultSize(0, i5));
        int measuredWidth = getMeasuredWidth();
        this.E = Math.min(measuredWidth / 10, this.D);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i8 = 0;
        while (true) {
            boolean z4 = true;
            int i9 = 1073741824;
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8 && (fVar2 = (f) childAt.getLayoutParams()) != null && fVar2.f1519a) {
                int i10 = fVar2.f1520b;
                int i11 = i10 & 7;
                int i12 = i10 & 112;
                boolean z5 = i12 == 48 || i12 == 80;
                if (i11 != 3 && i11 != 5) {
                    z4 = false;
                }
                int i13 = Integer.MIN_VALUE;
                if (z5) {
                    i13 = 1073741824;
                } else {
                    int i14 = z4 ? 1073741824 : Integer.MIN_VALUE;
                    i6 = ((ViewGroup.LayoutParams) fVar2).width;
                    if (i6 == -2) {
                        if (i6 == -1) {
                            i6 = paddingLeft;
                        }
                        i13 = 1073741824;
                    } else {
                        i6 = paddingLeft;
                    }
                    i7 = ((ViewGroup.LayoutParams) fVar2).height;
                    if (i7 != -2) {
                        i7 = measuredHeight;
                        i9 = i14;
                    } else if (i7 == -1) {
                        i7 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, i13), View.MeasureSpec.makeMeasureSpec(i7, i9));
                    if (!z5) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z4) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i6 = ((ViewGroup.LayoutParams) fVar2).width;
                if (i6 == -2) {
                }
                i7 = ((ViewGroup.LayoutParams) fVar2).height;
                if (i7 != -2) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, i13), View.MeasureSpec.makeMeasureSpec(i7, i9));
                if (!z5) {
                }
            }
            i8++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f1510w = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f1511x = true;
        q(this.f1502k);
        this.f1511x = false;
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            View childAt2 = getChildAt(i15);
            if (childAt2.getVisibility() != 8 && ((fVar = (f) childAt2.getLayoutParams()) == null || !fVar.f1519a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * fVar.c), 1073741824), this.f1510w);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i3, Rect rect) {
        int i5;
        int i6;
        e eVarH;
        int childCount = getChildCount();
        int i7 = -1;
        if ((i3 & 2) != 0) {
            i7 = childCount;
            i5 = 0;
            i6 = 1;
        } else {
            i5 = childCount - 1;
            i6 = -1;
        }
        while (i5 != i7) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 0 && (eVarH = h(childAt)) != null && eVarH.f1516b == this.f1502k && childAt.requestFocus(i3, rect)) {
                return true;
            }
            i5 += i6;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j jVar = (j) parcelable;
        super.onRestoreInstanceState(jVar.f3359f);
        if (this.f1501j != null) {
            v(jVar.f1525h, false, true, 0);
        } else {
            this.l = jVar.f1525h;
            this.f1503m = jVar.f1526i;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        j jVar = new j(super.onSaveInstanceState());
        jVar.f1525h = this.f1502k;
        w0.a aVar = this.f1501j;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
            jVar.f1526i = null;
        }
        return jVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i5, int i6, int i7) {
        super.onSizeChanged(i3, i5, i6, i7);
        if (i3 != i6) {
            int i8 = this.f1506q;
            r(i3, i6, i8, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0198  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        w0.a aVar;
        int pointerId;
        boolean zT = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f1501j) == null || aVar.a() == 0) {
            return false;
        }
        if (this.L == null) {
            this.L = VelocityTracker.obtain();
        }
        this.L.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.B) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.K);
                        if (iFindPointerIndex != -1) {
                            float x4 = motionEvent.getX(iFindPointerIndex);
                            float fAbs = Math.abs(x4 - this.G);
                            float y4 = motionEvent.getY(iFindPointerIndex);
                            float fAbs2 = Math.abs(y4 - this.H);
                            if (fAbs > this.F && fAbs > fAbs2) {
                                this.B = true;
                                s(true);
                                float f5 = this.I;
                                this.G = x4 - f5 > 0.0f ? f5 + this.F : f5 - this.F;
                                this.H = y4;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                        zT = t();
                    }
                    if (this.B) {
                        zT = false | p(motionEvent.getX(motionEvent.findPointerIndex(this.K)));
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.G = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        l(motionEvent);
                        this.G = motionEvent.getX(motionEvent.findPointerIndex(this.K));
                    }
                } else if (this.B) {
                    u(this.f1502k, true, 0, false);
                    zT = t();
                }
            } else if (this.B) {
                VelocityTracker velocityTracker = this.L;
                velocityTracker.computeCurrentVelocity(1000, this.N);
                int xVelocity = (int) velocityTracker.getXVelocity(this.K);
                this.f1513z = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                e eVarI = i();
                float f6 = clientWidth;
                int iMax = eVarI.f1516b;
                float f7 = ((scrollX / f6) - eVarI.f1518e) / (eVarI.f1517d + (this.f1506q / f6));
                if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.K)) - this.I)) <= this.O || Math.abs(xVelocity) <= this.M) {
                    iMax += (int) (f7 + (iMax >= this.f1502k ? 0.4f : 0.6f));
                } else if (xVelocity <= 0) {
                    iMax++;
                }
                if (this.g.size() > 0) {
                    iMax = Math.max(this.g.get(0).f1516b, Math.min(iMax, this.g.get(r1.size() - 1).f1516b));
                }
                v(iMax, true, true, xVelocity);
                zT = t();
            }
            if (zT) {
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                postInvalidateOnAnimation();
            }
            return true;
        }
        this.f1504n.abortAnimation();
        this.f1513z = false;
        q(this.f1502k);
        float x5 = motionEvent.getX();
        this.I = x5;
        this.G = x5;
        float y5 = motionEvent.getY();
        this.J = y5;
        this.H = y5;
        pointerId = motionEvent.getPointerId(0);
        this.K = pointerId;
        if (zT) {
        }
        return true;
    }

    public final boolean p(float f5) {
        boolean z4;
        boolean z5;
        float f6 = this.G - f5;
        this.G = f5;
        float scrollX = getScrollX() + f6;
        float clientWidth = getClientWidth();
        float f7 = this.f1509u * clientWidth;
        float f8 = this.v * clientWidth;
        boolean z6 = false;
        e eVar = this.g.get(0);
        ArrayList<e> arrayList = this.g;
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f1516b != 0) {
            f7 = eVar.f1518e * clientWidth;
            z4 = false;
        } else {
            z4 = true;
        }
        if (eVar2.f1516b != this.f1501j.a() - 1) {
            f8 = eVar2.f1518e * clientWidth;
            z5 = false;
        } else {
            z5 = true;
        }
        if (scrollX < f7) {
            if (z4) {
                this.Q.onPull(Math.abs(f7 - scrollX) / clientWidth);
                z6 = true;
            }
            scrollX = f7;
        } else if (scrollX > f8) {
            if (z5) {
                this.R.onPull(Math.abs(scrollX - f8) / clientWidth);
                z6 = true;
            }
            scrollX = f8;
        }
        int i3 = (int) scrollX;
        this.G = (scrollX - i3) + this.G;
        scrollTo(i3, getScrollY());
        o(i3);
        return z6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00dc A[PHI: r3 r6 r12
      0x00dc: PHI (r3v22 int) = (r3v21 int), (r3v10 int), (r3v25 int) binds: [B:60:0x00da, B:57:0x00cc, B:51:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r6v6 int) = (r6v1 int), (r6v5 int), (r6v9 int) binds: [B:60:0x00da, B:57:0x00cc, B:51:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r12v5 float) = (r12v3 float), (r12v4 float), (r12v2 float) binds: [B:60:0x00da, B:57:0x00cc, B:51:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e5 A[PHI: r3 r6 r12
      0x00e5: PHI (r3v24 int) = (r3v21 int), (r3v10 int), (r3v25 int) binds: [B:60:0x00da, B:57:0x00cc, B:51:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r6v8 int) = (r6v1 int), (r6v5 int), (r6v9 int) binds: [B:60:0x00da, B:57:0x00cc, B:51:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r12v7 float) = (r12v3 float), (r12v4 float), (r12v2 float) binds: [B:60:0x00da, B:57:0x00cc, B:51:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016a A[PHI: r1 r10
      0x016a: PHI (r1v18 float) = (r1v16 float), (r1v17 float), (r1v15 float) binds: [B:94:0x0168, B:91:0x0156, B:85:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x016a: PHI (r10v30 int) = (r10v28 int), (r10v29 int), (r10v27 int) binds: [B:94:0x0168, B:91:0x0156, B:85:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0173 A[PHI: r1 r10
      0x0173: PHI (r1v20 float) = (r1v16 float), (r1v17 float), (r1v15 float) binds: [B:94:0x0168, B:91:0x0156, B:85:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r10v32 int) = (r10v28 int), (r10v29 int), (r10v27 int) binds: [B:94:0x0168, B:91:0x0156, B:85:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(int i3) {
        e eVarJ;
        String hexString;
        e eVarA;
        e eVarH;
        e eVarH2;
        int i5;
        int i6;
        e eVar;
        e eVar2;
        int i7 = this.f1502k;
        if (i7 != i3) {
            eVarJ = j(i7);
            this.f1502k = i3;
        } else {
            eVarJ = null;
        }
        if (this.f1501j == null || this.f1513z || getWindowToken() == null) {
            return;
        }
        Objects.requireNonNull(this.f1501j);
        int i8 = this.A;
        int iMax = Math.max(0, this.f1502k - i8);
        int iA = this.f1501j.a();
        int iMin = Math.min(iA - 1, this.f1502k + i8);
        if (iA != this.f1498f) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sbL = androidx.activity.result.a.l("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            sbL.append(this.f1498f);
            sbL.append(", found: ");
            sbL.append(iA);
            sbL.append(" Pager id: ");
            sbL.append(hexString);
            sbL.append(" Pager class: ");
            sbL.append(getClass());
            sbL.append(" Problematic adapter: ");
            sbL.append(this.f1501j.getClass());
            throw new IllegalStateException(sbL.toString());
        }
        int i9 = 0;
        while (true) {
            if (i9 >= this.g.size()) {
                break;
            }
            eVarA = this.g.get(i9);
            int i10 = eVarA.f1516b;
            int i11 = this.f1502k;
            if (i10 >= i11) {
                if (i10 != i11) {
                    break;
                }
            } else {
                i9++;
            }
        }
        if (eVarA == null && iA > 0) {
            eVarA = a(this.f1502k, i9);
        }
        if (eVarA != null) {
            int i12 = i9 - 1;
            e eVar3 = i12 >= 0 ? this.g.get(i12) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - eVarA.f1517d) + (getPaddingLeft() / clientWidth);
            float f5 = 0.0f;
            for (int i13 = this.f1502k - 1; i13 >= 0; i13--) {
                if (f5 >= paddingLeft && i13 < iMax) {
                    if (eVar3 == null) {
                        break;
                    }
                    if (i13 == eVar3.f1516b && !eVar3.c) {
                        this.g.remove(i12);
                        removeView(((ourAppsActivity.c) this.f1501j).f2264a.get(i13));
                        i12--;
                        i9--;
                        if (i12 >= 0) {
                        }
                    }
                } else if (eVar3 == null || i13 != eVar3.f1516b) {
                    f5 += a(i13, i12 + 1).f1517d;
                    i9++;
                    eVar3 = i12 >= 0 ? this.g.get(i12) : null;
                } else {
                    f5 += eVar3.f1517d;
                    i12--;
                    if (i12 >= 0) {
                    }
                }
            }
            float f6 = eVarA.f1517d;
            int i14 = i9 + 1;
            if (f6 < 2.0f) {
                e eVar4 = i14 < this.g.size() ? this.g.get(i14) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i15 = i14;
                for (int i16 = this.f1502k + 1; i16 < iA; i16++) {
                    if (f6 >= paddingRight && i16 > iMin) {
                        if (eVar4 == null) {
                            break;
                        }
                        if (i16 == eVar4.f1516b && !eVar4.c) {
                            this.g.remove(i15);
                            removeView(((ourAppsActivity.c) this.f1501j).f2264a.get(i16));
                            if (i15 < this.g.size()) {
                            }
                        }
                    } else if (eVar4 == null || i16 != eVar4.f1516b) {
                        e eVarA2 = a(i16, i15);
                        i15++;
                        f6 += eVarA2.f1517d;
                        eVar4 = i15 < this.g.size() ? this.g.get(i15) : null;
                    } else {
                        f6 += eVar4.f1517d;
                        i15++;
                        if (i15 < this.g.size()) {
                        }
                    }
                }
            }
            int iA2 = this.f1501j.a();
            int clientWidth2 = getClientWidth();
            float f7 = clientWidth2 > 0 ? this.f1506q / clientWidth2 : 0.0f;
            if (eVarJ != null) {
                int i17 = eVarJ.f1516b;
                int i18 = eVarA.f1516b;
                if (i17 < i18) {
                    float f8 = eVarJ.f1518e + eVarJ.f1517d + f7;
                    int i19 = 0;
                    while (true) {
                        i17++;
                        if (i17 > eVarA.f1516b || i19 >= this.g.size()) {
                            break;
                        }
                        while (true) {
                            eVar2 = this.g.get(i19);
                            if (i17 <= eVar2.f1516b || i19 >= this.g.size() - 1) {
                                break;
                            } else {
                                i19++;
                            }
                        }
                        while (i17 < eVar2.f1516b) {
                            Objects.requireNonNull(this.f1501j);
                            f8 += 1.0f + f7;
                            i17++;
                        }
                        eVar2.f1518e = f8;
                        f8 += eVar2.f1517d + f7;
                    }
                } else if (i17 > i18) {
                    int size = this.g.size() - 1;
                    float f9 = eVarJ.f1518e;
                    while (true) {
                        i17--;
                        if (i17 < eVarA.f1516b || size < 0) {
                            break;
                        }
                        while (true) {
                            eVar = this.g.get(size);
                            if (i17 >= eVar.f1516b || size <= 0) {
                                break;
                            } else {
                                size--;
                            }
                        }
                        while (i17 > eVar.f1516b) {
                            Objects.requireNonNull(this.f1501j);
                            f9 -= 1.0f + f7;
                            i17--;
                        }
                        f9 -= eVar.f1517d + f7;
                        eVar.f1518e = f9;
                    }
                }
            }
            int size2 = this.g.size();
            float f10 = eVarA.f1518e;
            int i20 = eVarA.f1516b;
            int i21 = i20 - 1;
            this.f1509u = i20 == 0 ? f10 : -3.4028235E38f;
            int i22 = iA2 - 1;
            this.v = i20 == i22 ? (eVarA.f1517d + f10) - 1.0f : Float.MAX_VALUE;
            int i23 = i9 - 1;
            while (i23 >= 0) {
                e eVar5 = this.g.get(i23);
                while (true) {
                    i6 = eVar5.f1516b;
                    if (i21 <= i6) {
                        break;
                    }
                    i21--;
                    Objects.requireNonNull(this.f1501j);
                    f10 -= 1.0f + f7;
                }
                f10 -= eVar5.f1517d + f7;
                eVar5.f1518e = f10;
                if (i6 == 0) {
                    this.f1509u = f10;
                }
                i23--;
                i21--;
            }
            float f11 = eVarA.f1518e + eVarA.f1517d + f7;
            int i24 = eVarA.f1516b;
            while (true) {
                i24++;
                if (i14 >= size2) {
                    break;
                }
                e eVar6 = this.g.get(i14);
                while (true) {
                    i5 = eVar6.f1516b;
                    if (i24 >= i5) {
                        break;
                    }
                    i24++;
                    Objects.requireNonNull(this.f1501j);
                    f11 += 1.0f + f7;
                }
                if (i5 == i22) {
                    this.v = (eVar6.f1517d + f11) - 1.0f;
                }
                eVar6.f1518e = f11;
                f11 += eVar6.f1517d + f7;
                i14++;
            }
            Objects.requireNonNull(this.f1501j);
        }
        Objects.requireNonNull(this.f1501j);
        int childCount = getChildCount();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt = getChildAt(i25);
            f fVar = (f) childAt.getLayoutParams();
            Objects.requireNonNull(fVar);
            if (!fVar.f1519a && fVar.c == 0.0f && (eVarH2 = h(childAt)) != null) {
                fVar.c = eVarH2.f1517d;
                fVar.f1522e = eVarH2.f1516b;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus != null) {
                while (true) {
                    Object parent = viewFindFocus.getParent();
                    if (parent == this) {
                        eVarH = h(viewFindFocus);
                        break;
                    } else if (parent == null || !(parent instanceof View)) {
                        break;
                    } else {
                        viewFindFocus = (View) parent;
                    }
                }
                eVarH = null;
            } else {
                eVarH = null;
            }
            if (eVarH == null || eVarH.f1516b != this.f1502k) {
                for (int i26 = 0; i26 < getChildCount(); i26++) {
                    View childAt2 = getChildAt(i26);
                    e eVarH3 = h(childAt2);
                    if (eVarH3 != null && eVarH3.f1516b == this.f1502k && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public final void r(int i3, int i5, int i6, int i7) {
        int iMin;
        if (i5 <= 0 || this.g.isEmpty()) {
            e eVarJ = j(this.f1502k);
            iMin = (int) ((eVarJ != null ? Math.min(eVarJ.f1518e, this.v) : 0.0f) * ((i3 - getPaddingLeft()) - getPaddingRight()));
            if (iMin == getScrollX()) {
                return;
            } else {
                d(false);
            }
        } else if (!this.f1504n.isFinished()) {
            this.f1504n.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            iMin = (int) ((getScrollX() / (((i5 - getPaddingLeft()) - getPaddingRight()) + i7)) * (((i3 - getPaddingLeft()) - getPaddingRight()) + i6));
        }
        scrollTo(iMin, getScrollY());
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f1511x) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s(boolean z4) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z4);
        }
    }

    public void setAdapter(w0.a aVar) {
        w0.a aVar2 = this.f1501j;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            Objects.requireNonNull(this.f1501j);
            for (int i3 = 0; i3 < this.g.size(); i3++) {
                e eVar = this.g.get(i3);
                removeView(((ourAppsActivity.c) this.f1501j).f2264a.get(eVar.f1516b));
            }
            Objects.requireNonNull(this.f1501j);
            this.g.clear();
            int i5 = 0;
            while (i5 < getChildCount()) {
                if (!((f) getChildAt(i5).getLayoutParams()).f1519a) {
                    removeViewAt(i5);
                    i5--;
                }
                i5++;
            }
            this.f1502k = 0;
            scrollTo(0, 0);
        }
        this.f1501j = aVar;
        this.f1498f = 0;
        if (aVar != null) {
            if (this.f1505p == null) {
                this.f1505p = new i();
            }
            synchronized (this.f1501j) {
            }
            this.f1513z = false;
            boolean z4 = this.S;
            this.S = true;
            this.f1498f = this.f1501j.a();
            if (this.l >= 0) {
                Objects.requireNonNull(this.f1501j);
                v(this.l, false, true, 0);
                this.l = -1;
                this.f1503m = null;
                return;
            }
            if (z4) {
                requestLayout();
            } else {
                q(this.f1502k);
            }
        }
    }

    public void setCurrentItem(int i3) {
        this.f1513z = false;
        v(i3, !this.S, false, 0);
    }

    public void setOffscreenPageLimit(int i3) {
        if (i3 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i3 + " too small; defaulting to 1");
            i3 = 1;
        }
        if (i3 != this.A) {
            this.A = i3;
            q(this.f1502k);
        }
    }

    @Deprecated
    public void setOnPageChangeListener(h hVar) {
        this.W = hVar;
    }

    public void setPageMargin(int i3) {
        int i5 = this.f1506q;
        this.f1506q = i3;
        int width = getWidth();
        r(width, width, i3, i5);
        requestLayout();
    }

    public void setPageMarginDrawable(int i3) {
        Context context = getContext();
        Object obj = x.a.f4225a;
        setPageMarginDrawable(context.getDrawable(i3));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f1507r = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i3) {
        if (this.f1497b0 == i3) {
            return;
        }
        this.f1497b0 = i3;
        h hVar = this.W;
        if (hVar != null) {
            hVar.b(i3);
        }
        List<h> list = this.V;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                h hVar2 = this.V.get(i5);
                if (hVar2 != null) {
                    hVar2.b(i3);
                }
            }
        }
    }

    public final boolean t() {
        this.K = -1;
        this.B = false;
        this.C = false;
        VelocityTracker velocityTracker = this.L;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.L = null;
        }
        this.Q.onRelease();
        this.R.onRelease();
        return this.Q.isFinished() || this.R.isFinished();
    }

    public final void u(int i3, boolean z4, int i5, boolean z5) {
        int scrollX;
        int iAbs;
        e eVarJ = j(i3);
        int iMax = eVarJ != null ? (int) (Math.max(this.f1509u, Math.min(eVarJ.f1518e, this.v)) * getClientWidth()) : 0;
        if (!z4) {
            if (z5) {
                f(i3);
            }
            d(false);
            scrollTo(iMax, 0);
            o(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.f1504n;
            if ((scroller == null || scroller.isFinished()) ? false : true) {
                scrollX = this.o ? this.f1504n.getCurrX() : this.f1504n.getStartX();
                this.f1504n.abortAnimation();
                setScrollingCacheEnabled(false);
            } else {
                scrollX = getScrollX();
            }
            int i6 = scrollX;
            int scrollY = getScrollY();
            int i7 = iMax - i6;
            int i8 = 0 - scrollY;
            if (i7 == 0 && i8 == 0) {
                d(false);
                q(this.f1502k);
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i9 = clientWidth / 2;
                float f5 = clientWidth;
                float f6 = i9;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i7) * 1.0f) / f5) - 0.5f) * 0.47123894f)) * f6) + f6;
                int iAbs2 = Math.abs(i5);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    Objects.requireNonNull(this.f1501j);
                    iAbs = (int) (((Math.abs(i7) / ((f5 * 1.0f) + this.f1506q)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.o = false;
                this.f1504n.startScroll(i6, scrollY, i7, i8, iMin);
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                postInvalidateOnAnimation();
            }
        }
        if (z5) {
            f(i3);
        }
    }

    public void v(int i3, boolean z4, boolean z5, int i5) {
        w0.a aVar = this.f1501j;
        if (aVar == null || aVar.a() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z5 && this.f1502k == i3 && this.g.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 >= this.f1501j.a()) {
            i3 = this.f1501j.a() - 1;
        }
        int i6 = this.A;
        int i7 = this.f1502k;
        if (i3 > i7 + i6 || i3 < i7 - i6) {
            for (int i8 = 0; i8 < this.g.size(); i8++) {
                this.g.get(i8).c = true;
            }
        }
        boolean z6 = this.f1502k != i3;
        if (!this.S) {
            q(i3);
            u(i3, z4, i5, z6);
        } else {
            this.f1502k = i3;
            if (z6) {
                f(i3);
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1507r;
    }
}
