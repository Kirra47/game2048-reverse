package m1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import o1.e;
import x1.h;

/* JADX INFO: loaded from: classes.dex */
public class c extends b {
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Drawable drawable, int i3) {
        super(drawable);
        this.g = i3;
    }

    @Override // d1.t
    public void a() {
        switch (this.g) {
            case 0:
                break;
            default:
                ((o1.c) this.f3426f).stop();
                o1.c cVar = (o1.c) this.f3426f;
                cVar.f3498i = true;
                o1.e eVar = cVar.f3496f.f3503a;
                eVar.c.clear();
                Bitmap bitmap = eVar.l;
                if (bitmap != null) {
                    eVar.f3508e.e(bitmap);
                    eVar.l = null;
                }
                eVar.f3509f = false;
                e.a aVar = eVar.f3511i;
                if (aVar != null) {
                    eVar.f3507d.l(aVar);
                    eVar.f3511i = null;
                }
                e.a aVar2 = eVar.f3513k;
                if (aVar2 != null) {
                    eVar.f3507d.l(aVar2);
                    eVar.f3513k = null;
                }
                e.a aVar3 = eVar.f3515n;
                if (aVar3 != null) {
                    eVar.f3507d.l(aVar3);
                    eVar.f3515n = null;
                }
                eVar.f3505a.clear();
                eVar.f3512j = true;
                break;
        }
    }

    @Override // m1.b, d1.q
    public void b() {
        switch (this.g) {
            case 1:
                ((o1.c) this.f3426f).b().prepareToDraw();
                break;
            default:
                super.b();
                break;
        }
    }

    @Override // d1.t
    public int d() {
        switch (this.g) {
            case 0:
                return Math.max(1, this.f3426f.getIntrinsicHeight() * this.f3426f.getIntrinsicWidth() * 4);
            default:
                o1.e eVar = ((o1.c) this.f3426f).f3496f.f3503a;
                return h.c(eVar.a().getWidth(), eVar.a().getHeight(), eVar.a().getConfig()) + eVar.f3505a.b();
        }
    }

    @Override // d1.t
    public Class e() {
        switch (this.g) {
            case 0:
                return this.f3426f.getClass();
            default:
                return o1.c.class;
        }
    }
}
