package x3;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f4451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f4452b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f4453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.activity.result.d f4454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<Class<?>, Object> f4455f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f4456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4457b;
        public r.a c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.activity.result.d f4458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<Class<?>, Object> f4459e;

        public a() {
            this.f4459e = new LinkedHashMap();
            this.f4457b = "GET";
            this.c = new r.a();
        }

        public a(x xVar) {
            LinkedHashMap linkedHashMap;
            this.f4459e = new LinkedHashMap();
            this.f4456a = xVar.f4452b;
            this.f4457b = xVar.c;
            this.f4458d = xVar.f4454e;
            if (xVar.f4455f.isEmpty()) {
                linkedHashMap = new LinkedHashMap();
            } else {
                Map<Class<?>, Object> map = xVar.f4455f;
                s.d.z(map, "$this$toMutableMap");
                linkedHashMap = new LinkedHashMap(map);
            }
            this.f4459e = linkedHashMap;
            this.c = xVar.f4453d.c();
        }

        public x a() {
            Map mapUnmodifiableMap;
            s sVar = this.f4456a;
            if (sVar == null) {
                throw new IllegalStateException("url == null".toString());
            }
            String str = this.f4457b;
            r rVarB = this.c.b();
            androidx.activity.result.d dVar = this.f4458d;
            Map<Class<?>, Object> map = this.f4459e;
            byte[] bArr = y3.c.f4568a;
            s.d.z(map, "$this$toImmutableMap");
            if (map.isEmpty()) {
                mapUnmodifiableMap = n3.k.f3484f;
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
                s.d.y(mapUnmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
            }
            return new x(sVar, str, rVarB, dVar, mapUnmodifiableMap);
        }

        public a b(String str, String str2) {
            s.d.z(str2, "value");
            r.a aVar = this.c;
            Objects.requireNonNull(aVar);
            r.b bVar = r.g;
            bVar.a(str);
            bVar.b(str2, str);
            aVar.c(str);
            aVar.a(str, str2);
            return this;
        }

        public a c(String str, androidx.activity.result.d dVar) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("method.isEmpty() == true".toString());
            }
            if (dVar == null) {
                if (!(!(s.d.q(str, "POST") || s.d.q(str, "PUT") || s.d.q(str, "PATCH") || s.d.q(str, "PROPPATCH") || s.d.q(str, "REPORT")))) {
                    throw new IllegalArgumentException(androidx.activity.result.a.j("method ", str, " must have a request body.").toString());
                }
            } else if (!s.d.X(str)) {
                throw new IllegalArgumentException(androidx.activity.result.a.j("method ", str, " must not have a request body.").toString());
            }
            this.f4457b = str;
            this.f4458d = dVar;
            return this;
        }

        public a d(s sVar) {
            s.d.z(sVar, "url");
            this.f4456a = sVar;
            return this;
        }
    }

    public x(s sVar, String str, r rVar, androidx.activity.result.d dVar, Map<Class<?>, ? extends Object> map) {
        s.d.z(str, "method");
        this.f4452b = sVar;
        this.c = str;
        this.f4453d = rVar;
        this.f4454e = dVar;
        this.f4455f = map;
    }

    public final c a() {
        c cVar = this.f4451a;
        if (cVar != null) {
            return cVar;
        }
        c cVarB = c.f4325n.b(this.f4453d);
        this.f4451a = cVarB;
        return cVarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Request{method=");
        sbL.append(this.c);
        sbL.append(", url=");
        sbL.append(this.f4452b);
        if (this.f4453d.size() != 0) {
            sbL.append(", headers=[");
            int i3 = 0;
            Iterator<m3.c<? extends String, ? extends String>> it = this.f4453d.iterator();
            while (true) {
                s3.a aVar = (s3.a) it;
                if (!aVar.hasNext()) {
                    sbL.append(']');
                    break;
                }
                Object next = aVar.next();
                int i5 = i3 + 1;
                if (i3 < 0) {
                    s.d.e0();
                    throw null;
                }
                m3.c cVar = (m3.c) next;
                String str = (String) cVar.f3429f;
                String str2 = (String) cVar.g;
                if (i3 > 0) {
                    sbL.append(", ");
                }
                sbL.append(str);
                sbL.append(':');
                sbL.append(str2);
                i3 = i5;
            }
        }
        if (!this.f4455f.isEmpty()) {
            sbL.append(", tags=");
            sbL.append(this.f4455f);
        }
        sbL.append('}');
        String string = sbL.toString();
        s.d.y(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
