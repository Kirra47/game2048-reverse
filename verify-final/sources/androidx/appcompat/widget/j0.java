package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f516f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f520k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f521m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int[] f522n = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = j0.this.f518i.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j0 j0Var = j0.this;
            j0Var.a();
            View view = j0Var.f518i;
            if (view.isEnabled() && !view.isLongClickable() && j0Var.c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                j0Var.l = true;
            }
        }
    }

    public j0(View view) {
        this.f518i = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f516f = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.g = tapTimeout;
        this.f517h = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        Runnable runnable = this.f520k;
        if (runnable != null) {
            this.f518i.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f519j;
        if (runnable2 != null) {
            this.f518i.removeCallbacks(runnable2);
        }
    }

    public abstract i.f b();

    public abstract boolean c();

    public boolean d() {
        i.f fVarB = b();
        if (fVarB == null || !fVarB.c()) {
            return true;
        }
        fVarB.dismiss();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0113  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4;
        boolean z5;
        boolean z6;
        h0 h0Var;
        boolean z7 = this.l;
        if (z7) {
            View view2 = this.f518i;
            i.f fVarB = b();
            if (fVarB == null || !fVarB.c() || (h0Var = (h0) fVarB.k()) == null || !h0Var.isShown()) {
                z6 = false;
                z5 = (z6 && d()) ? false : true;
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                view2.getLocationOnScreen(this.f522n);
                motionEventObtainNoHistory.offsetLocation(r6[0], r6[1]);
                h0Var.getLocationOnScreen(this.f522n);
                motionEventObtainNoHistory.offsetLocation(-r3[0], -r3[1]);
                boolean zB = h0Var.b(motionEventObtainNoHistory, this.f521m);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z8 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z8) {
                    z6 = true;
                }
                if (z6) {
                }
            }
        } else {
            View view3 = this.f518i;
            if (view3.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f521m = motionEvent.getPointerId(0);
                    if (this.f519j == null) {
                        this.f519j = new a();
                    }
                    view3.postDelayed(this.f519j, this.g);
                    if (this.f520k == null) {
                        this.f520k = new b();
                    }
                    view3.postDelayed(this.f520k, this.f517h);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f521m);
                    if (iFindPointerIndex >= 0) {
                        float x4 = motionEvent.getX(iFindPointerIndex);
                        float y4 = motionEvent.getY(iFindPointerIndex);
                        float f5 = this.f516f;
                        float f6 = -f5;
                        if (!(x4 >= f6 && y4 >= f6 && x4 < ((float) (view3.getRight() - view3.getLeft())) + f5 && y4 < ((float) (view3.getBottom() - view3.getTop())) + f5)) {
                            a();
                            view3.getParent().requestDisallowInterceptTouchEvent(true);
                            z4 = true;
                        }
                        z5 = z4 && c();
                        if (z5) {
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                            this.f518i.onTouchEvent(motionEventObtain);
                            motionEventObtain.recycle();
                        }
                    }
                } else if (actionMasked2 == 3) {
                }
                z4 = false;
                if (z4) {
                    if (z5) {
                    }
                }
            } else {
                z4 = false;
                if (z4) {
                }
            }
        }
        this.l = z5;
        return z5 || z7;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.l = false;
        this.f521m = -1;
        Runnable runnable = this.f519j;
        if (runnable != null) {
            this.f518i.removeCallbacks(runnable);
        }
    }
}
