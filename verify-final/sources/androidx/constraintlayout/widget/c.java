package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f779f;

    public static class a extends ConstraintLayout.a {

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public float f780m0;
        public boolean n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public float f781o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public float f782p0;
        public float q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public float f783r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public float f784s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public float f785t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public float f786u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public float f787v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public float f788w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public float f789x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public float f790y0;

        public a(int i3, int i5) {
            super(i3, i5);
            this.f780m0 = 1.0f;
            this.n0 = false;
            this.f781o0 = 0.0f;
            this.f782p0 = 0.0f;
            this.q0 = 0.0f;
            this.f783r0 = 0.0f;
            this.f784s0 = 1.0f;
            this.f785t0 = 1.0f;
            this.f786u0 = 0.0f;
            this.f787v0 = 0.0f;
            this.f788w0 = 0.0f;
            this.f789x0 = 0.0f;
            this.f790y0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f780m0 = 1.0f;
            this.n0 = false;
            this.f781o0 = 0.0f;
            this.f782p0 = 0.0f;
            this.q0 = 0.0f;
            this.f783r0 = 0.0f;
            this.f784s0 = 1.0f;
            this.f785t0 = 1.0f;
            this.f786u0 = 0.0f;
            this.f787v0 = 0.0f;
            this.f788w0 = 0.0f;
            this.f789x0 = 0.0f;
            this.f790y0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3832n);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 15) {
                    this.f780m0 = typedArrayObtainStyledAttributes.getFloat(index, this.f780m0);
                } else if (index == 28) {
                    this.f781o0 = typedArrayObtainStyledAttributes.getFloat(index, this.f781o0);
                    this.n0 = true;
                } else if (index == 23) {
                    this.q0 = typedArrayObtainStyledAttributes.getFloat(index, this.q0);
                } else if (index == 24) {
                    this.f783r0 = typedArrayObtainStyledAttributes.getFloat(index, this.f783r0);
                } else if (index == 22) {
                    this.f782p0 = typedArrayObtainStyledAttributes.getFloat(index, this.f782p0);
                } else if (index == 20) {
                    this.f784s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f784s0);
                } else if (index == 21) {
                    this.f785t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f785t0);
                } else if (index == 16) {
                    this.f786u0 = typedArrayObtainStyledAttributes.getFloat(index, this.f786u0);
                } else if (index == 17) {
                    this.f787v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f787v0);
                } else if (index == 18) {
                    this.f788w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f788w0);
                } else if (index == 19) {
                    this.f789x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f789x0);
                } else if (index == 27) {
                    this.f790y0 = typedArrayObtainStyledAttributes.getFloat(index, this.f790y0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.a(layoutParams);
    }

    public b getConstraintSet() {
        if (this.f779f == null) {
            this.f779f = new b();
        }
        b bVar = this.f779f;
        Objects.requireNonNull(bVar);
        int childCount = getChildCount();
        bVar.c.clear();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            a aVar = (a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f721b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!bVar.c.containsKey(Integer.valueOf(id))) {
                bVar.c.put(Integer.valueOf(id), new b.a());
            }
            b.a aVar2 = bVar.c.get(Integer.valueOf(id));
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar3 = (androidx.constraintlayout.widget.a) childAt;
                aVar2.c(id, aVar);
                if (aVar3 instanceof Barrier) {
                    b.C0005b c0005b = aVar2.f724d;
                    c0005b.f734d0 = 1;
                    Barrier barrier = (Barrier) aVar3;
                    c0005b.f731b0 = barrier.getType();
                    aVar2.f724d.f736e0 = barrier.getReferencedIds();
                    aVar2.f724d.f732c0 = barrier.getMargin();
                }
            }
            aVar2.c(id, aVar);
        }
        return this.f779f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
    }
}
