package h1;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<h>> f3090b;
    public volatile Map<String, String> c;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Map<String, List<h>> f3091b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map<String, List<h>> f3092a = f3091b;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
                int length = property.length();
                StringBuilder sb = new StringBuilder(property.length());
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = property.charAt(i3);
                    if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                        cCharAt = '?';
                    }
                    sb.append(cCharAt);
                }
                property = sb.toString();
            }
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                map.put("User-Agent", Collections.singletonList(new b(property)));
            }
            f3091b = Collections.unmodifiableMap(map);
        }
    }

    public static final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3093a;

        public b(String str) {
            this.f3093a = str;
        }

        @Override // h1.h
        public String a() {
            return this.f3093a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f3093a.equals(((b) obj).f3093a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3093a.hashCode();
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("StringHeaderFactory{value='");
            sbL.append(this.f3093a);
            sbL.append('\'');
            sbL.append('}');
            return sbL.toString();
        }
    }

    public i(Map<String, List<h>> map) {
        this.f3090b = Collections.unmodifiableMap(map);
    }

    @Override // h1.g
    public Map<String, String> a() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.c;
    }

    public final Map<String, String> b() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<h>> entry : this.f3090b.entrySet()) {
            List<h> value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = value.size();
            for (int i3 = 0; i3 < size; i3++) {
                String strA = value.get(i3).a();
                if (!TextUtils.isEmpty(strA)) {
                    sb.append(strA);
                    if (i3 != value.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put(entry.getKey(), string);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f3090b.equals(((i) obj).f3090b);
        }
        return false;
    }

    public int hashCode() {
        return this.f3090b.hashCode();
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("LazyHeaders{headers=");
        sbL.append(this.f3090b);
        sbL.append('}');
        return sbL.toString();
    }
}
