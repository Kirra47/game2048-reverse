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
    public static final /* synthetic */ int f2809r = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f2810f;
    public Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f2811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f2812i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2814k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f2816n;
    public long o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0039b f2818q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2813j = 255;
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
        public Drawable.Callback f2820f;

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
            Drawable.Callback callback = this.f2820f;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j3);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f2820f;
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
        public final b f2821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Resources f2822b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2824e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseArray<Drawable.ConstantState> f2825f;
        public Drawable[] g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2826h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2827i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2828j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Rect f2829k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2830m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2831n;
        public int o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f2832p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f2833q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f2834r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f2835s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f2836u;
        public boolean v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f2837w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f2838x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f2839y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f2840z;

        public c(c cVar, b bVar, Resources resources) {
            this.f2827i = false;
            this.l = false;
            this.f2838x = true;
            this.A = 0;
            this.B = 0;
            this.f2821a = bVar;
            this.f2822b = resources != null ? resources : cVar != null ? cVar.f2822b : null;
            int i3 = cVar != null ? cVar.c : 0;
            int i5 = b.f2809r;
            i3 = resources != null ? resources.getDisplayMetrics().densityDpi : i3;
            i3 = i3 == 0 ? 160 : i3;
            this.c = i3;
            if (cVar == null) {
                this.g = new Drawable[10];
                this.f2826h = 0;
                return;
            }
            this.f2823d = cVar.f2823d;
            this.f2824e = cVar.f2824e;
            this.v = true;
            this.f2837w = true;
            this.f2827i = cVar.f2827i;
            this.l = cVar.l;
            this.f2838x = cVar.f2838x;
            this.f2839y = cVar.f2839y;
            this.f2840z = cVar.f2840z;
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
                if (cVar.f2828j) {
                    this.f2829k = cVar.f2829k != null ? new Rect(cVar.f2829k) : null;
                    this.f2828j = true;
                }
                if (cVar.f2830m) {
                    this.f2831n = cVar.f2831n;
                    this.o = cVar.o;
                    this.f2832p = cVar.f2832p;
                    this.f2833q = cVar.f2833q;
                    this.f2830m = true;
                }
            }
            if (cVar.f2834r) {
                this.f2835s = cVar.f2835s;
                this.f2834r = true;
            }
            if (cVar.t) {
                this.f2836u = cVar.f2836u;
                this.t = true;
            }
            Drawable[] drawableArr = cVar.g;
            this.g = new Drawable[drawableArr.length];
            this.f2826h = cVar.f2826h;
            SparseArray<Drawable.ConstantState> sparseArray = cVar.f2825f;
            this.f2825f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f2826h);
            int i6 = this.f2826h;
            for (int i7 = 0; i7 < i6; i7++) {
                if (drawableArr[i7] != null) {
                    Drawable.ConstantState constantState = drawableArr[i7].getConstantState();
                    if (constantState != null) {
                        this.f2825f.put(i7, constantState);
                    } else {
                        this.g[i7] = drawableArr[i7];
                    }
                }
            }
        }

        public final int a(Drawable drawable) {
            int i3 = this.f2826h;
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
            drawable.setCallback(this.f2821a);
            this.g[i3] = drawable;
            this.f2826h++;
            this.f2824e = drawable.getChangingConfigurations() | this.f2824e;
            this.f2834r = false;
            this.t = false;
            this.f2829k = null;
            this.f2828j = false;
            this.f2830m = false;
            this.v = false;
            return i3;
        }

        public void b() {
            this.f2830m = true;
            c();
            int i3 = this.f2826h;
            Drawable[] drawableArr = this.g;
            this.o = -1;
            this.f2831n = -1;
            this.f2833q = 0;
            this.f2832p = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Drawable drawable = drawableArr[i5];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f2831n) {
                    this.f2831n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.o) {
                    this.o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f2832p) {
                    this.f2832p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f2833q) {
                    this.f2833q = minimumHeight;
                }
            }
        }

        public final void c() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f2825f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i3 = 0; i3 < size; i3++) {
                    int iKeyAt = this.f2825f.keyAt(i3);
                    Drawable.ConstantState constantStateValueAt = this.f2825f.valueAt(i3);
                    Drawable[] drawableArr = this.g;
                    Drawable drawableNewDrawable = constantStateValueAt.newDrawable(this.f2822b);
                    if (Build.VERSION.SDK_INT >= 23) {
                        a0.a.c(drawableNewDrawable, this.f2840z);
                    }
                    Drawable drawableMutate = drawableNewDrawable.mutate();
                    drawableMutate.setCallback(this.f2821a);
                    drawableArr[iKeyAt] = drawableMutate;
                }
                this.f2825f = null;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i3 = this.f2826h;
            Drawable[] drawableArr = this.g;
            for (int i5 = 0; i5 < i3; i5++) {
                Drawable drawable = drawableArr[i5];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f2825f.get(i5);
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
            SparseArray<Drawable.ConstantState> sparseArray = this.f2825f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i3)) < 0) {
                return null;
            }
            Drawable drawableNewDrawable = this.f2825f.valueAt(iIndexOfKey).newDrawable(this.f2822b);
            if (Build.VERSION.SDK_INT >= 23) {
                a0.a.c(drawableNewDrawable, this.f2840z);
            }
            Drawable drawableMutate = drawableNewDrawable.mutate();
            drawableMutate.setCallback(this.f2821a);
            this.g[i3] = drawableMutate;
            this.f2825f.removeAt(iIndexOfKey);
            if (this.f2825f.size() == 0) {
                this.f2825f = null;
            }
            return drawableMutate;
        }

        public abstract void e();

        public final void f(Resources resources) {
            if (resources != null) {
                this.f2822b = resources;
                int i3 = b.f2809r;
                int i5 = resources.getDisplayMetrics().densityDpi;
                if (i5 == 0) {
                    i5 = 160;
                }
                int i6 = this.c;
                this.c = i5;
                if (i6 != i5) {
                    this.f2830m = false;
                    this.f2828j = false;
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2823d | this.f2824e;
        }
    }

    public void a(boolean z4) {
        boolean z5;
        boolean z6 = true;
        this.f2814k = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.f2811h;
        if (drawable != null) {
            long j3 = this.o;
            if (j3 == 0) {
                z5 = false;
            } else if (j3 <= jUptimeMillis) {
                drawable.setAlpha(this.f2813j);
                this.o = 0L;
                z5 = false;
            } else {
                drawable.setAlpha(((255 - (((int) ((j3 - jUptimeMillis) * 255)) / this.f2810f.A)) * this.f2813j) / 255);
                z5 = true;
            }
        } else {
            this.o = 0L;
            z5 = false;
        }
        Drawable drawable2 = this.f2812i;
        if (drawable2 != null) {
            long j5 = this.f2817p;
            if (j5 == 0) {
                z6 = z5;
            } else if (j5 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.f2812i = null;
                this.f2817p = 0L;
                z6 = z5;
            } else {
                drawable2.setAlpha(((((int) ((j5 - jUptimeMillis) * 255)) / this.f2810f.B) * this.f2813j) / 255);
            }
        } else {
            this.f2817p = 0L;
            z6 = z5;
        }
        if (z4 && z6) {
            scheduleSelf(this.f2816n, jUptimeMillis + 16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        c cVar = this.f2810f;
        Objects.requireNonNull(cVar);
        if (theme != null) {
            cVar.c();
            int i3 = cVar.f2826h;
            Drawable[] drawableArr = cVar.g;
            for (int i5 = 0; i5 < i3; i5++) {
                if (drawableArr[i5] != null && drawableArr[i5].canApplyTheme()) {
                    drawableArr[i5].applyTheme(theme);
                    cVar.f2824e |= drawableArr[i5].getChangingConfigurations();
                }
            }
            cVar.f(theme.getResources());
        }
    }

    public c b() {
        throw null;
    }

    public final void c(Drawable drawable) {
        if (this.f2818q == null) {
            this.f2818q = new C0039b();
        }
        C0039b c0039b = this.f2818q;
        c0039b.f2820f = drawable.getCallback();
        drawable.setCallback(c0039b);
        try {
            if (this.f2810f.A <= 0 && this.f2814k) {
                drawable.setAlpha(this.f2813j);
            }
            c cVar = this.f2810f;
            if (cVar.E) {
                drawable.setColorFilter(cVar.D);
            } else {
                if (cVar.H) {
                    drawable.setTintList(cVar.F);
                }
                c cVar2 = this.f2810f;
                if (cVar2.I) {
                    drawable.setTintMode(cVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f2810f.f2838x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                a0.a.c(drawable, a0.a.b(this));
            }
            drawable.setAutoMirrored(this.f2810f.C);
            Rect rect = this.g;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            C0039b c0039b2 = this.f2818q;
            Drawable.Callback callback = c0039b2.f2820f;
            c0039b2.f2820f = null;
            drawable.setCallback(callback);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f2810f.canApplyTheme();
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
        if (this.f2810f.B > 0) {
            Drawable drawable = this.f2812i;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f2811h;
            if (drawable2 != null) {
                this.f2812i = drawable2;
                this.f2817p = ((long) this.f2810f.B) + jUptimeMillis;
            } else {
                this.f2812i = null;
                this.f2817p = 0L;
            }
        } else {
            Drawable drawable3 = this.f2811h;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i3 >= 0) {
            c cVar = this.f2810f;
            if (i3 < cVar.f2826h) {
                Drawable drawableD = cVar.d(i3);
                this.f2811h = drawableD;
                this.l = i3;
                if (drawableD != null) {
                    int i5 = this.f2810f.A;
                    if (i5 > 0) {
                        this.o = jUptimeMillis + ((long) i5);
                    }
                    c(drawableD);
                }
            } else {
                this.f2811h = null;
                this.l = -1;
            }
        }
        if (this.o != 0 || this.f2817p != 0) {
            Runnable runnable = this.f2816n;
            if (runnable == null) {
                this.f2816n = new a();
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
        Drawable drawable = this.f2811h;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f2812i;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public void e(c cVar) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f2813j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f2810f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        c cVar = this.f2810f;
        boolean z4 = false;
        if (!cVar.v) {
            cVar.c();
            cVar.v = true;
            int i3 = cVar.f2826h;
            Drawable[] drawableArr = cVar.g;
            int i5 = 0;
            while (true) {
                if (i5 >= i3) {
                    cVar.f2837w = true;
                    z4 = true;
                    break;
                }
                if (drawableArr[i5].getConstantState() == null) {
                    cVar.f2837w = false;
                    break;
                }
                i5++;
            }
        } else {
            z4 = cVar.f2837w;
        }
        if (!z4) {
            return null;
        }
        this.f2810f.f2823d = getChangingConfigurations();
        return this.f2810f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f2811h;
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
        c cVar = this.f2810f;
        if (cVar.l) {
            if (!cVar.f2830m) {
                cVar.b();
            }
            return cVar.o;
        }
        Drawable drawable = this.f2811h;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        c cVar = this.f2810f;
        if (cVar.l) {
            if (!cVar.f2830m) {
                cVar.b();
            }
            return cVar.f2831n;
        }
        Drawable drawable = this.f2811h;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        c cVar = this.f2810f;
        if (cVar.l) {
            if (!cVar.f2830m) {
                cVar.b();
            }
            return cVar.f2833q;
        }
        Drawable drawable = this.f2811h;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        c cVar = this.f2810f;
        if (cVar.l) {
            if (!cVar.f2830m) {
                cVar.b();
            }
            return cVar.f2832p;
        }
        Drawable drawable = this.f2811h;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f2811h;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        c cVar = this.f2810f;
        if (cVar.f2834r) {
            return cVar.f2835s;
        }
        cVar.c();
        int i3 = cVar.f2826h;
        Drawable[] drawableArr = cVar.g;
        int opacity = i3 > 0 ? drawableArr[0].getOpacity() : -2;
        for (int i5 = 1; i5 < i3; i5++) {
            opacity = Drawable.resolveOpacity(opacity, drawableArr[i5].getOpacity());
        }
        cVar.f2835s = opacity;
        cVar.f2834r = true;
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f2811h;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        c cVar = this.f2810f;
        Rect rect2 = null;
        if (!cVar.f2827i) {
            Rect rect3 = cVar.f2829k;
            if (rect3 != null || cVar.f2828j) {
                rect2 = rect3;
            } else {
                cVar.c();
                Rect rect4 = new Rect();
                int i3 = cVar.f2826h;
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
                cVar.f2828j = true;
                cVar.f2829k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            padding = (((rect2.left | rect2.top) | rect2.bottom) | rect2.right) != 0;
        } else {
            Drawable drawable = this.f2811h;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.f2810f.C && a0.a.b(this) == 1) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        c cVar = this.f2810f;
        if (cVar != null) {
            cVar.f2834r = false;
            cVar.t = false;
        }
        if (drawable != this.f2811h || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f2810f.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z4;
        Drawable drawable = this.f2812i;
        boolean z5 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f2812i = null;
            z4 = true;
        } else {
            z4 = false;
        }
        Drawable drawable2 = this.f2811h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f2814k) {
                this.f2811h.setAlpha(this.f2813j);
            }
        }
        if (this.f2817p != 0) {
            this.f2817p = 0L;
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
        if (!this.f2815m && super.mutate() == this) {
            c cVarB = b();
            cVarB.e();
            e(cVarB);
            this.f2815m = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2812i;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f2811h;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i3) {
        c cVar = this.f2810f;
        int i5 = this.l;
        int i6 = cVar.f2826h;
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
        cVar.f2840z = i3;
        return z4;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i3) {
        Drawable drawable = this.f2812i;
        if (drawable != null) {
            return drawable.setLevel(i3);
        }
        Drawable drawable2 = this.f2811h;
        if (drawable2 != null) {
            return drawable2.setLevel(i3);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f2812i;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f2811h;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        if (drawable != this.f2811h || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (this.f2814k && this.f2813j == i3) {
            return;
        }
        this.f2814k = true;
        this.f2813j = i3;
        Drawable drawable = this.f2811h;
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
        c cVar = this.f2810f;
        if (cVar.C != z4) {
            cVar.C = z4;
            Drawable drawable = this.f2811h;
            if (drawable != null) {
                drawable.setAutoMirrored(z4);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        c cVar = this.f2810f;
        cVar.E = true;
        if (cVar.D != colorFilter) {
            cVar.D = colorFilter;
            Drawable drawable = this.f2811h;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z4) {
        c cVar = this.f2810f;
        if (cVar.f2838x != z4) {
            cVar.f2838x = z4;
            Drawable drawable = this.f2811h;
            if (drawable != null) {
                drawable.setDither(z4);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f5, float f6) {
        Drawable drawable = this.f2811h;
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
        Drawable drawable = this.f2811h;
        if (drawable != null) {
            drawable.setHotspotBounds(i3, i5, i6, i7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        c cVar = this.f2810f;
        cVar.H = true;
        if (cVar.F != colorStateList) {
            cVar.F = colorStateList;
            a0.a.e(this.f2811h, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f2810f;
        cVar.I = true;
        if (cVar.G != mode) {
            cVar.G = mode;
            a0.a.f(this.f2811h, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        boolean visible = super.setVisible(z4, z5);
        Drawable drawable = this.f2812i;
        if (drawable != null) {
            drawable.setVisible(z4, z5);
        }
        Drawable drawable2 = this.f2811h;
        if (drawable2 != null) {
            drawable2.setVisible(z4, z5);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f2811h || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
