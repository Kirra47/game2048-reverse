package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.magicalstory.game2048.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class d1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static d1 o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static d1 f465p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f466f;
    public final CharSequence g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Runnable f468i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f469j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f470k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e1 f471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f472n;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d1.this.d(false);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d1.this.b();
        }
    }

    public d1(View view, CharSequence charSequence) {
        this.f466f = view;
        this.g = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = g0.p.f2955a;
        this.f467h = Build.VERSION.SDK_INT >= 28 ? viewConfiguration.getScaledHoverSlop() : viewConfiguration.getScaledTouchSlop() / 2;
        a();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void c(d1 d1Var) {
        d1 d1Var2 = o;
        if (d1Var2 != null) {
            d1Var2.f466f.removeCallbacks(d1Var2.f468i);
        }
        o = d1Var;
        if (d1Var != null) {
            d1Var.f466f.postDelayed(d1Var.f468i, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        this.f470k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
    }

    public void b() {
        if (f465p == this) {
            f465p = null;
            e1 e1Var = this.f471m;
            if (e1Var != null) {
                e1Var.a();
                this.f471m = null;
                a();
                this.f466f.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (o == this) {
            c(null);
        }
        this.f466f.removeCallbacks(this.f469j);
    }

    public void d(boolean z4) {
        int height;
        int i3;
        long longPressTimeout;
        View view = this.f466f;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        if (view.isAttachedToWindow()) {
            c(null);
            d1 d1Var = f465p;
            if (d1Var != null) {
                d1Var.b();
            }
            f465p = this;
            this.f472n = z4;
            e1 e1Var = new e1(this.f466f.getContext());
            this.f471m = e1Var;
            View view2 = this.f466f;
            int width = this.f470k;
            int i5 = this.l;
            boolean z5 = this.f472n;
            CharSequence charSequence = this.g;
            if (e1Var.f481b.getParent() != null) {
                e1Var.a();
            }
            e1Var.c.setText(charSequence);
            WindowManager.LayoutParams layoutParams = e1Var.f482d;
            layoutParams.token = view2.getApplicationWindowToken();
            int dimensionPixelOffset = e1Var.f480a.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view2.getWidth() < dimensionPixelOffset) {
                width = view2.getWidth() / 2;
            }
            if (view2.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = e1Var.f480a.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i5 + dimensionPixelOffset2;
                i3 = i5 - dimensionPixelOffset2;
            } else {
                height = view2.getHeight();
                i3 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = e1Var.f480a.getResources().getDimensionPixelOffset(z5 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view2.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context = view2.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    }
                    if (context instanceof Activity) {
                        rootView = ((Activity) context).getWindow().getDecorView();
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
            } else {
                rootView.getWindowVisibleDisplayFrame(e1Var.f483e);
                Rect rect = e1Var.f483e;
                if (rect.left < 0 && rect.top < 0) {
                    Resources resources = e1Var.f480a.getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    e1Var.f483e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(e1Var.g);
                view2.getLocationOnScreen(e1Var.f484f);
                int[] iArr = e1Var.f484f;
                int i6 = iArr[0];
                int[] iArr2 = e1Var.g;
                iArr[0] = i6 - iArr2[0];
                iArr[1] = iArr[1] - iArr2[1];
                layoutParams.x = (iArr[0] + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                e1Var.f481b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = e1Var.f481b.getMeasuredHeight();
                int[] iArr3 = e1Var.f484f;
                int i7 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
                int i8 = iArr3[1] + height + dimensionPixelOffset3;
                if (!z5 ? measuredHeight + i8 <= e1Var.f483e.height() : i7 < 0) {
                    layoutParams.y = i7;
                } else {
                    layoutParams.y = i8;
                }
            }
            ((WindowManager) e1Var.f480a.getSystemService("window")).addView(e1Var.f481b, e1Var.f482d);
            this.f466f.addOnAttachStateChangeListener(this);
            if (this.f472n) {
                longPressTimeout = 2500;
            } else {
                longPressTimeout = ((this.f466f.getWindowSystemUiVisibility() & 1) == 1 ? 3000L : 15000L) - ((long) ViewConfiguration.getLongPressTimeout());
            }
            this.f466f.removeCallbacks(this.f469j);
            this.f466f.postDelayed(this.f469j, longPressTimeout);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        boolean z4;
        if (this.f471m != null && this.f472n) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f466f.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                a();
                b();
            }
        } else if (this.f466f.isEnabled() && this.f471m == null) {
            int x4 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            if (Math.abs(x4 - this.f470k) > this.f467h || Math.abs(y4 - this.l) > this.f467h) {
                this.f470k = x4;
                this.l = y4;
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                c(this);
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f470k = view.getWidth() / 2;
        this.l = view.getHeight() / 2;
        d(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
