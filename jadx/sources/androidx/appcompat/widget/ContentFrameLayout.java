package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f326f;
    public TypedValue g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TypedValue f327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TypedValue f328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TypedValue f329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TypedValue f330k;
    public final Rect l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f331m;

    public interface a {
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.l = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f329j == null) {
            this.f329j = new TypedValue();
        }
        return this.f329j;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f330k == null) {
            this.f330k = new TypedValue();
        }
        return this.f330k;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f327h == null) {
            this.f327h = new TypedValue();
        }
        return this.f327h;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f328i == null) {
            this.f328i = new TypedValue();
        }
        return this.f328i;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f326f == null) {
            this.f326f = new TypedValue();
        }
        return this.f326f;
    }

    public TypedValue getMinWidthMinor() {
        if (this.g == null) {
            this.g = new TypedValue();
        }
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f331m;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f331m;
        if (aVar != null) {
            d.k kVar = ((d.m) aVar).f2338a;
            e0 e0Var = kVar.f2304p;
            if (e0Var != null) {
                e0Var.l();
            }
            if (kVar.f2308u != null) {
                kVar.f2300j.getDecorView().removeCallbacks(kVar.v);
                if (kVar.f2308u.isShowing()) {
                    try {
                        kVar.f2308u.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                kVar.f2308u = null;
            }
            kVar.I();
            androidx.appcompat.view.menu.e eVar = kVar.N(0).f2329h;
            if (eVar != null) {
                eVar.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i3, int i5) {
        boolean z4;
        int i6;
        int i7;
        float fraction;
        int i8;
        int i9;
        float fraction2;
        int i10;
        int i11;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z5 = true;
        boolean z6 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i5);
        if (mode != Integer.MIN_VALUE) {
            z4 = false;
        } else {
            TypedValue typedValue = z6 ? this.f328i : this.f327h;
            if (typedValue != null && (i10 = typedValue.type) != 0) {
                if (i10 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else if (i10 == 6) {
                    int i12 = displayMetrics.widthPixels;
                    fraction3 = typedValue.getFraction(i12, i12);
                } else {
                    i11 = 0;
                    if (i11 <= 0) {
                        Rect rect = this.l;
                        i3 = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect.left + rect.right), View.MeasureSpec.getSize(i3)), 1073741824);
                        z4 = true;
                    }
                }
                i11 = (int) fraction3;
                if (i11 <= 0) {
                }
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z6 ? this.f329j : this.f330k;
            if (typedValue2 != null && (i8 = typedValue2.type) != 0) {
                if (i8 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else if (i8 == 6) {
                    int i13 = displayMetrics.heightPixels;
                    fraction2 = typedValue2.getFraction(i13, i13);
                } else {
                    i9 = 0;
                    if (i9 > 0) {
                        Rect rect2 = this.l;
                        i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i9 - (rect2.top + rect2.bottom), View.MeasureSpec.getSize(i5)), 1073741824);
                    }
                }
                i9 = (int) fraction2;
                if (i9 > 0) {
                }
            }
        }
        super.onMeasure(i3, i5);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z4 || mode != Integer.MIN_VALUE) {
            z5 = false;
        } else {
            TypedValue typedValue3 = z6 ? this.g : this.f326f;
            if (typedValue3 != null && (i6 = typedValue3.type) != 0) {
                if (i6 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else if (i6 == 6) {
                    int i14 = displayMetrics.widthPixels;
                    fraction = typedValue3.getFraction(i14, i14);
                } else {
                    i7 = 0;
                    if (i7 > 0) {
                        Rect rect3 = this.l;
                        i7 -= rect3.left + rect3.right;
                    }
                    if (measuredWidth >= i7) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                    }
                }
                i7 = (int) fraction;
                if (i7 > 0) {
                }
                if (measuredWidth >= i7) {
                }
            }
        }
        if (z5) {
            super.onMeasure(iMakeMeasureSpec, i5);
        }
    }

    public void setAttachListener(a aVar) {
        this.f331m = aVar;
    }
}
