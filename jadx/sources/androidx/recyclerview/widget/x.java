package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import h0.b;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class x extends g0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f1479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1480e;

    public static class a extends g0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final x f1481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<View, g0.a> f1482e = new WeakHashMap();

        public a(x xVar) {
            this.f1481d = xVar;
        }

        @Override // g0.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = this.f1482e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : this.f2907a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // g0.a
        public h0.c b(View view) {
            g0.a aVar = this.f1482e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // g0.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = this.f1482e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                this.f2907a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // g0.a
        public void d(View view, h0.b bVar) {
            if (!this.f1481d.j() && this.f1481d.f1479d.getLayoutManager() != null) {
                this.f1481d.f1479d.getLayoutManager().c0(view, bVar);
                g0.a aVar = this.f1482e.get(view);
                if (aVar != null) {
                    aVar.d(view, bVar);
                    return;
                }
            }
            this.f2907a.onInitializeAccessibilityNodeInfo(view, bVar.f3054a);
        }

        @Override // g0.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = this.f1482e.get(view);
            if (aVar != null) {
                aVar.e(view, accessibilityEvent);
            } else {
                this.f2907a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // g0.a
        public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = this.f1482e.get(viewGroup);
            return aVar != null ? aVar.f(viewGroup, view, accessibilityEvent) : this.f2907a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // g0.a
        public boolean g(View view, int i3, Bundle bundle) {
            if (this.f1481d.j() || this.f1481d.f1479d.getLayoutManager() == null) {
                return super.g(view, i3, bundle);
            }
            g0.a aVar = this.f1482e.get(view);
            if (aVar != null) {
                if (aVar.g(view, i3, bundle)) {
                    return true;
                }
            } else if (super.g(view, i3, bundle)) {
                return true;
            }
            RecyclerView.r rVar = this.f1481d.f1479d.getLayoutManager().f1251b.g;
            return false;
        }

        @Override // g0.a
        public void h(View view, int i3) {
            g0.a aVar = this.f1482e.get(view);
            if (aVar != null) {
                aVar.h(view, i3);
            } else {
                this.f2907a.sendAccessibilityEvent(view, i3);
            }
        }

        @Override // g0.a
        public void i(View view, AccessibilityEvent accessibilityEvent) {
            g0.a aVar = this.f1482e.get(view);
            if (aVar != null) {
                aVar.i(view, accessibilityEvent);
            } else {
                this.f2907a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public x(RecyclerView recyclerView) {
        this.f1479d = recyclerView;
        a aVar = this.f1480e;
        this.f1480e = aVar == null ? new a(this) : aVar;
    }

    @Override // g0.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f2907a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || j()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().b0(accessibilityEvent);
        }
    }

    @Override // g0.a
    public void d(View view, h0.b bVar) {
        this.f2907a.onInitializeAccessibilityNodeInfo(view, bVar.f3054a);
        if (j() || this.f1479d.getLayoutManager() == null) {
            return;
        }
        RecyclerView.l layoutManager = this.f1479d.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f1251b;
        RecyclerView.r rVar = recyclerView.g;
        RecyclerView.w wVar = recyclerView.f1210i0;
        if (recyclerView.canScrollVertically(-1) || layoutManager.f1251b.canScrollHorizontally(-1)) {
            bVar.f3054a.addAction(8192);
            bVar.f3054a.setScrollable(true);
        }
        if (layoutManager.f1251b.canScrollVertically(1) || layoutManager.f1251b.canScrollHorizontally(1)) {
            bVar.f3054a.addAction(4096);
            bVar.f3054a.setScrollable(true);
        }
        bVar.i(b.C0050b.a(layoutManager.S(rVar, wVar), layoutManager.z(rVar, wVar), false, 0));
    }

    @Override // g0.a
    public boolean g(View view, int i3, Bundle bundle) {
        int iP;
        int iN;
        int i5;
        int i6;
        if (super.g(view, i3, bundle)) {
            return true;
        }
        if (j() || this.f1479d.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.l layoutManager = this.f1479d.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f1251b;
        RecyclerView.r rVar = recyclerView.g;
        if (i3 == 4096) {
            iP = recyclerView.canScrollVertically(1) ? (layoutManager.o - layoutManager.P()) - layoutManager.M() : 0;
            if (layoutManager.f1251b.canScrollHorizontally(1)) {
                iN = (layoutManager.f1260n - layoutManager.N()) - layoutManager.O();
                i6 = iN;
                i5 = iP;
            }
            i5 = iP;
            i6 = 0;
        } else if (i3 != 8192) {
            i6 = 0;
            i5 = 0;
        } else {
            iP = recyclerView.canScrollVertically(-1) ? -((layoutManager.o - layoutManager.P()) - layoutManager.M()) : 0;
            if (layoutManager.f1251b.canScrollHorizontally(-1)) {
                iN = -((layoutManager.f1260n - layoutManager.N()) - layoutManager.O());
                i6 = iN;
                i5 = iP;
            }
            i5 = iP;
            i6 = 0;
        }
        if (i5 == 0 && i6 == 0) {
            return false;
        }
        layoutManager.f1251b.g0(i6, i5, null, Integer.MIN_VALUE, true);
        return true;
    }

    public boolean j() {
        return this.f1479d.M();
    }
}
