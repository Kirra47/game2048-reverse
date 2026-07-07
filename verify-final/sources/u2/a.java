package u2;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f4068i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f4069j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f4070k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4072b;
    public final Paint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4075f;
    public final Path g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint f4076h = new Paint();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4071a = new Paint();

    public a() {
        a(-16777216);
        this.f4076h.setColor(0);
        Paint paint = new Paint(4);
        this.f4072b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint);
    }

    public void a(int i3) {
        this.f4073d = z.a.c(i3, 68);
        this.f4074e = z.a.c(i3, 20);
        this.f4075f = z.a.c(i3, 0);
        this.f4071a.setColor(this.f4073d);
    }
}
