package m;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3370a;
    public final RectF c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f3372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3373e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f3375h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f3376i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f3377j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3374f = false;
    public boolean g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f3378k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f3371b = new Paint(5);

    public c(ColorStateList colorStateList, float f5) {
        this.f3370a = f5;
        b(colorStateList);
        this.c = new RectF();
        this.f3372d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f3375h = colorStateList;
        this.f3371b.setColor(colorStateList.getColorForState(getState(), this.f3375h.getDefaultColor()));
    }

    public final void c(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f3372d.set(rect);
        if (this.f3374f) {
            this.f3372d.inset((int) Math.ceil(d.a(this.f3373e, this.f3370a, this.g)), (int) Math.ceil(d.b(this.f3373e, this.f3370a, this.g)));
            this.c.set(this.f3372d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z4;
        Paint paint = this.f3371b;
        if (this.f3376i == null || paint.getColorFilter() != null) {
            z4 = false;
        } else {
            paint.setColorFilter(this.f3376i);
            z4 = true;
        }
        RectF rectF = this.c;
        float f5 = this.f3370a;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        if (z4) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f3372d, this.f3370a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f3377j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f3375h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        c(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3375h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z4 = colorForState != this.f3371b.getColor();
        if (z4) {
            this.f3371b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3377j;
        if (colorStateList2 == null || (mode = this.f3378k) == null) {
            return z4;
        }
        this.f3376i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f3371b.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3371b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3377j = colorStateList;
        this.f3376i = a(colorStateList, this.f3378k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f3378k = mode;
        this.f3376i = a(this.f3377j, mode);
        invalidateSelf();
    }
}
