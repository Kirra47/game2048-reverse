package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.magicalstory.game2048.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<View> f1091f;
    public ArrayList<View> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f1092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1093i;

    public u(Context context, AttributeSet attributeSet, a0 a0Var) {
        View view;
        super(context, attributeSet);
        this.f1093i = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3828i);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        m mVarH = a0Var.H(id);
        if (classAttribute != null && mVarH == null) {
            if (id <= 0) {
                throw new IllegalStateException(androidx.activity.result.a.j("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? androidx.activity.result.a.i(" with tag ", string) : ""));
            }
            m mVarA = a0Var.K().a(context.getClassLoader(), classAttribute);
            mVarA.M(context, attributeSet, null);
            a aVar = new a(a0Var);
            aVar.o = true;
            mVarA.I = this;
            aVar.e(getId(), mVarA, string, 1);
            if (aVar.g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            aVar.f858p.D(aVar, true);
        }
        for (g0 g0Var : (ArrayList) a0Var.c.i()) {
            m mVar = g0Var.c;
            if (mVar.B == getId() && (view = mVar.J) != null && view.getParent() == null) {
                mVar.I = this;
                g0Var.b();
            }
        }
    }

    public final void a(View view) {
        ArrayList<View> arrayList = this.g;
        if (arrayList == null || !arrayList.contains(view)) {
            return;
        }
        if (this.f1091f == null) {
            this.f1091f = new ArrayList<>();
        }
        this.f1091f.add(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof m ? (m) tag : null) != null) {
            super.addView(view, i3, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z4) {
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof m ? (m) tag : null) != null) {
            return super.addViewInLayout(view, i3, layoutParams, z4);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        g0.t tVarJ = g0.t.j(windowInsets, null);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f1092h;
        g0.t tVarI = onApplyWindowInsetsListener != null ? g0.t.i(onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets)) : g0.o.o(this, tVarJ);
        if (!tVarI.f()) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                g0.o.e(getChildAt(i3), tVarI);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f1093i && this.f1091f != null) {
            for (int i3 = 0; i3 < this.f1091f.size(); i3++) {
                super.drawChild(canvas, this.f1091f.get(i3), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j3) {
        ArrayList<View> arrayList;
        if (!this.f1093i || (arrayList = this.f1091f) == null || arrayList.size() <= 0 || !this.f1091f.contains(view)) {
            return super.drawChild(canvas, view, j3);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        ArrayList<View> arrayList = this.g;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList<View> arrayList2 = this.f1091f;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.f1093i = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            a(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z4) {
        if (z4) {
            a(view);
        }
        super.removeDetachedView(view, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i3) {
        a(getChildAt(i3));
        super.removeViewAt(i3);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i3, int i5) {
        for (int i6 = i3; i6 < i3 + i5; i6++) {
            a(getChildAt(i6));
        }
        super.removeViews(i3, i5);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i3, int i5) {
        for (int i6 = i3; i6 < i3 + i5; i6++) {
            a(getChildAt(i6));
        }
        super.removeViewsInLayout(i3, i5);
    }

    public void setDrawDisappearingViewsLast(boolean z4) {
        this.f1093i = z4;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f1092h = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.g == null) {
                this.g = new ArrayList<>();
            }
            this.g.add(view);
        }
        super.startViewTransition(view);
    }
}
