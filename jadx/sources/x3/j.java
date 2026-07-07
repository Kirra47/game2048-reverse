package x3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f4348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f4349f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4351b;
    public final String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f4352d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String[] f4354b;
        public String[] c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4355d;

        public a(j jVar) {
            this.f4353a = jVar.f4350a;
            this.f4354b = jVar.c;
            this.c = jVar.f4352d;
            this.f4355d = jVar.f4351b;
        }

        public a(boolean z4) {
            this.f4353a = z4;
        }

        public final j a() {
            return new j(this.f4353a, this.f4355d, this.f4354b, this.c);
        }

        public final a b(String... strArr) {
            s.d.z(strArr, "cipherSuites");
            if (!this.f4353a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            if (!(!(strArr.length == 0))) {
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            Object objClone = strArr.clone();
            Objects.requireNonNull(objClone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            this.f4354b = (String[]) objClone;
            return this;
        }

        public final a c(h... hVarArr) {
            s.d.z(hVarArr, "cipherSuites");
            if (!this.f4353a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            ArrayList arrayList = new ArrayList(hVarArr.length);
            for (h hVar : hVarArr) {
                arrayList.add(hVar.f4347a);
            }
            Object[] array = arrayList.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            String[] strArr = (String[]) array;
            b((String[]) Arrays.copyOf(strArr, strArr.length));
            return this;
        }

        public final a d(boolean z4) {
            if (!this.f4353a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
            }
            this.f4355d = z4;
            return this;
        }

        public final a e(String... strArr) {
            s.d.z(strArr, "tlsVersions");
            if (!this.f4353a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            if (!(!(strArr.length == 0))) {
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            Object objClone = strArr.clone();
            Objects.requireNonNull(objClone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            this.c = (String[]) objClone;
            return this;
        }

        public final a f(c0... c0VarArr) {
            if (!this.f4353a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            ArrayList arrayList = new ArrayList(c0VarArr.length);
            for (c0 c0Var : c0VarArr) {
                arrayList.add(c0Var.f4327f);
            }
            Object[] array = arrayList.toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            String[] strArr = (String[]) array;
            e((String[]) Arrays.copyOf(strArr, strArr.length));
            return this;
        }
    }

    static {
        h hVar = h.f4344q;
        h hVar2 = h.f4345r;
        h hVar3 = h.f4346s;
        h hVar4 = h.f4340k;
        h hVar5 = h.f4341m;
        h hVar6 = h.l;
        h hVar7 = h.f4342n;
        h hVar8 = h.f4343p;
        h hVar9 = h.o;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9};
        h[] hVarArr2 = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, h.f4338i, h.f4339j, h.g, h.f4337h, h.f4335e, h.f4336f, h.f4334d};
        a aVar = new a(true);
        aVar.c((h[]) Arrays.copyOf(hVarArr, 9));
        c0 c0Var = c0.TLS_1_3;
        c0 c0Var2 = c0.TLS_1_2;
        aVar.f(c0Var, c0Var2);
        aVar.d(true);
        aVar.a();
        a aVar2 = new a(true);
        aVar2.c((h[]) Arrays.copyOf(hVarArr2, 16));
        aVar2.f(c0Var, c0Var2);
        aVar2.d(true);
        f4348e = aVar2.a();
        a aVar3 = new a(true);
        aVar3.c((h[]) Arrays.copyOf(hVarArr2, 16));
        aVar3.f(c0Var, c0Var2, c0.TLS_1_1, c0.TLS_1_0);
        aVar3.d(true);
        aVar3.a();
        f4349f = new j(false, false, null, null);
    }

    public j(boolean z4, boolean z5, String[] strArr, String[] strArr2) {
        this.f4350a = z4;
        this.f4351b = z5;
        this.c = strArr;
        this.f4352d = strArr2;
    }

    public final List<h> a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(h.t.b(str));
        }
        return n3.h.r0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        s.d.z(sSLSocket, "socket");
        if (!this.f4350a) {
            return false;
        }
        String[] strArr = this.f4352d;
        if (strArr != null && !y3.c.j(strArr, sSLSocket.getEnabledProtocols(), o3.a.f3510a)) {
            return false;
        }
        String[] strArr2 = this.c;
        if (strArr2 == null) {
            return true;
        }
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        h.b bVar = h.t;
        Comparator<String> comparator = h.f4333b;
        return y3.c.j(strArr2, enabledCipherSuites, h.f4333b);
    }

    public final List<c0> c() {
        String[] strArr = this.f4352d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(c0.f4326m.a(str));
        }
        return n3.h.r0(arrayList);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z4 = this.f4350a;
        j jVar = (j) obj;
        if (z4 != jVar.f4350a) {
            return false;
        }
        return !z4 || (Arrays.equals(this.c, jVar.c) && Arrays.equals(this.f4352d, jVar.f4352d) && this.f4351b == jVar.f4351b);
    }

    public int hashCode() {
        if (!this.f4350a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f4352d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f4351b ? 1 : 0);
    }

    public String toString() {
        if (!this.f4350a) {
            return "ConnectionSpec()";
        }
        StringBuilder sbA = p.g.a("ConnectionSpec(", "cipherSuites=");
        sbA.append(Objects.toString(a(), "[all enabled]"));
        sbA.append(", ");
        sbA.append("tlsVersions=");
        sbA.append(Objects.toString(c(), "[all enabled]"));
        sbA.append(", ");
        sbA.append("supportsTlsExtensions=");
        sbA.append(this.f4351b);
        sbA.append(')');
        return sbA.toString();
    }
}
