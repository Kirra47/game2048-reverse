package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.magicalstory.game2048.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class h0 extends ListView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f493f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f497k;
    public Field l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f499n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j0.d f501q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f502r;

    public static class a extends f.c {
        public boolean g;

        public a(Drawable drawable) {
            super(drawable);
            this.g = true;
        }

        @Override // f.c, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.g) {
                this.f2827f.draw(canvas);
            }
        }

        @Override // f.c, android.graphics.drawable.Drawable
        public void setHotspot(float f5, float f6) {
            if (this.g) {
                this.f2827f.setHotspot(f5, f6);
            }
        }

        @Override // f.c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i3, int i5, int i6, int i7) {
            if (this.g) {
                this.f2827f.setHotspotBounds(i3, i5, i6, i7);
            }
        }

        @Override // f.c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.g) {
                return this.f2827f.setState(iArr);
            }
            return false;
        }

        @Override // f.c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z4, boolean z5) {
            if (this.g) {
                return super.setVisible(z4, z5);
            }
            return false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h0 h0Var = h0.this;
            h0Var.f502r = null;
            h0Var.drawableStateChanged();
        }
    }

    public h0(Context context, boolean z4) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f493f = new Rect();
        this.g = 0;
        this.f494h = 0;
        this.f495i = 0;
        this.f496j = 0;
        this.o = z4;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.l = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e5) {
            e5.printStackTrace();
        }
    }

    private void setSelectorEnabled(boolean z4) {
        a aVar = this.f498m;
        if (aVar != null) {
            aVar.g = z4;
        }
    }

    public int a(int i3, int i5, int i6) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return measuredHeight;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < count) {
            int itemViewType = adapter.getItemViewType(i7);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            view = adapter.getView(i7, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i10 = layoutParams.height;
            view.measure(i3, i10 > 0 ? View.MeasureSpec.makeMeasureSpec(i10, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i7 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i5) {
                return (i6 < 0 || i7 <= i6 || i9 <= 0 || measuredHeight == i5) ? i5 : i9;
            }
            if (i6 >= 0 && i7 >= i6) {
                i9 = measuredHeight;
            }
            i7++;
        }
        return measuredHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b(MotionEvent motionEvent, int i3) {
        boolean z4;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z5 = true;
        if (actionMasked == 1) {
            z4 = false;
        } else {
            if (actionMasked != 2) {
                z4 = actionMasked != 3;
                z5 = false;
                if (!z4 || z5) {
                    this.f500p = false;
                    setPressed(false);
                    drawableStateChanged();
                    childAt2 = getChildAt(this.f497k - getFirstVisiblePosition());
                    if (childAt2 != null) {
                        childAt2.setPressed(false);
                    }
                }
                if (z4) {
                    if (this.f501q == null) {
                        this.f501q = new j0.d(this);
                    }
                    j0.d dVar = this.f501q;
                    boolean z6 = dVar.f3208u;
                    dVar.f3208u = true;
                    dVar.onTouch(this, motionEvent);
                } else {
                    j0.d dVar2 = this.f501q;
                    if (dVar2 != null) {
                        if (dVar2.f3208u) {
                            dVar2.d();
                        }
                        dVar2.f3208u = false;
                    }
                }
                return z4;
            }
            z4 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i3);
        if (iFindPointerIndex >= 0) {
            int x4 = (int) motionEvent.getX(iFindPointerIndex);
            int y4 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x4, y4);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f5 = x4;
                float f6 = y4;
                this.f500p = true;
                drawableHotspotChanged(f5, f6);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i5 = this.f497k;
                if (i5 != -1 && (childAt = getChildAt(i5 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f497k = iPointToPosition;
                childAt3.drawableHotspotChanged(f5 - childAt3.getLeft(), f6 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z7 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z7) {
                    selector.setVisible(false, false);
                }
                Rect rect = this.f493f;
                rect.set(childAt3.getLeft(), childAt3.getTop(), childAt3.getRight(), childAt3.getBottom());
                rect.left -= this.g;
                rect.top -= this.f494h;
                rect.right += this.f495i;
                rect.bottom += this.f496j;
                try {
                    boolean z8 = this.l.getBoolean(this);
                    if (childAt3.isEnabled() != z8) {
                        this.l.set(this, Boolean.valueOf(!z8));
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                } catch (IllegalAccessException e5) {
                    e5.printStackTrace();
                }
                if (z7) {
                    Rect rect2 = this.f493f;
                    float fExactCenterX = rect2.exactCenterX();
                    float fExactCenterY = rect2.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f5, f6);
                }
                setSelectorEnabled(false);
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z5 = false;
            }
            if (!z4) {
                this.f500p = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f497k - getFirstVisiblePosition());
                if (childAt2 != null) {
                }
            }
            if (z4) {
            }
            return z4;
        }
        z5 = false;
        if (!z4) {
        }
        if (z4) {
        }
        return z4;
    }

    public final void c() {
        Drawable selector = getSelector();
        if (selector != null && this.f500p && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Drawable selector;
        if (!this.f493f.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.f493f);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f502r != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.o || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.o || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.o || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.o && this.f499n) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f502r = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f502r == null) {
            b bVar = new b();
            this.f502r = bVar;
            post(bVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
                c();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f497k = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.f502r;
        if (bVar != null) {
            h0 h0Var = h0.this;
            h0Var.f502r = null;
            h0Var.removeCallbacks(bVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z4) {
        this.f499n = z4;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        a aVar = drawable != null ? new a(drawable) : null;
        this.f498m = aVar;
        super.setSelector(aVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.g = rect.left;
        this.f494h = rect.top;
        this.f495i = rect.right;
        this.f496j = rect.bottom;
    }
}
