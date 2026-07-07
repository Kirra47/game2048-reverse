package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import com.magicalstory.game2048.R;
import d.a;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public int A;
    public int B;
    public CharSequence C;
    public CharSequence D;
    public ColorStateList E;
    public ColorStateList F;
    public boolean G;
    public boolean H;
    public final ArrayList<View> I;
    public final ArrayList<View> J;
    public final int[] K;
    public f L;
    public final ActionMenuView.e M;
    public b1 N;
    public androidx.appcompat.widget.c O;
    public d P;
    public boolean Q;
    public final Runnable R;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionMenuView f377f;
    public TextView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageButton f379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f381k;
    public CharSequence l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImageButton f382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f383n;
    public Context o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f384p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f385q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f386r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f387s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f388u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f389w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f390x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public r0 f391y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f392z;

    public class a implements ActionMenuView.e {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.v();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = Toolbar.this.P;
            androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.g;
            if (gVar != null) {
                gVar.collapseActionView();
            }
        }
    }

    public class d implements androidx.appcompat.view.menu.i {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.appcompat.view.menu.e f396f;
        public androidx.appcompat.view.menu.g g;

        public d() {
        }

        @Override // androidx.appcompat.view.menu.i
        public void b(androidx.appcompat.view.menu.e eVar, boolean z4) {
        }

        @Override // androidx.appcompat.view.menu.i
        public boolean d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.i
        public void e(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f396f;
            if (eVar2 != null && (gVar = this.g) != null) {
                eVar2.d(gVar);
            }
            this.f396f = eVar;
        }

        @Override // androidx.appcompat.view.menu.i
        public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f383n;
            if (callback instanceof h.b) {
                ((h.b) callback).e();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f383n);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f382m);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f383n = null;
            int size = toolbar3.J.size();
            while (true) {
                size--;
                if (size < 0) {
                    toolbar3.J.clear();
                    this.g = null;
                    Toolbar.this.requestLayout();
                    gVar.C = false;
                    gVar.f238n.p(false);
                    return true;
                }
                toolbar3.addView(toolbar3.J.get(size));
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public boolean g(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.c();
            ViewParent parent = Toolbar.this.f382m.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f382m);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f382m);
            }
            Toolbar.this.f383n = gVar.getActionView();
            this.g = gVar;
            ViewParent parent2 = Toolbar.this.f383n.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f383n);
                }
                e eVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                eVarGenerateDefaultLayoutParams.f2278a = 8388611 | (toolbar4.f387s & 112);
                eVarGenerateDefaultLayoutParams.f398b = 2;
                toolbar4.f383n.setLayoutParams(eVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f383n);
            }
            Toolbar toolbar6 = Toolbar.this;
            int childCount = toolbar6.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = toolbar6.getChildAt(childCount);
                if (((e) childAt.getLayoutParams()).f398b != 2 && childAt != toolbar6.f377f) {
                    toolbar6.removeViewAt(childCount);
                    toolbar6.J.add(childAt);
                }
            }
            Toolbar.this.requestLayout();
            gVar.C = true;
            gVar.f238n.p(false);
            KeyEvent.Callback callback = Toolbar.this.f383n;
            if (callback instanceof h.b) {
                ((h.b) callback).c();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.i
        public boolean i(androidx.appcompat.view.menu.l lVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.i
        public void j(boolean z4) {
            if (this.g != null) {
                androidx.appcompat.view.menu.e eVar = this.f396f;
                boolean z5 = false;
                if (eVar != null) {
                    int size = eVar.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            break;
                        }
                        if (this.f396f.getItem(i3) == this.g) {
                            z5 = true;
                            break;
                        }
                        i3++;
                    }
                }
                if (z5) {
                    return;
                }
                f(this.f396f, this.g);
            }
        }
    }

    public static class e extends a.C0027a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f398b;

        public e(int i3, int i5) {
            super(i3, i5);
            this.f398b = 0;
            this.f2278a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f398b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f398b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f398b = 0;
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(e eVar) {
            super((a.C0027a) eVar);
            this.f398b = 0;
            this.f398b = eVar.f398b;
        }

        public e(a.C0027a c0027a) {
            super(c0027a);
            this.f398b = 0;
        }
    }

    public interface f {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public static class g extends l0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f399h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f400i;

        public class a implements Parcelable.ClassLoaderCreator<g> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new g[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f399h = parcel.readInt();
            this.f400i = parcel.readInt() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3359f, i3);
            parcel.writeInt(this.f399h);
            parcel.writeInt(this.f400i ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.B = 8388627;
        this.I = new ArrayList<>();
        this.J = new ArrayList<>();
        this.K = new int[2];
        this.M = new a();
        this.R = new b();
        Context context2 = getContext();
        int[] iArr = v2.e.B;
        z0 z0VarQ = z0.q(context2, attributeSet, iArr, i3, 0);
        g0.o.s(this, context, iArr, attributeSet, z0VarQ.f650b, i3, 0);
        this.f385q = z0VarQ.l(28, 0);
        this.f386r = z0VarQ.l(19, 0);
        this.B = z0VarQ.f650b.getInteger(0, this.B);
        this.f387s = z0VarQ.f650b.getInteger(2, 48);
        int iE = z0VarQ.e(22, 0);
        iE = z0VarQ.o(27) ? z0VarQ.e(27, iE) : iE;
        this.f390x = iE;
        this.f389w = iE;
        this.v = iE;
        this.f388u = iE;
        int iE2 = z0VarQ.e(25, -1);
        if (iE2 >= 0) {
            this.f388u = iE2;
        }
        int iE3 = z0VarQ.e(24, -1);
        if (iE3 >= 0) {
            this.v = iE3;
        }
        int iE4 = z0VarQ.e(26, -1);
        if (iE4 >= 0) {
            this.f389w = iE4;
        }
        int iE5 = z0VarQ.e(23, -1);
        if (iE5 >= 0) {
            this.f390x = iE5;
        }
        this.t = z0VarQ.f(13, -1);
        int iE6 = z0VarQ.e(9, Integer.MIN_VALUE);
        int iE7 = z0VarQ.e(5, Integer.MIN_VALUE);
        int iF = z0VarQ.f(7, 0);
        int iF2 = z0VarQ.f(8, 0);
        d();
        r0 r0Var = this.f391y;
        r0Var.f586h = false;
        if (iF != Integer.MIN_VALUE) {
            r0Var.f584e = iF;
            r0Var.f581a = iF;
        }
        if (iF2 != Integer.MIN_VALUE) {
            r0Var.f585f = iF2;
            r0Var.f582b = iF2;
        }
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            r0Var.a(iE6, iE7);
        }
        this.f392z = z0VarQ.e(10, Integer.MIN_VALUE);
        this.A = z0VarQ.e(6, Integer.MIN_VALUE);
        this.f381k = z0VarQ.g(4);
        this.l = z0VarQ.n(3);
        CharSequence charSequenceN = z0VarQ.n(21);
        if (!TextUtils.isEmpty(charSequenceN)) {
            setTitle(charSequenceN);
        }
        CharSequence charSequenceN2 = z0VarQ.n(18);
        if (!TextUtils.isEmpty(charSequenceN2)) {
            setSubtitle(charSequenceN2);
        }
        this.o = getContext();
        setPopupTheme(z0VarQ.l(17, 0));
        Drawable drawableG = z0VarQ.g(16);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceN3 = z0VarQ.n(15);
        if (!TextUtils.isEmpty(charSequenceN3)) {
            setNavigationContentDescription(charSequenceN3);
        }
        Drawable drawableG2 = z0VarQ.g(11);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceN4 = z0VarQ.n(12);
        if (!TextUtils.isEmpty(charSequenceN4)) {
            setLogoDescription(charSequenceN4);
        }
        if (z0VarQ.o(29)) {
            setTitleTextColor(z0VarQ.c(29));
        }
        if (z0VarQ.o(20)) {
            setSubtitleTextColor(z0VarQ.c(20));
        }
        if (z0VarQ.o(14)) {
            getMenuInflater().inflate(z0VarQ.l(14, 0), getMenu());
        }
        z0VarQ.f650b.recycle();
    }

    private MenuInflater getMenuInflater() {
        return new h.f(getContext());
    }

    public final void a(List<View> list, int i3) {
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        boolean z4 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection());
        list.clear();
        if (!z4) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f398b == 0 && u(childAt) && j(eVar.f2278a) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i6 = childCount - 1; i6 >= 0; i6--) {
            View childAt2 = getChildAt(i6);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f398b == 0 && u(childAt2) && j(eVar2.f2278a) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        e eVarGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (e) layoutParams;
        eVarGenerateDefaultLayoutParams.f398b = 1;
        if (!z4 || this.f383n == null) {
            addView(view, eVarGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.J.add(view);
        }
    }

    public void c() {
        if (this.f382m == null) {
            l lVar = new l(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f382m = lVar;
            lVar.setImageDrawable(this.f381k);
            this.f382m.setContentDescription(this.l);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f2278a = 8388611 | (this.f387s & 112);
            eVarGenerateDefaultLayoutParams.f398b = 2;
            this.f382m.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.f382m.setOnClickListener(new c());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public final void d() {
        if (this.f391y == null) {
            this.f391y = new r0();
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f377f;
        if (actionMenuView.f313u == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) actionMenuView.getMenu();
            if (this.P == null) {
                this.P = new d();
            }
            this.f377f.setExpandedActionViewsExclusive(true);
            eVar.b(this.P, this.o);
        }
    }

    public final void f() {
        if (this.f377f == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f377f = actionMenuView;
            actionMenuView.setPopupTheme(this.f384p);
            this.f377f.setOnMenuItemClickListener(this.M);
            ActionMenuView actionMenuView2 = this.f377f;
            actionMenuView2.f317z = null;
            actionMenuView2.A = null;
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f2278a = 8388613 | (this.f387s & 112);
            this.f377f.setLayoutParams(eVarGenerateDefaultLayoutParams);
            b(this.f377f, false);
        }
    }

    public final void g() {
        if (this.f379i == null) {
            this.f379i = new l(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f2278a = 8388611 | (this.f387s & 112);
            this.f379i.setLayoutParams(eVarGenerateDefaultLayoutParams);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f382m;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f382m;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        r0 r0Var = this.f391y;
        if (r0Var != null) {
            return r0Var.g ? r0Var.f581a : r0Var.f582b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i3 = this.A;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        r0 r0Var = this.f391y;
        if (r0Var != null) {
            return r0Var.f581a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        r0 r0Var = this.f391y;
        if (r0Var != null) {
            return r0Var.f582b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        r0 r0Var = this.f391y;
        if (r0Var != null) {
            return r0Var.g ? r0Var.f582b : r0Var.f581a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i3 = this.f392z;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVar;
        ActionMenuView actionMenuView = this.f377f;
        return actionMenuView != null && (eVar = actionMenuView.f313u) != null && eVar.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.A, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f392z, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f380j;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f380j;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f377f.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f379i;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f379i;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.O;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f377f.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.o;
    }

    public int getPopupTheme() {
        return this.f384p;
    }

    public CharSequence getSubtitle() {
        return this.D;
    }

    public final TextView getSubtitleTextView() {
        return this.f378h;
    }

    public CharSequence getTitle() {
        return this.C;
    }

    public int getTitleMarginBottom() {
        return this.f390x;
    }

    public int getTitleMarginEnd() {
        return this.v;
    }

    public int getTitleMarginStart() {
        return this.f388u;
    }

    public int getTitleMarginTop() {
        return this.f389w;
    }

    public final TextView getTitleTextView() {
        return this.g;
    }

    public f0 getWrapper() {
        if (this.N == null) {
            this.N = new b1(this, true);
        }
        return this.N;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof a.C0027a ? new e((a.C0027a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public final int j(int i3) {
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    public final int k(View view, int i3) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = i3 > 0 ? (measuredHeight - i3) / 2 : 0;
        int i6 = eVar.f2278a & 112;
        if (i6 != 16 && i6 != 48 && i6 != 80) {
            i6 = this.B & 112;
        }
        if (i6 == 48) {
            return getPaddingTop() - i5;
        }
        if (i6 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i5;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i7 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (iMax < i7) {
            iMax = i7;
        } else {
            int i8 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i9 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i8 < i9) {
                iMax = Math.max(0, iMax - (i9 - i8));
            }
        }
        return paddingTop + iMax;
    }

    public final int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    public final int m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public void n(int i3) {
        getMenuInflater().inflate(i3, getMenu());
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.J.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.R);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.H = false;
        }
        if (!this.H) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.H = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.H = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0297 A[LOOP:0: B:109:0x0295->B:110:0x0297, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b9 A[LOOP:1: B:112:0x02b7->B:113:0x02b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02de A[LOOP:2: B:115:0x02dc->B:116:0x02de, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0330 A[LOOP:3: B:124:0x032e->B:125:0x0330, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        int iQ;
        int iR;
        boolean zU;
        boolean zU2;
        int i8;
        int measuredHeight;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int paddingTop;
        int i14;
        int i15;
        int i16;
        int i17;
        int size;
        int iQ2;
        int i18;
        int size2;
        int i19;
        int size3;
        int i20;
        int i21;
        int size4;
        int i22;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        boolean z5 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i23 = width - paddingRight;
        int[] iArr = this.K;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin = minimumHeight >= 0 ? Math.min(minimumHeight, i7 - i5) : 0;
        if (u(this.f379i)) {
            ImageButton imageButton = this.f379i;
            if (z5) {
                iR = r(imageButton, i23, iArr, iMin);
                iQ = paddingLeft;
                if (u(this.f382m)) {
                    ImageButton imageButton2 = this.f382m;
                    if (z5) {
                        iR = r(imageButton2, iR, iArr, iMin);
                    } else {
                        iQ = q(imageButton2, iQ, iArr, iMin);
                    }
                }
                if (u(this.f377f)) {
                    ActionMenuView actionMenuView = this.f377f;
                    if (z5) {
                        iQ = q(actionMenuView, iQ, iArr, iMin);
                    } else {
                        iR = r(actionMenuView, iR, iArr, iMin);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
                iArr[1] = Math.max(0, currentContentInsetRight - (i23 - iR));
                int iMax = Math.max(iQ, currentContentInsetLeft);
                int iMin2 = Math.min(iR, i23 - currentContentInsetRight);
                if (u(this.f383n)) {
                    View view = this.f383n;
                    if (z5) {
                        iMin2 = r(view, iMin2, iArr, iMin);
                    } else {
                        iMax = q(view, iMax, iArr, iMin);
                    }
                }
                if (u(this.f380j)) {
                    ImageView imageView = this.f380j;
                    if (z5) {
                        iMin2 = r(imageView, iMin2, iArr, iMin);
                    } else {
                        iMax = q(imageView, iMax, iArr, iMin);
                    }
                }
                zU = u(this.g);
                zU2 = u(this.f378h);
                if (zU) {
                    i8 = paddingRight;
                    measuredHeight = 0;
                } else {
                    e eVar = (e) this.g.getLayoutParams();
                    i8 = paddingRight;
                    measuredHeight = this.g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin + 0;
                }
                if (zU2) {
                    i9 = width;
                } else {
                    e eVar2 = (e) this.f378h.getLayoutParams();
                    i9 = width;
                    measuredHeight += this.f378h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin;
                }
                if (!zU || zU2) {
                    TextView textView = !zU ? this.g : this.f378h;
                    TextView textView2 = !zU2 ? this.f378h : this.g;
                    e eVar3 = (e) textView.getLayoutParams();
                    e eVar4 = (e) textView2.getLayoutParams();
                    boolean z6 = (zU && this.g.getMeasuredWidth() > 0) || (zU2 && this.f378h.getMeasuredWidth() > 0);
                    i10 = this.B & 112;
                    i11 = paddingLeft;
                    if (i10 == 48) {
                        i12 = iMax;
                        i13 = iMin;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin + this.f389w;
                    } else if (i10 != 80) {
                        int iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                        int i24 = ((ViewGroup.MarginLayoutParams) eVar3).topMargin;
                        i13 = iMin;
                        int i25 = this.f389w;
                        i12 = iMax;
                        if (iMax2 < i24 + i25) {
                            iMax2 = i24 + i25;
                        } else {
                            int i26 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                            int i27 = ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin;
                            int i28 = this.f390x;
                            if (i26 < i27 + i28) {
                                iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar4).bottomMargin + i28) - i26));
                            }
                        }
                        paddingTop = paddingTop2 + iMax2;
                    } else {
                        i12 = iMax;
                        i13 = iMin;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin) - this.f390x) - measuredHeight;
                    }
                    if (z5) {
                        int i29 = (z6 ? this.f388u : 0) - iArr[1];
                        iMin2 -= Math.max(0, i29);
                        iArr[1] = Math.max(0, -i29);
                        if (zU) {
                            e eVar5 = (e) this.g.getLayoutParams();
                            int measuredWidth = iMin2 - this.g.getMeasuredWidth();
                            int measuredHeight2 = this.g.getMeasuredHeight() + paddingTop;
                            this.g.layout(measuredWidth, paddingTop, iMin2, measuredHeight2);
                            i16 = measuredWidth - this.v;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                        } else {
                            i16 = iMin2;
                        }
                        if (zU2) {
                            int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f378h.getLayoutParams())).topMargin;
                            this.f378h.layout(iMin2 - this.f378h.getMeasuredWidth(), i30, iMin2, this.f378h.getMeasuredHeight() + i30);
                            i17 = iMin2 - this.v;
                        } else {
                            i17 = iMin2;
                        }
                        if (z6) {
                            iMin2 = Math.min(i16, i17);
                        }
                        iMax = i12;
                    } else {
                        int i31 = (z6 ? this.f388u : 0) - iArr[0];
                        int iMax3 = Math.max(0, i31) + i12;
                        iArr[0] = Math.max(0, -i31);
                        if (zU) {
                            e eVar6 = (e) this.g.getLayoutParams();
                            int measuredWidth2 = this.g.getMeasuredWidth() + iMax3;
                            int measuredHeight3 = this.g.getMeasuredHeight() + paddingTop;
                            this.g.layout(iMax3, paddingTop, measuredWidth2, measuredHeight3);
                            i14 = measuredWidth2 + this.v;
                            paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                        } else {
                            i14 = iMax3;
                        }
                        if (zU2) {
                            int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f378h.getLayoutParams())).topMargin;
                            int measuredWidth3 = this.f378h.getMeasuredWidth() + iMax3;
                            this.f378h.layout(iMax3, i32, measuredWidth3, this.f378h.getMeasuredHeight() + i32);
                            i15 = measuredWidth3 + this.v;
                        } else {
                            i15 = iMax3;
                        }
                        iMax = z6 ? Math.max(i14, i15) : iMax3;
                    }
                } else {
                    i11 = paddingLeft;
                    i13 = iMin;
                }
                a(this.I, 3);
                size = this.I.size();
                iQ2 = iMax;
                for (i18 = 0; i18 < size; i18++) {
                    iQ2 = q(this.I.get(i18), iQ2, iArr, i13);
                }
                int i33 = i13;
                a(this.I, 5);
                size2 = this.I.size();
                for (i19 = 0; i19 < size2; i19++) {
                    iMin2 = r(this.I.get(i19), iMin2, iArr, i33);
                }
                a(this.I, 1);
                ArrayList<View> arrayList = this.I;
                int i34 = iArr[0];
                int i35 = iArr[1];
                size3 = arrayList.size();
                int i36 = i34;
                i20 = 0;
                int measuredWidth4 = 0;
                while (i20 < size3) {
                    View view2 = arrayList.get(i20);
                    e eVar7 = (e) view2.getLayoutParams();
                    int i37 = ((ViewGroup.MarginLayoutParams) eVar7).leftMargin - i36;
                    int i38 = ((ViewGroup.MarginLayoutParams) eVar7).rightMargin - i35;
                    int iMax4 = Math.max(0, i37);
                    int iMax5 = Math.max(0, i38);
                    int iMax6 = Math.max(0, -i37);
                    int iMax7 = Math.max(0, -i38);
                    measuredWidth4 += view2.getMeasuredWidth() + iMax4 + iMax5;
                    i20++;
                    i35 = iMax7;
                    i36 = iMax6;
                }
                i21 = ((((i9 - i11) - i8) / 2) + i11) - (measuredWidth4 / 2);
                int i39 = measuredWidth4 + i21;
                if (i21 >= iQ2) {
                    iQ2 = i39 > iMin2 ? i21 - (i39 - iMin2) : i21;
                }
                size4 = this.I.size();
                int iQ3 = iQ2;
                for (i22 = 0; i22 < size4; i22++) {
                    iQ3 = q(this.I.get(i22), iQ3, iArr, i33);
                }
                this.I.clear();
            }
            iQ = q(imageButton, paddingLeft, iArr, iMin);
        } else {
            iQ = paddingLeft;
        }
        iR = i23;
        if (u(this.f382m)) {
        }
        if (u(this.f377f)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i23 - iR));
        int iMax8 = Math.max(iQ, currentContentInsetLeft2);
        int iMin22 = Math.min(iR, i23 - currentContentInsetRight2);
        if (u(this.f383n)) {
        }
        if (u(this.f380j)) {
        }
        zU = u(this.g);
        zU2 = u(this.f378h);
        if (zU) {
        }
        if (zU2) {
        }
        if (zU) {
            if (!zU) {
            }
            if (!zU2) {
            }
            e eVar32 = (e) textView.getLayoutParams();
            e eVar42 = (e) textView2.getLayoutParams();
            if (zU) {
                i10 = this.B & 112;
                i11 = paddingLeft;
                if (i10 == 48) {
                }
                if (z5) {
                }
            } else {
                i10 = this.B & 112;
                i11 = paddingLeft;
                if (i10 == 48) {
                }
                if (z5) {
                }
            }
        }
        a(this.I, 3);
        size = this.I.size();
        iQ2 = iMax8;
        while (i18 < size) {
        }
        int i332 = i13;
        a(this.I, 5);
        size2 = this.I.size();
        while (i19 < size2) {
        }
        a(this.I, 1);
        ArrayList<View> arrayList2 = this.I;
        int i342 = iArr[0];
        int i352 = iArr[1];
        size3 = arrayList2.size();
        int i362 = i342;
        i20 = 0;
        int measuredWidth42 = 0;
        while (i20 < size3) {
        }
        i21 = ((((i9 - i11) - i8) / 2) + i11) - (measuredWidth42 / 2);
        int i392 = measuredWidth42 + i21;
        if (i21 >= iQ2) {
        }
        size4 = this.I.size();
        int iQ32 = iQ2;
        while (i22 < size4) {
        }
        this.I.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i5) {
        int iL;
        int iMax;
        int iCombineMeasuredStates;
        int iL2;
        int iCombineMeasuredStates2;
        int iMax2;
        int iM;
        int[] iArr = this.K;
        boolean zB = g1.b(this);
        boolean z4 = true;
        int i6 = !zB ? 1 : 0;
        if (u(this.f379i)) {
            t(this.f379i, i3, 0, i5, 0, this.t);
            iL = l(this.f379i) + this.f379i.getMeasuredWidth();
            iMax = Math.max(0, m(this.f379i) + this.f379i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f379i.getMeasuredState());
        } else {
            iL = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.f382m)) {
            t(this.f382m, i3, 0, i5, 0, this.t);
            iL = l(this.f382m) + this.f382m.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f382m) + this.f382m.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f382m.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iL) + 0;
        iArr[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - iL);
        if (u(this.f377f)) {
            t(this.f377f, i3, iMax3, i5, 0, this.t);
            iL2 = l(this.f377f) + this.f377f.getMeasuredWidth();
            iMax = Math.max(iMax, m(this.f377f) + this.f377f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f377f.getMeasuredState());
        } else {
            iL2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = Math.max(currentContentInsetEnd, iL2) + iMax3;
        iArr[i6] = Math.max(0, currentContentInsetEnd - iL2);
        if (u(this.f383n)) {
            iMax4 += s(this.f383n, i3, iMax4, i5, 0, iArr);
            iMax = Math.max(iMax, m(this.f383n) + this.f383n.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f383n.getMeasuredState());
        }
        if (u(this.f380j)) {
            iMax4 += s(this.f380j, i3, iMax4, i5, 0, iArr);
            iMax = Math.max(iMax, m(this.f380j) + this.f380j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f380j.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (((e) childAt.getLayoutParams()).f398b == 0 && u(childAt)) {
                iMax4 += s(childAt, i3, iMax4, i5, 0, iArr);
                iMax = Math.max(iMax, m(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i8 = this.f389w + this.f390x;
        int i9 = this.f388u + this.v;
        if (u(this.g)) {
            s(this.g, i3, iMax4 + i9, i5, i8, iArr);
            int iL3 = l(this.g) + this.g.getMeasuredWidth();
            iM = m(this.g) + this.g.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.g.getMeasuredState());
            iMax2 = iL3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            iM = 0;
        }
        if (u(this.f378h)) {
            iMax2 = Math.max(iMax2, s(this.f378h, i3, iMax4 + i9, i5, iM + i8, iArr));
            iM = m(this.f378h) + this.f378h.getMeasuredHeight() + iM;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f378h.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, iM);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax5;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax4 + iMax2, getSuggestedMinimumWidth()), i3, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16);
        if (!this.Q) {
            z4 = false;
            break;
        }
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                z4 = false;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, z4 ? 0 : iResolveSizeAndState2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f3359f);
        ActionMenuView actionMenuView = this.f377f;
        androidx.appcompat.view.menu.e eVar = actionMenuView != null ? actionMenuView.f313u : null;
        int i3 = gVar.f399h;
        if (i3 != 0 && this.P != null && eVar != null && (menuItemFindItem = eVar.findItem(i3)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.f400i) {
            removeCallbacks(this.R);
            post(this.R);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        int i5;
        super.onRtlPropertiesChanged(i3);
        d();
        r0 r0Var = this.f391y;
        boolean z4 = i3 == 1;
        if (z4 == r0Var.g) {
            return;
        }
        r0Var.g = z4;
        if (r0Var.f586h) {
            if (z4) {
                int i6 = r0Var.f583d;
                if (i6 == Integer.MIN_VALUE) {
                    i6 = r0Var.f584e;
                }
                r0Var.f581a = i6;
                i5 = r0Var.c;
                if (i5 == Integer.MIN_VALUE) {
                }
            } else {
                int i7 = r0Var.c;
                if (i7 == Integer.MIN_VALUE) {
                    i7 = r0Var.f584e;
                }
                r0Var.f581a = i7;
                i5 = r0Var.f583d;
                if (i5 == Integer.MIN_VALUE) {
                }
            }
            r0Var.f582b = i5;
        }
        r0Var.f581a = r0Var.f584e;
        i5 = r0Var.f585f;
        r0Var.f582b = i5;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        g gVar2 = new g(super.onSaveInstanceState());
        d dVar = this.P;
        if (dVar != null && (gVar = dVar.g) != null) {
            gVar2.f399h = gVar.f228a;
        }
        gVar2.f400i = p();
        return gVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.G = false;
        }
        if (!this.G) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.G = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.G = false;
        }
        return true;
    }

    public boolean p() {
        ActionMenuView actionMenuView = this.f377f;
        if (actionMenuView != null) {
            androidx.appcompat.widget.c cVar = actionMenuView.f316y;
            if (cVar != null && cVar.m()) {
                return true;
            }
        }
        return false;
    }

    public final int q(View view, int i3, int[] iArr, int i5) {
        e eVar = (e) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i6) + i3;
        iArr[0] = Math.max(0, -i6);
        int iK = k(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iK, iMax + measuredWidth, view.getMeasuredHeight() + iK);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin + iMax;
    }

    public final int r(View view, int i3, int[] iArr, int i5) {
        e eVar = (e) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i3 - Math.max(0, i6);
        iArr[1] = Math.max(0, -i6);
        int iK = k(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iK, iMax, view.getMeasuredHeight() + iK);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    public final int s(View view, int i3, int i5, int i6, int i7, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i8 = marginLayoutParams.leftMargin - iArr[0];
        int i9 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i9) + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        iArr[1] = Math.max(0, -i9);
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + iMax + i5, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setCollapseContentDescription(int i3) {
        setCollapseContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        ImageButton imageButton = this.f382m;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i3) {
        setCollapseIcon(e.a.b(getContext(), i3));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f382m.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f382m;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f381k);
            }
        }
    }

    public void setCollapsible(boolean z4) {
        this.Q = z4;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.A) {
            this.A = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f392z) {
            this.f392z = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i3) {
        setLogo(e.a.b(getContext(), i3));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f380j == null) {
                this.f380j = new n(getContext(), null, 0);
            }
            if (!o(this.f380j)) {
                b(this.f380j, true);
            }
        } else {
            ImageView imageView = this.f380j;
            if (imageView != null && o(imageView)) {
                removeView(this.f380j);
                this.J.remove(this.f380j);
            }
        }
        ImageView imageView2 = this.f380j;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i3) {
        setLogoDescription(getContext().getText(i3));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f380j == null) {
            this.f380j = new n(getContext(), null, 0);
        }
        ImageView imageView = this.f380j;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i3) {
        setNavigationContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f379i;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i3) {
        setNavigationIcon(e.a.b(getContext(), i3));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.f379i)) {
                b(this.f379i, true);
            }
        } else {
            ImageButton imageButton = this.f379i;
            if (imageButton != null && o(imageButton)) {
                removeView(this.f379i);
                this.J.remove(this.f379i);
            }
        }
        ImageButton imageButton2 = this.f379i;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f379i.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.L = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f377f.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i3) {
        if (this.f384p != i3) {
            this.f384p = i3;
            if (i3 == 0) {
                this.o = getContext();
            } else {
                this.o = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setSubtitle(int i3) {
        setSubtitle(getContext().getText(i3));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f378h;
            if (textView != null && o(textView)) {
                removeView(this.f378h);
                this.J.remove(this.f378h);
            }
        } else {
            if (this.f378h == null) {
                Context context = getContext();
                b0 b0Var = new b0(context, null);
                this.f378h = b0Var;
                b0Var.setSingleLine();
                this.f378h.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f386r;
                if (i3 != 0) {
                    this.f378h.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.F;
                if (colorStateList != null) {
                    this.f378h.setTextColor(colorStateList);
                }
            }
            if (!o(this.f378h)) {
                b(this.f378h, true);
            }
        }
        TextView textView2 = this.f378h;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.D = charSequence;
    }

    public void setSubtitleTextColor(int i3) {
        setSubtitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.F = colorStateList;
        TextView textView = this.f378h;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i3) {
        setTitle(getContext().getText(i3));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.g;
            if (textView != null && o(textView)) {
                removeView(this.g);
                this.J.remove(this.g);
            }
        } else {
            if (this.g == null) {
                Context context = getContext();
                b0 b0Var = new b0(context, null);
                this.g = b0Var;
                b0Var.setSingleLine();
                this.g.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f385q;
                if (i3 != 0) {
                    this.g.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.E;
                if (colorStateList != null) {
                    this.g.setTextColor(colorStateList);
                }
            }
            if (!o(this.g)) {
                b(this.g, true);
            }
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.C = charSequence;
    }

    public void setTitleMarginBottom(int i3) {
        this.f390x = i3;
        requestLayout();
    }

    public void setTitleMarginEnd(int i3) {
        this.v = i3;
        requestLayout();
    }

    public void setTitleMarginStart(int i3) {
        this.f388u = i3;
        requestLayout();
    }

    public void setTitleMarginTop(int i3) {
        this.f389w = i3;
        requestLayout();
    }

    public void setTitleTextColor(int i3) {
        setTitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.E = colorStateList;
        TextView textView = this.g;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public final void t(View view, int i3, int i5, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i8 >= 0) {
            if (mode != 0) {
                i8 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i8);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public boolean v() {
        ActionMenuView actionMenuView = this.f377f;
        if (actionMenuView != null) {
            androidx.appcompat.widget.c cVar = actionMenuView.f316y;
            if (cVar != null && cVar.n()) {
                return true;
            }
        }
        return false;
    }
}
