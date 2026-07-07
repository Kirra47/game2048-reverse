package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompoundButton f504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f505b = null;
    public PorterDuff.Mode c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f506d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f507e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f508f;

    public i(CompoundButton compoundButton) {
        this.f504a = compoundButton;
    }

    public void a() {
        Drawable drawableA = j0.c.a(this.f504a);
        if (drawableA != null) {
            if (this.f506d || this.f507e) {
                Drawable drawableMutate = a0.a.g(drawableA).mutate();
                if (this.f506d) {
                    drawableMutate.setTintList(this.f505b);
                }
                if (this.f507e) {
                    drawableMutate.setTintMode(this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f504a.getDrawableState());
                }
                this.f504a.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b(AttributeSet attributeSet, int i3) {
        int iL;
        int iL2;
        Context context = this.f504a.getContext();
        int[] iArr = v2.e.f4106q;
        z0 z0VarQ = z0.q(context, attributeSet, iArr, i3, 0);
        CompoundButton compoundButton = this.f504a;
        g0.o.s(compoundButton, compoundButton.getContext(), iArr, attributeSet, z0VarQ.f650b, i3, 0);
        boolean z4 = true;
        try {
            if (!z0VarQ.o(1) || (iL2 = z0VarQ.l(1, 0)) == 0) {
                z4 = false;
            } else {
                try {
                    CompoundButton compoundButton2 = this.f504a;
                    compoundButton2.setButtonDrawable(e.a.b(compoundButton2.getContext(), iL2));
                } catch (Resources.NotFoundException unused) {
                    z4 = false;
                }
            }
            if (!z4 && z0VarQ.o(0) && (iL = z0VarQ.l(0, 0)) != 0) {
                CompoundButton compoundButton3 = this.f504a;
                compoundButton3.setButtonDrawable(e.a.b(compoundButton3.getContext(), iL));
            }
            if (z0VarQ.o(2)) {
                this.f504a.setButtonTintList(z0VarQ.c(2));
            }
            if (z0VarQ.o(3)) {
                this.f504a.setButtonTintMode(g0.c(z0VarQ.j(3, -1), null));
            }
            z0VarQ.f650b.recycle();
        } catch (Throwable th) {
            z0VarQ.f650b.recycle();
            throw th;
        }
    }
}
