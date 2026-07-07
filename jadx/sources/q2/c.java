package q2;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import e0.d;
import g0.q;
import java.util.Objects;
import java.util.WeakHashMap;
import q2.h;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public float A;
    public float B;
    public int[] C;
    public boolean D;
    public final TextPaint E;
    public final TextPaint F;
    public TimeInterpolator G;
    public TimeInterpolator H;
    public float I;
    public float J;
    public float K;
    public ColorStateList L;
    public float M;
    public StaticLayout N;
    public float O;
    public float P;
    public CharSequence Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3684b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f3685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f3686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f3687f;
    public int g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3688h = 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3689i = 15.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3690j = 15.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f3691k;
    public ColorStateList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3693n;
    public float o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Typeface f3697s;
    public Typeface t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f3698u;
    public s2.a v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f3699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f3700x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3701y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Bitmap f3702z;

    public c(View view) {
        this.f3683a = view;
        TextPaint textPaint = new TextPaint(129);
        this.E = textPaint;
        this.F = new TextPaint(textPaint);
        this.f3686e = new Rect();
        this.f3685d = new Rect();
        this.f3687f = new RectF();
    }

    public static int a(int i3, int i5, float f5) {
        float f6 = 1.0f - f5;
        return Color.argb((int) ((Color.alpha(i5) * f5) + (Color.alpha(i3) * f6)), (int) ((Color.red(i5) * f5) + (Color.red(i3) * f6)), (int) ((Color.green(i5) * f5) + (Color.green(i3) * f6)), (int) ((Color.blue(i5) * f5) + (Color.blue(i3) * f6)));
    }

    public static float i(float f5, float f6, float f7, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f7 = timeInterpolator.getInterpolation(f7);
        }
        TimeInterpolator timeInterpolator2 = a2.a.f38a;
        return androidx.activity.result.a.d(f6, f5, f7, f5);
    }

    public static boolean l(Rect rect, int i3, int i5, int i6, int i7) {
        return rect.left == i3 && rect.top == i5 && rect.right == i6 && rect.bottom == i7;
    }

    public float b() {
        if (this.f3699w == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.F;
        textPaint.setTextSize(this.f3690j);
        textPaint.setTypeface(this.f3697s);
        textPaint.setLetterSpacing(this.M);
        TextPaint textPaint2 = this.F;
        CharSequence charSequence = this.f3699w;
        return textPaint2.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(CharSequence charSequence) {
        View view = this.f3683a;
        WeakHashMap<View, q> weakHashMap = g0.o.f2931a;
        return ((d.c) (view.getLayoutDirection() == 1 ? e0.d.f2613d : e0.d.c)).b(charSequence, 0, charSequence.length());
    }

    public final void d(float f5) {
        TextPaint textPaint;
        int iG;
        TextPaint textPaint2;
        this.f3687f.left = i(this.f3685d.left, this.f3686e.left, f5, this.G);
        this.f3687f.top = i(this.f3692m, this.f3693n, f5, this.G);
        this.f3687f.right = i(this.f3685d.right, this.f3686e.right, f5, this.G);
        this.f3687f.bottom = i(this.f3685d.bottom, this.f3686e.bottom, f5, this.G);
        this.f3695q = i(this.o, this.f3694p, f5, this.G);
        this.f3696r = i(this.f3692m, this.f3693n, f5, this.G);
        p(i(this.f3689i, this.f3690j, f5, this.H));
        TimeInterpolator timeInterpolator = a2.a.f39b;
        this.O = 1.0f - i(0.0f, 1.0f, 1.0f - f5, timeInterpolator);
        View view = this.f3683a;
        WeakHashMap<View, q> weakHashMap = g0.o.f2931a;
        view.postInvalidateOnAnimation();
        this.P = i(1.0f, 0.0f, f5, timeInterpolator);
        this.f3683a.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.l;
        ColorStateList colorStateList2 = this.f3691k;
        if (colorStateList != colorStateList2) {
            textPaint = this.E;
            iG = a(h(colorStateList2), g(), f5);
        } else {
            textPaint = this.E;
            iG = g();
        }
        textPaint.setColor(iG);
        float fI = this.M;
        if (fI != 0.0f) {
            textPaint2 = this.E;
            fI = i(0.0f, fI, f5, timeInterpolator);
        } else {
            textPaint2 = this.E;
        }
        textPaint2.setLetterSpacing(fI);
        this.E.setShadowLayer(i(0.0f, this.I, f5, null), i(0.0f, this.J, f5, null), i(0.0f, this.K, f5, null), a(h(null), h(this.L), f5));
        this.f3683a.postInvalidateOnAnimation();
    }

    public final void e(float f5) {
        boolean z4;
        float f6;
        StaticLayout staticLayoutA;
        if (this.f3699w == null) {
            return;
        }
        float fWidth = this.f3686e.width();
        float fWidth2 = this.f3685d.width();
        if (Math.abs(f5 - this.f3690j) < 0.001f) {
            f6 = this.f3690j;
            this.A = 1.0f;
            Typeface typeface = this.f3698u;
            Typeface typeface2 = this.f3697s;
            if (typeface != typeface2) {
                this.f3698u = typeface2;
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            float f7 = this.f3689i;
            Typeface typeface3 = this.f3698u;
            Typeface typeface4 = this.t;
            if (typeface3 != typeface4) {
                this.f3698u = typeface4;
                z4 = true;
            } else {
                z4 = false;
            }
            if (Math.abs(f5 - f7) < 0.001f) {
                this.A = 1.0f;
            } else {
                this.A = f5 / this.f3689i;
            }
            float f8 = this.f3690j / this.f3689i;
            fWidth = fWidth2 * f8 > fWidth ? Math.min(fWidth / f8, fWidth2) : fWidth2;
            f6 = f7;
        }
        if (fWidth > 0.0f) {
            z4 = this.B != f6 || this.D || z4;
            this.B = f6;
            this.D = false;
        }
        if (this.f3700x == null || z4) {
            this.E.setTextSize(this.B);
            this.E.setTypeface(this.f3698u);
            this.E.setLinearText(this.A != 1.0f);
            boolean zC = c(this.f3699w);
            this.f3701y = zC;
            try {
                h hVar = new h(this.f3699w, this.E, (int) fWidth);
                hVar.f3727i = TextUtils.TruncateAt.END;
                hVar.f3726h = zC;
                hVar.f3724e = Layout.Alignment.ALIGN_NORMAL;
                hVar.g = false;
                hVar.f3725f = 1;
                staticLayoutA = hVar.a();
            } catch (h.a e5) {
                Log.e("CollapsingTextHelper", e5.getCause().getMessage(), e5);
                staticLayoutA = null;
            }
            Objects.requireNonNull(staticLayoutA);
            this.N = staticLayoutA;
            this.f3700x = staticLayoutA.getText();
        }
    }

    public float f() {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(this.f3690j);
        textPaint.setTypeface(this.f3697s);
        textPaint.setLetterSpacing(this.M);
        return -this.F.ascent();
    }

    public int g() {
        return h(this.l);
    }

    public final int h(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.C;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public void j() {
        this.f3684b = this.f3686e.width() > 0 && this.f3686e.height() > 0 && this.f3685d.width() > 0 && this.f3685d.height() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void k() {
        float fCenterX;
        StaticLayout staticLayout;
        int i3;
        float fDescent;
        int i5;
        float fCenterX2;
        float f5;
        Bitmap bitmap;
        StaticLayout staticLayout2;
        if (this.f3683a.getHeight() <= 0 || this.f3683a.getWidth() <= 0) {
            return;
        }
        float f6 = this.B;
        e(this.f3690j);
        CharSequence charSequence = this.f3700x;
        if (charSequence != null && (staticLayout2 = this.N) != null) {
            this.Q = TextUtils.ellipsize(charSequence, this.E, staticLayout2.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.Q;
        float fMeasureText = charSequence2 != null ? this.E.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f3688h, this.f3701y ? 1 : 0);
        int i6 = absoluteGravity & 112;
        if (i6 != 48) {
            this.f3693n = i6 != 80 ? this.f3686e.centerY() - ((this.E.descent() - this.E.ascent()) / 2.0f) : this.E.ascent() + this.f3686e.bottom;
        } else {
            this.f3693n = this.f3686e.top;
        }
        int i7 = absoluteGravity & 8388615;
        if (i7 == 1) {
            fCenterX = this.f3686e.centerX();
            fMeasureText /= 2.0f;
        } else {
            if (i7 != 5) {
                this.f3694p = this.f3686e.left;
                e(this.f3689i);
                float height = this.N == null ? r1.getHeight() : 0.0f;
                CharSequence charSequence3 = this.f3700x;
                float fMeasureText2 = charSequence3 != null ? this.E.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
                staticLayout = this.N;
                if (staticLayout != null) {
                    staticLayout.getLineLeft(0);
                }
                int absoluteGravity2 = Gravity.getAbsoluteGravity(this.g, this.f3701y ? 1 : 0);
                i3 = absoluteGravity2 & 112;
                if (i3 != 48) {
                    fDescent = this.f3685d.top;
                } else {
                    if (i3 != 80) {
                        this.f3692m = this.f3685d.centerY() - (height / 2.0f);
                        i5 = absoluteGravity2 & 8388615;
                        if (i5 == 1) {
                            fCenterX2 = this.f3685d.centerX();
                            fMeasureText2 /= 2.0f;
                        } else {
                            if (i5 != 5) {
                                f5 = this.f3685d.left;
                                this.o = f5;
                                bitmap = this.f3702z;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                    this.f3702z = null;
                                }
                                e(f6);
                                View view = this.f3683a;
                                WeakHashMap<View, q> weakHashMap = g0.o.f2931a;
                                view.postInvalidateOnAnimation();
                                d(this.c);
                            }
                            fCenterX2 = this.f3685d.right;
                        }
                        f5 = fCenterX2 - fMeasureText2;
                        this.o = f5;
                        bitmap = this.f3702z;
                        if (bitmap != null) {
                        }
                        e(f6);
                        View view2 = this.f3683a;
                        WeakHashMap<View, q> weakHashMap2 = g0.o.f2931a;
                        view2.postInvalidateOnAnimation();
                        d(this.c);
                    }
                    fDescent = this.E.descent() + (this.f3685d.bottom - height);
                }
                this.f3692m = fDescent;
                i5 = absoluteGravity2 & 8388615;
                if (i5 == 1) {
                }
                f5 = fCenterX2 - fMeasureText2;
                this.o = f5;
                bitmap = this.f3702z;
                if (bitmap != null) {
                }
                e(f6);
                View view22 = this.f3683a;
                WeakHashMap<View, q> weakHashMap22 = g0.o.f2931a;
                view22.postInvalidateOnAnimation();
                d(this.c);
            }
            fCenterX = this.f3686e.right;
        }
        this.f3694p = fCenterX - fMeasureText;
        e(this.f3689i);
        if (this.N == null) {
        }
        CharSequence charSequence32 = this.f3700x;
        if (charSequence32 != null) {
        }
        staticLayout = this.N;
        if (staticLayout != null) {
        }
        int absoluteGravity22 = Gravity.getAbsoluteGravity(this.g, this.f3701y ? 1 : 0);
        i3 = absoluteGravity22 & 112;
        if (i3 != 48) {
        }
        this.f3692m = fDescent;
        i5 = absoluteGravity22 & 8388615;
        if (i5 == 1) {
        }
        f5 = fCenterX2 - fMeasureText2;
        this.o = f5;
        bitmap = this.f3702z;
        if (bitmap != null) {
        }
        e(f6);
        View view222 = this.f3683a;
        WeakHashMap<View, q> weakHashMap222 = g0.o.f2931a;
        view222.postInvalidateOnAnimation();
        d(this.c);
    }

    public void m(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            k();
        }
    }

    public void n(int i3) {
        if (this.f3688h != i3) {
            this.f3688h = i3;
            k();
        }
    }

    public void o(float f5) {
        if (f5 < 0.0f) {
            f5 = 0.0f;
        } else if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        if (f5 != this.c) {
            this.c = f5;
            d(f5);
        }
    }

    public final void p(float f5) {
        e(f5);
        View view = this.f3683a;
        WeakHashMap<View, q> weakHashMap = g0.o.f2931a;
        view.postInvalidateOnAnimation();
    }

    public void q(Typeface typeface) {
        boolean z4;
        s2.a aVar = this.v;
        boolean z5 = true;
        if (aVar != null) {
            aVar.f3845h = true;
        }
        if (this.f3697s != typeface) {
            this.f3697s = typeface;
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.t != typeface) {
            this.t = typeface;
        } else {
            z5 = false;
        }
        if (z4 || z5) {
            k();
        }
    }
}
