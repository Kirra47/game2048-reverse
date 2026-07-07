package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.c;
import androidx.appcompat.widget.k0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends k0 implements e.b, androidx.appcompat.view.menu.j {
    public e.a A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public e F;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.appcompat.view.menu.e f313u;
    public Context v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f314w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f315x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.appcompat.widget.c f316y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public i.a f317z;

    public interface a {
        boolean a();

        boolean b();
    }

    public static class b implements i.a {
        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z4) {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            return false;
        }
    }

    public static class c extends k0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public int f319b;

        @ViewDebug.ExportedProperty
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f320d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @ViewDebug.ExportedProperty
        public boolean f321e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f322f;

        public c(int i3, int i5) {
            super(i3, i5);
            this.f318a = false;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f318a = cVar.f318a;
        }
    }

    public class d implements e.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e eVar2 = ActionMenuView.this.F;
            if (eVar2 == null) {
                return false;
            }
            Toolbar.f fVar = Toolbar.this.L;
            return fVar != null ? fVar.onMenuItemClick(menuItem) : false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            e.a aVar = ActionMenuView.this.A;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    public interface e {
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f5 = context.getResources().getDisplayMetrics().density;
        this.D = (int) (56.0f * f5);
        this.E = (int) (f5 * 4.0f);
        this.v = context;
        this.f314w = 0;
    }

    public static int o(View view, int i3, int i5, int i6, int i7) {
        c cVar = (c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i6) - i7, View.MeasureSpec.getMode(i6));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z4 = false;
        boolean z5 = actionMenuItemView != null && actionMenuItemView.c();
        int i8 = 2;
        if (i5 <= 0 || (z5 && i5 < 2)) {
            i8 = 0;
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(i5 * i3, Integer.MIN_VALUE), iMakeMeasureSpec);
            int measuredWidth = view.getMeasuredWidth();
            int i9 = measuredWidth / i3;
            if (measuredWidth % i3 != 0) {
                i9++;
            }
            if (!z5 || i9 >= 2) {
                i8 = i9;
            }
        }
        if (!cVar.f318a && z5) {
            z4 = true;
        }
        cVar.f320d = z4;
        cVar.f319b = i8;
        view.measure(View.MeasureSpec.makeMeasureSpec(i3 * i8, 1073741824), iMakeMeasureSpec);
        return i8;
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(androidx.appcompat.view.menu.g gVar) {
        return this.f313u.r(gVar, null, 0);
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(androidx.appcompat.view.menu.e eVar) {
        this.f313u = eVar;
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public Menu getMenu() {
        if (this.f313u == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            this.f313u = eVar;
            eVar.f211e = new d();
            androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(context);
            this.f316y = cVar;
            cVar.f438r = true;
            cVar.f439s = true;
            i.a bVar = this.f317z;
            if (bVar == null) {
                bVar = new b();
            }
            cVar.f169j = bVar;
            this.f313u.b(cVar, this.v);
            androidx.appcompat.widget.c cVar2 = this.f316y;
            cVar2.f171m = this;
            this.f313u = cVar2.f167h;
        }
        return this.f313u;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        androidx.appcompat.widget.c cVar = this.f316y;
        c.d dVar = cVar.o;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (cVar.f437q) {
            return cVar.f436p;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f314w;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.widget.k0
    /* JADX INFO: renamed from: i */
    public k0.a generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.k0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c h() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.k0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c j(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
            ((LinearLayout.LayoutParams) cVar).gravity = 16;
        }
        return cVar;
    }

    public boolean n(int i3) {
        boolean zA = false;
        if (i3 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i3 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i3);
        if (i3 < getChildCount() && (childAt instanceof a)) {
            zA = false | ((a) childAt).a();
        }
        return (i3 <= 0 || !(childAt2 instanceof a)) ? zA : zA | ((a) childAt2).b();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.c cVar = this.f316y;
        if (cVar != null) {
            cVar.j(false);
            if (this.f316y.m()) {
                this.f316y.k();
                this.f316y.n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.c cVar = this.f316y;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        int width;
        int paddingLeft;
        if (!this.B) {
            super.onLayout(z4, i3, i5, i6, i7);
            return;
        }
        int childCount = getChildCount();
        int i8 = (i7 - i5) / 2;
        int dividerWidth = getDividerWidth();
        int i9 = i6 - i3;
        int paddingRight = (i9 - getPaddingRight()) - getPaddingLeft();
        boolean zB = g1.b(this);
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f318a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i12)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i13 = i8 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i13, width, measuredHeight + i13);
                    paddingRight -= measuredWidth;
                    i10 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    n(i12);
                    i11++;
                }
            }
        }
        if (childCount == 1 && i10 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i14 = (i9 / 2) - (measuredWidth2 / 2);
            int i15 = i8 - (measuredHeight2 / 2);
            childAt2.layout(i14, i15, measuredWidth2 + i14, measuredHeight2 + i15);
            return;
        }
        int i16 = i11 - (i10 ^ 1);
        int iMax = Math.max(0, i16 > 0 ? paddingRight / i16 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt3 = getChildAt(i17);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f318a) {
                    int i18 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i19 = i8 - (measuredHeight3 / 2);
                    childAt3.layout(i18 - measuredWidth3, i19, i18, measuredHeight3 + i19);
                    width2 = i18 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt4 = getChildAt(i20);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f318a) {
                int i21 = paddingLeft2 + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i22 = i8 - (measuredHeight4 / 2);
                childAt4.layout(i21, i22, i21 + measuredWidth4, measuredHeight4 + i22);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + iMax + i21;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    @Override // androidx.appcompat.widget.k0, android.view.View
    public void onMeasure(int i3, int i5) {
        int i6;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        int i9;
        ?? r32;
        androidx.appcompat.view.menu.e eVar;
        boolean z6 = this.B;
        boolean z7 = View.MeasureSpec.getMode(i3) == 1073741824;
        this.B = z7;
        if (z6 != z7) {
            this.C = 0;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (this.B && (eVar = this.f313u) != null && size != this.C) {
            this.C = size;
            eVar.p(true);
        }
        int childCount = getChildCount();
        if (!this.B || childCount <= 0) {
            for (int i10 = 0; i10 < childCount; i10++) {
                c cVar = (c) getChildAt(i10).getLayoutParams();
                ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
                ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
            }
            super.onMeasure(i3, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i3);
        int size3 = View.MeasureSpec.getSize(i5);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, paddingBottom, -2);
        int i11 = size2 - paddingRight;
        int i12 = this.D;
        int i13 = i11 / i12;
        int i14 = i11 % i12;
        if (i13 == 0) {
            setMeasuredDimension(i11, 0);
            return;
        }
        int i15 = (i14 / i13) + i12;
        int childCount2 = getChildCount();
        int i16 = 0;
        int iMax = 0;
        int iMax2 = 0;
        int i17 = 0;
        int i18 = 0;
        boolean z8 = false;
        long j3 = 0;
        while (i18 < childCount2) {
            View childAt = getChildAt(i18);
            int i19 = size3;
            int i20 = i11;
            if (childAt.getVisibility() != 8) {
                boolean z9 = childAt instanceof ActionMenuItemView;
                int i21 = i16 + 1;
                if (z9) {
                    int i22 = this.E;
                    i9 = i21;
                    r32 = 0;
                    childAt.setPadding(i22, 0, i22, 0);
                } else {
                    i9 = i21;
                    r32 = 0;
                }
                c cVar2 = (c) childAt.getLayoutParams();
                cVar2.f322f = r32;
                cVar2.c = r32;
                cVar2.f319b = r32;
                cVar2.f320d = r32;
                ((LinearLayout.LayoutParams) cVar2).leftMargin = r32;
                ((LinearLayout.LayoutParams) cVar2).rightMargin = r32;
                cVar2.f321e = z9 && ((ActionMenuItemView) childAt).c();
                int iO = o(childAt, i15, cVar2.f318a ? 1 : i13, childMeasureSpec, paddingBottom);
                iMax2 = Math.max(iMax2, iO);
                if (cVar2.f320d) {
                    i17++;
                }
                if (cVar2.f318a) {
                    z8 = true;
                }
                i13 -= iO;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iO == 1) {
                    j3 |= (long) (1 << i18);
                }
                i16 = i9;
            }
            i18++;
            size3 = i19;
            i11 = i20;
        }
        int i23 = i11;
        int i24 = size3;
        boolean z10 = z8 && i16 == 2;
        boolean z11 = false;
        while (i17 > 0 && i13 > 0) {
            int i25 = Integer.MAX_VALUE;
            int i26 = 0;
            int i27 = 0;
            long j5 = 0;
            while (i26 < childCount2) {
                int i28 = iMax;
                c cVar3 = (c) getChildAt(i26).getLayoutParams();
                boolean z12 = z11;
                if (cVar3.f320d) {
                    int i29 = cVar3.f319b;
                    if (i29 < i25) {
                        j5 = 1 << i26;
                        i25 = i29;
                        i27 = 1;
                    } else if (i29 == i25) {
                        i27++;
                        j5 |= 1 << i26;
                    }
                }
                i26++;
                z11 = z12;
                iMax = i28;
            }
            i6 = iMax;
            z4 = z11;
            j3 |= j5;
            if (i27 > i13) {
                break;
            }
            int i30 = i25 + 1;
            int i31 = 0;
            while (i31 < childCount2) {
                View childAt2 = getChildAt(i31);
                c cVar4 = (c) childAt2.getLayoutParams();
                int i32 = i17;
                long j6 = 1 << i31;
                if ((j5 & j6) == 0) {
                    if (cVar4.f319b == i30) {
                        j3 |= j6;
                    }
                    z5 = z10;
                } else {
                    if (z10 && cVar4.f321e && i13 == 1) {
                        int i33 = this.E;
                        z5 = z10;
                        childAt2.setPadding(i33 + i15, 0, i33, 0);
                    } else {
                        z5 = z10;
                    }
                    cVar4.f319b++;
                    cVar4.f322f = true;
                    i13--;
                }
                i31++;
                i17 = i32;
                z10 = z5;
            }
            iMax = i6;
            z11 = true;
        }
        i6 = iMax;
        z4 = z11;
        boolean z13 = !z8 && i16 == 1;
        if (i13 > 0 && j3 != 0 && (i13 < i16 - 1 || z13 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j3);
            if (!z13) {
                if ((j3 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f321e) {
                    fBitCount -= 0.5f;
                }
                int i34 = childCount2 - 1;
                if ((j3 & ((long) (1 << i34))) != 0 && !((c) getChildAt(i34).getLayoutParams()).f321e) {
                    fBitCount -= 0.5f;
                }
            }
            int i35 = fBitCount > 0.0f ? (int) ((i13 * i15) / fBitCount) : 0;
            for (int i36 = 0; i36 < childCount2; i36++) {
                if ((j3 & ((long) (1 << i36))) != 0) {
                    View childAt3 = getChildAt(i36);
                    c cVar5 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar5.c = i35;
                        cVar5.f322f = true;
                        if (i36 == 0 && !cVar5.f321e) {
                            ((LinearLayout.LayoutParams) cVar5).leftMargin = (-i35) / 2;
                        }
                    } else if (cVar5.f318a) {
                        cVar5.c = i35;
                        cVar5.f322f = true;
                        ((LinearLayout.LayoutParams) cVar5).rightMargin = (-i35) / 2;
                    } else {
                        if (i36 != 0) {
                            ((LinearLayout.LayoutParams) cVar5).leftMargin = i35 / 2;
                        }
                        if (i36 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) cVar5).rightMargin = i35 / 2;
                        }
                    }
                    z4 = true;
                }
            }
        }
        if (z4) {
            for (int i37 = 0; i37 < childCount2; i37++) {
                View childAt4 = getChildAt(i37);
                c cVar6 = (c) childAt4.getLayoutParams();
                if (cVar6.f322f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar6.f319b * i15) + cVar6.c, 1073741824), childMeasureSpec);
                }
            }
        }
        if (mode != 1073741824) {
            i8 = i23;
            i7 = i6;
        } else {
            i7 = i24;
            i8 = i23;
        }
        setMeasuredDimension(i8, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z4) {
        this.f316y.f441w = z4;
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.F = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        androidx.appcompat.widget.c cVar = this.f316y;
        c.d dVar = cVar.o;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            cVar.f437q = true;
            cVar.f436p = drawable;
        }
    }

    public void setOverflowReserved(boolean z4) {
        this.f315x = z4;
    }

    public void setPopupTheme(int i3) {
        if (this.f314w != i3) {
            this.f314w = i3;
            if (i3 == 0) {
                this.v = getContext();
            } else {
                this.v = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.c cVar) {
        this.f316y = cVar;
        cVar.f171m = this;
        this.f313u = cVar.f167h;
    }
}
