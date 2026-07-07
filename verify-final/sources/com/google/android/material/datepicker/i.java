package com.google.android.material.datepicker;

import android.view.View;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public class i extends g0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f1969d;

    public i(g gVar) {
        this.f1969d = gVar;
    }

    @Override // g0.a
    public void d(View view, h0.b bVar) {
        g gVar;
        int i3;
        this.f2921a.onInitializeAccessibilityNodeInfo(view, bVar.f3068a);
        if (this.f1969d.f1965h0.getVisibility() == 0) {
            gVar = this.f1969d;
            i3 = R.string.mtrl_picker_toggle_to_year_selection;
        } else {
            gVar = this.f1969d;
            i3 = R.string.mtrl_picker_toggle_to_day_selection;
        }
        bVar.k(gVar.B(i3));
    }
}
