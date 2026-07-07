package c4;

import j4.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import n3.j;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import x3.k;
import x3.l;
import x3.r;
import x3.s;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j4.h f1753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j4.h f1754b;

    static {
        h.a aVar = j4.h.f3264j;
        f1753a = aVar.b("\"\\");
        f1754b = aVar.b("\t ,=");
    }

    public static final boolean a(y yVar) {
        if (s.d.q(yVar.f4460f.c, "HEAD")) {
            return false;
        }
        int i3 = yVar.f4462i;
        return (((i3 >= 100 && i3 < 200) || i3 == 204 || i3 == 304) && y3.c.k(yVar) == -1 && !w3.g.o0("chunked", y.y(yVar, "Transfer-Encoding", null, 2), true)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(l lVar, s sVar, r rVar) {
        List listUnmodifiableList;
        List<k> listUnmodifiableList2;
        k kVar;
        List list;
        int i3;
        boolean z4;
        String str;
        String str2;
        s.d.z(lVar, "$this$receiveHeaders");
        s.d.z(sVar, "url");
        s.d.z(rVar, "headers");
        if (lVar == l.f4381d) {
            return;
        }
        k kVar2 = k.f4373n;
        int size = rVar.size();
        ArrayList arrayList = null;
        for (int i5 = 0; i5 < size; i5++) {
            if (w3.g.o0("Set-Cookie", rVar.b(i5), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(rVar.d(i5));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            s.d.y(listUnmodifiableList, "Collections.unmodifiableList(result)");
        } else {
            listUnmodifiableList = j.f3483f;
        }
        List list2 = listUnmodifiableList;
        int size2 = list2.size();
        ArrayList arrayList2 = null;
        int i6 = 0;
        int i7 = 0;
        while (i7 < size2) {
            String str3 = (String) list2.get(i7);
            s.d.z(str3, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = y3.c.f4568a;
            char c = ';';
            int iF = y3.c.f(str3, ';', i6, str3.length());
            char c5 = '=';
            int iF2 = y3.c.f(str3, '=', i6, iF);
            if (iF2 == iF) {
                kVar = null;
                list = list2;
                i3 = size2;
            } else {
                String strZ = y3.c.z(str3, i6, iF2);
                if ((strZ.length() == 0) || y3.c.m(strZ) != -1) {
                    list = list2;
                    i3 = size2;
                } else {
                    String strZ2 = y3.c.z(str3, iF2 + 1, iF);
                    if (y3.c.m(strZ2) == -1) {
                        int i8 = iF + 1;
                        int length = str3.length();
                        long j3 = 253402300799999L;
                        long j5 = -1;
                        list = list2;
                        long jB = 253402300799999L;
                        String str4 = null;
                        String str5 = null;
                        boolean z5 = false;
                        boolean z6 = false;
                        boolean z7 = false;
                        boolean z8 = true;
                        while (true) {
                            if (i8 < length) {
                                int iF3 = y3.c.f(str3, c, i8, length);
                                int iF4 = y3.c.f(str3, c5, i8, iF3);
                                String strZ3 = y3.c.z(str3, i8, iF4);
                                String strZ4 = iF4 < iF3 ? y3.c.z(str3, iF4 + 1, iF3) : "";
                                int i9 = size2;
                                if (w3.g.o0(strZ3, "expires", true)) {
                                    try {
                                        jB = k.b(strZ4, 0, strZ4.length());
                                        z7 = true;
                                    } catch (NumberFormatException | IllegalArgumentException unused) {
                                    }
                                } else if (w3.g.o0(strZ3, "max-age", true)) {
                                    try {
                                        j5 = Long.parseLong(strZ4);
                                    } catch (NumberFormatException e5) {
                                        Pattern patternCompile = Pattern.compile("-?\\d+");
                                        s.d.y(patternCompile, "Pattern.compile(pattern)");
                                        if (!patternCompile.matcher(strZ4).matches()) {
                                            throw e5;
                                        }
                                        if (!w3.g.v0(strZ4, "-", false, 2)) {
                                            j5 = Long.MAX_VALUE;
                                        }
                                        z7 = true;
                                    }
                                    if (j5 <= 0) {
                                        j5 = Long.MIN_VALUE;
                                    }
                                    z7 = true;
                                } else if (w3.g.o0(strZ3, "domain", true)) {
                                    if (!(!w3.g.n0(strZ4, ".", false, 2))) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    String strY = v2.e.Y(w3.j.H0(strZ4, "."));
                                    if (strY == null) {
                                        throw new IllegalArgumentException();
                                    }
                                    z8 = false;
                                    str4 = strY;
                                } else if (w3.g.o0(strZ3, "path", true)) {
                                    str5 = strZ4;
                                } else if (w3.g.o0(strZ3, "secure", true)) {
                                    z5 = true;
                                } else if (w3.g.o0(strZ3, "httponly", true)) {
                                    z6 = true;
                                }
                                i8 = iF3 + 1;
                                c5 = '=';
                                c = ';';
                                size2 = i9;
                            } else {
                                i3 = size2;
                                if (j5 == Long.MIN_VALUE) {
                                    j3 = Long.MIN_VALUE;
                                } else if (j5 != -1) {
                                    long j6 = jCurrentTimeMillis + (j5 <= 9223372036854775L ? j5 * ((long) 1000) : Long.MAX_VALUE);
                                    if (j6 >= jCurrentTimeMillis && j6 <= 253402300799999L) {
                                        j3 = j6;
                                    }
                                } else {
                                    j3 = jB;
                                }
                                String str6 = sVar.f4397e;
                                if (str4 == null) {
                                    str = str6;
                                } else if (!s.d.q(str6, str4)) {
                                    if (w3.g.n0(str6, str4, false, 2) && str6.charAt((str6.length() - str4.length()) - 1) == '.') {
                                        byte[] bArr2 = y3.c.f4568a;
                                        z4 = y3.c.f4572f.a(str6) ? false : true;
                                        if (z4) {
                                            str = str4;
                                        }
                                    }
                                    if (z4) {
                                    }
                                }
                                if (str6.length() != str.length()) {
                                    PublicSuffixDatabase.a aVar = PublicSuffixDatabase.f3528h;
                                    if (PublicSuffixDatabase.g.a(str) == null) {
                                    }
                                }
                                String strSubstring = "/";
                                if (str5 == null || !w3.g.v0(str5, "/", false, 2)) {
                                    String strB = sVar.b();
                                    int iF0 = w3.j.F0(strB, '/', 0, false, 6);
                                    if (iF0 != 0) {
                                        strSubstring = strB.substring(0, iF0);
                                        s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    }
                                    str2 = strSubstring;
                                } else {
                                    str2 = str5;
                                }
                                kVar = new k(strZ, strZ2, j3, str, str2, z5, z6, z7, z8, null);
                            }
                        }
                    }
                }
                kVar = null;
            }
            if (kVar != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(kVar);
            }
            i7++;
            i6 = 0;
            list2 = list;
            size2 = i3;
        }
        if (arrayList2 != null) {
            listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
            s.d.y(listUnmodifiableList2, "Collections.unmodifiableList(cookies)");
        } else {
            listUnmodifiableList2 = j.f3483f;
        }
        if (listUnmodifiableList2.isEmpty()) {
            return;
        }
        lVar.n(sVar, listUnmodifiableList2);
    }
}
