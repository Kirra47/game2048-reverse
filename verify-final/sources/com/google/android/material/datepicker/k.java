package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f1972f;

    public k(g gVar) {
        this.f1972f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g gVar = this.f1972f;
        int i3 = gVar.f1960c0;
        if (i3 == 2) {
            gVar.k0(1);
        } else if (i3 == 1) {
            gVar.k0(2);
        }
    }
}
