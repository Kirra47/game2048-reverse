package com.google.android.material.chip;

import a0.c;
import a2.g;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import q2.i;
import s2.d;
import s2.e;
import v2.f;

/* JADX INFO: loaded from: classes.dex */
public class a extends f implements Drawable.Callback, i.b {
    public static final int[] M0 = {R.attr.state_enabled};
    public static final ShapeDrawable N0 = new ShapeDrawable(new OvalShape());
    public ColorFilter A0;
    public PorterDuffColorFilter B0;
    public ColorStateList C0;
    public ColorStateList D;
    public PorterDuff.Mode D0;
    public ColorStateList E;
    public int[] E0;
    public float F;
    public boolean F0;
    public float G;
    public ColorStateList G0;
    public ColorStateList H;
    public WeakReference<InterfaceC0016a> H0;
    public float I;
    public TextUtils.TruncateAt I0;
    public ColorStateList J;
    public boolean J0;
    public CharSequence K;
    public int K0;
    public boolean L;
    public boolean L0;
    public Drawable M;
    public ColorStateList N;
    public float O;
    public boolean P;
    public boolean Q;
    public Drawable R;
    public Drawable S;
    public ColorStateList T;
    public float U;
    public CharSequence V;
    public boolean W;
    public boolean X;
    public Drawable Y;
    public ColorStateList Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public g f1906a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public g f1907b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f1908c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f1909d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f1910e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f1911f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f1912g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f1913h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f1914i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f1915j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Context f1916k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Paint f1917l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final Paint.FontMetrics f1918m0;
    public final RectF n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final PointF f1919o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final Path f1920p0;
    public final i q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f1921r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f1922s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f1923t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1924u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f1925v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f1926w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f1927x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f1928y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f1929z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0016a {
        void a();
    }

    public a(Context context, AttributeSet attributeSet, int i3, int i5) {
        super(v2.i.b(context, attributeSet, i3, i5).a());
        this.G = -1.0f;
        this.f1917l0 = new Paint(1);
        this.f1918m0 = new Paint.FontMetrics();
        this.n0 = new RectF();
        this.f1919o0 = new PointF();
        this.f1920p0 = new Path();
        this.f1929z0 = 255;
        this.D0 = PorterDuff.Mode.SRC_IN;
        this.H0 = new WeakReference<>(null);
        this.f4114f.f4132b = new n2.a(context);
        w();
        this.f1916k0 = context;
        i iVar = new i(this);
        this.q0 = iVar;
        this.K = "";
        iVar.f3742a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = M0;
        setState(iArr);
        d0(iArr);
        this.J0 = true;
        int[] iArr2 = t2.a.f3981a;
        N0.setTint(-1);
    }

    public static boolean G(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean H(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (q0()) {
            float f5 = this.f1915j0 + this.f1914i0;
            if (a0.a.b(this) == 0) {
                float f6 = rect.right - f5;
                rectF.right = f6;
                rectF.left = f6 - this.U;
            } else {
                float f7 = rect.left + f5;
                rectF.left = f7;
                rectF.right = f7 + this.U;
            }
            float fExactCenterY = rect.exactCenterY();
            float f8 = this.U;
            float f9 = fExactCenterY - (f8 / 2.0f);
            rectF.top = f9;
            rectF.bottom = f9 + f8;
        }
    }

    public final void B(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (q0()) {
            float f5 = this.f1915j0 + this.f1914i0 + this.U + this.f1913h0 + this.f1912g0;
            if (a0.a.b(this) == 0) {
                float f6 = rect.right;
                rectF.right = f6;
                rectF.left = f6 - f5;
            } else {
                int i3 = rect.left;
                rectF.left = i3;
                rectF.right = i3 + f5;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public float C() {
        if (q0()) {
            return this.f1913h0 + this.U + this.f1914i0;
        }
        return 0.0f;
    }

    public float D() {
        return this.L0 ? l() : this.G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable E() {
        Drawable drawable = this.R;
        if (drawable != 0) {
            return drawable instanceof c ? ((c) drawable).a() : drawable;
        }
        return null;
    }

    public final float F() {
        Drawable drawable = this.f1927x0 ? this.Y : this.M;
        float f5 = this.O;
        return (f5 > 0.0f || drawable == null) ? f5 : drawable.getIntrinsicWidth();
    }

    public void I() {
        InterfaceC0016a interfaceC0016a = this.H0.get();
        if (interfaceC0016a != null) {
            interfaceC0016a.a();
        }
    }

    public final boolean J(int[] iArr, int[] iArr2) {
        boolean z4;
        boolean z5;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.D;
        int iE = e(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f1921r0) : 0);
        boolean state = true;
        if (this.f1921r0 != iE) {
            this.f1921r0 = iE;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.E;
        int iE2 = e(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f1922s0) : 0);
        if (this.f1922s0 != iE2) {
            this.f1922s0 = iE2;
            zOnStateChange = true;
        }
        int iA = z.a.a(iE2, iE);
        if ((this.f1923t0 != iA) | (this.f4114f.f4133d == null)) {
            this.f1923t0 = iA;
            p(ColorStateList.valueOf(iA));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.H;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f1924u0) : 0;
        if (this.f1924u0 != colorForState) {
            this.f1924u0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.G0 == null || !t2.a.c(iArr)) ? 0 : this.G0.getColorForState(iArr, this.f1925v0);
        if (this.f1925v0 != colorForState2) {
            this.f1925v0 = colorForState2;
            if (this.F0) {
                zOnStateChange = true;
            }
        }
        d dVar = this.q0.f3746f;
        int colorForState3 = (dVar == null || (colorStateList = dVar.f3860a) == null) ? 0 : colorStateList.getColorForState(iArr, this.f1926w0);
        if (this.f1926w0 != colorForState3) {
            this.f1926w0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z4 = false;
        } else {
            for (int i3 : state2) {
                if (i3 == 16842912) {
                    z4 = true;
                    break;
                }
            }
            z4 = false;
        }
        boolean z6 = z4 && this.W;
        if (this.f1927x0 == z6 || this.Y == null) {
            z5 = false;
        } else {
            float fZ = z();
            this.f1927x0 = z6;
            if (fZ != z()) {
                zOnStateChange = true;
                z5 = true;
            } else {
                zOnStateChange = true;
                z5 = false;
            }
        }
        ColorStateList colorStateList5 = this.C0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f1928y0) : 0;
        if (this.f1928y0 != colorForState4) {
            this.f1928y0 = colorForState4;
            this.B0 = m2.a.a(this, this.C0, this.D0);
        } else {
            state = zOnStateChange;
        }
        if (H(this.M)) {
            state |= this.M.setState(iArr);
        }
        if (H(this.Y)) {
            state |= this.Y.setState(iArr);
        }
        if (H(this.R)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.R.setState(iArr3);
        }
        int[] iArr4 = t2.a.f3981a;
        if (H(this.S)) {
            state |= this.S.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z5) {
            I();
        }
        return state;
    }

    public void K(boolean z4) {
        if (this.W != z4) {
            this.W = z4;
            float fZ = z();
            if (!z4 && this.f1927x0) {
                this.f1927x0 = false;
            }
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void L(Drawable drawable) {
        if (this.Y != drawable) {
            float fZ = z();
            this.Y = drawable;
            float fZ2 = z();
            r0(this.Y);
            x(this.Y);
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void M(ColorStateList colorStateList) {
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            if (this.X && this.Y != null && this.W) {
                this.Y.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void N(boolean z4) {
        if (this.X != z4) {
            boolean zO0 = o0();
            this.X = z4;
            boolean zO02 = o0();
            if (zO0 != zO02) {
                if (zO02) {
                    x(this.Y);
                } else {
                    r0(this.Y);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void O(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            onStateChange(getState());
        }
    }

    @Deprecated
    public void P(float f5) {
        if (this.G != f5) {
            this.G = f5;
            this.f4114f.f4131a = this.f4114f.f4131a.e(f5);
            invalidateSelf();
        }
    }

    public void Q(float f5) {
        if (this.f1915j0 != f5) {
            this.f1915j0 = f5;
            invalidateSelf();
            I();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.android.material.chip.a, v2.f] */
    public void R(Drawable drawable) {
        ?? A;
        Object obj = this.M;
        if (obj != null) {
            boolean z4 = obj instanceof c;
            A = obj;
            if (z4) {
                A = ((c) obj).a();
            }
        } else {
            A = 0;
        }
        if (A != drawable) {
            float fZ = z();
            this.M = drawable != null ? a0.a.g(drawable).mutate() : null;
            float fZ2 = z();
            r0(A);
            if (p0()) {
                x(this.M);
            }
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void S(float f5) {
        if (this.O != f5) {
            float fZ = z();
            this.O = f5;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void T(ColorStateList colorStateList) {
        this.P = true;
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (p0()) {
                this.M.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void U(boolean z4) {
        if (this.L != z4) {
            boolean zP0 = p0();
            this.L = z4;
            boolean zP02 = p0();
            if (zP0 != zP02) {
                if (zP02) {
                    x(this.M);
                } else {
                    r0(this.M);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void V(float f5) {
        if (this.F != f5) {
            this.F = f5;
            invalidateSelf();
            I();
        }
    }

    public void W(float f5) {
        if (this.f1908c0 != f5) {
            this.f1908c0 = f5;
            invalidateSelf();
            I();
        }
    }

    public void X(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (this.L0) {
                t(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void Y(float f5) {
        if (this.I != f5) {
            this.I = f5;
            this.f1917l0.setStrokeWidth(f5);
            if (this.L0) {
                this.f4114f.l = f5;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public void Z(Drawable drawable) {
        Drawable drawableE = E();
        if (drawableE != drawable) {
            float fC = C();
            this.R = drawable != null ? a0.a.g(drawable).mutate() : null;
            int[] iArr = t2.a.f3981a;
            this.S = new RippleDrawable(t2.a.b(this.J), this.R, N0);
            float fC2 = C();
            r0(drawableE);
            if (q0()) {
                x(this.R);
            }
            invalidateSelf();
            if (fC != fC2) {
                I();
            }
        }
    }

    @Override // q2.i.b
    public void a() {
        I();
        invalidateSelf();
    }

    public void a0(float f5) {
        if (this.f1914i0 != f5) {
            this.f1914i0 = f5;
            invalidateSelf();
            if (q0()) {
                I();
            }
        }
    }

    public void b0(float f5) {
        if (this.U != f5) {
            this.U = f5;
            invalidateSelf();
            if (q0()) {
                I();
            }
        }
    }

    public void c0(float f5) {
        if (this.f1913h0 != f5) {
            this.f1913h0 = f5;
            invalidateSelf();
            if (q0()) {
                I();
            }
        }
    }

    public boolean d0(int[] iArr) {
        if (Arrays.equals(this.E0, iArr)) {
            return false;
        }
        this.E0 = iArr;
        if (q0()) {
            return J(getState(), iArr);
        }
        return false;
    }

    @Override // v2.f, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i3;
        int iSaveLayerAlpha;
        int i5;
        int i6;
        int i7;
        int i8;
        int iSave;
        float f5;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i3 = this.f1929z0) == 0) {
            return;
        }
        if (i3 < 255) {
            float f6 = bounds.left;
            float f7 = bounds.top;
            float f8 = bounds.right;
            float f9 = bounds.bottom;
            iSaveLayerAlpha = Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f6, f7, f8, f9, i3) : canvas.saveLayerAlpha(f6, f7, f8, f9, i3, 31);
        } else {
            iSaveLayerAlpha = 0;
        }
        if (!this.L0) {
            this.f1917l0.setColor(this.f1921r0);
            this.f1917l0.setStyle(Paint.Style.FILL);
            this.n0.set(bounds);
            canvas.drawRoundRect(this.n0, D(), D(), this.f1917l0);
        }
        if (!this.L0) {
            this.f1917l0.setColor(this.f1922s0);
            this.f1917l0.setStyle(Paint.Style.FILL);
            Paint paint = this.f1917l0;
            ColorFilter colorFilter = this.A0;
            if (colorFilter == null) {
                colorFilter = this.B0;
            }
            paint.setColorFilter(colorFilter);
            this.n0.set(bounds);
            canvas.drawRoundRect(this.n0, D(), D(), this.f1917l0);
        }
        if (this.L0) {
            super.draw(canvas);
        }
        if (this.I > 0.0f && !this.L0) {
            this.f1917l0.setColor(this.f1924u0);
            this.f1917l0.setStyle(Paint.Style.STROKE);
            if (!this.L0) {
                Paint paint2 = this.f1917l0;
                ColorFilter colorFilter2 = this.A0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.B0;
                }
                paint2.setColorFilter(colorFilter2);
            }
            RectF rectF = this.n0;
            float f10 = bounds.left;
            float f11 = this.I / 2.0f;
            rectF.set(f10 + f11, bounds.top + f11, bounds.right - f11, bounds.bottom - f11);
            float f12 = this.G - (this.I / 2.0f);
            canvas.drawRoundRect(this.n0, f12, f12, this.f1917l0);
        }
        this.f1917l0.setColor(this.f1925v0);
        this.f1917l0.setStyle(Paint.Style.FILL);
        this.n0.set(bounds);
        if (this.L0) {
            c(new RectF(bounds), this.f1920p0);
            i5 = 0;
            g(canvas, this.f1917l0, this.f1920p0, this.f4114f.f4131a, h());
        } else {
            canvas.drawRoundRect(this.n0, D(), D(), this.f1917l0);
            i5 = 0;
        }
        if (p0()) {
            y(bounds, this.n0);
            RectF rectF2 = this.n0;
            float f13 = rectF2.left;
            float f14 = rectF2.top;
            canvas.translate(f13, f14);
            this.M.setBounds(i5, i5, (int) this.n0.width(), (int) this.n0.height());
            this.M.draw(canvas);
            canvas.translate(-f13, -f14);
        }
        if (o0()) {
            y(bounds, this.n0);
            RectF rectF3 = this.n0;
            float f15 = rectF3.left;
            float f16 = rectF3.top;
            canvas.translate(f15, f16);
            this.Y.setBounds(i5, i5, (int) this.n0.width(), (int) this.n0.height());
            this.Y.draw(canvas);
            canvas.translate(-f15, -f16);
        }
        if (!this.J0 || this.K == null) {
            i6 = iSaveLayerAlpha;
            i7 = 255;
            i8 = 0;
        } else {
            PointF pointF = this.f1919o0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            if (this.K != null) {
                float fZ = z() + this.f1908c0 + this.f1911f0;
                if (a0.a.b(this) == 0) {
                    pointF.x = bounds.left + fZ;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fZ;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                this.q0.f3742a.getFontMetrics(this.f1918m0);
                Paint.FontMetrics fontMetrics = this.f1918m0;
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            RectF rectF4 = this.n0;
            rectF4.setEmpty();
            if (this.K != null) {
                float fZ2 = z() + this.f1908c0 + this.f1911f0;
                float fC = C() + this.f1915j0 + this.f1912g0;
                if (a0.a.b(this) == 0) {
                    rectF4.left = bounds.left + fZ2;
                    f5 = bounds.right - fC;
                } else {
                    rectF4.left = bounds.left + fC;
                    f5 = bounds.right - fZ2;
                }
                rectF4.right = f5;
                rectF4.top = bounds.top;
                rectF4.bottom = bounds.bottom;
            }
            i iVar = this.q0;
            if (iVar.f3746f != null) {
                iVar.f3742a.drawableState = getState();
                i iVar2 = this.q0;
                iVar2.f3746f.c(this.f1916k0, iVar2.f3742a, iVar2.f3743b);
            }
            this.q0.f3742a.setTextAlign(align);
            boolean z4 = Math.round(this.q0.a(this.K.toString())) > Math.round(this.n0.width());
            if (z4) {
                iSave = canvas.save();
                canvas.clipRect(this.n0);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.K;
            if (z4 && this.I0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.q0.f3742a, this.n0.width(), this.I0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF2 = this.f1919o0;
            i8 = 0;
            i7 = 255;
            i6 = iSaveLayerAlpha;
            canvas.drawText(charSequence, 0, length, pointF2.x, pointF2.y, this.q0.f3742a);
            if (z4) {
                canvas.restoreToCount(iSave);
            }
        }
        if (q0()) {
            A(bounds, this.n0);
            RectF rectF5 = this.n0;
            float f17 = rectF5.left;
            float f18 = rectF5.top;
            canvas.translate(f17, f18);
            this.R.setBounds(i8, i8, (int) this.n0.width(), (int) this.n0.height());
            int[] iArr = t2.a.f3981a;
            this.S.setBounds(this.R.getBounds());
            this.S.jumpToCurrentState();
            this.S.draw(canvas);
            canvas.translate(-f17, -f18);
        }
        if (this.f1929z0 < i7) {
            canvas.restoreToCount(i6);
        }
    }

    public void e0(ColorStateList colorStateList) {
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (q0()) {
                this.R.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void f0(boolean z4) {
        if (this.Q != z4) {
            boolean zQ0 = q0();
            this.Q = z4;
            boolean zQ02 = q0();
            if (zQ0 != zQ02) {
                if (zQ02) {
                    x(this.R);
                } else {
                    r0(this.R);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void g0(float f5) {
        if (this.f1910e0 != f5) {
            float fZ = z();
            this.f1910e0 = f5;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1929z0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.A0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.F;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(C() + this.q0.a(this.K.toString()) + z() + this.f1908c0 + this.f1911f0 + this.f1912g0 + this.f1915j0), this.K0);
    }

    @Override // v2.f, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // v2.f, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.L0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.F, this.G);
        } else {
            outline.setRoundRect(bounds, this.G);
        }
        outline.setAlpha(this.f1929z0 / 255.0f);
    }

    public void h0(float f5) {
        if (this.f1909d0 != f5) {
            float fZ = z();
            this.f1909d0 = f5;
            float fZ2 = z();
            invalidateSelf();
            if (fZ != fZ2) {
                I();
            }
        }
    }

    public void i0(ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            this.G0 = this.F0 ? t2.a.b(colorStateList) : null;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // v2.f, android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        if (G(this.D) || G(this.E) || G(this.H)) {
            return true;
        }
        if (this.F0 && G(this.G0)) {
            return true;
        }
        d dVar = this.q0.f3746f;
        if ((dVar == null || (colorStateList = dVar.f3860a) == null || !colorStateList.isStateful()) ? false : true) {
            return true;
        }
        return (this.X && this.Y != null && this.W) || H(this.M) || H(this.Y) || G(this.C0);
    }

    public void j0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.K, charSequence)) {
            return;
        }
        this.K = charSequence;
        this.q0.f3744d = true;
        invalidateSelf();
        I();
    }

    public void k0(d dVar) {
        i iVar = this.q0;
        Context context = this.f1916k0;
        if (iVar.f3746f != dVar) {
            iVar.f3746f = dVar;
            if (dVar != null) {
                TextPaint textPaint = iVar.f3742a;
                androidx.activity.result.d dVar2 = iVar.f3743b;
                dVar.a();
                dVar.d(textPaint, dVar.f3870n);
                dVar.b(context, new e(dVar, textPaint, dVar2));
                i.b bVar = iVar.f3745e.get();
                if (bVar != null) {
                    iVar.f3742a.drawableState = bVar.getState();
                }
                dVar.c(context, iVar.f3742a, iVar.f3743b);
                iVar.f3744d = true;
            }
            i.b bVar2 = iVar.f3745e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void l0(float f5) {
        if (this.f1912g0 != f5) {
            this.f1912g0 = f5;
            invalidateSelf();
            I();
        }
    }

    public void m0(float f5) {
        if (this.f1911f0 != f5) {
            this.f1911f0 = f5;
            invalidateSelf();
            I();
        }
    }

    public void n0(boolean z4) {
        if (this.F0 != z4) {
            this.F0 = z4;
            this.G0 = z4 ? t2.a.b(this.J) : null;
            onStateChange(getState());
        }
    }

    public final boolean o0() {
        return this.X && this.Y != null && this.f1927x0;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i3) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i3);
        if (p0()) {
            zOnLayoutDirectionChanged |= a0.a.c(this.M, i3);
        }
        if (o0()) {
            zOnLayoutDirectionChanged |= a0.a.c(this.Y, i3);
        }
        if (q0()) {
            zOnLayoutDirectionChanged |= a0.a.c(this.R, i3);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i3) {
        boolean zOnLevelChange = super.onLevelChange(i3);
        if (p0()) {
            zOnLevelChange |= this.M.setLevel(i3);
        }
        if (o0()) {
            zOnLevelChange |= this.Y.setLevel(i3);
        }
        if (q0()) {
            zOnLevelChange |= this.R.setLevel(i3);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // v2.f, android.graphics.drawable.Drawable, q2.i.b
    public boolean onStateChange(int[] iArr) {
        if (this.L0) {
            super.onStateChange(iArr);
        }
        return J(iArr, this.E0);
    }

    public final boolean p0() {
        return this.L && this.M != null;
    }

    public final boolean q0() {
        return this.Q && this.R != null;
    }

    public final void r0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j3);
        }
    }

    @Override // v2.f, android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (this.f1929z0 != i3) {
            this.f1929z0 = i3;
            invalidateSelf();
        }
    }

    @Override // v2.f, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.A0 != colorFilter) {
            this.A0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // v2.f, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.C0 != colorStateList) {
            this.C0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // v2.f, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.D0 != mode) {
            this.D0 = mode;
            this.B0 = m2.a.a(this, this.C0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        boolean visible = super.setVisible(z4, z5);
        if (p0()) {
            visible |= this.M.setVisible(z4, z5);
        }
        if (o0()) {
            visible |= this.Y.setVisible(z4, z5);
        }
        if (q0()) {
            visible |= this.R.setVisible(z4, z5);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void x(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        a0.a.c(drawable, a0.a.b(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.R) {
            if (drawable.isStateful()) {
                drawable.setState(this.E0);
            }
            drawable.setTintList(this.T);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.M;
        if (drawable == drawable2 && this.P) {
            drawable2.setTintList(this.N);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a A[PHI: r1
      0x006a: PHI (r1v3 float) = (r1v2 float), (r1v2 float), (r1v12 float) binds: [B:15:0x003f, B:16:0x0041, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(Rect rect, RectF rectF) {
        float intrinsicHeight;
        rectF.setEmpty();
        if (p0() || o0()) {
            float f5 = this.f1908c0 + this.f1909d0;
            float F = F();
            if (a0.a.b(this) == 0) {
                float f6 = rect.left + f5;
                rectF.left = f6;
                rectF.right = f6 + F;
            } else {
                float f7 = rect.right - f5;
                rectF.right = f7;
                rectF.left = f7 - F;
            }
            Drawable drawable = this.f1927x0 ? this.Y : this.M;
            float fCeil = this.O;
            if (fCeil > 0.0f || drawable == null) {
                intrinsicHeight = fCeil;
            } else {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f1916k0.getResources().getDisplayMetrics()));
                if (drawable.getIntrinsicHeight() <= fCeil) {
                    intrinsicHeight = drawable.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (intrinsicHeight / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + intrinsicHeight;
        }
    }

    public float z() {
        if (!p0() && !o0()) {
            return 0.0f;
        }
        return F() + this.f1909d0 + this.f1910e0;
    }
}
