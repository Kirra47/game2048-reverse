package f1;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import y1.a;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1.e<a1.h, String> f2852a = new x1.e<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0.c<b> f2853b = new a.c(new f0.d(10), new a(this), y1.a.f4513a);

    public class a implements a.b<b> {
        public a(k kVar) {
        }

        @Override // y1.a.b
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    public static final class b implements a.d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final MessageDigest f2854f;
        public final y1.d g = new d.b();

        public b(MessageDigest messageDigest) {
            this.f2854f = messageDigest;
        }

        @Override // y1.a.d
        public y1.d g() {
            return this.g;
        }
    }

    public String a(a1.h hVar) {
        String strA;
        synchronized (this.f2852a) {
            strA = this.f2852a.a(hVar);
        }
        if (strA == null) {
            b bVarB = this.f2853b.b();
            Objects.requireNonNull(bVarB, "Argument must not be null");
            b bVar = bVarB;
            try {
                hVar.a(bVar.f2854f);
                byte[] bArrDigest = bVar.f2854f.digest();
                char[] cArr = x1.h.f4297b;
                synchronized (cArr) {
                    for (int i3 = 0; i3 < bArrDigest.length; i3++) {
                        int i5 = bArrDigest[i3] & 255;
                        int i6 = i3 * 2;
                        char[] cArr2 = x1.h.f4296a;
                        cArr[i6] = cArr2[i5 >>> 4];
                        cArr[i6 + 1] = cArr2[i5 & 15];
                    }
                    strA = new String(cArr);
                }
            } finally {
                this.f2853b.a(bVar);
            }
        }
        synchronized (this.f2852a) {
            this.f2852a.d(hVar, strA);
        }
        return strA;
    }
}
