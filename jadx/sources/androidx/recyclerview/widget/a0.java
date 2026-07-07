package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 extends RecyclerView.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f1364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView.p f1365b = new a();

    public class a extends RecyclerView.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1366a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void a(RecyclerView recyclerView, int i3) {
            if (i3 == 0 && this.f1366a) {
                this.f1366a = false;
                a0.this.b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void b(RecyclerView recyclerView, int i3, int i5) {
            if (i3 == 0 && i5 == 0) {
                return;
            }
            this.f1366a = true;
        }
    }

    public abstract int[] a(RecyclerView.l lVar, View view);

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b() {
        RecyclerView.l layoutManager;
        View viewD;
        s sVarE;
        RecyclerView recyclerView = this.f1364a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        u uVar = (u) this;
        if (layoutManager.f()) {
            sVarE = uVar.f(layoutManager);
        } else {
            if (!layoutManager.e()) {
                viewD = null;
                if (viewD != null) {
                    return;
                }
                int[] iArrA = a(layoutManager, viewD);
                if (iArrA[0] == 0 && iArrA[1] == 0) {
                    return;
                }
                this.f1364a.g0(iArrA[0], iArrA[1], null, Integer.MIN_VALUE, false);
                return;
            }
            sVarE = uVar.e(layoutManager);
        }
        viewD = uVar.d(layoutManager, sVarE);
        if (viewD != null) {
        }
    }
}
