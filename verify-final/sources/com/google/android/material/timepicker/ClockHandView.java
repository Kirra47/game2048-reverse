package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f2198f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<c> f2201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2202k;
    public final float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f2203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f2204n;
    public final int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2205p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2206q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public double f2207r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2208s;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ClockHandView clockHandView = ClockHandView.this;
            int i3 = ClockHandView.t;
            clockHandView.c(fFloatValue, true);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b(ClockHandView clockHandView) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface c {
        void a(float f5, boolean z4);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f2201j = new ArrayList();
        Paint paint = new Paint();
        this.f2203m = paint;
        this.f2204n = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.H, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.f2208s = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f2202k = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.o = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.l = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f, false);
        this.f2200i = ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(float f5, float f6) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f6 - (getHeight() / 2), f5 - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    public void b(float f5, boolean z4) {
        ValueAnimator valueAnimator = this.f2198f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z4) {
            c(f5, false);
            return;
        }
        float f6 = this.f2205p;
        if (Math.abs(f6 - f5) > 180.0f) {
            if (f6 > 180.0f && f5 < 180.0f) {
                f5 += 360.0f;
            }
            if (f6 < 180.0f && f5 > 180.0f) {
                f6 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f6), Float.valueOf(f5));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        this.f2198f = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f2198f.addUpdateListener(new a());
        this.f2198f.addListener(new b(this));
        this.f2198f.start();
    }

    public final void c(float f5, boolean z4) {
        float f6 = f5 % 360.0f;
        this.f2205p = f6;
        this.f2207r = Math.toRadians(f6 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.f2208s * ((float) Math.cos(this.f2207r))) + (getWidth() / 2);
        float fSin = (this.f2208s * ((float) Math.sin(this.f2207r))) + height;
        RectF rectF = this.f2204n;
        int i3 = this.f2202k;
        rectF.set(fCos - i3, fSin - i3, fCos + i3, fSin + i3);
        Iterator<c> it = this.f2201j.iterator();
        while (it.hasNext()) {
            it.next().a(f6, z4);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        float width = getWidth() / 2;
        float fCos = (this.f2208s * ((float) Math.cos(this.f2207r))) + width;
        float f5 = height;
        float fSin = (this.f2208s * ((float) Math.sin(this.f2207r))) + f5;
        this.f2203m.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f2202k, this.f2203m);
        double dSin = Math.sin(this.f2207r);
        double dCos = Math.cos(this.f2207r);
        this.f2203m.setStrokeWidth(this.o);
        canvas.drawLine(width, f5, r1 + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f2203m);
        canvas.drawCircle(width, f5, this.l, this.f2203m);
    }

    @Override // android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        super.onLayout(z4, i3, i5, i6, i7);
        b(this.f2205p, false);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean z5;
        int actionMasked = motionEvent.getActionMasked();
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        boolean z6 = false;
        if (actionMasked != 0) {
            z4 = (actionMasked == 1 || actionMasked == 2) ? this.f2206q : false;
            z5 = false;
        } else {
            this.g = x4;
            this.f2199h = y4;
            this.f2206q = false;
            z4 = false;
            z5 = true;
        }
        boolean z7 = this.f2206q;
        float fA = a(x4, y4);
        boolean z8 = this.f2205p != fA;
        if (z5 && z8) {
            z6 = true;
        } else if (z8 || z4) {
            b(fA, false);
            z6 = true;
        }
        this.f2206q = z7 | z6;
        return true;
    }
}
