package x1;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f4289a = 1.0d / Math.pow(10.0d, 6.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f4290b = 0;

    public static double a(long j3) {
        return (SystemClock.elapsedRealtimeNanos() - j3) * f4289a;
    }
}
