package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0002a f405f;
    public final Context g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ActionMenuView f406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g0.q f409k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f410m;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    public class C0002a implements g0.r {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f411f = false;
        public int g;

        public C0002a() {
        }

        @Override // g0.r
        public void h(View view) {
            if (this.f411f) {
                return;
            }
            a aVar = a.this;
            aVar.f409k = null;
            a.super.setVisibility(this.g);
        }

        @Override // g0.r
        public void k(View view) {
            a.super.setVisibility(0);
            this.f411f = false;
        }

        @Override // g0.r
        public void m(View view) {
            this.f411f = true;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f405f = new C0002a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.g = context;
        } else {
            this.g = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public int c(View view, int i3, int i5, int i6) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), i5);
        return Math.max(0, (i3 - view.getMeasuredWidth()) - i6);
    }

    public int d(View view, int i3, int i5, int i6, boolean z4) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i7 = ((i6 - measuredHeight) / 2) + i5;
        if (z4) {
            view.layout(i3 - measuredWidth, i7, i3, measuredHeight + i7);
        } else {
            view.layout(i3, i7, i3 + measuredWidth, measuredHeight + i7);
        }
        return z4 ? -measuredWidth : measuredWidth;
    }

    public g0.q e(int i3, long j3) {
        g0.q qVar = this.f409k;
        if (qVar != null) {
            qVar.b();
        }
        if (i3 != 0) {
            g0.q qVarB = g0.o.b(this);
            qVarB.a(0.0f);
            qVarB.c(j3);
            C0002a c0002a = this.f405f;
            a.this.f409k = qVarB;
            c0002a.g = i3;
            View view = qVarB.f2942a.get();
            if (view != null) {
                qVarB.e(view, c0002a);
            }
            return qVarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        g0.q qVarB2 = g0.o.b(this);
        qVarB2.a(1.0f);
        qVarB2.c(j3);
        C0002a c0002a2 = this.f405f;
        a.this.f409k = qVarB2;
        c0002a2.g = i3;
        View view2 = qVarB2.f2942a.get();
        if (view2 != null) {
            qVarB2.e(view2, c0002a2);
        }
        return qVarB2;
    }

    public int getAnimatedVisibility() {
        return this.f409k != null ? this.f405f.g : getVisibility();
    }

    public int getContentHeight() {
        return this.f408j;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, v2.e.f4084f, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f407i;
        if (cVar != null) {
            Configuration configuration2 = cVar.g.getResources().getConfiguration();
            int i3 = configuration2.screenWidthDp;
            int i5 = configuration2.screenHeightDp;
            cVar.v = (configuration2.smallestScreenWidthDp > 600 || i3 > 600 || (i3 > 960 && i5 > 720) || (i3 > 720 && i5 > 960)) ? 5 : (i3 >= 500 || (i3 > 640 && i5 > 480) || (i3 > 480 && i5 > 640)) ? 4 : i3 >= 360 ? 3 : 2;
            androidx.appcompat.view.menu.e eVar = cVar.f167h;
            if (eVar != null) {
                eVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f410m = false;
        }
        if (!this.f410m) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f410m = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f410m = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.l = false;
        }
        if (!this.l) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.l = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.l = false;
        }
        return true;
    }

    public void setContentHeight(int i3) {
        this.f408j = i3;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        if (i3 != getVisibility()) {
            g0.q qVar = this.f409k;
            if (qVar != null) {
                qVar.b();
            }
            super.setVisibility(i3);
        }
    }
}
