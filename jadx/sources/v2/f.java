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
    public b f4100f;
    public final l.f[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l.f[] f4101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BitSet f4102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f4104k;
    public final Path l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Path f4105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RectF f4106n;
    public final RectF o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Region f4107p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Region f4108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i f4109r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f4110s;
    public final Paint t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final u2.a f4111u;
    public final j.b v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final j f4112w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public PorterDuffColorFilter f4113x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PorterDuffColorFilter f4114y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f4115z;

    public class a implements j.b {
        public a() {
        }
    }

    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f4117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public n2.a f4118b;
        public ColorFilter c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f4119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f4120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f4121f;
        public ColorStateList g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f4122h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f4123i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f4124j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f4125k;
        public float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f4126m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f4127n;
        public float o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f4128p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f4129q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f4130r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f4131s;
        public int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f4132u;
        public Paint.Style v;

        public b(b bVar) {
            this.f4119d = null;
            this.f4120e = null;
            this.f4121f = null;
            this.g = null;
            this.f4122h = PorterDuff.Mode.SRC_IN;
            this.f4123i = null;
            this.f4124j = 1.0f;
            this.f4125k = 1.0f;
            this.f4126m = 255;
            this.f4127n = 0.0f;
            this.o = 0.0f;
            this.f4128p = 0.0f;
            this.f4129q = 0;
            this.f4130r = 0;
            this.f4131s = 0;
            this.t = 0;
            this.f4132u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f4117a = bVar.f4117a;
            this.f4118b = bVar.f4118b;
            this.l = bVar.l;
            this.c = bVar.c;
            this.f4119d = bVar.f4119d;
            this.f4120e = bVar.f4120e;
            this.f4122h = bVar.f4122h;
            this.g = bVar.g;
            this.f4126m = bVar.f4126m;
            this.f4124j = bVar.f4124j;
            this.f4131s = bVar.f4131s;
            this.f4129q = bVar.f4129q;
            this.f4132u = bVar.f4132u;
            this.f4125k = bVar.f4125k;
            this.f4127n = bVar.f4127n;
            this.o = bVar.o;
            this.f4128p = bVar.f4128p;
            this.f4130r = bVar.f4130r;
            this.t = bVar.t;
            this.f4121f = bVar.f4121f;
            this.v = bVar.v;
            if (bVar.f4123i != null) {
                this.f4123i = new Rect(bVar.f4123i);
            }
        }

        public b(i iVar, n2.a aVar) {
            this.f4119d = null;
            this.f4120e = null;
            this.f4121f = null;
            this.g = null;
            this.f4122h = PorterDuff.Mode.SRC_IN;
            this.f4123i = null;
            this.f4124j = 1.0f;
            this.f4125k = 1.0f;
            this.f4126m = 255;
            this.f4127n = 0.0f;
            this.o = 0.0f;
            this.f4128p = 0.0f;
            this.f4129q = 0;
            this.f4130r = 0;
            this.f4131s = 0;
            this.t = 0;
            this.f4132u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f4117a = iVar;
            this.f4118b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f(this);
            fVar.f4103j = true;
            return fVar;
        }
    }

    public f() {
        this(new i());
    }

    public f(b bVar) {
        this.g = new l.f[4];
        this.f4101h = new l.f[4];
        this.f4102i = new BitSet(8);
        this.f4104k = new Matrix();
        this.l = new Path();
        this.f4105m = new Path();
        this.f4106n = new RectF();
        this.o = new RectF();
        this.f4107p = new Region();
        this.f4108q = new Region();
        Paint paint = new Paint(1);
        this.f4110s = paint;
        Paint paint2 = new Paint(1);
        this.t = paint2;
        this.f4111u = new u2.a();
        this.f4112w = Looper.getMainLooper().getThread() == Thread.currentThread() ? j.a.f4161a : new j();
        this.f4115z = new RectF();
        this.A = true;
        this.f4100f = bVar;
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
        if (this.f4100f.f4124j != 1.0f) {
            this.f4104k.reset();
            Matrix matrix = this.f4104k;
            float f5 = this.f4100f.f4124j;
            matrix.setScale(f5, f5, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f4104k);
        }
        path.computeBounds(this.f4115z, true);
    }

    public final void c(RectF rectF, Path path) {
        j jVar = this.f4112w;
        b bVar = this.f4100f;
        jVar.a(bVar.f4117a, bVar.f4125k, rectF, this.v, path);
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
        this.f4110s.setColorFilter(this.f4113x);
        int alpha = this.f4110s.getAlpha();
        Paint paint = this.f4110s;
        int i3 = this.f4100f.f4126m;
        paint.setAlpha(((i3 + (i3 >>> 7)) * alpha) >>> 8);
        this.t.setColorFilter(this.f4114y);
        this.t.setStrokeWidth(this.f4100f.l);
        int alpha2 = this.t.getAlpha();
        Paint paint2 = this.t;
        int i5 = this.f4100f.f4126m;
        paint2.setAlpha(((i5 + (i5 >>> 7)) * alpha2) >>> 8);
        if (this.f4103j) {
            float f5 = -k();
            i iVar = this.f4100f.f4117a;
            Objects.requireNonNull(iVar);
            i.b bVar = new i.b(iVar);
            c bVar2 = iVar.f4137e;
            if (!(bVar2 instanceof g)) {
                bVar2 = new v2.b(f5, bVar2);
            }
            bVar.f4146e = bVar2;
            c bVar3 = iVar.f4138f;
            if (!(bVar3 instanceof g)) {
                bVar3 = new v2.b(f5, bVar3);
            }
            bVar.f4147f = bVar3;
            c bVar4 = iVar.f4139h;
            if (!(bVar4 instanceof g)) {
                bVar4 = new v2.b(f5, bVar4);
            }
            bVar.f4148h = bVar4;
            c bVar5 = iVar.g;
            if (!(bVar5 instanceof g)) {
                bVar5 = new v2.b(f5, bVar5);
            }
            bVar.g = bVar5;
            i iVarA = bVar.a();
            this.f4109r = iVarA;
            j jVar = this.f4112w;
            float f6 = this.f4100f.f4125k;
            this.o.set(h());
            float fK = k();
            this.o.inset(fK, fK);
            jVar.a(iVarA, f6, this.o, null, this.f4105m);
            b(h(), this.l);
            this.f4103j = false;
        }
        b bVar6 = this.f4100f;
        int i6 = bVar6.f4129q;
        if (i6 == 1 || bVar6.f4130r <= 0) {
            z4 = false;
        } else {
            if (i6 != 2) {
                if ((bVar6.f4117a.d(h()) || this.l.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true) {
                }
            }
            z4 = true;
        }
        if (z4) {
            canvas.save();
            canvas.translate(i(), j());
            if (this.A) {
                int iWidth = (int) (this.f4115z.width() - getBounds().width());
                int iHeight = (int) (this.f4115z.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f4100f.f4130r * 2) + ((int) this.f4115z.width()) + iWidth, (this.f4100f.f4130r * 2) + ((int) this.f4115z.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f7 = (getBounds().left - this.f4100f.f4130r) - iWidth;
                float f8 = (getBounds().top - this.f4100f.f4130r) - iHeight;
                canvas2.translate(-f7, -f8);
                f(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f7, f8, (Paint) null);
                bitmapCreateBitmap.recycle();
            } else {
                f(canvas);
            }
            canvas.restore();
        }
        b bVar7 = this.f4100f;
        Paint.Style style = bVar7.v;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            g(canvas, this.f4110s, this.l, bVar7.f4117a, h());
        }
        if (m()) {
            Paint paint3 = this.t;
            Path path = this.f4105m;
            i iVar2 = this.f4109r;
            this.o.set(h());
            float fK2 = k();
            this.o.inset(fK2, fK2);
            g(canvas, paint3, path, iVar2, this.o);
        }
        this.f4110s.setAlpha(alpha);
        this.t.setAlpha(alpha2);
    }

    public int e(int i3) {
        b bVar = this.f4100f;
        float f5 = bVar.o + bVar.f4128p + bVar.f4127n;
        n2.a aVar = bVar.f4118b;
        if (aVar == null || !aVar.f3459a) {
            return i3;
        }
        if (!(z.a.c(i3, 255) == aVar.c)) {
            return i3;
        }
        float fMin = 0.0f;
        if (aVar.f3461d > 0.0f && f5 > 0.0f) {
            fMin = Math.min(((((float) Math.log1p(f5 / r3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return z.a.c(e.N(z.a.c(i3, 255), aVar.f3460b, fMin), Color.alpha(i3));
    }

    public final void f(Canvas canvas) {
        if (this.f4102i.cardinality() > 0) {
            Log.w(B, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f4100f.f4131s != 0) {
            canvas.drawPath(this.l, this.f4111u.f4057a);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            l.f fVar = this.g[i3];
            u2.a aVar = this.f4111u;
            int i5 = this.f4100f.f4130r;
            Matrix matrix = l.f.f4179a;
            fVar.a(matrix, aVar, i5, canvas);
            this.f4101h[i3].a(matrix, this.f4111u, this.f4100f.f4130r, canvas);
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
            float fA = iVar.f4138f.a(rectF) * this.f4100f.f4125k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f4100f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        b bVar = this.f4100f;
        if (bVar.f4129q == 2) {
            return;
        }
        if (bVar.f4117a.d(h())) {
            outline.setRoundRect(getBounds(), l() * this.f4100f.f4125k);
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
        Rect rect2 = this.f4100f.f4123i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f4107p.set(getBounds());
        b(h(), this.l);
        this.f4108q.setPath(this.l, this.f4107p);
        this.f4107p.op(this.f4108q, Region.Op.DIFFERENCE);
        return this.f4107p;
    }

    public RectF h() {
        this.f4106n.set(getBounds());
        return this.f4106n;
    }

    public int i() {
        return (int) (Math.sin(Math.toRadians(r0.t)) * ((double) this.f4100f.f4131s));
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f4103j = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f4100f.g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f4100f.f4121f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f4100f.f4120e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f4100f.f4119d) != null && colorStateList4.isStateful())));
    }

    public int j() {
        return (int) (Math.cos(Math.toRadians(r0.t)) * ((double) this.f4100f.f4131s));
    }

    public final float k() {
        if (m()) {
            return this.t.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public float l() {
        return this.f4100f.f4117a.f4137e.a(h());
    }

    public final boolean m() {
        Paint.Style style = this.f4100f.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.t.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f4100f = new b(this.f4100f);
        return this;
    }

    public void n(Context context) {
        this.f4100f.f4118b = new n2.a(context);
        w();
    }

    public void o(float f5) {
        b bVar = this.f4100f;
        if (bVar.o != f5) {
            bVar.o = f5;
            w();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f4103j = true;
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
        b bVar = this.f4100f;
        if (bVar.f4119d != colorStateList) {
            bVar.f4119d = colorStateList;
            onStateChange(getState());
        }
    }

    public void q(float f5) {
        b bVar = this.f4100f;
        if (bVar.f4125k != f5) {
            bVar.f4125k = f5;
            this.f4103j = true;
            invalidateSelf();
        }
    }

    public void r(float f5, int i3) {
        this.f4100f.l = f5;
        invalidateSelf();
        t(ColorStateList.valueOf(i3));
    }

    public void s(float f5, ColorStateList colorStateList) {
        this.f4100f.l = f5;
        invalidateSelf();
        t(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        b bVar = this.f4100f;
        if (bVar.f4126m != i3) {
            bVar.f4126m = i3;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4100f.c = colorFilter;
        super.invalidateSelf();
    }

    @Override // v2.m
    public void setShapeAppearanceModel(i iVar) {
        this.f4100f.f4117a = iVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        setTintList(ColorStateList.valueOf(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4100f.g = colorStateList;
        v();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f4100f;
        if (bVar.f4122h != mode) {
            bVar.f4122h = mode;
            v();
            super.invalidateSelf();
        }
    }

    public void t(ColorStateList colorStateList) {
        b bVar = this.f4100f;
        if (bVar.f4120e != colorStateList) {
            bVar.f4120e = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean u(int[] iArr) {
        boolean z4;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f4100f.f4119d == null || color2 == (colorForState2 = this.f4100f.f4119d.getColorForState(iArr, (color2 = this.f4110s.getColor())))) {
            z4 = false;
        } else {
            this.f4110s.setColor(colorForState2);
            z4 = true;
        }
        if (this.f4100f.f4120e == null || color == (colorForState = this.f4100f.f4120e.getColorForState(iArr, (color = this.t.getColor())))) {
            return z4;
        }
        this.t.setColor(colorForState);
        return true;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public final boolean v() {
        PorterDuffColorFilter porterDuffColorFilter = this.f4113x;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f4114y;
        b bVar = this.f4100f;
        this.f4113x = d(bVar.g, bVar.f4122h, this.f4110s, true);
        b bVar2 = this.f4100f;
        this.f4114y = d(bVar2.f4121f, bVar2.f4122h, this.t, false);
        b bVar3 = this.f4100f;
        if (bVar3.f4132u) {
            this.f4111u.a(bVar3.g.getColorForState(getState(), 0));
        }
        return (Objects.equals(porterDuffColorFilter, this.f4113x) && Objects.equals(porterDuffColorFilter2, this.f4114y)) ? false : true;
    }

    public final void w() {
        b bVar = this.f4100f;
        float f5 = bVar.o + bVar.f4128p;
        bVar.f4130r = (int) Math.ceil(0.75f * f5);
        this.f4100f.f4131s = (int) Math.ceil(f5 * 0.25f);
        v();
        super.invalidateSelf();
    }
}
