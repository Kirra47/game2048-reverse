package x3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Iterable<m3.c<? extends String, ? extends String>>, t3.a {
    public static final b g = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f4390f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<String> f4391a = new ArrayList(20);

        public final a a(String str, String str2) {
            this.f4391a.add(str);
            this.f4391a.add(w3.j.K0(str2).toString());
            return this;
        }

        public final r b() {
            Object[] array = this.f4391a.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            return new r((String[]) array, null);
        }

        public final a c(String str) {
            int i3 = 0;
            while (i3 < this.f4391a.size()) {
                if (w3.g.o0(str, this.f4391a.get(i3), true)) {
                    this.f4391a.remove(i3);
                    this.f4391a.remove(i3);
                    i3 -= 2;
                }
                i3 += 2;
            }
            return this;
        }
    }

    public static final class b {
        public b(v2.e eVar) {
        }

        public final void a(String str) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("name is empty".toString());
            }
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                if (!('!' <= cCharAt && '~' >= cCharAt)) {
                    throw new IllegalArgumentException(y3.c.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i3), str).toString());
                }
            }
        }

        public final void b(String str, String str2) {
            int length = str.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                if (!(cCharAt == '\t' || (' ' <= cCharAt && '~' >= cCharAt))) {
                    throw new IllegalArgumentException(y3.c.i("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i3), str2, str).toString());
                }
            }
        }

        public final r c(String... strArr) throws CloneNotSupportedException {
            if (!(strArr.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values".toString());
            }
            Object objClone = strArr.clone();
            Objects.requireNonNull(objClone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            String[] strArr2 = (String[]) objClone;
            int length = strArr2.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (!(strArr2[i3] != null)) {
                    throw new IllegalArgumentException("Headers cannot be null".toString());
                }
                String str = strArr2[i3];
                Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                strArr2[i3] = w3.j.K0(str).toString();
            }
            u3.a aVarV = v2.e.V(v2.e.b0(0, strArr2.length), 2);
            int i5 = aVarV.f4077f;
            int i6 = aVarV.g;
            int i7 = aVarV.f4078h;
            if (i7 < 0 ? i5 >= i6 : i5 <= i6) {
                while (true) {
                    String str2 = strArr2[i5];
                    String str3 = strArr2[i5 + 1];
                    a(str2);
                    b(str3, str2);
                    if (i5 == i6) {
                        break;
                    }
                    i5 += i7;
                }
            }
            return new r(strArr2, null);
        }
    }

    public r(String[] strArr, v2.e eVar) {
        this.f4390f = strArr;
    }

    public final String a(String str) {
        s.d.z(str, "name");
        String[] strArr = this.f4390f;
        u3.a aVarV = v2.e.V(v2.e.t(strArr.length - 2, 0), 2);
        int i3 = aVarV.f4077f;
        int i5 = aVarV.g;
        int i6 = aVarV.f4078h;
        if (i6 < 0 ? i3 >= i5 : i3 <= i5) {
            while (!w3.g.o0(str, strArr[i3], true)) {
                if (i3 != i5) {
                    i3 += i6;
                }
            }
            return strArr[i3 + 1];
        }
        return null;
    }

    public final String b(int i3) {
        return this.f4390f[i3 * 2];
    }

    public final a c() {
        a aVar = new a();
        List<String> list = aVar.f4391a;
        String[] strArr = this.f4390f;
        s.d.z(list, "$this$addAll");
        s.d.z(strArr, "elements");
        list.addAll(n3.d.g0(strArr));
        return aVar;
    }

    public final String d(int i3) {
        return this.f4390f[(i3 * 2) + 1];
    }

    public boolean equals(Object obj) {
        return (obj instanceof r) && Arrays.equals(this.f4390f, ((r) obj).f4390f);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f4390f);
    }

    @Override // java.lang.Iterable
    public Iterator<m3.c<? extends String, ? extends String>> iterator() {
        int size = size();
        m3.c[] cVarArr = new m3.c[size];
        for (int i3 = 0; i3 < size; i3++) {
            cVarArr[i3] = new m3.c(b(i3), d(i3));
        }
        return new s3.a(cVarArr);
    }

    public final int size() {
        return this.f4390f.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append(b(i3));
            sb.append(": ");
            sb.append(d(i3));
            sb.append("\n");
        }
        String string = sb.toString();
        s.d.y(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
