package k1;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class m extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f3333b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(a1.h.f32a);

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f3333b);
    }

    @Override // k1.d
    public Bitmap c(e1.d dVar, Bitmap bitmap, int i3, int i5) {
        return r.b(dVar, bitmap, i3, i5);
    }

    @Override // a1.m, a1.h
    public boolean equals(Object obj) {
        return obj instanceof m;
    }

    @Override // a1.m, a1.h
    public int hashCode() {
        return 1572326941;
    }
}
