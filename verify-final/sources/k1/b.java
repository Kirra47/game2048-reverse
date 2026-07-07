package k1;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class b implements a1.l<Bitmap> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a1.i<Integer> f3321f = a1.i.a("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final a1.i<Bitmap.CompressFormat> g = new a1.i<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, a1.i.f33e);

    @Override // a1.l
    public a1.c g(a1.j jVar) {
        return a1.c.TRANSFORMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008e A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #6 {all -> 0x00df, blocks: (B:10:0x004a, B:15:0x006a, B:31:0x0088, B:33:0x008e, B:38:0x00db, B:39:0x00de, B:29:0x0084), top: B:52:0x004a }] */
    @Override // a1.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean l(Object obj, File file, a1.j jVar) {
        FileOutputStream fileOutputStream;
        Bitmap bitmap = (Bitmap) ((d1.t) obj).c();
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) jVar.c(g);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        StringBuilder sbL = androidx.activity.result.a.l("encode: [");
        sbL.append(bitmap.getWidth());
        sbL.append("x");
        sbL.append(bitmap.getHeight());
        sbL.append("] ");
        sbL.append(compressFormat);
        String string = sbL.toString();
        int i3 = c0.b.f1718a;
        Trace.beginSection(string);
        try {
            int i5 = x1.d.f4304b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            int iIntValue = ((Integer) jVar.c(f3321f)).intValue();
            boolean z4 = false;
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (IOException unused) {
                    }
                } catch (IOException e5) {
                    e = e5;
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
            try {
                bitmap.compress(compressFormat, iIntValue, fileOutputStream);
                fileOutputStream.close();
                z4 = true;
                fileOutputStream.close();
            } catch (IOException e6) {
                e = e6;
                fileOutputStream2 = fileOutputStream;
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                if (Log.isLoggable("BitmapEncoder", 2)) {
                }
                return z4;
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + x1.h.d(bitmap) + " in " + x1.d.a(jElapsedRealtimeNanos) + ", options format: " + jVar.c(g) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z4;
        } finally {
            Trace.endSection();
        }
    }
}
