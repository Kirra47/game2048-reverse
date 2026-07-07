package k1;

import a1.i;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class t<T> implements a1.k<T, Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1.i<Long> f3350d = new a1.i<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a1.i<Integer> f3351e = new a1.i<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f3352f = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<T> f3353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e1.d f3354b;
    public final d c;

    public class a implements i.b<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f3355a = ByteBuffer.allocate(8);

        @Override // a1.i.b
        public void a(byte[] bArr, Long l, MessageDigest messageDigest) {
            Long l4 = l;
            messageDigest.update(bArr);
            synchronized (this.f3355a) {
                this.f3355a.position(0);
                messageDigest.update(this.f3355a.putLong(l4.longValue()).array());
            }
        }
    }

    public class b implements i.b<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f3356a = ByteBuffer.allocate(4);

        @Override // a1.i.b
        public void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            Integer num2 = num;
            if (num2 == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f3356a) {
                this.f3356a.position(0);
                messageDigest.update(this.f3356a.putInt(num2.intValue()).array());
            }
        }
    }

    public static final class c implements e<AssetFileDescriptor> {
        public c(a aVar) {
        }

        @Override // k1.t.e
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }
    }

    public static class d {
    }

    public interface e<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    public static final class f implements e<ParcelFileDescriptor> {
        @Override // k1.t.e
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    public t(e1.d dVar, e<T> eVar) {
        d dVar2 = f3352f;
        this.f3354b = dVar;
        this.f3353a = eVar;
        this.c = dVar2;
    }

    @Override // a1.k
    public d1.t<Bitmap> a(T t, int i3, int i5, a1.j jVar) throws IOException {
        long jLongValue = ((Long) jVar.c(f3350d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("Requested frame must be non-negative, or DEFAULT_FRAME, given: ", jLongValue));
        }
        Integer num = (Integer) jVar.c(f3351e);
        if (num == null) {
            num = 2;
        }
        Objects.requireNonNull(this.c);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                this.f3353a.a(mediaMetadataRetriever, t);
                int iIntValue = num.intValue();
                Bitmap frameAtTime = (Build.VERSION.SDK_INT < 27 || i3 == Integer.MIN_VALUE || i5 == Integer.MIN_VALUE) ? mediaMetadataRetriever.getFrameAtTime(jLongValue, iIntValue) : mediaMetadataRetriever.getScaledFrameAtTime(jLongValue, iIntValue, i3, i5);
                mediaMetadataRetriever.release();
                return k1.c.g(frameAtTime, this.f3354b);
            } catch (RuntimeException e5) {
                throw new IOException(e5);
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    @Override // a1.k
    public boolean b(T t, a1.j jVar) {
        return true;
    }
}
