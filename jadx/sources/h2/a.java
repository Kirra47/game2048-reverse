package h2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.g;
import q2.k;
import s.d;
import s2.c;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public class a extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[][] f3139k = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f3140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3141j;

    public a(Context context, AttributeSet attributeSet) {
        super(z2.a.a(context, attributeSet, com.magicalstory.game2048.R.attr.checkboxStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, com.magicalstory.game2048.R.attr.checkboxStyle);
        Context context2 = getContext();
        TypedArray typedArrayD = k.d(context2, attributeSet, d.R, com.magicalstory.game2048.R.attr.checkboxStyle, com.magicalstory.game2048.R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        if (typedArrayD.hasValue(0)) {
            setButtonTintList(c.a(context2, typedArrayD, 0));
        }
        this.f3141j = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f3140i == null) {
            int[][] iArr = f3139k;
            int[] iArr2 = new int[iArr.length];
            int iA = e.A(this, com.magicalstory.game2048.R.attr.colorControlActivated);
            int iA2 = e.A(this, com.magicalstory.game2048.R.attr.colorSurface);
            int iA3 = e.A(this, com.magicalstory.game2048.R.attr.colorOnSurface);
            iArr2[0] = e.N(iA2, iA, 1.0f);
            iArr2[1] = e.N(iA2, iA3, 0.54f);
            iArr2[2] = e.N(iA2, iA3, 0.38f);
            iArr2[3] = e.N(iA2, iA3, 0.38f);
            this.f3140i = new ColorStateList(iArr, iArr2);
        }
        return this.f3140i;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3141j && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z4) {
        this.f3141j = z4;
        setButtonTintList(z4 ? getMaterialThemeColorsTintList() : null);
    }
}
