package m1;

import a1.j;
import a1.k;
import android.graphics.drawable.Drawable;
import d1.t;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3414a;

    public /* synthetic */ e(int i3) {
        this.f3414a = i3;
    }

    @Override // a1.k
    public t a(Object obj, int i3, int i5, j jVar) {
        switch (this.f3414a) {
            case 0:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new c(drawable, 0);
                }
                return null;
            default:
                return new n1.a((File) obj);
        }
    }

    @Override // a1.k
    public /* bridge */ /* synthetic */ boolean b(Object obj, j jVar) {
        switch (this.f3414a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }
}
