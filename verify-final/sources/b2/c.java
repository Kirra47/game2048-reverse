package b2;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.o;
import g0.q;
import g0.t;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends d<View> {
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1559f;

    public c() {
        this.c = new Rect();
        this.f1557d = new Rect();
        this.f1558e = 0;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.f1557d = new Rect();
        this.f1558e = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean i(CoordinatorLayout coordinatorLayout, View view, int i3, int i5, int i6, int i7) {
        View viewV;
        t lastWindowInsets;
        int i8 = view.getLayoutParams().height;
        if ((i8 != -1 && i8 != -2) || (viewV = v(coordinatorLayout.d(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (size > 0) {
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            if (viewV.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.s(view, i3, i5, View.MeasureSpec.makeMeasureSpec((y(viewV) + size) - viewV.getMeasuredHeight(), i8 == -1 ? 1073741824 : Integer.MIN_VALUE), i7);
        return true;
    }

    @Override // b2.d
    public void t(CoordinatorLayout coordinatorLayout, View view, int i3) {
        int bottom;
        View viewV = v(coordinatorLayout.d(view));
        if (viewV != null) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
            Rect rect = this.c;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, viewV.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((viewV.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
            t lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null) {
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rect.left = lastWindowInsets.b() + rect.left;
                    rect.right -= lastWindowInsets.c();
                }
            }
            Rect rect2 = this.f1557d;
            int i5 = fVar.c;
            Gravity.apply(i5 == 0 ? 8388659 : i5, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i3);
            int iW = w(viewV);
            view.layout(rect2.left, rect2.top - iW, rect2.right, rect2.bottom - iW);
            bottom = rect2.top - viewV.getBottom();
        } else {
            coordinatorLayout.r(view, i3);
            bottom = 0;
        }
        this.f1558e = bottom;
    }

    public abstract View v(List<View> list);

    public final int w(View view) {
        if (this.f1559f == 0) {
            return 0;
        }
        float fX = x(view);
        int i3 = this.f1559f;
        return s.d.C((int) (fX * i3), 0, i3);
    }

    public float x(View view) {
        return 1.0f;
    }

    public int y(View view) {
        return view.getMeasuredHeight();
    }
}
