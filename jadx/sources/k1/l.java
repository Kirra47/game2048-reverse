package k1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class l implements a1.m<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a1.m<Bitmap> f3332b;
    public final boolean c;

    public l(a1.m<Bitmap> mVar, boolean z4) {
        this.f3332b = mVar;
        this.c = z4;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        this.f3332b.a(messageDigest);
    }

    @Override // a1.m
    public d1.t<Drawable> b(Context context, d1.t<Drawable> tVar, int i3, int i5) {
        e1.d dVar = x0.c.b(context).f4227f;
        Drawable drawableC = tVar.c();
        d1.t<Bitmap> tVarA = k.a(dVar, drawableC, i3, i5);
        if (tVarA != null) {
            d1.t<Bitmap> tVarB = this.f3332b.b(context, tVarA, i3, i5);
            if (!tVarB.equals(tVarA)) {
                return c.f(context.getResources(), tVarB);
            }
            tVarB.a();
            return tVar;
        }
        if (!this.c) {
            return tVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawableC + " to a Bitmap");
    }

    @Override // a1.m, a1.h
    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f3332b.equals(((l) obj).f3332b);
        }
        return false;
    }

    @Override // a1.m, a1.h
    public int hashCode() {
        return this.f3332b.hashCode();
    }
}
