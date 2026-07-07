package n3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class d extends s.d {
    public static final List g0(Object[] objArr) {
        s.d.z(objArr, "$this$asList");
        List listAsList = Arrays.asList(objArr);
        s.d.y(listAsList, "ArraysUtilJVM.asList(this)");
        return listAsList;
    }

    public static final int h0(Iterable iterable, int i3) {
        s.d.z(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i3;
    }

    public static final byte[] i0(byte[] bArr, byte[] bArr2, int i3, int i5, int i6) {
        s.d.z(bArr, "$this$copyInto");
        s.d.z(bArr2, "destination");
        System.arraycopy(bArr, i5, bArr2, i3, i6 - i5);
        return bArr2;
    }

    public static /* synthetic */ byte[] j0(byte[] bArr, byte[] bArr2, int i3, int i5, int i6, int i7) {
        if ((i7 & 2) != 0) {
            i3 = 0;
        }
        if ((i7 & 4) != 0) {
            i5 = 0;
        }
        if ((i7 & 8) != 0) {
            i6 = bArr.length;
        }
        i0(bArr, bArr2, i3, i5, i6);
        return bArr2;
    }

    public static final byte[] k0(byte[] bArr, int i3, int i5) {
        s.d.z(bArr, "$this$copyOfRangeImpl");
        int length = bArr.length;
        if (i5 <= length) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i5);
            s.d.y(bArrCopyOfRange, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
            return bArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i5 + ") is greater than size (" + length + ").");
    }

    public static final char l0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static String m0(String str, String str2, int i3) {
        String strSubstring;
        String str3 = (i3 & 1) != 0 ? "|" : null;
        s.d.z(str, "$this$trimMargin");
        s.d.z(str3, "marginPrefix");
        if (!(!w3.g.p0(str3))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        w3.b bVar = new w3.b(str, 0, 0, new w3.i(g0(new String[]{"\r\n", "\n", "\r"}), false));
        ArrayList arrayList = new ArrayList();
        for (u3.c cVar : bVar) {
            s.d.z(cVar, "it");
            arrayList.add(w3.j.J0(str, cVar));
        }
        List listW = s.d.W(arrayList);
        int size = (listW.size() * 0) + str.length();
        int size2 = listW.size() - 1;
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        for (Object obj : listW) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                s.d.e0();
                throw null;
            }
            String str4 = (String) obj;
            if ((i5 == 0 || i5 == size2) && w3.g.p0(str4)) {
                str4 = null;
            } else {
                int length = str4.length();
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        i7 = -1;
                        break;
                    }
                    if (!v2.e.M(str4.charAt(i7))) {
                        break;
                    }
                    i7++;
                }
                if (i7 != -1 && w3.g.u0(str4, str3, i7, false, 4)) {
                    strSubstring = str4.substring(str3.length() + i7);
                    s.d.y(strSubstring, "(this as java.lang.String).substring(startIndex)");
                } else {
                    strSubstring = null;
                }
                if (strSubstring != null) {
                    str4 = strSubstring;
                }
            }
            if (str4 != null) {
                arrayList2.add(str4);
            }
            i5 = i6;
        }
        StringBuilder sb = new StringBuilder(size);
        h.p0(arrayList2, sb, "\n", "", "", -1, "...", null);
        String string = sb.toString();
        s.d.y(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }
}
