package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.k0;
import g0.o;
import g0.q;
import h0.b;
import java.util.WeakHashMap;
import q2.f;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends f implements j.a {
    public static final int[] K = {R.attr.state_checked};
    public int A;
    public boolean B;
    public boolean C;
    public final CheckedTextView D;
    public FrameLayout E;
    public g F;
    public ColorStateList G;
    public boolean H;
    public Drawable I;
    public final g0.a J;

    public class a extends g0.a {
        public a() {
        }

        @Override // g0.a
        public void d(View view, b bVar) {
            this.f2907a.onInitializeAccessibilityNodeInfo(view, bVar.f3054a);
            bVar.f3054a.setCheckable(NavigationMenuItemView.this.C);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        a aVar = new a();
        this.J = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.magicalstory.game2048.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.magicalstory.game2048.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.magicalstory.game2048.R.id.design_menu_item_text);
        this.D = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        o.t(checkedTextView, aVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.E == null) {
                this.E = (FrameLayout) ((ViewStub) findViewById(com.magicalstory.game2048.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.E.removeAllViews();
            this.E.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void d(g gVar, int i3) {
        k0.a aVar;
        int i5;
        StateListDrawable stateListDrawable;
        this.F = gVar;
        int i6 = gVar.f228a;
        if (i6 > 0) {
            setId(i6);
        }
        setVisibility(gVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.magicalstory.game2048.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(K, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            setBackground(stateListDrawable);
        }
        setCheckable(gVar.isCheckable());
        setChecked(gVar.isChecked());
        setEnabled(gVar.isEnabled());
        setTitle(gVar.f231e);
        setIcon(gVar.getIcon());
        setActionView(gVar.getActionView());
        setContentDescription(gVar.f240q);
        c1.a(this, gVar.f241r);
        g gVar2 = this.F;
        if (gVar2.f231e == null && gVar2.getIcon() == null && this.F.getActionView() != null) {
            this.D.setVisibility(8);
            FrameLayout frameLayout = this.E;
            if (frameLayout == null) {
                return;
            }
            aVar = (k0.a) frameLayout.getLayoutParams();
            i5 = -1;
        } else {
            this.D.setVisibility(0);
            FrameLayout frameLayout2 = this.E;
            if (frameLayout2 == null) {
                return;
            }
            aVar = (k0.a) frameLayout2.getLayoutParams();
            i5 = -2;
        }
        ((LinearLayout.LayoutParams) aVar).width = i5;
        this.E.setLayoutParams(aVar);
    }

    @Override // androidx.appcompat.view.menu.j.a
    public g getItemData() {
        return this.F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        g gVar = this.F;
        if (gVar != null && gVar.isCheckable() && this.F.isChecked()) {
            ViewGroup.mergeDrawableStates(iArrOnCreateDrawableState, K);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z4) {
        refreshDrawableState();
        if (this.C != z4) {
            this.C = z4;
            this.J.h(this.D, 2048);
        }
    }

    public void setChecked(boolean z4) {
        refreshDrawableState();
        this.D.setChecked(z4);
    }

    public void setHorizontalPadding(int i3) {
        setPadding(i3, 0, i3, 0);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.H) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = a0.a.g(drawable).mutate();
                drawable.setTintList(this.G);
            }
            int i3 = this.A;
            drawable.setBounds(0, 0, i3, i3);
        } else if (this.B) {
            if (this.I == null) {
                Drawable drawable2 = getResources().getDrawable(com.magicalstory.game2048.R.drawable.navigation_empty_icon, getContext().getTheme());
                this.I = drawable2;
                if (drawable2 != null) {
                    int i5 = this.A;
                    drawable2.setBounds(0, 0, i5, i5);
                }
            }
            drawable = this.I;
        }
        this.D.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i3) {
        this.D.setCompoundDrawablePadding(i3);
    }

    public void setIconSize(int i3) {
        this.A = i3;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.G = colorStateList;
        this.H = colorStateList != null;
        g gVar = this.F;
        if (gVar != null) {
            setIcon(gVar.getIcon());
        }
    }

    public void setMaxLines(int i3) {
        this.D.setMaxLines(i3);
    }

    public void setNeedsEmptyIcon(boolean z4) {
        this.B = z4;
    }

    public void setTextAppearance(int i3) {
        j0.f.f(this.D, i3);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.D.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.D.setText(charSequence);
    }
}
