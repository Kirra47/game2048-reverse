package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.magicalstory.game2048.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f277f;
    public View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f281k;
    public Drawable l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f282m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f283n;
    public int o;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        setBackground(bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.f4098f);
        boolean z4 = false;
        this.f280j = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f281k = typedArrayObtainStyledAttributes.getDrawable(2);
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f282m = true;
            this.l = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f282m ? !(this.f280j != null || this.f281k != null) : this.l == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
    }

    public final int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public final boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f280j;
        if (drawable != null && drawable.isStateful()) {
            this.f280j.setState(getDrawableState());
        }
        Drawable drawable2 = this.f281k;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f281k.setState(getDrawableState());
        }
        Drawable drawable3 = this.l;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.l.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f280j;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f281k;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.l;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f278h = findViewById(R.id.action_bar);
        this.f279i = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f277f || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        Drawable drawable;
        Drawable drawable2;
        int left;
        int top;
        int right;
        View view;
        super.onLayout(z4, i3, i5, i6, i7);
        View view2 = this.g;
        boolean z5 = true;
        boolean z6 = false;
        boolean z7 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        if (view2 != null && view2.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
            int measuredHeight2 = measuredHeight - view2.getMeasuredHeight();
            int i8 = layoutParams.bottomMargin;
            view2.layout(i3, measuredHeight2 - i8, i6, measuredHeight - i8);
        }
        if (this.f282m) {
            Drawable drawable3 = this.l;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z5 = false;
            }
        } else {
            if (this.f280j != null) {
                if (this.f278h.getVisibility() == 0) {
                    drawable2 = this.f280j;
                    left = this.f278h.getLeft();
                    top = this.f278h.getTop();
                    right = this.f278h.getRight();
                    view = this.f278h;
                } else {
                    View view3 = this.f279i;
                    if (view3 == null || view3.getVisibility() != 0) {
                        this.f280j.setBounds(0, 0, 0, 0);
                        z6 = true;
                    } else {
                        drawable2 = this.f280j;
                        left = this.f279i.getLeft();
                        top = this.f279i.getTop();
                        right = this.f279i.getRight();
                        view = this.f279i;
                    }
                }
                drawable2.setBounds(left, top, right, view.getBottom());
                z6 = true;
            }
            this.f283n = z7;
            if (!z7 || (drawable = this.f281k) == null) {
                z5 = z6;
            } else {
                drawable.setBounds(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            }
        }
        if (z5) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i3, int i5) {
        int iA;
        View view;
        int i6;
        if (this.f278h == null && View.MeasureSpec.getMode(i5) == Integer.MIN_VALUE && (i6 = this.o) >= 0) {
            i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i6, View.MeasureSpec.getSize(i5)), Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i5);
        if (this.f278h == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        View view2 = this.g;
        if (view2 == null || view2.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (!b(this.f278h)) {
            view = this.f278h;
        } else {
            if (b(this.f279i)) {
                iA = 0;
                setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.g) + iA, mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i5) : Integer.MAX_VALUE));
            }
            view = this.f279i;
        }
        iA = a(view);
        setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.g) + iA, mode != Integer.MIN_VALUE ? View.MeasureSpec.getSize(i5) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f280j;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f280j);
        }
        this.f280j = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f278h;
            if (view != null) {
                this.f280j.setBounds(view.getLeft(), this.f278h.getTop(), this.f278h.getRight(), this.f278h.getBottom());
            }
        }
        boolean z4 = true;
        if (!this.f282m ? this.f280j != null || this.f281k != null : this.l != null) {
            z4 = false;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.l;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.l);
        }
        this.l = drawable;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f282m && (drawable2 = this.l) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f282m ? !(this.f280j != null || this.f281k != null) : this.l == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f281k;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f281k);
        }
        this.f281k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f283n && (drawable2 = this.f281k) != null) {
                drawable2.setBounds(this.g.getLeft(), this.g.getTop(), this.g.getRight(), this.g.getBottom());
            }
        }
        boolean z4 = true;
        if (!this.f282m ? this.f280j != null || this.f281k != null : this.l != null) {
            z4 = false;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(s0 s0Var) {
        View view = this.g;
        if (view != null) {
            removeView(view);
        }
        this.g = s0Var;
        if (s0Var != null) {
            addView(s0Var);
            ViewGroup.LayoutParams layoutParams = s0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            s0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z4) {
        this.f277f = z4;
        setDescendantFocusability(z4 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z4 = i3 == 0;
        Drawable drawable = this.f280j;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
        Drawable drawable2 = this.f281k;
        if (drawable2 != null) {
            drawable2.setVisible(z4, false);
        }
        Drawable drawable3 = this.l;
        if (drawable3 != null) {
            drawable3.setVisible(z4, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i3) {
        if (i3 != 0) {
            return super.startActionModeForChild(view, callback, i3);
        }
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f280j && !this.f282m) || (drawable == this.f281k && this.f283n) || ((drawable == this.l && this.f282m) || super.verifyDrawable(drawable));
    }
}
