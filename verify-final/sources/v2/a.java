package v2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4095a;

    public a(float f5) {
        this.f4095a = f5;
    }

    @Override // v2.c
    public float a(RectF rectF) {
        return this.f4095a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f4095a == ((a) obj).f4095a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f4095a)});
    }
}
