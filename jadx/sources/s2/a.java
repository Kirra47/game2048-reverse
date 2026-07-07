package s2;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.activity.result.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Typeface f3844f;
    public final InterfaceC0080a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3845h;

    /* JADX INFO: renamed from: s2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0080a {
    }

    public a(InterfaceC0080a interfaceC0080a, Typeface typeface) {
        this.f3844f = typeface;
        this.g = interfaceC0080a;
    }

    @Override // androidx.activity.result.d
    public void o(int i3) {
        t(this.f3844f);
    }

    @Override // androidx.activity.result.d
    public void p(Typeface typeface, boolean z4) {
        t(typeface);
    }

    public final void t(Typeface typeface) {
        if (this.f3845h) {
            return;
        }
        q2.c cVar = ((q2.b) this.g).f3682a;
        a aVar = cVar.v;
        boolean z4 = true;
        if (aVar != null) {
            aVar.f3845h = true;
        }
        if (cVar.f3697s != typeface) {
            cVar.f3697s = typeface;
        } else {
            z4 = false;
        }
        if (z4) {
            cVar.k();
        }
    }
}
