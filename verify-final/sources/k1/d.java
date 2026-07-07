package k1;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements a1.m<Bitmap> {
    @Override // a1.m
    public final d1.t<Bitmap> b(Context context, d1.t<Bitmap> tVar, int i3, int i5) {
        if (!x1.h.i(i3, i5)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i3 + " or height: " + i5 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        e1.d dVar = x0.c.b(context).f4241f;
        Bitmap bitmapC = tVar.c();
        if (i3 == Integer.MIN_VALUE) {
            i3 = bitmapC.getWidth();
        }
        if (i5 == Integer.MIN_VALUE) {
            i5 = bitmapC.getHeight();
        }
        Bitmap bitmapC2 = c(dVar, bitmapC, i3, i5);
        return bitmapC.equals(bitmapC2) ? tVar : c.g(bitmapC2, dVar);
    }

    public abstract Bitmap c(e1.d dVar, Bitmap bitmap, int i3, int i5);
}
