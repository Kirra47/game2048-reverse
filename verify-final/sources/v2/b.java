package v2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4097b;

    public b(float f5, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f4096a;
            f5 += ((b) cVar).f4097b;
        }
        this.f4096a = cVar;
        this.f4097b = f5;
    }

    @Override // v2.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f4096a.a(rectF) + this.f4097b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4096a.equals(bVar.f4096a) && this.f4097b == bVar.f4097b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4096a, Float.valueOf(this.f4097b)});
    }
}
