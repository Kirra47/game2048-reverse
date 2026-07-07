package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f475a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x0 f477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x0 f478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x0 f479f;
    public int c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f476b = j.a();

    public e(View view) {
        this.f475a = view;
    }

    public void a() {
        Drawable background = this.f475a.getBackground();
        if (background != null) {
            int i3 = Build.VERSION.SDK_INT;
            boolean z4 = true;
            if (i3 <= 21 ? i3 == 21 : this.f477d != null) {
                if (this.f479f == null) {
                    this.f479f = new x0();
                }
                x0 x0Var = this.f479f;
                x0Var.f632a = null;
                x0Var.f634d = false;
                x0Var.f633b = null;
                x0Var.c = false;
                View view = this.f475a;
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    x0Var.f634d = true;
                    x0Var.f632a = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = this.f475a.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    x0Var.c = true;
                    x0Var.f633b = backgroundTintMode;
                }
                if (x0Var.f634d || x0Var.c) {
                    j.f(background, x0Var, this.f475a.getDrawableState());
                } else {
                    z4 = false;
                }
                if (z4) {
                    return;
                }
            }
            x0 x0Var2 = this.f478e;
            if (x0Var2 != null) {
                j.f(background, x0Var2, this.f475a.getDrawableState());
                return;
            }
            x0 x0Var3 = this.f477d;
            if (x0Var3 != null) {
                j.f(background, x0Var3, this.f475a.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        x0 x0Var = this.f478e;
        if (x0Var != null) {
            return x0Var.f632a;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        x0 x0Var = this.f478e;
        if (x0Var != null) {
            return x0Var.f633b;
        }
        return null;
    }

    public void d(AttributeSet attributeSet, int i3) {
        Context context = this.f475a.getContext();
        int[] iArr = v2.e.D;
        z0 z0VarQ = z0.q(context, attributeSet, iArr, i3, 0);
        View view = this.f475a;
        g0.o.s(view, view.getContext(), iArr, attributeSet, z0VarQ.f650b, i3, 0);
        try {
            if (z0VarQ.o(0)) {
                this.c = z0VarQ.l(0, -1);
                ColorStateList colorStateListD = this.f476b.d(this.f475a.getContext(), this.c);
                if (colorStateListD != null) {
                    g(colorStateListD);
                }
            }
            if (z0VarQ.o(1)) {
                View view2 = this.f475a;
                ColorStateList colorStateListC = z0VarQ.c(1);
                int i5 = Build.VERSION.SDK_INT;
                view2.setBackgroundTintList(colorStateListC);
                if (i5 == 21) {
                    Drawable background = view2.getBackground();
                    boolean z4 = (view2.getBackgroundTintList() == null && view2.getBackgroundTintMode() == null) ? false : true;
                    if (background != null && z4) {
                        if (background.isStateful()) {
                            background.setState(view2.getDrawableState());
                        }
                        view2.setBackground(background);
                    }
                }
            }
            if (z0VarQ.o(2)) {
                View view3 = this.f475a;
                PorterDuff.Mode modeC = g0.c(z0VarQ.j(2, -1), null);
                int i6 = Build.VERSION.SDK_INT;
                view3.setBackgroundTintMode(modeC);
                if (i6 == 21) {
                    Drawable background2 = view3.getBackground();
                    boolean z5 = (view3.getBackgroundTintList() == null && view3.getBackgroundTintMode() == null) ? false : true;
                    if (background2 != null && z5) {
                        if (background2.isStateful()) {
                            background2.setState(view3.getDrawableState());
                        }
                        view3.setBackground(background2);
                    }
                }
            }
            z0VarQ.f650b.recycle();
        } catch (Throwable th) {
            z0VarQ.f650b.recycle();
            throw th;
        }
    }

    public void e() {
        this.c = -1;
        g(null);
        a();
    }

    public void f(int i3) {
        this.c = i3;
        j jVar = this.f476b;
        g(jVar != null ? jVar.d(this.f475a.getContext(), i3) : null);
        a();
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f477d == null) {
                this.f477d = new x0();
            }
            x0 x0Var = this.f477d;
            x0Var.f632a = colorStateList;
            x0Var.f634d = true;
        } else {
            this.f477d = null;
        }
        a();
    }

    public void h(ColorStateList colorStateList) {
        if (this.f478e == null) {
            this.f478e = new x0();
        }
        x0 x0Var = this.f478e;
        x0Var.f632a = colorStateList;
        x0Var.f634d = true;
        a();
    }

    public void i(PorterDuff.Mode mode) {
        if (this.f478e == null) {
            this.f478e = new x0();
        }
        x0 x0Var = this.f478e;
        x0Var.f633b = mode;
        x0Var.c = true;
        a();
    }
}
