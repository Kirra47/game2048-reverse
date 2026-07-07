package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.Objects;
import java.util.WeakHashMap;
import v2.g;
import v2.i;

/* JADX INFO: loaded from: classes.dex */
public class c extends ConstraintLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Runnable f2203w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2204x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public v2.f f2205y;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.k();
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        v2.f fVar = new v2.f();
        this.f2205y = fVar;
        g gVar = new g(0.5f);
        i iVar = fVar.f4100f.f4117a;
        Objects.requireNonNull(iVar);
        i.b bVar = new i.b(iVar);
        bVar.f4146e = gVar;
        bVar.f4147f = gVar;
        bVar.g = gVar;
        bVar.f4148h = gVar;
        fVar.f4100f.f4117a = bVar.a();
        fVar.invalidateSelf();
        this.f2205y.p(ColorStateList.valueOf(-1));
        v2.f fVar2 = this.f2205y;
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        setBackground(fVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.X, i3, 0);
        this.f2204x = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f2203w = new a();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f2203w);
            handler.post(this.f2203w);
        }
    }

    public void k() {
        int childCount = getChildCount();
        int i3 = 1;
        for (int i5 = 0; i5 < childCount; i5++) {
            if ("skip".equals(getChildAt(i5).getTag())) {
                i3++;
            }
        }
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.b(this);
        float f5 = 0.0f;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i7 = this.f2204x;
                if (!bVar.c.containsKey(Integer.valueOf(id))) {
                    bVar.c.put(Integer.valueOf(id), new b.a());
                }
                b.C0005b c0005b = bVar.c.get(Integer.valueOf(id)).f724d;
                c0005b.f755x = R.id.circle_center;
                c0005b.f756y = i7;
                c0005b.f757z = f5;
                f5 = (360.0f / (childCount - i3)) + f5;
            }
        }
        bVar.a(this, true);
        setConstraintSet(null);
        requestLayout();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        k();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f2203w);
            handler.post(this.f2203w);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.f2205y.p(ColorStateList.valueOf(i3));
    }
}
