package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1947f;
    public final /* synthetic */ c0 g;

    public b0(c0 c0Var, int i3) {
        this.g = c0Var;
        this.f1947f = i3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        s sVarK = s.k(this.f1947f, this.g.c.f1959b0.g);
        a aVar = this.g.c.f1958a0;
        if (sVarK.compareTo(aVar.f1931f) < 0) {
            sVarK = aVar.f1931f;
        } else if (sVarK.compareTo(aVar.g) > 0) {
            sVarK = aVar.g;
        }
        this.g.c.j0(sVarK);
        this.g.c.k0(1);
    }
}
