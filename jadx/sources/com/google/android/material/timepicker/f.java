package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* JADX INFO: loaded from: classes.dex */
public class f implements View.OnTouchListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GestureDetector f2209f;

    public f(TimePickerView timePickerView, GestureDetector gestureDetector) {
        this.f2209f = gestureDetector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (((Checkable) view).isChecked()) {
            return this.f2209f.onTouchEvent(motionEvent);
        }
        return false;
    }
}
