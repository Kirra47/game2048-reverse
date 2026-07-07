package p2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.floatingactionbutton.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c extends d {
    public c(FloatingActionButton floatingActionButton, u2.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public float c() {
        return this.f2050s.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void d(Rect rect) {
        if (FloatingActionButton.this.o) {
            super.d(rect);
        } else {
            int sizeDimension = q() ? 0 : (0 - this.f2050s.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void g() {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void h() {
        s();
        throw null;
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void i(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f5 = 0.0f;
            if (this.f2050s.isEnabled()) {
                this.f2050s.setElevation(this.f2038d);
                if (this.f2050s.isPressed()) {
                    floatingActionButton = this.f2050s;
                    f5 = this.f2040f;
                } else if (this.f2050s.isFocused() || this.f2050s.isHovered()) {
                    floatingActionButton = this.f2050s;
                    f5 = this.f2039e;
                }
                floatingActionButton.setTranslationZ(f5);
            }
            this.f2050s.setElevation(0.0f);
            floatingActionButton = this.f2050s;
            floatingActionButton.setTranslationZ(f5);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void j(float f5, float f6, float f7) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 == 21) {
            this.f2050s.refreshDrawableState();
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(d.f2034y, t(f5, f7));
            stateListAnimator.addState(d.f2035z, t(f5, f6));
            stateListAnimator.addState(d.A, t(f5, f6));
            stateListAnimator.addState(d.B, t(f5, f6));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.f2050s, "elevation", f5).setDuration(0L));
            if (i3 >= 22 && i3 <= 24) {
                FloatingActionButton floatingActionButton = this.f2050s;
                arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.f2050s, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(d.f2033x);
            stateListAnimator.addState(d.C, animatorSet);
            stateListAnimator.addState(d.D, t(0.0f, 0.0f));
            this.f2050s.setStateListAnimator(stateListAnimator);
        }
        if (o()) {
            s();
            throw null;
        }
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void n(ColorStateList colorStateList) {
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public boolean o() {
        return FloatingActionButton.this.o || !q();
    }

    @Override // com.google.android.material.floatingactionbutton.d
    public void r() {
    }

    public final Animator t(float f5, float f6) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f2050s, "elevation", f5).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f2050s, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f6).setDuration(100L));
        animatorSet.setInterpolator(d.f2033x);
        return animatorSet;
    }
}
