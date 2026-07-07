package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.c;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.j0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends b0 implements j.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f145k;
    public CharSequence l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f146m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e.b f147n;
    public j0 o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f151s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f152u;

    public class a extends j0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.j0
        public i.f b() {
            c.a aVar;
            b bVar = ActionMenuItemView.this.f148p;
            if (bVar == null || (aVar = androidx.appcompat.widget.c.this.f444z) == null) {
                return null;
            }
            return aVar.a();
        }

        @Override // androidx.appcompat.widget.j0
        public boolean c() {
            i.f fVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            e.b bVar = actionMenuItemView.f147n;
            return bVar != null && bVar.a(actionMenuItemView.f145k) && (fVarB = b()) != null && fVarB.c();
        }
    }

    public static abstract class b {
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f149q = e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.f4085h, 0, 0);
        this.f151s = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f152u = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.t = -1;
        setSaveEnabled(false);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean a() {
        return c();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean b() {
        return c() && this.f145k.getIcon() == null;
    }

    public boolean c() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void d(g gVar, int i3) {
        this.f145k = gVar;
        setIcon(gVar.getIcon());
        setTitle(gVar.getTitleCondensed());
        setId(gVar.f228a);
        setVisibility(gVar.isVisible() ? 0 : 8);
        setEnabled(gVar.isEnabled());
        if (gVar.hasSubMenu() && this.o == null) {
            this.o = new a();
        }
    }

    public final boolean e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        return i3 >= 480 || (i3 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void f() {
        boolean z4 = true;
        boolean z5 = !TextUtils.isEmpty(this.l);
        if (this.f146m != null) {
            if (!((this.f145k.f246y & 4) == 4) || (!this.f149q && !this.f150r)) {
                z4 = false;
            }
        }
        boolean z6 = z5 & z4;
        setText(z6 ? this.l : null);
        CharSequence charSequence = this.f145k.f240q;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = z6 ? null : this.f145k.f231e;
        }
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.f145k.f241r;
        if (TextUtils.isEmpty(charSequence2)) {
            c1.a(this, z6 ? null : this.f145k.f231e);
        } else {
            c1.a(this, charSequence2);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public g getItemData() {
        return this.f145k;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.b bVar = this.f147n;
        if (bVar != null) {
            bVar.a(this.f145k);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f149q = e();
        f();
    }

    @Override // androidx.appcompat.widget.b0, android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i5) {
        int i6;
        boolean zC = c();
        if (zC && (i6 = this.t) >= 0) {
            super.setPadding(i6, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i3, i5);
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f151s) : this.f151s;
        if (mode != 1073741824 && this.f151s > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i5);
        }
        if (zC || this.f146m == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f146m.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        j0 j0Var;
        if (this.f145k.hasSubMenu() && (j0Var = this.o) != null && j0Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z4) {
    }

    public void setChecked(boolean z4) {
    }

    public void setExpandedFormat(boolean z4) {
        if (this.f150r != z4) {
            this.f150r = z4;
            g gVar = this.f145k;
            if (gVar != null) {
                e eVar = gVar.f238n;
                eVar.f216k = true;
                eVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f146m = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i3 = this.f152u;
            if (intrinsicWidth > i3) {
                intrinsicHeight = (int) (intrinsicHeight * (i3 / intrinsicWidth));
                intrinsicWidth = i3;
            }
            if (intrinsicHeight > i3) {
                intrinsicWidth = (int) (intrinsicWidth * (i3 / intrinsicHeight));
            } else {
                i3 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i3);
        }
        setCompoundDrawables(drawable, null, null, null);
        f();
    }

    public void setItemInvoker(e.b bVar) {
        this.f147n = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i3, int i5, int i6, int i7) {
        this.t = i3;
        super.setPadding(i3, i5, i6, i7);
    }

    public void setPopupCallback(b bVar) {
        this.f148p = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.l = charSequence;
        f();
    }
}
