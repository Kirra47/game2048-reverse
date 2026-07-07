package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f1976f;

    public p(o oVar) {
        this.f1976f = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o oVar = this.f1976f;
        oVar.C0.setEnabled(oVar.f1964r0.f());
        this.f1976f.A0.toggle();
        o oVar2 = this.f1976f;
        oVar2.o0(oVar2.A0);
        this.f1976f.m0();
    }
}
