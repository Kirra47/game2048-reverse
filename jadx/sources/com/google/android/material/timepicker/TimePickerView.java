package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Chip f2196w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Chip f2197x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final MaterialButtonToggleGroup f2198y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final View.OnClickListener f2199z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView timePickerView = TimePickerView.this;
            int i3 = TimePickerView.A;
            Objects.requireNonNull(timePickerView);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        a aVar = new a();
        this.f2199z = aVar;
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.f2198y = materialButtonToggleGroup;
        materialButtonToggleGroup.f1853i.add(new d(this));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        this.f2196w = chip;
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.f2197x = chip2;
        f fVar = new f(this, new GestureDetector(getContext(), new e(this)));
        chip.setOnTouchListener(fVar);
        chip2.setOnTouchListener(fVar);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(aVar);
        chip2.setOnClickListener(aVar);
    }

    public final void k() {
        if (this.f2198y.getVisibility() == 0) {
            androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
            bVar.b(this);
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            char c = getLayoutDirection() == 0 ? (char) 2 : (char) 1;
            if (bVar.c.containsKey(Integer.valueOf(R.id.material_clock_display))) {
                b.a aVar = bVar.c.get(Integer.valueOf(R.id.material_clock_display));
                switch (c) {
                    case 1:
                        b.C0005b c0005b = aVar.f724d;
                        c0005b.f742i = -1;
                        c0005b.f740h = -1;
                        c0005b.D = -1;
                        c0005b.J = -1;
                        break;
                    case 2:
                        b.C0005b c0005b2 = aVar.f724d;
                        c0005b2.f746k = -1;
                        c0005b2.f744j = -1;
                        c0005b2.E = -1;
                        c0005b2.L = -1;
                        break;
                    case 3:
                        b.C0005b c0005b3 = aVar.f724d;
                        c0005b3.f747m = -1;
                        c0005b3.l = -1;
                        c0005b3.F = -1;
                        c0005b3.K = -1;
                        break;
                    case 4:
                        b.C0005b c0005b4 = aVar.f724d;
                        c0005b4.f748n = -1;
                        c0005b4.o = -1;
                        c0005b4.G = -1;
                        c0005b4.M = -1;
                        break;
                    case 5:
                        aVar.f724d.f749p = -1;
                        break;
                    case 6:
                        b.C0005b c0005b5 = aVar.f724d;
                        c0005b5.f750q = -1;
                        c0005b5.f751r = -1;
                        c0005b5.I = -1;
                        c0005b5.O = -1;
                        break;
                    case 7:
                        b.C0005b c0005b6 = aVar.f724d;
                        c0005b6.f752s = -1;
                        c0005b6.t = -1;
                        c0005b6.H = -1;
                        c0005b6.N = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            bVar.a(this, true);
            setConstraintSet(null);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (view == this && i3 == 0) {
            k();
        }
    }
}
