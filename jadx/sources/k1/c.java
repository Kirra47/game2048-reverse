package k1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c implements d1.t, d1.q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3308f = 1;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3309h;

    public c(Resources resources, d1.t tVar) {
        Objects.requireNonNull(resources, "Argument must not be null");
        this.g = resources;
        this.f3309h = tVar;
    }

    public static d1.t f(Resources resources, d1.t tVar) {
        if (tVar == null) {
            return null;
        }
        return new c(resources, tVar);
    }

    public static c g(Bitmap bitmap, e1.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new c(bitmap, dVar);
    }

    @Override // d1.t
    public void a() {
        switch (this.f3308f) {
            case 0:
                ((e1.d) this.f3309h).e((Bitmap) this.g);
                break;
            default:
                ((d1.t) this.f3309h).a();
                break;
        }
    }

    @Override // d1.q
    public void b() {
        switch (this.f3308f) {
            case 0:
                ((Bitmap) this.g).prepareToDraw();
                break;
            default:
                d1.t tVar = (d1.t) this.f3309h;
                if (tVar instanceof d1.q) {
                    ((d1.q) tVar).b();
                }
                break;
        }
    }

    @Override // d1.t
    public Object c() {
        switch (this.f3308f) {
            case 0:
                return (Bitmap) this.g;
            default:
                return new BitmapDrawable((Resources) this.g, (Bitmap) ((d1.t) this.f3309h).c());
        }
    }

    @Override // d1.t
    public int d() {
        switch (this.f3308f) {
            case 0:
                return x1.h.d((Bitmap) this.g);
            default:
                return ((d1.t) this.f3309h).d();
        }
    }

    @Override // d1.t
    public Class e() {
        switch (this.f3308f) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    public c(Bitmap bitmap, e1.d dVar) {
        Objects.requireNonNull(bitmap, "Bitmap must not be null");
        this.g = bitmap;
        Objects.requireNonNull(dVar, "BitmapPool must not be null");
        this.f3309h = dVar;
    }
}
