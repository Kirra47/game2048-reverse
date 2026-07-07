package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends RecyclerView.i {
    public boolean g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean a(RecyclerView.z zVar, RecyclerView.z zVar2, RecyclerView.i.c cVar, RecyclerView.i.c cVar2) {
        int i3;
        int i5;
        int i6 = cVar.f1247a;
        int i7 = cVar.f1248b;
        if (zVar2.t()) {
            int i8 = cVar.f1247a;
            i5 = cVar.f1248b;
            i3 = i8;
        } else {
            i3 = cVar2.f1247a;
            i5 = cVar2.f1248b;
        }
        k kVar = (k) this;
        if (zVar == zVar2) {
            return kVar.i(zVar, i6, i7, i3, i5);
        }
        float translationX = zVar.f1310a.getTranslationX();
        float translationY = zVar.f1310a.getTranslationY();
        float alpha = zVar.f1310a.getAlpha();
        kVar.n(zVar);
        zVar.f1310a.setTranslationX(translationX);
        zVar.f1310a.setTranslationY(translationY);
        zVar.f1310a.setAlpha(alpha);
        kVar.n(zVar2);
        zVar2.f1310a.setTranslationX(-((int) ((i3 - i6) - translationX)));
        zVar2.f1310a.setTranslationY(-((int) ((i5 - i7) - translationY)));
        zVar2.f1310a.setAlpha(0.0f);
        kVar.f1407k.add(new k.a(zVar, zVar2, i6, i7, i3, i5));
        return true;
    }

    public abstract boolean i(RecyclerView.z zVar, int i3, int i5, int i6, int i7);
}
