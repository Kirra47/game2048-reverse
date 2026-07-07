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
    public float f3384a;
    public final RectF c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f3386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3387e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f3389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f3390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f3391j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3388f = false;
    public boolean g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f3392k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f3385b = new Paint(5);

    public c(ColorStateList colorStateList, float f5) {
        this.f3384a = f5;
        b(colorStateList);
        this.c = new RectF();
        this.f3386d = new Rect();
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
        this.f3389h = colorStateList;
        this.f3385b.setColor(colorStateList.getColorForState(getState(), this.f3389h.getDefaultColor()));
    }

    public final void c(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f3386d.set(rect);
        if (this.f3388f) {
            this.f3386d.inset((int) Math.ceil(d.a(this.f3387e, this.f3384a, this.g)), (int) Math.ceil(d.b(this.f3387e, this.f3384a, this.g)));
            this.c.set(this.f3386d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z4;
        Paint paint = this.f3385b;
        if (this.f3390i == null || paint.getColorFilter() != null) {
            z4 = false;
        } else {
            paint.setColorFilter(this.f3390i);
            z4 = true;
        }
        RectF rectF = this.c;
        float f5 = this.f3384a;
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
        outline.setRoundRect(this.f3386d, this.f3384a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f3391j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f3389h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        c(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3389h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z4 = colorForState != this.f3385b.getColor();
        if (z4) {
            this.f3385b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3391j;
        if (colorStateList2 == null || (mode = this.f3392k) == null) {
            return z4;
        }
        this.f3390i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f3385b.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3385b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3391j = colorStateList;
        this.f3390i = a(colorStateList, this.f3392k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f3392k = mode;
        this.f3390i = a(this.f3391j, mode);
        invalidateSelf();
    }
}
