package f1;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2845b;
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2846d;

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f2847e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ActivityManager f2849b;
        public c c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2850d;

        static {
            f2847e = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f2850d = f2847e;
            this.f2848a = context;
            this.f2849b = (ActivityManager) context.getSystemService("activity");
            this.c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !this.f2849b.isLowRamDevice()) {
                return;
            }
            this.f2850d = 0.0f;
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DisplayMetrics f2851a;

        public b(DisplayMetrics displayMetrics) {
            this.f2851a = displayMetrics;
        }
    }

    public interface c {
    }

    public j(a aVar) {
        this.c = aVar.f2848a;
        int i3 = aVar.f2849b.isLowRamDevice() ? 2097152 : 4194304;
        this.f2846d = i3;
        int iRound = Math.round(r1.getMemoryClass() * 1024 * 1024 * (aVar.f2849b.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = ((b) aVar.c).f2851a;
        float f5 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        int iRound2 = Math.round(aVar.f2850d * f5);
        int iRound3 = Math.round(f5 * 2.0f);
        int i5 = iRound - i3;
        int i6 = iRound3 + iRound2;
        if (i6 <= i5) {
            this.f2845b = iRound3;
            this.f2844a = iRound2;
        } else {
            float f6 = i5 / (aVar.f2850d + 2.0f);
            this.f2845b = Math.round(2.0f * f6);
            this.f2844a = Math.round(f6 * aVar.f2850d);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sbL = androidx.activity.result.a.l("Calculation complete, Calculated memory cache size: ");
            sbL.append(a(this.f2845b));
            sbL.append(", pool size: ");
            sbL.append(a(this.f2844a));
            sbL.append(", byte array size: ");
            sbL.append(a(i3));
            sbL.append(", memory class limited? ");
            sbL.append(i6 > iRound);
            sbL.append(", max size: ");
            sbL.append(a(iRound));
            sbL.append(", memoryClass: ");
            sbL.append(aVar.f2849b.getMemoryClass());
            sbL.append(", isLowMemoryDevice: ");
            sbL.append(aVar.f2849b.isLowRamDevice());
            Log.d("MemorySizeCalculator", sbL.toString());
        }
    }

    public final String a(int i3) {
        return Formatter.formatFileSize(this.c, i3);
    }
}
