package com.google.android.material.timepicker;

import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d implements MaterialButtonToggleGroup.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TimePickerView f2207a;

    public d(TimePickerView timePickerView) {
        this.f2207a = timePickerView;
    }

    @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
    public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i3, boolean z4) {
        TimePickerView timePickerView = this.f2207a;
        int i5 = TimePickerView.A;
        Objects.requireNonNull(timePickerView);
    }
}
