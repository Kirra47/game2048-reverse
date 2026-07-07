package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class c0 {
    public static final RectF l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public static ConcurrentHashMap<String, Method> f451m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public static ConcurrentHashMap<String, Field> f452n = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f453a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f454b = false;
    public float c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f455d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f456e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f457f = new int[0];
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f461k;

    public static class a extends c {
        @Override // androidx.appcompat.widget.c0.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) c0.e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    public static class b extends a {
        @Override // androidx.appcompat.widget.c0.a, androidx.appcompat.widget.c0.c
        public void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.c0.c
        public boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    public static class c {
        public void a(StaticLayout.Builder builder, TextView textView) {
        }

        public boolean b(TextView textView) {
            return ((Boolean) c0.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    public c0(TextView textView) {
        this.f459i = textView;
        this.f460j = textView.getContext();
        int i3 = Build.VERSION.SDK_INT;
        this.f461k = i3 >= 29 ? new b() : i3 >= 23 ? new a() : new c();
    }

    public static Method d(String str) {
        try {
            Method declaredMethod = f451m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                f451m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e5);
            return null;
        }
    }

    public static <T> T e(Object obj, String str, T t) {
        try {
            return (T) d(str).invoke(obj, new Object[0]);
        } catch (Exception e5) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e5);
            return t;
        }
    }

    public void a() {
        if (i() && this.f453a != 0) {
            if (this.f454b) {
                if (this.f459i.getMeasuredHeight() <= 0 || this.f459i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f461k.b(this.f459i) ? 1048576 : (this.f459i.getMeasuredWidth() - this.f459i.getTotalPaddingLeft()) - this.f459i.getTotalPaddingRight();
                int height = (this.f459i.getHeight() - this.f459i.getCompoundPaddingBottom()) - this.f459i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = l;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float fC = c(rectF);
                    if (fC != this.f459i.getTextSize()) {
                        f(0, fC);
                    }
                }
            }
            this.f454b = true;
        }
    }

    public final int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i3 : iArr) {
            if (i3 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i3)) < 0) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            iArr2[i5] = ((Integer) arrayList.get(i5)).intValue();
        }
        return iArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(RectF rectF) {
        int i3;
        int i5;
        StaticLayout staticLayout;
        boolean z4;
        CharSequence transformation;
        int length = this.f457f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i6 = length - 1;
        int i7 = 0;
        int i8 = 1;
        int i9 = 0;
        while (i8 <= i6) {
            int i10 = (i8 + i6) / 2;
            int i11 = this.f457f[i10];
            CharSequence text = this.f459i.getText();
            TransformationMethod transformationMethod = this.f459i.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f459i)) != null) {
                text = transformation;
            }
            int i12 = Build.VERSION.SDK_INT;
            int maxLines = this.f459i.getMaxLines();
            TextPaint textPaint = this.f458h;
            if (textPaint == null) {
                this.f458h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f458h.set(this.f459i.getPaint());
            this.f458h.setTextSize(i11);
            Layout.Alignment alignment = (Layout.Alignment) e(this.f459i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
            int iRound = Math.round(rectF.right);
            if (i12 >= 23) {
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, i7, text.length(), this.f458h, iRound);
                builderObtain.setAlignment(alignment).setLineSpacing(this.f459i.getLineSpacingExtra(), this.f459i.getLineSpacingMultiplier()).setIncludePad(this.f459i.getIncludeFontPadding()).setBreakStrategy(this.f459i.getBreakStrategy()).setHyphenationFrequency(this.f459i.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
                try {
                    this.f461k.a(builderObtain, this.f459i);
                } catch (ClassCastException unused) {
                    Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
                }
                staticLayout = builderObtain.build();
                i5 = maxLines;
                i3 = -1;
            } else {
                i3 = -1;
                i5 = maxLines;
                staticLayout = new StaticLayout(text, this.f458h, iRound, alignment, this.f459i.getLineSpacingMultiplier(), this.f459i.getLineSpacingExtra(), this.f459i.getIncludeFontPadding());
            }
            if (i5 == i3 || (staticLayout.getLineCount() <= i5 && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == text.length())) {
                z4 = ((float) staticLayout.getHeight()) <= rectF.bottom;
            }
            if (z4) {
                int i13 = i10 + 1;
                i7 = 0;
                i9 = i8;
                i8 = i13;
            } else {
                i9 = i10 - 1;
                i6 = i9;
                i7 = 0;
            }
        }
        return this.f457f[i9];
    }

    public void f(int i3, float f5) {
        Context context = this.f460j;
        float fApplyDimension = TypedValue.applyDimension(i3, f5, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        if (fApplyDimension != this.f459i.getPaint().getTextSize()) {
            this.f459i.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = this.f459i.isInLayout();
            if (this.f459i.getLayout() != null) {
                this.f454b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(this.f459i, new Object[0]);
                    }
                } catch (Exception e5) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e5);
                }
                if (zIsInLayout) {
                    this.f459i.forceLayout();
                } else {
                    this.f459i.requestLayout();
                }
                this.f459i.invalidate();
            }
        }
    }

    public final boolean g() {
        if (i() && this.f453a == 1) {
            if (!this.g || this.f457f.length == 0) {
                int iFloor = ((int) Math.floor((this.f456e - this.f455d) / this.c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i3 = 0; i3 < iFloor; i3++) {
                    iArr[i3] = Math.round((i3 * this.c) + this.f455d);
                }
                this.f457f = b(iArr);
            }
            this.f454b = true;
        } else {
            this.f454b = false;
        }
        return this.f454b;
    }

    public final boolean h() {
        boolean z4 = this.f457f.length > 0;
        this.g = z4;
        if (z4) {
            this.f453a = 1;
            this.f455d = r0[0];
            this.f456e = r0[r1 - 1];
            this.c = -1.0f;
        }
        return z4;
    }

    public final boolean i() {
        return !(this.f459i instanceof k);
    }

    public final void j(float f5, float f6, float f7) {
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f5 + "px) is less or equal to (0px)");
        }
        if (f6 <= f5) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f6 + "px) is less or equal to minimum auto-size text size (" + f5 + "px)");
        }
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f7 + "px) is less or equal to (0px)");
        }
        this.f453a = 1;
        this.f455d = f5;
        this.f456e = f6;
        this.c = f7;
        this.g = false;
    }
}
