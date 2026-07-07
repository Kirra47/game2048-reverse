package k1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f3326b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(a1.h.f32a);

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f3326b);
    }

    @Override // k1.d
    public Bitmap c(e1.d dVar, Bitmap bitmap, int i3, int i5) {
        float width;
        float height;
        Paint paint = r.f3361a;
        if (bitmap.getWidth() == i3 && bitmap.getHeight() == i5) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i5 > bitmap.getHeight() * i3) {
            width = i5 / bitmap.getHeight();
            width2 = (i3 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i3 / bitmap.getWidth();
            height = (i5 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapD = dVar.d(i3, i5, r.c(bitmap));
        bitmapD.setHasAlpha(bitmap.hasAlpha());
        r.a(bitmap, bitmapD, matrix);
        return bitmapD;
    }

    @Override // a1.m, a1.h
    public boolean equals(Object obj) {
        return obj instanceof f;
    }

    @Override // a1.m, a1.h
    public int hashCode() {
        return -599754482;
    }
}
