package x3;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final Pattern c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f4407d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f4408e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f4410b;

    public u(String str, String str2, String str3, String[] strArr, v2.e eVar) {
        this.f4409a = str;
        this.f4410b = strArr;
    }

    public static final u a(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }
        String strGroup = matcher.group(1);
        s.d.y(strGroup, "typeSubtype.group(1)");
        Locale locale = Locale.US;
        s.d.y(locale, "Locale.US");
        String lowerCase = strGroup.toLowerCase(locale);
        s.d.y(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        String strGroup2 = matcher.group(2);
        s.d.y(strGroup2, "typeSubtype.group(2)");
        String lowerCase2 = strGroup2.toLowerCase(locale);
        s.d.y(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = f4407d.matcher(str);
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                StringBuilder sbL = androidx.activity.result.a.l("Parameter is not formatted correctly: \"");
                String strSubstring = str.substring(iEnd);
                s.d.y(strSubstring, "(this as java.lang.String).substring(startIndex)");
                sbL.append(strSubstring);
                sbL.append("\" for: \"");
                sbL.append(str);
                sbL.append('\"');
                throw new IllegalArgumentException(sbL.toString().toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 != null) {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (w3.g.v0(strGroup4, "'", false, 2) && w3.g.n0(strGroup4, "'", false, 2) && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                    s.d.y(strGroup4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        return new u(str, lowerCase, lowerCase2, (String[]) array, null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && s.d.q(((u) obj).f4409a, this.f4409a);
    }

    public int hashCode() {
        return this.f4409a.hashCode();
    }

    public String toString() {
        return this.f4409a;
    }
}
