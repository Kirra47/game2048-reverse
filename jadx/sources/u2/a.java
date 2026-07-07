package u2;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f4054i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f4055j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f4056k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4058b;
    public final Paint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4061f;
    public final Path g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint f4062h = new Paint();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4057a = new Paint();

    public a() {
        a(-16777216);
        this.f4062h.setColor(0);
        Paint paint = new Paint(4);
        this.f4058b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint);
    }

    public void a(int i3) {
        this.f4059d = z.a.c(i3, 68);
        this.f4060e = z.a.c(i3, 20);
        this.f4061f = z.a.c(i3, 0);
        this.f4057a.setColor(this.f4059d);
    }
}
