package j0;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ListView;
import g0.o;
import g0.q;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {
    public static final int v = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0060a f3197f;
    public final Interpolator g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f3198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f3199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f3200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float[] f3201k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3202m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float[] f3203n;
    public float[] o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float[] f3204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3205q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3206r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3207s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3208u;

    /* JADX INFO: renamed from: j0.a$a, reason: collision with other inner class name */
    public static class C0060a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3210b;
        public float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3211d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f3216j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3217k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3212e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f3215i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f3213f = 0;
        public int g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3214h = 0;

        public final float a(long j3) {
            if (j3 < this.f3212e) {
                return 0.0f;
            }
            long j5 = this.f3215i;
            if (j5 < 0 || j3 < j5) {
                return a.b((j3 - r0) / this.f3209a, 0.0f, 1.0f) * 0.5f;
            }
            float f5 = this.f3216j;
            return (a.b((j3 - j5) / this.f3217k, 0.0f, 1.0f) * f5) + (1.0f - f5);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.t) {
                if (aVar.f3206r) {
                    aVar.f3206r = false;
                    C0060a c0060a = aVar.f3197f;
                    Objects.requireNonNull(c0060a);
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0060a.f3212e = jCurrentAnimationTimeMillis;
                    c0060a.f3215i = -1L;
                    c0060a.f3213f = jCurrentAnimationTimeMillis;
                    c0060a.f3216j = 0.5f;
                    c0060a.g = 0;
                    c0060a.f3214h = 0;
                }
                C0060a c0060a2 = a.this.f3197f;
                if ((c0060a2.f3215i > 0 && AnimationUtils.currentAnimationTimeMillis() > c0060a2.f3215i + ((long) c0060a2.f3217k)) || !a.this.e()) {
                    a.this.t = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f3207s) {
                    aVar2.f3207s = false;
                    Objects.requireNonNull(aVar2);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    aVar2.f3198h.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0060a2.f3213f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0060a2.a(jCurrentAnimationTimeMillis2);
                long j3 = jCurrentAnimationTimeMillis2 - c0060a2.f3213f;
                c0060a2.f3213f = jCurrentAnimationTimeMillis2;
                float f5 = j3 * ((fA * 4.0f) + ((-4.0f) * fA * fA));
                c0060a2.g = (int) (c0060a2.c * f5);
                int i3 = (int) (f5 * c0060a2.f3211d);
                c0060a2.f3214h = i3;
                ((d) a.this).f3222w.scrollListBy(i3);
                View view = a.this.f3198h;
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                view.postOnAnimation(this);
            }
        }
    }

    public a(View view) {
        C0060a c0060a = new C0060a();
        this.f3197f = c0060a;
        this.g = new AccelerateInterpolator();
        this.f3200j = new float[]{0.0f, 0.0f};
        this.f3201k = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.f3203n = new float[]{0.0f, 0.0f};
        this.o = new float[]{0.0f, 0.0f};
        this.f3204p = new float[]{Float.MAX_VALUE, Float.MAX_VALUE};
        this.f3198h = view;
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        float[] fArr = this.f3204p;
        float f6 = ((int) ((1575.0f * f5) + 0.5f)) / 1000.0f;
        fArr[0] = f6;
        fArr[1] = f6;
        float[] fArr2 = this.o;
        float f7 = ((int) ((f5 * 315.0f) + 0.5f)) / 1000.0f;
        fArr2[0] = f7;
        fArr2[1] = f7;
        this.l = 1;
        float[] fArr3 = this.f3201k;
        fArr3[0] = Float.MAX_VALUE;
        fArr3[1] = Float.MAX_VALUE;
        float[] fArr4 = this.f3200j;
        fArr4[0] = 0.2f;
        fArr4[1] = 0.2f;
        float[] fArr5 = this.f3203n;
        fArr5[0] = 0.001f;
        fArr5[1] = 0.001f;
        this.f3202m = v;
        c0060a.f3209a = 500;
        c0060a.f3210b = 500;
    }

    public static float b(float f5, float f6, float f7) {
        return f5 > f7 ? f7 : f5 < f6 ? f6 : f5;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(int i3, float f5, float f6, float f7) {
        float fB;
        float interpolation;
        float fB2 = b(this.f3200j[i3] * f6, 0.0f, this.f3201k[i3]);
        float fC = c(f6 - f5, fB2) - c(f5, fB2);
        if (fC < 0.0f) {
            interpolation = -this.g.getInterpolation(-fC);
        } else {
            if (fC <= 0.0f) {
                fB = 0.0f;
                if (fB != 0.0f) {
                    return 0.0f;
                }
                float f8 = this.f3203n[i3];
                float f9 = this.o[i3];
                float f10 = this.f3204p[i3];
                float f11 = f8 * f7;
                return fB > 0.0f ? b(fB * f11, f9, f10) : -b((-fB) * f11, f9, f10);
            }
            interpolation = this.g.getInterpolation(fC);
        }
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB != 0.0f) {
        }
    }

    public final float c(float f5, float f6) {
        if (f6 == 0.0f) {
            return 0.0f;
        }
        int i3 = this.l;
        if (i3 == 0 || i3 == 1) {
            if (f5 < f6) {
                if (f5 >= 0.0f) {
                    return 1.0f - (f5 / f6);
                }
                if (this.t && i3 == 1) {
                    return 1.0f;
                }
            }
        } else if (i3 == 2 && f5 < 0.0f) {
            return f5 / (-f6);
        }
        return 0.0f;
    }

    public final void d() {
        int i3 = 0;
        if (this.f3206r) {
            this.t = false;
            return;
        }
        C0060a c0060a = this.f3197f;
        Objects.requireNonNull(c0060a);
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i5 = (int) (jCurrentAnimationTimeMillis - c0060a.f3212e);
        int i6 = c0060a.f3210b;
        if (i5 > i6) {
            i3 = i6;
        } else if (i5 >= 0) {
            i3 = i5;
        }
        c0060a.f3217k = i3;
        c0060a.f3216j = c0060a.a(jCurrentAnimationTimeMillis);
        c0060a.f3215i = jCurrentAnimationTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e() {
        boolean z4;
        C0060a c0060a = this.f3197f;
        float f5 = c0060a.f3211d;
        int iAbs = (int) (f5 / Math.abs(f5));
        float f6 = c0060a.c;
        if (iAbs != 0) {
            ListView listView = ((d) this).f3222w;
            int count = listView.getCount();
            if (count == 0) {
                z4 = false;
                if (!z4) {
                    return true;
                }
            } else {
                int childCount = listView.getChildCount();
                int firstVisiblePosition = listView.getFirstVisiblePosition();
                int i3 = firstVisiblePosition + childCount;
                if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0)) : !(i3 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight())) {
                    z4 = true;
                }
                if (!z4) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i3;
        if (!this.f3208u) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                }
            }
            return false;
        }
        this.f3207s = true;
        this.f3205q = false;
        float fA = a(0, motionEvent.getX(), view.getWidth(), this.f3198h.getWidth());
        float fA2 = a(1, motionEvent.getY(), view.getHeight(), this.f3198h.getHeight());
        C0060a c0060a = this.f3197f;
        c0060a.c = fA;
        c0060a.f3211d = fA2;
        if (!this.t && e()) {
            if (this.f3199i == null) {
                this.f3199i = new b();
            }
            this.t = true;
            this.f3206r = true;
            if (this.f3205q || (i3 = this.f3202m) <= 0) {
                this.f3199i.run();
            } else {
                View view2 = this.f3198h;
                Runnable runnable = this.f3199i;
                long j3 = i3;
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                view2.postOnAnimationDelayed(runnable, j3);
            }
            this.f3205q = true;
        }
        return false;
    }
}
