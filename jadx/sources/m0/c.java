package m0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import g0.o;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final Interpolator v = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3395b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f3396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f3397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f3398f;
    public float[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f3399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f3400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f3401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3402k;
    public VelocityTracker l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3404n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public OverScroller f3405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AbstractC0070c f3406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f3407r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3408s;
    public final ViewGroup t;
    public int c = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Runnable f3409u = new b();

    public static class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            float f6 = f5 - 1.0f;
            return (f6 * f6 * f6 * f6 * f6) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.s(0);
        }
    }

    /* JADX INFO: renamed from: m0.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0070c {
        public abstract int a(View view, int i3, int i5);

        public abstract int b(View view, int i3, int i5);

        public int c(View view) {
            return 0;
        }

        public int d(View view) {
            return 0;
        }

        public void e(View view, int i3) {
        }

        public abstract void f(int i3);

        public abstract void g(View view, int i3, int i5, int i6, int i7);

        public abstract void h(View view, float f5, float f6);

        public abstract boolean i(View view, int i3);
    }

    public c(Context context, ViewGroup viewGroup, AbstractC0070c abstractC0070c) {
        if (abstractC0070c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.t = viewGroup;
        this.f3406q = abstractC0070c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f3395b = viewConfiguration.getScaledTouchSlop();
        this.f3403m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3404n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3405p = new OverScroller(context, v);
    }

    public void a() {
        this.c = -1;
        float[] fArr = this.f3396d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f3397e, 0.0f);
            Arrays.fill(this.f3398f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.f3399h, 0);
            Arrays.fill(this.f3400i, 0);
            Arrays.fill(this.f3401j, 0);
            this.f3402k = 0;
        }
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public void b(View view, int i3) {
        if (view.getParent() != this.t) {
            StringBuilder sbL = androidx.activity.result.a.l("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
            sbL.append(this.t);
            sbL.append(")");
            throw new IllegalArgumentException(sbL.toString());
        }
        this.f3407r = view;
        this.c = i3;
        this.f3406q.e(view, i3);
        s(1);
    }

    public final boolean c(float f5, float f6, int i3, int i5) {
        float fAbs = Math.abs(f5);
        float fAbs2 = Math.abs(f6);
        if ((this.f3399h[i3] & i5) != i5 || (0 & i5) == 0 || (this.f3401j[i3] & i5) == i5 || (this.f3400i[i3] & i5) == i5) {
            return false;
        }
        int i6 = this.f3395b;
        if (fAbs <= i6 && fAbs2 <= i6) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            Objects.requireNonNull(this.f3406q);
        }
        return (this.f3400i[i3] & i5) == 0 && fAbs > ((float) this.f3395b);
    }

    public final boolean d(View view, float f5, float f6) {
        if (view == null) {
            return false;
        }
        boolean z4 = this.f3406q.c(view) > 0;
        boolean z5 = this.f3406q.d(view) > 0;
        if (!z4 || !z5) {
            return z4 ? Math.abs(f5) > ((float) this.f3395b) : z5 && Math.abs(f6) > ((float) this.f3395b);
        }
        float f7 = (f6 * f6) + (f5 * f5);
        int i3 = this.f3395b;
        return f7 > ((float) (i3 * i3));
    }

    public final float e(float f5, float f6, float f7) {
        float fAbs = Math.abs(f5);
        if (fAbs < f6) {
            return 0.0f;
        }
        return fAbs > f7 ? f5 > 0.0f ? f7 : -f7 : f5;
    }

    public final int f(int i3, int i5, int i6) {
        int iAbs = Math.abs(i3);
        if (iAbs < i5) {
            return 0;
        }
        return iAbs > i6 ? i3 > 0 ? i6 : -i6 : i3;
    }

    public final void g(int i3) {
        float[] fArr = this.f3396d;
        if (fArr != null) {
            int i5 = this.f3402k;
            int i6 = 1 << i3;
            if ((i6 & i5) != 0) {
                fArr[i3] = 0.0f;
                this.f3397e[i3] = 0.0f;
                this.f3398f[i3] = 0.0f;
                this.g[i3] = 0.0f;
                this.f3399h[i3] = 0;
                this.f3400i[i3] = 0;
                this.f3401j[i3] = 0;
                this.f3402k = (~i6) & i5;
            }
        }
    }

    public final int h(int i3, int i5, int i6) {
        if (i3 == 0) {
            return 0;
        }
        float width = this.t.getWidth() / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i3) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int iAbs = Math.abs(i5);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i3) / i6) + 1.0f) * 256.0f), 600);
    }

    public boolean i(boolean z4) {
        if (this.f3394a == 2) {
            boolean zComputeScrollOffset = this.f3405p.computeScrollOffset();
            int currX = this.f3405p.getCurrX();
            int currY = this.f3405p.getCurrY();
            int left = currX - this.f3407r.getLeft();
            int top = currY - this.f3407r.getTop();
            if (left != 0) {
                o.m(this.f3407r, left);
            }
            if (top != 0) {
                o.n(this.f3407r, top);
            }
            if (left != 0 || top != 0) {
                this.f3406q.g(this.f3407r, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f3405p.getFinalX() && currY == this.f3405p.getFinalY()) {
                this.f3405p.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z4) {
                    this.t.post(this.f3409u);
                } else {
                    s(0);
                }
            }
        }
        return this.f3394a == 2;
    }

    public final void j(float f5, float f6) {
        this.f3408s = true;
        this.f3406q.h(this.f3407r, f5, f6);
        this.f3408s = false;
        if (this.f3394a == 1) {
            s(0);
        }
    }

    public View k(int i3, int i5) {
        for (int childCount = this.t.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.t;
            Objects.requireNonNull(this.f3406q);
            View childAt = viewGroup.getChildAt(childCount);
            if (i3 >= childAt.getLeft() && i3 < childAt.getRight() && i5 >= childAt.getTop() && i5 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean l(int i3, int i5, int i6, int i7) {
        float f5;
        float f6;
        float f7;
        float f8;
        int left = this.f3407r.getLeft();
        int top = this.f3407r.getTop();
        int i8 = i3 - left;
        int i9 = i5 - top;
        if (i8 == 0 && i9 == 0) {
            this.f3405p.abortAnimation();
            s(0);
            return false;
        }
        View view = this.f3407r;
        int iF = f(i6, (int) this.f3404n, (int) this.f3403m);
        int iF2 = f(i7, (int) this.f3404n, (int) this.f3403m);
        int iAbs = Math.abs(i8);
        int iAbs2 = Math.abs(i9);
        int iAbs3 = Math.abs(iF);
        int iAbs4 = Math.abs(iF2);
        int i10 = iAbs3 + iAbs4;
        int i11 = iAbs + iAbs2;
        if (iF != 0) {
            f5 = iAbs3;
            f6 = i10;
        } else {
            f5 = iAbs;
            f6 = i11;
        }
        float f9 = f5 / f6;
        if (iF2 != 0) {
            f7 = iAbs4;
            f8 = i10;
        } else {
            f7 = iAbs2;
            f8 = i11;
        }
        int iH = h(i8, iF, this.f3406q.c(view));
        this.f3405p.startScroll(left, top, i8, i9, (int) ((h(i9, iF2, this.f3406q.d(view)) * (f7 / f8)) + (iH * f9)));
        s(2);
        return true;
    }

    public final boolean m(int i3) {
        if ((this.f3402k & (1 << i3)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i3 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public void n(MotionEvent motionEvent) {
        int i3;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        int i5 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f3394a != 1) {
                        int pointerCount = motionEvent.getPointerCount();
                        while (i5 < pointerCount) {
                            int pointerId = motionEvent.getPointerId(i5);
                            if (m(pointerId)) {
                                float x4 = motionEvent.getX(i5);
                                float y4 = motionEvent.getY(i5);
                                float f5 = x4 - this.f3396d[pointerId];
                                float f6 = y4 - this.f3397e[pointerId];
                                p(f5, f6, pointerId);
                                if (this.f3394a != 1) {
                                    View viewK = k((int) x4, (int) y4);
                                    if (d(viewK, f5, f6) && v(viewK, pointerId)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i5++;
                        }
                    } else {
                        if (!m(this.c)) {
                            return;
                        }
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.c);
                        float x5 = motionEvent.getX(iFindPointerIndex);
                        float y5 = motionEvent.getY(iFindPointerIndex);
                        float[] fArr = this.f3398f;
                        int i6 = this.c;
                        int i7 = (int) (x5 - fArr[i6]);
                        int i8 = (int) (y5 - this.g[i6]);
                        int left = this.f3407r.getLeft() + i7;
                        int top = this.f3407r.getTop() + i8;
                        int left2 = this.f3407r.getLeft();
                        int top2 = this.f3407r.getTop();
                        if (i7 != 0) {
                            left = this.f3406q.a(this.f3407r, left, i7);
                            o.m(this.f3407r, left - left2);
                        }
                        int i9 = left;
                        if (i8 != 0) {
                            top = this.f3406q.b(this.f3407r, top, i8);
                            o.n(this.f3407r, top - top2);
                        }
                        int i10 = top;
                        if (i7 != 0 || i8 != 0) {
                            this.f3406q.g(this.f3407r, i9, i10, i9 - left2, i10 - top2);
                        }
                    }
                    r(motionEvent);
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            return;
                        }
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        if (this.f3394a == 1 && pointerId2 == this.c) {
                            int pointerCount2 = motionEvent.getPointerCount();
                            while (true) {
                                if (i5 >= pointerCount2) {
                                    i3 = -1;
                                    break;
                                }
                                int pointerId3 = motionEvent.getPointerId(i5);
                                if (pointerId3 != this.c) {
                                    View viewK2 = k((int) motionEvent.getX(i5), (int) motionEvent.getY(i5));
                                    View view = this.f3407r;
                                    if (viewK2 == view && v(view, pointerId3)) {
                                        i3 = this.c;
                                        break;
                                    }
                                }
                                i5++;
                            }
                            if (i3 == -1) {
                                o();
                            }
                        }
                        g(pointerId2);
                        return;
                    }
                    int pointerId4 = motionEvent.getPointerId(actionIndex);
                    float x6 = motionEvent.getX(actionIndex);
                    float y6 = motionEvent.getY(actionIndex);
                    q(x6, y6, pointerId4);
                    if (this.f3394a != 0) {
                        int i11 = (int) x6;
                        int i12 = (int) y6;
                        View view2 = this.f3407r;
                        if (view2 != null && i11 >= view2.getLeft() && i11 < view2.getRight() && i12 >= view2.getTop() && i12 < view2.getBottom()) {
                            i5 = 1;
                        }
                        if (i5 != 0) {
                            v(this.f3407r, pointerId4);
                            return;
                        }
                        return;
                    }
                    v(k((int) x6, (int) y6), pointerId4);
                    if ((this.f3399h[pointerId4] & 0) == 0) {
                        return;
                    }
                } else if (this.f3394a == 1) {
                    j(0.0f, 0.0f);
                }
            } else if (this.f3394a == 1) {
                o();
            }
            a();
            return;
        }
        float x7 = motionEvent.getX();
        float y7 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View viewK3 = k((int) x7, (int) y7);
        q(x7, y7, pointerId5);
        v(viewK3, pointerId5);
        if ((this.f3399h[pointerId5] & 0) == 0) {
            return;
        }
        Objects.requireNonNull(this.f3406q);
    }

    public final void o() {
        this.l.computeCurrentVelocity(1000, this.f3403m);
        j(e(this.l.getXVelocity(this.c), this.f3404n, this.f3403m), e(this.l.getYVelocity(this.c), this.f3404n, this.f3403m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void p(float f5, float f6, int i3) {
        boolean zC = c(f5, f6, i3, 1);
        ?? r02 = zC;
        if (c(f6, f5, i3, 4)) {
            r02 = (zC ? 1 : 0) | 4;
        }
        ?? r03 = r02;
        if (c(f5, f6, i3, 2)) {
            r03 = (r02 == true ? 1 : 0) | 2;
        }
        ?? r04 = r03;
        if (c(f6, f5, i3, 8)) {
            r04 = (r03 == true ? 1 : 0) | 8;
        }
        if (r04 != 0) {
            int[] iArr = this.f3400i;
            iArr[i3] = iArr[i3] | r04;
            Objects.requireNonNull(this.f3406q);
        }
    }

    public final void q(float f5, float f6, int i3) {
        float[] fArr = this.f3396d;
        if (fArr == null || fArr.length <= i3) {
            int i5 = i3 + 1;
            float[] fArr2 = new float[i5];
            float[] fArr3 = new float[i5];
            float[] fArr4 = new float[i5];
            float[] fArr5 = new float[i5];
            int[] iArr = new int[i5];
            int[] iArr2 = new int[i5];
            int[] iArr3 = new int[i5];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f3397e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f3398f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f3399h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f3400i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f3401j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f3396d = fArr2;
            this.f3397e = fArr3;
            this.f3398f = fArr4;
            this.g = fArr5;
            this.f3399h = iArr;
            this.f3400i = iArr2;
            this.f3401j = iArr3;
        }
        float[] fArr9 = this.f3396d;
        this.f3398f[i3] = f5;
        fArr9[i3] = f5;
        float[] fArr10 = this.f3397e;
        this.g[i3] = f6;
        fArr10[i3] = f6;
        int[] iArr7 = this.f3399h;
        int i6 = (int) f5;
        int i7 = (int) f6;
        int i8 = i6 < this.t.getLeft() + this.o ? 1 : 0;
        if (i7 < this.t.getTop() + this.o) {
            i8 |= 4;
        }
        if (i6 > this.t.getRight() - this.o) {
            i8 |= 2;
        }
        if (i7 > this.t.getBottom() - this.o) {
            i8 |= 8;
        }
        iArr7[i3] = i8;
        this.f3402k |= 1 << i3;
    }

    public final void r(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i3 = 0; i3 < pointerCount; i3++) {
            int pointerId = motionEvent.getPointerId(i3);
            if (m(pointerId)) {
                float x4 = motionEvent.getX(i3);
                float y4 = motionEvent.getY(i3);
                this.f3398f[pointerId] = x4;
                this.g[pointerId] = y4;
            }
        }
    }

    public void s(int i3) {
        this.t.removeCallbacks(this.f3409u);
        if (this.f3394a != i3) {
            this.f3394a = i3;
            this.f3406q.f(i3);
            if (this.f3394a == 0) {
                this.f3407r = null;
            }
        }
    }

    public boolean t(int i3, int i5) {
        if (this.f3408s) {
            return l(i3, i5, (int) this.l.getXVelocity(this.c), (int) this.l.getYVelocity(this.c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean u(MotionEvent motionEvent) {
        View viewK;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            q(x4, y4, pointerId);
            View viewK2 = k((int) x4, (int) y4);
            if (viewK2 == this.f3407r && this.f3394a == 2) {
                v(viewK2, pointerId);
            }
            if ((this.f3399h[pointerId] & 0) != 0) {
                Objects.requireNonNull(this.f3406q);
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId2 = motionEvent.getPointerId(actionIndex);
                    float x5 = motionEvent.getX(actionIndex);
                    float y5 = motionEvent.getY(actionIndex);
                    q(x5, y5, pointerId2);
                    int i3 = this.f3394a;
                    if (i3 == 0) {
                        if ((this.f3399h[pointerId2] & 0) != 0) {
                            Objects.requireNonNull(this.f3406q);
                        }
                    } else if (i3 == 2 && (viewK = k((int) x5, (int) y5)) == this.f3407r) {
                        v(viewK, pointerId2);
                    }
                } else if (actionMasked == 6) {
                    g(motionEvent.getPointerId(actionIndex));
                }
            }
        } else if (this.f3396d != null && this.f3397e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i5 = 0; i5 < pointerCount; i5++) {
                int pointerId3 = motionEvent.getPointerId(i5);
                if (m(pointerId3)) {
                    float x6 = motionEvent.getX(i5);
                    float y6 = motionEvent.getY(i5);
                    float f5 = x6 - this.f3396d[pointerId3];
                    float f6 = y6 - this.f3397e[pointerId3];
                    View viewK3 = k((int) x6, (int) y6);
                    boolean z4 = viewK3 != null && d(viewK3, f5, f6);
                    if (z4) {
                        int left = viewK3.getLeft();
                        int i6 = (int) f5;
                        int iA = this.f3406q.a(viewK3, left + i6, i6);
                        int top = viewK3.getTop();
                        int i7 = (int) f6;
                        int iB = this.f3406q.b(viewK3, top + i7, i7);
                        int iC = this.f3406q.c(viewK3);
                        int iD = this.f3406q.d(viewK3);
                        if ((iC == 0 || (iC > 0 && iA == left)) && (iD == 0 || (iD > 0 && iB == top))) {
                            break;
                        }
                        p(f5, f6, pointerId3);
                        if (this.f3394a == 1 || (z4 && v(viewK3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            r(motionEvent);
        }
        return this.f3394a == 1;
    }

    public boolean v(View view, int i3) {
        if (view == this.f3407r && this.c == i3) {
            return true;
        }
        if (view == null || !this.f3406q.i(view, i3)) {
            return false;
        }
        this.c = i3;
        b(view, i3);
        return true;
    }
}
