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
                ((o1.c) this.f3412f).stop();
                o1.c cVar = (o1.c) this.f3412f;
                cVar.f3484i = true;
                o1.e eVar = cVar.f3482f.f3489a;
                eVar.c.clear();
                Bitmap bitmap = eVar.l;
                if (bitmap != null) {
                    eVar.f3494e.e(bitmap);
                    eVar.l = null;
                }
                eVar.f3495f = false;
                e.a aVar = eVar.f3497i;
                if (aVar != null) {
                    eVar.f3493d.l(aVar);
                    eVar.f3497i = null;
                }
                e.a aVar2 = eVar.f3499k;
                if (aVar2 != null) {
                    eVar.f3493d.l(aVar2);
                    eVar.f3499k = null;
                }
                e.a aVar3 = eVar.f3501n;
                if (aVar3 != null) {
                    eVar.f3493d.l(aVar3);
                    eVar.f3501n = null;
                }
                eVar.f3491a.clear();
                eVar.f3498j = true;
                break;
        }
    }

    @Override // m1.b, d1.q
    public void b() {
        switch (this.g) {
            case 1:
                ((o1.c) this.f3412f).b().prepareToDraw();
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
                return Math.max(1, this.f3412f.getIntrinsicHeight() * this.f3412f.getIntrinsicWidth() * 4);
            default:
                o1.e eVar = ((o1.c) this.f3412f).f3482f.f3489a;
                return h.c(eVar.a().getWidth(), eVar.a().getHeight(), eVar.a().getConfig()) + eVar.f3491a.b();
        }
    }

    @Override // d1.t
    public Class e() {
        switch (this.g) {
            case 0:
                return this.f3412f.getClass();
            default:
                return o1.c.class;
        }
    }
}
