package f;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import f.d;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f2795r = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f2796f;
    public Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f2797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f2798i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2800k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2801m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f2802n;
    public long o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2803p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0039b f2804q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2799j = 255;
    public int l = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: f.b$b, reason: collision with other inner class name */
    public static class C0039b implements Drawable.Callback {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Drawable.Callback f2806f;

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
            Drawable.Callback callback = this.f2806f;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j3);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f2806f;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    public static abstract class c extends Drawable.ConstantState {
        public int A;
        public int B;
        public boolean C;
        public ColorFilter D;
        public boolean E;
        public ColorStateList F;
        public PorterDuff.Mode G;
        public boolean H;
        public boolean I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f2807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Resources f2808b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2810e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseArray<Drawable.ConstantState> f2811f;
        public Drawable[] g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2812h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2813i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2814j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Rect f2815k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2816m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2817n;
        public int o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f2818p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f2819q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f2820r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f2821s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f2822u;
        public boolean v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f2823w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f2824x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f2825y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f2826z;

        public c(c cVar, b bVar, Resources resources) {
            this.f2813i = false;
            this.l = false;
            this.f2824x = true;
            this.A = 0;
            this.B = 0;
            this.f2807a = bVar;
            this.f2808b = resources != null ? resources : cVar != null ? cVar.f2808b : null;
            int i3 = cVar != null ? cVar.c : 0;
            int i5 = b.f2795r;
            i3 = resources != null ? resources.getDisplayMetrics().densityDpi : i3;
            i3 = i3 == 0 ? 160 : i3;
            this.c = i3;
            if (cVar == null) {
                this.g = new Drawable[10];
                this.f2812h = 0;
                return;
            }
            this.f2809d = cVar.f2809d;
            this.f2810e = cVar.f2810e;
            this.v = true;
            this.f2823w = true;
            this.f2813i = cVar.f2813i;
            this.l = cVar.l;
            this.f2824x = cVar.f2824x;
            this.f2825y = cVar.f2825y;
            this.f2826z = cVar.f2826z;
            this.A = cVar.A;
            this.B = cVar.B;
            this.C = cVar.C;
            this.D = cVar.D;
            this.E = cVar.E;
            this.F = cVar.F;
            this.G = cVar.G;
            this.H = cVar.H;
            this.I = cVar.I;
            if (cVar.c == i3) {
                if (cVar.f2814j) {
                    this.f2815k = cVar.f2815k != null ? new Rect(cVar.f2815k) : null;
                    this.f2814j = true;
                }
                if (cVar.f2816m) {
                    this.f2817n = cVar.f2817n;
                    this.o = cVar.o;
                    this.f2818p = cVar.f2818p;
                    this.f2819q = cVar.f2819q;
                    this.f2816m = true;
                }
            }
            if (cVar.f2820r) {
                this.f2821s = cVar.f2821s;
                this.f2820r = true;
            }
            if (cVar.t) {
                this.f2822u = cVar.f2822u;
                this.t = true;
            }
            Drawable[] drawableArr = cVar.g;
            this.g = new Drawable[drawableArr.length];
            this.f2812h = cVar.f2812h;
            SparseArray<Drawable.ConstantState> sparseArray = cVar.f2811f;
            this.f2811f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f2812h);
            int i6 = this.f2812h;
            for (int i7 = 0; i7 < i6; i7++) {
                if (drawableArr[i7] != null) {
                    Drawable.ConstantState constantState = drawableArr[i7].getConstantState();
                    if (constantState != null) {
                        this.f2811f.put(i7, constantState);
                    } else {
                        this.g[i7] = drawableArr[i7];
                    }
                }
            }
        }

        public final int a(Drawable drawable) {
            int i3 = this.f2812h;
            if (i3 >= this.g.length) {
                int i5 = i3 + 10;
                d.a aVar = (d.a) this;
                Drawable[] drawableArr = new Drawable[i5];
                Drawable[] drawableArr2 = aVar.g;
                if (drawableArr2 != null) {
                    System.arraycopy(drawableArr2, 0, drawableArr, 0, i3);
                }
                aVar.g = drawableArr;
                int[][] iArr = new int[i5][];
                System.arraycopy(aVar.J, 0, iArr, 0, i3);
                aVar.J = iArr;
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f2807a);
            this.g[i3] = drawable;
            this.f2812h++;
            this.f2810e = drawable.getChangingConfigurations() | this.f2810e;
            this.f2820r = false;
            this.t = false;
            this.f2815k = null;
            this.f2814j = false;
            this.f2816m = false;
            this.v = false;
            return i3;
        }

        public void b() {
            this.f2816m = true;
            c();
            int i3 = this.f2812h;
            Drawable[] drawableArr = this.g;
            this.o = -1;
            this.f2817n = -1;
            this.f2819q = 0;
            this.f2818p = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Drawable drawable = drawableArr[i5];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f2817n) {
                    this.f2817n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.o) {
                    this.o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f2818p) {
                    this.f2818p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f2819q) {
                    this.f2819q = minimumHeight;
                }
            }
        }

        public final void c() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f2811f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i3 = 0; i3 < size; i3++) {
                    int iKeyAt = this.f2811f.keyAt(i3);
                    Drawable.ConstantState constantStateValueAt = this.f2811f.valueAt(i3);
                    Drawable[] drawableArr = this.g;
                    Drawable drawableNewDrawable = constantStateValueAt.newDrawable(this.f2808b);
                    if (Build.VERSION.SDK_INT >= 23) {
                        a0.a.c(drawableNewDrawable, this.f2826z);
                    }
                    Drawable drawableMutate = drawableNewDrawable.mutate();
                    drawableMutate.setCallback(this.f2807a);
                    drawableArr[iKeyAt] = drawableMutate;
                }
                this.f2811f = null;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i3 = this.f2812h;
            Drawable[] drawableArr = this.g;
            for (int i5 = 0; i5 < i3; i5++) {
                Drawable drawable = drawableArr[i5];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f2811f.get(i5);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        public final Drawable d(int i3) {
            int iIndexOfKey;
            Drawable drawable = this.g[i3];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f2811f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i3)) < 0) {
                return null;
            }
            Drawable drawableNewDrawable = this.f2811f.valueAt(iIndexOfKey).newDrawable(this.f2808b);
            if (Build.VERSION.SDK_INT >= 23) {
                a0.a.c(drawableNewDrawable, this.f2826z);
            }
            Drawable drawableMutate = drawableNewDrawable.mutate();
            drawableMutate.setCallback(this.f2807a);
            this.g[i3] = drawableMutate;
            this.f2811f.removeAt(iIndexOfKey);
            if (this.f2811f.size() == 0) {
                this.f2811f = null;
            }
            return drawableMutate;
        }

        public abstract void e();

        public final void f(Resources resources) {
            if (resources != null) {
                this.f2808b = resources;
                int i3 = b.f2795r;
                int i5 = resources.getDisplayMetrics().densityDpi;
                if (i5 == 0) {
                    i5 = 160;
                }
                int i6 = this.c;
                this.c = i5;
                if (i6 != i5) {
                    this.f2816m = false;
                    this.f2814j = false;
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2809d | this.f2810e;
        }
    }

    public void a(boolean z4) {
        boolean z5;
        boolean z6 = true;
        this.f2800k = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            long j3 = this.o;
            if (j3 == 0) {
                z5 = false;
            } else if (j3 <= jUptimeMillis) {
                drawable.setAlpha(this.f2799j);
                this.o = 0L;
                z5 = false;
            } else {
                drawable.setAlpha(((255 - (((int) ((j3 - jUptimeMillis) * 255)) / this.f2796f.A)) * this.f2799j) / 255);
                z5 = true;
            }
        } else {
            this.o = 0L;
            z5 = false;
        }
        Drawable drawable2 = this.f2798i;
        if (drawable2 != null) {
            long j5 = this.f2803p;
            if (j5 == 0) {
                z6 = z5;
            } else if (j5 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.f2798i = null;
                this.f2803p = 0L;
                z6 = z5;
            } else {
                drawable2.setAlpha(((((int) ((j5 - jUptimeMillis) * 255)) / this.f2796f.B) * this.f2799j) / 255);
            }
        } else {
            this.f2803p = 0L;
            z6 = z5;
        }
        if (z4 && z6) {
            scheduleSelf(this.f2802n, jUptimeMillis + 16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        c cVar = this.f2796f;
        Objects.requireNonNull(cVar);
        if (theme != null) {
            cVar.c();
            int i3 = cVar.f2812h;
            Drawable[] drawableArr = cVar.g;
            for (int i5 = 0; i5 < i3; i5++) {
                if (drawableArr[i5] != null && drawableArr[i5].canApplyTheme()) {
                    drawableArr[i5].applyTheme(theme);
                    cVar.f2810e |= drawableArr[i5].getChangingConfigurations();
                }
            }
            cVar.f(theme.getResources());
        }
    }

    public c b() {
        throw null;
    }

    public final void c(Drawable drawable) {
        if (this.f2804q == null) {
            this.f2804q = new C0039b();
        }
        C0039b c0039b = this.f2804q;
        c0039b.f2806f = drawable.getCallback();
        drawable.setCallback(c0039b);
        try {
            if (this.f2796f.A <= 0 && this.f2800k) {
                drawable.setAlpha(this.f2799j);
            }
            c cVar = this.f2796f;
            if (cVar.E) {
                drawable.setColorFilter(cVar.D);
            } else {
                if (cVar.H) {
                    drawable.setTintList(cVar.F);
                }
                c cVar2 = this.f2796f;
                if (cVar2.I) {
                    drawable.setTintMode(cVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f2796f.f2824x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                a0.a.c(drawable, a0.a.b(this));
            }
            drawable.setAutoMirrored(this.f2796f.C);
            Rect rect = this.g;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            C0039b c0039b2 = this.f2804q;
            Drawable.Callback callback = c0039b2.f2806f;
            c0039b2.f2806f = null;
            drawable.setCallback(callback);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f2796f.canApplyTheme();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(int i3) {
        if (i3 == this.l) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f2796f.B > 0) {
            Drawable drawable = this.f2798i;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f2797h;
            if (drawable2 != null) {
                this.f2798i = drawable2;
                this.f2803p = ((long) this.f2796f.B) + jUptimeMillis;
            } else {
                this.f2798i = null;
                this.f2803p = 0L;
            }
        } else {
            Drawable drawable3 = this.f2797h;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i3 >= 0) {
            c cVar = this.f2796f;
            if (i3 < cVar.f2812h) {
                Drawable drawableD = cVar.d(i3);
                this.f2797h = drawableD;
                this.l = i3;
                if (drawableD != null) {
                    int i5 = this.f2796f.A;
                    if (i5 > 0) {
                        this.o = jUptimeMillis + ((long) i5);
                    }
                    c(drawableD);
                }
            } else {
                this.f2797h = null;
                this.l = -1;
            }
        }
        if (this.o != 0 || this.f2803p != 0) {
            Runnable runnable = this.f2802n;
            if (runnable == null) {
                this.f2802n = new a();
            } else {
                unscheduleSelf(runnable);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f2798i;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public void e(c cVar) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2799j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f2796f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        c cVar = this.f2796f;
        boolean z4 = false;
        if (!cVar.v) {
            cVar.c();
            cVar.v = true;
            int i3 = cVar.f2812h;
            Drawable[] drawableArr = cVar.g;
            int i5 = 0;
            while (true) {
                if (i5 >= i3) {
                    cVar.f2823w = true;
                    z4 = true;
                    break;
                }
                if (drawableArr[i5].getConstantState() == null) {
                    cVar.f2823w = false;
                    break;
                }
                i5++;
            }
        } else {
            z4 = cVar.f2823w;
        }
        if (!z4) {
            return null;
        }
        this.f2796f.f2809d = getChangingConfigurations();
        return this.f2796f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f2797h;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.g;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        c cVar = this.f2796f;
        if (cVar.l) {
            if (!cVar.f2816m) {
                cVar.b();
            }
            return cVar.o;
        }
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        c cVar = this.f2796f;
        if (cVar.l) {
            if (!cVar.f2816m) {
                cVar.b();
            }
            return cVar.f2817n;
        }
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        c cVar = this.f2796f;
        if (cVar.l) {
            if (!cVar.f2816m) {
                cVar.b();
            }
            return cVar.f2819q;
        }
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        c cVar = this.f2796f;
        if (cVar.l) {
            if (!cVar.f2816m) {
                cVar.b();
            }
            return cVar.f2818p;
        }
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f2797h;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        c cVar = this.f2796f;
        if (cVar.f2820r) {
            return cVar.f2821s;
        }
        cVar.c();
        int i3 = cVar.f2812h;
        Drawable[] drawableArr = cVar.g;
        int opacity = i3 > 0 ? drawableArr[0].getOpacity() : -2;
        for (int i5 = 1; i5 < i3; i5++) {
            opacity = Drawable.resolveOpacity(opacity, drawableArr[i5].getOpacity());
        }
        cVar.f2821s = opacity;
        cVar.f2820r = true;
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        c cVar = this.f2796f;
        Rect rect2 = null;
        if (!cVar.f2813i) {
            Rect rect3 = cVar.f2815k;
            if (rect3 != null || cVar.f2814j) {
                rect2 = rect3;
            } else {
                cVar.c();
                Rect rect4 = new Rect();
                int i3 = cVar.f2812h;
                Drawable[] drawableArr = cVar.g;
                for (int i5 = 0; i5 < i3; i5++) {
                    if (drawableArr[i5].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i6 = rect4.left;
                        if (i6 > rect2.left) {
                            rect2.left = i6;
                        }
                        int i7 = rect4.top;
                        if (i7 > rect2.top) {
                            rect2.top = i7;
                        }
                        int i8 = rect4.right;
                        if (i8 > rect2.right) {
                            rect2.right = i8;
                        }
                        int i9 = rect4.bottom;
                        if (i9 > rect2.bottom) {
                            rect2.bottom = i9;
                        }
                    }
                }
                cVar.f2814j = true;
                cVar.f2815k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            padding = (((rect2.left | rect2.top) | rect2.bottom) | rect2.right) != 0;
        } else {
            Drawable drawable = this.f2797h;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.f2796f.C && a0.a.b(this) == 1) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        c cVar = this.f2796f;
        if (cVar != null) {
            cVar.f2820r = false;
            cVar.t = false;
        }
        if (drawable != this.f2797h || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f2796f.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z4;
        Drawable drawable = this.f2798i;
        boolean z5 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f2798i = null;
            z4 = true;
        } else {
            z4 = false;
        }
        Drawable drawable2 = this.f2797h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f2800k) {
                this.f2797h.setAlpha(this.f2799j);
            }
        }
        if (this.f2803p != 0) {
            this.f2803p = 0L;
            z4 = true;
        }
        if (this.o != 0) {
            this.o = 0L;
        } else {
            z5 = z4;
        }
        if (z5) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2801m && super.mutate() == this) {
            c cVarB = b();
            cVarB.e();
            e(cVarB);
            this.f2801m = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2798i;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f2797h;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i3) {
        c cVar = this.f2796f;
        int i5 = this.l;
        int i6 = cVar.f2812h;
        Drawable[] drawableArr = cVar.g;
        boolean z4 = false;
        for (int i7 = 0; i7 < i6; i7++) {
            if (drawableArr[i7] != null) {
                boolean zC = Build.VERSION.SDK_INT >= 23 ? a0.a.c(drawableArr[i7], i3) : false;
                if (i7 == i5) {
                    z4 = zC;
                }
            }
        }
        cVar.f2826z = i3;
        return z4;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i3) {
        Drawable drawable = this.f2798i;
        if (drawable != null) {
            return drawable.setLevel(i3);
        }
        Drawable drawable2 = this.f2797h;
        if (drawable2 != null) {
            return drawable2.setLevel(i3);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f2798i;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f2797h;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        if (drawable != this.f2797h || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (this.f2800k && this.f2799j == i3) {
            return;
        }
        this.f2800k = true;
        this.f2799j = i3;
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            if (this.o == 0) {
                drawable.setAlpha(i3);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z4) {
        c cVar = this.f2796f;
        if (cVar.C != z4) {
            cVar.C = z4;
            Drawable drawable = this.f2797h;
            if (drawable != null) {
                drawable.setAutoMirrored(z4);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        c cVar = this.f2796f;
        cVar.E = true;
        if (cVar.D != colorFilter) {
            cVar.D = colorFilter;
            Drawable drawable = this.f2797h;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z4) {
        c cVar = this.f2796f;
        if (cVar.f2824x != z4) {
            cVar.f2824x = z4;
            Drawable drawable = this.f2797h;
            if (drawable != null) {
                drawable.setDither(z4);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f5, float f6) {
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            drawable.setHotspot(f5, f6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i3, int i5, int i6, int i7) {
        Rect rect = this.g;
        if (rect == null) {
            this.g = new Rect(i3, i5, i6, i7);
        } else {
            rect.set(i3, i5, i6, i7);
        }
        Drawable drawable = this.f2797h;
        if (drawable != null) {
            drawable.setHotspotBounds(i3, i5, i6, i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        c cVar = this.f2796f;
        cVar.H = true;
        if (cVar.F != colorStateList) {
            cVar.F = colorStateList;
            a0.a.e(this.f2797h, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f2796f;
        cVar.I = true;
        if (cVar.G != mode) {
            cVar.G = mode;
            a0.a.f(this.f2797h, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        boolean visible = super.setVisible(z4, z5);
        Drawable drawable = this.f2798i;
        if (drawable != null) {
            drawable.setVisible(z4, z5);
        }
        Drawable drawable2 = this.f2797h;
        if (drawable2 != null) {
            drawable2.setVisible(z4, z5);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f2797h || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
