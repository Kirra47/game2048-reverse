package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class m0 implements i.f {
    public static Method E;
    public static Method F;
    public static Method G;
    public Rect B;
    public boolean C;
    public PopupWindow D;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f543f;
    public ListAdapter g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h0 f544h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f547k;
    public int l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f549n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f550p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public DataSetObserver f553s;
    public View t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AdapterView.OnItemClickListener f554u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Handler f558z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f545i = -2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f546j = -2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f548m = 1002;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f551q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f552r = Integer.MAX_VALUE;
    public final e v = new e();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f555w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f556x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a f557y = new a();
    public final Rect A = new Rect();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h0 h0Var = m0.this.f544h;
            if (h0Var != null) {
                h0Var.setListSelectionHidden(true);
                h0Var.requestLayout();
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (m0.this.c()) {
                m0.this.a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            m0.this.dismiss();
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i3, int i5, int i6) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i3) {
            if (i3 == 1) {
                if ((m0.this.D.getInputMethodMode() == 2) || m0.this.D.getContentView() == null) {
                    return;
                }
                m0 m0Var = m0.this;
                m0Var.f558z.removeCallbacks(m0Var.v);
                m0.this.v.run();
            }
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x4 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = m0.this.D) != null && popupWindow.isShowing() && x4 >= 0 && x4 < m0.this.D.getWidth() && y4 >= 0 && y4 < m0.this.D.getHeight()) {
                m0 m0Var = m0.this;
                m0Var.f558z.postDelayed(m0Var.v, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            m0 m0Var2 = m0.this;
            m0Var2.f558z.removeCallbacks(m0Var2.v);
            return false;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h0 h0Var = m0.this.f544h;
            if (h0Var != null) {
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                if (!h0Var.isAttachedToWindow() || m0.this.f544h.getCount() <= m0.this.f544h.getChildCount()) {
                    return;
                }
                int childCount = m0.this.f544h.getChildCount();
                m0 m0Var = m0.this;
                if (childCount <= m0Var.f552r) {
                    m0Var.D.setInputMethodMode(2);
                    m0.this.a();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                E = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                G = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                F = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public m0(Context context, AttributeSet attributeSet, int i3, int i5) {
        this.f543f = context;
        this.f558z = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.f4094s, i3, i5);
        this.f547k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.l = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f549n = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        p pVar = new p(context, attributeSet, i3, i5);
        this.D = pVar;
        pVar.setInputMethodMode(1);
    }

    @Override // i.f
    public void a() {
        int i3;
        int maxAvailableHeight;
        int i5;
        int paddingBottom;
        h0 h0Var;
        if (this.f544h == null) {
            h0 h0VarQ = q(this.f543f, !this.C);
            this.f544h = h0VarQ;
            h0VarQ.setAdapter(this.g);
            this.f544h.setOnItemClickListener(this.f554u);
            this.f544h.setFocusable(true);
            this.f544h.setFocusableInTouchMode(true);
            this.f544h.setOnItemSelectedListener(new l0(this));
            this.f544h.setOnScrollListener(this.f556x);
            this.D.setContentView(this.f544h);
        }
        Drawable background = this.D.getBackground();
        if (background != null) {
            background.getPadding(this.A);
            Rect rect = this.A;
            int i6 = rect.top;
            i3 = rect.bottom + i6;
            if (!this.f549n) {
                this.l = -i6;
            }
        } else {
            this.A.setEmpty();
            i3 = 0;
        }
        boolean z4 = this.D.getInputMethodMode() == 2;
        View view = this.t;
        int i7 = this.l;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = F;
            if (method != null) {
                try {
                    maxAvailableHeight = ((Integer) method.invoke(this.D, view, Integer.valueOf(i7), Boolean.valueOf(z4))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                    maxAvailableHeight = this.D.getMaxAvailableHeight(view, i7);
                }
            } else {
                maxAvailableHeight = this.D.getMaxAvailableHeight(view, i7);
            }
        } else {
            maxAvailableHeight = this.D.getMaxAvailableHeight(view, i7, z4);
        }
        if (this.f545i == -1) {
            paddingBottom = maxAvailableHeight + i3;
        } else {
            int i8 = this.f546j;
            if (i8 != -2) {
                i5 = 1073741824;
                if (i8 == -1) {
                    int i9 = this.f543f.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.A;
                    i8 = i9 - (rect2.left + rect2.right);
                }
            } else {
                int i10 = this.f543f.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.A;
                i8 = i10 - (rect3.left + rect3.right);
                i5 = Integer.MIN_VALUE;
            }
            int iA = this.f544h.a(View.MeasureSpec.makeMeasureSpec(i8, i5), maxAvailableHeight - 0, -1);
            paddingBottom = iA + (iA > 0 ? this.f544h.getPaddingBottom() + this.f544h.getPaddingTop() + i3 + 0 : 0);
        }
        boolean z5 = this.D.getInputMethodMode() == 2;
        j0.e.b(this.D, this.f548m);
        if (this.D.isShowing()) {
            View view2 = this.t;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            if (view2.isAttachedToWindow()) {
                int width = this.f546j;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.t.getWidth();
                }
                int i11 = this.f545i;
                if (i11 == -1) {
                    if (!z5) {
                        paddingBottom = -1;
                    }
                    if (z5) {
                        this.D.setWidth(this.f546j == -1 ? -1 : 0);
                        this.D.setHeight(0);
                    } else {
                        this.D.setWidth(this.f546j == -1 ? -1 : 0);
                        this.D.setHeight(-1);
                    }
                } else if (i11 != -2) {
                    paddingBottom = i11;
                }
                this.D.setOutsideTouchable(true);
                this.D.update(this.t, this.f547k, this.l, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f546j;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.t.getWidth();
        }
        int i12 = this.f545i;
        if (i12 == -1) {
            paddingBottom = -1;
        } else if (i12 != -2) {
            paddingBottom = i12;
        }
        this.D.setWidth(width2);
        this.D.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = E;
            if (method2 != null) {
                try {
                    method2.invoke(this.D, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            this.D.setIsClippedToScreen(true);
        }
        this.D.setOutsideTouchable(true);
        this.D.setTouchInterceptor(this.f555w);
        if (this.f550p) {
            j0.e.a(this.D, this.o);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = G;
            if (method3 != null) {
                try {
                    method3.invoke(this.D, this.B);
                } catch (Exception e5) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e5);
                }
            }
        } else {
            this.D.setEpicenterBounds(this.B);
        }
        this.D.showAsDropDown(this.t, this.f547k, this.l, this.f551q);
        this.f544h.setSelection(-1);
        if ((!this.C || this.f544h.isInTouchMode()) && (h0Var = this.f544h) != null) {
            h0Var.setListSelectionHidden(true);
            h0Var.requestLayout();
        }
        if (this.C) {
            return;
        }
        this.f558z.post(this.f557y);
    }

    @Override // i.f
    public boolean c() {
        return this.D.isShowing();
    }

    public void d(int i3) {
        this.f547k = i3;
    }

    @Override // i.f
    public void dismiss() {
        this.D.dismiss();
        this.D.setContentView(null);
        this.f544h = null;
        this.f558z.removeCallbacks(this.v);
    }

    public int e() {
        return this.f547k;
    }

    public int g() {
        if (this.f549n) {
            return this.l;
        }
        return 0;
    }

    public Drawable i() {
        return this.D.getBackground();
    }

    @Override // i.f
    public ListView k() {
        return this.f544h;
    }

    public void m(Drawable drawable) {
        this.D.setBackgroundDrawable(drawable);
    }

    public void n(int i3) {
        this.l = i3;
        this.f549n = true;
    }

    public void o(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f553s;
        if (dataSetObserver == null) {
            this.f553s = new b();
        } else {
            ListAdapter listAdapter2 = this.g;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.g = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f553s);
        }
        h0 h0Var = this.f544h;
        if (h0Var != null) {
            h0Var.setAdapter(this.g);
        }
    }

    public h0 q(Context context, boolean z4) {
        return new h0(context, z4);
    }

    public void r(int i3) {
        Drawable background = this.D.getBackground();
        if (background == null) {
            this.f546j = i3;
            return;
        }
        background.getPadding(this.A);
        Rect rect = this.A;
        this.f546j = rect.left + rect.right + i3;
    }

    public void s(boolean z4) {
        this.C = z4;
        this.D.setFocusable(z4);
    }
}
