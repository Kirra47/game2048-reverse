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
    public c f4437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f4438b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f4439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.activity.result.d f4440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<Class<?>, Object> f4441f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f4442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4443b;
        public r.a c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.activity.result.d f4444d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<Class<?>, Object> f4445e;

        public a() {
            this.f4445e = new LinkedHashMap();
            this.f4443b = "GET";
            this.c = new r.a();
        }

        public a(x xVar) {
            LinkedHashMap linkedHashMap;
            this.f4445e = new LinkedHashMap();
            this.f4442a = xVar.f4438b;
            this.f4443b = xVar.c;
            this.f4444d = xVar.f4440e;
            if (xVar.f4441f.isEmpty()) {
                linkedHashMap = new LinkedHashMap();
            } else {
                Map<Class<?>, Object> map = xVar.f4441f;
                s.d.z(map, "$this$toMutableMap");
                linkedHashMap = new LinkedHashMap(map);
            }
            this.f4445e = linkedHashMap;
            this.c = xVar.f4439d.c();
        }

        public x a() {
            Map mapUnmodifiableMap;
            s sVar = this.f4442a;
            if (sVar == null) {
                throw new IllegalStateException("url == null".toString());
            }
            String str = this.f4443b;
            r rVarB = this.c.b();
            androidx.activity.result.d dVar = this.f4444d;
            Map<Class<?>, Object> map = this.f4445e;
            byte[] bArr = y3.c.f4554a;
            s.d.z(map, "$this$toImmutableMap");
            if (map.isEmpty()) {
                mapUnmodifiableMap = n3.k.f3470f;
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
            this.f4443b = str;
            this.f4444d = dVar;
            return this;
        }

        public a d(s sVar) {
            s.d.z(sVar, "url");
            this.f4442a = sVar;
            return this;
        }
    }

    public x(s sVar, String str, r rVar, androidx.activity.result.d dVar, Map<Class<?>, ? extends Object> map) {
        s.d.z(str, "method");
        this.f4438b = sVar;
        this.c = str;
        this.f4439d = rVar;
        this.f4440e = dVar;
        this.f4441f = map;
    }

    public final c a() {
        c cVar = this.f4437a;
        if (cVar != null) {
            return cVar;
        }
        c cVarB = c.f4311n.b(this.f4439d);
        this.f4437a = cVarB;
        return cVarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Request{method=");
        sbL.append(this.c);
        sbL.append(", url=");
        sbL.append(this.f4438b);
        if (this.f4439d.size() != 0) {
            sbL.append(", headers=[");
            int i3 = 0;
            Iterator<m3.c<? extends String, ? extends String>> it = this.f4439d.iterator();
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
                String str = (String) cVar.f3415f;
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
        if (!this.f4441f.isEmpty()) {
            sbL.append(", tags=");
            sbL.append(this.f4441f);
        }
        sbL.append('}');
        String string = sbL.toString();
        s.d.y(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
