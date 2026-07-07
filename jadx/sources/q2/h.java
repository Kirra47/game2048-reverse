package q2;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f3719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Constructor<StaticLayout> f3720k;
    public static Object l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f3721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f3722b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3723d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3726h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f3724e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3725f = Integer.MAX_VALUE;
    public boolean g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextUtils.TruncateAt f3727i = null;

    public static class a extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public a(Throwable th) {
            StringBuilder sbL = androidx.activity.result.a.l("Error thrown initializing StaticLayout ");
            sbL.append(th.getMessage());
            super(sbL.toString(), th);
        }
    }

    public h(CharSequence charSequence, TextPaint textPaint, int i3) {
        this.f3721a = charSequence;
        this.f3722b = textPaint;
        this.c = i3;
        this.f3723d = charSequence.length();
    }

    public StaticLayout a() throws a {
        if (this.f3721a == null) {
            this.f3721a = "";
        }
        int iMax = Math.max(0, this.c);
        CharSequence charSequenceEllipsize = this.f3721a;
        if (this.f3725f == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f3722b, iMax, this.f3727i);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f3723d);
        this.f3723d = iMin;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            if (this.f3726h) {
                this.f3724e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, this.f3722b, iMax);
            builderObtain.setAlignment(this.f3724e);
            builderObtain.setIncludePad(this.g);
            builderObtain.setTextDirection(this.f3726h ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.f3727i;
            if (truncateAt != null) {
                builderObtain.setEllipsize(truncateAt);
            }
            builderObtain.setMaxLines(this.f3725f);
            return builderObtain.build();
        }
        if (!f3719j) {
            try {
                l = this.f3726h && i3 >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                f3720k = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f3719j = true;
            } catch (Exception e5) {
                throw new a(e5);
            }
        }
        try {
            Constructor<StaticLayout> constructor = f3720k;
            Objects.requireNonNull(constructor);
            Object obj = l;
            Objects.requireNonNull(obj);
            return constructor.newInstance(charSequenceEllipsize, 0, Integer.valueOf(this.f3723d), this.f3722b, Integer.valueOf(iMax), this.f3724e, obj, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.g), null, Integer.valueOf(iMax), Integer.valueOf(this.f3725f));
        } catch (Exception e6) {
            throw new a(e6);
        }
    }
}
