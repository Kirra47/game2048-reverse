package w3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j extends g {
    public static final int A0(CharSequence charSequence, CharSequence charSequence2, int i3, int i5, boolean z4, boolean z5) {
        u3.a aVarT;
        if (z5) {
            int iY0 = y0(charSequence);
            if (i3 > iY0) {
                i3 = iY0;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            aVarT = v2.e.t(i3, i5);
        } else {
            if (i3 < 0) {
                i3 = 0;
            }
            int length = charSequence.length();
            if (i5 > length) {
                i5 = length;
            }
            aVarT = new u3.c(i3, i5);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int i6 = aVarT.f4063f;
            int i7 = aVarT.g;
            int i8 = aVarT.f4064h;
            if (i8 >= 0) {
                if (i6 > i7) {
                    return -1;
                }
            } else if (i6 < i7) {
                return -1;
            }
            while (!g.q0((String) charSequence2, 0, (String) charSequence, i6, charSequence2.length(), z4)) {
                if (i6 == i7) {
                    return -1;
                }
                i6 += i8;
            }
            return i6;
        }
        int i9 = aVarT.f4063f;
        int i10 = aVarT.g;
        int i11 = aVarT.f4064h;
        if (i11 >= 0) {
            if (i9 > i10) {
                return -1;
            }
        } else if (i9 < i10) {
            return -1;
        }
        while (!G0(charSequence2, 0, charSequence, i9, charSequence2.length(), z4)) {
            if (i9 == i10) {
                return -1;
            }
            i9 += i11;
        }
        return i9;
    }

    public static /* synthetic */ int B0(CharSequence charSequence, CharSequence charSequence2, int i3, int i5, boolean z4, boolean z5, int i6) {
        return A0(charSequence, charSequence2, i3, i5, z4, (i6 & 16) != 0 ? false : z5);
    }

    public static int C0(CharSequence charSequence, char c, int i3, boolean z4, int i5) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        s.d.z(charSequence, "$this$indexOf");
        return (z4 || !(charSequence instanceof String)) ? E0(charSequence, new char[]{c}, i3, z4) : ((String) charSequence).indexOf(c, i3);
    }

    public static /* synthetic */ int D0(CharSequence charSequence, String str, int i3, boolean z4, int i5) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return z0(charSequence, str, i3, z4);
    }

    public static final int E0(CharSequence charSequence, char[] cArr, int i3, boolean z4) {
        boolean z5;
        s.d.z(cArr, "chars");
        if (!z4 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(n3.d.l0(cArr), i3);
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iY0 = y0(charSequence);
        if (i3 > iY0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i3);
            int length = cArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    z5 = false;
                    break;
                }
                if (v2.e.v(cArr[i5], cCharAt, z4)) {
                    z5 = true;
                    break;
                }
                i5++;
            }
            if (z5) {
                return i3;
            }
            if (i3 == iY0) {
                return -1;
            }
            i3++;
        }
    }

    public static int F0(CharSequence charSequence, char c, int i3, boolean z4, int i5) {
        boolean z5;
        if ((i5 & 2) != 0) {
            i3 = y0(charSequence);
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        if (!z4) {
            return ((String) charSequence).lastIndexOf(c, i3);
        }
        char[] cArr = {c};
        if (!z4) {
            return ((String) charSequence).lastIndexOf(n3.d.l0(cArr), i3);
        }
        int iY0 = y0(charSequence);
        if (i3 > iY0) {
            i3 = iY0;
        }
        while (i3 >= 0) {
            char cCharAt = charSequence.charAt(i3);
            int i6 = 0;
            while (true) {
                if (i6 >= 1) {
                    z5 = false;
                    break;
                }
                if (v2.e.v(cArr[i6], cCharAt, z4)) {
                    z5 = true;
                    break;
                }
                i6++;
            }
            if (z5) {
                return i3;
            }
            i3--;
        }
        return -1;
    }

    public static final boolean G0(CharSequence charSequence, int i3, CharSequence charSequence2, int i5, int i6, boolean z4) {
        s.d.z(charSequence, "$this$regionMatchesImpl");
        s.d.z(charSequence2, "other");
        if (i5 < 0 || i3 < 0 || i3 > charSequence.length() - i6 || i5 > charSequence2.length() - i6) {
            return false;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            if (!v2.e.v(charSequence.charAt(i3 + i7), charSequence2.charAt(i5 + i7), z4)) {
                return false;
            }
        }
        return true;
    }

    public static final String H0(String str, CharSequence charSequence) {
        if (!g.v0(str, (String) charSequence, false, 2)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        s.d.y(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static List I0(CharSequence charSequence, char[] cArr, boolean z4, int i3, int i5) {
        int length = 0;
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        s.d.z(charSequence, "$this$split");
        int i6 = 10;
        if (cArr.length != 1) {
            if (!(i3 >= 0)) {
                throw new IllegalArgumentException(("Limit must be non-negative, but was " + i3 + '.').toString());
            }
            v3.d dVar = new v3.d(new b(charSequence, 0, i3, new h(cArr, z4)));
            ArrayList arrayList = new ArrayList(n3.d.h0(dVar, 10));
            Iterator<Object> it = dVar.iterator();
            while (it.hasNext()) {
                arrayList.add(J0(charSequence, (u3.c) it.next()));
            }
            return arrayList;
        }
        String strValueOf = String.valueOf(cArr[0]);
        if (!(i3 >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i3 + '.').toString());
        }
        int iZ0 = z0(charSequence, strValueOf, 0, z4);
        if (iZ0 == -1 || i3 == 1) {
            return s.d.S(charSequence.toString());
        }
        boolean z5 = i3 > 0;
        if (z5 && i3 <= 10) {
            i6 = i3;
        }
        ArrayList arrayList2 = new ArrayList(i6);
        do {
            arrayList2.add(charSequence.subSequence(length, iZ0).toString());
            length = strValueOf.length() + iZ0;
            if (z5 && arrayList2.size() == i3 - 1) {
                break;
            }
            iZ0 = z0(charSequence, strValueOf, length, z4);
        } while (iZ0 != -1);
        arrayList2.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList2;
    }

    public static final String J0(CharSequence charSequence, u3.c cVar) {
        s.d.z(charSequence, "$this$substring");
        s.d.z(cVar, "range");
        return charSequence.subSequence(Integer.valueOf(cVar.f4063f).intValue(), Integer.valueOf(cVar.g).intValue() + 1).toString();
    }

    public static final CharSequence K0(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        int i3 = 0;
        boolean z4 = false;
        while (i3 <= length) {
            boolean zM = v2.e.M(charSequence.charAt(!z4 ? i3 : length));
            if (z4) {
                if (!zM) {
                    break;
                }
                length--;
            } else if (zM) {
                i3++;
            } else {
                z4 = true;
            }
        }
        return charSequence.subSequence(i3, length + 1);
    }

    public static boolean w0(CharSequence charSequence, char c, boolean z4, int i3) {
        if ((i3 & 2) != 0) {
            z4 = false;
        }
        s.d.z(charSequence, "$this$contains");
        return C0(charSequence, c, 0, z4, 2) >= 0;
    }

    public static boolean x0(CharSequence charSequence, CharSequence charSequence2, boolean z4, int i3) {
        if ((i3 & 2) != 0) {
            z4 = false;
        }
        s.d.z(charSequence, "$this$contains");
        return D0(charSequence, (String) charSequence2, 0, z4, 2) >= 0;
    }

    public static final int y0(CharSequence charSequence) {
        s.d.z(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    public static final int z0(CharSequence charSequence, String str, int i3, boolean z4) {
        s.d.z(charSequence, "$this$indexOf");
        s.d.z(str, "string");
        return (z4 || !(charSequence instanceof String)) ? B0(charSequence, str, i3, charSequence.length(), z4, false, 16) : ((String) charSequence).indexOf(str, i3);
    }
}
