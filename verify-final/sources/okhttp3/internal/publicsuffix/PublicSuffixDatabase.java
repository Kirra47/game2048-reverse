package okhttp3.internal.publicsuffix;

import f4.h;
import j4.l;
import j4.n;
import j4.o;
import j4.z;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import n3.g;
import s.d;
import v2.e;
import v3.b;
import w3.j;
import y3.c;

/* JADX INFO: loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f3529a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f3530b = new CountDownLatch(1);
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f3531d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f3528h = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f3526e = {(byte) 42};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List<String> f3527f = d.S("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();

    public static final class a {
        public a(e eVar) {
        }

        public static final String a(a aVar, byte[] bArr, byte[][] bArr2, int i3) {
            int i5;
            boolean z4;
            int i6;
            int i7;
            int length = bArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = (i8 + length) / 2;
                while (i9 > -1 && bArr[i9] != ((byte) 10)) {
                    i9--;
                }
                int i10 = i9 + 1;
                int i11 = 1;
                while (true) {
                    i5 = i10 + i11;
                    if (bArr[i5] == ((byte) 10)) {
                        break;
                    }
                    i11++;
                }
                int i12 = i5 - i10;
                int i13 = i3;
                boolean z5 = false;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    if (z5) {
                        i6 = 46;
                        z4 = false;
                    } else {
                        byte b5 = bArr2[i13][i14];
                        byte[] bArr3 = c.f4568a;
                        int i16 = b5 & 255;
                        z4 = z5;
                        i6 = i16;
                    }
                    byte b6 = bArr[i10 + i15];
                    byte[] bArr4 = c.f4568a;
                    i7 = i6 - (b6 & 255);
                    if (i7 != 0) {
                        break;
                    }
                    i15++;
                    i14++;
                    if (i15 == i12) {
                        break;
                    }
                    if (bArr2[i13].length != i14) {
                        z5 = z4;
                    } else {
                        if (i13 == bArr2.length - 1) {
                            break;
                        }
                        i13++;
                        z5 = true;
                        i14 = -1;
                    }
                }
                if (i7 >= 0) {
                    if (i7 <= 0) {
                        int i17 = i12 - i15;
                        int length2 = bArr2[i13].length - i14;
                        int length3 = bArr2.length;
                        for (int i18 = i13 + 1; i18 < length3; i18++) {
                            length2 += bArr2[i18].length;
                        }
                        if (length2 >= i17) {
                            if (length2 <= i17) {
                                Charset charset = StandardCharsets.UTF_8;
                                d.y(charset, "UTF_8");
                                return new String(bArr, i10, i12, charset);
                            }
                        }
                    }
                    i8 = i5 + 1;
                }
                length = i10 - 1;
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(String str) throws IOException {
        String strA;
        String strA2;
        String strA3;
        List<String> listI0;
        String unicode = IDN.toUnicode(str);
        d.y(unicode, "unicodeDomain");
        List<String> listC = c(unicode);
        int i3 = 0;
        if (this.f3529a.get() || !this.f3529a.compareAndSet(false, true)) {
            try {
                this.f3530b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z4 = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z4 = true;
                    } catch (IOException e5) {
                        h.a aVar = h.c;
                        h.f2919a.i("Failed to read public suffix list", 5, e5);
                        if (z4) {
                        }
                    }
                } catch (Throwable th) {
                    if (z4) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z4) {
                Thread.currentThread().interrupt();
            }
        }
        if (!(this.c != null)) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int size = listC.size();
        byte[][] bArr = new byte[size][];
        for (int i5 = 0; i5 < size; i5++) {
            String str2 = listC.get(i5);
            Charset charset = StandardCharsets.UTF_8;
            d.y(charset, "UTF_8");
            Objects.requireNonNull(str2, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = str2.getBytes(charset);
            d.y(bytes, "(this as java.lang.String).getBytes(charset)");
            bArr[i5] = bytes;
        }
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                strA = null;
                break;
            }
            a aVar2 = f3528h;
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                d.f0("publicSuffixListBytes");
                throw null;
            }
            strA = a.a(aVar2, bArr2, bArr, i6);
            if (strA != null) {
                break;
            }
            i6++;
        }
        if (size > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i7 = 0; i7 < length; i7++) {
                bArr3[i7] = f3526e;
                a aVar3 = f3528h;
                byte[] bArr4 = this.c;
                if (bArr4 == null) {
                    d.f0("publicSuffixListBytes");
                    throw null;
                }
                strA2 = a.a(aVar3, bArr4, bArr3, i7);
                if (strA2 != null) {
                    break;
                }
            }
            strA2 = null;
        } else {
            strA2 = null;
        }
        if (strA2 != null) {
            int i8 = size - 1;
            for (int i9 = 0; i9 < i8; i9++) {
                a aVar4 = f3528h;
                byte[] bArr5 = this.f3531d;
                if (bArr5 == null) {
                    d.f0("publicSuffixExceptionListBytes");
                    throw null;
                }
                strA3 = a.a(aVar4, bArr5, bArr, i9);
                if (strA3 != null) {
                    break;
                }
            }
            strA3 = null;
        } else {
            strA3 = null;
        }
        if (strA3 != null) {
            listI0 = j.I0('!' + strA3, new char[]{'.'}, false, 0, 6);
        } else if (strA == null && strA2 == null) {
            listI0 = f3527f;
        } else {
            List<String> listI02 = strA != null ? j.I0(strA, new char[]{'.'}, false, 0, 6) : n3.j.f3483f;
            listI0 = strA2 != null ? j.I0(strA2, new char[]{'.'}, false, 0, 6) : n3.j.f3483f;
            if (listI02.size() > listI0.size()) {
                listI0 = listI02;
            }
        }
        if (listC.size() == listI0.size() && listI0.get(0).charAt(0) != '!') {
            return null;
        }
        char cCharAt = listI0.get(0).charAt(0);
        int size2 = listC.size();
        int size3 = listI0.size();
        if (cCharAt != '!') {
            size3++;
        }
        int i10 = size2 - size3;
        v3.c gVar = new g(c(str));
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 != 0) {
            gVar = gVar instanceof b ? ((b) gVar).a(i10) : new v3.a(gVar, i10);
        }
        d.z(gVar, "$this$joinToString");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        for (Object obj : gVar) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) ".");
            }
            d.p(sb, obj, null);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        d.y(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public final void b() throws IllegalAccessException, IOException, InvocationTargetException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        Logger logger = o.f3278a;
        j4.g gVarS = d.s(new l(new n(resourceAsStream, new z())));
        try {
            byte[] bArrT = gVarS.t(gVarS.k());
            byte[] bArrT2 = gVarS.t(gVarS.k());
            e.q(gVarS, null);
            synchronized (this) {
                d.x(bArrT);
                this.c = bArrT;
                d.x(bArrT2);
                this.f3531d = bArrT2;
            }
            this.f3530b.countDown();
        } finally {
        }
    }

    public final List<String> c(String str) {
        int i3 = 0;
        List<String> listI0 = j.I0(str, new char[]{'.'}, false, 0, 6);
        if (listI0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        if (!d.q(listI0.get(listI0.size() - 1), "")) {
            return listI0;
        }
        int size = listI0.size() - 1;
        if (size < 0) {
            size = 0;
        }
        if (!(size >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + size + " is less than zero.").toString());
        }
        if (size == 0) {
            return n3.j.f3483f;
        }
        if (size >= listI0.size()) {
            return n3.h.r0(listI0);
        }
        if (size == 1) {
            return d.S(n3.h.o0(listI0));
        }
        ArrayList arrayList = new ArrayList(size);
        Iterator<T> it = listI0.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i3++;
            if (i3 == size) {
                break;
            }
        }
        return d.W(arrayList);
    }
}
