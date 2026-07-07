package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class l extends RecyclerView.k implements RecyclerView.o {
    public static final int[] D = {R.attr.state_pressed};
    public static final int[] E = new int[0];
    public int A;
    public final Runnable B;
    public final RecyclerView.p C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1423b;
    public final StateListDrawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f1424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1426f;
    public final StateListDrawable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f1427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1430k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1431m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1432n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1433p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RecyclerView f1436s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f1441z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1434q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1435r = 0;
    public boolean t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1437u = false;
    public int v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1438w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f1439x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f1440y = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            int i3 = lVar.A;
            if (i3 == 1) {
                lVar.f1441z.cancel();
            } else if (i3 != 2) {
                return;
            }
            lVar.A = 3;
            ValueAnimator valueAnimator = lVar.f1441z;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            lVar.f1441z.setDuration(500);
            lVar.f1441z.start();
        }
    }

    public class b extends RecyclerView.p {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void b(RecyclerView recyclerView, int i3, int i5) {
            l lVar = l.this;
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int iComputeVerticalScrollRange = lVar.f1436s.computeVerticalScrollRange();
            int i6 = lVar.f1435r;
            lVar.t = iComputeVerticalScrollRange - i6 > 0 && i6 >= lVar.f1422a;
            int iComputeHorizontalScrollRange = lVar.f1436s.computeHorizontalScrollRange();
            int i7 = lVar.f1434q;
            boolean z4 = iComputeHorizontalScrollRange - i7 > 0 && i7 >= lVar.f1422a;
            lVar.f1437u = z4;
            boolean z5 = lVar.t;
            if (!z5 && !z4) {
                if (lVar.v != 0) {
                    lVar.j(0);
                    return;
                }
                return;
            }
            if (z5) {
                float f5 = i6;
                lVar.l = (int) ((((f5 / 2.0f) + iComputeVerticalScrollOffset) * f5) / iComputeVerticalScrollRange);
                lVar.f1430k = Math.min(i6, (i6 * i6) / iComputeVerticalScrollRange);
            }
            if (lVar.f1437u) {
                float f6 = iComputeHorizontalScrollOffset;
                float f7 = i7;
                lVar.o = (int) ((((f7 / 2.0f) + f6) * f7) / iComputeHorizontalScrollRange);
                lVar.f1432n = Math.min(i7, (i7 * i7) / iComputeHorizontalScrollRange);
            }
            int i8 = lVar.v;
            if (i8 == 0 || i8 == 1) {
                lVar.j(1);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1444a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1444a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f1444a) {
                this.f1444a = false;
                return;
            }
            if (((Float) l.this.f1441z.getAnimatedValue()).floatValue() == 0.0f) {
                l lVar = l.this;
                lVar.A = 0;
                lVar.j(0);
            } else {
                l lVar2 = l.this;
                lVar2.A = 2;
                lVar2.f1436s.invalidate();
            }
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            l.this.c.setAlpha(iFloatValue);
            l.this.f1424d.setAlpha(iFloatValue);
            l.this.f1436s.invalidate();
        }
    }

    public l(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i3, int i5, int i6) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1441z = valueAnimatorOfFloat;
        this.A = 0;
        this.B = new a();
        b bVar = new b();
        this.C = bVar;
        this.c = stateListDrawable;
        this.f1424d = drawable;
        this.g = stateListDrawable2;
        this.f1427h = drawable2;
        this.f1425e = Math.max(i3, stateListDrawable.getIntrinsicWidth());
        this.f1426f = Math.max(i3, drawable.getIntrinsicWidth());
        this.f1428i = Math.max(i3, stateListDrawable2.getIntrinsicWidth());
        this.f1429j = Math.max(i3, drawable2.getIntrinsicWidth());
        this.f1422a = i5;
        this.f1423b = i6;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f1436s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            RecyclerView.l lVar = recyclerView2.f1222q;
            if (lVar != null) {
                lVar.d("Cannot remove item decoration during a scroll  or layout");
            }
            recyclerView2.f1225s.remove(this);
            if (recyclerView2.f1225s.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.Q();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f1436s;
            recyclerView3.t.remove(this);
            if (recyclerView3.f1228u == this) {
                recyclerView3.f1228u = null;
            }
            List<RecyclerView.p> list = this.f1436s.f1214k0;
            if (list != null) {
                list.remove(bVar);
            }
            f();
        }
        this.f1436s = recyclerView;
        recyclerView.g(this);
        this.f1436s.t.add(this);
        this.f1436s.h(bVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean a(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i3 = this.v;
        if (i3 == 1) {
            boolean zH = h(motionEvent.getX(), motionEvent.getY());
            boolean zG = g(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0 && (zH || zG)) {
                if (zG) {
                    this.f1438w = 1;
                    this.f1433p = (int) motionEvent.getX();
                } else if (zH) {
                    this.f1438w = 2;
                    this.f1431m = (int) motionEvent.getY();
                }
                j(2);
                return true;
            }
        } else if (i3 == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zH = h(motionEvent.getX(), motionEvent.getY());
            boolean zG = g(motionEvent.getX(), motionEvent.getY());
            if (zH || zG) {
                if (zG) {
                    this.f1438w = 1;
                    this.f1433p = (int) motionEvent.getX();
                } else if (zH) {
                    this.f1438w = 2;
                    this.f1431m = (int) motionEvent.getY();
                }
                j(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.v == 2) {
            this.f1431m = 0.0f;
            this.f1433p = 0.0f;
            j(1);
            this.f1438w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.v == 2) {
            k();
            if (this.f1438w == 1) {
                float x4 = motionEvent.getX();
                int[] iArr = this.f1440y;
                int i3 = this.f1423b;
                iArr[0] = i3;
                iArr[1] = this.f1434q - i3;
                float fMax = Math.max(iArr[0], Math.min(iArr[1], x4));
                if (Math.abs(this.o - fMax) >= 2.0f) {
                    int i5 = i(this.f1433p, fMax, iArr, this.f1436s.computeHorizontalScrollRange(), this.f1436s.computeHorizontalScrollOffset(), this.f1434q);
                    if (i5 != 0) {
                        this.f1436s.scrollBy(i5, 0);
                    }
                    this.f1433p = fMax;
                }
            }
            if (this.f1438w == 2) {
                float y4 = motionEvent.getY();
                int[] iArr2 = this.f1439x;
                int i6 = this.f1423b;
                iArr2[0] = i6;
                iArr2[1] = this.f1435r - i6;
                float fMax2 = Math.max(iArr2[0], Math.min(iArr2[1], y4));
                if (Math.abs(this.l - fMax2) < 2.0f) {
                    return;
                }
                int i7 = i(this.f1431m, fMax2, iArr2, this.f1436s.computeVerticalScrollRange(), this.f1436s.computeVerticalScrollOffset(), this.f1435r);
                if (i7 != 0) {
                    this.f1436s.scrollBy(0, i7);
                }
                this.f1431m = fMax2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c(boolean z4) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public void e(Canvas canvas, RecyclerView recyclerView, RecyclerView.w wVar) {
        if (this.f1434q != this.f1436s.getWidth() || this.f1435r != this.f1436s.getHeight()) {
            this.f1434q = this.f1436s.getWidth();
            this.f1435r = this.f1436s.getHeight();
            j(0);
            return;
        }
        if (this.A != 0) {
            if (this.t) {
                int i3 = this.f1434q;
                int i5 = this.f1425e;
                int i6 = i3 - i5;
                int i7 = this.l;
                int i8 = this.f1430k;
                int i9 = i7 - (i8 / 2);
                this.c.setBounds(0, 0, i5, i8);
                this.f1424d.setBounds(0, 0, this.f1426f, this.f1435r);
                RecyclerView recyclerView2 = this.f1436s;
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    this.f1424d.draw(canvas);
                    canvas.translate(this.f1425e, i9);
                    canvas.scale(-1.0f, 1.0f);
                    this.c.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    i6 = this.f1425e;
                } else {
                    canvas.translate(i6, 0.0f);
                    this.f1424d.draw(canvas);
                    canvas.translate(0.0f, i9);
                    this.c.draw(canvas);
                }
                canvas.translate(-i6, -i9);
            }
            if (this.f1437u) {
                int i10 = this.f1435r;
                int i11 = this.f1428i;
                int i12 = this.o;
                int i13 = this.f1432n;
                this.g.setBounds(0, 0, i13, i11);
                this.f1427h.setBounds(0, 0, this.f1434q, this.f1429j);
                canvas.translate(0.0f, i10 - i11);
                this.f1427h.draw(canvas);
                canvas.translate(i12 - (i13 / 2), 0.0f);
                this.g.draw(canvas);
                canvas.translate(-r2, -r7);
            }
        }
    }

    public final void f() {
        this.f1436s.removeCallbacks(this.B);
    }

    public boolean g(float f5, float f6) {
        if (f6 >= this.f1435r - this.f1428i) {
            int i3 = this.o;
            int i5 = this.f1432n;
            if (f5 >= i3 - (i5 / 2) && f5 <= (i5 / 2) + i3) {
                return true;
            }
        }
        return false;
    }

    public boolean h(float f5, float f6) {
        RecyclerView recyclerView = this.f1436s;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        if (recyclerView.getLayoutDirection() == 1) {
            if (f5 > this.f1425e / 2) {
                return false;
            }
        } else if (f5 < this.f1434q - this.f1425e) {
            return false;
        }
        int i3 = this.l;
        int i5 = this.f1430k / 2;
        return f6 >= ((float) (i3 - i5)) && f6 <= ((float) (i5 + i3));
    }

    public final int i(float f5, float f6, int[] iArr, int i3, int i5, int i6) {
        int i7 = iArr[1] - iArr[0];
        if (i7 == 0) {
            return 0;
        }
        int i8 = i3 - i6;
        int i9 = (int) (((f6 - f5) / i7) * i8);
        int i10 = i5 + i9;
        if (i10 >= i8 || i10 < 0) {
            return 0;
        }
        return i9;
    }

    public void j(int i3) {
        int i5;
        if (i3 == 2 && this.v != 2) {
            this.c.setState(D);
            f();
        }
        if (i3 == 0) {
            this.f1436s.invalidate();
        } else {
            k();
        }
        if (this.v != 2 || i3 == 2) {
            i5 = i3 == 1 ? 1500 : 1200;
            this.v = i3;
        }
        this.c.setState(E);
        f();
        this.f1436s.postDelayed(this.B, i5);
        this.v = i3;
    }

    public void k() {
        int i3 = this.A;
        if (i3 != 0) {
            if (i3 != 3) {
                return;
            } else {
                this.f1441z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f1441z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f1441z.setDuration(500L);
        this.f1441z.setStartDelay(0L);
        this.f1441z.start();
    }
}
