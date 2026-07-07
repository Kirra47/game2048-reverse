package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import g0.o;
import g0.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import v2.i;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f2022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2023b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2026f;
    public final q2.g g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a2.g f2027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a2.g f2028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Animator f2029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a2.g f2030k;
    public a2.g l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2031m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f2033p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f2034q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<e> f2035r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FloatingActionButton f2036s;
    public final u2.b t;
    public final Matrix v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ViewTreeObserver.OnPreDrawListener f2038w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final TimeInterpolator f2019x = a2.a.c;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f2020y = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f2021z = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] A = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] B = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] C = {R.attr.state_enabled};
    public static final int[] D = new int[0];
    public boolean c = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2032n = 1.0f;
    public int o = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f2037u = new Rect();

    public class a extends a2.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f5, Matrix matrix, Matrix matrix2) {
            d.this.f2032n = f5;
            matrix.getValues(this.f46a);
            matrix2.getValues(this.f47b);
            for (int i3 = 0; i3 < 9; i3++) {
                float[] fArr = this.f47b;
                float f6 = fArr[i3];
                float[] fArr2 = this.f46a;
                fArr[i3] = ((f6 - fArr2[i3]) * f5) + fArr2[i3];
            }
            this.c.setValues(this.f47b);
            return this.c;
        }
    }

    public class b extends h {
        public b(d dVar) {
            super(null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public float a() {
            return 0.0f;
        }
    }

    public class c extends h {
        public c() {
            super(null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public float a() {
            d dVar = d.this;
            return dVar.f2024d + dVar.f2025e;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.d$d, reason: collision with other inner class name */
    public class C0018d extends h {
        public C0018d() {
            super(null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public float a() {
            d dVar = d.this;
            return dVar.f2024d + dVar.f2026f;
        }
    }

    public interface e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {
        public g() {
            super(null);
        }

        @Override // com.google.android.material.floatingactionbutton.d.h
        public float a() {
            return d.this.f2024d;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2040a;

        public h(com.google.android.material.floatingactionbutton.b bVar) {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Objects.requireNonNull(d.this);
            this.f2040a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f2040a) {
                Objects.requireNonNull(d.this);
                a();
                this.f2040a = true;
            }
            d dVar = d.this;
            valueAnimator.getAnimatedFraction();
            Objects.requireNonNull(dVar);
        }
    }

    public d(FloatingActionButton floatingActionButton, u2.b bVar) {
        new RectF();
        new RectF();
        this.v = new Matrix();
        this.f2036s = floatingActionButton;
        this.t = bVar;
        q2.g gVar = new q2.g();
        this.g = gVar;
        gVar.a(f2020y, b(new C0018d()));
        gVar.a(f2021z, b(new c()));
        gVar.a(A, b(new c()));
        gVar.a(B, b(new c()));
        gVar.a(C, b(new g()));
        gVar.a(D, b(new b(this)));
        this.f2031m = floatingActionButton.getRotation();
    }

    public final AnimatorSet a(a2.g gVar, float f5, float f6, float f7) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f2036s, (Property<FloatingActionButton, Float>) View.ALPHA, f5);
        gVar.d("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f2036s, (Property<FloatingActionButton, Float>) View.SCALE_X, f6);
        gVar.d("scale").a(objectAnimatorOfFloat2);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 == 26) {
            objectAnimatorOfFloat2.setEvaluator(new p2.a(this));
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f2036s, (Property<FloatingActionButton, Float>) View.SCALE_Y, f6);
        gVar.d("scale").a(objectAnimatorOfFloat3);
        if (i3 == 26) {
            objectAnimatorOfFloat3.setEvaluator(new p2.a(this));
        }
        arrayList.add(objectAnimatorOfFloat3);
        this.v.reset();
        this.f2036s.getDrawable();
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.f2036s, new a2.e(), new a(), new Matrix(this.v));
        gVar.d("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        s.d.Y(animatorSet, arrayList);
        return animatorSet;
    }

    public final ValueAnimator b(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f2019x);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public float c() {
        throw null;
    }

    public void d(Rect rect) {
        int sizeDimension = this.f2023b ? (0 - this.f2036s.getSizeDimension()) / 2 : 0;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(this.c ? c() + this.f2026f : 0.0f));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(r0 * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public boolean e() {
        return this.f2036s.getVisibility() == 0 ? this.o == 1 : this.o != 2;
    }

    public boolean f() {
        return this.f2036s.getVisibility() != 0 ? this.o == 2 : this.o != 1;
    }

    public void g() {
        throw null;
    }

    public void h() {
        throw null;
    }

    public void i(int[] iArr) {
        throw null;
    }

    public void j(float f5, float f6, float f7) {
        throw null;
    }

    public void k() {
        ArrayList<e> arrayList = this.f2035r;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void l() {
        ArrayList<e> arrayList = this.f2035r;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public final void m(float f5) {
        this.f2032n = f5;
        Matrix matrix = this.v;
        matrix.reset();
        this.f2036s.getDrawable();
        this.f2036s.setImageMatrix(matrix);
    }

    public void n(ColorStateList colorStateList) {
        throw null;
    }

    public boolean o() {
        throw null;
    }

    public final boolean p() {
        FloatingActionButton floatingActionButton = this.f2036s;
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        return floatingActionButton.isLaidOut() && !this.f2036s.isInEditMode();
    }

    public final boolean q() {
        return !this.f2023b || this.f2036s.getSizeDimension() >= 0;
    }

    public void r() {
        throw null;
    }

    public final void s() {
        Rect rect = this.f2037u;
        d(rect);
        v2.e.m(null, "Didn't initialize content background");
        if (o()) {
            InsetDrawable insetDrawable = new InsetDrawable((Drawable) null, rect.left, rect.top, rect.right, rect.bottom);
            FloatingActionButton.b bVar = (FloatingActionButton.b) this.t;
            Objects.requireNonNull(bVar);
            super/*android.widget.ImageButton*/.setBackgroundDrawable(insetDrawable);
        } else {
            Objects.requireNonNull(this.t);
        }
        u2.b bVar2 = this.t;
        int i3 = rect.left;
        Objects.requireNonNull(FloatingActionButton.this);
        throw null;
    }
}
