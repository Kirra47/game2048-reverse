package x3;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4381b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4384f;
    public final List<String> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4386i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f4379k = new b(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final char[] f4378j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4387a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f4389d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<String> f4391f;
        public List<String> g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f4392h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4388b = "";
        public String c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4390e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f4391f = arrayList;
            arrayList.add("");
        }

        public final s a() {
            ArrayList arrayList;
            String str = this.f4387a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = s.f4379k;
            String strD = b.d(bVar, this.f4388b, 0, 0, false, 7);
            String strD2 = b.d(bVar, this.c, 0, 0, false, 7);
            String str2 = this.f4389d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iB = b();
            List<String> list = this.f4391f;
            ArrayList arrayList2 = new ArrayList(n3.d.h0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.d(s.f4379k, (String) it.next(), 0, 0, false, 7));
            }
            List<String> list2 = this.g;
            if (list2 != null) {
                arrayList = new ArrayList(n3.d.h0(list2, 10));
                for (String str3 : list2) {
                    arrayList.add(str3 != null ? b.d(s.f4379k, str3, 0, 0, true, 3) : null);
                }
            } else {
                arrayList = null;
            }
            String str4 = this.f4392h;
            return new s(str, strD, strD2, str2, iB, arrayList2, arrayList, str4 != null ? b.d(s.f4379k, str4, 0, 0, false, 7) : null, toString());
        }

        public final int b() {
            int i3 = this.f4390e;
            if (i3 != -1) {
                return i3;
            }
            String str = this.f4387a;
            s.d.x(str);
            int iHashCode = str.hashCode();
            if (iHashCode != 3213448) {
                if (iHashCode == 99617003 && str.equals("https")) {
                    return 443;
                }
            } else if (str.equals("http")) {
                return 80;
            }
            return -1;
        }

        public final a c(String str) {
            List<String> listE;
            if (str != null) {
                b bVar = s.f4379k;
                listE = bVar.e(b.a(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211));
            } else {
                listE = null;
            }
            this.g = listE;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v19, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final a d(s sVar, String str) {
            int i3;
            char c;
            char c5;
            int iG;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            boolean z4;
            a aVar;
            a aVar2;
            int i13;
            int i14;
            String str2;
            int i15;
            String str3;
            ?? r32;
            String str4;
            int i16;
            a aVar3;
            int i17;
            String str5;
            char cCharAt;
            byte[] bArr = y3.c.f4554a;
            int iN = y3.c.n(str, 0, str.length());
            int iO = y3.c.o(str, iN, str.length());
            char c6 = ':';
            char c7 = 65535;
            if (iO - iN < 2) {
                i3 = -1;
            } else {
                char cCharAt2 = str.charAt(iN);
                char c8 = 'a';
                char c9 = 'z';
                if ((s.d.D(cCharAt2, 97) >= 0 && s.d.D(cCharAt2, 122) <= 0) || (s.d.D(cCharAt2, 65) >= 0 && s.d.D(cCharAt2, 90) <= 0)) {
                    i3 = iN;
                    while (true) {
                        i3++;
                        if (i3 < iO) {
                            char cCharAt3 = str.charAt(i3);
                            if ((c8 > cCharAt3 || c9 < cCharAt3) && (('A' > cCharAt3 || 'Z' < cCharAt3) && (('0' > cCharAt3 || '9' < cCharAt3) && cCharAt3 != '+' && cCharAt3 != '-' && cCharAt3 != '.'))) {
                                if (cCharAt3 != ':') {
                                    break;
                                }
                            } else {
                                c8 = 'a';
                                c9 = 'z';
                            }
                        } else {
                            break;
                        }
                    }
                    i3 = -1;
                }
            }
            if (i3 != -1) {
                if (w3.g.s0(str, "https:", iN, true)) {
                    this.f4387a = "https";
                    iN += 6;
                } else {
                    if (!w3.g.s0(str, "http:", iN, true)) {
                        StringBuilder sbL = androidx.activity.result.a.l("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = str.substring(0, i3);
                        s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sbL.append(strSubstring);
                        sbL.append("'");
                        throw new IllegalArgumentException(sbL.toString());
                    }
                    this.f4387a = "http";
                    iN += 5;
                }
            } else {
                if (sVar == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f4387a = sVar.f4381b;
            }
            int i18 = 0;
            int i19 = iN;
            while (true) {
                c = '\\';
                c5 = '/';
                if (i19 >= iO || !((cCharAt = str.charAt(i19)) == '\\' || cCharAt == '/')) {
                    break;
                }
                i18++;
                i19++;
            }
            char c10 = '?';
            if (i18 >= 2 || sVar == null || (true ^ s.d.q(sVar.f4381b, this.f4387a))) {
                int i20 = iN + i18;
                char c11 = '#';
                boolean z5 = false;
                boolean z6 = false;
                while (true) {
                    iG = y3.c.g(str, "@/\\?#", i20, iO);
                    char cCharAt4 = iG != iO ? str.charAt(iG) : (char) 65535;
                    if (cCharAt4 == c7 || cCharAt4 == c11 || cCharAt4 == c5 || cCharAt4 == c || cCharAt4 == c10) {
                        break;
                    }
                    if (cCharAt4 != '@') {
                        i12 = iO;
                    } else {
                        if (z5) {
                            boolean z7 = z5;
                            i11 = iG;
                            StringBuilder sb = new StringBuilder();
                            sb.append(this.c);
                            sb.append("%40");
                            i12 = iO;
                            sb.append(b.a(s.f4379k, str, i20, i11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240));
                            this.c = sb.toString();
                            z4 = z7;
                        } else {
                            int iF = y3.c.f(str, c6, i20, iG);
                            b bVar = s.f4379k;
                            boolean z8 = z5;
                            i11 = iG;
                            String strA = b.a(bVar, str, i20, iF, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240);
                            if (z6) {
                                strA = this.f4388b + "%40" + strA;
                            }
                            this.f4388b = strA;
                            if (iF != i11) {
                                this.c = b.a(bVar, str, iF + 1, i11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240);
                                z4 = true;
                            } else {
                                z4 = z8;
                            }
                            z6 = true;
                            i12 = iO;
                        }
                        i20 = i11 + 1;
                        z5 = z4;
                    }
                    c11 = '#';
                    c10 = '?';
                    c5 = '/';
                    c = '\\';
                    c7 = 65535;
                    c6 = ':';
                    iO = i12;
                }
                i5 = iO;
                int i21 = i20;
                while (true) {
                    if (i21 < iG) {
                        char cCharAt5 = str.charAt(i21);
                        if (cCharAt5 == ':') {
                            i6 = i21;
                            break;
                        }
                        if (cCharAt5 == '[') {
                            do {
                                i21++;
                                if (i21 < iG) {
                                }
                            } while (str.charAt(i21) != ']');
                        }
                        i21++;
                    } else {
                        i6 = iG;
                        break;
                    }
                }
                int i22 = i6 + 1;
                char c12 = '\"';
                if (i22 < iG) {
                    b bVar2 = s.f4379k;
                    this.f4389d = v2.e.Y(b.d(bVar2, str, i20, i6, false, 4));
                    i7 = i20;
                    try {
                        i10 = Integer.parseInt(b.a(bVar2, str, i22, iG, "", false, false, false, false, null, 248));
                    } catch (NumberFormatException unused) {
                    }
                    if (1 <= i10 && 65535 >= i10) {
                        i9 = 1;
                    } else {
                        i9 = 1;
                        i10 = -1;
                    }
                    this.f4390e = i10;
                    if (!(i10 != -1)) {
                        StringBuilder sbL2 = androidx.activity.result.a.l("Invalid URL port: \"");
                        String strSubstring2 = str.substring(i22, iG);
                        s.d.y(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sbL2.append(strSubstring2);
                        sbL2.append('\"');
                        throw new IllegalArgumentException(sbL2.toString().toString());
                    }
                    c12 = '\"';
                    i8 = i9;
                } else {
                    i7 = i20;
                    b bVar3 = s.f4379k;
                    this.f4389d = v2.e.Y(b.d(bVar3, str, i7, i6, false, 4));
                    String str6 = this.f4387a;
                    s.d.x(str6);
                    this.f4390e = bVar3.b(str6);
                    i8 = 1;
                }
                if (!(this.f4389d != null)) {
                    StringBuilder sbL3 = androidx.activity.result.a.l("Invalid URL host: \"");
                    String strSubstring3 = str.substring(i7, i6);
                    s.d.y(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sbL3.append(strSubstring3);
                    sbL3.append(c12);
                    throw new IllegalArgumentException(sbL3.toString().toString());
                }
                iN = iG;
            } else {
                this.f4388b = sVar.e();
                this.c = sVar.a();
                this.f4389d = sVar.f4383e;
                this.f4390e = sVar.f4384f;
                this.f4391f.clear();
                this.f4391f.addAll(sVar.c());
                if (iN == iO || str.charAt(iN) == '#') {
                    c(sVar.d());
                }
                i8 = 1;
                i5 = iO;
            }
            int i23 = i5;
            int iG2 = y3.c.g(str, "?#", iN, i23);
            if (iN == iG2) {
                aVar3 = this;
                i17 = i23;
                str5 = str;
            } else {
                char cCharAt6 = str.charAt(iN);
                if (cCharAt6 == '/' || cCharAt6 == '\\') {
                    this.f4391f.clear();
                    this.f4391f.add("");
                    aVar = this;
                    aVar2 = aVar;
                    i13 = iG2;
                    i14 = i23;
                    str2 = "";
                    int i24 = iN;
                    i15 = i13;
                    str3 = str;
                    r32 = i8;
                    str4 = str3;
                    i16 = i24 + (r32 == true ? 1 : 0);
                } else {
                    List<String> list = this.f4391f;
                    list.set(list.size() - i8, "");
                    aVar = this;
                    aVar2 = aVar;
                    i13 = iG2;
                    i14 = i23;
                    str2 = "";
                    i16 = iN;
                    i15 = i13;
                    str3 = str;
                    r32 = i8;
                    str4 = str3;
                }
                while (i16 < i15) {
                    int iG3 = y3.c.g(str4, "/\\", i16, i15);
                    boolean z9 = iG3 < i15;
                    String strA2 = b.a(s.f4379k, str4, i16, iG3, " \"<>^`{}|/\\?#", true, false, false, false, null, 240);
                    if (!(s.d.q(strA2, ".") || w3.g.o0(strA2, "%2e", r32))) {
                        if (s.d.q(strA2, "..") || w3.g.o0(strA2, "%2e.", r32) || w3.g.o0(strA2, ".%2e", r32) || w3.g.o0(strA2, "%2e%2e", r32)) {
                            List<String> list2 = aVar2.f4391f;
                            if (!(list2.remove(list2.size() - r32).length() == 0) || ((aVar2.f4391f.isEmpty() ? 1 : 0) ^ r32) == 0) {
                                aVar2.f4391f.add(str2);
                            } else {
                                List<String> list3 = aVar2.f4391f;
                                list3.set(list3.size() - r32, str2);
                            }
                        } else {
                            List<String> list4 = aVar2.f4391f;
                            boolean z10 = list4.get(list4.size() - r32).length() == 0;
                            List<String> list5 = aVar2.f4391f;
                            if (z10) {
                                list5.set(list5.size() - r32, strA2);
                            } else {
                                list5.add(strA2);
                            }
                            if (z9) {
                                aVar2.f4391f.add(str2);
                            }
                        }
                    }
                    i16 = iG3;
                    if (z9) {
                        i16 += r32;
                    }
                }
                iG2 = i13;
                aVar3 = aVar;
                i17 = i14;
                str5 = str3;
            }
            if (iG2 < i17 && str.charAt(iG2) == '?') {
                int iF2 = y3.c.f(str, '#', iG2, i17);
                b bVar4 = s.f4379k;
                aVar3.g = bVar4.e(b.a(bVar4, str5, iG2 + 1, iF2, " \"'<>#", true, false, true, false, null, 208));
                iG2 = iF2;
            }
            if (iG2 < i17 && str.charAt(iG2) == '#') {
                aVar3.f4392h = b.a(s.f4379k, str5, iG2 + 1, i17, "", true, false, false, true, null, 176);
            }
            return aVar3;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            String str2 = this.f4387a;
            if (str2 != null) {
                sb.append(str2);
                str = "://";
            } else {
                str = "//";
            }
            sb.append(str);
            if (this.f4388b.length() > 0) {
                sb.append(this.f4388b);
                if (this.c.length() > 0) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append('@');
            } else if (this.c.length() > 0) {
            }
            String str3 = this.f4389d;
            if (str3 != null) {
                s.d.x(str3);
                if (w3.j.w0(str3, ':', false, 2)) {
                    sb.append('[');
                    sb.append(this.f4389d);
                    sb.append(']');
                } else {
                    sb.append(this.f4389d);
                }
            }
            int i3 = -1;
            if (this.f4390e != -1 || this.f4387a != null) {
                int iB = b();
                String str4 = this.f4387a;
                if (str4 != null) {
                    s.d.x(str4);
                    int iHashCode = str4.hashCode();
                    if (iHashCode != 3213448) {
                        if (iHashCode == 99617003 && str4.equals("https")) {
                            i3 = 443;
                        }
                    } else if (str4.equals("http")) {
                        i3 = 80;
                    }
                    if (iB != i3) {
                        sb.append(':');
                        sb.append(iB);
                    }
                }
            }
            List<String> list = this.f4391f;
            s.d.z(list, "$this$toPathString");
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                sb.append('/');
                sb.append(list.get(i5));
            }
            if (this.g != null) {
                sb.append('?');
                List<String> list2 = this.g;
                s.d.x(list2);
                u3.a aVarV = v2.e.V(v2.e.b0(0, list2.size()), 2);
                int i6 = aVarV.f4063f;
                int i7 = aVarV.g;
                int i8 = aVarV.f4064h;
                if (i8 < 0 ? i6 >= i7 : i6 <= i7) {
                    while (true) {
                        String str5 = list2.get(i6);
                        String str6 = list2.get(i6 + 1);
                        if (i6 > 0) {
                            sb.append('&');
                        }
                        sb.append(str5);
                        if (str6 != null) {
                            sb.append('=');
                            sb.append(str6);
                        }
                        if (i6 == i7) {
                            break;
                        }
                        i6 += i8;
                    }
                }
            }
            if (this.f4392h != null) {
                sb.append('#');
                sb.append(this.f4392h);
            }
            String string = sb.toString();
            s.d.y(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
    }

    public static final class b {
        public b(v2.e eVar) {
        }

        public static String a(b bVar, String str, int i3, int i5, String str2, boolean z4, boolean z5, boolean z6, boolean z7, Charset charset, int i6) {
            int i7 = (i6 & 1) != 0 ? 0 : i3;
            int length = (i6 & 2) != 0 ? str.length() : i5;
            boolean z8 = (i6 & 8) != 0 ? false : z4;
            boolean z9 = (i6 & 16) != 0 ? false : z5;
            boolean z10 = (i6 & 32) != 0 ? false : z6;
            boolean z11 = (i6 & 64) != 0 ? false : z7;
            s.d.z(str, "$this$canonicalize");
            int iCharCount = i7;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                int i8 = 127;
                int i9 = 32;
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z11) || w3.j.w0(str2, (char) iCodePointAt, false, 2) || ((iCodePointAt == 37 && (!z8 || (z9 && !bVar.c(str, iCharCount, length)))) || (iCodePointAt == 43 && z10)))) {
                    j4.e eVar = new j4.e();
                    eVar.R(str, i7, iCharCount);
                    j4.e eVar2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = str.codePointAt(iCharCount);
                        if (!z8 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 == 43 && z10) {
                                eVar.Q(z8 ? "+" : "%2B");
                            } else if (iCodePointAt2 < i9 || iCodePointAt2 == i8 || ((iCodePointAt2 >= 128 && !z11) || w3.j.w0(str2, (char) iCodePointAt2, false, 2) || (iCodePointAt2 == 37 && (!z8 || (z9 && !bVar.c(str, iCharCount, length)))))) {
                                if (eVar2 == null) {
                                    eVar2 = new j4.e();
                                }
                                eVar2.S(iCodePointAt2);
                                while (!eVar2.r()) {
                                    int iX = eVar2.x() & 255;
                                    eVar.M(37);
                                    char[] cArr = s.f4378j;
                                    eVar.M(cArr[(iX >> 4) & 15]);
                                    eVar.M(cArr[iX & 15]);
                                }
                            } else {
                                eVar.S(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i9 = 32;
                        i8 = 127;
                    }
                    return eVar.E();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i7, length);
            s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public static String d(b bVar, String str, int i3, int i5, boolean z4, int i6) {
            int i7;
            if ((i6 & 1) != 0) {
                i3 = 0;
            }
            if ((i6 & 2) != 0) {
                i5 = str.length();
            }
            if ((i6 & 4) != 0) {
                z4 = false;
            }
            s.d.z(str, "$this$percentDecode");
            int iCharCount = i3;
            while (iCharCount < i5) {
                char cCharAt = str.charAt(iCharCount);
                if (cCharAt == '%' || (cCharAt == '+' && z4)) {
                    j4.e eVar = new j4.e();
                    eVar.R(str, i3, iCharCount);
                    while (iCharCount < i5) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (iCodePointAt == 37 && (i7 = iCharCount + 2) < i5) {
                            int iQ = y3.c.q(str.charAt(iCharCount + 1));
                            int iQ2 = y3.c.q(str.charAt(i7));
                            if (iQ == -1 || iQ2 == -1) {
                                eVar.S(iCodePointAt);
                                iCharCount += Character.charCount(iCodePointAt);
                            } else {
                                eVar.M((iQ << 4) + iQ2);
                                iCharCount = Character.charCount(iCodePointAt) + i7;
                            }
                        } else if (iCodePointAt == 43 && z4) {
                            eVar.M(32);
                            iCharCount++;
                        } else {
                            eVar.S(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return eVar.E();
                }
                iCharCount++;
            }
            String strSubstring = str.substring(i3, i5);
            s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final int b(String str) {
            s.d.z(str, "scheme");
            int iHashCode = str.hashCode();
            if (iHashCode != 3213448) {
                if (iHashCode == 99617003 && str.equals("https")) {
                    return 443;
                }
            } else if (str.equals("http")) {
                return 80;
            }
            return -1;
        }

        public final boolean c(String str, int i3, int i5) {
            int i6 = i3 + 2;
            return i6 < i5 && str.charAt(i3) == '%' && y3.c.q(str.charAt(i3 + 1)) != -1 && y3.c.q(str.charAt(i6)) != -1;
        }

        public final List<String> e(String str) {
            String strSubstring;
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (i3 <= str.length()) {
                int iC0 = w3.j.C0(str, '&', i3, false, 4);
                if (iC0 == -1) {
                    iC0 = str.length();
                }
                int iC02 = w3.j.C0(str, '=', i3, false, 4);
                if (iC02 == -1 || iC02 > iC0) {
                    String strSubstring2 = str.substring(i3, iC0);
                    s.d.y(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    strSubstring = null;
                } else {
                    String strSubstring3 = str.substring(i3, iC02);
                    s.d.y(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                    strSubstring = str.substring(iC02 + 1, iC0);
                    s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(strSubstring);
                i3 = iC0 + 1;
            }
            return arrayList;
        }
    }

    public s(String str, String str2, String str3, String str4, int i3, List<String> list, List<String> list2, String str5, String str6) {
        this.f4381b = str;
        this.c = str2;
        this.f4382d = str3;
        this.f4383e = str4;
        this.f4384f = i3;
        this.g = list2;
        this.f4385h = str5;
        this.f4386i = str6;
        this.f4380a = s.d.q(str, "https");
    }

    public final String a() {
        if (this.f4382d.length() == 0) {
            return "";
        }
        int iC0 = w3.j.C0(this.f4386i, ':', this.f4381b.length() + 3, false, 4) + 1;
        int iC02 = w3.j.C0(this.f4386i, '@', 0, false, 6);
        String str = this.f4386i;
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(iC0, iC02);
        s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int iC0 = w3.j.C0(this.f4386i, '/', this.f4381b.length() + 3, false, 4);
        String str = this.f4386i;
        int iG = y3.c.g(str, "?#", iC0, str.length());
        String str2 = this.f4386i;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str2.substring(iC0, iG);
        s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final List<String> c() {
        int iC0 = w3.j.C0(this.f4386i, '/', this.f4381b.length() + 3, false, 4);
        String str = this.f4386i;
        int iG = y3.c.g(str, "?#", iC0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iC0 < iG) {
            int i3 = iC0 + 1;
            int iF = y3.c.f(this.f4386i, '/', i3, iG);
            String str2 = this.f4386i;
            Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = str2.substring(i3, iF);
            s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iC0 = iF;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        int iC0 = w3.j.C0(this.f4386i, '?', 0, false, 6) + 1;
        String str = this.f4386i;
        int iF = y3.c.f(str, '#', iC0, str.length());
        String str2 = this.f4386i;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str2.substring(iC0, iF);
        s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.f4381b.length() + 3;
        String str = this.f4386i;
        int iG = y3.c.g(str, ":@", length, str.length());
        String str2 = this.f4386i;
        Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str2.substring(length, iG);
        s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public boolean equals(Object obj) {
        return (obj instanceof s) && s.d.q(((s) obj).f4386i, this.f4386i);
    }

    public final String f() {
        a aVar;
        try {
            aVar = new a();
            aVar.d(this, "/...");
        } catch (IllegalArgumentException unused) {
            aVar = null;
        }
        s.d.x(aVar);
        b bVar = f4379k;
        aVar.f4388b = b.a(bVar, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        aVar.c = b.a(bVar, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        return aVar.a().f4386i;
    }

    public final URI g() {
        String strSubstring;
        String strReplaceAll;
        a aVar = new a();
        aVar.f4387a = this.f4381b;
        aVar.f4388b = e();
        aVar.c = a();
        aVar.f4389d = this.f4383e;
        aVar.f4390e = this.f4384f != f4379k.b(this.f4381b) ? this.f4384f : -1;
        aVar.f4391f.clear();
        aVar.f4391f.addAll(c());
        aVar.c(d());
        if (this.f4385h == null) {
            strSubstring = null;
        } else {
            int iC0 = w3.j.C0(this.f4386i, '#', 0, false, 6) + 1;
            String str = this.f4386i;
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            strSubstring = str.substring(iC0);
            s.d.y(strSubstring, "(this as java.lang.String).substring(startIndex)");
        }
        aVar.f4392h = strSubstring;
        String str2 = aVar.f4389d;
        if (str2 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            s.d.y(patternCompile, "Pattern.compile(pattern)");
            strReplaceAll = patternCompile.matcher(str2).replaceAll("");
            s.d.y(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        } else {
            strReplaceAll = null;
        }
        aVar.f4389d = strReplaceAll;
        int size = aVar.f4391f.size();
        for (int i3 = 0; i3 < size; i3++) {
            List<String> list = aVar.f4391f;
            list.set(i3, b.a(f4379k, list.get(i3), 0, 0, "[]", true, true, false, false, null, 227));
        }
        List<String> list2 = aVar.g;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                String str3 = list2.get(i5);
                list2.set(i5, str3 != null ? b.a(f4379k, str3, 0, 0, "\\^`{|}", true, true, true, false, null, 195) : null);
            }
        }
        String str4 = aVar.f4392h;
        aVar.f4392h = str4 != null ? b.a(f4379k, str4, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163) : null;
        String string = aVar.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e5) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                s.d.y(patternCompile2, "Pattern.compile(pattern)");
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                s.d.y(strReplaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
                URI uriCreate = URI.create(strReplaceAll2);
                s.d.y(uriCreate, "try {\n        val stripp…e) // Unexpected!\n      }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e5);
            }
        }
    }

    public int hashCode() {
        return this.f4386i.hashCode();
    }

    public String toString() {
        return this.f4386i;
    }
}
