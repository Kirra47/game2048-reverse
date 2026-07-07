package s2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import y.e;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f3860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f3861b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3864f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f3867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3868k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3869m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f3870n;

    public class a extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.activity.result.d f3871a;

        public a(androidx.activity.result.d dVar) {
            this.f3871a = dVar;
        }

        @Override // y.e.a
        public void d(int i3) {
            d.this.f3869m = true;
            this.f3871a.o(i3);
        }

        @Override // y.e.a
        public void e(Typeface typeface) {
            d dVar = d.this;
            dVar.f3870n = Typeface.create(typeface, dVar.f3862d);
            d dVar2 = d.this;
            dVar2.f3869m = true;
            this.f3871a.p(dVar2.f3870n, false);
        }
    }

    public d(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, s.d.f3822b0);
        this.f3868k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f3860a = c.a(context, typedArrayObtainStyledAttributes, 3);
        c.a(context, typedArrayObtainStyledAttributes, 4);
        c.a(context, typedArrayObtainStyledAttributes, 5);
        this.f3862d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f3863e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i5 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.l = typedArrayObtainStyledAttributes.getResourceId(i5, 0);
        this.c = typedArrayObtainStyledAttributes.getString(i5);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f3861b = c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f3864f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f3865h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i3, s.d.U);
        this.f3866i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f3867j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        if (this.f3870n == null && (str = this.c) != null) {
            this.f3870n = Typeface.create(str, this.f3862d);
        }
        if (this.f3870n == null) {
            int i3 = this.f3863e;
            this.f3870n = i3 != 1 ? i3 != 2 ? i3 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f3870n = Typeface.create(this.f3870n, this.f3862d);
        }
    }

    public void b(Context context, androidx.activity.result.d dVar) {
        a();
        int i3 = this.l;
        if (i3 == 0) {
            this.f3869m = true;
        }
        if (this.f3869m) {
            dVar.p(this.f3870n, true);
            return;
        }
        try {
            a aVar = new a(dVar);
            if (context.isRestricted()) {
                aVar.a(-4, null);
            } else {
                y.e.a(context, i3, new TypedValue(), 0, aVar, null, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f3869m = true;
            dVar.o(1);
        } catch (Exception e5) {
            StringBuilder sbL = androidx.activity.result.a.l("Error loading font ");
            sbL.append(this.c);
            Log.d("TextAppearance", sbL.toString(), e5);
            this.f3869m = true;
            dVar.o(-3);
        }
    }

    public void c(Context context, TextPaint textPaint, androidx.activity.result.d dVar) {
        a();
        d(textPaint, this.f3870n);
        b(context, new e(this, textPaint, dVar));
        ColorStateList colorStateList = this.f3860a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f5 = this.f3865h;
        float f6 = this.f3864f;
        float f7 = this.g;
        ColorStateList colorStateList2 = this.f3861b;
        textPaint.setShadowLayer(f5, f6, f7, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void d(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i3 = (~typeface.getStyle()) & this.f3862d;
        textPaint.setFakeBoldText((i3 & 1) != 0);
        textPaint.setTextSkewX((i3 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f3868k);
        if (this.f3866i) {
            textPaint.setLetterSpacing(this.f3867j);
        }
    }
}
