package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f1973f;
    public final /* synthetic */ g g;

    public l(g gVar, v vVar) {
        this.g = gVar;
        this.f1973f = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iU0 = this.g.h0().U0() + 1;
        if (iU0 < this.g.f1963f0.getAdapter().a()) {
            this.g.j0(this.f1973f.e(iU0));
        }
    }
}
