package o1;

import a1.m;
import android.content.Context;
import android.graphics.Bitmap;
import d1.t;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d implements m<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m<Bitmap> f3504b;

    public d(m<Bitmap> mVar) {
        Objects.requireNonNull(mVar, "Argument must not be null");
        this.f3504b = mVar;
    }

    @Override // a1.h
    public void a(MessageDigest messageDigest) {
        this.f3504b.a(messageDigest);
    }

    @Override // a1.m
    public t<c> b(Context context, t<c> tVar, int i3, int i5) {
        c cVarC = tVar.c();
        t<Bitmap> cVar = new k1.c(cVarC.b(), x0.c.b(context).f4241f);
        t<Bitmap> tVarB = this.f3504b.b(context, cVar, i3, i5);
        if (!cVar.equals(tVarB)) {
            cVar.a();
        }
        Bitmap bitmapC = tVarB.c();
        cVarC.f3496f.f3503a.d(this.f3504b, bitmapC);
        return tVar;
    }

    @Override // a1.m, a1.h
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f3504b.equals(((d) obj).f3504b);
        }
        return false;
    }

    @Override // a1.m, a1.h
    public int hashCode() {
        return this.f3504b.hashCode();
    }
}
