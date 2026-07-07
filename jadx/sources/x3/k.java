package x3;

import c4.c;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f4356j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f4357k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f4358m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k f4359n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4361b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4364f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4366i;

    public k(String str, String str2, long j3, String str3, String str4, boolean z4, boolean z5, boolean z6, boolean z7, v2.e eVar) {
        this.f4360a = str;
        this.f4361b = str2;
        this.c = j3;
        this.f4362d = str3;
        this.f4363e = str4;
        this.f4364f = z4;
        this.g = z5;
        this.f4365h = z6;
        this.f4366i = z7;
    }

    public static final int a(String str, int i3, int i5, boolean z4) {
        while (i3 < i5) {
            char cCharAt = str.charAt(i3);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && '9' >= cCharAt) || (('a' <= cCharAt && 'z' >= cCharAt) || (('A' <= cCharAt && 'Z' >= cCharAt) || cCharAt == ':'))) == (!z4)) {
                return i3;
            }
            i3++;
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long b(String str, int i3, int i5) {
        int iA = a(str, i3, i5, false);
        Matcher matcher = f4358m.matcher(str);
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int iD0 = -1;
        int i9 = -1;
        int i10 = -1;
        while (iA < i5) {
            int iA2 = a(str, iA + 1, i5, true);
            matcher.region(iA, iA2);
            if (i7 == -1 && matcher.usePattern(f4358m).matches()) {
                String strGroup = matcher.group(1);
                s.d.y(strGroup, "matcher.group(1)");
                int i11 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                s.d.y(strGroup2, "matcher.group(2)");
                int i12 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                s.d.y(strGroup3, "matcher.group(3)");
                i10 = Integer.parseInt(strGroup3);
                i9 = i12;
                i7 = i11;
            } else if (i8 == -1 && matcher.usePattern(l).matches()) {
                String strGroup4 = matcher.group(1);
                s.d.y(strGroup4, "matcher.group(1)");
                i8 = Integer.parseInt(strGroup4);
            } else if (iD0 == -1) {
                Pattern pattern = f4357k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    s.d.y(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    s.d.y(locale, "Locale.US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    s.d.y(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    String strPattern = pattern.pattern();
                    s.d.y(strPattern, "MONTH_PATTERN.pattern()");
                    iD0 = w3.j.D0(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i6 == -1 && matcher.usePattern(f4356j).matches()) {
                    String strGroup6 = matcher.group(1);
                    s.d.y(strGroup6, "matcher.group(1)");
                    i6 = Integer.parseInt(strGroup6);
                }
            }
            iA = a(str, iA2 + 1, i5, false);
        }
        if (70 <= i6 && 99 >= i6) {
            i6 += 1900;
        }
        if (i6 >= 0 && 69 >= i6) {
            i6 += 2000;
        }
        if (!(i6 >= 1601)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(iD0 != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(1 <= i8 && 31 >= i8)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(i7 >= 0 && 23 >= i7)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(i9 >= 0 && 59 >= i9)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(i10 >= 0 && 59 >= i10)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(y3.c.f4557e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i6);
        gregorianCalendar.set(2, iD0 - 1);
        gregorianCalendar.set(5, i8);
        gregorianCalendar.set(11, i7);
        gregorianCalendar.set(12, i9);
        gregorianCalendar.set(13, i10);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (s.d.q(kVar.f4360a, this.f4360a) && s.d.q(kVar.f4361b, this.f4361b) && kVar.c == this.c && s.d.q(kVar.f4362d, this.f4362d) && s.d.q(kVar.f4363e, this.f4363e) && kVar.f4364f == this.f4364f && kVar.g == this.g && kVar.f4365h == this.f4365h && kVar.f4366i == this.f4366i) {
                return true;
            }
        }
        return false;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        int iHashCode = (this.f4361b.hashCode() + ((this.f4360a.hashCode() + 527) * 31)) * 31;
        long j3 = this.c;
        return ((((((((this.f4363e.hashCode() + ((this.f4362d.hashCode() + ((iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31)) * 31) + (this.f4364f ? 1231 : 1237)) * 31) + (this.g ? 1231 : 1237)) * 31) + (this.f4365h ? 1231 : 1237)) * 31) + (this.f4366i ? 1231 : 1237);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4360a);
        sb.append('=');
        sb.append(this.f4361b);
        if (this.f4365h) {
            if (this.c == Long.MIN_VALUE) {
                str = "; max-age=0";
            } else {
                sb.append("; expires=");
                Date date = new Date(this.c);
                c.a aVar = c4.c.f1737a;
                str = c4.c.f1737a.get().format(date);
                s.d.y(str, "STANDARD_DATE_FORMAT.get().format(this)");
            }
            sb.append(str);
        }
        if (!this.f4366i) {
            sb.append("; domain=");
            sb.append(this.f4362d);
        }
        sb.append("; path=");
        sb.append(this.f4363e);
        if (this.f4364f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        s.d.y(string, "toString()");
        return string;
    }
}
