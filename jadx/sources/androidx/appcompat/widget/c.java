package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import com.magicalstory.game2048.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.appcompat.view.menu.a {
    public RunnableC0003c A;
    public b B;
    public final f C;
    public int D;
    public d o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f438r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f439s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f440u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f441w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SparseBooleanArray f442x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public e f443y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public a f444z;

    public class a extends androidx.appcompat.view.menu.h {
        public a(Context context, androidx.appcompat.view.menu.l lVar, View view) {
            super(context, lVar, view, false, R.attr.actionOverflowMenuStyle, 0);
            if (!lVar.A.g()) {
                View view2 = c.this.o;
                this.f253f = view2 == null ? (View) c.this.f171m : view2;
            }
            d(c.this.C);
        }

        @Override // androidx.appcompat.view.menu.h
        public void c() {
            c cVar = c.this;
            cVar.f444z = null;
            cVar.D = 0;
            super.c();
        }
    }

    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    public class RunnableC0003c implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public e f447f;

        public RunnableC0003c(e eVar) {
            this.f447f = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.a aVar;
            androidx.appcompat.view.menu.e eVar = c.this.f167h;
            if (eVar != null && (aVar = eVar.f211e) != null) {
                aVar.b(eVar);
            }
            View view = (View) c.this.f171m;
            if (view != null && view.getWindowToken() != null && this.f447f.f()) {
                c.this.f443y = this.f447f;
            }
            c.this.A = null;
        }
    }

    public class d extends n implements ActionMenuView.a {

        public class a extends j0 {
            public a(View view, c cVar) {
                super(view);
            }

            @Override // androidx.appcompat.widget.j0
            public i.f b() {
                e eVar = c.this.f443y;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // androidx.appcompat.widget.j0
            public boolean c() {
                c.this.n();
                return true;
            }

            @Override // androidx.appcompat.widget.j0
            public boolean d() {
                c cVar = c.this;
                if (cVar.A != null) {
                    return false;
                }
                cVar.k();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            c1.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.n();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i3, int i5, int i6, int i7) {
            boolean frame = super.setFrame(i3, i5, i6, i7);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    public class e extends androidx.appcompat.view.menu.h {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z4) {
            super(context, eVar, view, z4, R.attr.actionOverflowMenuStyle, 0);
            this.g = 8388613;
            d(c.this.C);
        }

        @Override // androidx.appcompat.view.menu.h
        public void c() {
            androidx.appcompat.view.menu.e eVar = c.this.f167h;
            if (eVar != null) {
                eVar.c(true);
            }
            c.this.f443y = null;
            super.c();
        }
    }

    public class f implements i.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z4) {
            if (eVar instanceof androidx.appcompat.view.menu.l) {
                eVar.k().c(false);
            }
            i.a aVar = c.this.f169j;
            if (aVar != null) {
                aVar.b(eVar, z4);
            }
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            c cVar = c.this;
            if (eVar == cVar.f167h) {
                return false;
            }
            cVar.D = ((androidx.appcompat.view.menu.l) eVar).A.f228a;
            i.a aVar = cVar.f169j;
            if (aVar != null) {
                return aVar.c(eVar);
            }
            return false;
        }
    }

    public c(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
        this.f442x = new SparseBooleanArray();
        this.C = new f();
    }

    public boolean a() {
        return k() | l();
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(androidx.appcompat.view.menu.e eVar, boolean z4) {
        a();
        i.a aVar = this.f169j;
        if (aVar != null) {
            aVar.b(eVar, z4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View c(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.f()) {
            j.a aVar = view instanceof j.a ? (j.a) view : (j.a) this.f168i.inflate(this.l, viewGroup, false);
            aVar.d(gVar, 0);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f171m);
            if (this.B == null) {
                this.B = new b();
            }
            actionMenuItemView.setPopupCallback(this.B);
            actionView = (View) aVar;
        }
        actionView.setVisibility(gVar.C ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean d() {
        ArrayList<androidx.appcompat.view.menu.g> arrayListL;
        int size;
        int i3;
        boolean z4;
        androidx.appcompat.view.menu.e eVar = this.f167h;
        if (eVar != null) {
            arrayListL = eVar.l();
            size = arrayListL.size();
        } else {
            arrayListL = null;
            size = 0;
        }
        int i5 = this.v;
        int i6 = this.f440u;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f171m;
        int i7 = 0;
        boolean z5 = false;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i3 = 2;
            z4 = true;
            if (i7 >= size) {
                break;
            }
            androidx.appcompat.view.menu.g gVar = arrayListL.get(i7);
            int i10 = gVar.f246y;
            if ((i10 & 2) == 2) {
                i9++;
            } else if ((i10 & 1) == 1) {
                i8++;
            } else {
                z5 = true;
            }
            if (this.f441w && gVar.C) {
                i5 = 0;
            }
            i7++;
        }
        if (this.f438r && (z5 || i8 + i9 > i5)) {
            i5--;
        }
        int i11 = i5 - i9;
        SparseBooleanArray sparseBooleanArray = this.f442x;
        sparseBooleanArray.clear();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            androidx.appcompat.view.menu.g gVar2 = arrayListL.get(i12);
            int i14 = gVar2.f246y;
            if ((i14 & 2) == i3) {
                View viewC = c(gVar2, null, viewGroup);
                viewC.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewC.getMeasuredWidth();
                i6 -= measuredWidth;
                if (i13 == 0) {
                    i13 = measuredWidth;
                }
                int i15 = gVar2.f229b;
                if (i15 != 0) {
                    sparseBooleanArray.put(i15, z4);
                }
                gVar2.k(z4);
            } else if ((i14 & 1) == z4) {
                int i16 = gVar2.f229b;
                boolean z6 = sparseBooleanArray.get(i16);
                boolean z7 = (i11 > 0 || z6) && i6 > 0;
                if (z7) {
                    View viewC2 = c(gVar2, null, viewGroup);
                    viewC2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewC2.getMeasuredWidth();
                    i6 -= measuredWidth2;
                    if (i13 == 0) {
                        i13 = measuredWidth2;
                    }
                    z7 &= i6 + i13 > 0;
                }
                if (z7 && i16 != 0) {
                    sparseBooleanArray.put(i16, true);
                } else if (z6) {
                    sparseBooleanArray.put(i16, false);
                    for (int i17 = 0; i17 < i12; i17++) {
                        androidx.appcompat.view.menu.g gVar3 = arrayListL.get(i17);
                        if (gVar3.f229b == i16) {
                            if (gVar3.g()) {
                                i11++;
                            }
                            gVar3.k(false);
                        }
                    }
                }
                if (z7) {
                    i11--;
                }
                gVar2.k(z7);
            } else {
                gVar2.k(false);
                i12++;
                i3 = 2;
                z4 = true;
            }
            i12++;
            i3 = 2;
            z4 = true;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void e(Context context, androidx.appcompat.view.menu.e eVar) {
        this.g = context;
        LayoutInflater.from(context);
        this.f167h = eVar;
        Resources resources = context.getResources();
        if (!this.f439s) {
            this.f438r = true;
        }
        int i3 = 2;
        this.t = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i5 > 600 || ((i5 > 960 && i6 > 720) || (i5 > 720 && i6 > 960))) {
            i3 = 5;
        } else if (i5 >= 500 || ((i5 > 640 && i6 > 480) || (i5 > 480 && i6 > 640))) {
            i3 = 4;
        } else if (i5 >= 360) {
            i3 = 3;
        }
        this.v = i3;
        int measuredWidth = this.t;
        if (this.f438r) {
            if (this.o == null) {
                d dVar = new d(this.f166f);
                this.o = dVar;
                if (this.f437q) {
                    dVar.setImageDrawable(this.f436p);
                    this.f436p = null;
                    this.f437q = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.o.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.o.getMeasuredWidth();
        } else {
            this.o = null;
        }
        this.f440u = measuredWidth;
        float f5 = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.i
    public boolean i(androidx.appcompat.view.menu.l lVar) {
        boolean z4 = false;
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.l lVar2 = lVar;
        while (true) {
            androidx.appcompat.view.menu.e eVar = lVar2.f276z;
            if (eVar == this.f167h) {
                break;
            }
            lVar2 = (androidx.appcompat.view.menu.l) eVar;
        }
        androidx.appcompat.view.menu.g gVar = lVar2.A;
        ViewGroup viewGroup = (ViewGroup) this.f171m;
        View view = null;
        view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i3);
                if ((childAt instanceof j.a) && ((j.a) childAt).getItemData() == gVar) {
                    view = childAt;
                    break;
                }
                i3++;
            }
        }
        if (view == null) {
            return false;
        }
        this.D = lVar.A.f228a;
        int size = lVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                break;
            }
            MenuItem item = lVar.getItem(i5);
            if (item.isVisible() && item.getIcon() != null) {
                z4 = true;
                break;
            }
            i5++;
        }
        a aVar = new a(this.g, lVar, view);
        this.f444z = aVar;
        aVar.f254h = z4;
        i.d dVar = aVar.f256j;
        if (dVar != null) {
            dVar.o(z4);
        }
        if (!this.f444z.f()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
        i.a aVar2 = this.f169j;
        if (aVar2 != null) {
            aVar2.c(lVar);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.i
    public void j(boolean z4) {
        int i3;
        boolean z5;
        ViewGroup viewGroup = (ViewGroup) this.f171m;
        ArrayList<androidx.appcompat.view.menu.g> arrayList = null;
        boolean z6 = false;
        if (viewGroup != null) {
            androidx.appcompat.view.menu.e eVar = this.f167h;
            if (eVar != null) {
                eVar.i();
                ArrayList<androidx.appcompat.view.menu.g> arrayListL = this.f167h.l();
                int size = arrayListL.size();
                i3 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    androidx.appcompat.view.menu.g gVar = arrayListL.get(i5);
                    if (gVar.g()) {
                        View childAt = viewGroup.getChildAt(i3);
                        androidx.appcompat.view.menu.g itemData = childAt instanceof j.a ? ((j.a) childAt).getItemData() : null;
                        View viewC = c(gVar, childAt, viewGroup);
                        if (gVar != itemData) {
                            viewC.setPressed(false);
                            viewC.jumpDrawablesToCurrentState();
                        }
                        if (viewC != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewC.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewC);
                            }
                            ((ViewGroup) this.f171m).addView(viewC, i3);
                        }
                        i3++;
                    }
                }
            } else {
                i3 = 0;
            }
            while (i3 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i3) == this.o) {
                    z5 = false;
                } else {
                    viewGroup.removeViewAt(i3);
                    z5 = true;
                }
                if (!z5) {
                    i3++;
                }
            }
        }
        ((View) this.f171m).requestLayout();
        androidx.appcompat.view.menu.e eVar2 = this.f167h;
        if (eVar2 != null) {
            eVar2.i();
            ArrayList<androidx.appcompat.view.menu.g> arrayList2 = eVar2.f214i;
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                g0.b bVar = arrayList2.get(i6).A;
            }
        }
        androidx.appcompat.view.menu.e eVar3 = this.f167h;
        if (eVar3 != null) {
            eVar3.i();
            arrayList = eVar3.f215j;
        }
        if (this.f438r && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z6 = !arrayList.get(0).C;
            } else if (size3 > 0) {
                z6 = true;
            }
        }
        d dVar = this.o;
        if (z6) {
            if (dVar == null) {
                this.o = new d(this.f166f);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.o.getParent();
            if (viewGroup3 != this.f171m) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.o);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f171m;
                d dVar2 = this.o;
                ActionMenuView.c cVarGenerateDefaultLayoutParams = actionMenuView.generateDefaultLayoutParams();
                cVarGenerateDefaultLayoutParams.f318a = true;
                actionMenuView.addView(dVar2, cVarGenerateDefaultLayoutParams);
            }
        } else if (dVar != null) {
            Object parent = dVar.getParent();
            Object obj = this.f171m;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.o);
            }
        }
        ((ActionMenuView) this.f171m).setOverflowReserved(this.f438r);
    }

    public boolean k() {
        Object obj;
        RunnableC0003c runnableC0003c = this.A;
        if (runnableC0003c != null && (obj = this.f171m) != null) {
            ((View) obj).removeCallbacks(runnableC0003c);
            this.A = null;
            return true;
        }
        e eVar = this.f443y;
        if (eVar == null) {
            return false;
        }
        if (eVar.b()) {
            eVar.f256j.dismiss();
        }
        return true;
    }

    public boolean l() {
        a aVar = this.f444z;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b()) {
            return true;
        }
        aVar.f256j.dismiss();
        return true;
    }

    public boolean m() {
        e eVar = this.f443y;
        return eVar != null && eVar.b();
    }

    public boolean n() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f438r || m() || (eVar = this.f167h) == null || this.f171m == null || this.A != null) {
            return false;
        }
        eVar.i();
        if (eVar.f215j.isEmpty()) {
            return false;
        }
        RunnableC0003c runnableC0003c = new RunnableC0003c(new e(this.g, this.f167h, this.o, true));
        this.A = runnableC0003c;
        ((View) this.f171m).post(runnableC0003c);
        return true;
    }
}
