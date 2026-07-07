package u1;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<Z> extends g<ImageView, Z> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Animatable f4047d;

    public c(ImageView imageView) {
        super(imageView);
    }

    @Override // u1.f
    public void a(Z z4, v1.b<? super Z> bVar) {
        l(z4);
    }

    @Override // u1.a, u1.f
    public void d(Drawable drawable) {
        l(null);
        ((ImageView) this.f4049b).setImageDrawable(drawable);
    }

    @Override // u1.a, u1.f
    public void e(Drawable drawable) {
        l(null);
        ((ImageView) this.f4049b).setImageDrawable(drawable);
    }

    @Override // u1.a, q1.g
    public void f() {
        Animatable animatable = this.f4047d;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // u1.a, u1.f
    public void i(Drawable drawable) {
        this.c.a();
        Animatable animatable = this.f4047d;
        if (animatable != null) {
            animatable.stop();
        }
        l(null);
        ((ImageView) this.f4049b).setImageDrawable(drawable);
    }

    @Override // u1.a, q1.g
    public void j() {
        Animatable animatable = this.f4047d;
        if (animatable != null) {
            animatable.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(Z z4) {
        b bVar = (b) this;
        switch (bVar.f4046e) {
            case 0:
                ((ImageView) bVar.f4049b).setImageBitmap((Bitmap) z4);
                break;
            default:
                ((ImageView) bVar.f4049b).setImageDrawable((Drawable) z4);
                break;
        }
        if (!(z4 instanceof Animatable)) {
            this.f4047d = null;
            return;
        }
        Animatable animatable = (Animatable) z4;
        this.f4047d = animatable;
        animatable.start();
    }
}
