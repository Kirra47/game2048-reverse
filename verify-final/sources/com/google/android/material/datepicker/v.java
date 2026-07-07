package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.g;
import com.magicalstory.game2048.R;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class v extends RecyclerView.d<a> {
    public final Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.datepicker.a f2004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d<?> f2005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g.e f2006f;
    public final int g;

    public static class a extends RecyclerView.z {
        public final TextView t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final MaterialCalendarGridView f2007u;

        public a(LinearLayout linearLayout, boolean z4) {
            Object objValueOf;
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.t = textView;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            Boolean bool = Boolean.TRUE;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                textView.setAccessibilityHeading(true);
            } else {
                if (i3 >= 28) {
                    objValueOf = Boolean.valueOf(textView.isAccessibilityHeading());
                } else {
                    Object tag = textView.getTag(R.id.tag_accessibility_heading);
                    objValueOf = Boolean.class.isInstance(tag) ? tag : null;
                }
                Boolean bool2 = (Boolean) objValueOf;
                if (!((bool2 == null ? false : bool2.booleanValue()) == (bool != null))) {
                    g0.a aVarG = g0.o.g(textView);
                    g0.o.t(textView, aVarG == null ? new g0.a() : aVarG);
                    textView.setTag(R.id.tag_accessibility_heading, bool);
                    g0.o.l(textView, 0);
                }
            }
            this.f2007u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (z4) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public v(Context context, d<?> dVar, com.google.android.material.datepicker.a aVar, g.e eVar) {
        s sVar = aVar.f1931f;
        s sVar2 = aVar.g;
        s sVar3 = aVar.f1933i;
        if (sVar.compareTo(sVar3) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (sVar3.compareTo(sVar2) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i3 = t.f1998k;
        int i5 = g.f1957i0;
        int dimensionPixelSize = i3 * context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
        int dimensionPixelSize2 = o.k0(context) ? context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0;
        this.c = context;
        this.g = dimensionPixelSize + dimensionPixelSize2;
        this.f2004d = aVar;
        this.f2005e = dVar;
        this.f2006f = eVar;
        if (this.f1240a.a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.f1241b = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public int a() {
        return this.f2004d.f1935k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public long b(int i3) {
        return this.f2004d.f1931f.o(i3).f1993f.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public void c(RecyclerView.z zVar, int i3) {
        a aVar = (a) zVar;
        s sVarO = this.f2004d.f1931f.o(i3);
        aVar.t.setText(sVarO.n(aVar.f1310a.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.f2007u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !sVarO.equals(materialCalendarGridView.getAdapter().f1999f)) {
            t tVar = new t(sVarO, this.f2005e, this.f2004d);
            materialCalendarGridView.setNumColumns(sVarO.f1995i);
            materialCalendarGridView.setAdapter((ListAdapter) tVar);
        } else {
            materialCalendarGridView.invalidate();
            t adapter = materialCalendarGridView.getAdapter();
            Iterator<Long> it = adapter.f2000h.iterator();
            while (it.hasNext()) {
                adapter.f(materialCalendarGridView, it.next().longValue());
            }
            d<?> dVar = adapter.g;
            if (dVar != null) {
                Iterator<Long> it2 = dVar.i().iterator();
                while (it2.hasNext()) {
                    adapter.f(materialCalendarGridView, it2.next().longValue());
                }
                adapter.f2000h = adapter.g.i();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new u(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public RecyclerView.z d(ViewGroup viewGroup, int i3) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!o.k0(viewGroup.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.m(-1, this.g));
        return new a(linearLayout, true);
    }

    public s e(int i3) {
        return this.f2004d.f1931f.o(i3);
    }

    public int f(s sVar) {
        return this.f2004d.f1931f.p(sVar);
    }
}
