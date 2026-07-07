package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import e0.b;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends TextView implements j0.h, j0.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f417f;
    public final z g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f419i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Future<e0.b> f420j;

    public b0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        w0.a(context);
        this.f419i = false;
        u0.a(this, getContext());
        e eVar = new e(this);
        this.f417f = eVar;
        eVar.d(attributeSet, i3);
        z zVar = new z(this);
        this.g = zVar;
        zVar.e(attributeSet, i3);
        zVar.b();
        this.f418h = new y(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f417f;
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
        if (j0.b.f3219b) {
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
        if (j0.b.f3219b) {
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
        if (j0.b.f3219b) {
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
        if (j0.b.f3219b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        z zVar = this.g;
        return zVar != null ? zVar.f642i.f457f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (j0.b.f3219b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        z zVar = this.g;
        if (zVar != null) {
            return zVar.f642i.f453a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f417f;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f417f;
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

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future<e0.b> future = this.f420j;
        if (future != null) {
            try {
                this.f420j = null;
                j0.f.e(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        y yVar;
        return (Build.VERSION.SDK_INT >= 28 || (yVar = this.f418h) == null) ? super.getTextClassifier() : yVar.b();
    }

    public b.a getTextMetricsParamsCompat() {
        return j0.f.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.g.g(this, inputConnectionOnCreateInputConnection, editorInfo);
        s.d.V(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        super.onLayout(z4, i3, i5, i6, i7);
        z zVar = this.g;
        if (zVar == null || j0.b.f3219b) {
            return;
        }
        zVar.f642i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i5) {
        Future<e0.b> future = this.f420j;
        if (future != null) {
            try {
                this.f420j = null;
                j0.f.e(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i3, i5);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
        super.onTextChanged(charSequence, i3, i5, i6);
        z zVar = this.g;
        if (zVar == null || j0.b.f3219b || !zVar.d()) {
            return;
        }
        this.g.f642i.a();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i5, int i6, int i7) {
        if (j0.b.f3219b) {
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
        if (j0.b.f3219b) {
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
        if (j0.b.f3219b) {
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
        e eVar = this.f417f;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        e eVar = this.f417f;
        if (eVar != null) {
            eVar.f(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        z zVar = this.g;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        z zVar = this.g;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i5, int i6, int i7) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i3 != 0 ? e.a.b(context, i3) : null, i5 != 0 ? e.a.b(context, i5) : null, i6 != 0 ? e.a.b(context, i6) : null, i7 != 0 ? e.a.b(context, i7) : null);
        z zVar = this.g;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i3, int i5, int i6, int i7) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i3 != 0 ? e.a.b(context, i3) : null, i5 != 0 ? e.a.b(context, i5) : null, i6 != 0 ? e.a.b(context, i6) : null, i7 != 0 ? e.a.b(context, i7) : null);
        z zVar = this.g;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.f.g(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i3);
        } else {
            j0.f.b(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i3);
        } else {
            j0.f.c(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i3) {
        j0.f.d(this, i3);
    }

    public void setPrecomputedText(e0.b bVar) {
        j0.f.e(this, bVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f417f;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f417f;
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
    public void setTextClassifier(TextClassifier textClassifier) {
        y yVar;
        if (Build.VERSION.SDK_INT >= 28 || (yVar = this.f418h) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            yVar.g = textClassifier;
        }
    }

    public void setTextFuture(Future<e0.b> future) {
        this.f420j = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(b.a aVar) {
        int i3 = Build.VERSION.SDK_INT;
        TextDirectionHeuristic textDirectionHeuristic = aVar.f2609b;
        int i5 = 1;
        if (textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_RTL && textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
                i5 = 2;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
                i5 = 3;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
                i5 = 4;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
                i5 = 5;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                i5 = 6;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL) {
                i5 = 7;
            }
        }
        setTextDirection(i5);
        if (i3 >= 23) {
            getPaint().set(aVar.f2608a);
            setBreakStrategy(aVar.c);
            setHyphenationFrequency(aVar.f2610d);
        } else {
            float textScaleX = aVar.f2608a.getTextScaleX();
            getPaint().set(aVar.f2608a);
            if (textScaleX == getTextScaleX()) {
                setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            setTextScaleX(textScaleX);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i3, float f5) {
        boolean z4 = j0.b.f3219b;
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

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i3) {
        if (this.f419i) {
            return;
        }
        Typeface typefaceCreate = null;
        if (typeface != null && i3 > 0) {
            Context context = getContext();
            z.j jVar = z.d.f4565a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i3);
        }
        this.f419i = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i3);
        } finally {
            this.f419i = false;
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z zVar = this.g;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z zVar = this.g;
        if (zVar != null) {
            zVar.b();
        }
    }
}
