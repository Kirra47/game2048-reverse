package v2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4133a;

    public g(float f5) {
        this.f4133a = f5;
    }

    @Override // v2.c
    public float a(RectF rectF) {
        return rectF.height() * this.f4133a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f4133a == ((g) obj).f4133a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f4133a)});
    }
}
