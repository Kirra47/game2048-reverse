package k1;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class g extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f3313b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(a1.h.f32a);

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f3313b);
    }

    @Override // k1.d
    public Bitmap c(e1.d dVar, Bitmap bitmap, int i3, int i5) {
        Paint paint = r.f3347a;
        if (bitmap.getWidth() > i3 || bitmap.getHeight() > i5) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return r.b(dVar, bitmap, i3, i5);
        }
        if (!Log.isLoggable("TransformationUtils", 2)) {
            return bitmap;
        }
        Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        return bitmap;
    }

    @Override // a1.m, a1.h
    public boolean equals(Object obj) {
        return obj instanceof g;
    }

    @Override // a1.m, a1.h
    public int hashCode() {
        return -670243078;
    }
}
