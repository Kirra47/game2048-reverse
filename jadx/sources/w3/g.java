package w3;

import java.util.Collection;
import java.util.Iterator;
import n3.m;

/* JADX INFO: loaded from: classes.dex */
public class g extends f {
    public static boolean n0(String str, String str2, boolean z4, int i3) {
        if ((i3 & 2) != 0) {
            z4 = false;
        }
        s.d.z(str, "$this$endsWith");
        s.d.z(str2, "suffix");
        return !z4 ? str.endsWith(str2) : q0(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static final boolean o0(String str, String str2, boolean z4) {
        return str == null ? str2 == null : !z4 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static final boolean p0(CharSequence charSequence) {
        boolean z4;
        s.d.z(charSequence, "$this$isBlank");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable cVar = new u3.c(0, charSequence.length() - 1);
        if ((cVar instanceof Collection) && ((Collection) cVar).isEmpty()) {
            z4 = true;
        } else {
            Iterator<Integer> it = cVar.iterator();
            while (((u3.b) it).g) {
                if (!v2.e.M(charSequence.charAt(((m) it).a()))) {
                    z4 = false;
                    break;
                }
            }
            z4 = true;
        }
        return z4;
    }

    public static final boolean q0(String str, int i3, String str2, int i5, int i6, boolean z4) {
        s.d.z(str, "$this$regionMatches");
        s.d.z(str2, "other");
        return !z4 ? str.regionMatches(i3, str2, i5, i6) : str.regionMatches(z4, i3, str2, i5, i6);
    }

    public static String r0(String str, String str2, String str3, boolean z4, int i3) {
        int i5 = 0;
        if ((i3 & 4) != 0) {
            z4 = false;
        }
        s.d.z(str, "$this$replace");
        int iZ0 = j.z0(str, str2, 0, z4);
        if (iZ0 < 0) {
            return str;
        }
        int length = str2.length();
        int i6 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i5, iZ0);
            sb.append(str3);
            i5 = iZ0 + length;
            if (iZ0 >= str.length()) {
                break;
            }
            iZ0 = j.z0(str, str2, iZ0 + i6, z4);
        } while (iZ0 > 0);
        sb.append((CharSequence) str, i5, str.length());
        String string = sb.toString();
        s.d.y(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static final boolean s0(String str, String str2, int i3, boolean z4) {
        s.d.z(str, "$this$startsWith");
        s.d.z(str2, "prefix");
        return !z4 ? str.startsWith(str2, i3) : q0(str, i3, str2, 0, str2.length(), z4);
    }

    public static final boolean t0(String str, String str2, boolean z4) {
        s.d.z(str, "$this$startsWith");
        s.d.z(str2, "prefix");
        return !z4 ? str.startsWith(str2) : q0(str, 0, str2, 0, str2.length(), z4);
    }

    public static /* synthetic */ boolean u0(String str, String str2, int i3, boolean z4, int i5) {
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return s0(str, str2, i3, z4);
    }

    public static /* synthetic */ boolean v0(String str, String str2, boolean z4, int i3) {
        if ((i3 & 2) != 0) {
            z4 = false;
        }
        return t0(str, str2, z4);
    }
}
