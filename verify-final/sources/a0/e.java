package a0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Method f10m;

    public e(f fVar, Resources resources) {
        super(fVar, resources);
        e();
    }

    public e(Drawable drawable) {
        super(drawable);
        e();
    }

    @Override // a0.d
    public boolean c() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f9k;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable);
    }

    public final void e() {
        if (f10m == null) {
            try {
                f10m = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception e5) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.f9k.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f9k.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        Drawable drawable = this.f9k;
        if (drawable != null && (method = f10m) != null) {
            try {
                return ((Boolean) method.invoke(drawable, new Object[0])).booleanValue();
            } catch (Exception e5) {
                Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e5);
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f5, float f6) {
        this.f9k.setHotspot(f5, f6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i3, int i5, int i6, int i7) {
        this.f9k.setHotspotBounds(i3, i5, i6, i7);
    }

    @Override // a0.d, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // a0.d, android.graphics.drawable.Drawable
    public void setTint(int i3) {
        if (c()) {
            super.setTint(i3);
        } else {
            this.f9k.setTint(i3);
        }
    }

    @Override // a0.d, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (!c()) {
            this.f9k.setTintList(colorStateList);
        } else {
            this.f7i.c = colorStateList;
            d(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (!c()) {
            this.f9k.setTintMode(mode);
        } else {
            this.f7i.f13d = mode;
            d(getState());
        }
    }
}
