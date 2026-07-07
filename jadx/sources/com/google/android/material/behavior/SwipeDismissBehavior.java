package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.h;
import com.google.android.material.snackbar.i;
import g0.o;
import g0.q;
import h0.b;
import java.util.Objects;
import java.util.WeakHashMap;
import m0.c;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0.c f1786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f1787b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1788d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1789e = 0.5f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1790f = 0.0f;
    public float g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c.AbstractC0070c f1791h = new a();

    public class a extends c.AbstractC0070c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1793b = -1;

        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
        @Override // m0.c.AbstractC0070c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int a(View view, int i3, int i5) {
            int width;
            int width2;
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            boolean z4 = view.getLayoutDirection() == 1;
            int i6 = SwipeDismissBehavior.this.f1788d;
            if (i6 == 0) {
                if (z4) {
                    width = this.f1792a - view.getWidth();
                    width2 = this.f1792a;
                } else {
                    width = this.f1792a;
                    width2 = view.getWidth() + width;
                }
            } else if (i6 != 1) {
                width = this.f1792a - view.getWidth();
                width2 = view.getWidth() + this.f1792a;
            } else if (z4) {
            }
            return Math.min(Math.max(width, i3), width2);
        }

        @Override // m0.c.AbstractC0070c
        public int b(View view, int i3, int i5) {
            return view.getTop();
        }

        @Override // m0.c.AbstractC0070c
        public int c(View view) {
            return view.getWidth();
        }

        @Override // m0.c.AbstractC0070c
        public void e(View view, int i3) {
            this.f1793b = i3;
            this.f1792a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // m0.c.AbstractC0070c
        public void f(int i3) {
            b bVar = SwipeDismissBehavior.this.f1787b;
            if (bVar != null) {
                h hVar = (h) bVar;
                Objects.requireNonNull(hVar);
                if (i3 == 0) {
                    i.b().f(hVar.f2085a.f2060m);
                } else if (i3 == 1 || i3 == 2) {
                    i.b().e(hVar.f2085a.f2060m);
                }
            }
        }

        @Override // m0.c.AbstractC0070c
        public void g(View view, int i3, int i5, int i6, int i7) {
            float width = (view.getWidth() * SwipeDismissBehavior.this.f1790f) + this.f1792a;
            float width2 = (view.getWidth() * SwipeDismissBehavior.this.g) + this.f1792a;
            float f5 = i3;
            if (f5 <= width) {
                view.setAlpha(1.0f);
            } else if (f5 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.t(0.0f, 1.0f - ((f5 - width) / (width2 - width)), 1.0f));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
        @Override // m0.c.AbstractC0070c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void h(View view, float f5, float f6) {
            boolean z4;
            int i3;
            b bVar;
            this.f1793b = -1;
            int width = view.getWidth();
            boolean z5 = false;
            if (f5 != 0.0f) {
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                boolean z6 = view.getLayoutDirection() == 1;
                int i5 = SwipeDismissBehavior.this.f1788d;
                z4 = i5 == 2 || (i5 != 0 ? !(i5 != 1 || (!z6 ? f5 < 0.0f : f5 > 0.0f)) : !(!z6 ? f5 > 0.0f : f5 < 0.0f));
            } else {
                if (Math.abs(view.getLeft() - this.f1792a) >= Math.round(view.getWidth() * SwipeDismissBehavior.this.f1789e)) {
                }
            }
            if (z4) {
                int left = view.getLeft();
                int i6 = this.f1792a;
                i3 = left < i6 ? i6 - width : i6 + width;
                z5 = true;
            } else {
                i3 = this.f1792a;
            }
            if (SwipeDismissBehavior.this.f1786a.t(i3, view.getTop())) {
                c cVar = new c(view, z5);
                WeakHashMap<View, q> weakHashMap2 = o.f2931a;
                view.postOnAnimation(cVar);
            } else {
                if (!z5 || (bVar = SwipeDismissBehavior.this.f1787b) == null) {
                    return;
                }
                ((h) bVar).a(view);
            }
        }

        @Override // m0.c.AbstractC0070c
        public boolean i(View view, int i3) {
            int i5 = this.f1793b;
            return (i5 == -1 || i5 == i3) && SwipeDismissBehavior.this.s(view);
        }
    }

    public interface b {
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final View f1794f;
        public final boolean g;

        public c(View view, boolean z4) {
            this.f1794f = view;
            this.g = z4;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar;
            m0.c cVar = SwipeDismissBehavior.this.f1786a;
            if (cVar != null && cVar.i(true)) {
                View view = this.f1794f;
                WeakHashMap<View, q> weakHashMap = o.f2931a;
                view.postOnAnimation(this);
            } else {
                if (!this.g || (bVar = SwipeDismissBehavior.this.f1787b) == null) {
                    return;
                }
                ((h) bVar).a(this.f1794f);
            }
        }
    }

    public static float t(float f5, float f6, float f7) {
        return Math.min(Math.max(f5, f6), f7);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean zP = this.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zP = coordinatorLayout.p(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.c = zP;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c = false;
        }
        if (!zP) {
            return false;
        }
        if (this.f1786a == null) {
            this.f1786a = new m0.c(coordinatorLayout.getContext(), coordinatorLayout, this.f1791h);
        }
        return this.f1786a.u(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, V v, int i3) {
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        if (v.getImportantForAccessibility() == 0) {
            v.setImportantForAccessibility(1);
            o.q(1048576, v);
            o.l(v, 0);
            if (s(v)) {
                o.r(v, b.a.f3060j, null, new com.google.android.material.behavior.a(this));
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean r(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        m0.c cVar = this.f1786a;
        if (cVar == null) {
            return false;
        }
        cVar.n(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }
}
