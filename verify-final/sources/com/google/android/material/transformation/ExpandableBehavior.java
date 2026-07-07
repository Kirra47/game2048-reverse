package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.o;
import g0.q;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2224a;

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ View f2225f;
        public final /* synthetic */ int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ o2.a f2226h;

        public a(View view, int i3, o2.a aVar) {
            this.f2225f = view;
            this.g = i3;
            this.f2226h = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f2225f.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f2224a == this.g) {
                o2.a aVar = this.f2226h;
                expandableBehavior.t((View) aVar, this.f2225f, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f2224a = 0;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2224a = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        o2.a aVar = (o2.a) view2;
        if (!s(aVar.a())) {
            return false;
        }
        this.f2224a = aVar.a() ? 1 : 2;
        return t((View) aVar, view, aVar.a(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
        o2.a aVar;
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        if (!view.isLaidOut()) {
            List<View> listD = coordinatorLayout.d(view);
            int size = listD.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = listD.get(i5);
                if (b(coordinatorLayout, view, view2)) {
                    aVar = (o2.a) view2;
                    break;
                }
                i5++;
            }
            if (aVar != null && s(aVar.a())) {
                int i6 = aVar.a() ? 1 : 2;
                this.f2224a = i6;
                view.getViewTreeObserver().addOnPreDrawListener(new a(view, i6, aVar));
            }
        }
        return false;
    }

    public final boolean s(boolean z4) {
        if (!z4) {
            return this.f2224a == 1;
        }
        int i3 = this.f2224a;
        return i3 == 0 || i3 == 2;
    }

    public abstract boolean t(View view, View view2, boolean z4, boolean z5);
}
