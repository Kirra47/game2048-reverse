package e1;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class i implements d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Bitmap.Config f2646j = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Bitmap.Config> f2648b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2651f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2653i;

    public interface a {
    }

    public static final class b implements a {
    }

    public i(long j3) {
        l lVar = new l();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i3 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i3 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set<Bitmap.Config> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f2649d = j3;
        this.f2647a = lVar;
        this.f2648b = setUnmodifiableSet;
        this.c = new b();
    }

    @Override // e1.d
    @SuppressLint({"InlinedApi"})
    public void a(int i3) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i3);
        }
        if (i3 >= 40) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "clearMemory");
            }
            i(0L);
        } else if (i3 >= 20) {
            i(this.f2649d / 2);
        }
    }

    @Override // e1.d
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        i(0L);
    }

    @Override // e1.d
    public Bitmap c(int i3, int i5, Bitmap.Config config) {
        Bitmap bitmapH = h(i3, i5, config);
        if (bitmapH != null) {
            return bitmapH;
        }
        if (config == null) {
            config = f2646j;
        }
        return Bitmap.createBitmap(i3, i5, config);
    }

    @Override // e1.d
    public Bitmap d(int i3, int i5, Bitmap.Config config) {
        Bitmap bitmapH = h(i3, i5, config);
        if (bitmapH != null) {
            bitmapH.eraseColor(0);
            return bitmapH;
        }
        if (config == null) {
            config = f2646j;
        }
        return Bitmap.createBitmap(i3, i5, config);
    }

    @Override // e1.d
    public synchronized void e(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                Objects.requireNonNull((l) this.f2647a);
                if (x1.h.d(bitmap) <= this.f2649d && this.f2648b.contains(bitmap.getConfig())) {
                    Objects.requireNonNull((l) this.f2647a);
                    int iD = x1.h.d(bitmap);
                    ((l) this.f2647a).f(bitmap);
                    Objects.requireNonNull(this.c);
                    this.f2652h++;
                    this.f2650e += (long) iD;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Put bitmap in pool=" + ((l) this.f2647a).e(bitmap));
                    }
                    f();
                    i(this.f2649d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + ((l) this.f2647a).e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f2648b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            g();
        }
    }

    public final void g() {
        StringBuilder sbL = androidx.activity.result.a.l("Hits=");
        sbL.append(this.f2651f);
        sbL.append(", misses=");
        sbL.append(this.g);
        sbL.append(", puts=");
        sbL.append(this.f2652h);
        sbL.append(", evictions=");
        sbL.append(this.f2653i);
        sbL.append(", currentSize=");
        sbL.append(this.f2650e);
        sbL.append(", maxSize=");
        sbL.append(this.f2649d);
        sbL.append("\nStrategy=");
        sbL.append(this.f2647a);
        Log.v("LruBitmapPool", sbL.toString());
    }

    public final synchronized Bitmap h(int i3, int i5, Bitmap.Config config) {
        Bitmap bitmapB;
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
        bitmapB = ((l) this.f2647a).b(i3, i5, config != null ? config : f2646j);
        if (bitmapB == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Missing bitmap=");
                Objects.requireNonNull((l) this.f2647a);
                sb.append(l.c(x1.h.c(i3, i5, config), config));
                Log.d("LruBitmapPool", sb.toString());
            }
            this.g++;
        } else {
            this.f2651f++;
            long j3 = this.f2650e;
            Objects.requireNonNull((l) this.f2647a);
            this.f2650e = j3 - ((long) x1.h.d(bitmapB));
            Objects.requireNonNull(this.c);
            bitmapB.setHasAlpha(true);
            bitmapB.setPremultiplied(true);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Get bitmap=");
            Objects.requireNonNull((l) this.f2647a);
            sb2.append(l.c(x1.h.c(i3, i5, config), config));
            Log.v("LruBitmapPool", sb2.toString());
        }
        f();
        return bitmapB;
    }

    public final synchronized void i(long j3) {
        while (this.f2650e > j3) {
            l lVar = (l) this.f2647a;
            Bitmap bitmapC = lVar.f2658b.c();
            if (bitmapC != null) {
                lVar.a(Integer.valueOf(x1.h.d(bitmapC)), bitmapC);
            }
            if (bitmapC == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    g();
                }
                this.f2650e = 0L;
                return;
            }
            Objects.requireNonNull(this.c);
            long j5 = this.f2650e;
            Objects.requireNonNull((l) this.f2647a);
            this.f2650e = j5 - ((long) x1.h.d(bitmapC));
            this.f2653i++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + ((l) this.f2647a).e(bitmapC));
            }
            f();
            bitmapC.recycle();
        }
    }
}
