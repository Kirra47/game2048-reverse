package a1;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b<Object> f33e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f34a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b<T> f35b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f36d;

    public class a implements b<Object> {
        @Override // a1.i.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    public i(String str, T t, b<T> bVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.c = str;
        this.f34a = t;
        Objects.requireNonNull(bVar, "Argument must not be null");
        this.f35b = bVar;
    }

    public static <T> i<T> a(String str, T t) {
        return new i<>(str, t, f33e);
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.c.equals(((i) obj).c);
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Option{key='");
        sbL.append(this.c);
        sbL.append('\'');
        sbL.append('}');
        return sbL.toString();
    }
}
