package d4;

import j4.g;
import java.util.ArrayList;
import java.util.Objects;
import s.d;
import w3.j;
import x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2589a = 262144;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f2590b;

    public a(g gVar) {
        this.f2590b = gVar;
    }

    public final r a() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                return new r((String[]) array, null);
            }
            int iC0 = j.C0(strB, ':', 1, false, 4);
            if (iC0 != -1) {
                String strSubstring = strB.substring(0, iC0);
                d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                strB = strB.substring(iC0 + 1);
                d.y(strB, "(this as java.lang.String).substring(startIndex)");
                arrayList.add(strSubstring);
            } else {
                if (strB.charAt(0) == ':') {
                    strB = strB.substring(1);
                    d.y(strB, "(this as java.lang.String).substring(startIndex)");
                }
                arrayList.add("");
            }
            arrayList.add(j.K0(strB).toString());
        }
    }

    public final String b() {
        String strH = this.f2590b.h(this.f2589a);
        this.f2589a -= (long) strH.length();
        return strH;
    }
}
