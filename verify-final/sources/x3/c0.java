package x3;

/* JADX INFO: loaded from: classes.dex */
public enum c0 {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");


    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f4340m = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4341f;

    public static final class a {
        public a(v2.e eVar) {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final c0 a(String str) {
            s.d.z(str, "javaName");
            int iHashCode = str.hashCode();
            if (iHashCode != 79201641) {
                if (iHashCode != 79923350) {
                    switch (iHashCode) {
                        case -503070503:
                            if (str.equals("TLSv1.1")) {
                                return c0.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (str.equals("TLSv1.2")) {
                                return c0.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (str.equals("TLSv1.3")) {
                                return c0.TLS_1_3;
                            }
                            break;
                    }
                } else if (str.equals("TLSv1")) {
                    return c0.TLS_1_0;
                }
            } else if (str.equals("SSLv3")) {
                return c0.SSL_3_0;
            }
            throw new IllegalArgumentException(androidx.activity.result.a.i("Unexpected TLS version: ", str));
        }
    }

    c0(String str) {
        this.f4341f = str;
    }
}
