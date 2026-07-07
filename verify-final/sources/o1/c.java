package o1;

import a1.m;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import o1.e;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements e.b, Animatable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f3496f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3500k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3501m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint f3502n;
    public Rect o;

    public static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f3503a;

        public a(e eVar) {
            this.f3503a = eVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new c(this);
        }
    }

    public c(Context context, z0.a aVar, m<Bitmap> mVar, int i3, int i5, Bitmap bitmap) {
        a aVar2 = new a(new e(x0.c.b(context), aVar, i3, i5, mVar, bitmap));
        this.f3499j = true;
        this.l = -1;
        this.f3496f = aVar2;
    }

    @Override // o1.e.b
    public void a() {
        Object callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        if (callback == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        e.a aVar = this.f3496f.f3503a.f3511i;
        if ((aVar != null ? aVar.f3517e : -1) == r0.f3505a.e() - 1) {
            this.f3500k++;
        }
        int i3 = this.l;
        if (i3 == -1 || this.f3500k < i3) {
            return;
        }
        stop();
    }

    public Bitmap b() {
        return this.f3496f.f3503a.l;
    }

    public final Paint c() {
        if (this.f3502n == null) {
            this.f3502n = new Paint(2);
        }
        return this.f3502n;
    }

    public final void d() {
        s.d.u(!this.f3498i, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f3496f.f3503a.f3505a.e() != 1) {
            if (this.g) {
                return;
            }
            this.g = true;
            e eVar = this.f3496f.f3503a;
            if (eVar.f3512j) {
                throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
            }
            if (eVar.c.contains(this)) {
                throw new IllegalStateException("Cannot subscribe twice in a row");
            }
            boolean zIsEmpty = eVar.c.isEmpty();
            eVar.c.add(this);
            if (zIsEmpty && !eVar.f3509f) {
                eVar.f3509f = true;
                eVar.f3512j = false;
                eVar.b();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f3498i) {
            return;
        }
        if (this.f3501m) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.o == null) {
                this.o = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.o);
            this.f3501m = false;
        }
        Bitmap bitmapA = this.f3496f.f3503a.a();
        if (this.o == null) {
            this.o = new Rect();
        }
        canvas.drawBitmap(bitmapA, (Rect) null, this.o, c());
    }

    public final void e() {
        this.g = false;
        e eVar = this.f3496f.f3503a;
        eVar.c.remove(this);
        if (eVar.c.isEmpty()) {
            eVar.f3509f = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f3496f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3496f.f3503a.a().getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3496f.f3503a.a().getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f3501m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        c().setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        c().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        s.d.u(!this.f3498i, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f3499j = z4;
        if (!z4) {
            e();
        } else if (this.f3497h) {
            d();
        }
        return super.setVisible(z4, z5);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f3497h = true;
        this.f3500k = 0;
        if (this.f3499j) {
            d();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f3497h = false;
        e();
    }

    public c(a aVar) {
        this.f3499j = true;
        this.l = -1;
        this.f3496f = aVar;
    }
}
