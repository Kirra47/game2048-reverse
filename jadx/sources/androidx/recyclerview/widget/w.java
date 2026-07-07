package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;

/* JADX INFO: loaded from: classes.dex */
public class w implements a.InterfaceC0009a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1478a;

    public w(RecyclerView recyclerView) {
        this.f1478a = recyclerView;
    }

    public void a(a.b bVar) {
        int i3 = bVar.f1361a;
        if (i3 == 1) {
            RecyclerView recyclerView = this.f1478a;
            recyclerView.f1222q.e0(recyclerView, bVar.f1362b, bVar.f1363d);
            return;
        }
        if (i3 == 2) {
            RecyclerView recyclerView2 = this.f1478a;
            recyclerView2.f1222q.h0(recyclerView2, bVar.f1362b, bVar.f1363d);
        } else if (i3 == 4) {
            RecyclerView recyclerView3 = this.f1478a;
            recyclerView3.f1222q.i0(recyclerView3, bVar.f1362b, bVar.f1363d, bVar.c);
        } else {
            if (i3 != 8) {
                return;
            }
            RecyclerView recyclerView4 = this.f1478a;
            recyclerView4.f1222q.g0(recyclerView4, bVar.f1362b, bVar.f1363d, 1);
        }
    }

    public RecyclerView.z b(int i3) {
        RecyclerView recyclerView = this.f1478a;
        int iH = recyclerView.f1211j.h();
        int i5 = 0;
        RecyclerView.z zVar = null;
        while (true) {
            if (i5 >= iH) {
                break;
            }
            RecyclerView.z zVarK = RecyclerView.K(recyclerView.f1211j.g(i5));
            if (zVarK != null && !zVarK.l() && zVarK.c == i3) {
                if (!recyclerView.f1211j.k(zVarK.f1310a)) {
                    zVar = zVarK;
                    break;
                }
                zVar = zVarK;
            }
            i5++;
        }
        if (zVar == null || this.f1478a.f1211j.k(zVar.f1310a)) {
            return null;
        }
        return zVar;
    }

    public void c(int i3, int i5, Object obj) {
        int i6;
        int i7;
        RecyclerView recyclerView = this.f1478a;
        int iH = recyclerView.f1211j.h();
        int i8 = i5 + i3;
        for (int i9 = 0; i9 < iH; i9++) {
            View viewG = recyclerView.f1211j.g(i9);
            RecyclerView.z zVarK = RecyclerView.K(viewG);
            if (zVarK != null && !zVarK.t() && (i7 = zVarK.c) >= i3 && i7 < i8) {
                zVarK.b(2);
                zVarK.a(obj);
                ((RecyclerView.m) viewG.getLayoutParams()).c = true;
            }
        }
        RecyclerView.r rVar = recyclerView.g;
        int size = rVar.c.size();
        while (true) {
            size--;
            if (size < 0) {
                this.f1478a.f1217m0 = true;
                return;
            }
            RecyclerView.z zVar = rVar.c.get(size);
            if (zVar != null && (i6 = zVar.c) >= i3 && i6 < i8) {
                zVar.b(2);
                rVar.f(size);
            }
        }
    }

    public void d(int i3, int i5) {
        RecyclerView recyclerView = this.f1478a;
        int iH = recyclerView.f1211j.h();
        for (int i6 = 0; i6 < iH; i6++) {
            RecyclerView.z zVarK = RecyclerView.K(recyclerView.f1211j.g(i6));
            if (zVarK != null && !zVarK.t() && zVarK.c >= i3) {
                zVarK.p(i5, false);
                recyclerView.f1210i0.f1297f = true;
            }
        }
        RecyclerView.r rVar = recyclerView.g;
        int size = rVar.c.size();
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView.z zVar = rVar.c.get(i7);
            if (zVar != null && zVar.c >= i3) {
                zVar.p(i5, true);
            }
        }
        recyclerView.requestLayout();
        this.f1478a.f1215l0 = true;
    }

    public void e(int i3, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        RecyclerView recyclerView = this.f1478a;
        int iH = recyclerView.f1211j.h();
        int i13 = -1;
        if (i3 < i5) {
            i7 = i3;
            i6 = i5;
            i8 = -1;
        } else {
            i6 = i3;
            i7 = i5;
            i8 = 1;
        }
        for (int i14 = 0; i14 < iH; i14++) {
            RecyclerView.z zVarK = RecyclerView.K(recyclerView.f1211j.g(i14));
            if (zVarK != null && (i12 = zVarK.c) >= i7 && i12 <= i6) {
                if (i12 == i3) {
                    zVarK.p(i5 - i3, false);
                } else {
                    zVarK.p(i8, false);
                }
                recyclerView.f1210i0.f1297f = true;
            }
        }
        RecyclerView.r rVar = recyclerView.g;
        if (i3 < i5) {
            i10 = i3;
            i9 = i5;
        } else {
            i9 = i3;
            i10 = i5;
            i13 = 1;
        }
        int size = rVar.c.size();
        for (int i15 = 0; i15 < size; i15++) {
            RecyclerView.z zVar = rVar.c.get(i15);
            if (zVar != null && (i11 = zVar.c) >= i10 && i11 <= i9) {
                if (i11 == i3) {
                    zVar.p(i5 - i3, false);
                } else {
                    zVar.p(i13, false);
                }
            }
        }
        recyclerView.requestLayout();
        this.f1478a.f1215l0 = true;
    }
}
