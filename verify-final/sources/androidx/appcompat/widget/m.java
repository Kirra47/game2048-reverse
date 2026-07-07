package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x0 f542b;
    public x0 c;

    public m(ImageView imageView) {
        this.f541a = imageView;
    }

    public void a() {
        Drawable drawable = this.f541a.getDrawable();
        if (drawable != null) {
            g0.b(drawable);
        }
        if (drawable != null) {
            int i3 = Build.VERSION.SDK_INT;
            boolean z4 = true;
            if (i3 <= 21 && i3 == 21) {
                if (this.c == null) {
                    this.c = new x0();
                }
                x0 x0Var = this.c;
                x0Var.f632a = null;
                x0Var.f634d = false;
                x0Var.f633b = null;
                x0Var.c = false;
                ColorStateList imageTintList = this.f541a.getImageTintList();
                if (imageTintList != null) {
                    x0Var.f634d = true;
                    x0Var.f632a = imageTintList;
                }
                PorterDuff.Mode imageTintMode = this.f541a.getImageTintMode();
                if (imageTintMode != null) {
                    x0Var.c = true;
                    x0Var.f633b = imageTintMode;
                }
                if (x0Var.f634d || x0Var.c) {
                    j.f(drawable, x0Var, this.f541a.getDrawableState());
                } else {
                    z4 = false;
                }
                if (z4) {
                    return;
                }
            }
            x0 x0Var2 = this.f542b;
            if (x0Var2 != null) {
                j.f(drawable, x0Var2, this.f541a.getDrawableState());
            }
        }
    }

    public void b(AttributeSet attributeSet, int i3) {
        Drawable drawable;
        Drawable drawable2;
        int iL;
        Context context = this.f541a.getContext();
        int[] iArr = v2.e.f4102k;
        z0 z0VarQ = z0.q(context, attributeSet, iArr, i3, 0);
        ImageView imageView = this.f541a;
        g0.o.s(imageView, imageView.getContext(), iArr, attributeSet, z0VarQ.f650b, i3, 0);
        try {
            Drawable drawable3 = this.f541a.getDrawable();
            if (drawable3 == null && (iL = z0VarQ.l(1, -1)) != -1 && (drawable3 = e.a.b(this.f541a.getContext(), iL)) != null) {
                this.f541a.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                g0.b(drawable3);
            }
            if (z0VarQ.o(2)) {
                ImageView imageView2 = this.f541a;
                ColorStateList colorStateListC = z0VarQ.c(2);
                int i5 = Build.VERSION.SDK_INT;
                imageView2.setImageTintList(colorStateListC);
                if (i5 == 21 && (drawable2 = imageView2.getDrawable()) != null && imageView2.getImageTintList() != null) {
                    if (drawable2.isStateful()) {
                        drawable2.setState(imageView2.getDrawableState());
                    }
                    imageView2.setImageDrawable(drawable2);
                }
            }
            if (z0VarQ.o(3)) {
                ImageView imageView3 = this.f541a;
                PorterDuff.Mode modeC = g0.c(z0VarQ.j(3, -1), null);
                int i6 = Build.VERSION.SDK_INT;
                imageView3.setImageTintMode(modeC);
                if (i6 == 21 && (drawable = imageView3.getDrawable()) != null && imageView3.getImageTintList() != null) {
                    if (drawable.isStateful()) {
                        drawable.setState(imageView3.getDrawableState());
                    }
                    imageView3.setImageDrawable(drawable);
                }
            }
            z0VarQ.f650b.recycle();
        } catch (Throwable th) {
            z0VarQ.f650b.recycle();
            throw th;
        }
    }

    public void c(int i3) {
        if (i3 != 0) {
            Drawable drawableB = e.a.b(this.f541a.getContext(), i3);
            if (drawableB != null) {
                g0.b(drawableB);
            }
            this.f541a.setImageDrawable(drawableB);
        } else {
            this.f541a.setImageDrawable(null);
        }
        a();
    }

    public void d(ColorStateList colorStateList) {
        if (this.f542b == null) {
            this.f542b = new x0();
        }
        x0 x0Var = this.f542b;
        x0Var.f632a = colorStateList;
        x0Var.f634d = true;
        a();
    }

    public void e(PorterDuff.Mode mode) {
        if (this.f542b == null) {
            this.f542b = new x0();
        }
        x0 x0Var = this.f542b;
        x0Var.f633b = mode;
        x0Var.c = true;
        a();
    }
}
