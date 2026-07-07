package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f1974f;
    public final /* synthetic */ g g;

    public m(g gVar, v vVar) {
        this.g = gVar;
        this.f1974f = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iW0 = this.g.h0().W0() - 1;
        if (iW0 >= 0) {
            this.g.j0(this.f1974f.e(iW0));
        }
    }
}
