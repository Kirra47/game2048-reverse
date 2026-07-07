package m1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d1.q;
import d1.t;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends Drawable> implements t<T>, q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T f3412f;

    public b(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f3412f = t;
    }

    @Override // d1.q
    public void b() {
        Bitmap bitmapB;
        T t = this.f3412f;
        if (t instanceof BitmapDrawable) {
            bitmapB = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof o1.c)) {
            return;
        } else {
            bitmapB = ((o1.c) t).b();
        }
        bitmapB.prepareToDraw();
    }

    @Override // d1.t
    public Object c() {
        Drawable.ConstantState constantState = this.f3412f.getConstantState();
        return constantState == null ? this.f3412f : constantState.newDrawable();
    }
}
