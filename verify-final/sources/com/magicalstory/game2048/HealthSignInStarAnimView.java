package com.magicalstory.game2048;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import b3.f;
import b3.g;
import java.util.Objects;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class HealthSignInStarAnimView extends FrameLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f2246q = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f2247f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Interpolator f2249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Interpolator f2250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Interpolator f2251k;
    public Interpolator l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Interpolator[] f2252m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Handler f2253n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f2254p;

    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (true) {
                HealthSignInStarAnimView healthSignInStarAnimView = HealthSignInStarAnimView.this;
                if (!healthSignInStarAnimView.o) {
                    return;
                }
                healthSignInStarAnimView.f2253n.post(healthSignInStarAnimView.f2254p);
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e5) {
                    e5.printStackTrace();
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HealthSignInStarAnimView healthSignInStarAnimView = HealthSignInStarAnimView.this;
            c cVar = new c(healthSignInStarAnimView, healthSignInStarAnimView.f2247f);
            HealthSignInStarAnimView.this.addView(cVar);
            HealthSignInStarAnimView healthSignInStarAnimView2 = HealthSignInStarAnimView.this;
            Objects.requireNonNull(healthSignInStarAnimView2);
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new d(healthSignInStarAnimView2, healthSignInStarAnimView2.a(1), healthSignInStarAnimView2.a(2)), new PointF(new Random().nextInt(healthSignInStarAnimView2.g), -50.0f), new PointF(new Random().nextInt(healthSignInStarAnimView2.g), healthSignInStarAnimView2.f2248h));
            valueAnimatorOfObject.addUpdateListener(new f(cVar, 0));
            valueAnimatorOfObject.setInterpolator(healthSignInStarAnimView2.f2252m[new Random().nextInt(4)]);
            valueAnimatorOfObject.setTarget(cVar);
            valueAnimatorOfObject.setDuration(5000L);
            valueAnimatorOfObject.addListener(new g(healthSignInStarAnimView2, cVar));
            valueAnimatorOfObject.start();
        }
    }

    public class c extends View {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2257f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2258h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Paint f2259i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public PointF[] f2260j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String[] f2261k;

        public c(HealthSignInStarAnimView healthSignInStarAnimView, Context context) {
            super(context, null, 0);
            this.f2257f = 30;
            this.g = 30;
            this.f2258h = 10;
            this.f2259i = null;
            this.f2260j = null;
            this.f2261k = null;
            this.f2261k = new String[]{"#ef56c3", "#fffd6d", "#e7efff", "#8c9ae4", "#98e9f4", "#7697ff"};
            PointF[] pointFArr = new PointF[4];
            this.f2260j = pointFArr;
            pointFArr[0] = new PointF(new Random().nextInt(this.f2258h), new Random().nextInt(this.g - this.f2258h));
            this.f2260j[1] = new PointF(new Random().nextInt(this.f2257f - this.f2258h) + this.f2258h, new Random().nextInt(this.f2258h));
            this.f2260j[2] = new PointF((this.f2257f - this.f2258h) + new Random().nextInt(this.f2258h), new Random().nextInt(this.g - this.f2258h) + this.f2258h);
            this.f2260j[3] = new PointF(new Random().nextInt(this.f2257f) - this.f2258h, (this.g - this.f2258h) + new Random().nextInt(this.f2258h));
            Paint paint = new Paint();
            this.f2259i = paint;
            paint.setDither(true);
            this.f2259i.setAntiAlias(true);
            this.f2259i.setColor(Color.parseColor(this.f2261k[new Random().nextInt(this.f2261k.length)]));
            this.f2259i.setStyle(Paint.Style.FILL_AND_STROKE);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            Path path = new Path();
            PointF[] pointFArr = this.f2260j;
            path.moveTo(pointFArr[0].x, pointFArr[0].y);
            PointF[] pointFArr2 = this.f2260j;
            path.lineTo(pointFArr2[1].x, pointFArr2[1].y);
            PointF[] pointFArr3 = this.f2260j;
            path.lineTo(pointFArr3[2].x, pointFArr3[2].y);
            PointF[] pointFArr4 = this.f2260j;
            path.lineTo(pointFArr4[3].x, pointFArr4[3].y);
            path.close();
            canvas.drawPath(path, this.f2259i);
        }

        @Override // android.view.View
        public void onMeasure(int i3, int i5) {
            super.onMeasure(i3, i5);
            setMeasuredDimension(this.f2257f, this.g);
        }
    }

    public class d implements TypeEvaluator<PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PointF f2262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PointF f2263b;

        public d(HealthSignInStarAnimView healthSignInStarAnimView, PointF pointF, PointF pointF2) {
            this.f2262a = null;
            this.f2263b = null;
            this.f2262a = pointF;
            this.f2263b = pointF2;
        }

        @Override // android.animation.TypeEvaluator
        public PointF evaluate(float f5, PointF pointF, PointF pointF2) {
            PointF pointF3 = pointF;
            PointF pointF4 = pointF2;
            PointF pointF5 = new PointF();
            float f6 = 1.0f - f5;
            float f7 = f6 * f6;
            float f8 = f7 * f6;
            float f9 = pointF3.x * f8;
            PointF pointF6 = this.f2262a;
            float f10 = (pointF6.x * 3.0f * f5 * f7) + f9;
            PointF pointF7 = this.f2263b;
            float f11 = f5 * f5;
            float f12 = f11 * f5;
            pointF5.x = (pointF4.x * f12) + (pointF7.x * 3.0f * f11 * f6) + f10;
            pointF5.y = (pointF4.y * f12) + (pointF7.y * 3.0f * f11 * f6) + (pointF6.y * 3.0f * f5 * f7) + (pointF3.y * f8);
            return pointF5;
        }
    }

    public HealthSignInStarAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f2247f = null;
        this.g = 0;
        this.f2248h = 0;
        this.f2249i = new LinearInterpolator();
        this.f2250j = new AccelerateInterpolator();
        this.f2251k = new DecelerateInterpolator();
        this.l = new AccelerateDecelerateInterpolator();
        this.f2252m = null;
        this.f2253n = new Handler();
        this.o = false;
        this.f2254p = new b();
        this.f2247f = context;
        b();
        c();
        d();
        this.f2247f = context;
    }

    public final PointF a(int i3) {
        PointF pointF = new PointF();
        pointF.x = new Random().nextInt(this.g * 2) - (this.g / 2);
        pointF.y = new Random().nextInt((this.f2248h / 2) * i3);
        return pointF;
    }

    public final void b() {
        WindowManager windowManager = (WindowManager) this.f2247f.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.g = displayMetrics.widthPixels;
        this.f2248h = displayMetrics.heightPixels;
    }

    public final void c() {
        this.f2252m = new Interpolator[]{this.f2249i, this.f2250j, this.f2251k, this.l};
    }

    public void d() {
        new a().start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i5) {
        super.onMeasure(i3, i5);
        setMeasuredDimension(this.g, this.f2248h);
    }

    public void setRunning(boolean z4) {
        this.o = z4;
    }
}
