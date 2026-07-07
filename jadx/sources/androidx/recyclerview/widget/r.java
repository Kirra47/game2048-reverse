package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class r extends s {
    public r(RecyclerView.l lVar) {
        super(lVar, null);
    }

    @Override // androidx.recyclerview.widget.s
    public int b(View view) {
        return this.f1473a.A(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public int c(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return this.f1473a.D(view) + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public int d(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return this.f1473a.E(view) + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public int e(View view) {
        return this.f1473a.G(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).topMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public int f() {
        return this.f1473a.o;
    }

    @Override // androidx.recyclerview.widget.s
    public int g() {
        RecyclerView.l lVar = this.f1473a;
        return lVar.o - lVar.M();
    }

    @Override // androidx.recyclerview.widget.s
    public int h() {
        return this.f1473a.M();
    }

    @Override // androidx.recyclerview.widget.s
    public int i() {
        return this.f1473a.f1259m;
    }

    @Override // androidx.recyclerview.widget.s
    public int j() {
        return this.f1473a.l;
    }

    @Override // androidx.recyclerview.widget.s
    public int k() {
        return this.f1473a.P();
    }

    @Override // androidx.recyclerview.widget.s
    public int l() {
        RecyclerView.l lVar = this.f1473a;
        return (lVar.o - lVar.P()) - this.f1473a.M();
    }

    @Override // androidx.recyclerview.widget.s
    public int n(View view) {
        this.f1473a.T(view, true, this.c);
        return this.c.bottom;
    }

    @Override // androidx.recyclerview.widget.s
    public int o(View view) {
        this.f1473a.T(view, true, this.c);
        return this.c.top;
    }

    @Override // androidx.recyclerview.widget.s
    public void p(int i3) {
        this.f1473a.Y(i3);
    }
}
