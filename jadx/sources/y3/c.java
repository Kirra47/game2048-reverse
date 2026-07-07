package y3;

import j4.e;
import j4.h;
import j4.p;
import j4.y;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import s.d;
import w3.g;
import w3.j;
import x3.a0;
import x3.r;
import x3.s;
import x3.v;
import x3.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f4554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f4555b = r.g.c(new String[0]);
    public static final a0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f4556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeZone f4557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w3.c f4558f;
    public static final String g;

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01cd, code lost:
    
        continue;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static {
        int i3;
        byte[] bArr = new byte[0];
        f4554a = bArr;
        e eVar = new e();
        eVar.J(bArr);
        long j3 = 0;
        c = new z(eVar, null, j3);
        c(j3, j3, j3);
        p.a aVar = p.f3265h;
        h.a aVar2 = h.f3250j;
        int i5 = 1;
        h[] hVarArr = {aVar2.a("efbbbf"), aVar2.a("feff"), aVar2.a("fffe"), aVar2.a("0000ffff"), aVar2.a("ffff0000")};
        ArrayList arrayList = new ArrayList(new n3.c(hVarArr, false));
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(5);
        for (int i6 = 0; i6 < 5; i6++) {
            h hVar = hVarArr[i6];
            arrayList2.add(-1);
        }
        Object[] array = arrayList2.toArray(new Integer[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        Integer[] numArr = (Integer[]) array;
        Integer[] numArr2 = (Integer[]) Arrays.copyOf(numArr, numArr.length);
        d.z(numArr2, "elements");
        ArrayList arrayList3 = numArr2.length == 0 ? new ArrayList() : new ArrayList(new n3.c(numArr2, true));
        int i7 = 0;
        int i8 = 0;
        while (i7 < 5) {
            h hVar2 = hVarArr[i7];
            int i9 = i8 + 1;
            int size = arrayList.size();
            int size2 = arrayList.size();
            if (size < 0) {
                throw new IllegalArgumentException("fromIndex (0) is greater than toIndex (" + size + ").");
            }
            if (size > size2) {
                throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
            }
            int i10 = size - 1;
            int i11 = 0;
            while (true) {
                if (i11 > i10) {
                    i3 = -(i11 + 1);
                    break;
                }
                i3 = (i11 + i10) >>> i5;
                Comparable comparable = (Comparable) arrayList.get(i3);
                int iCompareTo = comparable == hVar2 ? 0 : comparable == null ? -1 : hVar2 == null ? 1 : comparable.compareTo(hVar2);
                if (iCompareTo < 0) {
                    i11 = i3 + 1;
                } else if (iCompareTo > 0) {
                    i10 = i3 - 1;
                }
                i5 = 1;
            }
            arrayList3.set(i3, Integer.valueOf(i8));
            i7++;
            i8 = i9;
            i5 = 1;
        }
        if (!(((h) arrayList.get(0)).c() > 0)) {
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        }
        int i12 = 0;
        while (i12 < arrayList.size()) {
            h hVar3 = (h) arrayList.get(i12);
            int i13 = i12 + 1;
            int i14 = i13;
            while (i14 < arrayList.size()) {
                h hVar4 = (h) arrayList.get(i14);
                Objects.requireNonNull(hVar4);
                d.z(hVar3, "prefix");
                if (!hVar4.g(0, hVar3, 0, hVar3.c())) {
                    break;
                }
                if (!(hVar4.c() != hVar3.c())) {
                    throw new IllegalArgumentException(("duplicate option: " + hVar4).toString());
                }
                if (((Number) arrayList3.get(i14)).intValue() > ((Number) arrayList3.get(i12)).intValue()) {
                    arrayList.remove(i14);
                    arrayList3.remove(i14);
                } else {
                    i14++;
                }
            }
            i12 = i13;
        }
        e eVar2 = new e();
        aVar.a(0L, eVar2, 0, arrayList, 0, arrayList.size(), arrayList3);
        int[] iArr = new int[(int) aVar.b(eVar2)];
        int i15 = 0;
        while (!eVar2.r()) {
            iArr[i15] = eVar2.k();
            i15++;
        }
        Object[] objArrCopyOf = Arrays.copyOf(hVarArr, 5);
        d.y(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        f4556d = new p((h[]) objArrCopyOf, iArr, null);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        d.x(timeZone);
        f4557e = timeZone;
        f4558f = new w3.c("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        String strH0 = j.H0(v.class.getName(), "okhttp3.");
        if (g.n0(strH0, "Client", false, 2)) {
            strH0 = strH0.substring(0, strH0.length() - "Client".length());
            d.y(strH0, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        g = strH0;
    }

    public static final Throwable A(Exception exc, List<? extends Exception> list) throws IllegalAccessException, InvocationTargetException {
        d.z(exc, "$this$withSuppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator<? extends Exception> it = list.iterator();
        while (it.hasNext()) {
            v2.e.d(exc, it.next());
        }
        return exc;
    }

    public static final boolean a(s sVar, s sVar2) {
        d.z(sVar, "$this$canReuseConnectionFor");
        d.z(sVar2, "other");
        return d.q(sVar.f4383e, sVar2.f4383e) && sVar.f4384f == sVar2.f4384f && d.q(sVar.f4381b, sVar2.f4381b);
    }

    public static final int b(String str, long j3, TimeUnit timeUnit) {
        if (!(j3 >= 0)) {
            throw new IllegalStateException(androidx.activity.result.a.i(str, " < 0").toString());
        }
        long millis = timeUnit.toMillis(j3);
        if (!(millis <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(androidx.activity.result.a.i(str, " too large.").toString());
        }
        if (millis != 0 || j3 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(androidx.activity.result.a.i(str, " too small.").toString());
    }

    public static final void c(long j3, long j5, long j6) {
        if ((j5 | j6) < 0 || j5 > j3 || j3 - j5 < j6) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        d.z(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e5) {
            throw e5;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        try {
            socket.close();
        } catch (AssertionError e5) {
            throw e5;
        } catch (RuntimeException e6) {
            throw e6;
        } catch (Exception unused) {
        }
    }

    public static final int f(String str, char c5, int i3, int i5) {
        d.z(str, "$this$delimiterOffset");
        while (i3 < i5) {
            if (str.charAt(i3) == c5) {
                return i3;
            }
            i3++;
        }
        return i5;
    }

    public static final int g(String str, String str2, int i3, int i5) {
        d.z(str, "$this$delimiterOffset");
        while (i3 < i5) {
            if (j.w0(str2, str.charAt(i3), false, 2)) {
                return i3;
            }
            i3++;
        }
        return i5;
    }

    public static final boolean h(y yVar, int i3, TimeUnit timeUnit) {
        d.z(timeUnit, "timeUnit");
        try {
            return u(yVar, i3, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String i(String str, Object... objArr) {
        d.z(str, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        d.y(str2, "java.lang.String.format(locale, format, *args)");
        return str2;
    }

    public static final boolean j(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        d.z(strArr, "$this$hasIntersection");
        if (!(strArr.length == 0) && strArr2 != null) {
            if (!(strArr2.length == 0)) {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (comparator.compare(str, str2) == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long k(x3.y yVar) {
        String strA = yVar.f4450k.a("Content-Length");
        if (strA != null) {
            try {
                return Long.parseLong(strA);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    @SafeVarargs
    public static final <T> List<T> l(T... tArr) {
        d.z(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        d.z(objArrCopyOf, "elements");
        List<T> listUnmodifiableList = Collections.unmodifiableList(objArrCopyOf.length > 0 ? n3.d.g0(objArrCopyOf) : n3.j.f3469f);
        d.y(listUnmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (d.D(cCharAt, 31) <= 0 || d.D(cCharAt, 127) >= 0) {
                return i3;
            }
        }
        return -1;
    }

    public static final int n(String str, int i3, int i5) {
        d.z(str, "$this$indexOfFirstNonAsciiWhitespace");
        while (i3 < i5) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3;
            }
            i3++;
        }
        return i5;
    }

    public static final int o(String str, int i3, int i5) {
        d.z(str, "$this$indexOfLastNonAsciiWhitespace");
        int i6 = i5 - 1;
        if (i6 >= i3) {
            while (true) {
                char cCharAt = str.charAt(i6);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i6 + 1;
                }
                if (i6 == i3) {
                    break;
                }
                i6--;
            }
        }
        return i3;
    }

    public static final String[] p(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        d.z(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i3]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i3++;
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        return (String[]) array;
    }

    public static final int q(char c5) {
        if ('0' <= c5 && '9' >= c5) {
            return c5 - '0';
        }
        char c6 = 'a';
        if ('a' > c5 || 'f' < c5) {
            c6 = 'A';
            if ('A' > c5 || 'F' < c5) {
                return -1;
            }
        }
        return (c5 - c6) + 10;
    }

    public static final Charset r(j4.g gVar, Charset charset) {
        Charset charset2;
        String str;
        Charset charsetForName;
        d.z(gVar, "$this$readBomAsCharset");
        d.z(charset, "default");
        int iM = gVar.m(f4556d);
        if (iM == -1) {
            return charset;
        }
        if (iM == 0) {
            charset2 = StandardCharsets.UTF_8;
            str = "UTF_8";
        } else if (iM == 1) {
            charset2 = StandardCharsets.UTF_16BE;
            str = "UTF_16BE";
        } else {
            if (iM != 2) {
                if (iM == 3) {
                    w3.a aVar = w3.a.f4213d;
                    charsetForName = w3.a.c;
                    if (charsetForName == null) {
                        charsetForName = Charset.forName("UTF-32BE");
                        d.y(charsetForName, "Charset.forName(\"UTF-32BE\")");
                        w3.a.c = charsetForName;
                    }
                } else {
                    if (iM != 4) {
                        throw new AssertionError();
                    }
                    w3.a aVar2 = w3.a.f4213d;
                    charsetForName = w3.a.f4212b;
                    if (charsetForName == null) {
                        charsetForName = Charset.forName("UTF-32LE");
                        d.y(charsetForName, "Charset.forName(\"UTF-32LE\")");
                        w3.a.f4212b = charsetForName;
                    }
                }
                return charsetForName;
            }
            charset2 = StandardCharsets.UTF_16LE;
            str = "UTF_16LE";
        }
        String str2 = str;
        Charset charset3 = charset2;
        d.y(charset3, str2);
        return charset3;
    }

    public static final <T> T s(Object obj, Class<T> cls, String str) throws IllegalAccessException {
        T tCast;
        Object objS;
        d.z(cls, "fieldType");
        Class<?> superclass = obj.getClass();
        while (true) {
            tCast = null;
            if (!(!d.q(superclass, Object.class))) {
                if (!(!d.q(str, "delegate")) || (objS = s(obj, Object.class, "delegate")) == null) {
                    return null;
                }
                return (T) s(objS, cls, str);
            }
            try {
                Field declaredField = superclass.getDeclaredField(str);
                d.y(declaredField, "field");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (!cls.isInstance(obj2)) {
                    break;
                }
                tCast = cls.cast(obj2);
                break;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                d.y(superclass, "c.superclass");
            }
        }
        return tCast;
    }

    public static final int t(j4.g gVar) {
        d.z(gVar, "$this$readMedium");
        return (gVar.x() & 255) | ((gVar.x() & 255) << 16) | ((gVar.x() & 255) << 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069 A[PHI: r12
      0x0069: PHI (r12v6 boolean) = (r12v5 boolean), (r12v10 boolean) binds: [B:22:0x0067, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean u(y yVar, int i3, TimeUnit timeUnit) {
        boolean z4;
        d.z(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = yVar.c().e() ? yVar.c().c() - jNanoTime : Long.MAX_VALUE;
        yVar.c().d(Math.min(jC, timeUnit.toNanos(i3)) + jNanoTime);
        try {
            e eVar = new e();
            while (yVar.g(eVar, 8192L) != -1) {
                eVar.a(eVar.g);
            }
            z4 = true;
        } catch (InterruptedIOException unused) {
            z4 = false;
            if (jC == Long.MAX_VALUE) {
            }
        } catch (Throwable th) {
            j4.z zVarC = yVar.c();
            if (jC == Long.MAX_VALUE) {
                zVarC.a();
            } else {
                zVarC.d(jNanoTime + jC);
            }
            throw th;
        }
        if (jC == Long.MAX_VALUE) {
            yVar.c().a();
        } else {
            yVar.c().d(jNanoTime + jC);
        }
        return z4;
    }

    public static final r v(List<e4.c> list) {
        ArrayList arrayList = new ArrayList(20);
        for (e4.c cVar : list) {
            h hVar = cVar.f2665b;
            h hVar2 = cVar.c;
            String strJ = hVar.j();
            String strJ2 = hVar2.j();
            arrayList.add(strJ);
            arrayList.add(j.K0(strJ2).toString());
        }
        Object[] array = arrayList.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        return new r((String[]) array, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String w(s sVar, boolean z4) {
        String str;
        int i3;
        d.z(sVar, "$this$toHostHeader");
        if (j.x0(sVar.f4383e, ":", false, 2)) {
            str = '[' + sVar.f4383e + ']';
        } else {
            str = sVar.f4383e;
        }
        if (!z4) {
            int i5 = sVar.f4384f;
            String str2 = sVar.f4381b;
            d.z(str2, "scheme");
            int iHashCode = str2.hashCode();
            if (iHashCode != 3213448) {
                i3 = (iHashCode == 99617003 && str2.equals("https")) ? 443 : -1;
                if (i5 == i3) {
                    return str;
                }
            } else {
                if (str2.equals("http")) {
                    i3 = 80;
                }
                if (i5 == i3) {
                }
            }
        }
        return str + ':' + sVar.f4384f;
    }

    public static final <T> List<T> x(List<? extends T> list) {
        d.z(list, "$this$toImmutableList");
        List<T> listUnmodifiableList = Collections.unmodifiableList(n3.h.s0(list));
        d.y(listUnmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final int y(String str, int i3) {
        if (str != null) {
            try {
                long j3 = Long.parseLong(str);
                if (j3 > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
                if (j3 < 0) {
                    return 0;
                }
                return (int) j3;
            } catch (NumberFormatException unused) {
            }
        }
        return i3;
    }

    public static final String z(String str, int i3, int i5) {
        d.z(str, "$this$trimSubstring");
        int iN = n(str, i3, i5);
        String strSubstring = str.substring(iN, o(str, iN, i5));
        d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
