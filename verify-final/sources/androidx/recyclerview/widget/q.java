package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class q extends s {
    public q(RecyclerView.l lVar) {
        super(lVar, null);
    }

    @Override // androidx.recyclerview.widget.s
    public int b(View view) {
        return this.f1473a.F(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).rightMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public int c(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return this.f1473a.E(view) + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public int d(View view) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        return this.f1473a.D(view) + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public int e(View view) {
        return this.f1473a.C(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.m) view.getLayoutParams())).leftMargin;
    }

    @Override // androidx.recyclerview.widget.s
    public int f() {
        return this.f1473a.f1260n;
    }

    @Override // androidx.recyclerview.widget.s
    public int g() {
        RecyclerView.l lVar = this.f1473a;
        return lVar.f1260n - lVar.O();
    }

    @Override // androidx.recyclerview.widget.s
    public int h() {
        return this.f1473a.O();
    }

    @Override // androidx.recyclerview.widget.s
    public int i() {
        return this.f1473a.l;
    }

    @Override // androidx.recyclerview.widget.s
    public int j() {
        return this.f1473a.f1259m;
    }

    @Override // androidx.recyclerview.widget.s
    public int k() {
        return this.f1473a.N();
    }

    @Override // androidx.recyclerview.widget.s
    public int l() {
        RecyclerView.l lVar = this.f1473a;
        return (lVar.f1260n - lVar.N()) - this.f1473a.O();
    }

    @Override // androidx.recyclerview.widget.s
    public int n(View view) {
        this.f1473a.T(view, true, this.c);
        return this.c.right;
    }

    @Override // androidx.recyclerview.widget.s
    public int o(View view) {
        this.f1473a.T(view, true, this.c);
        return this.c.left;
    }

    @Override // androidx.recyclerview.widget.s
    public void p(int i3) {
        this.f1473a.X(i3);
    }
}
