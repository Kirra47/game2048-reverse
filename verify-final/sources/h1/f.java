package h1;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f implements a1.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f3098b;
    public final URL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f3101f;
    public volatile byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3102h;

    public f(String str) {
        g gVar = g.f3103a;
        this.c = null;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f3099d = str;
        Objects.requireNonNull(gVar, "Argument must not be null");
        this.f3098b = gVar;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(a1.h.f32a);
        }
        messageDigest.update(this.g);
    }

    public String c() {
        String str = this.f3099d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        Objects.requireNonNull(url, "Argument must not be null");
        return url.toString();
    }

    public URL d() {
        if (this.f3101f == null) {
            if (TextUtils.isEmpty(this.f3100e)) {
                String string = this.f3099d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.c;
                    Objects.requireNonNull(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f3100e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f3101f = new URL(this.f3100e);
        }
        return this.f3101f;
    }

    @Override // a1.h
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return c().equals(fVar.c()) && this.f3098b.equals(fVar.f3098b);
    }

    @Override // a1.h
    public int hashCode() {
        if (this.f3102h == 0) {
            int iHashCode = c().hashCode();
            this.f3102h = iHashCode;
            this.f3102h = this.f3098b.hashCode() + (iHashCode * 31);
        }
        return this.f3102h;
    }

    public String toString() {
        return c();
    }

    public f(URL url) {
        g gVar = g.f3103a;
        Objects.requireNonNull(url, "Argument must not be null");
        this.c = url;
        this.f3099d = null;
        Objects.requireNonNull(gVar, "Argument must not be null");
        this.f3098b = gVar;
    }
}
