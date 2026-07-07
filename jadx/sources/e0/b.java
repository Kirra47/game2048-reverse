package e0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements Spannable {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextPaint f2608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextDirectionHeuristic f2609b;
        public final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2610d;

        public a(PrecomputedText.Params params) {
            this.f2608a = params.getTextPaint();
            this.f2609b = params.getTextDirection();
            this.c = params.getBreakStrategy();
            this.f2610d = params.getHyphenationFrequency();
        }

        @SuppressLint({"NewApi"})
        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i3, int i5) {
            if (Build.VERSION.SDK_INT >= 29) {
                new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i3).setHyphenationFrequency(i5).setTextDirection(textDirectionHeuristic).build();
            }
            this.f2608a = textPaint;
            this.f2609b = textDirectionHeuristic;
            this.c = i3;
            this.f2610d = i5;
        }

        public boolean a(a aVar) {
            int i3 = Build.VERSION.SDK_INT;
            if ((i3 >= 23 && (this.c != aVar.c || this.f2610d != aVar.f2610d)) || this.f2608a.getTextSize() != aVar.f2608a.getTextSize() || this.f2608a.getTextScaleX() != aVar.f2608a.getTextScaleX() || this.f2608a.getTextSkewX() != aVar.f2608a.getTextSkewX() || this.f2608a.getLetterSpacing() != aVar.f2608a.getLetterSpacing() || !TextUtils.equals(this.f2608a.getFontFeatureSettings(), aVar.f2608a.getFontFeatureSettings()) || this.f2608a.getFlags() != aVar.f2608a.getFlags()) {
                return false;
            }
            if (i3 >= 24) {
                if (!this.f2608a.getTextLocales().equals(aVar.f2608a.getTextLocales())) {
                    return false;
                }
            } else if (!this.f2608a.getTextLocale().equals(aVar.f2608a.getTextLocale())) {
                return false;
            }
            return this.f2608a.getTypeface() == null ? aVar.f2608a.getTypeface() == null : this.f2608a.getTypeface().equals(aVar.f2608a.getTypeface());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f2609b == aVar.f2609b;
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? Objects.hash(Float.valueOf(this.f2608a.getTextSize()), Float.valueOf(this.f2608a.getTextScaleX()), Float.valueOf(this.f2608a.getTextSkewX()), Float.valueOf(this.f2608a.getLetterSpacing()), Integer.valueOf(this.f2608a.getFlags()), this.f2608a.getTextLocales(), this.f2608a.getTypeface(), Boolean.valueOf(this.f2608a.isElegantTextHeight()), this.f2609b, Integer.valueOf(this.c), Integer.valueOf(this.f2610d)) : Objects.hash(Float.valueOf(this.f2608a.getTextSize()), Float.valueOf(this.f2608a.getTextScaleX()), Float.valueOf(this.f2608a.getTextSkewX()), Float.valueOf(this.f2608a.getLetterSpacing()), Integer.valueOf(this.f2608a.getFlags()), this.f2608a.getTextLocale(), this.f2608a.getTypeface(), Boolean.valueOf(this.f2608a.isElegantTextHeight()), this.f2609b, Integer.valueOf(this.c), Integer.valueOf(this.f2610d));
        }

        public String toString() {
            StringBuilder sbL;
            Object textLocale;
            StringBuilder sb = new StringBuilder("{");
            StringBuilder sbL2 = androidx.activity.result.a.l("textSize=");
            sbL2.append(this.f2608a.getTextSize());
            sb.append(sbL2.toString());
            sb.append(", textScaleX=" + this.f2608a.getTextScaleX());
            sb.append(", textSkewX=" + this.f2608a.getTextSkewX());
            int i3 = Build.VERSION.SDK_INT;
            StringBuilder sbL3 = androidx.activity.result.a.l(", letterSpacing=");
            sbL3.append(this.f2608a.getLetterSpacing());
            sb.append(sbL3.toString());
            sb.append(", elegantTextHeight=" + this.f2608a.isElegantTextHeight());
            if (i3 >= 24) {
                sbL = androidx.activity.result.a.l(", textLocale=");
                textLocale = this.f2608a.getTextLocales();
            } else {
                sbL = androidx.activity.result.a.l(", textLocale=");
                textLocale = this.f2608a.getTextLocale();
            }
            sbL.append(textLocale);
            sb.append(sbL.toString());
            StringBuilder sbL4 = androidx.activity.result.a.l(", typeface=");
            sbL4.append(this.f2608a.getTypeface());
            sb.append(sbL4.toString());
            if (i3 >= 26) {
                StringBuilder sbL5 = androidx.activity.result.a.l(", variationSettings=");
                sbL5.append(this.f2608a.getFontVariationSettings());
                sb.append(sbL5.toString());
            }
            StringBuilder sbL6 = androidx.activity.result.a.l(", textDir=");
            sbL6.append(this.f2609b);
            sb.append(sbL6.toString());
            sb.append(", breakStrategy=" + this.c);
            sb.append(", hyphenationFrequency=" + this.f2610d);
            sb.append("}");
            return sb.toString();
        }
    }

    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        throw null;
    }

    @Override // android.text.Spanned
    @SuppressLint({"NewApi"})
    public <T> T[] getSpans(int i3, int i5, Class<T> cls) {
        int i6 = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // java.lang.CharSequence
    public int length() {
        throw null;
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i3, int i5, Class cls) {
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        int i3 = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // android.text.Spannable
    @SuppressLint({"NewApi"})
    public void setSpan(Object obj, int i3, int i5, int i6) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        int i7 = Build.VERSION.SDK_INT;
        throw null;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i3, int i5) {
        throw null;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        throw null;
    }
}
