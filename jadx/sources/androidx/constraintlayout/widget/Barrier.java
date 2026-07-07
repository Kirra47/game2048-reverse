package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f661n;
    public q.a o;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.a
    public void f(AttributeSet attributeSet) {
        super.f(attributeSet);
        this.o = new q.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.d.f3817m);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 15) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 14) {
                    this.o.f3575o0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 16) {
                    this.o.f3576p0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f715i = this.o;
        h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 == 6) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000b, code lost:
    
        if (r0 == 6) goto L9;
     */
    @Override // androidx.constraintlayout.widget.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(q.d dVar, boolean z4) {
        int i3;
        int i5 = this.f660m;
        this.f661n = i5;
        if (z4) {
            if (i5 != 5) {
            }
            i3 = 1;
        } else {
            if (i5 != 5) {
            }
            i3 = 0;
        }
        this.f661n = i3;
        if (dVar instanceof q.a) {
            ((q.a) dVar).n0 = this.f661n;
        }
    }

    public int getMargin() {
        return this.o.f3576p0;
    }

    public int getType() {
        return this.f660m;
    }

    public void setAllowsGoneWidget(boolean z4) {
        this.o.f3575o0 = z4;
    }

    public void setDpMargin(int i3) {
        this.o.f3576p0 = (int) ((i3 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i3) {
        this.o.f3576p0 = i3;
    }

    public void setType(int i3) {
        this.f660m = i3;
    }
}
