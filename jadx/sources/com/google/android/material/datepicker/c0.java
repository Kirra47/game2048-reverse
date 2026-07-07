package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.magicalstory.game2048.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class c0 extends RecyclerView.d<a> {
    public final g<?> c;

    public static class a extends RecyclerView.z {
        public final TextView t;

        public a(TextView textView) {
            super(textView);
            this.t = textView;
        }
    }

    public c0(g<?> gVar) {
        this.c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public int a() {
        return this.c.f1944a0.f1920j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public void c(RecyclerView.z zVar, int i3) {
        a aVar = (a) zVar;
        int i5 = this.c.f1944a0.f1917f.f1980h + i3;
        String string = aVar.t.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        aVar.t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i5)));
        aVar.t.setContentDescription(String.format(string, Integer.valueOf(i5)));
        c cVar = this.c.f1947d0;
        Calendar calendarD = a0.d();
        b bVar = calendarD.get(1) == i5 ? cVar.f1938f : cVar.f1936d;
        Iterator<Long> it = this.c.Z.i().iterator();
        while (it.hasNext()) {
            calendarD.setTimeInMillis(it.next().longValue());
            if (calendarD.get(1) == i5) {
                bVar = cVar.f1937e;
            }
        }
        bVar.b(aVar.t);
        aVar.t.setOnClickListener(new b0(this, i5));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public RecyclerView.z d(ViewGroup viewGroup, int i3) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }

    public int e(int i3) {
        return i3 - this.c.f1944a0.f1917f.f1980h;
    }
}
