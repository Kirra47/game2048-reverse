package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f2215f;

    public a(ClockFaceView clockFaceView) {
        this.f2215f = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (!this.f2215f.isShown()) {
            return true;
        }
        this.f2215f.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = this.f2215f.getHeight() / 2;
        ClockFaceView clockFaceView = this.f2215f;
        int i3 = (height - clockFaceView.f2197z.f2202k) - clockFaceView.G;
        if (i3 != clockFaceView.f2218x) {
            clockFaceView.f2218x = i3;
            clockFaceView.k();
            ClockHandView clockHandView = clockFaceView.f2197z;
            clockHandView.f2208s = clockFaceView.f2218x;
            clockHandView.invalidate();
        }
        return true;
    }
}
