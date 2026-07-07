package v2;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;
import v2.i;
import v2.j;
import v2.l;

/* JADX INFO: loaded from: classes.dex */
public class f extends Drawable implements a0.b, m {
    public static final String B = f.class.getSimpleName();
    public static final Paint C = new Paint(1);
    public boolean A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f4114f;
    public final l.f[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l.f[] f4115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BitSet f4116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f4118k;
    public final Path l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Path f4119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f4120n;
    public final RectF o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Region f4121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Region f4122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i f4123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f4124s;
    public final Paint t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final u2.a f4125u;
    public final j.b v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final j f4126w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public PorterDuffColorFilter f4127x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PorterDuffColorFilter f4128y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f4129z;

    public class a implements j.b {
        public a() {
        }
    }

    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f4131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public n2.a f4132b;
        public ColorFilter c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f4133d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f4134e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f4135f;
        public ColorStateList g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f4136h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f4137i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f4138j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f4139k;
        public float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f4140m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f4141n;
        public float o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f4142p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f4143q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f4144r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f4145s;
        public int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f4146u;
        public Paint.Style v;

        public b(b bVar) {
            this.f4133d = null;
            this.f4134e = null;
            this.f4135f = null;
            this.g = null;
            this.f4136h = PorterDuff.Mode.SRC_IN;
            this.f4137i = null;
            this.f4138j = 1.0f;
            this.f4139k = 1.0f;
            this.f4140m = 255;
            this.f4141n = 0.0f;
            this.o = 0.0f;
            this.f4142p = 0.0f;
            this.f4143q = 0;
            this.f4144r = 0;
            this.f4145s = 0;
            this.t = 0;
            this.f4146u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f4131a = bVar.f4131a;
            this.f4132b = bVar.f4132b;
            this.l = bVar.l;
            this.c = bVar.c;
            this.f4133d = bVar.f4133d;
            this.f4134e = bVar.f4134e;
            this.f4136h = bVar.f4136h;
            this.g = bVar.g;
            this.f4140m = bVar.f4140m;
            this.f4138j = bVar.f4138j;
            this.f4145s = bVar.f4145s;
            this.f4143q = bVar.f4143q;
            this.f4146u = bVar.f4146u;
            this.f4139k = bVar.f4139k;
            this.f4141n = bVar.f4141n;
            this.o = bVar.o;
            this.f4142p = bVar.f4142p;
            this.f4144r = bVar.f4144r;
            this.t = bVar.t;
            this.f4135f = bVar.f4135f;
            this.v = bVar.v;
            if (bVar.f4137i != null) {
                this.f4137i = new Rect(bVar.f4137i);
            }
        }

        public b(i iVar, n2.a aVar) {
            this.f4133d = null;
            this.f4134e = null;
            this.f4135f = null;
            this.g = null;
            this.f4136h = PorterDuff.Mode.SRC_IN;
            this.f4137i = null;
            this.f4138j = 1.0f;
            this.f4139k = 1.0f;
            this.f4140m = 255;
            this.f4141n = 0.0f;
            this.o = 0.0f;
            this.f4142p = 0.0f;
            this.f4143q = 0;
            this.f4144r = 0;
            this.f4145s = 0;
            this.t = 0;
            this.f4146u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f4131a = iVar;
            this.f4132b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f(this);
            fVar.f4117j = true;
            return fVar;
        }
    }

    public f() {
        this(new i());
    }

    public f(b bVar) {
        this.g = new l.f[4];
        this.f4115h = new l.f[4];
        this.f4116i = new BitSet(8);
        this.f4118k = new Matrix();
        this.l = new Path();
        this.f4119m = new Path();
        this.f4120n = new RectF();
        this.o = new RectF();
        this.f4121p = new Region();
        this.f4122q = new Region();
        Paint paint = new Paint(1);
        this.f4124s = paint;
        Paint paint2 = new Paint(1);
        this.t = paint2;
        this.f4125u = new u2.a();
        this.f4126w = Looper.getMainLooper().getThread() == Thread.currentThread() ? j.a.f4175a : new j();
        this.f4129z = new RectF();
        this.A = true;
        this.f4114f = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = C;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        v();
        u(getState());
        this.v = new a();
    }

    public f(i iVar) {
        this(new b(iVar, null));
    }

    public final void b(RectF rectF, Path path) {
        c(rectF, path);
        if (this.f4114f.f4138j != 1.0f) {
            this.f4118k.reset();
            Matrix matrix = this.f4118k;
            float f5 = this.f4114f.f4138j;
            matrix.setScale(f5, f5, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f4118k);
        }
        path.computeBounds(this.f4129z, true);
    }

    public final void c(RectF rectF, Path path) {
        j jVar = this.f4126w;
        b bVar = this.f4114f;
        jVar.a(bVar.f4131a, bVar.f4139k, rectF, this.v, path);
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z4) {
        int color;
        int iE;
        if (colorStateList == null || mode == null) {
            return (!z4 || (iE = e((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iE, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z4) {
            colorForState = e(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        boolean z4;
        this.f4124s.setColorFilter(this.f4127x);
        int alpha = this.f4124s.getAlpha();
        Paint paint = this.f4124s;
        int i3 = this.f4114f.f4140m;
        paint.setAlpha(((i3 + (i3 >>> 7)) * alpha) >>> 8);
        this.t.setColorFilter(this.f4128y);
        this.t.setStrokeWidth(this.f4114f.l);
        int alpha2 = this.t.getAlpha();
        Paint paint2 = this.t;
        int i5 = this.f4114f.f4140m;
        paint2.setAlpha(((i5 + (i5 >>> 7)) * alpha2) >>> 8);
        if (this.f4117j) {
            float f5 = -k();
            i iVar = this.f4114f.f4131a;
            Objects.requireNonNull(iVar);
            i.b bVar = new i.b(iVar);
            c bVar2 = iVar.f4151e;
            if (!(bVar2 instanceof g)) {
                bVar2 = new v2.b(f5, bVar2);
            }
            bVar.f4160e = bVar2;
            c bVar3 = iVar.f4152f;
            if (!(bVar3 instanceof g)) {
                bVar3 = new v2.b(f5, bVar3);
            }
            bVar.f4161f = bVar3;
            c bVar4 = iVar.f4153h;
            if (!(bVar4 instanceof g)) {
                bVar4 = new v2.b(f5, bVar4);
            }
            bVar.f4162h = bVar4;
            c bVar5 = iVar.g;
            if (!(bVar5 instanceof g)) {
                bVar5 = new v2.b(f5, bVar5);
            }
            bVar.g = bVar5;
            i iVarA = bVar.a();
            this.f4123r = iVarA;
            j jVar = this.f4126w;
            float f6 = this.f4114f.f4139k;
            this.o.set(h());
            float fK = k();
            this.o.inset(fK, fK);
            jVar.a(iVarA, f6, this.o, null, this.f4119m);
            b(h(), this.l);
            this.f4117j = false;
        }
        b bVar6 = this.f4114f;
        int i6 = bVar6.f4143q;
        if (i6 == 1 || bVar6.f4144r <= 0) {
            z4 = false;
        } else {
            if (i6 != 2) {
                if ((bVar6.f4131a.d(h()) || this.l.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true) {
                }
            }
            z4 = true;
        }
        if (z4) {
            canvas.save();
            canvas.translate(i(), j());
            if (this.A) {
                int iWidth = (int) (this.f4129z.width() - getBounds().width());
                int iHeight = (int) (this.f4129z.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f4114f.f4144r * 2) + ((int) this.f4129z.width()) + iWidth, (this.f4114f.f4144r * 2) + ((int) this.f4129z.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f7 = (getBounds().left - this.f4114f.f4144r) - iWidth;
                float f8 = (getBounds().top - this.f4114f.f4144r) - iHeight;
                canvas2.translate(-f7, -f8);
                f(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f7, f8, (Paint) null);
                bitmapCreateBitmap.recycle();
            } else {
                f(canvas);
            }
            canvas.restore();
        }
        b bVar7 = this.f4114f;
        Paint.Style style = bVar7.v;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            g(canvas, this.f4124s, this.l, bVar7.f4131a, h());
        }
        if (m()) {
            Paint paint3 = this.t;
            Path path = this.f4119m;
            i iVar2 = this.f4123r;
            this.o.set(h());
            float fK2 = k();
            this.o.inset(fK2, fK2);
            g(canvas, paint3, path, iVar2, this.o);
        }
        this.f4124s.setAlpha(alpha);
        this.t.setAlpha(alpha2);
    }

    public int e(int i3) {
        b bVar = this.f4114f;
        float f5 = bVar.o + bVar.f4142p + bVar.f4141n;
        n2.a aVar = bVar.f4132b;
        if (aVar == null || !aVar.f3473a) {
            return i3;
        }
        if (!(z.a.c(i3, 255) == aVar.c)) {
            return i3;
        }
        float fMin = 0.0f;
        if (aVar.f3475d > 0.0f && f5 > 0.0f) {
            fMin = Math.min(((((float) Math.log1p(f5 / r3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return z.a.c(e.N(z.a.c(i3, 255), aVar.f3474b, fMin), Color.alpha(i3));
    }

    public final void f(Canvas canvas) {
        if (this.f4116i.cardinality() > 0) {
            Log.w(B, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f4114f.f4145s != 0) {
            canvas.drawPath(this.l, this.f4125u.f4071a);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            l.f fVar = this.g[i3];
            u2.a aVar = this.f4125u;
            int i5 = this.f4114f.f4144r;
            Matrix matrix = l.f.f4193a;
            fVar.a(matrix, aVar, i5, canvas);
            this.f4115h[i3].a(matrix, this.f4125u, this.f4114f.f4144r, canvas);
        }
        if (this.A) {
            int i6 = i();
            int iJ = j();
            canvas.translate(-i6, -iJ);
            canvas.drawPath(this.l, C);
            canvas.translate(i6, iJ);
        }
    }

    public final void g(Canvas canvas, Paint paint, Path path, i iVar, RectF rectF) {
        if (!iVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = iVar.f4152f.a(rectF) * this.f4114f.f4139k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f4114f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.f4114f;
        if (bVar.f4143q == 2) {
            return;
        }
        if (bVar.f4131a.d(h())) {
            outline.setRoundRect(getBounds(), l() * this.f4114f.f4139k);
            return;
        }
        b(h(), this.l);
        if (this.l.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(this.l);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f4114f.f4137i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f4121p.set(getBounds());
        b(h(), this.l);
        this.f4122q.setPath(this.l, this.f4121p);
        this.f4121p.op(this.f4122q, Region.Op.DIFFERENCE);
        return this.f4121p;
    }

    public RectF h() {
        this.f4120n.set(getBounds());
        return this.f4120n;
    }

    public int i() {
        return (int) (Math.sin(Math.toRadians(r0.t)) * ((double) this.f4114f.f4145s));
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f4117j = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f4114f.g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f4114f.f4135f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f4114f.f4134e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f4114f.f4133d) != null && colorStateList4.isStateful())));
    }

    public int j() {
        return (int) (Math.cos(Math.toRadians(r0.t)) * ((double) this.f4114f.f4145s));
    }

    public final float k() {
        if (m()) {
            return this.t.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public float l() {
        return this.f4114f.f4131a.f4151e.a(h());
    }

    public final boolean m() {
        Paint.Style style = this.f4114f.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.t.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f4114f = new b(this.f4114f);
        return this;
    }

    public void n(Context context) {
        this.f4114f.f4132b = new n2.a(context);
        w();
    }

    public void o(float f5) {
        b bVar = this.f4114f;
        if (bVar.o != f5) {
            bVar.o = f5;
            w();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f4117j = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, q2.i.b
    public boolean onStateChange(int[] iArr) {
        boolean z4 = u(iArr) || v();
        if (z4) {
            invalidateSelf();
        }
        return z4;
    }

    public void p(ColorStateList colorStateList) {
        b bVar = this.f4114f;
        if (bVar.f4133d != colorStateList) {
            bVar.f4133d = colorStateList;
            onStateChange(getState());
        }
    }

    public void q(float f5) {
        b bVar = this.f4114f;
        if (bVar.f4139k != f5) {
            bVar.f4139k = f5;
            this.f4117j = true;
            invalidateSelf();
        }
    }

    public void r(float f5, int i3) {
        this.f4114f.l = f5;
        invalidateSelf();
        t(ColorStateList.valueOf(i3));
    }

    public void s(float f5, ColorStateList colorStateList) {
        this.f4114f.l = f5;
        invalidateSelf();
        t(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        b bVar = this.f4114f;
        if (bVar.f4140m != i3) {
            bVar.f4140m = i3;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4114f.c = colorFilter;
        super.invalidateSelf();
    }

    @Override // v2.m
    public void setShapeAppearanceModel(i iVar) {
        this.f4114f.f4131a = iVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        setTintList(ColorStateList.valueOf(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4114f.g = colorStateList;
        v();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f4114f;
        if (bVar.f4136h != mode) {
            bVar.f4136h = mode;
            v();
            super.invalidateSelf();
        }
    }

    public void t(ColorStateList colorStateList) {
        b bVar = this.f4114f;
        if (bVar.f4134e != colorStateList) {
            bVar.f4134e = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean u(int[] iArr) {
        boolean z4;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f4114f.f4133d == null || color2 == (colorForState2 = this.f4114f.f4133d.getColorForState(iArr, (color2 = this.f4124s.getColor())))) {
            z4 = false;
        } else {
            this.f4124s.setColor(colorForState2);
            z4 = true;
        }
        if (this.f4114f.f4134e == null || color == (colorForState = this.f4114f.f4134e.getColorForState(iArr, (color = this.t.getColor())))) {
            return z4;
        }
        this.t.setColor(colorForState);
        return true;
    }

    public final boolean v() {
        PorterDuffColorFilter porterDuffColorFilter = this.f4127x;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f4128y;
        b bVar = this.f4114f;
        this.f4127x = d(bVar.g, bVar.f4136h, this.f4124s, true);
        b bVar2 = this.f4114f;
        this.f4128y = d(bVar2.f4135f, bVar2.f4136h, this.t, false);
        b bVar3 = this.f4114f;
        if (bVar3.f4146u) {
            this.f4125u.a(bVar3.g.getColorForState(getState(), 0));
        }
        return (Objects.equals(porterDuffColorFilter, this.f4127x) && Objects.equals(porterDuffColorFilter2, this.f4128y)) ? false : true;
    }

    public final void w() {
        b bVar = this.f4114f;
        float f5 = bVar.o + bVar.f4142p;
        bVar.f4144r = (int) Math.ceil(0.75f * f5);
        this.f4114f.f4145s = (int) Math.ceil(f5 * 0.25f);
        v();
        super.invalidateSelf();
    }
}
