package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.magicalstory.game2048.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f284n;
    public CharSequence o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f285p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f286q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f287r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LinearLayout f288s;
    public TextView t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f289u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f290w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f291x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f292y;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ h.a f293f;

        public a(ActionBarContextView actionBarContextView, h.a aVar) {
            this.f293f = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f293f.c();
        }
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet, R.attr.actionModeStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.f4086i, R.attr.actionModeStyle, 0);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : e.a.b(context, resourceId);
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        setBackground(drawable);
        this.v = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f290w = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f408j = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f292y = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(h.a aVar) {
        View viewInflate;
        c cVar;
        androidx.appcompat.view.menu.j jVar;
        androidx.appcompat.view.menu.j jVar2;
        View view = this.f285p;
        if (view != null) {
            if (view.getParent() == null) {
                viewInflate = this.f285p;
            }
            View viewFindViewById = this.f285p.findViewById(R.id.action_mode_close_button);
            this.f286q = viewFindViewById;
            viewFindViewById.setOnClickListener(new a(this, aVar));
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) aVar.e();
            cVar = this.f407i;
            if (cVar != null) {
                cVar.a();
            }
            c cVar2 = new c(getContext());
            this.f407i = cVar2;
            cVar2.f438r = true;
            cVar2.f439s = true;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            eVar.b(this.f407i, this.g);
            c cVar3 = this.f407i;
            jVar = cVar3.f171m;
            if (jVar == null) {
                androidx.appcompat.view.menu.j jVar3 = (androidx.appcompat.view.menu.j) cVar3.f168i.inflate(cVar3.f170k, (ViewGroup) this, false);
                cVar3.f171m = jVar3;
                jVar3.b(cVar3.f167h);
                cVar3.j(true);
            }
            jVar2 = cVar3.f171m;
            if (jVar != jVar2) {
                ((ActionMenuView) jVar2).setPresenter(cVar3);
            }
            ActionMenuView actionMenuView = (ActionMenuView) jVar2;
            this.f406h = actionMenuView;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            actionMenuView.setBackground(null);
            addView(this.f406h, layoutParams);
        }
        viewInflate = LayoutInflater.from(getContext()).inflate(this.f292y, (ViewGroup) this, false);
        this.f285p = viewInflate;
        addView(viewInflate);
        View viewFindViewById2 = this.f285p.findViewById(R.id.action_mode_close_button);
        this.f286q = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new a(this, aVar));
        androidx.appcompat.view.menu.e eVar2 = (androidx.appcompat.view.menu.e) aVar.e();
        cVar = this.f407i;
        if (cVar != null) {
        }
        c cVar22 = new c(getContext());
        this.f407i = cVar22;
        cVar22.f438r = true;
        cVar22.f439s = true;
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        eVar2.b(this.f407i, this.g);
        c cVar32 = this.f407i;
        jVar = cVar32.f171m;
        if (jVar == null) {
        }
        jVar2 = cVar32.f171m;
        if (jVar != jVar2) {
        }
        ActionMenuView actionMenuView2 = (ActionMenuView) jVar2;
        this.f406h = actionMenuView2;
        WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2931a;
        actionMenuView2.setBackground(null);
        addView(this.f406h, layoutParams2);
    }

    public final void g() {
        if (this.f288s == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f288s = linearLayout;
            this.t = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f289u = (TextView) this.f288s.findViewById(R.id.action_bar_subtitle);
            if (this.v != 0) {
                this.t.setTextAppearance(getContext(), this.v);
            }
            if (this.f290w != 0) {
                this.f289u.setTextAppearance(getContext(), this.f290w);
            }
        }
        this.t.setText(this.f284n);
        this.f289u.setText(this.o);
        boolean z4 = !TextUtils.isEmpty(this.f284n);
        boolean z5 = !TextUtils.isEmpty(this.o);
        int i3 = 0;
        this.f289u.setVisibility(z5 ? 0 : 8);
        LinearLayout linearLayout2 = this.f288s;
        if (!z4 && !z5) {
            i3 = 8;
        }
        linearLayout2.setVisibility(i3);
        if (this.f288s.getParent() == null) {
            addView(this.f288s);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.o;
    }

    public CharSequence getTitle() {
        return this.f284n;
    }

    public void h() {
        removeAllViews();
        this.f287r = null;
        this.f406h = null;
        this.f407i = null;
        View view = this.f286q;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f407i;
        if (cVar != null) {
            cVar.k();
            this.f407i.l();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f284n);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        boolean zB = g1.b(this);
        int paddingRight = zB ? (i6 - i3) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i7 - i5) - getPaddingTop()) - getPaddingBottom();
        View view = this.f285p;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f285p.getLayoutParams();
            int i8 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i9 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i10 = zB ? paddingRight - i8 : paddingRight + i8;
            int iD = i10 + d(this.f285p, i10, paddingTop, paddingTop2, zB);
            paddingRight = zB ? iD - i9 : iD + i9;
        }
        int iD2 = paddingRight;
        LinearLayout linearLayout = this.f288s;
        if (linearLayout != null && this.f287r == null && linearLayout.getVisibility() != 8) {
            iD2 += d(this.f288s, iD2, paddingTop, paddingTop2, zB);
        }
        int i11 = iD2;
        View view2 = this.f287r;
        if (view2 != null) {
            d(view2, i11, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i6 - i3) - getPaddingRight();
        ActionMenuView actionMenuView = this.f406h;
        if (actionMenuView != null) {
            d(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i5) {
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i5) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i3);
        int size2 = this.f408j;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i5);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f285p;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f285p.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f406h;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f406h, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f288s;
        if (linearLayout != null && this.f287r == null) {
            if (this.f291x) {
                this.f288s.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f288s.getMeasuredWidth();
                boolean z4 = measuredWidth <= paddingLeft;
                if (z4) {
                    paddingLeft -= measuredWidth;
                }
                this.f288s.setVisibility(z4 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f287r;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i6 = layoutParams.width;
            int i7 = i6 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i6 >= 0) {
                paddingLeft = Math.min(i6, paddingLeft);
            }
            int i8 = layoutParams.height;
            int i9 = i8 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i8 >= 0) {
                iMin = Math.min(i8, iMin);
            }
            this.f287r.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i7), View.MeasureSpec.makeMeasureSpec(iMin, i9));
        }
        if (this.f408j <= 0) {
            int childCount = getChildCount();
            size2 = 0;
            for (int i10 = 0; i10 < childCount; i10++) {
                int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingBottom;
                if (measuredHeight > size2) {
                    size2 = measuredHeight;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i3) {
        this.f408j = i3;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f287r;
        if (view2 != null) {
            removeView(view2);
        }
        this.f287r = view;
        if (view != null && (linearLayout = this.f288s) != null) {
            removeView(linearLayout);
            this.f288s = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.o = charSequence;
        g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f284n = charSequence;
        g();
    }

    public void setTitleOptional(boolean z4) {
        if (z4 != this.f291x) {
            requestLayout();
        }
        this.f291x = z4;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i3) {
        super.setVisibility(i3);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
