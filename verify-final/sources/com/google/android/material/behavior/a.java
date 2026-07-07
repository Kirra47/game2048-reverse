package com.google.android.material.behavior;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.h;
import g0.o;
import g0.q;
import h0.d;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f1810a;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f1810a = swipeDismissBehavior;
    }

    @Override // h0.d
    public boolean a(View view, d.a aVar) {
        boolean z4 = false;
        if (!this.f1810a.s(view)) {
            return false;
        }
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        boolean z5 = view.getLayoutDirection() == 1;
        int i3 = this.f1810a.f1802d;
        if ((i3 == 0 && z5) || (i3 == 1 && !z5)) {
            z4 = true;
        }
        int width = view.getWidth();
        if (z4) {
            width = -width;
        }
        o.m(view, width);
        view.setAlpha(0.0f);
        SwipeDismissBehavior.b bVar = this.f1810a.f1801b;
        if (bVar != null) {
            ((h) bVar).a(view);
        }
        return true;
    }
}
