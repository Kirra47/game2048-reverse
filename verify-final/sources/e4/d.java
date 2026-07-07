package e4;

import e4.q;
import j4.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c[] f2680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<j4.h, Integer> f2681b;
    public static final d c = new d();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<c> f2682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j4.g f2683b;
        public c[] c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2685e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2686f;
        public final int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2687h;

        public a(y yVar, int i3, int i5, int i6) {
            i5 = (i6 & 4) != 0 ? i3 : i5;
            this.g = i3;
            this.f2687h = i5;
            this.f2682a = new ArrayList();
            this.f2683b = new j4.s(yVar);
            this.c = new c[8];
            this.f2684d = 7;
        }

        public final void a() {
            c[] cVarArr = this.c;
            Arrays.fill(cVarArr, 0, cVarArr.length, (Object) null);
            this.f2684d = this.c.length - 1;
            this.f2685e = 0;
            this.f2686f = 0;
        }

        public final int b(int i3) {
            return this.f2684d + 1 + i3;
        }

        public final int c(int i3) {
            int i5;
            int i6 = 0;
            if (i3 > 0) {
                int length = this.c.length;
                while (true) {
                    length--;
                    i5 = this.f2684d;
                    if (length < i5 || i3 <= 0) {
                        break;
                    }
                    c cVar = this.c[length];
                    s.d.x(cVar);
                    int i7 = cVar.f2678a;
                    i3 -= i7;
                    this.f2686f -= i7;
                    this.f2685e--;
                    i6++;
                }
                c[] cVarArr = this.c;
                System.arraycopy(cVarArr, i5 + 1, cVarArr, i5 + 1 + i6, this.f2685e);
                this.f2684d += i6;
            }
            return i6;
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final j4.h d(int i3) throws IOException {
            boolean z4;
            c cVar;
            if (i3 >= 0) {
                d dVar = d.c;
                z4 = i3 <= d.f2680a.length + (-1);
            }
            if (!z4) {
                d dVar2 = d.c;
                int iB = b(i3 - d.f2680a.length);
                if (iB >= 0) {
                    c[] cVarArr = this.c;
                    if (iB < cVarArr.length) {
                        cVar = cVarArr[iB];
                        s.d.x(cVar);
                    }
                }
                StringBuilder sbL = androidx.activity.result.a.l("Header index too large ");
                sbL.append(i3 + 1);
                throw new IOException(sbL.toString());
            }
            d dVar3 = d.c;
            cVar = d.f2680a[i3];
            return cVar.f2679b;
        }

        public final void e(int i3, c cVar) {
            this.f2682a.add(cVar);
            int i5 = cVar.f2678a;
            if (i3 != -1) {
                c cVar2 = this.c[this.f2684d + 1 + i3];
                s.d.x(cVar2);
                i5 -= cVar2.f2678a;
            }
            int i6 = this.f2687h;
            if (i5 > i6) {
                a();
                return;
            }
            int iC = c((this.f2686f + i5) - i6);
            if (i3 == -1) {
                int i7 = this.f2685e + 1;
                c[] cVarArr = this.c;
                if (i7 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f2684d = this.c.length - 1;
                    this.c = cVarArr2;
                }
                int i8 = this.f2684d;
                this.f2684d = i8 - 1;
                this.c[i8] = cVar;
                this.f2685e++;
            } else {
                this.c[this.f2684d + 1 + i3 + iC + i3] = cVar;
            }
            this.f2686f += i5;
        }

        public final j4.h f() {
            byte bX = this.f2683b.x();
            byte[] bArr = y3.c.f4568a;
            int i3 = bX & 255;
            int i5 = 0;
            boolean z4 = (i3 & 128) == 128;
            long jG = g(i3, 127);
            if (!z4) {
                return this.f2683b.f(jG);
            }
            j4.e eVar = new j4.e();
            q qVar = q.f2792d;
            j4.g gVar = this.f2683b;
            s.d.z(gVar, "source");
            q.a aVar = q.c;
            int i6 = 0;
            for (long j3 = 0; j3 < jG; j3++) {
                byte bX2 = gVar.x();
                byte[] bArr2 = y3.c.f4568a;
                i5 = (i5 << 8) | (bX2 & 255);
                i6 += 8;
                while (i6 >= 8) {
                    int i7 = i6 - 8;
                    q.a[] aVarArr = aVar.f2793a;
                    s.d.x(aVarArr);
                    aVar = aVarArr[(i5 >>> i7) & 255];
                    s.d.x(aVar);
                    if (aVar.f2793a == null) {
                        eVar.M(aVar.f2794b);
                        i6 -= aVar.c;
                        aVar = q.c;
                    } else {
                        i6 = i7;
                    }
                }
            }
            while (i6 > 0) {
                q.a[] aVarArr2 = aVar.f2793a;
                s.d.x(aVarArr2);
                q.a aVar2 = aVarArr2[(i5 << (8 - i6)) & 255];
                s.d.x(aVar2);
                if (aVar2.f2793a != null || aVar2.c > i6) {
                    break;
                }
                eVar.M(aVar2.f2794b);
                i6 -= aVar2.c;
                aVar = q.c;
            }
            return eVar.B();
        }

        public final int g(int i3, int i5) {
            int i6 = i3 & i5;
            if (i6 < i5) {
                return i6;
            }
            int i7 = 0;
            while (true) {
                byte bX = this.f2683b.x();
                byte[] bArr = y3.c.f4568a;
                int i8 = bX & 255;
                if ((i8 & 128) == 0) {
                    return i5 + (i8 << i7);
                }
                i5 += (i8 & 127) << i7;
                i7 += 7;
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2689b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c[] f2690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2691e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2692f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f2693h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final j4.e f2694i;

        public b(int i3, boolean z4, j4.e eVar, int i5) {
            i3 = (i5 & 1) != 0 ? 4096 : i3;
            this.f2693h = (i5 & 2) != 0 ? true : z4;
            this.f2694i = eVar;
            this.f2688a = Integer.MAX_VALUE;
            this.c = i3;
            this.f2690d = new c[8];
            this.f2691e = 7;
        }

        public final void a() {
            c[] cVarArr = this.f2690d;
            Arrays.fill(cVarArr, 0, cVarArr.length, (Object) null);
            this.f2691e = this.f2690d.length - 1;
            this.f2692f = 0;
            this.g = 0;
        }

        public final int b(int i3) {
            int i5;
            int i6 = 0;
            if (i3 > 0) {
                int length = this.f2690d.length;
                while (true) {
                    length--;
                    i5 = this.f2691e;
                    if (length < i5 || i3 <= 0) {
                        break;
                    }
                    c cVar = this.f2690d[length];
                    s.d.x(cVar);
                    i3 -= cVar.f2678a;
                    int i7 = this.g;
                    c cVar2 = this.f2690d[length];
                    s.d.x(cVar2);
                    this.g = i7 - cVar2.f2678a;
                    this.f2692f--;
                    i6++;
                }
                c[] cVarArr = this.f2690d;
                System.arraycopy(cVarArr, i5 + 1, cVarArr, i5 + 1 + i6, this.f2692f);
                c[] cVarArr2 = this.f2690d;
                int i8 = this.f2691e;
                Arrays.fill(cVarArr2, i8 + 1, i8 + 1 + i6, (Object) null);
                this.f2691e += i6;
            }
            return i6;
        }

        public final void c(c cVar) {
            int i3 = cVar.f2678a;
            int i5 = this.c;
            if (i3 > i5) {
                a();
                return;
            }
            b((this.g + i3) - i5);
            int i6 = this.f2692f + 1;
            c[] cVarArr = this.f2690d;
            if (i6 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f2691e = this.f2690d.length - 1;
                this.f2690d = cVarArr2;
            }
            int i7 = this.f2691e;
            this.f2691e = i7 - 1;
            this.f2690d[i7] = cVar;
            this.f2692f++;
            this.g += i3;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d(j4.h hVar) {
            int iC;
            s.d.z(hVar, "data");
            int i3 = 0;
            if (this.f2693h) {
                q qVar = q.f2792d;
                int iC2 = hVar.c();
                long j3 = 0;
                for (int i5 = 0; i5 < iC2; i5++) {
                    byte bF = hVar.f(i5);
                    byte[] bArr = y3.c.f4568a;
                    j3 += (long) q.f2791b[bF & 255];
                }
                if (((int) ((j3 + ((long) 7)) >> 3)) < hVar.c()) {
                    j4.e eVar = new j4.e();
                    q qVar2 = q.f2792d;
                    int iC3 = hVar.c();
                    long j5 = 0;
                    int i6 = 0;
                    while (i3 < iC3) {
                        byte bF2 = hVar.f(i3);
                        byte[] bArr2 = y3.c.f4568a;
                        int i7 = bF2 & 255;
                        int i8 = q.f2790a[i7];
                        byte b5 = q.f2791b[i7];
                        j5 = (j5 << b5) | ((long) i8);
                        i6 += b5;
                        while (i6 >= 8) {
                            i6 -= 8;
                            eVar.s((int) (j5 >> i6));
                        }
                        i3++;
                    }
                    if (i6 > 0) {
                        eVar.s((int) ((255 >>> i6) | (j5 << (8 - i6))));
                    }
                    hVar = eVar.B();
                    iC = hVar.c();
                    i3 = 128;
                } else {
                    iC = hVar.c();
                }
            }
            f(iC, 127, i3);
            this.f2694i.I(hVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void e(List<c> list) {
            int length;
            int length2;
            if (this.f2689b) {
                int i3 = this.f2688a;
                if (i3 < this.c) {
                    f(i3, 31, 32);
                }
                this.f2689b = false;
                this.f2688a = Integer.MAX_VALUE;
                f(this.c, 31, 32);
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                c cVar = list.get(i5);
                j4.h hVarI = cVar.f2679b.i();
                j4.h hVar = cVar.c;
                d dVar = d.c;
                Integer num = d.f2681b.get(hVarI);
                if (num != null) {
                    length = num.intValue() + 1;
                    if (2 <= length && 7 >= length) {
                        c[] cVarArr = d.f2680a;
                        if (s.d.q(cVarArr[length - 1].c, hVar)) {
                            length2 = length;
                        } else if (s.d.q(cVarArr[length].c, hVar)) {
                            length2 = length;
                            length++;
                        } else {
                            length2 = length;
                            length = -1;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length == -1) {
                    int i6 = this.f2691e + 1;
                    int length3 = this.f2690d.length;
                    while (true) {
                        if (i6 >= length3) {
                            break;
                        }
                        c cVar2 = this.f2690d[i6];
                        s.d.x(cVar2);
                        if (s.d.q(cVar2.f2679b, hVarI)) {
                            c cVar3 = this.f2690d[i6];
                            s.d.x(cVar3);
                            if (s.d.q(cVar3.c, hVar)) {
                                int i7 = i6 - this.f2691e;
                                d dVar2 = d.c;
                                length = d.f2680a.length + i7;
                                break;
                            } else if (length2 == -1) {
                                int i8 = i6 - this.f2691e;
                                d dVar3 = d.c;
                                length2 = i8 + d.f2680a.length;
                            }
                        }
                        i6++;
                    }
                }
                if (length != -1) {
                    f(length, 127, 128);
                } else {
                    if (length2 == -1) {
                        this.f2694i.M(64);
                        d(hVarI);
                    } else {
                        j4.h hVar2 = c.f2673d;
                        Objects.requireNonNull(hVarI);
                        s.d.z(hVar2, "prefix");
                        if (hVarI.g(0, hVar2, 0, hVar2.f3266h.length) && (!s.d.q(c.f2677i, hVarI))) {
                            f(length2, 15, 0);
                            d(hVar);
                        } else {
                            f(length2, 63, 64);
                        }
                    }
                    d(hVar);
                    c(cVar);
                }
            }
        }

        public final void f(int i3, int i5, int i6) {
            int i7;
            j4.e eVar;
            if (i3 < i5) {
                eVar = this.f2694i;
                i7 = i3 | i6;
            } else {
                this.f2694i.M(i6 | i5);
                i7 = i3 - i5;
                while (i7 >= 128) {
                    this.f2694i.M(128 | (i7 & 127));
                    i7 >>>= 7;
                }
                eVar = this.f2694i;
            }
            eVar.M(i7);
        }
    }

    static {
        c cVar = new c(c.f2677i, "");
        j4.h hVar = c.f2675f;
        j4.h hVar2 = c.g;
        j4.h hVar3 = c.f2676h;
        j4.h hVar4 = c.f2674e;
        c[] cVarArr = {cVar, new c(hVar, "GET"), new c(hVar, "POST"), new c(hVar2, "/"), new c(hVar2, "/index.html"), new c(hVar3, "http"), new c(hVar3, "https"), new c(hVar4, "200"), new c(hVar4, "204"), new c(hVar4, "206"), new c(hVar4, "304"), new c(hVar4, "400"), new c(hVar4, "404"), new c(hVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f2680a = cVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        int length = cVarArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            c[] cVarArr2 = f2680a;
            if (!linkedHashMap.containsKey(cVarArr2[i3].f2679b)) {
                linkedHashMap.put(cVarArr2[i3].f2679b, Integer.valueOf(i3));
            }
        }
        Map<j4.h, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        s.d.y(mapUnmodifiableMap, "Collections.unmodifiableMap(result)");
        f2681b = mapUnmodifiableMap;
    }

    public final j4.h a(j4.h hVar) {
        s.d.z(hVar, "name");
        int iC = hVar.c();
        for (int i3 = 0; i3 < iC; i3++) {
            byte b5 = (byte) 65;
            byte b6 = (byte) 90;
            byte bF = hVar.f(i3);
            if (b5 <= bF && b6 >= bF) {
                StringBuilder sbL = androidx.activity.result.a.l("PROTOCOL_ERROR response malformed: mixed case name: ");
                sbL.append(hVar.j());
                throw new IOException(sbL.toString());
            }
        }
        return hVar;
    }
}
