package o0;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f3486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3487b;

    public d(float[] fArr) {
        this.f3486a = fArr;
        this.f3487b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f5) {
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        if (f5 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f3486a;
        int iMin = Math.min((int) ((fArr.length - 1) * f5), fArr.length - 2);
        float f6 = this.f3487b;
        float f7 = (f5 - (iMin * f6)) / f6;
        float[] fArr2 = this.f3486a;
        return androidx.activity.result.a.d(fArr2[iMin + 1], fArr2[iMin], f7, fArr2[iMin]);
    }
}
