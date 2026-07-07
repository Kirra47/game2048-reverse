package d;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static t f2372d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2374b;
    public int c;

    public void a(long j3, double d5, double d6) {
        double d7 = (0.01720197f * ((j3 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(d7) * 0.03341960161924362d) + d7 + 1.796593063d + 3.141592653589793d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d7) * 0.0053d) + ((double) (Math.round(((double) (r3 - 9.0E-4f)) - r9) + 9.0E-4f)) + ((-d6) / 360.0d);
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d8 = 0.01745329238474369d * d5;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d8))) / (Math.cos(dAsin) * Math.cos(d8));
        if (dSin3 >= 1.0d) {
            this.c = 1;
        } else {
            if (dSin3 > -1.0d) {
                double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
                this.f2373a = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
                long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
                this.f2374b = jRound;
                if (jRound >= j3 || this.f2373a <= j3) {
                    this.c = 1;
                    return;
                } else {
                    this.c = 0;
                    return;
                }
            }
            this.c = 0;
        }
        this.f2373a = -1L;
        this.f2374b = -1L;
    }
}
