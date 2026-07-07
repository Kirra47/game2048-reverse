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
    public static boolean f3733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Constructor<StaticLayout> f3734k;
    public static Object l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f3735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f3736b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3737d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3740h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f3738e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3739f = Integer.MAX_VALUE;
    public boolean g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextUtils.TruncateAt f3741i = null;

    public static class a extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public a(Throwable th) {
            StringBuilder sbL = androidx.activity.result.a.l("Error thrown initializing StaticLayout ");
            sbL.append(th.getMessage());
            super(sbL.toString(), th);
        }
    }

    public h(CharSequence charSequence, TextPaint textPaint, int i3) {
        this.f3735a = charSequence;
        this.f3736b = textPaint;
        this.c = i3;
        this.f3737d = charSequence.length();
    }

    public StaticLayout a() throws a {
        if (this.f3735a == null) {
            this.f3735a = "";
        }
        int iMax = Math.max(0, this.c);
        CharSequence charSequenceEllipsize = this.f3735a;
        if (this.f3739f == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f3736b, iMax, this.f3741i);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f3737d);
        this.f3737d = iMin;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            if (this.f3740h) {
                this.f3738e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, this.f3736b, iMax);
            builderObtain.setAlignment(this.f3738e);
            builderObtain.setIncludePad(this.g);
            builderObtain.setTextDirection(this.f3740h ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.f3741i;
            if (truncateAt != null) {
                builderObtain.setEllipsize(truncateAt);
            }
            builderObtain.setMaxLines(this.f3739f);
            return builderObtain.build();
        }
        if (!f3733j) {
            try {
                l = this.f3740h && i3 >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                f3734k = declaredConstructor;
                declaredConstructor.setAccessible(true);
                f3733j = true;
            } catch (Exception e5) {
                throw new a(e5);
            }
        }
        try {
            Constructor<StaticLayout> constructor = f3734k;
            Objects.requireNonNull(constructor);
            Object obj = l;
            Objects.requireNonNull(obj);
            return constructor.newInstance(charSequenceEllipsize, 0, Integer.valueOf(this.f3737d), this.f3736b, Integer.valueOf(iMax), this.f3738e, obj, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.g), null, Integer.valueOf(iMax), Integer.valueOf(this.f3739f));
        } catch (Exception e6) {
            throw new a(e6);
        }
    }
}
