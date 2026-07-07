package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.magicalstory.game2048.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g<S> extends x<S> {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f1957i0 = 0;
    public int Y;
    public com.google.android.material.datepicker.d<S> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.google.android.material.datepicker.a f1958a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public s f1959b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1960c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.google.android.material.datepicker.c f1961d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public RecyclerView f1962e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public RecyclerView f1963f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View f1964g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View f1965h0;

    public class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f1966f;

        public a(int i3) {
            this.f1966f = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = g.this.f1963f0;
            int i3 = this.f1966f;
            if (recyclerView.A) {
                return;
            }
            RecyclerView.l lVar = recyclerView.f1222q;
            if (lVar == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                lVar.G0(recyclerView, recyclerView.f1210i0, i3);
            }
        }
    }

    public class b extends g0.a {
        public b(g gVar) {
        }

        @Override // g0.a
        public void d(View view, h0.b bVar) {
            this.f2921a.onInitializeAccessibilityNodeInfo(view, bVar.f3068a);
            bVar.i(null);
        }
    }

    public class c extends y {
        public final /* synthetic */ int E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, int i3, boolean z4, int i5) {
            super(context, i3, z4);
            this.E = i5;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void J0(RecyclerView.w wVar, int[] iArr) {
            if (this.E == 0) {
                iArr[0] = g.this.f1963f0.getWidth();
                iArr[1] = g.this.f1963f0.getWidth();
            } else {
                iArr[0] = g.this.f1963f0.getHeight();
                iArr[1] = g.this.f1963f0.getHeight();
            }
        }
    }

    public class d implements e {
        public d() {
        }
    }

    public interface e {
    }

    @Override // androidx.fragment.app.m
    public void G(Bundle bundle) {
        super.G(bundle);
        if (bundle == null) {
            bundle = this.f1000k;
        }
        this.Y = bundle.getInt("THEME_RES_ID_KEY");
        this.Z = (com.google.android.material.datepicker.d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f1958a0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f1959b0 = (s) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x013f, code lost:
    
        r13 = new androidx.recyclerview.widget.u();
     */
    @Override // androidx.fragment.app.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i3;
        int i5;
        androidx.recyclerview.widget.u uVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(k(), this.Y);
        this.f1961d0 = new com.google.android.material.datepicker.c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        s sVar = this.f1958a0.f1931f;
        if (o.k0(contextThemeWrapper)) {
            i3 = R.layout.mtrl_calendar_vertical;
            i5 = 1;
        } else {
            i3 = R.layout.mtrl_calendar_horizontal;
            i5 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i3, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(R.id.mtrl_calendar_days_of_week);
        g0.o.t(gridView, new b(this));
        gridView.setAdapter((ListAdapter) new f());
        gridView.setNumColumns(sVar.f1995i);
        gridView.setEnabled(false);
        this.f1963f0 = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_months);
        this.f1963f0.setLayoutManager(new c(k(), i5, false, i5));
        this.f1963f0.setTag("MONTHS_VIEW_GROUP_TAG");
        v vVar = new v(contextThemeWrapper, this.Z, this.f1958a0, new d());
        this.f1963f0.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f1962e0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f1962e0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f1962e0.setAdapter(new c0(this));
            this.f1962e0.g(new h(this));
        }
        if (viewInflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            g0.o.t(materialButton, new i(this));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.f1964g0 = viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.f1965h0 = viewInflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            k0(1);
            materialButton.setText(this.f1959b0.n(viewInflate.getContext()));
            this.f1963f0.h(new j(this, vVar, materialButton));
            materialButton.setOnClickListener(new k(this));
            materialButton3.setOnClickListener(new l(this, vVar));
            materialButton2.setOnClickListener(new m(this, vVar));
        }
        if (!o.k0(contextThemeWrapper) && (recyclerView2 = uVar.f1364a) != (recyclerView = this.f1963f0)) {
            if (recyclerView2 != null) {
                RecyclerView.p pVar = uVar.f1365b;
                List<RecyclerView.p> list = recyclerView2.f1214k0;
                if (list != null) {
                    list.remove(pVar);
                }
                uVar.f1364a.setOnFlingListener(null);
            }
            uVar.f1364a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                uVar.f1364a.h(uVar.f1365b);
                uVar.f1364a.setOnFlingListener(uVar);
                new Scroller(uVar.f1364a.getContext(), new DecelerateInterpolator());
                uVar.b();
            }
        }
        this.f1963f0.e0(vVar.f(this.f1959b0));
        return viewInflate;
    }

    @Override // androidx.fragment.app.m
    public void N(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Y);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.Z);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f1958a0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f1959b0);
    }

    @Override // com.google.android.material.datepicker.x
    public boolean g0(w<S> wVar) {
        return this.X.add(wVar);
    }

    public LinearLayoutManager h0() {
        return (LinearLayoutManager) this.f1963f0.getLayoutManager();
    }

    public final void i0(int i3) {
        this.f1963f0.post(new a(i3));
    }

    public void j0(s sVar) {
        RecyclerView recyclerView;
        int i3;
        v vVar = (v) this.f1963f0.getAdapter();
        int iP = vVar.f2004d.f1931f.p(sVar);
        int iF = iP - vVar.f(this.f1959b0);
        boolean z4 = Math.abs(iF) > 3;
        boolean z5 = iF > 0;
        this.f1959b0 = sVar;
        if (!z4 || !z5) {
            if (z4) {
                recyclerView = this.f1963f0;
                i3 = iP + 3;
            }
            i0(iP);
        }
        recyclerView = this.f1963f0;
        i3 = iP - 3;
        recyclerView.e0(i3);
        i0(iP);
    }

    public void k0(int i3) {
        this.f1960c0 = i3;
        if (i3 == 2) {
            this.f1962e0.getLayoutManager().w0(((c0) this.f1962e0.getAdapter()).e(this.f1959b0.f1994h));
            this.f1964g0.setVisibility(0);
            this.f1965h0.setVisibility(8);
        } else if (i3 == 1) {
            this.f1964g0.setVisibility(8);
            this.f1965h0.setVisibility(0);
            j0(this.f1959b0);
        }
    }
}
