package k1;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class p extends d {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(a1.h.f32a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3342b;

    public p(int i3) {
        s.d.u(i3 > 0, "roundingRadius must be greater than 0.");
        this.f3342b = i3;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f3342b).array());
    }

    @Override // k1.d
    public Bitmap c(e1.d dVar, Bitmap bitmap, int i3, int i5) {
        Bitmap bitmapD;
        int i6 = this.f3342b;
        Paint paint = r.f3347a;
        s.d.u(i6 > 0, "roundingRadius must be greater than 0.");
        if (Bitmap.Config.ARGB_8888.equals(bitmap.getConfig())) {
            bitmapD = bitmap;
        } else {
            bitmapD = dVar.d(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapD).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Bitmap bitmapD2 = dVar.d(bitmapD.getWidth(), bitmapD.getHeight(), Bitmap.Config.ARGB_8888);
        bitmapD2.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapD, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapD2.getWidth(), bitmapD2.getHeight());
        Lock lock = r.f3348b;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapD2);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f5 = i6;
            canvas.drawRoundRect(rectF, f5, f5, paint2);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapD.equals(bitmap)) {
                dVar.e(bitmapD);
            }
            return bitmapD2;
        } catch (Throwable th) {
            r.f3348b.unlock();
            throw th;
        }
    }

    @Override // a1.m, a1.h
    public boolean equals(Object obj) {
        return (obj instanceof p) && this.f3342b == ((p) obj).f3342b;
    }

    @Override // a1.m, a1.h
    public int hashCode() {
        int i3 = this.f3342b;
        char[] cArr = x1.h.f4296a;
        return ((i3 + 527) * 31) - 569625254;
    }
}
