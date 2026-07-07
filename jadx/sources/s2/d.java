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
    public final ColorStateList f3846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f3847b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3850f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f3853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3854k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3855m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f3856n;

    public class a extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.activity.result.d f3857a;

        public a(androidx.activity.result.d dVar) {
            this.f3857a = dVar;
        }

        @Override // y.e.a
        public void d(int i3) {
            d.this.f3855m = true;
            this.f3857a.o(i3);
        }

        @Override // y.e.a
        public void e(Typeface typeface) {
            d dVar = d.this;
            dVar.f3856n = Typeface.create(typeface, dVar.f3848d);
            d dVar2 = d.this;
            dVar2.f3855m = true;
            this.f3857a.p(dVar2.f3856n, false);
        }
    }

    public d(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, s.d.f3808b0);
        this.f3854k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f3846a = c.a(context, typedArrayObtainStyledAttributes, 3);
        c.a(context, typedArrayObtainStyledAttributes, 4);
        c.a(context, typedArrayObtainStyledAttributes, 5);
        this.f3848d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f3849e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i5 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.l = typedArrayObtainStyledAttributes.getResourceId(i5, 0);
        this.c = typedArrayObtainStyledAttributes.getString(i5);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f3847b = c.a(context, typedArrayObtainStyledAttributes, 6);
        this.f3850f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f3851h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i3, s.d.U);
        this.f3852i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f3853j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        if (this.f3856n == null && (str = this.c) != null) {
            this.f3856n = Typeface.create(str, this.f3848d);
        }
        if (this.f3856n == null) {
            int i3 = this.f3849e;
            this.f3856n = i3 != 1 ? i3 != 2 ? i3 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f3856n = Typeface.create(this.f3856n, this.f3848d);
        }
    }

    public void b(Context context, androidx.activity.result.d dVar) {
        a();
        int i3 = this.l;
        if (i3 == 0) {
            this.f3855m = true;
        }
        if (this.f3855m) {
            dVar.p(this.f3856n, true);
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
            this.f3855m = true;
            dVar.o(1);
        } catch (Exception e5) {
            StringBuilder sbL = androidx.activity.result.a.l("Error loading font ");
            sbL.append(this.c);
            Log.d("TextAppearance", sbL.toString(), e5);
            this.f3855m = true;
            dVar.o(-3);
        }
    }

    public void c(Context context, TextPaint textPaint, androidx.activity.result.d dVar) {
        a();
        d(textPaint, this.f3856n);
        b(context, new e(this, textPaint, dVar));
        ColorStateList colorStateList = this.f3846a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f5 = this.f3851h;
        float f6 = this.f3850f;
        float f7 = this.g;
        ColorStateList colorStateList2 = this.f3847b;
        textPaint.setShadowLayer(f5, f6, f7, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void d(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i3 = (~typeface.getStyle()) & this.f3848d;
        textPaint.setFakeBoldText((i3 & 1) != 0);
        textPaint.setTextSkewX((i3 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f3854k);
        if (this.f3852i) {
            textPaint.setLetterSpacing(this.f3853j);
        }
    }
}
