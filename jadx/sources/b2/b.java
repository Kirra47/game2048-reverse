package b2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.o;
import g0.q;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<V extends View> extends d<V> {
    public Runnable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f1550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1552f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f1554i;

    public class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final CoordinatorLayout f1555f;
        public final V g;

        public a(CoordinatorLayout coordinatorLayout, V v) {
            this.f1555f = coordinatorLayout;
            this.g = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.g == null || (overScroller = b.this.f1550d) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                b.this.z(this.f1555f, this.g);
                return;
            }
            b bVar = b.this;
            bVar.B(this.f1555f, this.g, bVar.f1550d.getCurrY());
            V v = this.g;
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            v.postOnAnimation(this);
        }
    }

    public b() {
        this.f1552f = -1;
        this.f1553h = -1;
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1552f = -1;
        this.f1553h = -1;
    }

    public final int A(CoordinatorLayout coordinatorLayout, V v, int i3, int i5, int i6) {
        return C(coordinatorLayout, v, y() - i3, i5, i6);
    }

    public int B(CoordinatorLayout coordinatorLayout, V v, int i3) {
        return C(coordinatorLayout, v, i3, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int C(CoordinatorLayout coordinatorLayout, V v, int i3, int i5, int i6) {
        int iC;
        int iS = s();
        if (i5 == 0 || iS < i5 || iS > i6 || iS == (iC = s.d.C(i3, i5, i6))) {
            return 0;
        }
        u(iC);
        return iS - iC;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f1553h < 0) {
            this.f1553h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f1551e) {
            int i3 = this.f1552f;
            if (i3 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i3)) == -1) {
                return false;
            }
            int y4 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y4 - this.g) > this.f1553h) {
                this.g = y4;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f1552f = -1;
            int x4 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            boolean z4 = v(v) && coordinatorLayout.p(v, x4, y5);
            this.f1551e = z4;
            if (z4) {
                this.g = y5;
                this.f1552f = motionEvent.getPointerId(0);
                if (this.f1554i == null) {
                    this.f1554i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f1550d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f1550d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f1554i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z4;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f1552f);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                int y4 = (int) motionEvent.getY(iFindPointerIndex);
                int i3 = this.g - y4;
                this.g = y4;
                A(coordinatorLayout, v, i3, w(v), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i5 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f1552f = motionEvent.getPointerId(i5);
                    this.g = (int) (motionEvent.getY(i5) + 0.5f);
                }
            }
            z4 = false;
            velocityTracker2 = this.f1554i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f1551e || z4;
        }
        VelocityTracker velocityTracker3 = this.f1554i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f1554i.computeCurrentVelocity(1000);
            float yVelocity = this.f1554i.getYVelocity(this.f1552f);
            int i6 = -x(v);
            Runnable runnable = this.c;
            if (runnable != null) {
                v.removeCallbacks(runnable);
                this.c = null;
            }
            if (this.f1550d == null) {
                this.f1550d = new OverScroller(v.getContext());
            }
            this.f1550d.fling(0, s(), 0, Math.round(yVelocity), 0, 0, i6, 0);
            if (this.f1550d.computeScrollOffset()) {
                a aVar = new a(coordinatorLayout, v);
                this.c = aVar;
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                v.postOnAnimation(aVar);
            } else {
                z(coordinatorLayout, v);
            }
            z4 = true;
        }
        this.f1551e = false;
        this.f1552f = -1;
        velocityTracker = this.f1554i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f1554i = null;
        }
        velocityTracker2 = this.f1554i;
        if (velocityTracker2 != null) {
        }
        if (this.f1551e) {
            return true;
        }
        z4 = false;
        this.f1551e = false;
        this.f1552f = -1;
        velocityTracker = this.f1554i;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f1554i;
        if (velocityTracker2 != null) {
        }
        if (this.f1551e) {
        }
    }

    public boolean v(V v) {
        return false;
    }

    public int w(V v) {
        return -v.getHeight();
    }

    public int x(V v) {
        return v.getHeight();
    }

    public int y() {
        return s();
    }

    public void z(CoordinatorLayout coordinatorLayout, V v) {
    }
}
