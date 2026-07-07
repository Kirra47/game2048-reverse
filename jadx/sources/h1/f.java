package h1;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f implements a1.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f3084b;
    public final URL c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f3087f;
    public volatile byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3088h;

    public f(String str) {
        g gVar = g.f3089a;
        this.c = null;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f3085d = str;
        Objects.requireNonNull(gVar, "Argument must not be null");
        this.f3084b = gVar;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(a1.h.f32a);
        }
        messageDigest.update(this.g);
    }

    public String c() {
        String str = this.f3085d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        Objects.requireNonNull(url, "Argument must not be null");
        return url.toString();
    }

    public URL d() {
        if (this.f3087f == null) {
            if (TextUtils.isEmpty(this.f3086e)) {
                String string = this.f3085d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.c;
                    Objects.requireNonNull(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f3086e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f3087f = new URL(this.f3086e);
        }
        return this.f3087f;
    }

    @Override // a1.h
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return c().equals(fVar.c()) && this.f3084b.equals(fVar.f3084b);
    }

    @Override // a1.h
    public int hashCode() {
        if (this.f3088h == 0) {
            int iHashCode = c().hashCode();
            this.f3088h = iHashCode;
            this.f3088h = this.f3084b.hashCode() + (iHashCode * 31);
        }
        return this.f3088h;
    }

    public String toString() {
        return c();
    }

    public f(URL url) {
        g gVar = g.f3089a;
        Objects.requireNonNull(url, "Argument must not be null");
        this.c = url;
        this.f3085d = null;
        Objects.requireNonNull(gVar, "Argument must not be null");
        this.f3084b = gVar;
    }
}
