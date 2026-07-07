package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes.dex */
public class j extends RecyclerView.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f1956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f1957b;
    public final /* synthetic */ g c;

    public j(g gVar, v vVar, MaterialButton materialButton) {
        this.c = gVar;
        this.f1956a = vVar;
        this.f1957b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a(RecyclerView recyclerView, int i3) {
        if (i3 == 0) {
            recyclerView.announceForAccessibility(this.f1957b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b(RecyclerView recyclerView, int i3, int i5) {
        LinearLayoutManager linearLayoutManagerH0 = this.c.h0();
        int iU0 = i3 < 0 ? linearLayoutManagerH0.U0() : linearLayoutManagerH0.W0();
        this.c.f1945b0 = this.f1956a.e(iU0);
        MaterialButton materialButton = this.f1957b;
        v vVar = this.f1956a;
        materialButton.setText(vVar.f1990d.f1917f.o(iU0).n(vVar.c));
    }
}
