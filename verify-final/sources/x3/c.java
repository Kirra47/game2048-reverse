package x3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f4325n = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4327b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4330f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4334k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f4335m;

    public static final class a {
        public a(v2.e eVar) {
        }

        public final int a(String str, String str2, int i3) {
            int length = str.length();
            while (i3 < length) {
                if (w3.j.w0(str2, str.charAt(i3), false, 2)) {
                    return i3;
                }
                i3++;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00e9  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00ed  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final c b(r rVar) {
            int i3;
            int i5;
            int i6;
            String str;
            int iA;
            String string;
            r rVar2 = rVar;
            s.d.z(rVar2, "headers");
            int size = rVar.size();
            boolean z4 = true;
            int i7 = 0;
            boolean z5 = true;
            String str2 = null;
            boolean z6 = false;
            boolean z7 = false;
            int iY = -1;
            int iY2 = -1;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            int iY3 = -1;
            int iY4 = -1;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            while (i7 < size) {
                String strB = rVar2.b(i7);
                String strD = rVar2.d(i7);
                if (w3.g.o0(strB, "Cache-Control", z4)) {
                    if (str2 == null) {
                        str2 = strD;
                    }
                    i5 = 0;
                    while (i5 < strD.length()) {
                        int iA2 = a(strD, "=,;", i5);
                        String strSubstring = strD.substring(i5, iA2);
                        s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        String string2 = w3.j.K0(strSubstring).toString();
                        if (iA2 != strD.length()) {
                            i6 = size;
                            if (strD.charAt(iA2) != ',' && strD.charAt(iA2) != ';') {
                                int length = iA2 + 1;
                                byte[] bArr = y3.c.f4568a;
                                int length2 = strD.length();
                                while (true) {
                                    if (length >= length2) {
                                        length = strD.length();
                                        break;
                                    }
                                    char cCharAt = strD.charAt(length);
                                    int i8 = length2;
                                    if (cCharAt != ' ' && cCharAt != '\t') {
                                        break;
                                    }
                                    length++;
                                    length2 = i8;
                                }
                                if (length >= strD.length() || strD.charAt(length) != '\"') {
                                    str = str2;
                                    iA = a(strD, ",;", length);
                                    String strSubstring2 = strD.substring(length, iA);
                                    s.d.y(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    string = w3.j.K0(strSubstring2).toString();
                                } else {
                                    int i9 = length + 1;
                                    str = str2;
                                    int iC0 = w3.j.C0(strD, '\"', i9, false, 4);
                                    string = strD.substring(i9, iC0);
                                    s.d.y(string, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    iA = iC0 + 1;
                                }
                            }
                            z4 = true;
                            if (!w3.g.o0("no-cache", string2, true)) {
                                z6 = true;
                            } else if (w3.g.o0("no-store", string2, true)) {
                                z7 = true;
                            } else if (w3.g.o0("max-age", string2, true)) {
                                iY = y3.c.y(string, -1);
                            } else if (w3.g.o0("s-maxage", string2, true)) {
                                iY2 = y3.c.y(string, -1);
                            } else if (w3.g.o0("private", string2, true)) {
                                z8 = true;
                            } else if (w3.g.o0("public", string2, true)) {
                                z9 = true;
                            } else if (w3.g.o0("must-revalidate", string2, true)) {
                                z10 = true;
                            } else if (w3.g.o0("max-stale", string2, true)) {
                                iY3 = y3.c.y(string, Integer.MAX_VALUE);
                            } else if (w3.g.o0("min-fresh", string2, true)) {
                                iY4 = y3.c.y(string, -1);
                            } else if (w3.g.o0("only-if-cached", string2, true)) {
                                z11 = true;
                            } else if (w3.g.o0("no-transform", string2, true)) {
                                z12 = true;
                            } else if (w3.g.o0("immutable", string2, true)) {
                                z13 = true;
                            }
                            i5 = iA;
                            size = i6;
                            str2 = str;
                        } else {
                            i6 = size;
                        }
                        str = str2;
                        iA = iA2 + 1;
                        string = null;
                        z4 = true;
                        if (!w3.g.o0("no-cache", string2, true)) {
                        }
                        i5 = iA;
                        size = i6;
                        str2 = str;
                    }
                    i3 = size;
                    i7++;
                    rVar2 = rVar;
                    size = i3;
                } else if (!w3.g.o0(strB, "Pragma", z4)) {
                    i3 = size;
                    i7++;
                    rVar2 = rVar;
                    size = i3;
                }
                z5 = false;
                i5 = 0;
                while (i5 < strD.length()) {
                }
                i3 = size;
                i7++;
                rVar2 = rVar;
                size = i3;
            }
            return new c(z6, z7, iY, iY2, z8, z9, z10, iY3, iY4, z11, z12, z13, !z5 ? null : str2, null);
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        s.d.z(timeUnit, "timeUnit");
        timeUnit.toSeconds(Integer.MAX_VALUE);
    }

    public c(boolean z4, boolean z5, int i3, int i5, boolean z6, boolean z7, boolean z8, int i6, int i7, boolean z9, boolean z10, boolean z11, String str, v2.e eVar) {
        this.f4326a = z4;
        this.f4327b = z5;
        this.c = i3;
        this.f4328d = i5;
        this.f4329e = z6;
        this.f4330f = z7;
        this.g = z8;
        this.f4331h = i6;
        this.f4332i = i7;
        this.f4333j = z9;
        this.f4334k = z10;
        this.l = z11;
        this.f4335m = str;
    }

    public String toString() {
        String str = this.f4335m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f4326a) {
            sb.append("no-cache, ");
        }
        if (this.f4327b) {
            sb.append("no-store, ");
        }
        if (this.c != -1) {
            sb.append("max-age=");
            sb.append(this.c);
            sb.append(", ");
        }
        if (this.f4328d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f4328d);
            sb.append(", ");
        }
        if (this.f4329e) {
            sb.append("private, ");
        }
        if (this.f4330f) {
            sb.append("public, ");
        }
        if (this.g) {
            sb.append("must-revalidate, ");
        }
        if (this.f4331h != -1) {
            sb.append("max-stale=");
            sb.append(this.f4331h);
            sb.append(", ");
        }
        if (this.f4332i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f4332i);
            sb.append(", ");
        }
        if (this.f4333j) {
            sb.append("only-if-cached, ");
        }
        if (this.f4334k) {
            sb.append("no-transform, ");
        }
        if (this.l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        s.d.y(string, "StringBuilder().apply(builderAction).toString()");
        this.f4335m = string;
        return string;
    }
}
