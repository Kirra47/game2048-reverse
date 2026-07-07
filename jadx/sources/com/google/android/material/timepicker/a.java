package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f2201f;

    public a(ClockFaceView clockFaceView) {
        this.f2201f = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        if (!this.f2201f.isShown()) {
            return true;
        }
        this.f2201f.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = this.f2201f.getHeight() / 2;
        ClockFaceView clockFaceView = this.f2201f;
        int i3 = (height - clockFaceView.f2183z.f2188k) - clockFaceView.G;
        if (i3 != clockFaceView.f2204x) {
            clockFaceView.f2204x = i3;
            clockFaceView.k();
            ClockHandView clockHandView = clockFaceView.f2183z;
            clockHandView.f2194s = clockFaceView.f2204x;
            clockHandView.invalidate();
        }
        return true;
    }
}
