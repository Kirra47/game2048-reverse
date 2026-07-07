package v2;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4083b;

    public b(float f5, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f4082a;
            f5 += ((b) cVar).f4083b;
        }
        this.f4082a = cVar;
        this.f4083b = f5;
    }

    @Override // v2.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f4082a.a(rectF) + this.f4083b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4082a.equals(bVar.f4082a) && this.f4083b == bVar.f4083b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4082a, Float.valueOf(this.f4083b)});
    }
}
