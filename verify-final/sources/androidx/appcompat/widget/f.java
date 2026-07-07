package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public class f extends Button implements j0.b, j0.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f485f;
    public final z g;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        w0.a(context);
        u0.a(this, getContext());
        e eVar = new e(this);
        this.f485f = eVar;
        eVar.d(attributeSet, i3);
        z zVar = new z(this);
        this.g = zVar;
        zVar.e(attributeSet, i3);
        zVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f485f;
        if (eVar != null) {
            eVar.a();
        }
        z zVar = this.g;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (j0.b.f3233b) {
            return super.getAutoSizeMaxTextSize();
        }
        z zVar = this.g;
        if (zVar != null) {
            return Math.round(zVar.f642i.f456e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (j0.b.f3233b) {
            return super.getAutoSizeMinTextSize();
        }
        z zVar = this.g;
        if (zVar != null) {
            return Math.round(zVar.f642i.f455d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (j0.b.f3233b) {
            return super.getAutoSizeStepGranularity();
        }
        z zVar = this.g;
        if (zVar != null) {
            return Math.round(zVar.f642i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (j0.b.f3233b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        z zVar = this.g;
        return zVar != null ? zVar.f642i.f457f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (j0.b.f3233b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        z zVar = this.g;
        if (zVar != null) {
            return zVar.f642i.f453a;
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f485f;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f485f;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        x0 x0Var = this.g.f641h;
        if (x0Var != null) {
            return x0Var.f632a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        x0 x0Var = this.g.f641h;
        if (x0Var != null) {
            return x0Var.f633b;
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        super.onLayout(z4, i3, i5, i6, i7);
        z zVar = this.g;
        if (zVar == null || j0.b.f3233b) {
            return;
        }
        zVar.f642i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
        super.onTextChanged(charSequence, i3, i5, i6);
        z zVar = this.g;
        if (zVar == null || j0.b.f3233b || !zVar.d()) {
            return;
        }
        this.g.f642i.a();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i5, int i6, int i7) {
        if (j0.b.f3233b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i3, i5, i6, i7);
            return;
        }
        z zVar = this.g;
        if (zVar != null) {
            zVar.h(i3, i5, i6, i7);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i3) {
        if (j0.b.f3233b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
            return;
        }
        z zVar = this.g;
        if (zVar != null) {
            zVar.i(iArr, i3);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i3) {
        if (j0.b.f3233b) {
            super.setAutoSizeTextTypeWithDefaults(i3);
            return;
        }
        z zVar = this.g;
        if (zVar != null) {
            zVar.j(i3);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f485f;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        e eVar = this.f485f;
        if (eVar != null) {
            eVar.f(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.f.g(this, callback));
    }

    public void setSupportAllCaps(boolean z4) {
        z zVar = this.g;
        if (zVar != null) {
            zVar.f636a.setAllCaps(z4);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f485f;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f485f;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // j0.h
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.g.k(colorStateList);
        this.g.b();
    }

    @Override // j0.h
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.g.l(mode);
        this.g.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        z zVar = this.g;
        if (zVar != null) {
            zVar.f(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i3, float f5) {
        boolean z4 = j0.b.f3233b;
        if (z4) {
            super.setTextSize(i3, f5);
            return;
        }
        z zVar = this.g;
        if (zVar == null || z4 || zVar.d()) {
            return;
        }
        zVar.f642i.f(i3, f5);
    }
}
