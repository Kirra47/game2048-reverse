package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import m.b;
import m.c;
import s.d;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f651m = {R.attr.colorBackground};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f652n = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f653f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f657k;
    public final m.a l;

    public class a implements m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f658a;

        public a() {
        }

        public boolean a() {
            return CardView.this.getPreventCornerOverlap();
        }

        public void b(int i3, int i5, int i6, int i7) {
            CardView.this.f657k.set(i3, i5, i6, i7);
            CardView cardView = CardView.this;
            Rect rect = cardView.f656j;
            CardView.super.setPadding(i3 + rect.left, i5 + rect.top, i6 + rect.right, i7 + rect.bottom);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        Resources resources;
        int i3;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, com.magicalstory.game2048.R.attr.cardViewStyle);
        Rect rect = new Rect();
        this.f656j = rect;
        this.f657k = new Rect();
        a aVar = new a();
        this.l = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f3812f, com.magicalstory.game2048.R.attr.cardViewStyle, com.magicalstory.game2048.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f651m);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i3 = com.magicalstory.game2048.R.color.cardview_light_background;
            } else {
                resources = getResources();
                i3 = com.magicalstory.game2048.R.color.cardview_dark_background;
            }
            colorStateListValueOf = ColorStateList.valueOf(resources.getColor(i3));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f653f = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.g = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f654h = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f655i = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        e eVar = (e) f652n;
        c cVar = new c(colorStateListValueOf, dimension);
        aVar.f658a = cVar;
        setBackgroundDrawable(cVar);
        setClipToOutline(true);
        setElevation(dimension2);
        eVar.R(aVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((e) f652n).x(this.l).f3375h;
    }

    public float getCardElevation() {
        return CardView.this.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f656j.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f656j.left;
    }

    public int getContentPaddingRight() {
        return this.f656j.right;
    }

    public int getContentPaddingTop() {
        return this.f656j.top;
    }

    public float getMaxCardElevation() {
        return ((e) f652n).F(this.l);
    }

    public boolean getPreventCornerOverlap() {
        return this.g;
    }

    public float getRadius() {
        return ((e) f652n).G(this.l);
    }

    public boolean getUseCompatPadding() {
        return this.f653f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i5) {
        super.onMeasure(i3, i5);
    }

    public void setCardBackgroundColor(int i3) {
        b bVar = f652n;
        m.a aVar = this.l;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
        c cVarX = ((e) bVar).x(aVar);
        cVarX.b(colorStateListValueOf);
        cVarX.invalidateSelf();
    }

    public void setCardElevation(float f5) {
        CardView.this.setElevation(f5);
    }

    public void setMaxCardElevation(float f5) {
        ((e) f652n).R(this.l, f5);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i3) {
        this.f655i = i3;
        super.setMinimumHeight(i3);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i3) {
        this.f654h = i3;
        super.setMinimumWidth(i3);
    }

    @Override // android.view.View
    public void setPadding(int i3, int i5, int i6, int i7) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i3, int i5, int i6, int i7) {
    }

    public void setPreventCornerOverlap(boolean z4) {
        if (z4 != this.g) {
            this.g = z4;
            b bVar = f652n;
            m.a aVar = this.l;
            e eVar = (e) bVar;
            eVar.R(aVar, eVar.x(aVar).f3373e);
        }
    }

    public void setRadius(float f5) {
        c cVarX = ((e) f652n).x(this.l);
        if (f5 == cVarX.f3370a) {
            return;
        }
        cVarX.f3370a = f5;
        cVarX.c(null);
        cVarX.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z4) {
        if (this.f653f != z4) {
            this.f653f = z4;
            b bVar = f652n;
            m.a aVar = this.l;
            e eVar = (e) bVar;
            eVar.R(aVar, eVar.x(aVar).f3373e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        c cVarX = ((e) f652n).x(this.l);
        cVarX.b(colorStateList);
        cVarX.invalidateSelf();
    }
}
