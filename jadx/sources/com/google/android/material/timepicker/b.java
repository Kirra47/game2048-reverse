package com.google.android.material.timepicker;

import android.os.Build;
import android.view.View;
import android.widget.TextView;
import com.magicalstory.game2048.R;
import h0.b;

/* JADX INFO: loaded from: classes.dex */
public class b extends g0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f2202d;

    public b(ClockFaceView clockFaceView) {
        this.f2202d = clockFaceView;
    }

    @Override // g0.a
    public void d(View view, h0.b bVar) {
        this.f2907a.onInitializeAccessibilityNodeInfo(view, bVar.f3054a);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            TextView textView = this.f2202d.C.get(iIntValue - 1);
            if (Build.VERSION.SDK_INT >= 22) {
                bVar.f3054a.setTraversalAfter(textView);
            }
        }
        bVar.j(b.c.a(0, 1, iIntValue, 1, false, view.isSelected()));
    }
}
