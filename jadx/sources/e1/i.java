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
    public static final Bitmap.Config f2632j = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Bitmap.Config> f2634b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2637f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2639i;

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
        this.f2635d = j3;
        this.f2633a = lVar;
        this.f2634b = setUnmodifiableSet;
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
            i(this.f2635d / 2);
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
            config = f2632j;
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
            config = f2632j;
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
                Objects.requireNonNull((l) this.f2633a);
                if (x1.h.d(bitmap) <= this.f2635d && this.f2634b.contains(bitmap.getConfig())) {
                    Objects.requireNonNull((l) this.f2633a);
                    int iD = x1.h.d(bitmap);
                    ((l) this.f2633a).f(bitmap);
                    Objects.requireNonNull(this.c);
                    this.f2638h++;
                    this.f2636e += (long) iD;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Put bitmap in pool=" + ((l) this.f2633a).e(bitmap));
                    }
                    f();
                    i(this.f2635d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + ((l) this.f2633a).e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f2634b.contains(bitmap.getConfig()));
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
        sbL.append(this.f2637f);
        sbL.append(", misses=");
        sbL.append(this.g);
        sbL.append(", puts=");
        sbL.append(this.f2638h);
        sbL.append(", evictions=");
        sbL.append(this.f2639i);
        sbL.append(", currentSize=");
        sbL.append(this.f2636e);
        sbL.append(", maxSize=");
        sbL.append(this.f2635d);
        sbL.append("\nStrategy=");
        sbL.append(this.f2633a);
        Log.v("LruBitmapPool", sbL.toString());
    }

    public final synchronized Bitmap h(int i3, int i5, Bitmap.Config config) {
        Bitmap bitmapB;
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
        bitmapB = ((l) this.f2633a).b(i3, i5, config != null ? config : f2632j);
        if (bitmapB == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Missing bitmap=");
                Objects.requireNonNull((l) this.f2633a);
                sb.append(l.c(x1.h.c(i3, i5, config), config));
                Log.d("LruBitmapPool", sb.toString());
            }
            this.g++;
        } else {
            this.f2637f++;
            long j3 = this.f2636e;
            Objects.requireNonNull((l) this.f2633a);
            this.f2636e = j3 - ((long) x1.h.d(bitmapB));
            Objects.requireNonNull(this.c);
            bitmapB.setHasAlpha(true);
            bitmapB.setPremultiplied(true);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Get bitmap=");
            Objects.requireNonNull((l) this.f2633a);
            sb2.append(l.c(x1.h.c(i3, i5, config), config));
            Log.v("LruBitmapPool", sb2.toString());
        }
        f();
        return bitmapB;
    }

    public final synchronized void i(long j3) {
        while (this.f2636e > j3) {
            l lVar = (l) this.f2633a;
            Bitmap bitmapC = lVar.f2644b.c();
            if (bitmapC != null) {
                lVar.a(Integer.valueOf(x1.h.d(bitmapC)), bitmapC);
            }
            if (bitmapC == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    g();
                }
                this.f2636e = 0L;
                return;
            }
            Objects.requireNonNull(this.c);
            long j5 = this.f2636e;
            Objects.requireNonNull((l) this.f2633a);
            this.f2636e = j5 - ((long) x1.h.d(bitmapC));
            this.f2639i++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + ((l) this.f2633a).e(bitmapC));
            }
            f();
            bitmapC.recycle();
        }
    }
}
